package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q0 implements FailablePredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailablePredicate f7915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailablePredicate f7916c;

    public /* synthetic */ q0(FailablePredicate failablePredicate, FailablePredicate failablePredicate2, int i7) {
        this.f7914a = i7;
        this.f7915b = failablePredicate;
        this.f7916c = failablePredicate2;
    }

    @Override // org.apache.commons.lang3.function.FailablePredicate
    public final boolean test(Object obj) {
        switch (this.f7914a) {
            case 0:
                return this.f7915b.lambda$or$4(this.f7916c, obj);
            default:
                return this.f7915b.lambda$and$2(this.f7916c, obj);
        }
    }
}
