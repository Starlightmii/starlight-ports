package org.apache.commons.io.input;

import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements IOSupplier, IOTriFunction, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterInputStream f7806b;

    public /* synthetic */ i(UncheckedFilterInputStream uncheckedFilterInputStream, int i7) {
        this.f7805a = i7;
        this.f7806b = uncheckedFilterInputStream;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7805a) {
            case 3:
                return this.f7806b.lambda$skip$6(((Long) obj).longValue());
            default:
                return this.f7806b.lambda$read$3((byte[]) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        int i7 = this.f7805a;
        UncheckedFilterInputStream uncheckedFilterInputStream = this.f7806b;
        switch (i7) {
            case 0:
                return uncheckedFilterInputStream.lambda$read$2();
            default:
                return uncheckedFilterInputStream.lambda$available$0();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.f7806b.lambda$read$4((byte[]) obj, iIntValue, iIntValue2);
    }
}
