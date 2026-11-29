package org.apache.commons.lang3;

import java.util.function.IntFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Class[] f7859b;

    public /* synthetic */ f(Class[] clsArr, int i7) {
        this.f7858a = i7;
        this.f7859b = clsArr;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        int i10 = this.f7858a;
        Class[] clsArr = this.f7859b;
        switch (i10) {
            case 0:
                return ClassUtils.lambda$wrappersToPrimitives$8(clsArr, i7);
            default:
                return ClassUtils.lambda$primitivesToWrappers$6(clsArr, i7);
        }
    }
}
