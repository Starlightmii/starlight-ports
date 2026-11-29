package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b0 implements FailableFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7865a;

    public /* synthetic */ b0(int i7) {
        this.f7865a = i7;
    }

    @Override // org.apache.commons.lang3.function.FailableFunction
    public final Object apply(Object obj) {
        switch (this.f7865a) {
            case 0:
                return FailableFunction.lambda$static$0(obj);
            default:
                return FailableFunction.lambda$identity$1(obj);
        }
    }
}
