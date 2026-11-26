---
name: termux-ssh
description: Connect to the Starlight Android test phone over Termux OpenSSH, run root commands, transfer files, and teach the user how to set up SSH in Termux. Use for device access, logs, screenshots, and remote testing.
---

# Termux SSH

## Current connection

The phone runs Termux OpenSSH on port `8022`. The current login is
`u0_a280@10.96.59.124` with the host key at
`~/.ssh/id_ed25519_termux`. The IP and username can change after a Termux
reinstall, Wi-Fi change, or reboot; verify them on the phone first.

Full non-interactive command:

```sh
ssh -p 8022 -i ~/.ssh/id_ed25519_termux -o BatchMode=yes -o ConnectTimeout=10 u0_a280@10.96.59.124
```

Run a root command:

```sh
ssh -p 8022 -i ~/.ssh/id_ed25519_termux -o BatchMode=yes u0_a280@10.96.59.124 "su -c 'id'"
```

Useful fixed values:

```sh
PHONE=u0_a280@10.96.59.124
PORT=8022
KEY=~/.ssh/id_ed25519_termux
ssh -p "$PORT" -i "$KEY" -o BatchMode=yes "$PHONE"
```

If the host key changes after a flash:

```sh
ssh-keygen -R '[10.96.59.124]:8022'
```

## Setup for the user

1. Install Termux from F-Droid or the Termux GitHub releases. Do not use the
   old Play Store build.
2. On the phone, run:

```sh
pkg update && pkg upgrade -y
pkg install openssh
```

3. Set a login password if password auth is wanted:

```sh
passwd
```

4. Start the SSH server and keep Termux awake:

```sh
sshd
termux-wake-lock
```

5. Find the phone's Wi-Fi IP:

```sh
ip -4 addr show wlan0
```

6. From the computer, connect on the same Wi-Fi/LAN:

```sh
ssh -p 8022 u0_a280@PHONE_IP
```

7. Recommended key login:

```sh
ssh-keygen -t ed25519 -f ~/.ssh/id_ed25519_termux
ssh-copy-id -p 8022 -i ~/.ssh/id_ed25519_termux.pub u0_a280@PHONE_IP
```

If `ssh-copy-id` is unavailable, append the public key on the phone to
`~/.ssh/authorized_keys` and set `chmod 700 ~/.ssh` and
`chmod 600 ~/.ssh/authorized_keys`.

8. Root access is separate from SSH. Install and grant root in the phone's
   root manager, then test:

```sh
su -c id
```

`sshd` must be started again after Termux is killed or the phone reboots. Check
with `pgrep -a sshd`; restart with `pkill sshd; sshd`.

## File transfer and root files

Termux can write to shared storage but not usually to `/data/local/tmp`.
Upload to `/sdcard/Download`, then copy as root:

```sh
scp -P 8022 -i ~/.ssh/id_ed25519_termux ./local-file u0_a280@10.96.59.124:/sdcard/Download/
ssh -p 8022 -i ~/.ssh/id_ed25519_termux u0_a280@10.96.59.124 "su -c 'cp /sdcard/Download/local-file /data/local/tmp/'"
```

Pull a root-only file through `su`:

```sh
ssh -p 8022 -i ~/.ssh/id_ed25519_termux u0_a280@10.96.59.124 "su -c 'cat /path/to/root-file'" > ./root-file
```

## Rules

- Use the phone only on a trusted LAN; do not expose port `8022` to the
  internet.
- Never commit the private key or `authorized_keys`.
- Never use fastboot on this device without explicit user approval.
- Do not reboot, wipe, or flash unless the user asked for it.
- Quote the remote command carefully: `ssh ... "su -c 'command'"`.
- For screenshots or binary output, write with `su` then stream it back with
  `su -c 'cat ...'`.
