#!/system/bin/sh
M=$(cd "$(dirname "$0")" && pwd)
case "${1:-}" in
  ""|help) exec sh "$M/ctl.sh" help ;;
  wall_menu)
    echo "Starlight ColorUI 17 — use the WebUI from the KernelSU manager."
    exec sh "$M/ctl.sh" status
    ;;
  *) exec sh "$M/ctl.sh" "$@" ;;
esac
