#!/system/bin/sh
M=$(cd "$(dirname "$0")" && pwd)
exec sh "$M/ctl.sh" "$@"
