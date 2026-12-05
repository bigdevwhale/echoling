#!/usr/bin/env bash
# Full-size screenshots for README/site: tools/capture.sh ru|en  (needs the -Pdemo -Pshots -Pdemolang=<lang> build installed)
export ANDROID_SERIAL=${ANDROID_SERIAL:-d7a925e6} MSYS_NO_PATHCONV=1
lang=$1; course=${2:-es}; out=docs/screenshots/$lang; mkdir -p "$out"
st=$(adb shell dumpsys telephony.registry | grep -m1 mCallState | tr -dc 0-9)
[ "$st" = "0" ] || { echo "call active, abort"; exit 1; }
adb shell am force-stop app.echoling.demo
adb shell am start -n app.echoling.demo/app.echoling.MainActivity >/dev/null; sleep 5
adb shell am start -n app.echoling.demo/app.echoling.MainActivity --es open "lang:$course" >/dev/null; sleep 5
n=1
for o in shore course plan:WORDS plan:READING practice pets; do
  adb shell am force-stop app.echoling.demo
  adb shell am start -n app.echoling.demo/app.echoling.MainActivity >/dev/null; sleep 4
  adb shell am start -n app.echoling.demo/app.echoling.MainActivity --es open "$o" >/dev/null; sleep 5
  name=$o; case $o in plan:WORDS) name=lesson;; plan:READING) name=reading;; esac
  adb exec-out screencap -p > "$out/$n-$name.png"; n=$((n+1))
done
adb shell am force-stop app.echoling.demo
