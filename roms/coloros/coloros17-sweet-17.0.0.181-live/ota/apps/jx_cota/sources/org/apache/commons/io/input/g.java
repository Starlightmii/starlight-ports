package org.apache.commons.io.input;

import java.nio.CharBuffer;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOSupplier;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements IOFunction, IOSupplier, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedBufferedReader f7802b;

    public /* synthetic */ g(UncheckedBufferedReader uncheckedBufferedReader, int i7) {
        this.f7801a = i7;
        this.f7802b = uncheckedBufferedReader;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7801a) {
            case 0:
                return this.f7802b.lambda$read$3((char[]) obj);
            case 1:
            default:
                return this.f7802b.lambda$skip$9(((Long) obj).longValue());
            case 2:
                return this.f7802b.lambda$read$5((CharBuffer) obj);
        }
    }

    @Override // org.apache.commons.io.function.IOSupplier, org.apache.commons.lang3.Functions.FailableSupplier
    public Object get() {
        int i7 = this.f7801a;
        UncheckedBufferedReader uncheckedBufferedReader = this.f7802b;
        switch (i7) {
            case 1:
                return uncheckedBufferedReader.lambda$readLine$6();
            case 5:
                return uncheckedBufferedReader.lambda$read$2();
            default:
                return uncheckedBufferedReader.lambda$ready$7();
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.f7802b.lambda$read$4((char[]) obj, iIntValue, iIntValue2);
    }
}
