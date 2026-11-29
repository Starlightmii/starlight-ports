package org.apache.commons.io.function;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOPredicate f7770b;

    public /* synthetic */ s(IOPredicate iOPredicate, int i7) {
        this.f7769a = i7;
        this.f7770b = iOPredicate;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7769a;
        IOPredicate iOPredicate = this.f7770b;
        switch (i7) {
            case 0:
                return iOPredicate.lambda$asPredicate$2(obj);
            case 1:
                return Erase.test(iOPredicate, obj);
            case 2:
                return Erase.test(iOPredicate, obj);
            case 3:
                return Erase.test(iOPredicate, obj);
            default:
                return Erase.test(iOPredicate, obj);
        }
    }
}
