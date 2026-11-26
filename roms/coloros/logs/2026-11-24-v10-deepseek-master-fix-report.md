# ColorOS 17 Starlight V10 — DeepSeek session master fix report

Device: Xiaomi Redmi Note 10 Pro (sweetin, `dd89fda1`) · Workspace: `/run/media/starlight/Windows-SSD/v10`
Author of record: DeepSeek V4.1 Flash (installer/packaging track) · Report date: 2026-11-24
Scope: everything fixed in this session, plus the post-handoff live results, in chronological order.

---

## 0. What this document is, and how to read its sources

This is the consolidated engineering record of one agent's work on the V10 package: four
successive installer failures, four revisions of the flashable ZIP, and the SELinux trial that
followed the first successful boot. It is written as prose because the failures were not
independent bugs — each one was exposed by fixing the previous one, and the causal chain only
makes sense when read in order. Every hash below is a real artifact that still exists on disk;
every claim about device behaviour is tied either to a log file in `logs/` or, where noted, to
live output that was observed but not persisted.

One provenance caveat matters for honesty. Sections 3 through 7 describe work performed
directly in this session, ending with a rebuilt ZIP that was left on disk awaiting a push. The
install described in section 8 and the SELinux experiment in section 9 happened on the live
device after that handoff. Their evidence is `logs/v10-postboot-live.txt`,
`logs/v10-enforcing-live-test.txt`, `logs/v10-enforcing-live-test-2.txt`, and the owner's
direct observations of the black screen; the EGL and Dolby lines quoted in section 9 come from
live `logcat` output at the time and, unlike the three files above, were never written to a
log file in this repository. They are recorded here as reported observations, not as
file-backed ones.

The governing constraint throughout was recovery-only operation: no fastboot, no wipe, no
reformat of `/data`, no sideload, no automatic reboot, and no use of the other developer's
incomplete tree at `/data/DNA/DNA_DNA_WORKING_COS_17_SEP`. Every device interaction in the
diagnostic phase was read-only.

---

## 1. Revision ledger

Four ZIPs were produced. Each supersedes the previous one and none of the earlier ones should
be flashed:

| Rev | Purpose | ZIP SHA256 | Installer SHA256 |
|-----|---------|-----------|------------------|
| rev2 | BusyBox applet repair | `f5b63d5a9fd870ac785ba6c1a51a3a1d65ef284182f1f1496e888f0290e3a705` | n/a (pre-rewrite) |
| rev3 | compressed-byte-only hashing | `dfa048f71598c48b17234c756fe7328761435cd17d0d49e8c17aa8a9af197685` | `efd1f110…` |
| rev4 | skip `.zst` prehash, skip super readback | `5c9e6153ac399c5cddb9d7371d6940f3b937eabc5be8d0be5eceabf393163c53` | `8508a47d…` |
| rev5 | 17 × 512 MiB chunked super | `d685c64652c570fd8afd854b427d8ab59cada08e0db26aa7d67625a36f932c9a` | `7969b00a…` |

Stable across all revisions: the raw `super.img` is `9,126,805,504` bytes with
SHA256 `01923d3c82b965c50a8d73c391987d9a2d1602001d4a93190a91edc102dca820`; the boot chain
(`boot` `50b85840…`, `dtbo` `aa49acc5…`, `vbmeta` and `vbmeta_system` both `53ea4aee…`) and the
`cust` pair (`13f9484f…` raw, `521afa30…` compressed) were never modified. The rev5 installer is
`7969b00abccda80de5a521489fa97d1a70404a974f3faef23d99699d2955a8a1`, its in-ZIP manifest
`SHA256SUMS` is 2,144 bytes with SHA256
`1c727ff53f650b2974f5802ffea936e08833e8334bcb55545de978bd9ff54c96`, and the final ZIP is
`6,694,993,993` bytes.

---

## 2. Failure one — the BusyBox applet rename

The first V10 ZIP died immediately with three symptoms that looked like three bugs:

```
starlight-v10-busybox: applet not found
manifest entries: 0
compressed entry has no companion raw hash
```

