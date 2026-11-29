package ka;

/* JADX INFO: loaded from: classes.dex */
public final class k implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f6744a;

    public k(Class cls) {
        this.f6744a = cls;
    }

    @Override // ka.d
    public final Class a() {
        return this.f6744a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return i.a(this.f6744a, ((k) obj).f6744a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f6744a.hashCode();
    }

    public final String toString() {
        return this.f6744a.toString() + " (Kotlin reflection is not available)";
    }
}
