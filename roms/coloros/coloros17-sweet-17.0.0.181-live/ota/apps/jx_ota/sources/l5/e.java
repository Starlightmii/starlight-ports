package l5;

/* JADX INFO: loaded from: classes.dex */
public final class e extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f11344a;

    public e(f fVar) {
        this.f11344a = fVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        f fVar = this.f11344a;
        if (fVar == null) {
            return ((e) aVar).f11344a == null;
        }
        return fVar.equals(((e) aVar).f11344a);
    }

    public final int hashCode() {
        f fVar = this.f11344a;
        return (fVar == null ? 0 : fVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("Environment{internalAndroidDevicePolicyEnvironment=", String.valueOf(this.f11344a), "}");
    }
}
