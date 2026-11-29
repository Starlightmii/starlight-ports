package org.apache.commons.compress.compressors.lz77support;

import com.heytap.mcssdk.constant.b;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class LZ77Compressor {
    private static final int HASH_MASK = 32767;
    private static final int HASH_SIZE = 32768;
    private static final int H_SHIFT = 5;
    private static final int NO_MATCH = -1;
    static final int NUMBER_OF_BYTES_IN_HASH = 3;
    private static final Block THE_EOD = new EOD();
    private int blockStart;
    private final Callback callback;
    private int currentPosition;
    private final int[] head;
    private boolean initialized;
    private int insertHash;
    private int lookahead;
    private int matchStart = -1;
    private int missedInserts;
    private final Parameters params;
    private final int[] prev;
    private final int wMask;
    private final byte[] window;

    public static final class BackReference extends Block {
        private final int length;
        private final int offset;

        public BackReference(int i7, int i10) {
            this.offset = i7;
            this.length = i10;
        }

        public int getLength() {
            return this.length;
        }

        public int getOffset() {
            return this.offset;
        }

        @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Block
        public Block.BlockType getType() {
            return Block.BlockType.BACK_REFERENCE;
        }

        public String toString() {
            return "BackReference with offset " + this.offset + " and length " + this.length;
        }
    }

    public static abstract class Block {

        public enum BlockType {
            LITERAL,
            BACK_REFERENCE,
            EOD
        }

        public abstract BlockType getType();
    }

    public interface Callback {
        void accept(Block block);
    }

    public static final class EOD extends Block {
        @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Block
        public Block.BlockType getType() {
            return Block.BlockType.EOD;
        }
    }

    public static final class LiteralBlock extends Block {
        private final byte[] data;
        private final int length;
        private final int offset;

        public LiteralBlock(byte[] bArr, int i7, int i10) {
            this.data = bArr;
            this.offset = i7;
            this.length = i10;
        }

        public byte[] getData() {
            return this.data;
        }

        public int getLength() {
            return this.length;
        }

        public int getOffset() {
            return this.offset;
        }

        @Override // org.apache.commons.compress.compressors.lz77support.LZ77Compressor.Block
        public Block.BlockType getType() {
            return Block.BlockType.LITERAL;
        }

        public String toString() {
            return "LiteralBlock starting at " + this.offset + " with length " + this.length;
        }
    }

    public LZ77Compressor(Parameters parameters, Callback callback) {
        Objects.requireNonNull(parameters, b.D);
        Objects.requireNonNull(callback, "callback");
        this.params = parameters;
        this.callback = callback;
        int windowSize = parameters.getWindowSize();
        this.window = new byte[windowSize * 2];
        this.wMask = windowSize - 1;
        int[] iArr = new int[32768];
        this.head = iArr;
        Arrays.fill(iArr, -1);
        this.prev = new int[windowSize];
    }

    private void catchUpMissedInserts() {
        while (true) {
            int i7 = this.missedInserts;
            if (i7 <= 0) {
                return;
            }
            int i10 = this.currentPosition;
            this.missedInserts = i7 - 1;
            insertString(i10 - i7);
        }
    }

    private void compress() {
        int iLongestMatch;
        int minBackReferenceLength = this.params.getMinBackReferenceLength();
        boolean lazyMatching = this.params.getLazyMatching();
        int lazyMatchingThreshold = this.params.getLazyMatchingThreshold();
        while (this.lookahead >= minBackReferenceLength) {
            catchUpMissedInserts();
            int iInsertString = insertString(this.currentPosition);
            if (iInsertString == -1 || iInsertString - this.currentPosition > this.params.getMaxOffset()) {
                iLongestMatch = 0;
            } else {
                iLongestMatch = longestMatch(iInsertString);
                if (lazyMatching && iLongestMatch <= lazyMatchingThreshold && this.lookahead > minBackReferenceLength) {
                    iLongestMatch = longestMatchForNextPosition(iLongestMatch);
                }
            }
            if (iLongestMatch >= minBackReferenceLength) {
                if (this.blockStart != this.currentPosition) {
                    flushLiteralBlock();
                    this.blockStart = -1;
                }
                flushBackReference(iLongestMatch);
                insertStringsInMatch(iLongestMatch);
                this.lookahead -= iLongestMatch;
                int i7 = this.currentPosition + iLongestMatch;
                this.currentPosition = i7;
                this.blockStart = i7;
            } else {
                this.lookahead--;
                int i10 = this.currentPosition + 1;
                this.currentPosition = i10;
                if (i10 - this.blockStart >= this.params.getMaxLiteralLength()) {
                    flushLiteralBlock();
                    this.blockStart = this.currentPosition;
                }
            }
        }
    }

    private void doCompress(byte[] bArr, int i7, int i10) {
        if (i10 > (this.window.length - this.currentPosition) - this.lookahead) {
            slide();
        }
        System.arraycopy(bArr, i7, this.window, this.currentPosition + this.lookahead, i10);
        int i11 = this.lookahead + i10;
        this.lookahead = i11;
        if (!this.initialized && i11 >= this.params.getMinBackReferenceLength()) {
            initialize();
        }
        if (this.initialized) {
            compress();
        }
    }

    private void flushBackReference(int i7) {
        this.callback.accept(new BackReference(this.currentPosition - this.matchStart, i7));
    }

    private void flushLiteralBlock() {
        Callback callback = this.callback;
        byte[] bArr = this.window;
        int i7 = this.blockStart;
        callback.accept(new LiteralBlock(bArr, i7, this.currentPosition - i7));
    }

    private void initialize() {
        for (int i7 = 0; i7 < 2; i7++) {
            this.insertHash = nextHash(this.insertHash, this.window[i7]);
        }
        this.initialized = true;
    }

    private int insertString(int i7) {
        int iNextHash = nextHash(this.insertHash, this.window[i7 + 2]);
        this.insertHash = iNextHash;
        int[] iArr = this.head;
        int i10 = iArr[iNextHash];
        this.prev[this.wMask & i7] = i10;
        iArr[iNextHash] = i7;
        return i10;
    }

    private void insertStringsInMatch(int i7) {
        int iMin = Math.min(i7 - 1, this.lookahead - 3);
        for (int i10 = 1; i10 <= iMin; i10++) {
            insertString(this.currentPosition + i10);
        }
        this.missedInserts = (i7 - iMin) - 1;
    }

    private int longestMatch(int i7) {
        int minBackReferenceLength = this.params.getMinBackReferenceLength() - 1;
        int iMin = Math.min(this.params.getMaxBackReferenceLength(), this.lookahead);
        int iMax = Math.max(0, this.currentPosition - this.params.getMaxOffset());
        int iMin2 = Math.min(iMin, this.params.getNiceBackReferenceLength());
        int maxCandidates = this.params.getMaxCandidates();
        for (int i10 = 0; i10 < maxCandidates && i7 >= iMax; i10++) {
            int i11 = 0;
            for (int i12 = 0; i12 < iMin; i12++) {
                byte[] bArr = this.window;
                if (bArr[i7 + i12] != bArr[this.currentPosition + i12]) {
                    break;
                }
                i11++;
            }
            if (i11 > minBackReferenceLength) {
                this.matchStart = i7;
                if (i11 >= iMin2) {
                    return i11;
                }
                minBackReferenceLength = i11;
            }
            i7 = this.prev[i7 & this.wMask];
        }
        return minBackReferenceLength;
    }

    private int longestMatchForNextPosition(int i7) {
        int i10 = this.matchStart;
        int i11 = this.insertHash;
        this.lookahead--;
        int i12 = this.currentPosition + 1;
        this.currentPosition = i12;
        int iInsertString = insertString(i12);
        int i13 = this.prev[this.currentPosition & this.wMask];
        int iLongestMatch = longestMatch(iInsertString);
        if (iLongestMatch > i7) {
            return iLongestMatch;
        }
        this.matchStart = i10;
        this.head[this.insertHash] = i13;
        this.insertHash = i11;
        this.currentPosition--;
        this.lookahead++;
        return i7;
    }

    private int nextHash(int i7, byte b10) {
        return ((b10 & 255) ^ (i7 << 5)) & HASH_MASK;
    }

    private void slide() {
        int windowSize = this.params.getWindowSize();
        int i7 = this.blockStart;
        if (i7 != this.currentPosition && i7 < windowSize) {
            flushLiteralBlock();
            this.blockStart = this.currentPosition;
        }
        byte[] bArr = this.window;
        System.arraycopy(bArr, windowSize, bArr, 0, windowSize);
        this.currentPosition -= windowSize;
        this.matchStart -= windowSize;
        this.blockStart -= windowSize;
        int i10 = 0;
        while (true) {
            int i11 = -1;
            if (i10 >= 32768) {
                break;
            }
            int[] iArr = this.head;
            int i12 = iArr[i10];
            if (i12 >= windowSize) {
                i11 = i12 - windowSize;
            }
            iArr[i10] = i11;
            i10++;
        }
        for (int i13 = 0; i13 < windowSize; i13++) {
            int[] iArr2 = this.prev;
            int i14 = iArr2[i13];
            iArr2[i13] = i14 >= windowSize ? i14 - windowSize : -1;
        }
    }

    public void finish() {
        int i7 = this.blockStart;
        int i10 = this.currentPosition;
        if (i7 != i10 || this.lookahead > 0) {
            this.currentPosition = i10 + this.lookahead;
            flushLiteralBlock();
        }
        this.callback.accept(THE_EOD);
    }

    public void prefill(byte[] bArr) {
        if (this.currentPosition != 0 || this.lookahead != 0) {
            throw new IllegalStateException("The compressor has already started to accept data, can't prefill anymore");
        }
        int iMin = Math.min(this.params.getWindowSize(), bArr.length);
        System.arraycopy(bArr, bArr.length - iMin, this.window, 0, iMin);
        if (iMin >= 3) {
            initialize();
            int i7 = iMin - 2;
            for (int i10 = 0; i10 < i7; i10++) {
                insertString(i10);
            }
            this.missedInserts = 2;
        } else {
            this.missedInserts = iMin;
        }
        this.currentPosition = iMin;
        this.blockStart = iMin;
    }

    public void compress(byte[] bArr) {
        compress(bArr, 0, bArr.length);
    }

    public void compress(byte[] bArr, int i7, int i10) {
        int windowSize = this.params.getWindowSize();
        while (i10 > windowSize) {
            doCompress(bArr, i7, windowSize);
            i7 += windowSize;
            i10 -= windowSize;
        }
        if (i10 > 0) {
            doCompress(bArr, i7, i10);
        }
    }
}
