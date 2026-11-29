package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public final class k {
    public static m a(n nVar) {
        ka.i.e(nVar, "state");
        int iOrdinal = nVar.ordinal();
        if (iOrdinal == 2) {
            return m.ON_DESTROY;
        }
        if (iOrdinal == 3) {
            return m.ON_STOP;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return m.ON_PAUSE;
    }

    public static m b(n nVar) {
        ka.i.e(nVar, "state");
        int iOrdinal = nVar.ordinal();
        if (iOrdinal == 2) {
            return m.ON_CREATE;
        }
        if (iOrdinal == 3) {
            return m.ON_START;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return m.ON_RESUME;
    }
}
