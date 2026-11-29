package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends y0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10999e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final kotlinx.coroutines.selects.f f11000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c1 f11001g;

    public /* synthetic */ b1(c1 c1Var, kotlinx.coroutines.selects.f fVar, int i9) {
        this.f10999e = i9;
        this.f11001g = c1Var;
        this.f11000f = fVar;
    }

    @Override // kotlinx.coroutines.y0
    public final boolean j() {
        switch (this.f10999e) {
        }
        return false;
    }

    @Override // kotlinx.coroutines.y0
    public final void k(Throwable th) {
        switch (this.f10999e) {
            case 0:
                c1 c1Var = this.f11001g;
                c1Var.getClass();
                Object objV = c1.f11004a.get(c1Var);
                if (!(objV instanceof q)) {
                    objV = a0.v(objV);
                }
                this.f11000f.c(c1Var, objV);
                break;
            default:
                this.f11000f.c(this.f11001g, kotlin.n.f10928a);
                break;
        }
    }
}
