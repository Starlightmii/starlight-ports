package com.oplus.drs.track.legacy;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.w;
import androidx.lifecycle.y;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class LegacyDrainBootstrap$2$1 implements w {
    @Override // androidx.lifecycle.w
    public final void onStateChanged(y yVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
            Iterator it = d.f7857a.values().iterator();
            while (it.hasNext()) {
                try {
                    ((g) it.next()).a("background", true);
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "lifecycle hook: onHostAppBackgrounded failed", th, new Object[0]);
                }
            }
            return;
        }
        if (lifecycle$Event == Lifecycle$Event.ON_START) {
            Iterator it2 = d.f7857a.values().iterator();
            while (it2.hasNext()) {
                try {
                    ((g) it2.next()).a("foreground", false);
                } catch (Throwable th2) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "lifecycle hook: onHostAppForegrounded failed", th2, new Object[0]);
                }
            }
        }
    }
}
