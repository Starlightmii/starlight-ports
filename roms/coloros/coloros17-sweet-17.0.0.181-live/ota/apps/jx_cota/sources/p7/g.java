package p7;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8246b;

    public g(String str, int i7, boolean z10) {
        this.f8245a = i7;
        this.f8246b = z10;
    }

    @Override // p7.b
    public final k7.c a(com.oplus.anim.i iVar, com.oplus.anim.a aVar, q7.b bVar) {
        if (iVar.f5170l) {
            return new k7.l(this);
        }
        u7.c.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i7 = this.f8245a;
        if (i7 == 1) {
            str = "MERGE";
        } else if (i7 == 2) {
            str = "ADD";
        } else if (i7 == 3) {
            str = "SUBTRACT";
        } else if (i7 != 4) {
            str = i7 != 5 ? "null" : "EXCLUDE_INTERSECTIONS";
        } else {
            str = "INTERSECT";
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
