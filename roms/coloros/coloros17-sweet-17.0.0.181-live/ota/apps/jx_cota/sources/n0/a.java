package n0;

import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Handler;
import android.provider.Settings;
import android.util.ArrayMap;
import androidx.appcompat.widget.e3;
import androidx.fragment.app.FragmentActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import r8.f0;
import r8.g0;
import r8.h0;
import r8.w;

/* JADX INFO: loaded from: classes.dex */
public final class a extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7207a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7208b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Handler handler, int i7) {
        super(handler);
        this.f7207a = i7;
    }

    @Override // android.database.ContentObserver
    public boolean deliverSelfNotifications() {
        switch (this.f7207a) {
            case 0:
                return true;
            default:
                return super.deliverSelfNotifications();
        }
    }

    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object, r8.a0] */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z10) {
        Cursor cursor;
        switch (this.f7207a) {
            case 0:
                e3 e3Var = (e3) this.f7208b;
                if (e3Var.f7210b && (cursor = e3Var.f7211c) != null && !cursor.isClosed()) {
                    e3Var.f7209a = e3Var.f7211c.requery();
                    break;
                }
                break;
            case 1:
                f0.c cVar = (f0.c) this.f7208b;
                super.onChange(z10);
                try {
                    int i7 = Settings.Global.getInt(((FragmentActivity) cVar.f5639c).getContentResolver(), "mobile_data");
                    g0.a("MobileDataSettingHelper", "dataEnabled:" + i7);
                    ?? r5 = cVar.f5638b;
                    boolean z11 = true;
                    if (i7 != 1) {
                        z11 = false;
                    }
                    r5.a(z11);
                } catch (Settings.SettingNotFoundException e10) {
                    g0.b("MobileDataSettingHelper", "SettingNotFoundException:" + e10.getMessage());
                    return;
                }
                break;
            case 2:
                DownloadActivity downloadActivity = (DownloadActivity) this.f7208b;
                super.onChange(z10);
                try {
                    if (Settings.Secure.getInt(downloadActivity.getContentResolver(), r8.a.d0()) == 1) {
                        if (r8.a.f8518h != null) {
                            downloadActivity.getContentResolver().unregisterContentObserver(r8.a.f8518h);
                        }
                        r8.a.W0(downloadActivity);
                    }
                } catch (Settings.SettingNotFoundException e11) {
                    g0.b("UserSetupObserver", "SettingNotFoundException:" + e11.getMessage());
                    return;
                }
                break;
            case 3:
                Context context = (Context) this.f7208b;
                super.onChange(z10);
                try {
                    int i10 = Settings.Secure.getInt(context.getContentResolver(), r8.a.d0());
                    g0.a("UserSetupObserverForStatus", "onChange userSetup:" + i10);
                    if (i10 == 1) {
                        h0.l(false);
                        g0.a("CommonUtil", "unregisterUserSetupObserverForStatus");
                        if (r8.a.f8519i != null) {
                            context.getContentResolver().unregisterContentObserver(r8.a.f8519i);
                        }
                        w wVar = r8.a.f8515e;
                        Boolean bool = Boolean.FALSE;
                        if (!((Boolean) wVar.a(bool, "pref.report_network_status_once")).booleanValue()) {
                            r8.a.f8515e.d(Boolean.TRUE, "pref.report_network_status_once");
                            if (!((Boolean) r8.a.f8515e.a(bool, "pref.sim_plugin")).booleanValue()) {
                                r8.a.r1(context);
                            }
                            ArrayMap arrayMap = new ArrayMap();
                            r8.a.d(arrayMap);
                            arrayMap.put("networkStatus", Integer.toString(r8.a.N(context)));
                            a0.c.u(arrayMap, new StringBuilder("report sendNetworkState : "), "StatisticsUtil");
                            r8.a.Y0(context, "network_status", arrayMap);
                        }
                        if (r8.a.q0() && r8.a.D1(context) && !r8.a.g0()) {
                            g0.a("UserSetupObserverForStatus", "notify has pac after setup wizard. ");
                            f0.j(context).m();
                            break;
                        }
                    }
                } catch (Settings.SettingNotFoundException e12) {
                    g0.b("UserSetupObserverForStatus", "SettingNotFoundException:" + e12.getMessage());
                    return;
                }
                break;
            default:
                v5.c cVar2 = (v5.c) this.f7208b;
                boolean z12 = Settings.System.getInt(cVar2.f9824e.getContentResolver(), "system_material_blur_enable", 0) == 1;
                if (cVar2.f9838t != z12) {
                    cVar2.f9838t = z12;
                    cVar2.f("BlurSettingObserver");
                    cVar2.i();
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(v5.c cVar, Handler handler) {
        super(handler);
        this.f7207a = 4;
        this.f7208b = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(f0.c cVar) {
        super(null);
        this.f7207a = 1;
        this.f7208b = cVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e3 e3Var) {
        super(new Handler());
        this.f7207a = 0;
        this.f7208b = e3Var;
    }
}