The root cause was a single one. The packaged BusyBox binary had been built without the
applet names the installer invoked, so every `"$BB" sha256sum`, `"$BB" awk` and `"$BB" grep`
call returned "applet not found" with a non-zero exit status. That status was silently
discarded by the script's `while read` loop, the loop produced nothing, `LINES` stayed at zero,
and the subsequent manifest validation then correctly reported that a `.zst` member had no
companion raw hash — because it had read an empty manifest. One renamed applet presented as a
toolchain failure, a packaging failure, and a manifest failure at once.

The fix was to stop calling `busybox <applet>` by name and instead materialise the applets
once, at startup, as symlinks in a private directory. The installer now unpacks BusyBox to
`/tmp/busybox`, creates the applet symlinks it needs in `/tmp/starlight-v10-applets`, prepends
that directory to `PATH`, and runs a four-part self-test — `sha256sum` over a known string,
plus `awk`, `grep` and `dd` availability — before touching any partition. If the self-test
fails, the install aborts with a message that names the missing applet instead of continuing
into a misleading manifest error. The self-test reference digest
`652cac22acfea1191e50b5cdab3902c780782f7f70b23fd4a81187bae94afa96` is computed with the very
tool being tested, so a broken tool cannot pass by accident. This revision shipped as ZIP
`f5b63d5a…`, and it is the revision where installation first advanced past the manifest stage.

The lesson that recurred for the rest of the session: the installer's error messages described
the *last* failure in the chain, not the first. Every subsequent investigation began by asking
which check had actually broken, rather than trusting the line that appeared on screen.

---

## 3. Failure two — the double decompression at step 4

With a working BusyBox, the next attempt reached `[4/8] Verify compressed payloads` and stalled
there for long enough to look hung. The cause was arithmetic rather than a bug: the step
decompressed `images/super.img.zst` once to compute the SHA256 of the decompressed 8.5 GB image
and compare it against the manifest's raw `images/super.img` entry, and then decompressed the
same 6.2 GB member a second time to feed `dd`. On UFS storage that is roughly 25 GB of
read/decompress/write traffic before a single byte of the result is useful, with no output
between the two passes.

The fix separated *verification of what is stored* from *verification of what is produced*. In
recovery the installer now hashes only the **compressed bytes** of each `.zst` member — 6.2 GB
read once, no decompression — and trusts `zstd`'s own frame checksum plus its exit status to
catch corruption in the decompressed stream at write time. The decompressed-image hash remains
enforced on the host, where it is cheap and where a mistake costs nothing. Step 4 also gained
per-image progress lines so a slow image can no longer be mistaken for a dead installer, and
step 8 gained a per-image `[OK]` line. This shipped as ZIP `dfa048f7…` and removed the double
pass entirely, but it did not remove the underlying exposure: step 4 still had to read the
6.2 GB super member in full before the write phase began.

---

## 4. Failure three — the prehash that outlived its purpose

The next attempt stalled later but in the same place: `verify compressed: images/super.img.zst`.
Reading and hashing 6.2 GB in one uninterruptible burst, on the recovery action thread, again
produced minutes of silence with no screen update. The compressed-byte-only change from rev3
had reduced the work by half but had not changed the shape of the problem: a single large read
with no feedback.

Two deliberate trade-offs followed. First, recovery-side pre-hashing of `.zst` members was
dropped entirely; the installer skips every `.zst` entry in the verification loop, so the only
things hashed in recovery are the four small raw images (about 19 MB) and the manifest itself.
Integrity of compressed payloads is now proven by the zstd frame checksum and the captured exit
status at decompression time, with the authoritative whole-image hashes kept as a host-side
gate. Second, the post-write readback of `super` was removed: writing 8.5 GB and then reading
8.5 GB back to verify it doubles the window in which the device can appear frozen, and the
readback had never had a chance to run anyway. Boot, dtbo, vbmeta and vbmeta_system kept their
readback because they are small and the check is nearly free.

This shipped as ZIP `5c9e6153…` (installer `8508a47d…`). It was the correct direction and it
still froze, which is what finally forced the conclusion that no amount of trimming inside a
single monolithic pipeline would help.

