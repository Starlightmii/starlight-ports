package org.apache.commons.io.function;

import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOSupplier f7775b;

    public /* synthetic */ u(IOSupplier iOSupplier, int i7) {
        this.f7774a = i7;
        this.f7775b = iOSupplier;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i7 = this.f7774a;
        IOSupplier iOSupplier = this.f7775b;
        switch (i7) {
            case 0:
                return Erase.get(iOSupplier);
            default:
                return iOSupplier.lambda$asSupplier$0();
        }
    }
}
