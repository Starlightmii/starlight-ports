package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements IOBinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOComparator f7748b;

    public /* synthetic */ h(IOComparator iOComparator, int i7) {
        this.f7747a = i7;
        this.f7748b = iOComparator;
    }

    @Override // org.apache.commons.io.function.IOBiFunction
    public final Object apply(Object obj, Object obj2) {
        int i7 = this.f7747a;
        IOComparator iOComparator = this.f7748b;
        switch (i7) {
            case 0:
                return IOBinaryOperator.lambda$maxBy$0(iOComparator, obj, obj2);
            default:
                return IOBinaryOperator.lambda$minBy$1(iOComparator, obj, obj2);
        }
    }
}
