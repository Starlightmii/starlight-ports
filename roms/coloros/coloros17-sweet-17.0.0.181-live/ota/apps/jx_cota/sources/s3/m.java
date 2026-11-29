package s3;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f8875a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f8876b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f8877c;

    public m(Class cls, Class cls2, Class cls3) {
        this.f8875a = cls;
        this.f8876b = cls2;
        this.f8877c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m.class != obj.getClass()) {
            return false;
        }
        m mVar = (m) obj;
        return this.f8875a.equals(mVar.f8875a) && this.f8876b.equals(mVar.f8876b) && o.b(this.f8877c, mVar.f8877c);
    }

    public final int hashCode() {
        int iHashCode = (this.f8876b.hashCode() + (this.f8875a.hashCode() * 31)) * 31;
        Class cls = this.f8877c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f8875a + ", second=" + this.f8876b + '}';
    }
}
