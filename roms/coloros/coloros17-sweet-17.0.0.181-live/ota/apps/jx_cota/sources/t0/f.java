package t0;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class f extends b {
    public f(byte[] bArr) {
        super(bArr);
        this.f9326a.mark(Integer.MAX_VALUE);
    }

    public final void seek(long j) throws IOException {
        int i7 = this.f9328c;
        if (i7 > j) {
            this.f9328c = 0;
            this.f9326a.reset();
        } else {
            j -= (long) i7;
        }
        b((int) j);
    }

    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f9326a.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
