package a3;

import android.graphics.Bitmap;
import s3.o;

/* JADX INFO: loaded from: classes.dex */
public final class k implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f46a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f47b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bitmap.Config f48c;

    public k(f fVar) {
        this.f46a = fVar;
    }

    @Override // a3.i
    public final void a() {
        this.f46a.d(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            k kVar = (k) obj;
            if (this.f47b == kVar.f47b && o.b(this.f48c, kVar.f48c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f47b * 31;
        Bitmap.Config config = this.f48c;
        return i7 + (config != null ? config.hashCode() : 0);
    }

    public final String toString() {
        return l.c(this.f47b, this.f48c);
    }
}
