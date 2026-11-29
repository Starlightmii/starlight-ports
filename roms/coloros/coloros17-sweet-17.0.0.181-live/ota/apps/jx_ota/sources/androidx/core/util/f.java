package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public final class f extends e {
    public final Object d;

    public f(int i9) {
        super(i9);
        this.d = new Object();
    }

    @Override // androidx.core.util.e, androidx.core.util.d
    public final boolean a(Object obj) {
        boolean zA;
        synchronized (this.d) {
            zA = super.a(obj);
        }
        return zA;
    }

    @Override // androidx.core.util.e, androidx.core.util.d
    public final Object b() {
        Object objB;
        synchronized (this.d) {
            objB = super.b();
        }
        return objB;
    }
}
