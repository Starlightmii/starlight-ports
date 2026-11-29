package l1;

import com.airbnb.lottie.x;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6903a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f6904b;

    public g(String str, int i7, boolean z10) {
        this.f6903a = i7;
        this.f6904b = z10;
    }

    @Override // l1.b
    public final g1.d a(x xVar, com.airbnb.lottie.j jVar, m1.b bVar) {
        if (xVar.f2870l) {
            return new g1.m(this);
        }
        q1.b.b("Animation contains merge paths but they are disabled.");
        return null;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("MergePaths{mode=");
        int i7 = this.f6903a;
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
