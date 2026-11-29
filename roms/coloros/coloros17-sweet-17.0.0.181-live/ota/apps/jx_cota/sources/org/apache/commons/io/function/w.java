package org.apache.commons.io.function;

import java.io.IOException;
import java.util.function.BiFunction;
import org.apache.commons.io.IOIndexedException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class w implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7778a;

    public /* synthetic */ w(int i7) {
        this.f7778a = i7;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f7778a) {
            case 0:
                return IOStreams.lambda$forAll$0((Integer) obj, (IOException) obj2);
            case 1:
                return new IOIndexedException(((Integer) obj).intValue(), (IOException) obj2);
            default:
                return IOStream.lambda$forAll$10((Integer) obj, (IOException) obj2);
        }
    }
}
