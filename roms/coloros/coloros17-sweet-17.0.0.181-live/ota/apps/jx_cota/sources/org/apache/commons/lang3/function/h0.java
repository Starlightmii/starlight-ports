package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h0 implements FailableIntUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7883a;

    public /* synthetic */ h0(int i7) {
        this.f7883a = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableIntUnaryOperator
    public final int applyAsInt(int i7) {
        switch (this.f7883a) {
            case 0:
                return FailableIntUnaryOperator.lambda$static$0(i7);
            default:
                return FailableIntUnaryOperator.lambda$identity$1(i7);
        }
    }
}
