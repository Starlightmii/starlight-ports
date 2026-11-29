package org.apache.commons.io.function;

import java.util.function.IntSupplier;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOIntSupplier {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default int lambda$asIntSupplier$0() {
        return Uncheck.getAsInt(this);
    }

    default IntSupplier asIntSupplier() {
        return new IntSupplier() { // from class: org.apache.commons.io.function.o
            @Override // java.util.function.IntSupplier
            public final int getAsInt() {
                return this.f7762a.lambda$asIntSupplier$0();
            }
        };
    }

    int getAsInt();
}
