package org.apache.commons.lang3;

import java.util.function.BiFunction;
import org.apache.commons.lang3.function.Failable;
import org.apache.commons.lang3.function.FailableBiFunction;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements BiFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7944b;

    public /* synthetic */ l(int i7, Object obj) {
        this.f7943a = i7;
        this.f7944b = obj;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        int i7 = this.f7943a;
        Object obj3 = this.f7944b;
        switch (i7) {
            case 0:
                return Functions.apply((Functions.FailableBiFunction) obj3, obj, obj2);
            default:
                return Failable.apply((FailableBiFunction) obj3, obj, obj2);
        }
    }
}
