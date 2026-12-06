# Aquamarine media helper for Windows.
# Reads the current System Media Transport Controls session (the media flyout of Windows) through
# WinRT and prints one JSON object per line on stdout; takes commands, one per line, on stdin:
#   toggle | play | pause | next | prev | seek <ms>
# Exits when stdin closes, i.e. when the game is gone.

$ErrorActionPreference = 'Stop'
$utf8 = New-Object System.Text.UTF8Encoding $false
$out = New-Object System.IO.StreamWriter([Console]::OpenStandardOutput(), $utf8)
$out.AutoFlush = $true
$out.NewLine = "`n"

function Send([string]$line) { $out.WriteLine($line) }
function J($s) {
    if ($null -eq $s) { $s = '' }
    return (ConvertTo-Json -InputObject ([string]$s) -Compress)
}

try {
    Add-Type -AssemblyName System.Runtime.WindowsRuntime
    $asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
        $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and
        $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1' })[0]
    $null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType = WindowsRuntime]
    $null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties, Windows.Media.Control, ContentType = WindowsRuntime]
    $null = [Windows.Storage.Streams.IRandomAccessStreamWithContentType, Windows.Storage.Streams, ContentType = WindowsRuntime]
    $null = [Windows.Storage.Streams.DataReader, Windows.Storage.Streams, ContentType = WindowsRuntime]
} catch {
    Send ('{"t":"error","msg":' + (J $_.Exception.Message) + '}')
    exit 2
}

function Await($op, [Type]$type) {
    $task = $asTaskGeneric.MakeGenericMethod($type).Invoke($null, @($op))
    if (-not $task.Wait(4000)) { throw 'WinRT call timed out' }
    return $task.Result
}

$MgrType = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]
$PropsType = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties]
$StreamType = [Windows.Storage.Streams.IRandomAccessStreamWithContentType]

try {
    $manager = Await ($MgrType::RequestAsync()) $MgrType
} catch {
    Send ('{"t":"error","msg":' + (J $_.Exception.Message) + '}')
    exit 3
}

$stdin = New-Object System.IO.StreamReader([Console]::OpenStandardInput(), $utf8)
$pending = $stdin.ReadLineAsync()

$meta = $null
$metaApp = ''
$metaAt = [DateTime]::MinValue
$key = ''
$keyAt = [DateTime]::MinValue
$artSent = ''
$artTries = 0
$artSchedule = @(0, 400, 1000, 2000, 3500, 6000, 10000)
$lastLine = ''
$lastSentAt = [DateTime]::MinValue
$lastPos = 0.0
$lastPlaying = $false
$noneSent = $false

# Reads the cover into base64. The .NET stream adapter fails on some players' thumbnails, so the
# WinRT DataReader (what MediaPlayerInfo uses natively) is the fallback.
function Read-Art($props) {
    if ($null -eq $props.Thumbnail) { return '' }
    $bytes = $null
    $stream = Await ($props.Thumbnail.OpenReadAsync()) $StreamType
    try {
        try {
            $net = [System.IO.WindowsRuntimeStreamExtensions]::AsStreamForRead($stream)
            $ms = New-Object System.IO.MemoryStream
            $net.CopyTo($ms)
            $net.Dispose()
            if ($ms.Length -gt 0) { $bytes = $ms.ToArray() }
        } catch { $bytes = $null }
        if ($null -eq $bytes) {
            $inStream = $stream.GetInputStreamAt(0)
            $reader = New-Object Windows.Storage.Streams.DataReader($inStream)
            try {
                $ms = New-Object System.IO.MemoryStream
                while ($ms.Length -lt 12MB) {
                    $got = Await ($reader.LoadAsync(262144)) ([uint32])
                    if ($got -le 0) { break }
                    $chunk = New-Object byte[] $got
                    $reader.ReadBytes($chunk)
                    $ms.Write($chunk, 0, $chunk.Length)
                }
                if ($ms.Length -gt 0) { $bytes = $ms.ToArray() }
            } finally {
                $reader.Dispose()
            }
        }
    } finally {
        $stream.Dispose()
    }
    if ($null -eq $bytes) { return '' }
    return [Convert]::ToBase64String($bytes)
}

function Run-Command([string]$line, $session) {
    if ($null -eq $session) { return }
    $parts = $line.Trim().Split(' ')
    switch ($parts[0]) {
        'toggle' { $null = Await ($session.TryTogglePlayPauseAsync()) ([bool]) }
        'play'   { $null = Await ($session.TryPlayAsync()) ([bool]) }
        'pause'  { $null = Await ($session.TryPauseAsync()) ([bool]) }
        'next'   { $null = Await ($session.TrySkipNextAsync()) ([bool]) }
        'prev'   { $null = Await ($session.TrySkipPreviousAsync()) ([bool]) }
        'seek'   {
            $tl = $session.GetTimelineProperties()
            $ticks = [long]$parts[1] * 10000 + $tl.StartTime.Ticks
            $null = Await ($session.TryChangePlaybackPositionAsync($ticks)) ([bool])
        }
    }
}

