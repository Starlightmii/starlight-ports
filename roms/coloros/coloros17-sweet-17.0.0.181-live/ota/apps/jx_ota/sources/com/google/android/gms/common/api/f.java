package com.google.android.gms.common.api;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import com.google.android.gms.common.internal.ConnectionTelemetryConfiguration;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import g4.q;
import g4.s;
import g4.u;
import g4.x;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f5038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5039b;
    public final com.oplus.drs.core.rt.c c;
    public final b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final g4.a f5040e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Looper f5041f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f5042g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final q f5043h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final i6.e f5044i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final g4.e f5045j;

    public f(Context context, com.oplus.drs.core.rt.c cVar, b bVar, e eVar) {
        i4.l.e(context, "Null context is not permitted.");
        i4.l.e(cVar, "Api must not be null.");
        i4.l.e(eVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        i4.l.e(applicationContext, "The provided context did not have an application context.");
        this.f5038a = applicationContext;
        String attributionTag = context.getAttributionTag();
        this.f5039b = attributionTag;
        this.c = cVar;
        this.d = bVar;
        this.f5041f = eVar.f5037b;
        this.f5040e = new g4.a(cVar, bVar, attributionTag);
        this.f5043h = new q(this);
        g4.e eVarE = g4.e.e(applicationContext);
        this.f5045j = eVarE;
        this.f5042g = eVarE.f9098h.getAndIncrement();
        this.f5044i = eVar.f5036a;
        com.google.android.gms.internal.common.f fVar = eVarE.f9103m;
        fVar.sendMessage(fVar.obtainMessage(7, this));
    }

    public final sd.a a() {
        sd.a aVar = new sd.a();
        Set setEmptySet = Collections.emptySet();
        if (((k.c) aVar.f13067a) == null) {
            aVar.f13067a = new k.c(0);
        }
        ((k.c) aVar.f13067a).addAll(setEmptySet);
        Context context = this.f5038a;
        aVar.c = context.getClass().getName();
        aVar.f13068b = context.getPackageName();
        return aVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0056  */
    public final a5.i b(int i9, g4.j jVar) {
        s sVar;
        a5.c cVar = new a5.c();
        g4.e eVar = this.f5045j;
        eVar.getClass();
        int i10 = jVar.c;
        com.google.android.gms.internal.common.f fVar = eVar.f9103m;
        a5.i iVar = cVar.f142a;
        if (i10 != 0) {
            if (eVar.a()) {
                RootTelemetryConfiguration rootTelemetryConfiguration = i4.c.a().f9748a;
                g4.a aVar = this.f5040e;
                boolean z10 = true;
                if (rootTelemetryConfiguration != null) {
                    if (rootTelemetryConfiguration.f5101b) {
                        g4.n nVar = (g4.n) eVar.f9100j.get(aVar);
                        if (nVar != null) {
                            c cVar2 = nVar.f9112b;
                            if (cVar2 instanceof com.google.android.gms.common.internal.b) {
                                com.google.android.gms.common.internal.b bVar = (com.google.android.gms.common.internal.b) cVar2;
                                if (bVar.f5124u == null || bVar.f()) {
                                    z10 = rootTelemetryConfiguration.c;
                                } else {
                                    ConnectionTelemetryConfiguration connectionTelemetryConfigurationA = s.a(nVar, bVar, i10);
                                    if (connectionTelemetryConfigurationA != null) {
                                        nVar.f9120l++;
                                        z10 = connectionTelemetryConfigurationA.c;
                                    }
                                }
                            }
                        } else {
                            z10 = rootTelemetryConfiguration.c;
                        }
                    }
                    sVar = null;
                }
                sVar = new s(eVar, i10, aVar, z10 ? System.currentTimeMillis() : 0L, z10 ? SystemClock.elapsedRealtime() : 0L);
            } else {
                sVar = null;
            }
            if (sVar != null) {
                fVar.getClass();
                a5.h hVar = new a5.h(fVar, 1);
                iVar.getClass();
                iVar.f153b.f(new a5.f(hVar, sVar));
                synchronized (iVar.f152a) {
                    try {
                        if (iVar.c) {
                            iVar.f153b.g(iVar);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        fVar.sendMessage(fVar.obtainMessage(4, new u(new x(i9, jVar, cVar, this.f5044i), eVar.f9099i.get(), this)));
        return iVar;
    }
}
