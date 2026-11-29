package com.google.android.material.datepicker;

import android.os.SystemClock;
import com.heytap.msp.okipc.client.IPCClient;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5518a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f5519b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i(Object obj, int i9, long j2) {
        this.f5518a = i9;
        this.c = obj;
        this.f5519b = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5518a) {
            case 0:
                j jVar = (j) this.c;
                jVar.f5521a.setError(String.format(jVar.d, kotlin.reflect.w.p(this.f5519b)));
                jVar.a();
                break;
            default:
                try {
                    if (SystemClock.elapsedRealtime() - ((sa.d) this.c).d >= this.f5519b) {
                        com.oplus.drs.rom.sdk.comm.log.c.e("IPCClientManager", "idle timeout reached (%d min), unbind", Integer.valueOf(((sa.d) this.c).c));
                        IPCClient iPCClient = ((sa.d) this.c).f13053b;
                        if (iPCClient != null) {
                            com.oplus.drs.rom.sdk.comm.log.c.e("IPCClientManager", "unbind, result = " + iPCClient.unbind(), new Object[0]);
                        }
                    }
                } catch (Throwable th) {
                    com.oplus.drs.rom.sdk.comm.log.c.c("IPCClientManager", "idle unbind task exception", th, new Object[0]);
                }
                break;
        }
    }
}
