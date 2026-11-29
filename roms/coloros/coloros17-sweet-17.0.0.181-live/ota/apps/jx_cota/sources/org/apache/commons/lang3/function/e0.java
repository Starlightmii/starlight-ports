package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e0 implements FailableIntPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableIntPredicate f7873b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableIntPredicate f7874c;

    public /* synthetic */ e0(FailableIntPredicate failableIntPredicate, FailableIntPredicate failableIntPredicate2, int i7) {
        this.f7872a = i7;
        this.f7873b = failableIntPredicate;
        this.f7874c = failableIntPredicate2;
    }

    @Override // org.apache.commons.lang3.function.FailableIntPredicate
    public final boolean test(int i7) {
        switch (this.f7872a) {
            case 0:
                return this.f7873b.lambda$and$2(this.f7874c, i7);
            default:
                return this.f7873b.lambda$or$4(this.f7874c, i7);
        }
    }
}
