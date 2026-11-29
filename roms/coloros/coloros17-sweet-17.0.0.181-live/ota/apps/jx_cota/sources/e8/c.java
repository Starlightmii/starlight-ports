package e8;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.widget.Toast;
import com.oplus.cota.R;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.service.CotaService;
import r8.f0;
import r8.g0;
import r8.k0;
import r8.r;
import r8.s;
import r8.t;
import r8.x;
import z7.e;

/* JADX INFO: loaded from: classes.dex */
public final class c implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5608a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f5609b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CotaService f5610c;

    public /* synthetic */ c(CotaService cotaService, Context context, int i7) {
        this.f5608a = i7;
        this.f5610c = cotaService;
        this.f5609b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) throws Throwable {
        switch (this.f5608a) {
            case 0:
                Context context = this.f5609b;
                f0.j(context).c();
                if (r8.a.u0()) {
                    if (t.b().f8636b) {
                        Object obj = k0.f8569b;
                        r8.a.L().a(1);
                    }
                    Toast.makeText(this.f5610c.f5277c, R.string.toast_connect_wifi_auto_download, 0).show();
                    r8.a.d1(context, 20200511, null);
                    f0.j(context).u();
                } else if (!r8.a.D0()) {
                    f0.j(context).s();
                } else {
                    if (t.b().f8636b) {
                        Object obj2 = k0.f8569b;
                        r8.a.L().a(1);
                    }
                    f0.j(context).s();
                }
                break;
            case 1:
                if (r8.a.v0(this.f5610c.f5277c) && r8.a.t0(this.f5610c.f5277c)) {
                    e eVarK = e.k();
                    Context context2 = this.f5610c.f5277c;
                    eVarK.q();
                }
                if ((!r8.a.F0(this.f5610c.f5277c) || r8.a.C0()) && r8.a.A(this.f5610c.f5277c) >= 20 && r8.a.z() > r8.a.C()) {
                    this.f5610c.b();
                }
                if (t.b().f8636b) {
                    Object obj3 = k0.f8569b;
                    r8.a.L().a(0);
                } else {
                    e.k().f11098k = 1;
                    Intent intent = new Intent();
                    intent.setFlags(268468224);
                    Context context3 = this.f5610c.f5277c;
                    if (r8.a.A0()) {
                        intent.setClass(this.f5609b, CompanyDownloadActivity.class);
                    } else {
                        intent.setClass(this.f5609b, DownloadActivity.class);
                    }
                    this.f5609b.startActivity(intent);
                }
                if (this.f5610c.f5276b.hasMessages(100)) {
                    this.f5610c.f5276b.removeMessages(100);
                }
                ((x) r8.a.f8516f.get(t.b().f8645m)).a(0, "pref.cancel_update_times");
                Context context4 = this.f5610c.f5277c;
                if (context4 != null) {
                    h9.a.b(context4.getContentResolver(), "cota_has_skipped_pom", 0);
                }
                r8.a.v1(this.f5610c.f5277c, "click_from_dialog");
                break;
            case 2:
                CotaService cotaService = this.f5610c;
                boolean zI0 = r8.a.I0();
                Context context5 = this.f5609b;
                if (!zI0) {
                    if (cotaService.f5277c != null) {
                        if (r8.a.i(s.a()) || s.a().f8628w) {
                            int iIntValue = ((Integer) ((x) r8.a.f8516f.get(t.b().f8645m)).a(0, "pref.cancel_update_times")).intValue() + 1;
                            g0.c("CommonUtil", "Cota cancelTimes=" + iIntValue);
                            ((x) r8.a.f8516f.get(t.b().f8645m)).e(Integer.valueOf(iIntValue), "pref.cancel_update_times");
                        } else {
                            g0.c("CommonUtil", "not refuse download,so cancelTimes is unchanged");
                        }
                    }
                    if (!r8.a.j0(cotaService.f5277c)) {
                        r8.a.s1(cotaService.f5277c, "click_from_dialog");
                        f0.j(cotaService.getApplicationContext()).t();
                    } else {
                        g0.c("CotaService", "showUpdateConfigurationDialog user has skip to download Cota");
                        r8.a.u(1, context5, "refuse");
                        r8.a.g1(cotaService.f5277c);
                        if (r8.a.h0()) {
                            f0.j(context5).m();
                        }
                    }
                } else {
                    r8.a.w1(cotaService.f5277c);
                    if (!r8.a.k0(cotaService.f5277c)) {
                        r8.a.s1(cotaService.f5277c, "click_from_dialog");
                    } else {
                        g0.c("CotaService", "showUpdateConfigurationDialog user has skip to download POM");
                        r8.a.u(1, context5, "refuse");
                        r8.a.g1(cotaService.f5277c);
                        r8.a.u1("click_from_dialog");
                        if (r8.a.h0()) {
                            f0.j(context5).m();
                        }
                    }
                }
                break;
            default:
                if (r8.a.v0(this.f5610c.f5277c)) {
                    e.k().q();
                }
                e.k().f11098k = 1;
                r rVarC = s.c(t.b().f8645m.f5727a);
                if ((!r8.a.F0(this.f5610c.f5277c) || (!r8.a.i(rVarC) && r8.a.C0())) && r8.a.A(this.f5610c.f5277c) >= 20 && r8.a.z() > r8.a.C()) {
                    this.f5610c.b();
                }
                Intent intent2 = new Intent();
                if (!r8.a.P0(this.f5610c.f5277c) && r8.a.F0(this.f5610c.f5277c) && !r8.a.i(rVarC) && rVarC.f8630y && !r8.a.C0()) {
                    intent2.putExtra("resultWaitWifiDialog", true);
                }
                intent2.setFlags(268468224);
                intent2.setClass(this.f5609b, DownloadActivity.class);
                this.f5609b.startActivity(intent2);
                if (this.f5610c.f5276b.hasMessages(100)) {
                    this.f5610c.f5276b.removeMessages(100);
                }
                ((x) r8.a.f8516f.get(t.b().f8645m)).e(0, "pref.cancel_update_times");
                Context context6 = this.f5610c.f5277c;
                if (context6 != null) {
                    h9.a.b(context6.getContentResolver(), "cota_has_skipped_pom", 0);
                }
                r8.a.v1(this.f5610c.f5277c, "click_from_dialog");
                break;
        }
    }
}
