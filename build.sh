#!/bin/sh
# Baut hidemods.jar ohne Gradle (MC 26.x ist unobfuskiert, keine Refmap noetig).
cd "$(dirname "$0")"
MIX=${MIX:-$(ls /c/Users/trist/AppData/Roaming/norisk/NoRiskClientV3/meta/libraries/net/fabricmc/sponge-mixin/*/sponge-mixin-*.jar | tail -1)}  # eigenen Pfad per MIX=... setzen
rm -rf out && mkdir out
javac -proc:none --release 21 -cp "$MIX" -d out src/hidemods/*.java src/hidemods/mixin/*.java && cp -r src/*.json src/icon.png src/META-INF out/ && (cd out && jar cf ../hidemods.jar .)
