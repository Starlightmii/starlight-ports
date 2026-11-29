package g4;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.RootTelemetryConfiguration;
import com.google.android.gms.common.internal.TelemetryData;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Handler.Callback {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Status f9089o = new Status(4, "Sign-out occurred while this API call was in progress.", null, null);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f9090p = new Status(4, "The user must be signed in to make this API call.", null, null);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Object f9091q = new Object();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static e f9092r;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9094b;
    public TelemetryData c;
    public k4.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f9095e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final f4.a f9096f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.oplus.drs.core.rt.c f9097g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicInteger f9098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicInteger f9099i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ConcurrentHashMap f9100j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final k.c f9101k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k.c f9102l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.gms.internal.common.f f9103m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile boolean f9104n;

    public e(Context context, Looper looper) {
        f4.a aVar = f4.a.d;
        this.f9093a = 10000L;
        this.f9094b = false;
        this.f9098h = new AtomicInteger(1);
        this.f9099i = new AtomicInteger(0);
        this.f9100j = new ConcurrentHashMap(5, 0.75f, 1);
        this.f9101k = new k.c(0);
        this.f9102l = new k.c(0);
        this.f9104n = true;
        this.f9095e = context;
        com.google.android.gms.internal.common.f fVar = new com.google.android.gms.internal.common.f(looper, this, 2);
        Looper.getMainLooper();
        this.f9103m = fVar;
        this.f9096f = aVar;
        this.f9097g = new com.oplus.drs.core.rt.c(10);
        PackageManager packageManager = context.getPackageManager();
        if (r4.a.f12763e == null) {
            r4.a.f12763e = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.automotive"));
        }
        if (r4.a.f12763e.booleanValue()) {
            this.f9104n = false;
        }
        fVar.sendMessage(fVar.obtainMessage(6));
    }

    public static Status c(a aVar, ConnectionResult connectionResult) {
        return new Status(17, dc.a.f("API: ", (String) aVar.f9083b.c, " is not available on this device. Connection failed with: ", String.valueOf(connectionResult)), connectionResult.c, connectionResult);
    }

    public static e e(Context context) {
        e eVar;
        HandlerThread handlerThread;
        synchronized (f9091q) {
            if (f9092r == null) {
                synchronized (i4.u.f9779g) {
                    try {
                        handlerThread = i4.u.f9781i;
                        if (handlerThread == null) {
                            HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                            i4.u.f9781i = handlerThread2;
                            handlerThread2.start();
                            handlerThread = i4.u.f9781i;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                Looper looper = handlerThread.getLooper();
                Context applicationContext = context.getApplicationContext();
                Object obj = f4.a.c;
                f9092r = new e(applicationContext, looper);
            }
            eVar = f9092r;
        }
        return eVar;
    }

    public final boolean a() {
        if (this.f9094b) {
            return false;
        }
        RootTelemetryConfiguration rootTelemetryConfiguration = i4.c.a().f9748a;
        if (rootTelemetryConfiguration != null && !rootTelemetryConfiguration.f5101b) {
            return false;
        }
        int i9 = ((SparseIntArray) this.f9097g.f7520b).get(203400000, -1);
        return i9 == -1 || i9 == 0;
    }

    public final boolean b(ConnectionResult connectionResult, int i9) {
        boolean zBooleanValue;
        PendingIntent pendingIntentB;
        Boolean bool;
        f4.a aVar = this.f9096f;
        Context context = this.f9095e;
        aVar.getClass();
        synchronized (s4.a.class) {
            Context applicationContext = context.getApplicationContext();
            Context context2 = s4.a.f12968a;
            if (context2 == null || (bool = s4.a.f12969b) == null || context2 != applicationContext) {
                s4.a.f12969b = null;
                boolean zIsInstantApp = applicationContext.getPackageManager().isInstantApp();
                s4.a.f12969b = Boolean.valueOf(zIsInstantApp);
                s4.a.f12968a = applicationContext;
                zBooleanValue = zIsInstantApp;
            } else {
                zBooleanValue = bool.booleanValue();
            }
        }
        if (zBooleanValue) {
            return false;
        }
        int i10 = connectionResult.f5013b;
        if (i10 == 0 || (pendingIntentB = connectionResult.c) == null) {
            pendingIntentB = aVar.b(context, i10, null);
        }
        if (pendingIntentB == null) {
            return false;
        }
        int i11 = connectionResult.f5013b;
        int i12 = GoogleApiActivity.f5025b;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", pendingIntentB);
        intent.putExtra("failing_client_id", i9);
        intent.putExtra("notify_manager", true);
        aVar.g(context, i11, PendingIntent.getActivity(context, 0, intent, 167772160));
        return true;
    }

    public final n d(com.google.android.gms.common.api.f fVar) {
        ConcurrentHashMap concurrentHashMap = this.f9100j;
        a aVar = fVar.f5040e;
        n nVar = (n) concurrentHashMap.get(aVar);
        if (nVar == null) {
            nVar = new n(this, fVar);
            concurrentHashMap.put(aVar, nVar);
        }
        if (nVar.f9112b.l()) {
            this.f9102l.add(aVar);
        }
        nVar.m();
        return nVar;
    }

    public final void f(ConnectionResult connectionResult, int i9) {
        if (b(connectionResult, i9)) {
            return;
        }
        com.google.android.gms.internal.common.f fVar = this.f9103m;
        fVar.sendMessage(fVar.obtainMessage(5, i9, 0, connectionResult));
    }

    /* JADX WARN: Code duplicated, block: B:164:0x03d7  */
    /* JADX WARN: Code duplicated, block: B:166:0x03dd  */
    /* JADX WARN: Code duplicated, block: B:167:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:168:0x0409  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v6 g4.n, still in use, count: 2, list:
          (r2v6 g4.n) from 0x03cf: IGET (r2v6 g4.n) A[WRAPPED] g4.n.g int
          (r2v6 g4.n) from 0x03d5: PHI (r2 I:??) = (r2v3 g4.n), (r2v6 g4.n) binds: [B:162:0x03d4, B:214:0x03d5] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(android.os.Message r13) {
        /*
            Method dump skipped, instruction units count: 1258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.e.handleMessage(android.os.Message):boolean");
    }
}
