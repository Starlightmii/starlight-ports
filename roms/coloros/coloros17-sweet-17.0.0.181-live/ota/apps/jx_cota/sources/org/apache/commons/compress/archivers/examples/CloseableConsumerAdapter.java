package org.apache.commons.compress.archivers.examples;

import java.io.Closeable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class CloseableConsumerAdapter implements Closeable {
    private Closeable closeable;
    private final CloseableConsumer consumer;

    public CloseableConsumerAdapter(CloseableConsumer closeableConsumer) {
        Objects.requireNonNull(closeableConsumer, "consumer");
        this.consumer = closeableConsumer;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Closeable closeable = this.closeable;
        if (closeable != null) {
            this.consumer.accept(closeable);
        }
    }

    public <C extends Closeable> C track(C c5) {
        this.closeable = c5;
        return c5;
    }
}
