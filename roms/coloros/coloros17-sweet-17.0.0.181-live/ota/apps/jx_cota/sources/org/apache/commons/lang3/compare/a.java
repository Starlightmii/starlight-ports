package org.apache.commons.lang3.compare;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparable f7849b;

    public /* synthetic */ a(Comparable comparable, int i7) {
        this.f7848a = i7;
        this.f7849b = comparable;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i7 = this.f7848a;
        Comparable comparable = this.f7849b;
        Comparable comparable2 = (Comparable) obj;
        switch (i7) {
            case 0:
                return ComparableUtils.lambda$ge$2(comparable, comparable2);
            case 1:
                return ComparableUtils.lambda$gt$3(comparable, comparable2);
            case 2:
                return ComparableUtils.lambda$lt$5(comparable, comparable2);
            default:
                return ComparableUtils.lambda$le$4(comparable, comparable2);
        }
    }
}
