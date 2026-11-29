package com.oplus.drs.core.rt;

import b9.e;
import java.util.ArrayList;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f7516b;

    public /* synthetic */ a(String str, int i9) {
        this.f7515a = i9;
        this.f7516b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        switch (this.f7515a) {
            case 0:
                try {
                    e eVar = x8.b.c;
                    if (eVar != null) {
                        eVar.d();
                        String str2 = this.f7516b;
                        if (str2 != null) {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(str2);
                            x8.b.c.c(arrayList);
                        }
                    }
                } catch (Throwable th) {
                    d.d(5, "RtIngestWorker", "triggerConfigCheckAsync run failed", th);
                    return;
                }
                break;
            default:
                try {
                    x8.b.g();
                    com.oplus.drs.base.ntp.b.f7378a.b();
                    if (x8.b.c != null && (str = this.f7516b) != null && !str.isEmpty()) {
                        ArrayList arrayList2 = new ArrayList(1);
                        arrayList2.add(str);
                        x8.b.c.c(arrayList2);
                        break;
                    }
                } catch (Throwable th2) {
                    d.d(4, "DrsCore", "net gate bootstrap catch-up failed", th2);
                }
                break;
        }
    }
}
