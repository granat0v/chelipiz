# Third-Party Notices (Bundled Optimization Build)

When built with `-PbundleOptMods=true` (the default for personal builds), `zombie-client` embeds the
following third-party Fabric 1.21.11 optimization mods unmodified via Fabric Loader jar-in-jar (`META-INF/jars/`).

For public redistribution, build without bundled third-party jars (`gradle build -PbundleOptMods=false`)
and distribute the optimization stack separately via Modrinth modpack (`modpack/pack-manifest.json` +
`scripts/build-opt-modpack.py`) so every license requirement and creator preference is respected.

## ZakoOpt (LGPL-3.0-only)

> ZakoOpt
> Copyright (C) 2026 Zako
> Telegram: https://t.me/StarikZako
>
> This program is free software: you can redistribute it and/or modify it under
> the terms of the GNU Lesser General Public License as published by the Free
> Software Foundation, version 3 (see COPYING.LESSER and COPYING).
>
> Any redistribution or derived work must keep this notice, credit the author
> (Zako, https://t.me/StarikZako) and state what was changed.

Unmodified release `2.1.12+1.21.11` from https://github.com/3ako/ZakoOpt (Modrinth project `kis3AnZl`).

## Embedded Mods (MC 1.21.11 Fabric)

| Mod | Version | License | Modrinth ID |
|-----|---------|---------|-------------|
| Sodium | `mc1.21.11-0.8.14-fabric` | PolyForm Shield 1.0.0 | `AANobbMI` (`rkdTcxoT`) |
| Sodium Extra | `mc1.21.11-0.9.5+fabric` | LGPL-3.0-only | `PtjYWJkn` (`efIKaD8Q`) |
| Reese's Sodium Options | `mc1.21.11-2.2.3+fabric` | MIT | `Bh37bMuy` (`P0MH4cn0`) |
| ImmediatelyFast | `1.14.3+1.21.11-fabric` | LGPL-3.0-or-later | `5ZwdcRci` (`4EwhsTu7`) |
| ZakoOpt | `2.1.12+1.21.11` | LGPL-3.0-only | `kis3AnZl` (`2.1.12+1.21.11`) |
| Mod Menu | `17.0.1` | MIT | `mOgUt4GM` (`cLkYaVuL`) |
| Text Placeholder API | `2.8.2+1.21.10` | LGPL-3.0-only | `eXts2L7r` (`qxjzQ9xY`) |
| Cloth Config API | `21.11.153+fabric` | LGPL-3.0-only | `9s6osm5g` (`xuX40TN5`) |
| Lithium | `mc1.21.11-0.21.4-fabric` | LGPL-3.0-only | `gvQqBUqZ` (`Ow7wA0kG`) |
| FerriteCore | `8.2.0-fabric` | MIT | `uXXizFIs` (`Ii0gP3D8`) |
| Dynamic FPS | `3.11.6` | MIT | `LQ3K71Q1` (`Fab7e5Th`) |
| BadOptimizations | `2.4.1` | ISC | `g96Z4WVZ` (`Q3Dusz2j`) |
| ModernFix-mVUS | `5.26.3-build.1` | LGPL-3.0-only | `TjSm1wrD` (`yPCwXBn8`) |
| Krypton | `0.2.10` | LGPL-3.0-only | `fQEb0iXm` (`O9LmWYR7`) |
| NoisiumForked | `2.8.3+mc1.21.11` | LGPL-3.0-only | `hasdd01q` (`VyMvRQKq`) |
| ThreadTweak | `0.1.8` | MIT | `vSEH1ERy` (`9t60vZ1h`) |
| FastQuit | `3.1.3+mc1.21.11` | MIT | `x1hIzbuY` (`ip2tVKLp`) |
| Clumps | `29.0.0.1` | MIT | `Wnxd13zP` (`29.0.0.1-fabric,1.21.11`) |
| ScalableLux | `0.3.0-alpha.0.3+1.21.11` | LGPL-3.0-only | `Ps1zyz6x` (`ju27pK32`) |
| C2ME | `0.3.6.0.0` | MIT | `VSNURh3q` (`olrVZpJd`) |

## External-Only Mods (Included in `.mrpack` Manifest, NOT Bundled in JAR)

- **EntityCulling** (`1.10.2`, tr7zw Protective License, `NNAgCjsB` / `j9D8p9DR`): author allows Modrinth/CurseForge modpacks without redistribution of the JAR elsewhere.
- **MoreCulling** (`1.6.2`, GPL-3.0-only, `51shyZVL` / `wOzykoLV`): author allows modpacks with attribution and explicitly prohibits merging into clients/other mods without permission.

Each bundled mod remains licensed under its respective license terms; source code is available from the corresponding upstream repositories linked on Modrinth.

## Fonts (src/client/resources/assets/zombie/fonts)

- Unbounded (Light, Regular, Medium), SIL Open Font License 1.1, see `Unbounded-OFL.txt`.
- Onest (Medium, SemiBold), SIL Open Font License 1.1, see `Onest-OFL.txt`.
- Both were taken from the Fontsource packages (`@fontsource/unbounded`, `@fontsource/onest`). The
  Latin and Cyrillic subsets are merged into one file each. The arrows and infinity sign come from
  Inter (SIL OFL 1.1) and are merged into the same files.
- Solar (Bold), CC-BY-4.0, icon set distributed as npm `@iconify-json/solar` (1.2.18).
  The 77 icons used by the client are listed in `art/icons/solar_bold_subset.json` and compiled into
  `solar_icons.ttf` by `scripts/build_icon_font.py`; the icons are changed (scaled, outlines resolved).
