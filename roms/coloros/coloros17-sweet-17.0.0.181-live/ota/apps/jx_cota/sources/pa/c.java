package pa;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f8296c = 0;

    static {
        new c();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        char c5 = this.f8291a;
        if (ka.i.f(1, c5) <= 0 || ka.i.f(1, ((c) obj).f8291a) <= 0) {
            c cVar = (c) obj;
            cVar.getClass();
            if (c5 != cVar.f8291a) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        char c5 = this.f8291a;
        if (ka.i.f(1, c5) > 0) {
            return -1;
        }
        return 31 + c5;
    }

    public final String toString() {
        return "\u0001.." + this.f8291a;
    }
}
