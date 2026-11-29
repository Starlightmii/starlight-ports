package org.apache.commons.io.function;

import java.util.function.Supplier;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOSupplier<T> {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default Object lambda$asSupplier$0() {
        return Uncheck.get(this);
    }

    default Supplier<T> asSupplier() {
        return new u(this, 1);
    }

    T get();
}
