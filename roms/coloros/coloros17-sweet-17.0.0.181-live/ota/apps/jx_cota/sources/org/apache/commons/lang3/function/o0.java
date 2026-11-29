package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o0 implements FailableLongUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7906a;

    public /* synthetic */ o0(int i7) {
        this.f7906a = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableLongUnaryOperator
    public final long applyAsLong(long j) {
        switch (this.f7906a) {
            case 0:
                return FailableLongUnaryOperator.lambda$identity$1(j);
            default:
                return FailableLongUnaryOperator.lambda$static$0(j);
        }
    }
}
