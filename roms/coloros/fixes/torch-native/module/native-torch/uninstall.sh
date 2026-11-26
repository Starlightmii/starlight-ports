#!/system/bin/sh
pkill -f "native_torch/bin/torchd.sh" 2>/dev/null
pkill -f "torchd.sh" 2>/dev/null
true
