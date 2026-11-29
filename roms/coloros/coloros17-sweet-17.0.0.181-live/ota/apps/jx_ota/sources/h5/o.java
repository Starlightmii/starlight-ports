package h5;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f9419a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Integer f9420b;
    public final Integer c;
    public final Integer d;

    public o(Integer num, Integer num2, Integer num3, Integer num4) {
        this.f9419a = num;
        this.f9420b = num2;
        this.c = num3;
        this.d = num4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof o) {
            o oVar = (o) obj;
            if (this.f9419a.equals(oVar.f9419a) && this.f9420b.equals(oVar.f9420b) && this.c.equals(oVar.c) && this.d.equals(oVar.d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() ^ ((((((this.f9419a.hashCode() ^ 1000003) * 1000003) ^ this.f9420b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003);
    }

    public final String toString() {
        return "SecurityPatchVersion{majorVersion=" + this.f9419a + ", minorVersion=" + this.f9420b + ", buildVersion=" + this.c + ", patchVersion=" + this.d + "}";
    }
}
