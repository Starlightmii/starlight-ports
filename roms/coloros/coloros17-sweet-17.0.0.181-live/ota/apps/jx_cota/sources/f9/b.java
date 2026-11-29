package f9;

import b4.d;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e9.a f5783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public e9.a f5784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f5785c;
    public float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f5786e;

    public b() {
        d dVar = new d();
        this.f5785c = dVar;
        dVar.f2545b = 0.0f;
        dVar.f2546c = 0.0f;
        this.d = 6.0f;
        this.f5786e = 0.8f;
    }

    public final String toString() {
        return "SpringDef{target=" + this.f5785c + ", frequencyHz=" + this.d + ", dampingRatio=" + this.f5786e + "}@" + hashCode();
    }
}
