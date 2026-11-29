package org.apache.commons.io.function;

import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements IOFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ IOFunction f7760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function f7761c;

    public /* synthetic */ n(IOFunction iOFunction, Function function, int i7) {
        this.f7759a = i7;
        this.f7760b = iOFunction;
        this.f7761c = function;
    }

    @Override // org.apache.commons.io.function.IOFunction
    public final Object apply(Object obj) {
        switch (this.f7759a) {
            case 0:
                return this.f7760b.lambda$compose$5(this.f7761c, obj);
            default:
                return this.f7760b.lambda$andThen$1(this.f7761c, obj);
        }
    }
}
