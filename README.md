# HideMods

Fabric-Client-Mod (Minecraft 26.3), um Mod-Erkennung von Servern zu testen.

- **Plugin-Channels:** meldet dem Server nur `minecraft:*` und die Namespaces aus `config/hidemods.txt` (Standard: `minecraft`, `voicechat`). Alles andere wird versteckt und als `[hidemods] versteckt: …` geloggt.
- **Client-Brand:** `vanilla` statt `fabric`.
- **Sign-Translation-Exploit:** enthält [ExploitPreventer](https://modrinth.com/mod/exploitpreventer) (MIT, NikOverflow) per Jar-in-Jar. Versteckte Mods gibt hidemods dort ebenfalls nicht frei (sonst würde EP Mods mit Netzwerk-Code durchlassen).

## Installation
`hidemods.jar` aus den Releases in den `mods`-Ordner legen. Braucht Fabric API.

## Bauen
```sh
sh build.sh
```
Braucht JDK 21+ und curl; das `sponge-mixin`-JAR lädt das Skript selbst. Kein Gradle nötig, da MC 26.x unobfuskiert ist.

## Lizenz
MIT. ExploitPreventer unter eigener MIT-Lizenz (`LICENSE_ExploitPreventer` im eingebetteten JAR).
