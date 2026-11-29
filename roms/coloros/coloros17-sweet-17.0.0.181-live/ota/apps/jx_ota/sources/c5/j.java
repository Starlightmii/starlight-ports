package c5;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g5.h f2740a;

    public j(g5.h hVar) {
        this.f2740a = hVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        g5.h hVar = this.f2740a;
        if (hVar == null) {
            return jVar.f2740a == null;
        }
        return hVar.equals(jVar.f2740a);
    }

    public final int hashCode() {
        g5.h hVar = this.f2740a;
        return (hVar == null ? 0 : hVar.hashCode()) ^ 1000003;
    }

    public final String toString() {
        return dc.a.u("AuthenticationActivityLaunchRequiredInformation{internalAuthenticationActivityExtra=", String.valueOf(this.f2740a), "}");
    }
}
