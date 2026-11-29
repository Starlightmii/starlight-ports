package com.oplus.drs.track.legacy;

import com.oplus.drs.base.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Consumer {
    @Override // com.oplus.drs.base.util.Consumer
    public final void accept(Object obj) {
        com.oplus.drs.core.upload.gate.f fVar = (com.oplus.drs.core.upload.gate.f) obj;
        for (g gVar : d.f7857a.values()) {
            try {
                String str = fVar.f7585b;
                gVar.getClass();
                gVar.a("envRecovered:" + str, true);
            } catch (Throwable th) {
                com.oplus.drs.rom.sdk.comm.log.c.g("LegacyDrainBootstrap", "env observer: onEnvRecovered failed", th, new Object[0]);
            }
        }
    }
}
