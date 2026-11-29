package w9;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f10205a;

    public b(Object obj) {
        this.f10205a = obj;
    }

    @Override // w9.c
    public final Object getValue() {
        return this.f10205a;
    }

    public final String toString() {
        return String.valueOf(this.f10205a);
    }
}
