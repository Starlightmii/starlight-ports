package org.apache.commons.io.function;

import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOBinaryOperator f7746b;

    public /* synthetic */ g(IOBinaryOperator iOBinaryOperator, int i7) {
        this.f7745a = i7;
        this.f7746b = iOBinaryOperator;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i7 = this.f7745a;
        IOBinaryOperator iOBinaryOperator = this.f7746b;
        switch (i7) {
            case 0:
                return iOBinaryOperator.lambda$asBinaryOperator$2(obj, obj2);
            case 1:
                return Erase.apply(iOBinaryOperator, obj, obj2);
            case 2:
                return Erase.apply(iOBinaryOperator, obj, obj2);
            default:
                return Erase.apply(iOBinaryOperator, obj, obj2);
        }
    }
}
