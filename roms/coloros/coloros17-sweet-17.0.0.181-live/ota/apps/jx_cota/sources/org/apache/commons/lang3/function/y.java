package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class y implements FailableDoubleUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7929a;

    public /* synthetic */ y(int i7) {
        this.f7929a = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableDoubleUnaryOperator
    public final double applyAsDouble(double d) {
        switch (this.f7929a) {
            case 0:
                return FailableDoubleUnaryOperator.lambda$identity$1(d);
            default:
                return FailableDoubleUnaryOperator.lambda$static$0(d);
        }
    }
}
