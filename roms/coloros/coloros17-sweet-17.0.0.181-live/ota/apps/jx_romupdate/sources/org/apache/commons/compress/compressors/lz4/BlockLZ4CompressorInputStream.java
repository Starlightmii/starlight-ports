package org.apache.commons.compress.compressors.lz4;

import defpackage.k3;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BlockLZ4CompressorInputStream extends AbstractLZ77CompressorInputStream {
    static final int BACK_REFERENCE_SIZE_MASK = 15;
    static final int LITERAL_SIZE_MASK = 240;
    static final int SIZE_BITS = 4;
    static final int WINDOW_SIZE = 65536;
    private int nextBackReferenceSize;
    private a state;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public enum a {
        NO_BLOCK,
        IN_LITERAL,
        LOOKING_FOR_BACK_REFERENCE,
        IN_BACK_REFERENCE,
        EOF
    }

    public BlockLZ4CompressorInputStream(InputStream inputStream) {
        super(inputStream, 65536);
        this.state = a.NO_BLOCK;
    }

    private boolean initializeBackReference() throws IOException {
        try {
            int iFromLittleEndian = (int) ByteUtils.fromLittleEndian(this.supplier, 2);
            int i = this.nextBackReferenceSize;
            long sizeBytes = i;
            if (i == 15) {
                sizeBytes += readSizeBytes();
            }
            if (sizeBytes < 0) {
                k3.y("Illegal block with a negative match length found");
                return false;
            }
            try {
                startBackReference(iFromLittleEndian, sizeBytes + 4);
                this.state = a.IN_BACK_REFERENCE;
                return true;
            } catch (IllegalArgumentException e) {
                throw new IOException("Illegal block with bad offset found", e);
            }
        } catch (IOException e2) {
            if (this.nextBackReferenceSize == 0) {
                return false;
            }
            throw e2;
        }
    }

    private long readSizeBytes() throws IOException {
        int oneByte;
        long j = 0;
        do {
            oneByte = readOneByte();
            if (oneByte == -1) {
                k3.y("Premature end of stream while parsing length");
                return 0L;
            }
            j += (long) oneByte;
        } while (oneByte == 255);
        return j;
    }

    private void readSizes() throws IOException {
        int oneByte = readOneByte();
        if (oneByte == -1) {
            k3.y("Premature end of stream while looking for next block");
            return;
        }
        this.nextBackReferenceSize = oneByte & 15;
        long sizeBytes = (oneByte & LITERAL_SIZE_MASK) >> 4;
        if (sizeBytes == 15) {
            sizeBytes += readSizeBytes();
        }
        if (sizeBytes < 0) {
            k3.y("Illegal block with a negative literal size found");
        } else {
            startLiteral(sizeBytes);
            this.state = a.IN_LITERAL;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        int i3 = org.apache.commons.compress.compressors.lz4.a.$SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State[this.state.ordinal()];
        if (i3 == 1) {
            return -1;
        }
        if (i3 == 2) {
            readSizes();
        } else if (i3 != 3) {
            if (i3 != 4) {
                if (i3 != 5) {
                    k3.z(this.state, "Unknown stream state ");
                    return 0;
                }
            } else if (!initializeBackReference()) {
                this.state = a.EOF;
                return -1;
            }
            int backReference = readBackReference(bArr, i, i2);
            if (!hasMoreDataInBlock()) {
                this.state = a.NO_BLOCK;
            }
            return backReference > 0 ? backReference : read(bArr, i, i2);
        }
        int literal = readLiteral(bArr, i, i2);
        if (!hasMoreDataInBlock()) {
            this.state = a.LOOKING_FOR_BACK_REFERENCE;
        }
        return literal > 0 ? literal : read(bArr, i, i2);
    }
}
