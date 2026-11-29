package e0;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f5535b = new h(new i(g.a(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f5536a;

    public h(i iVar) {
        this.f5536a = iVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f5536a.equals(((h) obj).f5536a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f5536a.f5537a.hashCode();
    }

    public final String toString() {
        return this.f5536a.f5537a.toString();
    }
}
