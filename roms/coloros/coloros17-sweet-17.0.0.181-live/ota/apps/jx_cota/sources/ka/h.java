package ka;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends c implements g, qa.a, w9.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6742g;

    public h() {
        super(b.f6733a, wa.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", false);
        this.f6742g = 0;
    }

    public final qa.a b() {
        p.f6749a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object] */
    public final boolean equals(Object obj) {
        ?? r5;
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            return this.d.equals(hVar.d) && this.f6737e.equals(hVar.f6737e) && this.f6742g == hVar.f6742g && this.f6735b.equals(hVar.f6735b) && a().equals(hVar.a());
        }
        if (!(obj instanceof h)) {
            return false;
        }
        qa.a aVar = this.f6734a;
        if (aVar == null) {
            b();
            this.f6734a = this;
            this = this;
        } else {
            r5 = aVar;
        }
        return obj.equals(r5);
    }

    @Override // ka.g
    public final int getArity() {
        return 3;
    }

    public final int hashCode() {
        a();
        return this.f6737e.hashCode() + ((this.d.hashCode() + (a().hashCode() * 31)) * 31);
    }

    public final String toString() {
        qa.a aVar = this.f6734a;
        if (aVar == null) {
            b();
            this.f6734a = this;
            aVar = this;
        }
        if (aVar != this) {
            return aVar.toString();
        }
        String str = this.d;
        return "<init>".equals(str) ? "constructor (Kotlin reflection is not available)" : a0.c.o("function ", str, " (Kotlin reflection is not available)");
    }
}
