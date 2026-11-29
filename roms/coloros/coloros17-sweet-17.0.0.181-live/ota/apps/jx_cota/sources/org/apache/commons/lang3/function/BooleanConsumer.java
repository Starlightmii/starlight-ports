package org.apache.commons.lang3.function;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface BooleanConsumer {
    public static final BooleanConsumer NOP = new a();

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$andThen$1(BooleanConsumer booleanConsumer, boolean z10) {
        accept(z10);
        booleanConsumer.accept(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(boolean z10) {
    }

    static BooleanConsumer nop() {
        return NOP;
    }

    void accept(boolean z10);

    default BooleanConsumer andThen(final BooleanConsumer booleanConsumer) {
        Objects.requireNonNull(booleanConsumer);
        return new BooleanConsumer() { // from class: org.apache.commons.lang3.function.b
            @Override // org.apache.commons.lang3.function.BooleanConsumer
            public final void accept(boolean z10) {
                this.f7863a.lambda$andThen$1(booleanConsumer, z10);
            }
        };
    }
}
