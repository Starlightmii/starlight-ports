package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements IOSupplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7782a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOIterator f7783b;

    public /* synthetic */ z(IOIterator iOIterator, int i7) {
        this.f7782a = i7;
        this.f7783b = iOIterator;
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public final Object get() {
        int i7 = this.f7782a;
        IOIterator iOIterator = this.f7783b;
        switch (i7) {
            case 0:
                return iOIterator.next();
            default:
                return Boolean.valueOf(iOIterator.hasNext());
        }
    }
}
