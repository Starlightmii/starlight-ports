package org.apache.commons.compress.compressors.pack200;

/* JADX INFO: loaded from: classes.dex */
public enum Pack200Strategy {
    IN_MEMORY { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.1
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public AbstractStreamBridge newStreamBridge() {
            return new InMemoryCachingStreamBridge();
        }
    },
    TEMP_FILE { // from class: org.apache.commons.compress.compressors.pack200.Pack200Strategy.2
        @Override // org.apache.commons.compress.compressors.pack200.Pack200Strategy
        public AbstractStreamBridge newStreamBridge() {
            return new TempFileCachingStreamBridge();
        }
    };

    public abstract AbstractStreamBridge newStreamBridge();
}
