package org.apache.commons.compress.compressors.pack200;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
abstract class AbstractStreamBridge extends FilterOutputStream {
    private InputStream inputStream;
    private final Object inputStreamLock;

    public AbstractStreamBridge() {
        this(null);
    }

    public abstract InputStream createInputStream();

    public InputStream getInputStream() {
        synchronized (this.inputStreamLock) {
            try {
                if (this.inputStream == null) {
                    this.inputStream = createInputStream();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.inputStream;
    }

    public void stop() throws IOException {
        close();
        synchronized (this.inputStreamLock) {
            try {
                InputStream inputStream = this.inputStream;
                if (inputStream != null) {
                    inputStream.close();
                    this.inputStream = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public AbstractStreamBridge(OutputStream outputStream) {
        super(outputStream);
        this.inputStreamLock = new Object();
    }
}
