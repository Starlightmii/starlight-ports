package org.apache.commons.lang3.function;

import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

/* JADX INFO: loaded from: classes.dex */
public class Consumers {
    private static final Consumer NOP;

    static {
        Function functionIdentity = Function.identity();
        Objects.requireNonNull(functionIdentity);
        NOP = new org.apache.commons.compress.archivers.d(17, functionIdentity);
    }

    private Consumers() {
    }

    public static <T> Consumer<T> nop() {
        return NOP;
    }
}