---

## 5. Failure four — the monolithic super write, and what the diagnostics proved

The fourth attempt died at `writing super (decompress+dd...)`. At that point the device had been
hard-reset, so the first hour of work went into establishing what had actually happened rather
than guessing. The evidence is preserved in
`logs/v10-super-write-freeze-diagnostics.txt`, with the pulled logs in
`logs/v10-super-freeze-last_log.txt` and `logs/v10-super-freeze-log2.txt`.

The probes and their results:

- `adb get-state` returned `recovery`, but `uptime` was 65 seconds — recovery had already
  restarted. The frozen session was therefore unrecoverable by construction, and no live
  `/proc/<pid>/io` sample was possible because no installer, `zstd`, `unzip` or `dd` process
  existed any more.
- `MemFree` was 5,308,360 kB out of 5,260,164 kB available: no memory pressure, so an OOM kill
  was ruled out.
- `dmesg` on the current boot showed no OOM line, no f2fs error, no UFS reset, no thermal
  event — only healthd, USB-PD and keymaster noise.
- `/proc/last_kmsg` was 0 bytes and `/sys/fs/pstore` was empty: no kernel panic had been
  recorded, so the handset had not crashed; it had been hard-reset by its owner.
- `/cache/recovery/last_log.gz` contained ten concatenated recovery sessions and **none** of
  them contained an install record. OrangeFox copies `/tmp/recovery.log` to `/cache` only on a
  clean exit, so a hard reset destroys exactly the log that would explain the freeze.
- `/data/media/0/ColorOS-17-Starlight-V10.zip` was `538,443,773` bytes — truncated from
  6,694,425,660. The on-device package had been left half-rewritten.

The last two facts reframed the problem. There was no crash, no memory fault and no storage
error, which left one explanation consistent with everything: the installer was blocked inside
a single opaque pipeline, `unzip -p super.img.zst | zstd -d -c | dd of=/dev/block/by-name/super`,
reading 6.2 GB from f2fs and writing 8.5 GB to the block device without emitting a single byte
of output. Recovery runs ZIP installs on its action thread, so that thread cannot repaint the
screen, and `adbd` starves behind it. Expected duration on this hardware is roughly one and a
half to three minutes; seven or more minutes of total silence is a stall, and there was no way
for the user to distinguish it from a hang, because there was no output to watch.

The truncated on-device ZIP added a second, independent problem: even a perfect installer cannot
install from a half-written file, so the package would have to be re-pushed before any retry.
That finding also retroactively explained part of the earlier stalls — heavy concurrent I/O on
`/data` during the run would slow the sequential ZIP read that `unzip -p` depends on.

---

## 6. The redesign — seventeen chunks instead of one stream

The geometry made the fix obvious once the diagnosis was settled. `super` on this device is
`9,126,805,504` bytes, which is exactly `17 × 536,870,912` — seventeen 512 MiB slices, matching
the partition size with no remainder. The single stream was split at exactly that boundary, so
chunk *N* belongs at byte offset `N × 512 MiB` and no partial chunk exists anywhere.

Host-side, each slice is produced with `dd bs=1M skip=N*512 count=512 | zstd -19 -q`, using only
`-19` — no `--ultra`, no `--long` — so decoder window memory stays inside what a recovery
ramdisk can hold. The seventeen members total 6,197,576,444 bytes against 6,197,015,876 for the
old single stream: the price of per-chunk progress and recoverability is about 560 KB of extra
compression overhead, which is the best trade in the whole package. The legacy single-stream
member was moved to `work/pack/legacy/super.img.zst` rather than deleted; it still hashes
`420d7111789ae940a4874fc5bfa96e72e82e05efe3c248fe82e04c56731953a7` and is kept only for
reference.

In recovery, each chunk is one self-contained operation:

```
unzip -p "$ZIPFILE" images/super/super.N.zst | zstd -d -c \
  | dd of=/dev/block/by-name/super bs=4M seek=$((N * 128)) conv=fsync
```

