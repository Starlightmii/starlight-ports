package org.apache.commons.io.output;

import java.io.IOException;
import org.apache.commons.io.function.IOFunction;
import org.apache.commons.io.function.IOTriConsumer;
import org.apache.commons.io.function.IOTriFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements IOFunction, IOTriConsumer, IOTriFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ UncheckedFilterWriter f7833b;

    public /* synthetic */ e(UncheckedFilterWriter uncheckedFilterWriter, int i7) {
        this.f7832a = i7;
        this.f7833b = uncheckedFilterWriter;
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) throws IOException {
        switch (this.f7832a) {
            case 2:
                int iIntValue = ((Integer) obj2).intValue();
                int iIntValue2 = ((Integer) obj3).intValue();
                this.f7833b.lambda$write$9((String) obj, iIntValue, iIntValue2);
                break;
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                int iIntValue4 = ((Integer) obj3).intValue();
                this.f7833b.lambda$write$6((char[]) obj, iIntValue3, iIntValue4);
                break;
        }
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7832a) {
            case 0:
                return this.f7833b.lambda$append$1((CharSequence) obj);
            default:
                return this.f7833b.lambda$append$0(((Character) obj).charValue());
        }
    }

    @Override // org.apache.commons.io.function.IOTriFunction
    public Object apply(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Integer) obj2).intValue();
        int iIntValue2 = ((Integer) obj3).intValue();
        return this.f7833b.lambda$append$2((CharSequence) obj, iIntValue, iIntValue2);
    }
}
