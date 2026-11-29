package x2;

import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class i implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s3.c f10413b = new s3.c();

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        int i7 = 0;
        while (true) {
            s3.c cVar = this.f10413b;
            if (i7 >= cVar.f6872c) {
                return;
            }
            h hVar = (h) cVar.h(i7);
            Object objL = this.f10413b.l(i7);
            g gVar = hVar.f10411b;
            if (hVar.d == null) {
                hVar.d = hVar.f10412c.getBytes(f.f10408a);
            }
            gVar.e(hVar.d, objL, messageDigest);
            i7++;
        }
    }

    public final Object c(h hVar) {
        s3.c cVar = this.f10413b;
        return cVar.containsKey(hVar) ? cVar.getOrDefault(hVar, null) : hVar.f10410a;
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f10413b.equals(((i) obj).f10413b);
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        return this.f10413b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f10413b + '}';
    }
}
