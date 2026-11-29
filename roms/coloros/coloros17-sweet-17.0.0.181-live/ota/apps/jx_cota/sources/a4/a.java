package a4;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f57b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f58c;
    public final float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f59e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f60f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f61g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f62h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f63i;

    public a(int i7, int i10, float f2, float f10, float f11, float f12, float f13, float f14, float f15) {
        this.f56a = i7;
        this.f57b = i10;
        this.f58c = f2;
        this.d = f10;
        this.f59e = f11;
        this.f60f = f12;
        this.f61g = f13;
        this.f62h = f14;
        this.f63i = f15;
    }

    public final int a() {
        return this.f56a * this.f57b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f56a == aVar.f56a && this.f57b == aVar.f57b && Float.compare(this.f58c, aVar.f58c) == 0 && Float.compare(this.d, aVar.d) == 0 && Float.compare(this.f59e, aVar.f59e) == 0 && Float.compare(this.f60f, aVar.f60f) == 0 && Float.compare(this.f61g, aVar.f61g) == 0 && Float.compare(this.f62h, aVar.f62h) == 0 && Float.compare(this.f63i, aVar.f63i) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f63i) + okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d(okio.a.d((Integer.hashCode(this.f57b) + (Integer.hashCode(this.f56a) * 31)) * 31, 31, this.f58c), 31, this.d), 31, this.f59e), 31, this.f60f), 31, this.f61g), 31, this.f62h);
    }

    public final String toString() {
        return "LevelConfig(width=" + this.f56a + ", height=" + this.f57b + ", scaleBounce=" + this.f58c + ", scaleResponse=" + this.d + ", xBounce=" + this.f59e + ", xResponse=" + this.f60f + ", yBounce=" + this.f61g + ", yResponse=" + this.f62h + ", alphaResponse=" + this.f63i + ')';
    }
}
