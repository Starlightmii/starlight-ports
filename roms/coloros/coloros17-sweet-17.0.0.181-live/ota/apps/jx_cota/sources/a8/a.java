package a8;

import androidx.fragment.app.p0;
import com.oplus.cota.main.activity.CompanyDownloadActivity;
import com.oplus.cota.main.activity.DownloadActivity;
import com.oplus.cota.main.activity.GuideActivity;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class a extends androidx.activity.l {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f127e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i7, Object obj) {
        super(true);
        this.d = i7;
        this.f127e = obj;
    }

    @Override // androidx.activity.l
    public final void a() {
        switch (this.d) {
            case 0:
                CompanyDownloadActivity companyDownloadActivity = (CompanyDownloadActivity) this.f127e;
                if (!companyDownloadActivity.P && r8.a.O0(companyDownloadActivity.f5250z)) {
                    if (!r8.a.O0(companyDownloadActivity.f5250z)) {
                        c(false);
                        companyDownloadActivity.f208g.b();
                    } else {
                        companyDownloadActivity.y();
                    }
                    break;
                }
                break;
            case 1:
                int i7 = z7.e.k().f11098k;
                boolean z10 = ((DownloadActivity) this.f127e).P;
                if ((!z10 || (i7 != 2 && i7 != 3 && i7 != 5)) && i7 != 7 && i7 != 9 && i7 != 10 && !z10) {
                    c(false);
                    ((DownloadActivity) this.f127e).f208g.b();
                }
                break;
            case 2:
                GuideActivity guideActivity = (GuideActivity) this.f127e;
                boolean zO0 = r8.a.O0(guideActivity.f5261z);
                f8.b bVar = f8.b.TYPE_COMPANY;
                if (!zO0) {
                    if (guideActivity.K != null) {
                        h9.a.b(guideActivity.getContentResolver(), "cota_has_update", 1);
                        LinkedHashSet linkedHashSet = r8.u.f8647a;
                        r8.u.a(guideActivity.f5261z, 4);
                        guideActivity.z();
                        break;
                    } else if (r8.t.b().c(bVar) && !guideActivity.M && !guideActivity.f5260f0) {
                        guideActivity.z();
                        break;
                    }
                } else if (r8.a.O0(guideActivity.f5261z) && r8.t.b().c(bVar) && !guideActivity.M) {
                    r8.a.g1(guideActivity.f5261z);
                    guideActivity.z();
                    break;
                }
                break;
            case 3:
                p0 p0Var = (p0) this.f127e;
                p0Var.x(true);
                if (!p0Var.f1572h.f240a) {
                    p0Var.f1571g.b();
                } else {
                    p0Var.M();
                }
                break;
            default:
                w7.o oVar = (w7.o) this.f127e;
                pa.d.b(oVar.f10188o, "OnBackPressedCallback.handleOnBackPressed, isAnimationFinish: " + oVar.F);
                if (oVar.F) {
                    c(false);
                    GuideActivity guideActivity2 = oVar.f10182h;
                    if (guideActivity2 != null) {
                        guideActivity2.onBackPressed();
                    }
                    c(true);
                    b();
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(p0 p0Var) {
        super(false);
        this.d = 3;
        this.f127e = p0Var;
    }
}
