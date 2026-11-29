package com.oplus.drs.core.upload.gate;

import android.content.Context;
import android.os.SystemClock;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.base.util.Consumer;
import com.oplus.drs.core.monitor.IMonitor$RestrictionLevel;
import com.oplus.drs.core.upload.upload.ChannelType;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile n f7605f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f7606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k9.a f7607b;
    public final te.a c;
    public final g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList f7608e = new CopyOnWriteArrayList();

    public n(Context context) {
        u9.c cVar;
        this.f7606a = new a(context);
        k9.a aVar = new k9.a(13);
        this.f7607b = aVar;
        te.a aVar2 = new te.a(13);
        this.c = aVar2;
        ChannelMode channelMode = q8.a.c;
        ChannelMode channelMode2 = ChannelMode.STANDALONE;
        g gVar = new g(channelMode == channelMode2);
        this.d = gVar;
        l lVar = new l(this, 0);
        gVar.f7594k = aVar;
        gVar.f7595l = aVar2;
        gVar.f7596m = lVar;
        k9.a aVar3 = gVar.f7594k;
        te.a aVar4 = gVar.f7595l;
        if (aVar3 == null || aVar4 == null) {
            v8.d.k("EnvRecoveryDetector", "reset: gates not configured");
        } else {
            long jUptimeMillis = SystemClock.uptimeMillis();
            boolean zE = v8.i.e();
            boolean z10 = te.a.k(false).f7597a;
            boolean z11 = te.a.k(true).f7597a;
            gVar.f7590g.set(new e(zE, z10, z11, jUptimeMillis, jUptimeMillis, jUptimeMillis));
            boolean z12 = zE && z10;
            boolean z13 = zE && z11;
            synchronized (gVar.f7588e) {
                gVar.f7589f = EnvRecoveryDetector$State.IDLE;
                gVar.f7591h = z12;
                gVar.f7592i = z13;
                ScheduledFuture scheduledFuture = gVar.f7593j;
                if (scheduledFuture != null && !scheduledFuture.isDone()) {
                    gVar.f7593j.cancel(false);
                }
                gVar.f7593j = null;
            }
            v8.d.j("EnvRecoveryDetector", "reset: net=" + zE + ", restrictNormal=" + z10 + ", restrictRt=" + z11 + ", initialNormalOk=" + z12 + ", initialRtOk=" + z13);
        }
        v8.d.j("EnvRecoveryDetector", "configured with NetworkGate, PerformanceGate");
        v8.i.i(context, new m(this));
        if (q8.a.c != channelMode2 && (cVar = x8.b.f13585e) != null) {
            cVar.f13296e = new sc.c(this);
            cVar.b();
            cVar.f(cVar.e());
        }
        gVar.c(EnvRecoveryDetector$SignalType.NETWORK);
        v8.d.e("UploadGateFacade", "EnvRecoveryDetector initialized");
        v8.d.j("UploadGateFacade", "UploadGateFacade initialized");
    }

    public static n d(Context context) {
        if (f7605f == null) {
            synchronized (n.class) {
                try {
                    if (f7605f == null) {
                        f7605f = new n(context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7605f;
    }

    public final void a(Consumer consumer) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f7608e;
        if (copyOnWriteArrayList.contains(consumer)) {
            return;
        }
        copyOnWriteArrayList.add(consumer);
        v8.d.j("UploadGateFacade", "addEnvRecoveryListener: total=" + copyOnWriteArrayList.size());
    }

    public final boolean b() {
        if (!t8.a.a()) {
            v8.d.j("UploadGateFacade", "allowGetConfig: blocked by DrsNetPermissionGate, reason=" + t8.a.f13151b);
            return false;
        }
        h hVarA = this.f7606a.a();
        if (hVarA.f7597a) {
            return true;
        }
        v8.d.j("UploadGateFacade", "allowGetConfig: blocked by " + hVarA.c);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00cf  */
    public final h c(ChannelType channelType) {
        h hVarA;
        if (!t8.a.a()) {
            h hVarA2 = h.a("DrsNetPermissionGate", "not granted yet: " + t8.a.f13151b);
            v8.d.j("UploadGateFacade", "allowUpload[" + channelType + "]: " + hVarA2);
            return hVarA2;
        }
        h hVarA3 = this.f7606a.a();
        if (hVarA3.f7597a) {
            this.f7607b.getClass();
            boolean zE = v8.i.e();
            h hVar = h.d;
            hVarA3 = !zE ? h.a("Network", "network not ready") : hVar;
            if (hVarA3.f7597a) {
                this.c.getClass();
                if (q8.a.c == ChannelMode.STANDALONE) {
                    hVarA = hVar;
                } else {
                    boolean z10 = channelType == ChannelType.REALTIME;
                    IMonitor$RestrictionLevel iMonitor$RestrictionLevelR = te.a.r(z10);
                    if (iMonitor$RestrictionLevelR != IMonitor$RestrictionLevel.LOW) {
                        hVarA = h.a("Performance", "restrictionLevel=" + iMonitor$RestrictionLevelR + ", skipBattery=" + z10 + ", details=" + te.a.q());
                    } else {
                        hVarA = hVar;
                    }
                }
                if (hVarA.f7597a) {
                    v8.d.e("UploadGateFacade", "allowUpload[" + channelType + "]: PASS");
                    return hVar;
                }
                v8.d.j("UploadGateFacade", "allowUpload[" + channelType + "]: " + hVarA);
                return hVarA;
            }
            v8.d.j("UploadGateFacade", "allowUpload[" + channelType + "]: " + hVarA3);
        } else {
            v8.d.j("UploadGateFacade", "allowUpload[" + channelType + "]: " + hVarA3);
        }
        return hVarA3;
    }

    public final String e() {
        boolean zD;
        String str;
        String str2;
        StringBuilder sb2 = new StringBuilder("UploadGateFacade{\n  ");
        a aVar = this.f7606a;
        aVar.getClass();
        ChannelMode channelMode = q8.a.c;
        StringBuilder sb3 = new StringBuilder("BusinessRuleGate{mode=");
        sb3.append(channelMode);
        if (channelMode == ChannelMode.STANDALONE) {
            sb3.append(", enableNetRequest=");
            sb3.append(a.d());
        } else {
            boolean zF = v8.i.f();
            try {
                zD = v8.k.d();
            } catch (Throwable unused) {
                zD = false;
            }
            sb3.append(", isWifi=");
            sb3.append(zF);
            sb3.append(", isDomestic=");
            sb3.append(zD);
            sb3.append(", inNoBreakWindow=");
            com.oplus.drs.core.upload.c cVar = aVar.f7570b;
            sb3.append(cVar.a());
            sb3.append(", salesRestrictionReleased=");
            sb3.append(cVar.b(zD, zF));
            sb3.append(", ctaUeAllowed=");
            sb3.append(aVar.c());
        }
        sb3.append("}");
        sb2.append(sb3.toString());
        sb2.append("\n  ");
        this.f7607b.getClass();
        sb2.append("NetworkGate{networkReady=" + v8.i.e() + ", isWifi=" + v8.i.f() + "}");
        sb2.append("\n  ");
        this.c.getClass();
        if (q8.a.c != ChannelMode.STANDALONE) {
            str = "PerformanceGate{level=" + te.a.r(false) + ", levelSkipBattery=" + te.a.r(true) + ", details=" + te.a.q() + "}";
        } else {
            str = "PerformanceGate{skipped(STANDALONE)}";
        }
        sb2.append(str);
        sb2.append("\n  EnvRecoveryDetector: ");
        g gVar = this.d;
        synchronized (gVar.f7588e) {
            str2 = "EnvRecoveryDetector{standalone=" + gVar.d + ", state=" + gVar.f7589f + ", snapshot=" + ((e) gVar.f7590g.get()) + ", lastNormalOk=" + gVar.f7591h + ", lastRtOk=" + gVar.f7592i + "}";
        }
        sb2.append(str2);
        sb2.append("\n  envRecoveryListeners: ");
        sb2.append(this.f7608e.size());
        sb2.append("\n}");
        return sb2.toString();
    }
}
