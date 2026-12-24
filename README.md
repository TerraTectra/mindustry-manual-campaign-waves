# Manual Campaign Waves 0.1.0
Original accessibility/gameplay option for Mindustry **v8 build 160.9**. GPL-3.0-only, source included at source/tectra/manualwaves/ManualWaves.java. Created with AI assistance by Tectra. Mindustry is by Anuken and contributors. No game code, assets, network calls or external libraries are distributed in this mod.

## Download / Скачать / Download / Descargar / 下载

**[Download the tested 0.1.0 beta JAR (20 KB)](https://github.com/TerraTectra/mindustry-manual-campaign-waves/releases/download/v0.1.0/tectra-manual-waves-0.1.0.jar)** · [Release notes](https://github.com/TerraTectra/mindustry-manual-campaign-waves/releases/tag/v0.1.0)

Import the `.jar`, not the source-code ZIP or tar.gz. / Импортируйте `.jar`, а не архив исходного кода.

SHA-256: `610d57703a0a2e908ba70f43238e5f0119a899b747adc7afc1a69103a641dccb`

## EN
Install the JAR through Mods / Import Mod or place it in your game's mods folder and restart. Manual waves are enabled by default; Settings / Manual Campaign Waves switches it off. Only offline Serpulo campaign **defense** sectors with normally enabled manual wave sending are affected. The game's existing next-wave button still works with its native restrictions. Automatic countdown stops; enemies, resources, wave sequence and difficulty are unchanged. Attack sectors, Erekir, custom maps, PvP, editor and network play are untouched. Native save writes restore the automatic rule, then the mod resumes manual mode at the next update. Backup your campaign before testing. Verified on the official headless 160.9 engine, including a real save load without the mod; graphical settings and actual mouse clicks, mobile and other mods are not verified. Desktop Java installation only.

## RU
Импортируйте JAR в меню модов и перезапустите игру. По умолчанию ручной режим включен; в настройках Manual Campaign Waves его можно отключить. Работает только в одиночных офлайн-секторах обороны Серпуло, где обычная кнопка следующей волны разрешена. Используйте её. Стандартные противники, ресурсы, порядок волн и сложность не меняются. Атака, Эрекир, пользовательские карты, PvP, редактор и сеть исключены. При записи сохранения возвращается автоматическое правило; мод повторно включает ручной режим после сохранения. Сделайте копию кампании. Проверен официальный headless 160.9, реальное сохранение и загрузка без мода; графическое меню, клики, мобильные версии и другие моды не проверены.

## DE
JAR über das Mod-Menü importieren, neu starten. Standardmäßig aktiv; in den Einstellungen unter Manual Campaign Waves deaktivierbar. Nur Offline-Verteidigungssektoren der Serpulo-Kampagne mit verfügbarer Wellen-Schaltfläche. Keine Änderungen an Ressourcen, Gegnern oder Schwierigkeit. Beim Speichern wird die automatische Regel wiederhergestellt. Vorher sichern. Headless 160.9 getestet, keine grafische oder mobile Prüfung.

## ES
Importa el JAR desde Mods y reinicia. Activado por defecto; se puede desactivar en Ajustes / Manual Campaign Waves. Solo defensa de Sérpulo sin conexión con botón de siguiente oleada disponible. No altera recursos, enemigos ni dificultad. Al guardar se restaura la regla automática. Haz una copia de la campaña. Prueba nativa sin interfaz gráfica 160.9, no móvil.

## 简体中文
从模组菜单导入 JAR 并重启。默认开启，设置中可关闭。仅适用于塞普罗离线防守战役中允许手动发送波次的区域。使用游戏原有的下一波按钮。不改变资源、敌人或难度。写入存档时恢复自动计时规则。建议先备份战役。仅验证官方 160.9 无图形模式，未验证图形设置、移动端或其他模组。

Build from source: Java 17+ JDK, official Mindustry 160.9 server-release.jar on classpath; compile source with javac --release 17 -cp server-release.jar -d build source/tectra/manualwaves/ManualWaves.java. Package the compiled class, mod.hjson, bundles, README, LICENSE and original source. No dependencies bundled.
