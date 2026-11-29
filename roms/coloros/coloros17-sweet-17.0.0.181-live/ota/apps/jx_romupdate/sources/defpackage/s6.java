package defpackage;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import org.apache.commons.compress.utils.ExactMath;
import org.apache.commons.compress.utils.InputStreamStatistics;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class s6 extends InputStream implements InputStreamStatistics {
    private i4 bits;
    private final x4 buffer = new x4(32768);
    private final int dictionarySize;
    private h4 distanceTree;
    private final InputStream in;
    private h4 lengthTree;
    private h4 literalTree;
    private final int minimumMatchLength;
    private final int numberOfTrees;
    private long treeSizes;
    private long uncompressedCount;

    public s6(int i, int i2, InputStream inputStream) {
        if (i != 4096 && i != 8192) {
            k3.w("The dictionary size must be 4096 or 8192");
            throw null;
        }
        if (i2 != 2 && i2 != 3) {
            k3.w("The number of trees must be 2 or 3");
            throw null;
        }
        this.dictionarySize = i;
        this.numberOfTrees = i2;
        this.minimumMatchLength = i2;
        this.in = inputStream;
    }

    private void fillBuffer() throws IOException {
        init();
        int iNextBit = this.bits.nextBit();
        if (iNextBit == -1) {
            return;
        }
        if (iNextBit == 1) {
            h4 h4Var = this.literalTree;
            i4 i4Var = this.bits;
            int iNextByte = h4Var != null ? h4Var.read(i4Var) : i4Var.nextByte();
            if (iNextByte == -1) {
                return;
            }
            this.buffer.put(iNextByte);
            return;
        }
        int i = this.dictionarySize == 4096 ? 6 : 7;
        int iNextBits = (int) this.bits.nextBits(i);
        int i2 = this.distanceTree.read(this.bits);
        if (i2 != -1 || iNextBits > 0) {
            int i3 = (i2 << i) | iNextBits;
            int iAdd = this.lengthTree.read(this.bits);
            if (iAdd == 63) {
                long jNextBits = this.bits.nextBits(8);
                if (jNextBits == -1) {
                    return;
                } else {
                    iAdd = ExactMath.add(iAdd, jNextBits);
                }
            }
            this.buffer.copy(i3 + 1, iAdd + this.minimumMatchLength);
        }
    }

    private void init() throws IOException {
        if (this.bits == null) {
            o5 o5Var = new o5(b5.x(this.in));
            try {
                if (this.numberOfTrees == 3) {
                    this.literalTree = h4.decode(o5Var, CpioConstants.C_IRUSR);
                }
                this.lengthTree = h4.decode(o5Var, 64);
                this.distanceTree = h4.decode(o5Var, 64);
                this.treeSizes += o5Var.getByteCount();
                o5Var.close();
                this.bits = new i4(this.in);
            } catch (Throwable th) {
                try {
                    o5Var.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.in.close();
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getCompressedCount() {
        return this.bits.getBytesRead() + this.treeSizes;
    }

    @Override // org.apache.commons.compress.utils.InputStreamStatistics
    public long getUncompressedCount() {
        return this.uncompressedCount;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (!this.buffer.available()) {
            try {
                fillBuffer();
            } catch (IllegalArgumentException e) {
                throw new IOException("bad IMPLODE stream", e);
            }
        }
        int i = this.buffer.get();
        if (i > -1) {
            this.uncompressedCount++;
        }
        return i;
    }
}
