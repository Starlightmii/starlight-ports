package androidx.core.view;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1410a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1411b;
    public int c;

    public /* synthetic */ v() {
    }

    public static v a(int i9, int i10) {
        if (i9 < 0 || i9 > 1440) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "startInclusiveMinute out of range: "));
        }
        if (i10 < 0 || i10 > 1440) {
            throw new IllegalArgumentException(androidx.view.e.f(i10, "endExclusiveMinute out of range: "));
        }
        if (i10 > i9) {
            return new v(i9, i10);
        }
        throw new IllegalArgumentException(androidx.view.e.g(i9, "endExclusiveMinute must be > startInclusiveMinute, start=", i10, ", end="));
    }

    public String toString() {
        switch (this.f1410a) {
            case 1:
                StringBuilder sb2 = new StringBuilder("TimeWindow{");
                sb2.append(this.f1411b);
                sb2.append("-");
                return dc.a.h(sb2, this.c, "}");
            default:
                return super.toString();
        }
    }

    public v(int i9, int i10) {
        this.f1411b = i9;
        this.c = i10;
    }
}