`bs=4M seek=N*128` places the chunk at the correct offset without arithmetic errors, `conv=fsync`
forces each chunk to media before the next begins, and `zstd`'s exit status is captured to a
status file and checked, so a damaged or truncated chunk aborts the install instead of writing
garbage. There are no temporary files, no `/tmp` staging and no external-storage passthrough:
the pipeline goes ZIP to block device directly, as before, only in seventeen bounded steps.
Each step prints `[RUN] super chunk 07/17 (512 MiB @ 3072 MiB)` and then
`[OK] super chunk 07/17`, so the screen advances every ten to thirty seconds and the action
thread is never inside one eight-gigabyte call. `cust` keeps its single 796 MB stream, which is
about a minute, and now warns explicitly that it will take a while rather than failing silently.

Alongside the chunking, the installer was rewritten for observability because silence had been
the core failure mode. A plain ASCII banner states the no-wipe, no-fastboot, no-auto-reboot
policy; steps are numbered `STEP 01/08` through `STEP 08/08` with `[RUN]`, `[OK]` and `[WARN]`
prefixes; an elapsed timer derived from `/proc/uptime` prints at the end; and the run closes with
a completion box carrying the chunk count and duration. No ANSI escapes are used anywhere, since
recovery terminals and adb captures both mangle them. The manifest contract changed from eight
entries to twenty-four: the four small raw images, the `cust` raw hash key and `cust.img.zst`,
the `super` raw hash key, and the seventeen chunk members. The two raw keys for `cust` and
`super` are hash-only contract entries, not ZIP members — they document what the decompressed
content must hash to even though recovery never verifies them. `tools/make-v10-zip.sh` was
updated to build the chunk set, emit the twenty-four-line manifest, and prove on the host that
reassembling all seventeen chunks reproduces `01923d3c…`.

---

## 7. Validation of the final package

Nothing about rev5 was accepted on inspection. The checks, all reproducible:

- `sh -n` and `bash -n` both pass on `tools/update-binary`; eight step labels are present.
- Reassembling the seventeen chunks on the host yields
  `01923d3c82b965c50a8d73c391987d9a2d1602001d4a93190a91edc102dca820`, byte-identical to
  `work/pack/out/super.img`.
- End-to-end member checks against the raw image: `unzip -p … super.0.zst | zstd -d -c` hashes
  to `b80bfffb…`, matching the first 512 MiB of `super.img`; `super.16.zst` hashes to `9acca8e8…`,
  matching the slice at offset 8,192 MiB. That proves both the member naming and the offset
  arithmetic at the extremes, not just the middle.
- The chunk-index logic was simulated against the real manifest before flashing: `CHUNKS=17`,
  `MAXIDX=16`, contiguous, offsets 0 / 512 / 8,192 MiB as expected. This simulation caught a
  genuine bug — an `awk` field split that returned `0` for every index and would have aborted
  the install with "chunk set incomplete". The parser was rewritten to strip the path with
  `sub()` rather than rely on `-F`, and the fix was verified before the ZIP was rebuilt.
- `sha256sum -c --ignore-missing` on the in-ZIP manifest passes for every present member;
  `zip -T` passes; `unzip -l` shows 35 files and exactly 17 `images/super/*.zst` members, with
  no raw `images/cust.img` and no raw `images/super.img` inside the archive.
- In-ZIP artifacts re-hashed after packaging: installer `7969b00a…`, manifest `1c727ff5…`.

Final artifact: `work/pack/ColorOS-17-Starlight-V10.zip`, `6,694,993,993` bytes,
SHA256 `d685c64652c570fd8afd854b427d8ab59cada08e0db26aa7d67625a36f932c9a`.

---

## 8. The live install

The rev5 package was pushed and installed from the OrangeFox GUI, and it worked: the chunked
write completed, all eight steps finished, and V10 booted through to the launcher. This is the
first V10 build in the sequence that both installed and booted, and it is the current live ROM.

