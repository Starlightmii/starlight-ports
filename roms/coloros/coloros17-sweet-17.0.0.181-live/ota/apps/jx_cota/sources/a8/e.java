package a8;

import android.content.DialogInterface;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import r8.f0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f145b;

    public /* synthetic */ e(int i7, Object obj) {
        this.f144a = i7;
        this.f145b = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        Object obj = this.f145b;
        switch (this.f144a) {
            case 0:
                CompanyDownloadActivity companyDownloadActivity = (CompanyDownloadActivity) obj;
                if (r8.a.A(companyDownloadActivity.f5250z) >= 20) {
                    companyDownloadActivity.x(companyDownloadActivity.O);
                } else if (!companyDownloadActivity.P) {
                    f0.j(companyDownloadActivity.getApplicationContext()).k(5);
                    companyDownloadActivity.y();
                } else {
                    companyDownloadActivity.R = false;
                    companyDownloadActivity.finish();
                }
                break;
            case 1:
                CompanyDownloadActivity companyDownloadActivity2 = (CompanyDownloadActivity) obj;
                f0.j(companyDownloadActivity2.getApplicationContext()).k(41);
                int i10 = CompanyDownloadActivity.U;
                companyDownloadActivity2.y();
                break;
            case 2:
                CompanyDownloadActivity companyDownloadActivity3 = (CompanyDownloadActivity) obj;
                companyDownloadActivity3.O = true;
                ((r8.x) r8.a.f8516f.get(f8.b.TYPE_COMPANY)).e(Boolean.TRUE, "pref.company_appointment_upgrade");
                companyDownloadActivity3.x(companyDownloadActivity3.O);
                dialogInterface.dismiss();
                break;
            default:
                r8.a.l((String) obj);
                dialogInterface.dismiss();
                break;
        }
    }
}
