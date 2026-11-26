# Starlight quickboot charging animation

Replaces the **normal wired** OPPO quickboot gauge with a Starlight-themed one,
without deleting the OPPO originals.

## What libquickboot plays

`/system_ext/lib64/libquickboot.so` looks for
`/my_product/media/quickboot/` first and falls back to
`system_ext/etc/media/quickboot/`. The normal wired hero set is:

```
boot_charger_01..25.png   gauge frames, 1440x3168 RGBA
boot_charger_empty.png    0 %
boot_charger_full.png     100 %
```

The ring is centred at (719.5, 1581.5), radius 218, stroke 12. The green arc
grows clockwise from the top; frame *i* covers `i/25 * 360°`. Percentage digits
are separate 60x96 sprites composited at the ring centre, so the centre must
stay clear.

`_s_` = VOOC, `_s_v_` = SUPERVOOC, `_s_v_2_` = SUPERVOOC 2.0,
`_f_v_`/`_f_s_v_` = FLASHCHARGE (fold, system_ext), `_wireless_*` = wireless.
sweet has no OPPO charge IC, so libquickboot falls back to the plain set
(`open fastcharger failed, set normal anim`) — that is the set themed here.

## Generate

```bash
python3 scripts/make-quickboot-frames.py \
  --src /path/to/original/my_product/media/quickboot \
  --out /tmp/qb_out --preview 13
```

Pillow + NumPy only. The script refuses a source frame that is not 1440x3168.
Output is 27 RGBA PNGs (~8 MB); `--preview N` also writes the unquantised frame
N as `preview.png`.

## Apply

Back up first (already done on the device):

```bash
B=/data/DNA/v2_work/quickboot_oppo_original
cp -a /data/DNA/DNA_V2_FINAL/my_product/media/quickboot "$B/my_product"
cp -a /data/DNA/DNA_V2_FINAL/system_ext/etc/media/quickboot "$B/system_ext"
```

Then stage, checksum, and copy over the originals:

```bash
adb push /tmp/qb_out/boot_charger_*.png /data/DNA/v2_work/quickboot_starlight/
adb shell 'T=/data/DNA/DNA_V2_FINAL/my_product/media/quickboot; S=/data/DNA/v2_work/quickboot_starlight; \
  cp -f $S/*.png $T/; chown 0:0 $T/boot_charger_*.png; \
  chmod 0644 $T/boot_charger_*.png; chcon u:object_r:system_file:s0 $T/boot_charger_*.png'
```

`system_ext/etc/media/quickboot/` is intentionally **not** touched: it remains
the OPPO fallback and keeps the default animation available on disk.

## Verified on 2026-11-01

- 27/27 placed files sha256-match the host render.
- 27/27 backup originals pass `sha256sum -c replaced_files.sha256`.
- system_ext (238 files) byte-identical to backup.
- pulled samples: PNG 1440x3168 RGBA; 0644 root:root system_file.
- file count unchanged (193); `du` 14127 KB (was 7343 KB).
- No reboot/flash; live runtime test pending the v2 image.

Restore: copy `$B/my_product/boot_charger_*.png` back and re-apply
`chown 0:0`, `chmod 0644`, `chcon u:object_r:system_file:s0`.
