package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i0 implements FailableIntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7886a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableIntUnaryOperator f7887b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableIntUnaryOperator f7888c;

    public /* synthetic */ i0(FailableIntUnaryOperator failableIntUnaryOperator, FailableIntUnaryOperator failableIntUnaryOperator2, int i7) {
        this.f7886a = i7;
        this.f7887b = failableIntUnaryOperator;
        this.f7888c = failableIntUnaryOperator2;
    }

    @Override // org.apache.commons.lang3.function.FailableIntUnaryOperator
    public final int applyAsInt(int i7) {
        switch (this.f7886a) {
            case 0:
                return this.f7887b.lambda$compose$3(this.f7888c, i7);
            default:
                return this.f7887b.lambda$andThen$2(this.f7888c, i7);
        }
    }
}
