package defpackage;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class x extends FilterOutputStream {
    private InputStream inputStream;
    private final Object inputStreamLock;

    public x(OutputStream outputStream) {
        super(outputStream);
        this.inputStreamLock = new Object();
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

    public x() {
        this(null);
    }
}
