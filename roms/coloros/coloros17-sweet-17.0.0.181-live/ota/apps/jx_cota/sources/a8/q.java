package a8;

import android.content.Context;
import android.os.PersistableBundle;
import com.oplus.cota.main.activity.GuideActivity;
import com.oplus.cota.main.service.AppointmentDownloadJobService;
import com.oplus.cota.main.service.CotaService;
import r8.f0;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements z7.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f164a;

    public /* synthetic */ q(int i7) {
        this.f164a = i7;
    }

    @Override // z7.a
    public final void a(z7.h hVar) {
        switch (this.f164a) {
            case 0:
                int i7 = GuideActivity.f5255g0;
                g8.a aVar = hVar.d;
                if (aVar != null) {
                    StringBuilder sb = new StringBuilder("onItemDownloadFail: ");
                    String str = aVar.f6075b;
                    sb.append(str);
                    sb.append(", info=");
                    sb.append(aVar);
                    g0.b("GuideActivity", sb.toString());
                    int i10 = hVar.f11106f;
                    Context context = hVar.f11102a;
                    if (i10 == 1 && aVar.d != 0) {
                        g0.a("GuideActivity", "downloading with wifi, but failed.");
                        f0.j(context).p(str);
                        r8.a.e1(context, str);
                    } else {
                        g0.a("GuideActivity", "other reason fail.");
                        f0.j(context).o(str);
                    }
                }
                break;
            case 1:
                int i11 = GuideActivity.f5255g0;
                g8.a aVar2 = hVar.d;
                if (aVar2 != null) {
                    StringBuilder sb2 = new StringBuilder("onItemDownloadFail: ");
                    String str2 = aVar2.f6075b;
                    sb2.append(str2);
                    sb2.append(", info=");
                    sb2.append(aVar2);
                    g0.b("GuideActivity", sb2.toString());
                    int i12 = hVar.f11106f;
                    Context context2 = hVar.f11102a;
                    if (i12 == 1 && aVar2.d != 0) {
                        g0.a("GuideActivity", "downloading with wifi, but failed.");
                        f0.j(context2).p(str2);
                        r8.a.e1(context2, str2);
                    } else {
                        g0.a("GuideActivity", "other reason fail.");
                        f0.j(context2).o(str2);
                    }
                }
                break;
            case 2:
                g8.a aVar3 = hVar.d;
                if (aVar3 != null) {
                    StringBuilder sb3 = new StringBuilder("onItemDownloadFail: ");
                    String str3 = aVar3.f6075b;
                    sb3.append(str3);
                    sb3.append(", info=");
                    sb3.append(aVar3);
                    g0.b("GuideActivity", sb3.toString());
                    f0.j(hVar.f11102a).o(str3);
                }
                break;
            case 3:
                g8.a aVar4 = hVar.d;
                if (aVar4 != null) {
                    StringBuilder sb4 = new StringBuilder("onItemDownloadFail: ");
                    String str4 = aVar4.f6075b;
                    sb4.append(str4);
                    g0.b("GuideActivity", sb4.toString());
                    int i13 = hVar.f11106f;
                    Context context3 = hVar.f11102a;
                    if (i13 == 1 && aVar4.d != 0) {
                        g0.a("GuideActivity", "downloading with wifi, but failed.");
                        f0.j(context3).p(str4);
                        r8.a.e1(context3, str4);
                    } else {
                        g0.a("GuideActivity", "other reason fail.");
                        f0.j(context3).o(str4);
                    }
                }
                break;
            case 4:
                int i14 = AppointmentDownloadJobService.d;
                g8.a aVar5 = hVar.d;
                if (aVar5 != null) {
                    StringBuilder sb5 = new StringBuilder("onItemDownloadFail: ");
                    String str5 = aVar5.f6075b;
                    sb5.append(str5);
                    g0.b("AppointmentDownloadJobService", sb5.toString());
                    long j = aVar5.d;
                    Context context4 = hVar.f11102a;
                    if (j == 0) {
                        f0.j(context4).o(str5);
                    } else {
                        f0.j(context4).p(str5);
                        r8.a.e1(context4, str5);
                    }
                }
                break;
            case 5:
                int i15 = AppointmentDownloadJobService.d;
                String str6 = hVar.d.f6075b;
                g0.b("AppointmentDownloadJobService", "onItemDownloadFail: " + str6);
                Context context5 = hVar.f11102a;
                f0.j(context5).p(str6);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("packageName", str6);
                r8.a.d1(context5, r8.a.V(str6), persistableBundle);
                break;
            case 6:
                int i16 = CotaService.f5274g;
                String str7 = hVar.d.f6075b;
                g0.a("CotaService", "onItemDownloadFail:" + str7);
                Context context6 = hVar.f11102a;
                f0.j(context6).p(str7);
                PersistableBundle persistableBundle2 = new PersistableBundle();
                persistableBundle2.putString("packageName", str7);
                r8.a.d1(context6, r8.a.V(str7), persistableBundle2);
                break;
            case 7:
                int i17 = CotaService.f5274g;
                String str8 = hVar.d.f6075b;
                g0.a("CotaService", "one pac download fail: " + str8);
                Context context7 = hVar.f11102a;
                f0.j(context7).p(str8);
                PersistableBundle persistableBundle3 = new PersistableBundle();
                persistableBundle3.putString("packageName", str8);
                r8.a.d1(context7, r8.a.V(str8), persistableBundle3);
                break;
            default:
                String str9 = hVar.d.f6075b;
                g0.a("CotaDialogHelper", "onItemDownloadFail:" + str9);
                f0.j(hVar.f11102a).o(str9);
                break;
        }
    }
}
