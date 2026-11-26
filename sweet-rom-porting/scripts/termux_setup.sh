#!/data/data/com.termux/files/usr/bin/sh
# termux_setup.sh - best-effort tool setup for porting from Termux (rooted or not). Safe to re-run.
# It only installs packages; it does not touch partitions.
set -u
echo "[*] updating Termux package index"
pkg update -y >/dev/null 2>&1 || echo "pkg update failed (network?)"
for p in python git zstd lz4 xz-utils unzip zip p7zip e2fsprogs android-tools tar jq file coreutils findutils sed grep; do
  pkg install -y "$p" >/dev/null 2>&1 && echo "  ok   $p" || echo "  MISS $p"
done
# optional / may not exist in every Termux repo
for p in erofs-utils tsu proot-distro binutils; do
  pkg install -y "$p" >/dev/null 2>&1 && echo "  ok   $p" || echo "  n/a  $p (optional)"
done
echo
echo "[*] what you have:"
for t in python3 zstd lz4 unzip debugfs e2fsck resize2fs mke2fs adb mkfs.erofs fsck.erofs dump.erofs lpmake lpunpack lpdump simg2img img2simg su; do
  command -v "$t" >/dev/null 2>&1 && echo "  yes  $t" || echo "  no   $t"
done
cat <<'TXT'

Missing lpmake/lpunpack/simg2img/mkfs.erofs?  Two practical routes:
  A) use the DNA Android app: it bundles unpack/repack for ext4/erofs/f2fs, super, sparse, payload.bin
  B) proot-distro Ubuntu:  proot-distro install ubuntu && proot-distro login ubuntu
       apt update && apt install -y erofs-utils android-sdk-libsparse-utils e2fsprogs python3 zstd lz4 unzip git
       lpmake/lpunpack/lpdump: get a prebuilt 'lptools' set (for example the lpunpack-lpmake mirror repo the
       Hovatek guide uses) or the AOSP otatools package which ships lpmake, lpunpack, simg2img, mkfs.erofs, fsck.erofs.
Rooted phone? install 'tsu' (pkg install tsu) then use 'tsu' for a root shell. Never run unknown scripts as root.
TXT
