package a8;

import com.oplus.cota.main.activity.CompanyDownloadActivity;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f131b;

    public /* synthetic */ b(d dVar, int i7) {
        this.f130a = i7;
        this.f131b = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d dVar = this.f131b;
        switch (this.f130a) {
            case 0:
                CompanyDownloadActivity companyDownloadActivity = (CompanyDownloadActivity) dVar.f141b;
                int i7 = CompanyDownloadActivity.U;
                companyDownloadActivity.w();
                break;
            case 1:
                CompanyDownloadActivity companyDownloadActivity2 = (CompanyDownloadActivity) dVar.f141b;
                int i10 = CompanyDownloadActivity.U;
                companyDownloadActivity2.w();
                break;
            case 2:
                CompanyDownloadActivity companyDownloadActivity3 = (CompanyDownloadActivity) dVar.f141b;
                int i11 = CompanyDownloadActivity.U;
                companyDownloadActivity3.w();
                break;
            default:
                CompanyDownloadActivity companyDownloadActivity4 = (CompanyDownloadActivity) dVar.f141b;
                int i12 = CompanyDownloadActivity.U;
                companyDownloadActivity4.w();
                break;
        }
    }
}
