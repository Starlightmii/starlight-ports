package n3;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11829a;

    public a(String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f11829a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f11829a.equals(((a) obj).f11829a);
    }

    public final int hashCode() {
        return this.f11829a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return e.p(new StringBuilder("Encoding{name=\""), this.f11829a, "\"}");
    }
}
