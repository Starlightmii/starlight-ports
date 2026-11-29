package r8;

import android.app.job.JobScheduler;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements z7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8583b;

    public /* synthetic */ n(int i7, Object obj) {
        this.f8582a = i7;
        this.f8583b = obj;
    }

    @Override // z7.a
    public final void a(z7.h hVar) {
        switch (this.f8582a) {
            case 0:
                String str = hVar.d.f6075b;
                JobScheduler jobScheduler = (JobScheduler) hVar.f11102a.getSystemService("jobscheduler");
                g0.a("CotaDialogHelper", str + " download success, cancel the existing job");
                jobScheduler.cancel(a.V((String) this.f8583b));
                break;
            default:
                g8.a aVar = hVar.d;
                Objects.requireNonNull(aVar);
                StringBuilder sb = new StringBuilder("app icon download fail: ");
                String str2 = aVar.f6075b;
                sb.append(str2);
                g0.a("DownloadHelper", sb.toString());
                f8.d dVarE = z7.e.k().m(2).e(str2);
                if (dVarE != null) {
                    dVarE.f5748s = false;
                    q8.b.h((Context) this.f8583b).x(dVarE);
                }
                break;
        }
    }
}
