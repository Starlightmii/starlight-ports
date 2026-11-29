package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r implements IOPredicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOPredicate f7767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOPredicate f7768c;

    public /* synthetic */ r(IOPredicate iOPredicate, IOPredicate iOPredicate2, int i7) {
        this.f7766a = i7;
        this.f7767b = iOPredicate;
        this.f7768c = iOPredicate2;
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public final boolean test(Object obj) {
        switch (this.f7766a) {
            case 0:
                return this.f7767b.lambda$or$4(this.f7768c, obj);
            default:
                return this.f7767b.lambda$and$1(this.f7768c, obj);
        }
    }
}
