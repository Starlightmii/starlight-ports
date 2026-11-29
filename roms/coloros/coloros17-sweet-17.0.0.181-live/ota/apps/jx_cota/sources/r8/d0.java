package r8;

import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.text.TextUtils;
import android.widget.Toast;
import com.oplus.cota.R;
import com.oplus.cota.main.receiver.BatteryReceiver;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.main.service.LowBatteryForegroundService;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class d0 extends ConnectivityManager.NetworkCallback {
    public static void a(Context context) {
        g0.a("NetWorkManager", "mobileDataRequest");
        w wVar = a.f8515e;
        if (wVar == null) {
            ka.i.h("commonPrefValue");
            throw null;
        }
        t.b().f8646n = (f8.h) wVar.f8658a.get(String.valueOf(a.G(context)));
        boolean zC0 = a.C0();
        if ((z7.e.k().f11098k == 5 || a.s0()) && zC0 && !t.b().f8641h) {
            Toast.makeText(context, R.string.toast_start_free_download, 1).show();
        }
        t.b().f8641h = zC0;
        if (!a.s0()) {
            if (t.b().f8642i && zC0) {
                context.stopService(new Intent(context, (Class<?>) LowBatteryForegroundService.class));
                b(context);
                return;
            }
            return;
        }
        if (zC0) {
            b(context);
        } else if (a.O0(context)) {
            Intent intent = new Intent(context, (Class<?>) CotaService.class);
            intent.setAction("com.oplus.cota.COTA_SHOW_UPDATE_DIALOG");
            intent.putExtra("show_update_resume", "show_update_resume");
            context.startService(intent);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.Object, w9.c] */
    public static void b(Context context) {
        if (a.A(context) < 20) {
            f0.j(context).k(5);
            r rVarA = s.a();
            if (!(!a.i(rVarA) ? rVarA.f8630y : false) || context == null) {
                return;
            }
            ((BatteryReceiver) BatteryReceiver.f5265b.getValue()).a(context);
            return;
        }
        if (a.z() > a.C()) {
            Intent intent = new Intent(context, (Class<?>) CotaService.class);
            intent.setAction("com.oplus.cota.COTA_START_DOWNLOAD");
            if (context != null) {
                context.startService(intent);
            }
            q qVarB = q.b();
            androidx.appcompat.app.m mVar = qVarB.d;
            if (mVar != null && mVar.isShowing()) {
                qVarB.d.dismiss();
            }
            androidx.appcompat.app.m mVar2 = qVarB.f8603f;
            if (mVar2 != null && mVar2.isShowing()) {
                qVarB.f8603f.dismiss();
            }
            androidx.appcompat.app.m mVar3 = qVarB.f8602e;
            if (mVar3 == null || !mVar3.isShowing()) {
                return;
            }
            qVarB.f8602e.dismiss();
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        ka.i.e(network, "network");
        super.onAvailable(network);
        g0.a("NetWorkManager", "onAvailable");
        WeakReference weakReference = e0.f8540e;
        if (weakReference == null) {
            ka.i.h("mContext");
            throw null;
        }
        int iV = a.v((Context) weakReference.get());
        if (iV == 0 || iV == 1) {
            return;
        }
        w wVar = a.f8515e;
        if (wVar == null) {
            ka.i.h("commonPrefValue");
            throw null;
        }
        HashMap map = wVar.f8658a;
        WeakReference weakReference2 = e0.f8540e;
        if (weakReference2 != null) {
            t.b().f8646n = (f8.h) map.get(String.valueOf(a.G((Context) weakReference2.get())));
        } else {
            ka.i.h("mContext");
            throw null;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        ka.i.e(network, "network");
        ka.i.e(networkCapabilities, "networkCapabilities");
        super.onCapabilitiesChanged(network, networkCapabilities);
        if (e0.f8538b) {
            e0.f8538b = false;
            return;
        }
        WeakReference weakReference = e0.f8540e;
        if (weakReference == null) {
            ka.i.h("mContext");
            throw null;
        }
        Context context = (Context) weakReference.get();
        if (networkCapabilities.hasCapability(16)) {
            if (!networkCapabilities.hasTransport(1)) {
                if (networkCapabilities.hasTransport(0)) {
                    f8.h hVar = t.b().f8646n;
                    if (hVar != null && !TextUtils.isEmpty(hVar.f5755a)) {
                        a(context);
                        return;
                    }
                    boolean z10 = g0.f8555a;
                    e0.f8542g = new c0(this, context);
                    Object obj = k0.f8569b;
                    k0 k0VarL = a.L();
                    c0 c0Var = e0.f8542g;
                    if (c0Var == null) {
                        ka.i.h("mResumeDownChangeListener");
                        throw null;
                    }
                    k0VarL.getClass();
                    k0VarL.f8570a.add(c0Var);
                    return;
                }
                return;
            }
            g0.a("NetWorkManager", "change wifi connect");
            HashMap map = a.f8516f;
            if (map == null) {
                ka.i.h("domainPrefValueMap");
                throw null;
            }
            f8.b bVar = f8.b.TYPE_CARRIER;
            x xVar = (x) map.get(bVar);
            Object objA = xVar != null ? xVar.a(0, "pref.wifi_appointment") : null;
            ka.i.c(objA, "null cannot be cast to non-null type kotlin.Int");
            if (((Integer) objA).intValue() == 1) {
                Object systemService = context != null ? context.getSystemService("jobscheduler") : null;
                ka.i.c(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
                ((JobScheduler) systemService).cancel(20200511);
                HashMap map2 = a.f8516f;
                if (map2 == null) {
                    ka.i.h("domainPrefValueMap");
                    throw null;
                }
                x xVar2 = (x) map2.get(bVar);
                if (xVar2 != null) {
                    xVar2.e(0, "pref.wifi_appointment");
                }
                b(context);
                return;
            }
            if (a.s0()) {
                b(context);
                return;
            }
            if (t.b().f8642i) {
                if (context != null) {
                    context.stopService(new Intent(context, (Class<?>) LowBatteryForegroundService.class));
                }
                b(context);
            } else {
                if (t.b().f8641h) {
                    Object obj2 = k0.f8569b;
                    a.L().a(3);
                }
                t.b().f8641h = false;
            }
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        ka.i.e(network, "network");
        super.onLost(network);
        g0.a("NetWorkManager", "network onLost");
    }
}
