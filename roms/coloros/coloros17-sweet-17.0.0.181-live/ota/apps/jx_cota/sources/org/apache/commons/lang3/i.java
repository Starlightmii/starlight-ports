package org.apache.commons.lang3;

import java.util.function.Function;
import org.apache.commons.lang3.concurrent.Memoizer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i implements Function {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function f7937b;

    public /* synthetic */ i(Function function, int i7) {
        this.f7936a = i7;
        this.f7937b = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i7 = this.f7936a;
        Function function = this.f7937b;
        switch (i7) {
            case 0:
                return function.apply((Enum) obj);
            default:
                return Memoizer.lambda$new$3(function, obj);
        }
    }
}
