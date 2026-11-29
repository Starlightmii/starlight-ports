package l5;

/* JADX INFO: loaded from: classes.dex */
public final class g extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f11347a;

    public g(a aVar) {
        this.f11347a = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        a aVar = this.f11347a;
        if (aVar == null) {
            return ((g) dVar).f11347a == null;
        }
        return aVar.equals(((g) dVar).f11347a);
    }

    public final int hashCode() {
        a aVar = this.f11347a;
        return (aVar == null ? 0 : aVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("PrepareEnvironmentResponse{internalEnvironment=", String.valueOf(this.f11347a), "}");
    }
}
