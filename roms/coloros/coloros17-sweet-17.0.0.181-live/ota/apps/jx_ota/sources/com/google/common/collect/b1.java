package com.google.common.collect;

import java.util.Comparator;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b1 implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6280b;

    public /* synthetic */ b1(Object obj, int i9) {
        this.f6279a = i9;
        this.f6280b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Object obj2 = this.f6280b;
        switch (this.f6279a) {
            case 0:
                Object objApply = ((Function) obj2).apply(obj);
                objApply.getClass();
                return objApply;
            case 1:
                return ((Stream) ((Function) obj2).apply(obj)).peek(new f1());
            case 2:
                Object objApply2 = ((Function) obj2).apply(obj);
                objApply2.getClass();
                return objApply2;
            case 3:
                return ((Stream) ((Function) obj2).apply(obj)).peek(new f1());
            default:
                int i9 = ImmutableSortedMultiset.f6218e;
                return ImmutableSortedMultiset.b((Comparator) obj2, ((a7) obj).entrySet());
        }
    }
}
