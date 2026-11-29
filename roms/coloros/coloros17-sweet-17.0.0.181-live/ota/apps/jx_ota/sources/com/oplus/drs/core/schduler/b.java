package com.oplus.drs.core.schduler;

import android.content.Context;
import ja.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f7524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f7525b;
    public final /* synthetic */ c c;

    public b(c cVar, long j2, Context context) {
        this.c = cVar;
        this.f7524a = j2;
        this.f7525b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UploadJobScheduler$Backend uploadJobScheduler$Backend = this.c.f7533j;
        UploadJobScheduler$Backend uploadJobScheduler$Backend2 = UploadJobScheduler$Backend.THREAD;
        if (uploadJobScheduler$Backend == uploadJobScheduler$Backend2 && this.f7524a == this.c.f7531h.get()) {
            long jH = this.c.h(this.f7525b);
            long jMax = Math.max(180000L, ((e) this.c.d.get()).a(jH));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(this.c.f7526a);
            sb2.append(" triggered, next=");
            this.c.getClass();
            sb2.append(c.f(jMax));
            sb2.append(", base=");
            this.c.getClass();
            sb2.append(c.f(jH));
            sb2.append(", ");
            sb2.append(this.c.g());
            sb2.append(", policy=");
            sb2.append(d.a());
            this.c.getClass();
            sb2.append(c.a(jH, jMax));
            v8.d.j("UploadJobScheduler", sb2.toString());
            this.c.i(this.f7525b, "thread");
            if (this.c.f7533j == uploadJobScheduler$Backend2 && this.f7524a == this.c.f7531h.get()) {
                this.c.k(this.f7525b, "loop", jMax);
            }
        }
    }
}
