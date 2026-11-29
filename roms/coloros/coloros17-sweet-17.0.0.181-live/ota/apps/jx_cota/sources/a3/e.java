package a3;

/* JADX INFO: loaded from: classes.dex */
public final class e implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f28a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f29b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Class f30c;

    public e(f fVar) {
        this.f28a = fVar;
    }

    @Override // a3.i
    public final void a() {
        this.f28a.d(this);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f29b == eVar.f29b && this.f30c == eVar.f30c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i7 = this.f29b * 31;
        Class cls = this.f30c;
        return i7 + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "Key{size=" + this.f29b + "array=" + this.f30c + '}';
    }
}
