package org.apache.commons.compress.compressors.pack200;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public enum Pack200Strategy {
    IN_MEMORY { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.1
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public a newStreamBridge() {
            return new b(new ByteArrayOutputStream());
        }
    },
    TEMP_FILE { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.2
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public a newStreamBridge() throws IOException {
            return new b();
        }
    };

    Pack200Strategy(AnonymousClass1 anonymousClass1) {
    }

    public abstract a newStreamBridge() throws IOException;
}
