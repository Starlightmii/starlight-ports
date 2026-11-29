package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements FailableLongPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableLongPredicate f7898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableLongPredicate f7899c;

    public /* synthetic */ l0(FailableLongPredicate failableLongPredicate, FailableLongPredicate failableLongPredicate2, int i7) {
        this.f7897a = i7;
        this.f7898b = failableLongPredicate;
        this.f7899c = failableLongPredicate2;
    }

    @Override // org.apache.commons.lang3.function.FailableLongPredicate
    public final boolean test(long j) {
        switch (this.f7897a) {
            case 0:
                return this.f7898b.lambda$and$2(this.f7899c, j);
            default:
                return this.f7898b.lambda$or$4(this.f7899c, j);
        }
    }
}
