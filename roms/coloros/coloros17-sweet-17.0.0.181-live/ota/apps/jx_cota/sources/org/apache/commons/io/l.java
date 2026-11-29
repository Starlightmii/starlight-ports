package org.apache.commons.io;

import java.util.function.Supplier;
import org.apache.commons.io.input.CharSequenceInputStream;
import org.apache.commons.io.input.ReaderInputStream;
import org.apache.commons.lang3.Functions;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableSupplier;
import org.apache.commons.lang3.text.StrBuilder;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7820b;

    public /* synthetic */ l(int i7, Object obj) {
        this.f7819a = i7;
        this.f7820b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i7 = this.f7819a;
        Object obj = this.f7820b;
        switch (i7) {
            case 0:
                return IOCase.lambda$forName$1((String) obj);
            case 1:
                return ((CharSequenceInputStream.Builder) obj).lambda$setCharsetEncoder$1();
            case 2:
                return ((ReaderInputStream.Builder) obj).lambda$setCharsetEncoder$0();
            case 3:
                return Functions.get((Functions.FailableSupplier) obj);
            case 4:
                return Failable.get((FailableSupplier) obj);
            default:
                return ((StrBuilder) obj).getNullText();
        }
    }
}
