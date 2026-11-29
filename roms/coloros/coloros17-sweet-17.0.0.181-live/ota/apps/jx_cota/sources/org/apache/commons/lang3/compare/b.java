package org.apache.commons.lang3.compare;

import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Predicate {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7850a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Comparable f7851b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Comparable f7852c;

    public /* synthetic */ b(Comparable comparable, Comparable comparable2, int i7) {
        this.f7850a = i7;
        this.f7851b = comparable;
        this.f7852c = comparable2;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        Comparable comparable = (Comparable) obj;
        switch (this.f7850a) {
            case 0:
                return ComparableUtils.lambda$between$0(this.f7851b, this.f7852c, comparable);
            default:
                return ComparableUtils.lambda$betweenExclusive$1(this.f7851b, this.f7852c, comparable);
        }
    }
}
