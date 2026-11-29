package defpackage;

import java.io.Closeable;
import java.util.Objects;
import org.apache.commons.compress.archivers.examples.CloseableConsumer;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class d5 implements Closeable {
    private Closeable closeable;
    private final CloseableConsumer consumer;

    public d5(CloseableConsumer closeableConsumer) {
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

    public <C extends Closeable> C track(C c) {
        this.closeable = c;
        return c;
    }
}
