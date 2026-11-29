package r8;

import android.content.Context;
import android.content.DialogInterface;
import com.oplus.cota.main.activity.CompanyDownloadActivity;

/* JADX INFO: loaded from: classes.dex */
public final class k implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8566a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f8567b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8568c;

    public /* synthetic */ k(Object obj, Context context, int i7) {
        this.f8566a = i7;
        this.f8568c = obj;
        this.f8567b = context;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        switch (this.f8566a) {
            case 0:
                q qVar = (q) this.f8568c;
                qVar.f8600b = false;
                dialogInterface.dismiss();
                q.a(qVar, this.f8567b);
                break;
            case 1:
                q qVar2 = (q) this.f8568c;
                qVar2.f8600b = false;
                dialogInterface.dismiss();
                q.a(qVar2, this.f8567b);
                break;
            default:
                CompanyDownloadActivity companyDownloadActivity = (CompanyDownloadActivity) this.f8568c;
                companyDownloadActivity.O = false;
                ((x) a.f8516f.get(f8.b.TYPE_COMPANY)).e(Boolean.FALSE, "pref.company_appointment_upgrade");
                dialogInterface.dismiss();
                if (!a.r0()) {
                    a.g1((CompanyDownloadActivity) this.f8567b);
                    companyDownloadActivity.y();
                }
                break;
        }
    }
}
