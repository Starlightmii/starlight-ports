package org.apache.commons.io.function;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOTriFunction<T, U, V, R> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default Object lambda$andThen$0(IOFunction iOFunction, Object obj, Object obj2, Object obj3) {
        return iOFunction.apply(apply(obj, obj2, obj3));
    }

    default <W> IOTriFunction<T, U, V, W> andThen(IOFunction<? super R, ? extends W> iOFunction) {
        Objects.requireNonNull(iOFunction);
        return new org.apache.commons.io.i(10, this, iOFunction);
    }

    R apply(T t9, U u2, V v10);
}
