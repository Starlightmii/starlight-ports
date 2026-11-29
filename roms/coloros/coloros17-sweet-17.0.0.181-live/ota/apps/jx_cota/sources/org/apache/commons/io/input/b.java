package org.apache.commons.io.input;

import java.io.IOException;
import java.util.function.Supplier;
import org.apache.commons.io.output.BrokenOutputStream;
import org.apache.commons.io.output.BrokenWriter;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Supplier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7791a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOException f7792b;

    public /* synthetic */ b(IOException iOException, int i7) {
        this.f7791a = i7;
        this.f7792b = iOException;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i7 = this.f7791a;
        IOException iOException = this.f7792b;
        switch (i7) {
            case 0:
                return BrokenInputStream.lambda$new$1(iOException);
            case 1:
                return BrokenReader.lambda$new$1(iOException);
            case 2:
                return BrokenOutputStream.lambda$new$1(iOException);
            default:
                return BrokenWriter.lambda$new$1(iOException);
        }
    }
}
