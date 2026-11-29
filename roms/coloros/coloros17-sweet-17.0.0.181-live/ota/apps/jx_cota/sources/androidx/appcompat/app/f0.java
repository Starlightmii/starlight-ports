package androidx.appcompat.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.UserManager;
import com.oplus.cota.R;
import com.oplus.cota.main.service.CotaService;
import com.oplus.cota.util.networkmonitor.bean.NetworkState;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f302b;

    public /* synthetic */ f0(int i7, Object obj) {
        this.f301a = i7;
        this.f302b = obj;
    }

    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object, r8.a0] */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.lang.Object, r8.o0] */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        ?? r5;
        switch (this.f301a) {
            case 0:
                ((g0) this.f302b).f();
                break;
            case 1:
                if (intent.getAction().equals("android.intent.action.SCREEN_OFF") && ((UserManager) r8.n0.f(((CotaService) this.f302b).f5277c).f8585a).isUserUnlocked()) {
                    ((r8.x) r8.a.f8516f.get(r8.t.b().f8645m)).e(Long.valueOf(System.currentTimeMillis()), "pref.last_screenoff_time");
                    break;
                }
                break;
            case 2:
                String action = intent.getAction();
                r8.g0.a("MobileDataSettingHelper", "onReceive action:" + action);
                if ("android.intent.action.SIM_STATE_CHANGED".equals(action) && (r5 = ((f0.c) this.f302b).f5638b) != 0) {
                    r5.e();
                    break;
                }
                break;
            case 3:
                String action2 = intent.getAction();
                r8.g0.a("WifiSettingHelper", "onReceive action:" + action2);
                boolean zEquals = "android.net.wifi.WIFI_STATE_CHANGED".equals(action2);
                r8.p0 p0Var = (r8.p0) this.f302b;
                if (!zEquals) {
                    if ("android.net.wifi.STATE_CHANGE".equals(action2)) {
                        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                        if (networkInfo != null) {
                            p0Var.f8595e = networkInfo.getDetailedState();
                        }
                        r8.p0.a(p0Var, p0Var.f8595e);
                    } else if ("android.net.wifi.WIFI_TO_DATA".equals(action2)) {
                        p0Var.f8592a = intent.getBooleanExtra("wifi_to_data", false) ? 1 : 0;
                        r8.p0.a(p0Var, p0Var.f8595e);
                    }
                } else if (intent.getIntExtra("wifi_state", 4) == 3) {
                    p0Var.b(R.string.not_connected);
                    ?? r10 = p0Var.f8596f;
                    if (r10 != 0) {
                        r10.b(false);
                    }
                } else {
                    p0Var.getClass();
                }
                break;
            default:
                if (intent.getAction().equalsIgnoreCase("android.net.conn.CONNECTIVITY_CHANGE")) {
                    int iV = r8.a.v(context);
                    t8.a.b((t8.a) this.f302b, iV != 0 ? iV != 1 ? NetworkState.f5290b : NetworkState.f5289a : NetworkState.f5291c);
                }
                break;
        }
    }
}