Two details are worth recording for the future repack. First, the install succeeded with the
same tools and the same platform as the three failures, which confirms the diagnosis was
correct: the difference was the delivery shape, not the payload. Second, the earlier on-device
ZIP had been truncated to `538,443,773` bytes, so the push of the full 6.69 GB package was
itself a required repair step — a future packaging run must verify the on-device copy's SHA256
before install rather than assuming a previous push is intact.

The chunk layout now shipped is coupled to two constants that must not drift: `CHUNK_MIB=512` in
the installer and the exact 17 × 512 MiB geometry of `super`. Any future super image that is not
a multiple of 512 MiB needs a remainder chunk and a matching manifest regeneration, or the last
slice will silently under-write.

---

## 9. Post-boot SELinux enforcing trial

With V10 running, the next question was whether the port could hold enforcing. The first test
was wrong in a way worth documenting. `logs/v10-enforcing-live-test.txt` shows the sequence:
`GETENFORCE=Permissive` before, `setenforce 1` returning 0, `ENFORCE_NOW=1` confirmed, and then
at the very first sample — `[1]` — the script declared "instability detected" and reverted. The
sample line shows why: the shell pattern intended to detect a missing launcher matched the
launcher's own `mCurrentFocus` string, so a healthy focus window was read as failure. The AVC
counter in that same sample was zero, and remained zero. The test was measuring its own pattern
bug, and the revert was a false positive.

The corrected run, `logs/v10-enforcing-live-test-2.txt`, fixed both the pattern and the duration:
ninety seconds of sampling at roughly five-second intervals, with the AVC baseline captured
first (`avc_baseline=0`) and root confirmed as `context=u:r:ksu:s0`, i.e. KernelSU-provided root.
The result looked like a clean pass by its own criteria: `avc_final=0`, `avc_delta=0`,
`RESULT: STABLE 90s`, `final_getenforce=Enforcing`. On the numbers alone, enforcing held.

The device disagreed. Samples `[1]` through `[3]` show
`mCurrentFocus=Window{31798df u0 com.android.launcher/com.android.launcher.Launcher}` — the
launcher focused and healthy. From `[4]` onward the focus is `null` for fifteen consecutive
samples, through the end of the run. The launcher had gone away while the test was still
reporting stability, which is precisely the owner's black screen. Live `logcat` at the time
showed two distinct faults: SystemUI's RenderThread crashing in a loop with
`EGL_NOT_INITIALIZED`, and `org.lunaris.dolby` emitting `AudioEffect: set/get parameter error`.
In other words, the port's graphics stack could not initialise its EGL surface under enforcing,
and the Dolby audio effect path was being denied parameter access. Neither fault produced an
`avc: denied` line, which is the important lesson: on this build, enforcement failures surface
as `EGL_NOT_INITIALIZED` and audio-effect parameter errors, not as audit records. The AVC
counter was not a useful health signal at all.

The response was to revert to Permissive immediately, and the device recovered. The interim
conclusion is firm: **enforcing is not safe on V10 as it stands.** A future attempt needs three
things this trial did not have — a focus/window-based liveness check instead of an AVC check,
`logcat` monitoring for `EGL_NOT_INITIALIZED` and `AudioEffect` errors during the run, and an
automatic revert triggered by either, not by sample counts alone. It also needs the actual
root causes fixed rather than tolerated: the EGL surface creation path and the Dolby effect
parameter permissions, both of which are port defects that enforcing merely exposes.

This has a direct consequence for the new delivery model in the next section: a shipped ROM
cannot rely on permissive as a permanent crutch if it is going to be repacked and shared, so
these two defects belong on the native fix list, not the module list.

---

## 10. Current vision and what it changes for engineering

There will be no V11. The live V10 installation is the product now: work continues against the
running system, and the packaged ROM will be produced later by capturing what the live system
has become. That inverts the workflow the earlier revisions assumed. Previously a change meant
editing host-side staging, rebuilding a ZIP, pushing, and flashing. Now a change means modifying
the live system, proving it on the live system, and only then deciding how it gets baked into
images so that a future repack reproduces it.

