package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u0 implements FailableToLongBiFunction, FailableToLongFunction {
    @Override // org.apache.commons.lang3.function.FailableToLongFunction
    public long applyAsLong(Object obj) {
        return FailableToLongFunction.lambda$static$0(obj);
    }

    @Override // org.apache.commons.lang3.function.FailableToLongBiFunction
    public long applyAsLong(Object obj, Object obj2) {
        return FailableToLongBiFunction.lambda$static$0(obj, obj2);
    }
}
