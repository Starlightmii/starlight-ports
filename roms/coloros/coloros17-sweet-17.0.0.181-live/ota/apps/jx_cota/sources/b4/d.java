package b4;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f2546c;

    public /* synthetic */ d(float f2, float f10, int i7) {
        this.f2544a = i7;
        this.f2545b = f2;
        this.f2546c = f10;
    }

    public void a(d dVar) {
        this.f2545b += dVar.f2545b;
        this.f2546c += dVar.f2546c;
    }

    public void b(float f2) {
        this.f2545b *= f2;
        this.f2546c *= f2;
    }

    public void c(d dVar) {
        this.f2545b = dVar.f2545b;
        this.f2546c = dVar.f2546c;
    }

    public void d(d dVar) {
        this.f2545b -= dVar.f2545b;
        this.f2546c -= dVar.f2546c;
    }

    public String toString() {
        switch (this.f2544a) {
            case 1:
                return "(" + this.f2545b + "," + this.f2546c + ")";
            case 2:
                return "Transform{x=" + this.f2545b + ", y=" + this.f2546c + ", scaleX=1.0, scaleY=1.0}";
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public d() {
        this.f2544a = 1;
        float f2 = 0.0f;
        this(f2, f2, 1);
    }
}
