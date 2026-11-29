package com.oplus.drs.track.legacy;

import androidx.lifecycle.r0;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            r0.f1845h.f1849f.a(new LegacyDrainBootstrap$2$1());
            com.oplus.drs.rom.sdk.comm.log.c.e("LegacyDrainBootstrap", "ensureLifecycleHookRegistered: ok", new Object[0]);
        } catch (Throwable th) {
            com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "ensureLifecycleHookRegistered failed", th, new Object[0]);
        }
    }
}
