package org.apache.commons.io.input;

import java.nio.CharBuffer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements IOSupplier, IOTriFunction, IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterReader f7810b;

    public /* synthetic */ k(UncheckedFilterReader uncheckedFilterReader, int i7) {
        this.f7809a = i7;
        this.f7810b = uncheckedFilterReader;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7809a) {
            case 2:
                return this.f7810b.lambda$read$5((CharBuffer) obj);
            case 3:
                return this.f7810b.lambda$read$3((char[]) obj);
            default:
                return this.f7810b.lambda$skip$8(((Long) obj).longValue());
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        int i7 = this.f7809a;
        UncheckedFilterReader uncheckedFilterReader = this.f7810b;
        switch (i7) {
            case 0:
                return uncheckedFilterReader.lambda$read$2();
            default:
                return uncheckedFilterReader.lambda$ready$6();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.f7810b.lambda$read$4((char[]) obj, iIntValue, iIntValue2);
    }
}
