package r3;

import java.security.MessageDigest;
import s3.g;
import x2.f;

/* JADX INFO: loaded from: classes.dex */
public final class b implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f8504b;

    public b(Object obj) {
        g.c(obj, "Argument must not be null");
        this.f8504b = obj;
    }

    @Override // x2.f
    public final void b(MessageDigest messageDigest) {
        messageDigest.update(this.f8504b.toString().getBytes(f.f10408a));
    }

    @Override // x2.f
    public final boolean equals(Object obj) {
        if (obj instanceof b) {
            return this.f8504b.equals(((b) obj).f8504b);
        }
        return false;
    }

    @Override // x2.f
    public final int hashCode() {
        return this.f8504b.hashCode();
    }

    public final String toString() {
        return "ObjectKey{object=" + this.f8504b + '}';
    }
}
