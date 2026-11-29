package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f10922a;

    public k(Class jClass) {
        j.g(jClass, "jClass");
        this.f10922a = jClass;
    }

    @Override // kotlin.jvm.internal.d
    public final Class a() {
        return this.f10922a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            if (j.b(this.f10922a, ((k) obj).f10922a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f10922a.hashCode();
    }

    public final String toString() {
        return this.f10922a.toString() + " (Kotlin reflection is not available)";
    }
}
