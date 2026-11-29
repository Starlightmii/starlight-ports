package org.apache.commons.io.function;

import java.util.Objects;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOBiConsumer<T, U> {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* synthetic */ default void lambda$andThen$0(IOBiConsumer iOBiConsumer, Object obj, Object obj2) {
        accept(obj, obj2);
        iOBiConsumer.accept(obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$asBiConsumer$1(Object obj, Object obj2) {
        Uncheck.accept(this, obj, obj2);
    }

    static <T, U> IOBiConsumer<T, U> noop() {
        return Constants.IO_BI_CONSUMER;
    }

    void accept(T t9, U u2);

    default IOBiConsumer<T, U> andThen(IOBiConsumer<? super T, ? super U> iOBiConsumer) {
        Objects.requireNonNull(iOBiConsumer);
        return new org.apache.commons.io.i(5, this, iOBiConsumer);
    }

    default BiConsumer<T, U> asBiConsumer() {
        return new d(this, 0);
    }
}
