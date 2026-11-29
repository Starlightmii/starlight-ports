package ce;

import ae.g;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import androidx.appcompat.app.j;
import com.oplus.drs.core.rt.c;
import com.oplus.otaui.activity.EntryActivity;
import com.oplus.sauaar.R$string;
import com.oplus.sauaar.R$style;
import com.oplusos.sau.aidl.AppUpdateInfo;
import g.d;
import hd.q;
import w1.e;
import w1.f;
import y2.b;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public f f2936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public EntryActivity f2937b;
    public g c;
    public be.f d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f2940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f2941h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2942i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2943j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Handler f2944k;

    public final boolean a() {
        be.g gVar;
        if (e()) {
            AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.c.f251f.get(this.f2941h);
            if (appUpdateInfo != null) {
                return appUpdateInfo.d == 1;
            }
            return false;
        }
        if (!d() || (gVar = this.d.f2668b) == null) {
            return false;
        }
        return gVar.f2676g == 1;
    }

    public final q b(EntryActivity entryActivity) {
        q qVar = new q();
        qVar.f9684a = "";
        qVar.d = "";
        qVar.f9686e = "";
        qVar.f9687f = "";
        qVar.f9688g = entryActivity;
        d dVar = new d(entryActivity, R$style.Theme_COUI_Main);
        String str = b.f13646b;
        y2.a.f13645a.a(dVar);
        e eVar = new e(dVar, com.support.dialog.R$style.COUIAlertDialog_BottomWarning);
        qVar.f9690i = eVar;
        eVar.B(R$string.sau_dialog_new_version);
        j jVarA = eVar.a();
        qVar.c = jVarA;
        qVar.f9685b = jVarA;
        return qVar;
    }

    public final c c(EntryActivity entryActivity) {
        c cVar = new c(6, false);
        String string = entryActivity.getResources().getString(com.oplus.sau.common.R$string.sau_dialog_upgrade_running);
        e eVar = new e(entryActivity, R$style.COUIAlertDialog_Rotating);
        cVar.c = eVar;
        eVar.d();
        eVar.C(string);
        ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
        cVar.f7520b = eVar.a();
        return cVar;
    }

    public final boolean d() {
        PackageInfo packageInfo;
        EntryActivity entryActivity = this.f2937b;
        PackageInfo packageInfo2 = null;
        try {
            packageInfo = entryActivity.getPackageManager().getPackageInfo(com.oplusos.sau.common.utils.a.c, 0);
        } catch (PackageManager.NameNotFoundException e3) {
            a8.e.n("SauSelfUpdateAgent", " not support old sau");
            a8.e.d("SauSelfUpdateAgent", "the errorInfo is " + e3.getMessage());
            packageInfo = null;
        }
        try {
            packageInfo2 = entryActivity.getPackageManager().getPackageInfo("com.oplus.sau", 0);
        } catch (PackageManager.NameNotFoundException e10) {
            a8.e.n("SauSelfUpdateAgent", " not support oplus sau");
            a8.e.d("SauSelfUpdateAgent", "the errorInfo is " + e10.getMessage());
        }
        return (packageInfo == null && packageInfo2 == null) ? false : true;
    }

    public final boolean e() {
        Context context = this.c.f248a;
        boolean z10 = true;
        try {
            if (context.getPackageManager().getPackageInfo(com.oplusos.sau.common.utils.a.c, 0).getLongVersionCode() < 20) {
                z10 = false;
            }
        } catch (PackageManager.NameNotFoundException e3) {
            a8.e.d("SauUpdateAgent", "not support old sau");
            g.a(e3);
            try {
                if (context.getPackageManager().getPackageInfo("com.oplus.sau", 0) == null) {
                }
            } catch (PackageManager.NameNotFoundException e10) {
                a8.e.n("SauUpdateAgent", " not support oplus sau");
                g.a(e10);
                return false;
            }
        }
        return z10;
    }
}
