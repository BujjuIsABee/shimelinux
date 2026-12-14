#!/usr/bin/env bash

case "${XDG_CURRENT_DESKTOP:-$DESKTOP_SESSION}" in
  *Hyprland* | *niri* | *river* | *sway* | *umbriel*)
    export _JAVA_AWT_WM_NONREPARENTING=1
    ;;
esac

JVM_ARGS="-XX:+UseSerialGC \
-XX:-ShrinkHeapInSteps \
-XX:MinHeapFreeRatio=10 \
-XX:MaxHeapFreeRatio=40"

exec java $JVM_ARGS -jar "/usr/share/java/shimelinux.jar" "$@"
