package com.oplus.drs.track.routing.remote;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.oplus.drs.core.model.OTrackEvent;
import com.oplus.drs.core.model.TrackType;
import com.oplus.drs.rom.sdk.comm.DrsSdkCore;
import com.oplus.drs.rom.sdk.comm.e;
import com.oplus.drs.rom.sdk.comm.f;
import com.oplus.drs.rom.sdk.comm.strategy.IpcFailoverManager;
import com.oplus.drs.track.ITrackEventCallBack;
import hd.q;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.locks.LockSupport;
import jc.i;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.g0;
import kotlinx.coroutines.n1;
import kotlinx.coroutines.p0;
import ya.d;

/* JADX INFO: loaded from: classes.dex */
public class c extends com.oplus.drs.track.impl.b {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f7881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public e f7882p;

    public c(long j2) {
        super("DRSTrackImpl", j2);
        this.f7881o = j2;
    }

    public static boolean f(String str) {
        return str == null || str.length() == 0 || str.equals("0000");
    }

    @Override // com.oplus.drs.track.impl.b
    public final void d(i iVar) {
        a8.e.s();
        String strValueOf = String.valueOf(this.f7881o);
        ConcurrentHashMap concurrentHashMap = e.f7701b;
        e eVar = (e) concurrentHashMap.get(strValueOf);
        if (eVar == null) {
            synchronized (concurrentHashMap) {
                try {
                    eVar = (e) concurrentHashMap.get(strValueOf);
                    if (eVar == null) {
                        eVar = new e(strValueOf);
                        concurrentHashMap.put(strValueOf, eVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f7882p = eVar;
        f fVar = eVar.f7702a;
        synchronized (fVar) {
            try {
                if (fVar.f7712g) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRS_SDK_COMMON_DrsTrackImpl", "DrsSdk init done.", null, new Object[0]);
                } else {
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsTrackImpl", "start init DrsSdk, appId=%s", fVar.f7708a);
                    try {
                        fVar.f7709b = iVar;
                        fVar.c = new oa.b(a8.e.s(), fVar.f7708a, new d(), fVar.f7713h);
                        if (u4.d.Q(a8.e.s(), "ff_shared_ntp_in_sdk", true)) {
                            if (DrsSdkCore.isEnableNetRequest()) {
                                com.oplus.drs.base.ntp.b.f7378a.b();
                            } else {
                                com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsTrackImpl", "initClient: enableNetRequest=false, skip NTP request", new Object[0]);
                            }
                        }
                        com.oplus.drs.rom.sdk.comm.b appConfig = DrsSdkCore.getAppConfig();
                        fVar.f7711f = appConfig != null ? appConfig.f7697n : TrackType.OBUS;
                        fVar.d = new ya.c(a8.e.s(), fVar.f7708a, new d(), fVar.c, fVar.f7713h, fVar.f7711f);
                        fVar.f7710e = new q(a8.e.s(), fVar.f7708a, fVar.f7711f, fVar.c, new w9.a(fVar));
                        ScheduledExecutorService scheduledExecutorService = va.f.f13445h;
                        va.d.f13439a.e(a8.e.s(), fVar.f7708a);
                        fVar.f7712g = true;
                        com.oplus.drs.rom.sdk.comm.log.c.e("DRS_SDK_COMMON_DrsTrackImpl", "DrsSdk init success.", new Object[0]);
                    } catch (Exception e3) {
                        com.oplus.drs.rom.sdk.comm.log.c.c("DRS_SDK_COMMON_DrsTrackImpl", "DrsSdk inti failed", e3, new Object[0]);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ScheduledExecutorService scheduledExecutorService2 = va.f.f13445h;
        va.d.f13439a.e(a8.e.s(), String.valueOf(this.f7881o));
        androidx.view.b bVar = new androidx.view.b(this, 14);
        if (j.b(Looper.myLooper(), Looper.getMainLooper())) {
            bVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(bVar);
        }
    }

    @Override // com.oplus.drs.track.impl.b
    public final void e(OTrackEvent oTrackEvent, ITrackEventCallBack iTrackEventCallBack) {
        va.c cVar;
        va.c cVar2;
        int i9 = 5;
        boolean zIsForceStandaloneActive = IpcFailoverManager.isForceStandaloneActive(a8.e.s(), TrackType.OBUS);
        if (zIsForceStandaloneActive) {
            com.oplus.drs.rom.sdk.comm.log.c.g("DRSTrackImpl", "Force standalone active, use local IPC pipeline (sdk-comm + DrsCore) for event: " + oTrackEvent.getEventGroup() + '/' + oTrackEvent.getEventId(), null, new Object[0]);
        }
        if (!zIsForceStandaloneActive) {
            try {
                String strValueOf = oTrackEvent.app_id;
                if (strValueOf == null || strValueOf.length() == 0) {
                    strValueOf = String.valueOf(this.f7881o);
                    oTrackEvent.app_id = strValueOf;
                }
                String str = oTrackEvent.duid;
                com.oplus.drs.rom.sdk.comm.log.c.b("DRSTrackImpl", "obus prefilter check, appId=%s, group=%s, eventId=%s, duid=%s", strValueOf, oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), k9.a.f(str));
                ScheduledExecutorService scheduledExecutorService = va.f.f13445h;
                va.f fVar = va.d.f13439a;
                if (!fVar.l(strValueOf, oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), str)) {
                    com.oplus.drs.rom.sdk.comm.log.c.e("DRSTrackImpl", "Event filtered before sdk-comm, appId=%s, group=%s, eventId=%s, duid=%s", strValueOf, oTrackEvent.getEventGroup(), oTrackEvent.getEventId(), k9.a.f(str));
                    if (iTrackEventCallBack != null) {
                        String eventGroup = oTrackEvent.getEventGroup();
                        j.f(eventGroup, "oTrackEvent.eventGroup");
                        String eventId = oTrackEvent.getEventId();
                        j.f(eventId, "oTrackEvent.eventId");
                        iTrackEventCallBack.onTrackEvent(eventGroup, eventId, true);
                        return;
                    }
                    return;
                }
                boolean z10 = (TextUtils.isEmpty(strValueOf) || (cVar = (va.c) fVar.f13446a.get(strValueOf)) == null || !cVar.f13428k) ? false : true;
                if (u4.d.Q(a8.e.s(), "ff_sdk_rt_direct_ipc", true) && z10) {
                    String eventGroup2 = oTrackEvent.getEventGroup();
                    String eventId2 = oTrackEvent.getEventId();
                    if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(eventGroup2) && !TextUtils.isEmpty(eventId2) && (cVar2 = (va.c) fVar.f13446a.get(strValueOf)) != null && cVar2.f13427j != null) {
                        va.e eVar = (va.e) cVar2.f13427j.get(va.f.b(eventGroup2, eventId2));
                        if (eVar != null && eVar.c == 2) {
                            com.oplus.drs.rom.sdk.comm.log.c.e("DRSTrackImpl", "RT direct send, appId=%s, group=%s, eventId=%s", strValueOf, oTrackEvent.getEventGroup(), oTrackEvent.getEventId());
                            e eVar2 = this.f7882p;
                            if (eVar2 != null) {
                                eVar2.a(oTrackEvent, new a8.d(i9, iTrackEventCallBack, oTrackEvent));
                                return;
                            } else {
                                j.n("drsTrack");
                                throw null;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "commitData failed in standalone mode, fallback to direct", th, new Object[0]);
                oTrackEvent.pkgName = a8.e.s().getPackageName();
                oTrackEvent.app_id = String.valueOf(this.f7881o);
                try {
                    Context contextS = a8.e.s();
                    String str2 = oTrackEvent.duid;
                    if (str2 == null || str2.length() == 0) {
                        oTrackEvent.duid = com.oplus.drs.rom.sdk.comm.util.c.e(contextS);
                    }
                    String str3 = oTrackEvent.ouid;
                    if (str3 == null || str3.length() == 0) {
                        oTrackEvent.ouid = com.oplus.drs.rom.sdk.comm.util.c.h(contextS);
                    }
                    if (f(oTrackEvent.duid) || f(oTrackEvent.ouid)) {
                        com.oplus.drs.rom.sdk.comm.util.c.d(contextS);
                        if (f(oTrackEvent.duid)) {
                            oTrackEvent.duid = com.oplus.drs.rom.sdk.comm.util.c.e(contextS);
                        }
                        if (f(oTrackEvent.ouid)) {
                            oTrackEvent.ouid = com.oplus.drs.rom.sdk.comm.util.c.h(contextS);
                        }
                    }
                } catch (Throwable th2) {
                    com.oplus.drs.rom.sdk.comm.log.c.g("DRSTrackImpl", "fillDeviceIds failed: " + th2.getMessage(), null, new Object[0]);
                }
                com.oplus.drs.core.rt.c cVar3 = new com.oplus.drs.core.rt.c(5, oTrackEvent, iTrackEventCallBack);
                k9.a.k().getClass();
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(oTrackEvent);
                k9.a.p(arrayList, cVar3);
                return;
            }
        }
        e eVar3 = this.f7882p;
        if (eVar3 != null) {
            eVar3.f7702a.a(oTrackEvent, new b(oTrackEvent, iTrackEventCallBack));
        } else {
            j.n("drsTrack");
            throw null;
        }
    }

    @Override // com.oplus.drs.track.ITrackApi
    public final void flush() throws Throwable {
        p0 p0VarA;
        kotlin.coroutines.i iVarH;
        if (!this.d) {
            com.oplus.drs.rom.sdk.comm.log.c.c("DRSTrackImpl", "DrsSdk not init, init() first", null, new Object[0]);
            return;
        }
        com.oplus.drs.rom.sdk.comm.log.c.e("DRSTrackImpl", "force upload data.", new Object[0]);
        RemoteTrackApiImpl$flush$1 remoteTrackApiImpl$flush$1 = new RemoteTrackApiImpl$flush$1(this, null);
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Thread threadCurrentThread = Thread.currentThread();
        kotlin.coroutines.d dVar = kotlin.coroutines.d.f10886a;
        kotlin.coroutines.e eVar = (kotlin.coroutines.e) emptyCoroutineContext.get(dVar);
        if (eVar == null) {
            p0VarA = n1.a();
            iVarH = a0.h(emptyCoroutineContext, emptyCoroutineContext.plus(p0VarA), true);
            ag.e eVar2 = g0.f11138a;
            if (iVarH != eVar2 && iVarH.get(dVar) == null) {
                iVarH = iVarH.plus(eVar2);
            }
        } else {
            if (eVar instanceof p0) {
            }
            p0VarA = (p0) n1.f11192a.get();
            iVarH = a0.h(emptyCoroutineContext, emptyCoroutineContext, true);
            ag.e eVar3 = g0.f11138a;
            if (iVarH != eVar3 && iVarH.get(dVar) == null) {
                iVarH = iVarH.plus(eVar3);
            }
        }
        kotlinx.coroutines.c cVar = new kotlinx.coroutines.c(iVarH, threadCurrentThread, p0VarA);
        CoroutineStart.DEFAULT.invoke(remoteTrackApiImpl$flush$1, cVar, cVar);
        p0 p0Var = cVar.f11002e;
        if (p0Var != null) {
            int i9 = p0.f11202f;
            p0Var.r(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jV = p0Var != null ? p0Var.v() : Long.MAX_VALUE;
                if (cVar.s()) {
                    if (p0Var != null) {
                        int i10 = p0.f11202f;
                        p0Var.m(false);
                    }
                    Object objV = a0.v(c1.f11004a.get(cVar));
                    kotlinx.coroutines.q qVar = objV instanceof kotlinx.coroutines.q ? (kotlinx.coroutines.q) objV : null;
                    if (qVar != null) {
                        throw qVar.f11206a;
                    }
                    return;
                }
                LockSupport.parkNanos(cVar, jV);
            } catch (Throwable th) {
                if (p0Var != null) {
                    int i11 = p0.f11202f;
                    p0Var.m(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        cVar.A(interruptedException);
        throw interruptedException;
    }
}
