package ta;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9431a;

    public c0(boolean z10) {
        this.f9431a = z10;
    }

    @Override // ta.j0
    public final boolean b() {
        return this.f9431a;
    }

    @Override // ta.j0
    public final v0 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f9431a ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
