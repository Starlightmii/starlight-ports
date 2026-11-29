package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class v3 extends x1.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f875c;
    public final /* synthetic */ Object d;

    public v3(w3 w3Var, int i7) {
        this.f873a = 0;
        this.d = w3Var;
        this.f875c = i7;
        this.f874b = false;
    }

    @Override // x1.b0, i0.v0
    public void a() {
        switch (this.f873a) {
            case 0:
                this.f874b = true;
                break;
        }
    }

    @Override // i0.v0
    public final void onAnimationEnd() {
        switch (this.f873a) {
            case 0:
                if (!this.f874b) {
                    ((w3) this.d).f882a.setVisibility(this.f875c);
                }
                break;
            default:
                int i7 = this.f875c + 1;
                this.f875c = i7;
                g.j jVar = (g.j) this.d;
                if (i7 == jVar.f5834a.size()) {
                    x1.b0 b0Var = jVar.d;
                    if (b0Var != null) {
                        b0Var.onAnimationEnd();
                    }
                    this.f875c = 0;
                    this.f874b = false;
                    jVar.f5837e = false;
                }
                break;
        }
    }

    @Override // x1.b0, i0.v0
    public final void onAnimationStart() {
        switch (this.f873a) {
            case 0:
                ((w3) this.d).f882a.setVisibility(0);
                break;
            default:
                if (!this.f874b) {
                    this.f874b = true;
                    x1.b0 b0Var = ((g.j) this.d).d;
                    if (b0Var != null) {
                        b0Var.onAnimationStart();
                    }
                    break;
                }
                break;
        }
    }

    public v3(g.j jVar) {
        this.f873a = 1;
        this.d = jVar;
        this.f874b = false;
        this.f875c = 0;
    }
}
