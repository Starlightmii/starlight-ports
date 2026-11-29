package org.apache.commons.io.function;

import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOFunction f7755b;

    public /* synthetic */ l(IOFunction iOFunction, int i7) {
        this.f7754a = i7;
        this.f7755b = iOFunction;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i7 = this.f7754a;
        IOFunction iOFunction = this.f7755b;
        switch (i7) {
            case 0:
                return iOFunction.lambda$asFunction$4(obj);
            case 1:
                return Erase.apply(iOFunction, obj);
            case 2:
                return IOStream.lambda$flatMap$6(iOFunction, obj);
            case 3:
                return IOStream.lambda$flatMapToInt$8(iOFunction, obj);
            case 4:
                return IOStream.lambda$flatMapToLong$9(iOFunction, obj);
            default:
                return IOStream.lambda$flatMapToDouble$7(iOFunction, obj);
        }
    }
}
