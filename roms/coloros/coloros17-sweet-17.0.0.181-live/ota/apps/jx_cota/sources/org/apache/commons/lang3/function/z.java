package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z implements FailableDoubleUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableDoubleUnaryOperator f7931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableDoubleUnaryOperator f7932c;

    public /* synthetic */ z(FailableDoubleUnaryOperator failableDoubleUnaryOperator, FailableDoubleUnaryOperator failableDoubleUnaryOperator2, int i7) {
        this.f7930a = i7;
        this.f7931b = failableDoubleUnaryOperator;
        this.f7932c = failableDoubleUnaryOperator2;
    }

    @Override // org.apache.commons.lang3.function.FailableDoubleUnaryOperator
    public final double applyAsDouble(double d) {
        switch (this.f7930a) {
            case 0:
                return this.f7931b.lambda$compose$3(this.f7932c, d);
            default:
                return this.f7931b.lambda$andThen$2(this.f7932c, d);
        }
    }
}
