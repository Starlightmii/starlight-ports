package org.apache.commons.compress.archivers.examples;

import java.io.Closeable;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public interface CloseableConsumer {
    public static final CloseableConsumer CLOSING_CONSUMER;
    public static final CloseableConsumer NULL_CONSUMER;

    static {
        final int i7 = 0;
        CLOSING_CONSUMER = new CloseableConsumer() { // from class: org.apache.commons.compress.archivers.examples.a
            @Override // org.apache.commons.compress.archivers.examples.CloseableConsumer
            public final void accept(Closeable closeable) throws IOException {
                switch (i7) {
                    case 0:
                        closeable.close();
                        break;
                    default:
                        CloseableConsumer.lambda$static$0(closeable);
                        break;
                }
            }
        };
        final int i10 = 1;
        NULL_CONSUMER = new CloseableConsumer() { // from class: org.apache.commons.compress.archivers.examples.a
            @Override // org.apache.commons.compress.archivers.examples.CloseableConsumer
            public final void accept(Closeable closeable) throws IOException {
                switch (i10) {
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
