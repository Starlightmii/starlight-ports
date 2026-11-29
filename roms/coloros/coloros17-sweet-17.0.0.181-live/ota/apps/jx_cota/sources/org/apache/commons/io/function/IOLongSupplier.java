package org.apache.commons.io.function;

import java.util.function.LongSupplier;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOLongSupplier {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default long lambda$asSupplier$0() {
        return Uncheck.getAsLong(this);
    }

    default LongSupplier asSupplier() {
        return new LongSupplier() { // from class: org.apache.commons.io.function.p
            @Override // java.util.function.LongSupplier
            public final long getAsLong() {
                return this.f7763a.lambda$asSupplier$0();
            }
        };
    }

    long getAsLong();
}
