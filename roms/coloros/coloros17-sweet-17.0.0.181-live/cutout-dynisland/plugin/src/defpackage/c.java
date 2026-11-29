package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public final /* synthetic */ int a;
    public float b;
    public float c;

    public void a(c cVar) {
        this.b += cVar.b;
        this.c += cVar.c;
    }

    public void b(float f) {
        this.b *= f;
        this.c *= f;
    }

    public void c(c cVar) {
        this.b -= cVar.b;
        this.c -= cVar.c;
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return "Transform{x=" + this.b + ", y=" + this.c + ", scaleX=1.0, scaleY=1.0}";
            case 5:
                return "(" + this.b + "," + this.c + ")";
            default:
                return super.toString();
        }
    }

    public /* synthetic */ c(int i, float f, float f2) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c() {
        this.a = 5;
        float f = 0.0f;
        this(5, f, f);
    }
}
