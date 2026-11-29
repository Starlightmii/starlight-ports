package aa;

import ja.p;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class l implements k, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l f198a = new l();
    private static final long serialVersionUID = 0;

    private final Object readResolve() {
        return f198a;
    }

    @Override // aa.k
    public final k D(k kVar) {
        ka.i.e(kVar, "context");
        return kVar;
    }

    public final int hashCode() {
        return 0;
    }

    @Override // aa.k
    public final Object j(Object obj, p pVar) {
        return obj;
    }

    @Override // aa.k
    public final k n(j jVar) {
        ka.i.e(jVar, "key");
        return this;
    }

    @Override // aa.k
    public final i o(j jVar) {
        ka.i.e(jVar, "key");
        return null;
    }

    public final String toString() {
        return "EmptyCoroutineContext";
    }
}
