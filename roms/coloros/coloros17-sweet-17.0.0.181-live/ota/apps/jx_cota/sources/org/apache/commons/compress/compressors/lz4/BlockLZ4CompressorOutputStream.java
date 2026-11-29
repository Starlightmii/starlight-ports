package org.apache.commons.compress.compressors.lz4;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import java.util.function.Consumer;
import okhttp3.internal.http2.Settings;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;
import org.apache.commons.compress.compressors.lz77support.Parameters;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: loaded from: classes.dex */
public class BlockLZ4CompressorOutputStream extends CompressorOutputStream {
    private static final int MIN_BACK_REFERENCE_LENGTH = 4;
    private static final int MIN_OFFSET_OF_LAST_BACK_REFERENCE = 12;
    private final LZ77Compressor compressor;
    private final Deque<byte[]> expandedBlocks;
    private boolean finished;
    private final byte[] oneByte;
    private final OutputStream os;
    private final Deque<Pair> pairs;

    /* JADX INFO: renamed from: org.apache.commons.compress.compressors.lz4.BlockLZ4CompressorOutputStream$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType;

        static {
            int[] iArr = new int[LZ77Compressor.Block.BlockType.values().length];
            $SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType = iArr;
            try {
                iArr[LZ77Compressor.Block.BlockType.LITERAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType[LZ77Compressor.Block.BlockType.BACK_REFERENCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType[LZ77Compressor.Block.BlockType.EOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static final class Pair {
        private int brLength;
        private int brOffset;
        private int literalLength;
        private final Deque<byte[]> literals = new LinkedList();
        private boolean written;

        /* JADX INFO: Access modifiers changed from: private */
        public int backReferenceLength() {
            return this.brLength;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasBeenWritten() {
            return this.written;
        }

        private static int lengths(int i7, int i10) {
            int i11 = 15;
            int iMin = Math.min(i7, 15);
            if (i10 < 4) {
                i11 = 0;
            } else if (i10 < 19) {
                i11 = i10 - 4;
            }
            return (iMin << 4) | i11;
        }

        private int literalLength() {
            int i7 = this.literalLength;
            if (i7 != 0) {
                return i7;
            }
            Iterator<byte[]> it = this.literals.iterator();
            int length = 0;
            while (it.hasNext()) {
                length += it.next().length;
            }
            this.literalLength = length;
            return length;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void prependLiteral(byte[] bArr) {
            this.literals.addFirst(bArr);
            this.literalLength += bArr.length;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void prependTo(Pair pair) {
            Iterator<byte[]> itDescendingIterator = this.literals.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                pair.prependLiteral(itDescendingIterator.next());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Pair splitWithNewBackReferenceLengthOf(int i7) {
            Pair pair = new Pair();
            pair.literals.addAll(this.literals);
            pair.brOffset = this.brOffset;
            pair.brLength = i7;
            return pair;
        }

        private static void writeLength(int i7, OutputStream outputStream) throws IOException {
            while (i7 >= 255) {
                outputStream.write(255);
                i7 -= 255;
            }
            outputStream.write(i7);
        }

        public byte[] addLiteral(LZ77Compressor.LiteralBlock literalBlock) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(literalBlock.getData(), literalBlock.getOffset(), literalBlock.getLength() + literalBlock.getOffset());
            this.literals.add(bArrCopyOfRange);
            this.literalLength += bArrCopyOfRange.length;
            return bArrCopyOfRange;
        }

        public boolean canBeWritten(int i7) {
            return hasBackReference() && i7 >= 16;
        }

        public boolean hasBackReference() {
            return this.brOffset > 0;
        }

        public int length() {
            return literalLength() + this.brLength;
        }

        public void setBackReference(LZ77Compressor.BackReference backReference) {
            if (hasBackReference()) {
                throw new IllegalStateException();
            }
            this.brOffset = backReference.getOffset();
            this.brLength = backReference.getLength();
        }

        public void writeTo(OutputStream outputStream) throws IOException {
            int iLiteralLength = literalLength();
            outputStream.write(lengths(iLiteralLength, this.brLength));
            if (iLiteralLength >= 15) {
                writeLength(iLiteralLength - 15, outputStream);
            }
            Iterator<byte[]> it = this.literals.iterator();
            while (it.hasNext()) {
                outputStream.write(it.next());
            }
            if (hasBackReference()) {
                ByteUtils.toLittleEndian(outputStream, this.brOffset, 2);
                int i7 = this.brLength;
                if (i7 - 4 >= 15) {
                    writeLength(i7 - 19, outputStream);
                }
            }
            this.written = true;
        }
    }

    public BlockLZ4CompressorOutputStream(OutputStream outputStream) {
        this(outputStream, createParameterBuilder().build());
    }

    private void addBackReference(LZ77Compressor.BackReference backReference) {
        writeBlocksAndReturnUnfinishedPair(backReference.getLength()).setBackReference(backReference);
        recordBackReference(backReference);
        clearUnusedBlocksAndPairs();
    }

    private void addLiteralBlock(LZ77Compressor.LiteralBlock literalBlock) {
        recordLiteral(writeBlocksAndReturnUnfinishedPair(literalBlock.getLength()).addLiteral(literalBlock));
        clearUnusedBlocksAndPairs();
    }

    private void clearUnusedBlocks() {
        Iterator<byte[]> it = this.expandedBlocks.iterator();
        int i7 = 0;
        int length = 0;
        while (it.hasNext()) {
            i7++;
            length += it.next().length;
            if (length >= 65536) {
                break;
            }
        }
        int size = this.expandedBlocks.size();
        while (i7 < size) {
            this.expandedBlocks.removeLast();
            i7++;
        }
    }

    private void clearUnusedBlocksAndPairs() {
        clearUnusedBlocks();
        clearUnusedPairs();
    }

    private void clearUnusedPairs() {
        Iterator<Pair> itDescendingIterator = this.pairs.descendingIterator();
        int i7 = 0;
        int length = 0;
        while (itDescendingIterator.hasNext()) {
            i7++;
            length += itDescendingIterator.next().length();
            if (length >= 65536) {
                break;
            }
        }
        int size = this.pairs.size();
        while (i7 < size && this.pairs.peekFirst().hasBeenWritten()) {
            this.pairs.removeFirst();
            i7++;
        }
    }

    public static Parameters.Builder createParameterBuilder() {
        return Parameters.builder(IcTuple.NESTED_CLASS_FLAG).withMinBackReferenceLength(4).withMaxBackReferenceLength(Settings.DEFAULT_INITIAL_WINDOW_SIZE).withMaxOffset(Settings.DEFAULT_INITIAL_WINDOW_SIZE).withMaxLiteralLength(Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    private byte[] expand(int i7, int i10) {
        byte[] bArr = new byte[i10];
        if (i7 != 1) {
            expandFromList(bArr, i7, i10);
            return bArr;
        }
        byte[] bArrPeekFirst = this.expandedBlocks.peekFirst();
        byte b10 = bArrPeekFirst[bArrPeekFirst.length - 1];
        if (b10 != 0) {
            Arrays.fill(bArr, b10);
        }
        return bArr;
    }

    private void expandFromList(byte[] bArr, int i7, int i10) {
        int length;
        int iMin;
        byte[] next;
        int i11 = i7;
        int i12 = 0;
        while (i10 > 0) {
            if (i11 > 0) {
                Iterator<byte[]> it = this.expandedBlocks.iterator();
                int length2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.length + length2 >= i11) {
                        break;
                    } else {
                        length2 += next.length;
                    }
                }
                if (next == null) {
                    throw new IllegalStateException(okio.a.f(i7, "Failed to find a block containing offset "));
                }
                length = (length2 + next.length) - i11;
                iMin = Math.min(i10, next.length - length);
            } else {
                length = -i11;
                iMin = Math.min(i10, i12 + i11);
                next = bArr;
            }
            System.arraycopy(next, length, bArr, i12, iMin);
            i11 -= iMin;
            i10 -= iMin;
            i12 += iMin;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(LZ77Compressor.Block block) throws IOException {
        int i7 = AnonymousClass1.$SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType[block.getType().ordinal()];
        if (i7 == 1) {
            addLiteralBlock((LZ77Compressor.LiteralBlock) block);
        } else if (i7 == 2) {
            addBackReference((LZ77Compressor.BackReference) block);
        } else {
            if (i7 != 3) {
                return;
            }
            writeFinalLiteralBlock();
        }
    }

    private void recordBackReference(LZ77Compressor.BackReference backReference) {
        this.expandedBlocks.addFirst(expand(backReference.getOffset(), backReference.getLength()));
    }

    private void recordLiteral(byte[] bArr) {
        this.expandedBlocks.addFirst(bArr);
    }

    private void rewriteLastPairs() {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        Iterator<Pair> itDescendingIterator = this.pairs.descendingIterator();
        int i7 = 0;
        while (itDescendingIterator.hasNext()) {
            Pair next = itDescendingIterator.next();
            if (next.hasBeenWritten()) {
                break;
            }
            int length = next.length();
            linkedList2.addFirst(Integer.valueOf(length));
            linkedList.addFirst(next);
            i7 += length;
            if (i7 >= 12) {
                break;
            }
        }
        final Deque<Pair> deque = this.pairs;
        Objects.requireNonNull(deque);
        linkedList.forEach(new Consumer() { // from class: org.apache.commons.compress.compressors.lz4.b
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                deque.remove((BlockLZ4CompressorOutputStream.Pair) obj);
            }
        });
        int size = linkedList.size();
        int iIntValue = 0;
        for (int i10 = 1; i10 < size; i10++) {
            iIntValue += ((Integer) linkedList2.get(i10)).intValue();
        }
        Pair pair = new Pair();
        if (iIntValue > 0) {
            pair.prependLiteral(expand(iIntValue, iIntValue));
        }
        Pair pair2 = (Pair) linkedList.get(0);
        int i11 = 12 - iIntValue;
        int iBackReferenceLength = pair2.hasBackReference() ? pair2.backReferenceLength() : 0;
        if (!pair2.hasBackReference() || iBackReferenceLength < 16 - iIntValue) {
            if (pair2.hasBackReference()) {
                pair.prependLiteral(expand(iIntValue + iBackReferenceLength, iBackReferenceLength));
            }
            pair2.prependTo(pair);
        } else {
            pair.prependLiteral(expand(iIntValue + i11, i11));
            this.pairs.add(pair2.splitWithNewBackReferenceLengthOf(iBackReferenceLength - i11));
        }
        this.pairs.add(pair);
    }

    private Pair writeBlocksAndReturnUnfinishedPair(int i7) throws IOException {
        writeWritablePairs(i7);
        Pair pairPeekLast = this.pairs.peekLast();
        if (pairPeekLast != null && !pairPeekLast.hasBackReference()) {
            return pairPeekLast;
        }
        Pair pair = new Pair();
        this.pairs.addLast(pair);
        return pair;
    }

    private void writeFinalLiteralBlock() throws IOException {
        rewriteLastPairs();
        for (Pair pair : this.pairs) {
            if (!pair.hasBeenWritten()) {
                pair.writeTo(this.os);
            }
        }
        this.pairs.clear();
    }

    private void writeWritablePairs(int i7) throws IOException {
        Iterator<Pair> itDescendingIterator = this.pairs.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            Pair next = itDescendingIterator.next();
            if (next.hasBeenWritten()) {
                break;
            } else {
                i7 += next.length();
            }
        }
        for (Pair pair : this.pairs) {
            if (!pair.hasBeenWritten()) {
                i7 -= pair.length();
                if (!pair.canBeWritten(i7)) {
                    return;
                } else {
                    pair.writeTo(this.os);
                }
            }
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            finish();
        } finally {
            this.os.close();
        }
    }

    public void finish() {
        if (this.finished) {
            return;
        }
        this.compressor.finish();
        this.finished = true;
    }

    public void prefill(byte[] bArr, int i7, int i10) {
        if (i10 > 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i7, i10 + i7);
            this.compressor.prefill(bArrCopyOfRange);
            recordLiteral(bArrCopyOfRange);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i7, int i10) {
        this.compressor.compress(bArr, i7, i10);
    }

    public BlockLZ4CompressorOutputStream(OutputStream outputStream, Parameters parameters) {
        this.oneByte = new byte[1];
        this.pairs = new LinkedList();
        this.expandedBlocks = new LinkedList();
        this.os = outputStream;
        this.compressor = new LZ77Compressor(parameters, new a(this));
    }

    @Override // java.io.OutputStream
    public void write(int i7) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i7 & 255);
        write(bArr);
    }
}
