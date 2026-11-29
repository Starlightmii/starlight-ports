package h0;

import ka.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6119c;

    public d(int i7) {
        super(i7);
        this.f6119c = new Object();
    }

    @Override // h0.c
    public final Object a() {
        Object objA;
        synchronized (this.f6119c) {
            objA = super.a();
        }
        return objA;
    }

    @Override // h0.c
    public final boolean c(Object obj) {
        boolean zC;
        i.e(obj, "instance");
        synchronized (this.f6119c) {
            zC = super.c(obj);
        }
        return zC;
    }
}
