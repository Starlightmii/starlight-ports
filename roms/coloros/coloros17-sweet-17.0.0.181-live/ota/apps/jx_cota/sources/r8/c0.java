package r8;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8527a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8528b;

    public c0(d0 d0Var, Context context) {
        this.f8528b = context;
    }

    @Override // r8.j0
    public final void a(int i7) {
        switch (this.f8527a) {
            case 0:
                if (i7 == 2) {
                    Object obj = k0.f8569b;
                    a.L().b(this);
                    d0.a((Context) this.f8528b);
                }
                break;
            default:
                if (i7 == 3) {
                    ((z7.e) this.f8528b).f11095g = true;
                }
                break;
        }
    }

    public c0(z7.e eVar) {
        this.f8528b = eVar;
    }
}
