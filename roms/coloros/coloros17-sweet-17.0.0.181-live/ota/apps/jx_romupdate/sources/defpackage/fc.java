package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract class fc extends OutputStream {
    public abstract long position();

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public abstract void writeFully(byte[] bArr, int i, int i2, long j);

    public void writeFully(byte[] bArr, long j) {
        writeFully(bArr, 0, bArr.length, j);
    }
}
