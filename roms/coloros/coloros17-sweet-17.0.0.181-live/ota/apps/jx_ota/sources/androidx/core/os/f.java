package androidx.core.os;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f1371b = new f(new g(e.a(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f1372a;

    public f(g gVar) {
        this.f1372a = gVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            if (this.f1372a.equals(((f) obj).f1372a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f1372a.f1373a.hashCode();
    }

    public final String toString() {
        return this.f1372a.f1373a.toString();
    }
}
