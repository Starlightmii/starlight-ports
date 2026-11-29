package org.apache.commons.compress.harmony.archive.internal.nls;

import java.util.function.IntFunction;
import org.apache.commons.lang3.ClassUtils;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object[] f7647b;

    public /* synthetic */ b(Object[] objArr, int i7) {
        this.f7646a = i7;
        this.f7647b = objArr;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        int i10 = this.f7646a;
        Object[] objArr = this.f7647b;
        switch (i10) {
            case 0:
                return Messages.lambda$format$0(objArr, i7);
            default:
                return ClassUtils.lambda$toClass$7(objArr, i7);
        }
    }
}
