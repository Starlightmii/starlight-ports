package org.apache.commons.io.function;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements IOBiConsumer, IOFunction, IOPredicate, IOTriConsumer, IOUnaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7733a;

    public /* synthetic */ a(int i7) {
        this.f7733a = i7;
    }

    @Override // org.apache.commons.io.function.IOBiConsumer
    public void accept(Object obj, Object obj2) {
        Constants.lambda$static$0(obj, obj2);
    }

    @Override // org.apache.commons.io.function.IOFunction
    public Object apply(Object obj) {
        switch (this.f7733a) {
            case 1:
                return Constants.lambda$static$2(obj);
            default:
                return IOUnaryOperator.lambda$identity$0(obj);
        }
    }

    @Override // org.apache.commons.io.function.IOPredicate
    public boolean test(Object obj) {
        switch (this.f7733a) {
            case 2:
                return Constants.lambda$static$3(obj);
            case 3:
                return Constants.lambda$static$4(obj);
            default:
                return Objects.isNull(obj);
        }
    }

    @Override // org.apache.commons.io.function.IOTriConsumer
    public void accept(Object obj, Object obj2, Object obj3) {
        Constants.lambda$static$5(obj, obj2, obj3);
    }
}
