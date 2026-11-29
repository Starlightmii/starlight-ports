package kotlinx.coroutines;

/* JADX INFO: loaded from: classes2.dex */
public final class j0 implements t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f11186a;

    public j0(boolean z10) {
        this.f11186a = z10;
    }

    @Override // kotlinx.coroutines.t0
    public final boolean a() {
        return this.f11186a;
    }

    @Override // kotlinx.coroutines.t0
    public final f1 c() {
        return null;
    }

    public final String toString() {
        return androidx.view.e.o(new StringBuilder("Empty{"), this.f11186a ? "Active" : "New", '}');
    }
}
