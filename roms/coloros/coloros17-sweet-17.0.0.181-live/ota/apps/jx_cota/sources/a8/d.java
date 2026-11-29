package a8;

import android.content.ContextWrapper;
import android.content.Intent;
import com.oplus.cota.CotaApplication;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.service.CotaService;
import r8.f0;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContextWrapper f141b;

    public /* synthetic */ d(ContextWrapper contextWrapper, int i7) {
        this.f140a = i7;
        this.f141b = contextWrapper;
    }

    private final void a() {
    }

    private final void b() {
    }

    public final boolean c() {
        switch (this.f140a) {
            case 0:
                ((CompanyDownloadActivity) this.f141b).runOnUiThread(new b(this, 3));
                return true;
            case 1:
                ((DownloadActivity) this.f141b).runOnUiThread(new n(this, 3));
                return true;
            default:
                f0.j(CotaApplication.f5245c).c();
                CotaApplication cotaApplication = (CotaApplication) this.f141b;
                f0.j(cotaApplication.getApplicationContext()).k(4);
                if (r8.a.K0()) {
                    return false;
                }
                Intent intent = new Intent("com.oplus.cota.COTA_DOWNLOAD_BACKGROUND");
                intent.setClassName(cotaApplication.getPackageName(), CotaService.class.getName());
                intent.putExtra("showDownloadErrorToast", true);
                cotaApplication.startService(intent);
                return false;
        }
    }

    public final boolean d() {
        switch (this.f140a) {
            case 0:
                ((CompanyDownloadActivity) this.f141b).runOnUiThread(new b(this, 1));
                return true;
            case 1:
                ((DownloadActivity) this.f141b).runOnUiThread(new n(this, 1));
                return true;
            default:
                f0.j(CotaApplication.f5245c).c();
                r8.r rVarA = r8.s.a();
                if (!r8.a.i(rVarA) && rVarA.I.f8656k) {
                    f0.j(CotaApplication.f5245c).n();
                }
                return false;
        }
    }

    public final boolean e() {
        switch (this.f140a) {
            case 0:
                ((CompanyDownloadActivity) this.f141b).runOnUiThread(new b(this, 0));
                return true;
            case 1:
                ((DownloadActivity) this.f141b).runOnUiThread(new n(this, 0));
                return true;
            default:
                f0.j(CotaApplication.f5245c).c();
                f0.j(CotaApplication.f5245c).y();
                return false;
        }
    }

    public final boolean f(int i7) {
        switch (this.f140a) {
            case 0:
                ((CompanyDownloadActivity) this.f141b).runOnUiThread(new c(i7, 0, this));
                return true;
            case 1:
                ((DownloadActivity) this.f141b).runOnUiThread(new c(i7, 1, this));
                return true;
            default:
                f0.j(CotaApplication.f5245c).g();
                f0.j(CotaApplication.f5245c).z(i7);
                return false;
        }
    }
}
