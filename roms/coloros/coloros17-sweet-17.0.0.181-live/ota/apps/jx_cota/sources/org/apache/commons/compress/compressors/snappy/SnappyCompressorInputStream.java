package org.apache.commons.compress.compressors.snappy;

import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
public class SnappyCompressorInputStream extends AbstractLZ77CompressorInputStream {
    public static final int DEFAULT_BLOCK_SIZE = 32768;
    private static final int TAG_MASK = 3;
    private boolean endReached;
    private final int size;
    private State state;
    private int uncompressedBytesRemaining;

    /* JADX INFO: renamed from: org.apache.commons.compress.compressors.snappy.SnappyCompressorInputStream$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State;

        static {
            int[] iArr = new int[State.values().length];
            $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State = iArr;
            try {
                iArr[State.NO_BLOCK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State[State.IN_LITERAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State[State.IN_BACK_REFERENCE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public enum State {
        NO_BLOCK,
        IN_LITERAL,
        IN_BACK_REFERENCE
    }

    public SnappyCompressorInputStream(InputStream inputStream) {
        this(inputStream, 32768);
    }

    private void fill() throws IOException {
        if (this.uncompressedBytesRemaining == 0) {
            this.endReached = true;
            return;
        }
        int oneByte = readOneByte();
        if (oneByte == -1) {
            throw new IOException("Premature end of stream reading block start");
        }
        int i7 = oneByte & 3;
        if (i7 == 0) {
            int literalLength = readLiteralLength(oneByte);
            if (literalLength < 0) {
                throw new IOException("Illegal block with a negative literal size found");
            }
            this.uncompressedBytesRemaining -= literalLength;
            startLiteral(literalLength);
            this.state = State.IN_LITERAL;
            return;
        }
        if (i7 == 1) {
            int i10 = ((oneByte >> 2) & 7) + 4;
            this.uncompressedBytesRemaining -= i10;
            int i11 = (oneByte & 224) << 3;
            int oneByte2 = readOneByte();
            if (oneByte2 == -1) {
                throw new IOException("Premature end of stream reading back-reference length");
            }
            try {
                startBackReference(i11 | oneByte2, i10);
                this.state = State.IN_BACK_REFERENCE;
                return;
            } catch (IllegalArgumentException e10) {
                throw new IOException("Illegal block with bad offset found", e10);
            }
        }
        if (i7 == 2) {
            int i12 = (oneByte >> 2) + 1;
            if (i12 < 0) {
                throw new IOException("Illegal block with a negative match length found");
            }
            this.uncompressedBytesRemaining -= i12;
            try {
                startBackReference((int) ByteUtils.fromLittleEndian(this.supplier, 2), i12);
                this.state = State.IN_BACK_REFERENCE;
                return;
            } catch (IllegalArgumentException e11) {
                throw new IOException("Illegal block with bad offset found", e11);
            }
        }
        if (i7 != 3) {
            return;
        }
        int i13 = (oneByte >> 2) + 1;
        if (i13 < 0) {
            throw new IOException("Illegal block with a negative match length found");
        }
        this.uncompressedBytesRemaining -= i13;
        try {
            startBackReference(((int) ByteUtils.fromLittleEndian(this.supplier, 4)) & Integer.MAX_VALUE, i13);
            this.state = State.IN_BACK_REFERENCE;
        } catch (IllegalArgumentException e12) {
            throw new IOException("Illegal block with bad offset found", e12);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int readLiteralLength(int i7) throws IOException {
        long jFromLittleEndian;
        int oneByte = i7 >> 2;
        switch (oneByte) {
            case 60:
                oneByte = readOneByte();
                if (oneByte == -1) {
                    throw new IOException("Premature end of stream reading literal length");
                }
                return oneByte + 1;
            case 61:
                jFromLittleEndian = ByteUtils.fromLittleEndian(this.supplier, 2);
                break;
            case 62:
                jFromLittleEndian = ByteUtils.fromLittleEndian(this.supplier, 3);
                break;
            case 63:
                jFromLittleEndian = ByteUtils.fromLittleEndian(this.supplier, 4);
                break;
            default:
                return oneByte + 1;
        }
        oneByte = (int) jFromLittleEndian;
        return oneByte + 1;
    }

    private long readSize() throws IOException {
        int i7 = 0;
        long j = 0;
        while (true) {
            int oneByte = readOneByte();
            if (oneByte == -1) {
                throw new IOException("Premature end of stream reading size");
            }
            int i10 = i7 + 1;
            j |= (long) ((oneByte & 127) << (i7 * 7));
            if ((oneByte & 128) == 0) {
                return j;
            }
            i7 = i10;
        }
    }

    @Override // org.apache.commons.compress.compressors.lz77support.AbstractLZ77CompressorInputStream
    public int getSize() {
        return this.size;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i7, int i10) {
        if (i10 == 0) {
            return 0;
        }
        if (this.endReached) {
            return -1;
        }
        int i11 = AnonymousClass1.$SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State[this.state.ordinal()];
        if (i11 == 1) {
            fill();
            return read(bArr, i7, i10);
        }
        if (i11 == 2) {
            int literal = readLiteral(bArr, i7, i10);
            if (!hasMoreDataInBlock()) {
                this.state = State.NO_BLOCK;
            }
            return literal > 0 ? literal : read(bArr, i7, i10);
        }
        if (i11 != 3) {
            throw new IOException("Unknown stream state " + this.state);
        }
        int backReference = readBackReference(bArr, i7, i10);
        if (!hasMoreDataInBlock()) {
            this.state = State.NO_BLOCK;
        }
        return backReference > 0 ? backReference : read(bArr, i7, i10);
    }

    public SnappyCompressorInputStream(InputStream inputStream, int i7) {
        super(inputStream, i7);
        this.state = State.NO_BLOCK;
        int size = (int) readSize();
        this.size = size;
        this.uncompressedBytesRemaining = size;
    }
}
