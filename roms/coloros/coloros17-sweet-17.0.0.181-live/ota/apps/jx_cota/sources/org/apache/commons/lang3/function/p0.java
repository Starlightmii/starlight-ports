package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p0 implements FailableLongUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableLongUnaryOperator f7909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableLongUnaryOperator f7910c;

    public /* synthetic */ p0(FailableLongUnaryOperator failableLongUnaryOperator, FailableLongUnaryOperator failableLongUnaryOperator2, int i7) {
        this.f7908a = i7;
        this.f7909b = failableLongUnaryOperator;
        this.f7910c = failableLongUnaryOperator2;
    }

    @Override // org.apache.commons.lang3.function.FailableLongUnaryOperator
    public final long applyAsLong(long j) {
        switch (this.f7908a) {
            case 0:
                return this.f7909b.lambda$andThen$2(this.f7910c, j);
            default:
                return this.f7909b.lambda$compose$3(this.f7910c, j);
        }
    }
}
