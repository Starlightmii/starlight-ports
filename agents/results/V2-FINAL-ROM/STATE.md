# V2 final ROM

## State
task: V2-09 pack + final ROM
status: done (built + verified; not flashed)
report: roms/coloros/logs/2026-11-21-v2-final-rom.md
zip_pc: /home/starlight/Projects/Starlight Ports/build-v2/ColorOS17-Starlight-V2-sweetin-recovery.zip
zip_phone: /sdcard/Download/ColorOS17-Starlight-V2-sweetin-recovery.zip
sha256: 8d50b20b5a8cf994c379b03b06b17a3d3973a2d9e11537aeb6d4f997a9d60a04
last_verified: unzip -t OK; extracted super 9126805504 B + lpdump 5 partitions correct; boot.img unpack OK; vbmeta flags=3; phone sha256 matches PC; backup tar.zst on data disk passed zstd -t.
next_step: user wipes + flashes ZIP in OrangeFox, then V2-11 bug loop.
