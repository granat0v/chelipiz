# Zombie Client — Сборка оптимизации Fabric 1.21.11

## Что внутри

Сборка работает в **двух режимах**:

1. **Вшитая сборка (по умолчанию, `-PbundleOptMods=true`)** — `gradle build` автоматически вшивает **20 проверенных модов** внутрь `build/libs/zombie-client-1.0.jar` через Fabric jar-in-jar (`META-INF/jars/`). Fabric Loader сам дедуплицирует их по `mod id`, если пользователь уже положил те же моды в `mods/`.
2. **Полный `.mrpack` для Modrinth App / Prism Launcher (23 файла: 22 мода оптимизации + Fabric API)** — включает ещё и **EntityCulling** + **MoreCulling**, которые нельзя вшивать в JAR клиента без разрешения авторов:
   ```bash
   python3 scripts/build-opt-modpack.py
   # создаст modpack/zombie-fps-boost-1.21.11.mrpack с настоящими SHA-1/SHA-512 и ссылками Modrinth
   ```
   Для публичной раздачи самого клиента без сторонних JAR используйте:
   ```bash
   gradle build -PbundleOptMods=false
   ```

## Состав сборки

- **Рендер:** Sodium `0.8.14`, Sodium Extra `0.9.5`, Reese's Sodium Options `2.2.3`, ImmediatelyFast `1.14.3` *(нужен для ZakoOpt)*, **ZakoOpt `2.1.12`** *(запекание сундуков/табличек, LOD, многопоточные модели и частицы, кеш HUD; `F6` / `Shift+F6`)*
- **UI и конфиги:** Mod Menu `17.0.1`, Text Placeholder API `2.8.2`, Cloth Config API `21.11.153`
- **CPU / Логика / Чанки / Свет / Память:** Lithium `0.21.4`, FerriteCore `8.2.0`, ModernFix-mVUS `5.26.3-build.1`, C2ME `0.3.6.0.0`, NoisiumForked `2.8.3`, ScalableLux `0.3.0-alpha.0.3`, BadOptimizations `2.4.1`, ThreadTweak `0.1.8`, Clumps `29.0.0.1`
- **Фон / Сеть / Выход:** Dynamic FPS `3.11.6`, Krypton `0.2.10`, FastQuit `3.1.3`
- **Внешние (через `.mrpack` / папку `mods/`):** EntityCulling `1.10.2`, MoreCulling `1.6.2`

*(Enhanced Block Entities намеренно НЕ добавлен — конфликтует с запеканием сундуков/табличек в ZakoOpt. Particle Core не добавлен — требует Kotlin/Fzzy Config и дублирует оптимизацию частиц ZakoOpt. VulkanMod несовместим с OpenGL 4.5 шейдерами Ambience.)*

## Как `Optimazer` совмещается со всеми модами (`OptModCompat`)

В `Optimazer` добавлен переключатель **«Совместимость с модами»** (`Sync opt mods`, включён по умолчанию). Без жёстких зависимостей он определяет установленные моды через `FabricLoader` и автоматически согласует работу:

- **Sodium:** бережёт AO/листья при хорошем железе и сдвигает агрессивное снижение дальности прорисовки до `tier >= 3`.
- **Sodium Extra:** не перетирает `cloudDistance`, `biomeBlendRadius`, а при `tier == 0` не сбрасывает облака и `Particles: ALL`.
- **ZakoOpt:** не дублирует раннее прореживание частиц/сущностей/предметов на низком давлении, чтобы LOD и многопоточность ZakoOpt работали без лишнего «поп-ина».
- **EntityCulling:** делегирует отсечение за стенами асинхронному рейтрейсингу EntityCulling при `tier <= 1`.
- **Dynamic FPS:** полностью передаёт ограничение FPS в фоне/свёрнутом окне/от батареи, не воюя за `maxFps`.
- **FerriteCore / ModernFix:** поднимает порог принудительного `System.gc()` до `88%` (кулдаун `60с`), чтобы не вызывать лишние стоп-кадры.
- **Lithium / C2ME / Noisium / ScalableLux:** ускоряет восстановление дальности прорисовки и допускает `+1` к базовой прорисовке (до 14) от сети.
- **Clumps:** расширяет дистанцию отрисовки сфер опыта, чтобы объединённые сферы не исчезали.
- **VulkanMod / Enhanced Block Entities / отсутствующий ImmediatelyFast:** выводит предупреждения в лог.

## Рекомендуемые JVM-флаги (клиент, 4–6 ГБ ОЗУ)

```
-Xmx4G -Xms4G -XX:+UseG1GC -XX:+ParallelRefProcEnabled -XX:MaxGCPauseMillis=200 -XX:+UnlockExperimentalVMOptions -XX:+DisableExplicitGC -XX:G1NewSizePercent=30 -XX:G1MaxNewSizePercent=40 -XX:G1HeapRegionSize=8M -XX:G1ReservePercent=20 -XX:G1HeapWastePercent=5 -XX:G1MixedGCCountTarget=4 -XX:InitiatingHeapOccupancyPercent=15 -XX:G1MixedGCLiveThresholdPercent=90 -XX:G1RSetUpdatingPauseTimePercent=5 -XX:SurvivorRatio=32 -XX:+PerfDisableSharedMem -XX:MaxTenuringThreshold=1
```
