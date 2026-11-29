package org.apache.commons.io.function;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IORunnable {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default void lambda$asRunnable$0() {
        Uncheck.run(this);
    }

    default Runnable asRunnable() {
        return new c(this, 1);
    }

    void run();
}
