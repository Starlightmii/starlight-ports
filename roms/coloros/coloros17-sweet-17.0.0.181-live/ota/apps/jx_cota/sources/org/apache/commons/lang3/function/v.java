package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements FailableDoublePredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableDoublePredicate f7925b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableDoublePredicate f7926c;

    public /* synthetic */ v(FailableDoublePredicate failableDoublePredicate, FailableDoublePredicate failableDoublePredicate2, int i7) {
        this.f7924a = i7;
        this.f7925b = failableDoublePredicate;
        this.f7926c = failableDoublePredicate2;
    }

    @Override // org.apache.commons.lang3.function.FailableDoublePredicate
    public final boolean test(double d) {
        switch (this.f7924a) {
            case 0:
                return this.f7925b.lambda$or$4(this.f7926c, d);
            default:
                return this.f7925b.lambda$and$2(this.f7926c, d);
        }
    }
}
