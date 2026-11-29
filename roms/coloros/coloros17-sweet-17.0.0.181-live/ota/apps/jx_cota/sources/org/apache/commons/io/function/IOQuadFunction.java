package org.apache.commons.io.function;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOQuadFunction<T, U, V, W, R> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object lambda$andThen$0(IOFunction iOFunction, Object obj, Object obj2, Object obj3, Object obj4) {
        return iOFunction.apply(apply(obj, obj2, obj3, obj4));
    }

    default <X> IOQuadFunction<T, U, V, W, X> andThen(IOFunction<? super R, ? extends X> iOFunction) {
        Objects.requireNonNull(iOFunction);
        return new org.apache.commons.io.i(8, this, iOFunction);
    }

    R apply(T t9, U u2, V v10, W w10);
}
