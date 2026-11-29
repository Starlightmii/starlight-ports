package org.apache.commons.compress.compressors.lz4;

import defpackage.a9;
import defpackage.j4;
import defpackage.k3;
import defpackage.l;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;
import org.apache.commons.compress.compressors.CompressorOutputStream;
import org.apache.commons.compress.compressors.lz77support.LZ77Compressor;
import org.apache.commons.compress.compressors.lz77support.Parameters;
import org.apache.commons.compress.harmony.unpack200.IcTuple;
import org.apache.commons.compress.utils.ByteUtils;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public class BlockLZ4CompressorOutputStream extends CompressorOutputStream {
    private static final int MIN_BACK_REFERENCE_LENGTH = 4;
    private static final int MIN_OFFSET_OF_LAST_BACK_REFERENCE = 12;
    private final LZ77Compressor compressor;
    private final Deque<byte[]> expandedBlocks;
    private boolean finished;
    private final byte[] oneByte;
    private final OutputStream os;
    private final Deque<a> pairs;

    /* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
    public static final class a {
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

        private static int lengths(int i, int i2) {
            int i3 = 15;
            int iMin = Math.min(i, 15);
            if (i2 < 4) {
                i3 = 0;
            } else if (i2 < 19) {
                i3 = i2 - 4;
            }
            return (iMin << 4) | i3;
        }

        private int literalLength() {
            int i = this.literalLength;
            if (i != 0) {
                return i;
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
        public void prependTo(a aVar) {
            Iterator<byte[]> itDescendingIterator = this.literals.descendingIterator();
            while (itDescendingIterator.hasNext()) {
                aVar.prependLiteral(itDescendingIterator.next());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a splitWithNewBackReferenceLengthOf(int i) {
            a aVar = new a();
            aVar.literals.addAll(this.literals);
            aVar.brOffset = this.brOffset;
            aVar.brLength = i;
            return aVar;
        }

        private static void writeLength(int i, OutputStream outputStream) throws IOException {
            while (i >= 255) {
                outputStream.write(255);
                i -= 255;
            }
            outputStream.write(i);
        }

        public byte[] addLiteral(LZ77Compressor.LiteralBlock literalBlock) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(literalBlock.getData(), literalBlock.getOffset(), literalBlock.getLength() + literalBlock.getOffset());
            this.literals.add(bArrCopyOfRange);
            this.literalLength += bArrCopyOfRange.length;
            return bArrCopyOfRange;
        }

        public boolean canBeWritten(int i) {
            return hasBackReference() && i >= 16;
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
                int i = this.brLength;
                if (i - 4 >= 15) {
                    writeLength(i - 19, outputStream);
                }
            }
            this.written = true;
        }
    }

    public BlockLZ4CompressorOutputStream(OutputStream outputStream, Parameters parameters) {
        this.oneByte = new byte[1];
        this.pairs = new LinkedList();
        this.expandedBlocks = new LinkedList();
        this.os = outputStream;
        l lVar = new l(1);
        lVar.b = this;
        VarHandle.storeStoreFence();
        this.compressor = new LZ77Compressor(parameters, lVar);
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
        int i = 0;
        int length = 0;
        while (it.hasNext()) {
            i++;
            length += it.next().length;
            if (length >= 65536) {
                break;
            }
        }
        int size = this.expandedBlocks.size();
        while (i < size) {
            this.expandedBlocks.removeLast();
            i++;
        }
    }

    private void clearUnusedBlocksAndPairs() {
        clearUnusedBlocks();
        clearUnusedPairs();
    }

    private void clearUnusedPairs() {
        Iterator<a> itDescendingIterator = this.pairs.descendingIterator();
        int i = 0;
        int length = 0;
        while (itDescendingIterator.hasNext()) {
            i++;
            length += itDescendingIterator.next().length();
            if (length >= 65536) {
                break;
            }
        }
        int size = this.pairs.size();
        while (i < size && this.pairs.peekFirst().hasBeenWritten()) {
            this.pairs.removeFirst();
            i++;
        }
    }

    public static Parameters.Builder createParameterBuilder() {
        return Parameters.builder(IcTuple.NESTED_CLASS_FLAG).withMinBackReferenceLength(4).withMaxBackReferenceLength(65535).withMaxOffset(65535).withMaxLiteralLength(65535);
    }

    private byte[] expand(int i, int i2) {
        byte[] bArr = new byte[i2];
        if (i != 1) {
            expandFromList(bArr, i, i2);
            return bArr;
        }
        byte[] bArrPeekFirst = this.expandedBlocks.peekFirst();
        byte b = bArrPeekFirst[bArrPeekFirst.length - 1];
        if (b != 0) {
            Arrays.fill(bArr, b);
        }
        return bArr;
    }

    private void expandFromList(byte[] bArr, int i, int i2) {
        int length;
        int iMin;
        byte[] next;
        int i3 = i;
        int i4 = 0;
        while (i2 > 0) {
            if (i3 > 0) {
                Iterator<byte[]> it = this.expandedBlocks.iterator();
                int length2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.length + length2 >= i3) {
                        break;
                    } else {
                        length2 += next.length;
                    }
                }
                if (next == null) {
                    k3.k(a9.a(i, "Failed to find a block containing offset "));
                    return;
                } else {
                    length = (length2 + next.length) - i3;
                    iMin = Math.min(i2, next.length - length);
                }
            } else {
                length = -i3;
                iMin = Math.min(i2, i4 + i3);
                next = bArr;
            }
            System.arraycopy(next, length, bArr, i4, iMin);
            i3 -= iMin;
            i2 -= iMin;
            i4 += iMin;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(LZ77Compressor.Block block) throws IOException {
        int i = b.$SwitchMap$org$apache$commons$compress$compressors$lz77support$LZ77Compressor$Block$BlockType[block.getType().ordinal()];
        if (i == 1) {
            addLiteralBlock((LZ77Compressor.LiteralBlock) block);
        } else if (i == 2) {
            addBackReference((LZ77Compressor.BackReference) block);
        } else {
            if (i != 3) {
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
        Iterator<a> itDescendingIterator = this.pairs.descendingIterator();
        int iBackReferenceLength = 0;
        int i = 0;
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            if (next.hasBeenWritten()) {
                break;
            }
            int length = next.length();
            linkedList2.addFirst(Integer.valueOf(length));
            linkedList.addFirst(next);
            i += length;
            if (i >= 12) {
                break;
            }
        }
        Deque<a> deque = this.pairs;
        Objects.requireNonNull(deque);
        j4 j4Var = new j4(iBackReferenceLength);
        j4Var.b = deque;
        VarHandle.storeStoreFence();
        linkedList.forEach(j4Var);
        int size = linkedList.size();
        int iIntValue = 0;
        for (int i2 = 1; i2 < size; i2++) {
            iIntValue += ((Integer) linkedList2.get(i2)).intValue();
        }
        a aVar = new a();
        if (iIntValue > 0) {
            aVar.prependLiteral(expand(iIntValue, iIntValue));
        }
        a aVar2 = (a) linkedList.get(0);
        int i3 = 12 - iIntValue;
        iBackReferenceLength = aVar2.hasBackReference() ? aVar2.backReferenceLength() : 0;
        if (!aVar2.hasBackReference() || iBackReferenceLength < 16 - iIntValue) {
            if (aVar2.hasBackReference()) {
                aVar.prependLiteral(expand(iIntValue + iBackReferenceLength, iBackReferenceLength));
            }
            aVar2.prependTo(aVar);
        } else {
            aVar.prependLiteral(expand(iIntValue + i3, i3));
            this.pairs.add(aVar2.splitWithNewBackReferenceLengthOf(iBackReferenceLength - i3));
        }
        this.pairs.add(aVar);
    }

    private a writeBlocksAndReturnUnfinishedPair(int i) throws IOException {
        writeWritablePairs(i);
        a aVarPeekLast = this.pairs.peekLast();
        if (aVarPeekLast != null && !aVarPeekLast.hasBackReference()) {
            return aVarPeekLast;
        }
        a aVar = new a();
        this.pairs.addLast(aVar);
        return aVar;
    }

    private void writeFinalLiteralBlock() throws IOException {
        rewriteLastPairs();
        for (a aVar : this.pairs) {
            if (!aVar.hasBeenWritten()) {
                aVar.writeTo(this.os);
            }
        }
        this.pairs.clear();
    }

    private void writeWritablePairs(int i) throws IOException {
        Iterator<a> itDescendingIterator = this.pairs.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            a next = itDescendingIterator.next();
            if (next.hasBeenWritten()) {
                break;
            } else {
                i += next.length();
            }
        }
        for (a aVar : this.pairs) {
            if (!aVar.hasBeenWritten()) {
                i -= aVar.length();
                if (!aVar.canBeWritten(i)) {
                    return;
                } else {
                    aVar.writeTo(this.os);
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

    public void prefill(byte[] bArr, int i, int i2) {
        if (i2 > 0) {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, i, i2 + i);
            this.compressor.prefill(bArrCopyOfRange);
            recordLiteral(bArrCopyOfRange);
        }
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        byte[] bArr = this.oneByte;
        bArr[0] = (byte) (i & 255);
        write(bArr);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        this.compressor.compress(bArr, i, i2);
    }

    public BlockLZ4CompressorOutputStream(OutputStream outputStream) {
        this(outputStream, createParameterBuilder().build());
    }
}
