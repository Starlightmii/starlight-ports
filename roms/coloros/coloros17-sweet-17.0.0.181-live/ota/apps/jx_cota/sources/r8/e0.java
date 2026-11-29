package r8;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.telephony.TelephonyManager;
import com.oplus.cota.util.NetWorkManager$SimStateReceive;
import java.lang.ref.WeakReference;
import ka.i;
import r8.a;
import r8.g0;
import r8.t;
import r8.w;

/* JADX INFO: loaded from: classes.dex */
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f8537a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f8538b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ConnectivityManager f8539c;
    public static d0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static WeakReference f8540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static NetWorkManager$SimStateReceive f8541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static c0 f8542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f8543h = x1.j.k(b0.f8523b);

    /* JADX WARN: Type inference failed for: r0v7, types: [com.oplus.cota.util.NetWorkManager$SimStateReceive] */
    public static void a(Context context) {
        ka.i.e(context, "context");
        if (f8537a) {
            return;
        }
        f8540e = new WeakReference(context);
        Object systemService = context.getSystemService("connectivity");
        ka.i.c(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        f8539c = (ConnectivityManager) systemService;
        d0 d0Var = new d0();
        d = d0Var;
        ConnectivityManager connectivityManager = f8539c;
        if (connectivityManager == null) {
            ka.i.h("mConnectivityManager");
            throw null;
        }
        connectivityManager.registerDefaultNetworkCallback(d0Var);
        f8541f = new BroadcastReceiver() { // from class: com.oplus.cota.util.NetWorkManager$SimStateReceive
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                i.e(context2, "context");
                i.e(intent, "intent");
                if (i.a(intent.getAction(), "android.intent.action.SIM_STATE_CHANGED")) {
                    Object systemService2 = context2.getSystemService("phone");
                    i.c(systemService2, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                    int simState = ((TelephonyManager) systemService2).getSimState();
                    boolean z10 = g0.f8555a;
                    if (simState == 1) {
                        int iA0 = a.a0(context2);
                        for (int i7 = 0; i7 < iA0; i7++) {
                            w wVar = a.f8515e;
                            if (wVar == null) {
                                i.h("commonPrefValue");
                                throw null;
                            }
                            wVar.b(context2, String.valueOf(i7));
                        }
                        t.b().f8646n = null;
                    }
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.SIM_STATE_CHANGED");
        NetWorkManager$SimStateReceive netWorkManager$SimStateReceive = f8541f;
        if (netWorkManager$SimStateReceive == null) {
            ka.i.h("mSimStateReceive");
            throw null;
        }
        context.registerReceiver(netWorkManager$SimStateReceive, intentFilter, "oplus.permission.OPLUS_COMPONENT_SAFE", null);
        f8537a = true;
    }
}