KernelSU stays, but strictly as a live working tool: root for debugging, log capture, and
iterating on fixes. It is not part of the shipped design. Any fix that matters must be native —
baked into the relevant image, a resource overlay, or a config under the correct partition —
and must not depend on a KSU module, an LSPosed module, or any runtime injection that a clean
flash would not reproduce. A repack that silently depends on a module loaded from `/data` is a
repack that will fail for the next person who flashes it.

The practical implication is that every live fix needs a written record of three things: what
file on which partition changed, how to verify it without root, and how to bake it into a
future image. The hash-and-manifest discipline used for the four ZIP revisions carries over
directly — a baked fix is only real if its artifact hash is recorded and checkable after a
repack.

---

## 11. Consolidated risk register

1. **No on-device super verification.** By design there is no 9.1 GB readback after writing.
   A bad super manifests at boot, not in recovery. Host-side reassembly and per-chunk hashes
   are the only proof, and they were correct for this build.
2. **Interrupted super writes need a full re-run.** A reboot mid-write leaves `super` partially
   written. Recovery is a complete install, which rewrites all seventeen chunks from offset 0;
   it is safe, but it is not resumable.
3. **`cust` is still one monolithic 796 MB stream**, about a minute of silence. If it ever
   stalls the way `super` did, it needs the same chunking treatment.
4. **Enforcing is unsafe.** Documented above: EGL initialisation failure in SystemUI and Dolby
   effect parameter errors, with zero AVC records. Any re-attempt requires focus-based liveness
   checks and logcat fault detection with automatic revert.
5. **Existing patches were validated under Permissive**, so anything that silently relies on a
   denial being ignored may break under enforcement later — and cannot be assumed safe now.
6. **On-device ZIP integrity is not guaranteed** after a failed push; the 538 MB truncation
   proved that. Always hash the pushed file before installing.
7. **Chunk layout is hard-coded** to 512 MiB and to a super size that is an exact multiple of
   it. Changing either without regenerating the manifest and rerunning the offset simulation
   silently corrupts the tail of the partition.
8. **Recovery logs are lost on hard reset.** If a future install stalls, capture
   `/tmp/recovery.log` over adb *before* rebooting, or the evidence vanishes with the session.

---

## 12. Evidence index

Host-side reports (this session): `logs/v10-installer-fix.md`,
`logs/v10-installer-speed-fix.md`, `logs/v10-installer-nofreeze-fix.md`,
`logs/v10-super-chunk-installer-fix.md`.
Diagnostics: `logs/v10-super-write-freeze-diagnostics.txt`,
`logs/v10-super-freeze-last_log.txt`, `logs/v10-super-freeze-log2.txt`,
`logs/v10-frozen-flash-assessment.md`.
Post-boot and SELinux: `logs/v10-postboot-live.txt`, `logs/v10-enforcing-live-test.txt`,
`logs/v10-enforcing-live-test-2.txt`.
State: `STATE-v10-installer-fix.md` (append-only revision log).
Artifacts: `work/pack/ColorOS-17-Starlight-V10.zip` (`d685c646…`),
`work/pack/out/super.img` (`01923d3c…`), `work/pack/legacy/super.img.zst` (`420d7111…`),
`work/pack/SHA256SUMS.planned`, `tools/update-binary` (`7969b00a…`),
`tools/make-v10-zip.sh`, `work/pack/zip-stage/` (`META-INF`, `bin/android/zstd`,
`images/{boot,dtbo,vbmeta,vbmeta_system}.img`, `images/cust.img.zst`, seventeen
`images/super/*.zst`, `SHA256SUMS`).

---

## 13. Next steps, in order

First, record the live-system state as it exists now — what was modified on which partition
since the successful boot, verified by hash — because that snapshot is the base for the future
repack and it will not be reproducible later from memory. Second, turn the two enforcement
defects into native fixes and verify them in Permissive before attempting enforcing again. Third,
when the repack happens, regenerate the manifest, rerun the chunk and offset simulation, and
verify the pushed
artifact's hash before any install. Nothing in this report authorises a flash: the device is
live, the ROM boots, and the next action is documentation and native fixes, not another
recovery session.
