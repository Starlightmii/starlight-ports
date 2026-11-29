package org.apache.commons.lang3.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a0 implements FailableFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FailableFunction f7861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FailableFunction f7862c;

    public /* synthetic */ a0(FailableFunction failableFunction, FailableFunction failableFunction2, int i7) {
        this.f7860a = i7;
        this.f7861b = failableFunction;
        this.f7862c = failableFunction2;
    }

    @Override // org.apache.commons.lang3.function.FailableFunction
    public final Object apply(Object obj) {
        switch (this.f7860a) {
            case 0:
                return this.f7861b.lambda$compose$3(this.f7862c, obj);
            default:
                return this.f7861b.lambda$andThen$2(this.f7862c, obj);
        }
    }
}
