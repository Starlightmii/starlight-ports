package a8;

import android.content.DialogInterface;
import android.util.SparseArray;
import com.oplus.cota.main.activity.GuideActivity;
import r8.f0;

/* JADX INFO: loaded from: classes.dex */
public final class x implements DialogInterface.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ GuideActivity f180c;

    public /* synthetic */ x(GuideActivity guideActivity, GuideActivity guideActivity2, int i7) {
        this.f178a = i7;
        this.f180c = guideActivity;
        this.f179b = guideActivity2;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i7) {
        int i10 = 2;
        GuideActivity guideActivity = this.f180c;
        GuideActivity guideActivity2 = this.f179b;
        switch (this.f178a) {
            case 0:
                r8.a.s1(guideActivity.f5261z, "click_from_guide_wait_wifi");
                r8.a.n0(guideActivity2, 20200511);
                f0.j(guideActivity.getApplicationContext()).u();
                f0.j(guideActivity2).i();
                r8.a.z1(false);
                if (!r8.a.h0()) {
                    guideActivity.setResult(1, guideActivity.G);
                    guideActivity.finish();
                } else {
                    guideActivity.w();
                }
                break;
            case 1:
                z7.e.k().s(2, true);
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(2, new q(i10));
                z7.e.k().h(guideActivity2, 2, sparseArray);
                r8.u.a(guideActivity2, 5);
                dialogInterface.dismiss();
                int i11 = GuideActivity.f5255g0;
                guideActivity.A();
                break;
            case 2:
                r8.a.d1(guideActivity2, 20230615, null);
                f0.j(guideActivity.f5261z).q(false);
                r8.u.a(guideActivity2, 6);
                dialogInterface.dismiss();
                guideActivity.A();
                break;
            default:
                if (!r8.a.E0(guideActivity2)) {
                    SparseArray sparseArray2 = new SparseArray();
                    sparseArray2.put(2, new q(3));
                    z7.e.k().h(guideActivity.getApplicationContext(), 2, sparseArray2);
                    dialogInterface.dismiss();
                    int i12 = GuideActivity.f5255g0;
                    guideActivity.A();
                } else {
                    ((r8.x) r8.a.f8516f.get(f8.b.TYPE_PAC)).e(Boolean.FALSE, "triggered_has_pac");
                    f0.j(guideActivity.getApplicationContext()).m();
                    dialogInterface.dismiss();
                    int i13 = GuideActivity.f5255g0;
                    guideActivity.A();
                }
                break;
        }
    }
}