while ($true) {
    $session = $null
    try { $session = $manager.GetCurrentSession() } catch { $session = $null }

    while ($pending.IsCompleted) {
        $line = $pending.Result
        if ($null -eq $line) { exit 0 }
        $pending = $stdin.ReadLineAsync()
        try { Run-Command $line $session } catch { }
        $lastSentAt = [DateTime]::MinValue
    }

    if ($null -eq $session) {
        if (-not $noneSent) { Send '{"t":"none"}'; $noneSent = $true; $key = '' }
        Start-Sleep -Milliseconds 400
        continue
    }

    try {
        $now = [DateTime]::UtcNow
        $app = $session.SourceAppUserModelId
        $sinceKey = ($now - $keyAt).TotalMilliseconds
        $metaEvery = 1000
        if ($sinceKey -lt 3000) { $metaEvery = 300 }
        if ($null -eq $meta -or $app -ne $metaApp -or ($now - $metaAt).TotalMilliseconds -ge $metaEvery) {
            $meta = Await ($session.TryGetMediaPropertiesAsync()) $PropsType
            $metaApp = $app
            $metaAt = $now
        }
        $title = [string]$meta.Title
        $artist = [string]$meta.Artist
        if ([string]::IsNullOrEmpty($artist)) { $artist = [string]$meta.AlbumArtist }
        $album = [string]$meta.AlbumTitle

        $tl = $session.GetTimelineProperties()
        $pb = $session.GetPlaybackInfo()
        $playing = ([string]$pb.PlaybackStatus) -eq 'Playing'
        $rate = 1.0
        if ($null -ne $pb.PlaybackRate) { $rate = [double]$pb.PlaybackRate }
        if ($rate -le 0) { $rate = 1.0 }
        $dur = ($tl.EndTime - $tl.StartTime).TotalMilliseconds
        if ($dur -lt 0) { $dur = 0 }
        $pos = ($tl.Position - $tl.StartTime).TotalMilliseconds
        if ($playing) {
            $walked = ([DateTimeOffset]::UtcNow - $tl.LastUpdatedTime).TotalMilliseconds * $rate
            if ($walked -gt 0 -and ($dur -le 0 -or $walked -lt $dur)) { $pos += $walked }
        }
        if ($dur -gt 0 -and $pos -gt $dur) { $pos = $dur }
        if ($pos -lt 0) { $pos = 0 }

        if ([string]::IsNullOrEmpty($title)) {
            if (-not $noneSent) { Send '{"t":"none"}'; $noneSent = $true; $key = '' }
            Start-Sleep -Milliseconds 400
            continue
        }
        $noneSent = $false

        $newKey = "$app|$title|$artist|$album"
        if ($newKey -ne $key) {
            $key = $newKey
            $keyAt = $now
            $artSent = ''
            $artTries = 0
            $lastSentAt = [DateTime]::MinValue
        }

        # the position is sent when it drifts from what the game has walked, plus a heartbeat
        $elapsed = ($now - $lastSentAt).TotalMilliseconds
        $expected = $lastPos
        if ($lastPlaying) { $expected += $elapsed * $rate }
        $line = '{"t":"state","app":' + (J $app) + ',"title":' + (J $title) + ',"artist":' + (J $artist) +
                ',"album":' + (J $album) + ',"dur":' + [long]$dur + ',"pos":' + [long]$pos +
                ',"playing":' + $(if ($playing) { 'true' } else { 'false' }) + ',"rate":' + [long]($rate * 1000) + '}'
        if ($playing -ne $lastPlaying -or [Math]::Abs($pos - $expected) -gt 350 -or $elapsed -gt 2000) {
            Send $line
            $lastSentAt = $now
            $lastPos = $pos
            $lastPlaying = $playing
        }

        # players often fill in the cover a moment after the title (or first show the previous one),
        # so look again over the first ten seconds of a track
        if ($artTries -lt $artSchedule.Length -and $sinceKey -ge $artSchedule[$artTries]) {
            $artTries++
            $art = ''
            try { $art = Read-Art $meta } catch { $art = '' }
            if ($art -ne $artSent -and ($art -ne '' -or $artTries -eq $artSchedule.Length)) {
                $artSent = $art
                Send ('{"t":"art","app":' + (J $app) + ',"title":' + (J $title) + ',"artist":' + (J $artist) +
                      ',"album":' + (J $album) + ',"data":"' + $art + '"}')
            }
        }
    } catch {
        $meta = $null
        Start-Sleep -Milliseconds 300
    }
    Start-Sleep -Milliseconds 120
}
