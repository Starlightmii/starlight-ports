package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f1762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1763b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1764c = -1;
    public final /* synthetic */ a0 d;

    public z(a0 a0Var, c0 c0Var) {
        this.d = a0Var;
        this.f1762a = c0Var;
    }

    public final void b(boolean z10) {
        if (z10 == this.f1763b) {
            return;
        }
        this.f1763b = z10;
        int i7 = z10 ? 1 : -1;
        a0 a0Var = this.d;
        int i10 = a0Var.f1678c;
        a0Var.f1678c = i7 + i10;
        if (!a0Var.d) {
            a0Var.d = true;
            while (true) {
                try {
                    int i11 = a0Var.f1678c;
                    if (i10 == i11) {
                        break;
                    } else {
                        i10 = i11;
                    }
                } catch (Throwable th) {
                    a0Var.d = false;
                    throw th;
                }
            }
            a0Var.d = false;
        }
        if (this.f1763b) {
            a0Var.c(this);
        }
    }

    public void c() {
    }

    public abstract boolean d();
}
