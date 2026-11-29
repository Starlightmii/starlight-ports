package org.apache.commons.compress.archivers.examples;

import java.io.Closeable;
import java.io.IOException;
import org.apache.commons.compress.archivers.examples.CloseableConsumer;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public interface CloseableConsumer {
    public static final CloseableConsumer CLOSING_CONSUMER;
    public static final CloseableConsumer NULL_CONSUMER;

    static {
        final int i = 0;
        CLOSING_CONSUMER = new CloseableConsumer() { // from class: c5
            @Override // org.apache.commons.compress.archivers.examples.CloseableConsumer
            public final void accept(Closeable closeable) throws IOException {
                switch (i) {
                    case 0:
                        closeable.close();
                        break;
                    default:
                        CloseableConsumer.lambda$static$0(closeable);
                        break;
                }
            }
        };
        final int i2 = 1;
        NULL_CONSUMER = new CloseableConsumer() { // from class: c5
            @Override // org.apache.commons.compress.archivers.examples.CloseableConsumer
            public final void accept(Closeable closeable) throws IOException {
                switch (i2) {
                    case 0:
                        closeable.close();
                        break;
                    default:
                        CloseableConsumer.lambda$static$0(closeable);
                        break;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$static$0(Closeable closeable) {
    }

    void accept(Closeable closeable);
}
