package org.apache.commons.compress.harmony.unpack200;

import java.util.function.IntFunction;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Functions;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7690b;

    public /* synthetic */ c(int i7, Object obj) {
        this.f7689a = i7;
        this.f7690b = obj;
    }

    @Override // java.util.function.IntFunction
    public final Object apply(int i7) {
        int i10 = this.f7689a;
        Object obj = this.f7690b;
        switch (i10) {
            case 0:
                return ((CpBands) obj).lambda$parseCpString$2(i7);
            case 1:
                return ArrayUtils.lambda$toObject$7((long[]) obj, i7);
            case 2:
                return ArrayUtils.lambda$toObject$8((short[]) obj, i7);
            case 3:
                return ArrayUtils.lambda$toObject$2((byte[]) obj, i7);
            case 4:
                return ArrayUtils.lambda$toObject$5((float[]) obj, i7);
            case 5:
                return ArrayUtils.lambda$toObject$3((char[]) obj, i7);
            case 6:
                return ArrayUtils.lambda$toObject$6((int[]) obj, i7);
            case 7:
                return ArrayUtils.lambda$toObject$1((boolean[]) obj, i7);
            case 8:
                return ArrayUtils.lambda$toObject$4((double[]) obj, i7);
            default:
                return Functions.lambda$tryWithResources$16((Functions.FailableRunnable[]) obj, i7);
        }
    }
}
