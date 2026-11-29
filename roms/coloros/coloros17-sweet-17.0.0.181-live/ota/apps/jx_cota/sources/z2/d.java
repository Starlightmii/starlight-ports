package z2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class d implements x2.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final x2.f f10917b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x2.f f10918c;

    public d(x2.f fVar, x2.f fVar2) {
        this.f10917b = fVar;
        this.f10918c = fVar2;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        this.f10917b.b(messageDigest);
        this.f10918c.b(messageDigest);
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.f10917b.equals(dVar.f10917b) && this.f10918c.equals(dVar.f10918c)) {
                return true;
            }
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        return this.f10918c.hashCode() + (this.f10917b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f10917b + ", signature=" + this.f10918c + '}';
    }
}
