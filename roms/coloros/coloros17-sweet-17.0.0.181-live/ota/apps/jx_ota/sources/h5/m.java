package h5;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f9416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f9417b;
    public final t c;

    public m(b bVar, b bVar2, t tVar) {
        this.f9416a = bVar;
        this.f9417b = bVar2;
        this.c = tVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m) {
            m mVar = (m) obj;
            b bVar = this.f9416a;
            if (bVar != null ? bVar.equals(mVar.f9416a) : mVar.f9416a == null) {
                b bVar2 = this.f9417b;
                if (bVar2 != null ? bVar2.equals(mVar.f9417b) : mVar.f9417b == null) {
                    if (this.c.equals(mVar.c)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        b bVar = this.f9416a;
        int iHashCode = bVar == null ? 0 : bVar.hashCode();
        b bVar2 = this.f9417b;
        return this.c.hashCode() ^ (((bVar2 != null ? bVar2.hashCode() : 0) ^ ((iHashCode ^ 1000003) * 1000003)) * 1000003);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f9416a);
        String strValueOf2 = String.valueOf(this.f9417b);
        return androidx.view.e.p(dc.a.l("SecurityPatchLevel{internalVersionMetadata=", strValueOf, ", internalStringMetadata=", strValueOf2, ", value="), this.c.toString(), "}");
    }
}
