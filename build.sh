#!/bin/sh
# Baut hidemods.jar ohne Gradle (MC 26.x ist unobfuskiert, keine Refmap noetig).
# Braucht JDK 21+. Mixin-JAR wird einmal von maven.fabricmc.net geladen (oder per MIX=... setzen).
set -e
cd "$(dirname "$0")"
MIX=${MIX:-sponge-mixin.jar}
[ -f "$MIX" ] || curl -sSfLo "$MIX" "https://maven.fabricmc.net/net/fabricmc/sponge-mixin/0.17.5+mixin.0.8.7/sponge-mixin-0.17.5+mixin.0.8.7.jar"
rm -rf out && mkdir out
javac -proc:none --release 21 -cp "$MIX" -d out src/hidemods/*.java src/hidemods/mixin/*.java
cp -r src/*.json src/icon.png src/META-INF out/
(cd out && jar cf ../hidemods.jar .)
