package jd;

import com.oplus.ota.R;
import com.oplus.otaui.activity.EntryActivity;

/* JADX INFO: loaded from: classes2.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10492a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EntryActivity f10493b;

    public /* synthetic */ t(EntryActivity entryActivity, int i9) {
        this.f10492a = i9;
        this.f10493b = entryActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f10492a) {
            case 0:
                qd.f fVarD = qd.f.d();
                EntryActivity entryActivity = this.f10493b.I;
                androidx.preference.g gVar = new androidx.preference.g(this, 5);
                fVarD.getClass();
                w1.e eVar = new w1.e(entryActivity, 2131820877);
                eVar.B(R.string.notify_no_taste_quota_title);
                eVar.s(R.string.notify_no_taste_quota_content);
                eVar.A(R.string.OK, gVar);
                eVar.r(true, b3.d.f2616a);
                ((androidx.appcompat.app.e) eVar.f477b).f410n = false;
                androidx.appcompat.app.j jVarA = eVar.a();
                fVarD.f12670f = jVarA;
                qd.f.f(jVarA.getWindow());
                ((androidx.appcompat.app.j) fVarD.f12670f).show();
                eVar.G();
                break;
            default:
                qd.f.d().h();
                qd.f.d().j(123487, this.f10493b.I);
                break;
        }
    }
}
