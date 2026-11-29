package x8;

import a2.k;
import android.content.Context;
import android.text.TextUtils;
import androidx.emoji2.text.n;
import b9.e;
import com.coui.appcompat.progressbar.o;
import com.oplus.drs.base.ChannelMode;
import com.oplus.drs.core.db.service.i;
import com.oplus.drs.core.db.service.t;
import com.oplus.drs.core.net.request.ConfigQueryRequest;
import com.oplus.drs.core.reconciliation.DebugHelperReceiver;
import com.oplus.drs.core.upload.upload.ChannelTaskTriggerReason;
import com.oplus.drs.core.upload.upload.ChannelType;
import com.oplus.drs.core.upload.upload.l;
import com.oplus.drs.core.upload.upload.p;
import com.oplus.ota.opex.h;
import com.oplus.ota.shelf.s;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.reflect.w;
import ta.d;
import u9.c;
import v8.j;
import z8.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ra.a f13583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static nd.b f13584b;
    public static e c;
    public static f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static c f13585e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static h f13586f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static n9.b f13587g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile ea.b f13588h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicBoolean f13589i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final d f13590j = new d();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f13591k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicBoolean f13592l = new AtomicBoolean(false);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicBoolean f13593m = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicBoolean f13594n = new AtomicBoolean(false);

    public static void a(String str, String str2) {
        try {
            Context context = q8.a.f12648b;
            if (context == null) {
                return;
            }
            boolean z10 = false;
            if ((str == null || str.length() < 10 || "0000".equals(str)) ? false : true) {
                j8.b.w(str);
                j.a(context, str);
            }
            if (str2 != null && str2.length() >= 10 && !"0000".equals(str2)) {
                z10 = true;
            }
            if (z10) {
                j.b(context, str2);
            }
        } catch (Throwable th) {
            v8.d.d(5, "DrsCore", "cacheDeviceIds error", th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c9 A[Catch: all -> 0x0016, TryCatch #2 {, blocks: (B:4:0x0004, B:6:0x000d, B:11:0x0019, B:17:0x0077, B:20:0x0081, B:29:0x0098, B:30:0x0099, B:34:0x00d0, B:40:0x00e5, B:42:0x0108, B:43:0x010d, B:46:0x012e, B:55:0x0140, B:56:0x0141, B:59:0x0147, B:68:0x0159, B:69:0x015a, B:71:0x018c, B:73:0x01a3, B:72:0x0192, B:37:0x00d9, B:39:0x00df, B:33:0x00c9, B:16:0x006f, B:21:0x0082, B:23:0x0086, B:26:0x0095, B:60:0x0148, B:62:0x014c, B:65:0x0156, B:47:0x012f, B:49:0x0133, B:52:0x013d, B:12:0x005c), top: B:83:0x0004, inners: #0, #1, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0108 A[Catch: all -> 0x0016, TryCatch #2 {, blocks: (B:4:0x0004, B:6:0x000d, B:11:0x0019, B:17:0x0077, B:20:0x0081, B:29:0x0098, B:30:0x0099, B:34:0x00d0, B:40:0x00e5, B:42:0x0108, B:43:0x010d, B:46:0x012e, B:55:0x0140, B:56:0x0141, B:59:0x0147, B:68:0x0159, B:69:0x015a, B:71:0x018c, B:73:0x01a3, B:72:0x0192, B:37:0x00d9, B:39:0x00df, B:33:0x00c9, B:16:0x006f, B:21:0x0082, B:23:0x0086, B:26:0x0095, B:60:0x0148, B:62:0x014c, B:65:0x0156, B:47:0x012f, B:49:0x0133, B:52:0x013d, B:12:0x005c), top: B:83:0x0004, inners: #0, #1, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x012c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0133 A[Catch: all -> 0x013b, TryCatch #4 {all -> 0x013b, blocks: (B:47:0x012f, B:49:0x0133, B:52:0x013d), top: B:86:0x012f, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0141 A[Catch: all -> 0x0016, TryCatch #2 {, blocks: (B:4:0x0004, B:6:0x000d, B:11:0x0019, B:17:0x0077, B:20:0x0081, B:29:0x0098, B:30:0x0099, B:34:0x00d0, B:40:0x00e5, B:42:0x0108, B:43:0x010d, B:46:0x012e, B:55:0x0140, B:56:0x0141, B:59:0x0147, B:68:0x0159, B:69:0x015a, B:71:0x018c, B:73:0x01a3, B:72:0x0192, B:37:0x00d9, B:39:0x00df, B:33:0x00c9, B:16:0x006f, B:21:0x0082, B:23:0x0086, B:26:0x0095, B:60:0x0148, B:62:0x014c, B:65:0x0156, B:47:0x012f, B:49:0x0133, B:52:0x013d, B:12:0x005c), top: B:83:0x0004, inners: #0, #1, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x014c A[Catch: all -> 0x0154, TryCatch #1 {all -> 0x0154, blocks: (B:60:0x0148, B:62:0x014c, B:65:0x0156), top: B:81:0x0148, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x018c A[Catch: all -> 0x0016, TryCatch #2 {, blocks: (B:4:0x0004, B:6:0x000d, B:11:0x0019, B:17:0x0077, B:20:0x0081, B:29:0x0098, B:30:0x0099, B:34:0x00d0, B:40:0x00e5, B:42:0x0108, B:43:0x010d, B:46:0x012e, B:55:0x0140, B:56:0x0141, B:59:0x0147, B:68:0x0159, B:69:0x015a, B:71:0x018c, B:73:0x01a3, B:72:0x0192, B:37:0x00d9, B:39:0x00df, B:33:0x00c9, B:16:0x006f, B:21:0x0082, B:23:0x0086, B:26:0x0095, B:60:0x0148, B:62:0x014c, B:65:0x0156, B:47:0x012f, B:49:0x0133, B:52:0x013d, B:12:0x005c), top: B:83:0x0004, inners: #0, #1, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0192 A[Catch: all -> 0x0016, TryCatch #2 {, blocks: (B:4:0x0004, B:6:0x000d, B:11:0x0019, B:17:0x0077, B:20:0x0081, B:29:0x0098, B:30:0x0099, B:34:0x00d0, B:40:0x00e5, B:42:0x0108, B:43:0x010d, B:46:0x012e, B:55:0x0140, B:56:0x0141, B:59:0x0147, B:68:0x0159, B:69:0x015a, B:71:0x018c, B:73:0x01a3, B:72:0x0192, B:37:0x00d9, B:39:0x00df, B:33:0x00c9, B:16:0x006f, B:21:0x0082, B:23:0x0086, B:26:0x0095, B:60:0x0148, B:62:0x014c, B:65:0x0156, B:47:0x012f, B:49:0x0133, B:52:0x013d, B:12:0x005c), top: B:83:0x0004, inners: #0, #1, #4, #5 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0148 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x012f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized void b(Context context) {
        l lVarE;
        if (!f13589i.compareAndSet(false, true)) {
            v8.d.j("DrsCore", "DrsCore.init() SKIPPED - already initialized");
            return;
        }
        v8.d.j("DrsCore", "DrsCore.init() START");
        q8.a.a(context);
        r8.e.e(context);
        i iVarF = w.f(q8.a.f12648b);
        t tVarX = w.x(q8.a.f12648b);
        f13586f = new h(q8.a.f12648b, iVarF);
        e eVar = new e(iVarF, tVarX);
        c = eVar;
        eVar.o("149700", fa.h.f8907a, fa.h.f8908b);
        v8.d.j("DrsCore", "Loading config from database synchronously");
        c.a();
        c.n();
        try {
            iVarF.getClass();
            try {
                r8.e.b().execute(new k(iVarF, 19));
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            v8.d.d(5, "DrsCore", "warmupEventRules failed", th);
        }
        Context context2 = q8.a.f12648b;
        if (e9.a.c != null) {
            f13588h = new ea.b(e9.a.c, c);
            ra.a aVar = new ra.a();
            aVar.f12797a = new j8.b();
            f13583a = aVar;
            f13584b = new nd.b(12, false);
            d = new f();
            if (!f13594n.compareAndSet(false, true)) {
                t8.a.c = new x3.b();
            }
            AtomicBoolean atomicBoolean = t8.a.f13150a;
            if (q8.a.c == ChannelMode.DRS) {
                t8.a.d("l0_ue", null);
            }
            t8.a.c(context);
            f13587g = new n9.b(tVarX, iVarF, f13588h);
            v8.d.j("DrsCore", "IngestPipeline created");
            d(tVarX, c);
            fa.j jVar = new fa.j(context);
            if (s4.a.f12970e != null) {
                v8.d.k("ReconciliationRegistry", "ReconciliationService already registered, overwriting...");
            }
            s4.a.f12970e = jVar;
            v8.d.j("ReconciliationRegistry", "ReconciliationService registered: ".concat(fa.j.class.getSimpleName()));
            v8.d.j("DrsCore", "ReconciliationService registered");
            DebugHelperReceiver.g(context);
            if (com.oplus.drs.core.rt.b.c == null) {
                if (com.oplus.drs.core.rt.c.d == null) {
                    synchronized (com.oplus.drs.core.rt.c.class) {
                        if (com.oplus.drs.core.rt.c.d == null) {
                            com.oplus.drs.core.rt.c.d = new com.oplus.drs.core.rt.c(0);
                        }
                    }
                }
                v8.d.j("DrsCore", "RT workers initialized");
                c();
                c cVar = new c(context);
                f13585e = cVar;
                cVar.g();
                v8.d.j("DrsCore", "Calling UploadJobScheduler.start()");
                com.oplus.drs.core.schduler.d.d(context);
                lVarE = l.e(context);
                lVarE.getClass();
                v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup");
                if (l.f()) {
                    v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup() SKIPPED by global upload quota");
                } else {
                    ChannelType channelType = ChannelType.REALTIME;
                    p pVar = lVarE.f7656b;
                    pVar.f7667b.n(channelType);
                    pVar.c(channelType);
                    pVar.h(channelType, ChannelTaskTriggerReason.APP_STARTUP);
                }
                na.b.a(context);
                ka.b.f10753h.e(context);
                ka.e.f10762g.f(context);
                v8.d.j("DrsCore", "DrsCore.init() COMPLETE - DRS Core initialized");
                return;
            }
            synchronized (com.oplus.drs.core.rt.b.class) {
                if (com.oplus.drs.core.rt.b.c == null) {
                    com.oplus.drs.core.rt.b.c = new com.oplus.drs.core.rt.b();
                }
                if (com.oplus.drs.core.rt.c.d == null) {
                    synchronized (com.oplus.drs.core.rt.c.class) {
                        if (com.oplus.drs.core.rt.c.d == null) {
                            com.oplus.drs.core.rt.c.d = new com.oplus.drs.core.rt.c(0);
                        }
                    }
                }
                v8.d.j("DrsCore", "RT workers initialized");
                c();
                c cVar2 = new c(context);
                f13585e = cVar2;
                cVar2.g();
                v8.d.j("DrsCore", "Calling UploadJobScheduler.start()");
                com.oplus.drs.core.schduler.d.d(context);
                lVarE = l.e(context);
                lVarE.getClass();
                v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup");
                if (l.f()) {
                    v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup() SKIPPED by global upload quota");
                } else {
                    ChannelType channelType2 = ChannelType.REALTIME;
                    p pVar2 = lVarE.f7656b;
                    pVar2.f7667b.n(channelType2);
                    pVar2.c(channelType2);
                    pVar2.h(channelType2, ChannelTaskTriggerReason.APP_STARTUP);
                }
                na.b.a(context);
                ka.b.f10753h.e(context);
                ka.e.f10762g.f(context);
                v8.d.j("DrsCore", "DrsCore.init() COMPLETE - DRS Core initialized");
                return;
            }
        }
        synchronized (e9.a.class) {
            try {
                if (e9.a.c == null) {
                    e9.a.c = new o(w.v(context2), 7);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        f13588h = new ea.b(e9.a.c, c);
        ra.a aVar2 = new ra.a();
        aVar2.f12797a = new j8.b();
        f13583a = aVar2;
        f13584b = new nd.b(12, false);
        d = new f();
        if (!f13594n.compareAndSet(false, true)) {
            t8.a.c = new x3.b();
        }
        AtomicBoolean atomicBoolean2 = t8.a.f13150a;
        if (q8.a.c == ChannelMode.DRS && t8.a.b(context)) {
            t8.a.d("l0_ue", null);
        }
        t8.a.c(context);
        f13587g = new n9.b(tVarX, iVarF, f13588h);
        v8.d.j("DrsCore", "IngestPipeline created");
        d(tVarX, c);
        fa.j jVar2 = new fa.j(context);
        if (s4.a.f12970e != null) {
            v8.d.k("ReconciliationRegistry", "ReconciliationService already registered, overwriting...");
        }
        s4.a.f12970e = jVar2;
        v8.d.j("ReconciliationRegistry", "ReconciliationService registered: ".concat(fa.j.class.getSimpleName()));
        v8.d.j("DrsCore", "ReconciliationService registered");
        DebugHelperReceiver.g(context);
        if (com.oplus.drs.core.rt.b.c == null) {
            if (com.oplus.drs.core.rt.c.d == null) {
                synchronized (com.oplus.drs.core.rt.c.class) {
                    if (com.oplus.drs.core.rt.c.d == null) {
                        com.oplus.drs.core.rt.c.d = new com.oplus.drs.core.rt.c(0);
                    }
                }
            }
            v8.d.j("DrsCore", "RT workers initialized");
            c();
            c cVar3 = new c(context);
            f13585e = cVar3;
            cVar3.g();
            v8.d.j("DrsCore", "Calling UploadJobScheduler.start()");
            com.oplus.drs.core.schduler.d.d(context);
            lVarE = l.e(context);
            lVarE.getClass();
            v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup");
            if (l.f()) {
                v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup() SKIPPED by global upload quota");
            } else {
                ChannelType channelType3 = ChannelType.REALTIME;
                p pVar3 = lVarE.f7656b;
                pVar3.f7667b.n(channelType3);
                pVar3.c(channelType3);
                pVar3.h(channelType3, ChannelTaskTriggerReason.APP_STARTUP);
            }
            na.b.a(context);
            ka.b.f10753h.e(context);
            ka.e.f10762g.f(context);
            v8.d.j("DrsCore", "DrsCore.init() COMPLETE - DRS Core initialized");
            return;
        }
        synchronized (com.oplus.drs.core.rt.b.class) {
            try {
                if (com.oplus.drs.core.rt.b.c == null) {
                    com.oplus.drs.core.rt.b.c = new com.oplus.drs.core.rt.b();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        if (com.oplus.drs.core.rt.c.d == null) {
            synchronized (com.oplus.drs.core.rt.c.class) {
                try {
                    if (com.oplus.drs.core.rt.c.d == null) {
                        com.oplus.drs.core.rt.c.d = new com.oplus.drs.core.rt.c(0);
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }
        v8.d.j("DrsCore", "RT workers initialized");
        c();
        c cVar4 = new c(context);
        f13585e = cVar4;
        cVar4.g();
        v8.d.j("DrsCore", "Calling UploadJobScheduler.start()");
        com.oplus.drs.core.schduler.d.d(context);
        lVarE = l.e(context);
        lVarE.getClass();
        v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup");
        if (l.f()) {
            v8.d.j("UploadPipelineV2", "triggerRealtimeOnAppStartup() SKIPPED by global upload quota");
        } else {
            ChannelType channelType4 = ChannelType.REALTIME;
            p pVar4 = lVarE.f7656b;
            pVar4.f7667b.n(channelType4);
            pVar4.c(channelType4);
            pVar4.h(channelType4, ChannelTaskTriggerReason.APP_STARTUP);
        }
        na.b.a(context);
        ka.b.f10753h.e(context);
        ka.e.f10762g.f(context);
        v8.d.j("DrsCore", "DrsCore.init() COMPLETE - DRS Core initialized");
        return;
        throw th;
    }

    public static void c() {
        r8.e.f().submit(new n(10));
        if (q8.a.c == ChannelMode.DRS) {
            r8.e.f().submit(new n(8));
        }
        r8.e.a().submit(new n(6));
        r8.e.f().submit(new n(7));
    }

    public static void d(t tVar, e eVar) {
        Context context = q8.a.f12648b;
        if (e9.a.d == null) {
            synchronized (e9.a.class) {
                try {
                    if (e9.a.d == null) {
                        com.oplus.nearx.track.internal.db.c cVarV = w.v(context);
                        Context context2 = q8.a.f12648b;
                        if (context2 == null) {
                            context2 = context;
                        }
                        e9.a.d = new com.oplus.drs.core.db.service.c(u4.d.Q(context2, "ff_core_rt_independent_db", true) ? new sc.c(j9.b.b(context)) : new sc.c(cVarV), new ra.a(cVarV), new w9.a(cVarV), cVarV);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.oplus.drs.core.db.service.c cVar = e9.a.d;
        Context context3 = q8.a.f12648b;
        j8.c cVar2 = new j8.c(eVar);
        if (!cVar.f7413m) {
            synchronized (cVar) {
                try {
                    if (!cVar.f7413m) {
                        cVar.f7405e = context3.getApplicationContext().getSharedPreferences("drs_capacity_governor", 0);
                        cVar.f7406f = cVar2;
                        cVar.e();
                        tVar.f7478i = new s(cVar);
                        cVar.j();
                        cVar.f7413m = true;
                        v8.d.j("CapacityGovernor", "CapacityGovernor initialized");
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        cVar.f7407g = new w1.j();
    }

    public static void e(String str) {
        if (!f13589i.get() || str == null || str.isEmpty()) {
            return;
        }
        d dVar = f13590j;
        dVar.getClass();
        v8.d.j("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] ====== TRIGGER: appId=" + str + " ======");
        if (TextUtils.isEmpty(str)) {
            v8.d.k("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] appId is empty, skip");
            return;
        }
        z8.c cVar = (z8.c) ((ConcurrentHashMap) dVar.f13188b).get(str);
        if (cVar != null) {
            StringBuilder sbV = androidx.view.e.v("[ConfigRetryMgr.requestConfig] existing state for appId=", str, ": state=");
            sbV.append(cVar.f13797a);
            sbV.append(", isTerminal=");
            sbV.append(cVar.a());
            v8.d.e("ConfigRetryMgr", sbV.toString());
            if (cVar.a() && cVar.f13797a == 4) {
                v8.d.e("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] appId=" + str + " already succeeded, skip");
                return;
            }
            if (!cVar.a()) {
                v8.d.e("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] appId=" + str + " already in progress, skip");
                return;
            }
            v8.d.j("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] appId=" + str + " was MAX_RETRY_REACHED, resetting");
        } else {
            v8.d.e("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] no existing state for appId=" + str + ", first time");
        }
        z8.c cVar2 = new z8.c();
        cVar2.f13797a = 0;
        cVar2.f13797a = 1;
        ((ConcurrentHashMap) dVar.f13188b).put(str, cVar2);
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ka.i.f10786a.f7520b;
        if (((ka.f) concurrentHashMap.get(str)) == null) {
        }
        v8.d.e("ConfigFetchTracker", "onFetchStarted: appId=".concat(str));
        AtomicBoolean atomicBoolean = (AtomicBoolean) dVar.d;
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                v8.i.i(q8.a.f12648b, new z8.b(dVar));
                v8.d.e("ConfigRetryMgr", "[ConfigRetryMgr] Network listener registered for config retry");
            } catch (Throwable th) {
                v8.d.d(5, "ConfigRetryMgr", "[ConfigRetryMgr] Failed to register network listener", th);
                atomicBoolean.set(false);
            }
        }
        v8.d.j("ConfigRetryMgr", "[ConfigRetryMgr.requestConfig] submitting first fetch to net executor");
        r8.e.f().submit(new ta.a(5, dVar, str));
    }

    public static void f(boolean z10) {
        f13591k = z10;
        v8.d.j("DrsCore", "setForceJsonSerialization: " + z10);
    }

    public static void g() {
        if (q8.a.c == ChannelMode.DRS && !t8.a.a()) {
            v8.d.j("DrsCore", "tryFetchBaseConfig skipped: net gate not granted");
            return;
        }
        AtomicBoolean atomicBoolean = f13592l;
        if (atomicBoolean.get()) {
            return;
        }
        AtomicBoolean atomicBoolean2 = f13593m;
        if (!atomicBoolean2.compareAndSet(false, true)) {
            return;
        }
        try {
            if (c.h(hg.k.r(hg.k.w()).toString()) != null) {
                atomicBoolean.set(true);
                atomicBoolean2.set(false);
                return;
            }
            AreaConfig areaConfigE = f13584b.e(ConfigQueryRequest.buildAppIdsRequest(Collections.singletonList("149700")));
            if (areaConfigE != null) {
                c.p(areaConfigE);
                atomicBoolean.set(true);
                v8.d.j("DrsCore", "Base config fetched and saved successfully");
            }
        } catch (Throwable th) {
            try {
                v8.d.d(5, "DrsCore", "tryFetchBaseConfig failed", th);
            } finally {
                atomicBoolean2.set(false);
            }
        }
    }
}
