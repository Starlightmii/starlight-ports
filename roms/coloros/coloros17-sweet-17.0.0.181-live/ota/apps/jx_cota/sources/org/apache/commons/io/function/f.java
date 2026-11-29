package org.apache.commons.io.function;

import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOBiFunction f7744b;

    public /* synthetic */ f(IOBiFunction iOBiFunction, int i7) {
        this.f7743a = i7;
        this.f7744b = iOBiFunction;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i7 = this.f7743a;
        IOBiFunction iOBiFunction = this.f7744b;
        switch (i7) {
            case 0:
                return iOBiFunction.lambda$asBiFunction$1(obj, obj2);
            default:
                return Erase.apply(iOBiFunction, obj, obj2);
        }
    }
}
