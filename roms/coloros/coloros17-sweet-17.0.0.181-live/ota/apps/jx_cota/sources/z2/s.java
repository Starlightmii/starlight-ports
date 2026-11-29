package z2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class s implements x2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f11015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f11016c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f11017e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Class f11018f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x2.f f11019g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s3.c f11020h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final x2.i f11021i;
    public int j;

    public s(Object obj, x2.f fVar, int i7, int i10, s3.c cVar, Class cls, Class cls2, x2.i iVar) {
        s3.g.c(obj, "Argument must not be null");
        this.f11015b = obj;
        this.f11019g = fVar;
        this.f11016c = i7;
        this.d = i10;
        s3.g.c(cVar, "Argument must not be null");
        this.f11020h = cVar;
        s3.g.c(cls, "Resource class must not be null");
        this.f11017e = cls;
        s3.g.c(cls2, "Transcode class must not be null");
        this.f11018f = cls2;
        s3.g.c(iVar, "Argument must not be null");
        this.f11021i = iVar;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f11015b.equals(sVar.f11015b) && this.f11019g.equals(sVar.f11019g) && this.d == sVar.d && this.f11016c == sVar.f11016c && this.f11020h.equals(sVar.f11020h) && this.f11017e.equals(sVar.f11017e) && this.f11018f.equals(sVar.f11018f) && this.f11021i.equals(sVar.f11021i);
    }

    @Override // x2.f
    public final int hashCode() {
        if (this.j == 0) {
            int iHashCode = this.f11015b.hashCode();
            this.j = iHashCode;
            int iHashCode2 = ((((this.f11019g.hashCode() + (iHashCode * 31)) * 31) + this.f11016c) * 31) + this.d;
            this.j = iHashCode2;
            int iHashCode3 = this.f11020h.hashCode() + (iHashCode2 * 31);
            this.j = iHashCode3;
            int iHashCode4 = this.f11017e.hashCode() + (iHashCode3 * 31);
            this.j = iHashCode4;
            int iHashCode5 = this.f11018f.hashCode() + (iHashCode4 * 31);
            this.j = iHashCode5;
            this.j = this.f11021i.f10413b.hashCode() + (iHashCode5 * 31);
        }
        return this.j;
    }

    public final String toString() {
        return "EngineKey{model=" + this.f11015b + ", width=" + this.f11016c + ", height=" + this.d + ", resourceClass=" + this.f11017e + ", transcodeClass=" + this.f11018f + ", signature=" + this.f11019g + ", hashCode=" + this.j + ", transformations=" + this.f11020h + ", options=" + this.f11021i + '}';
    }
}
