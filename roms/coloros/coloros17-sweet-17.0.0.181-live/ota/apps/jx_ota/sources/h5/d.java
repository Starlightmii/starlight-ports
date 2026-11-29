package h5;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9375a;

    public d(String str) {
        this.f9375a = str;
    }

    public static com.google.gson.internal.b a() {
        com.google.gson.internal.b bVar = new com.google.gson.internal.b();
        bVar.f6970b = "";
        return bVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        return this.f9375a.equals(((d) obj).f9375a);
    }

    public final int hashCode() {
        return this.f9375a.hashCode() ^ 1000003;
    }

    public final String toString() {
        return androidx.view.e.p(new StringBuilder("ManagementProviderInfo{businessName="), this.f9375a, "}");
    }
}
