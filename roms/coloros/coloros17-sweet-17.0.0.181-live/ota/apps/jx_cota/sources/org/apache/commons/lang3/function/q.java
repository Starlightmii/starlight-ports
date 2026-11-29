package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q implements FailableBiPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableBiPredicate f7912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableBiPredicate f7913c;

    public /* synthetic */ q(FailableBiPredicate failableBiPredicate, FailableBiPredicate failableBiPredicate2, int i7) {
        this.f7911a = i7;
        this.f7912b = failableBiPredicate;
        this.f7913c = failableBiPredicate2;
    }

    @Override // org.apache.commons.lang3.function.FailableBiPredicate
    public final boolean test(Object obj, Object obj2) {
        switch (this.f7911a) {
            case 0:
                return this.f7912b.lambda$and$2(this.f7913c, obj, obj2);
            default:
                return this.f7912b.lambda$or$4(this.f7913c, obj, obj2);
        }
    }
}
