package aa;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Serializable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k[] f189a;

    public b(k[] kVarArr) {
        this.f189a = kVarArr;
    }

    private final Object readResolve() {
        k kVarD = l.f198a;
        for (k kVar : this.f189a) {
            kVarD = kVarD.D(kVar);
        }
        return kVarD;
    }
}
