package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOFunction f7757b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IOFunction f7758c;

    public /* synthetic */ m(IOFunction iOFunction, IOFunction iOFunction2, int i7) {
        this.f7756a = i7;
        this.f7757b = iOFunction;
        this.f7758c = iOFunction2;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        switch (this.f7756a) {
            case 0:
                return this.f7757b.lambda$andThen$3(this.f7758c, obj);
            default:
                return this.f7757b.lambda$compose$6(this.f7758c, obj);
        }
    }
}
