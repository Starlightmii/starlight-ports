package org.apache.commons.compress.archivers.sevenz;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
final class Folder {
    static final Folder[] EMPTY_FOLDER_ARRAY = new Folder[0];
    BindPair[] bindPairs;
    Coder[] coders;
    long crc;
    boolean hasCrc;
    int numUnpackSubStreams;
    long[] packedStreams;
    long totalInputStreams;
    long totalOutputStreams;
    long[] unpackSizes;

    public int findBindPairForInStream(int i7) {
        if (this.bindPairs == null) {
            return -1;
        }
        int i10 = 0;
        while (true) {
            BindPair[] bindPairArr = this.bindPairs;
            if (i10 >= bindPairArr.length) {
                return -1;
            }
            if (bindPairArr[i10].inIndex == i7) {
                return i10;
            }
            i10++;
        }
    }

    public int findBindPairForOutStream(int i7) {
        if (this.bindPairs == null) {
            return -1;
        }
        int i10 = 0;
        while (true) {
            BindPair[] bindPairArr = this.bindPairs;
            if (i10 >= bindPairArr.length) {
                return -1;
            }
            if (bindPairArr[i10].outIndex == i7) {
                return i10;
            }
            i10++;
        }
    }

    public Iterable<Coder> getOrderedCoders() throws IOException {
        Coder[] coderArr;
        long[] jArr = this.packedStreams;
        if (jArr == null || (coderArr = this.coders) == null || jArr.length == 0 || coderArr.length == 0) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = new LinkedList();
        long j = this.packedStreams[0];
        loop0: while (true) {
            for (int i7 = (int) j; i7 >= 0; i7 = -1) {
                Coder[] coderArr2 = this.coders;
                if (i7 >= coderArr2.length) {
                    break loop0;
                }
                if (linkedList.contains(coderArr2[i7])) {
                    throw new IOException("folder uses the same coder more than once in coder chain");
                }
                linkedList.addLast(this.coders[i7]);
                int iFindBindPairForOutStream = findBindPairForOutStream(i7);
                if (iFindBindPairForOutStream != -1) {
                    j = this.bindPairs[iFindBindPairForOutStream].inIndex;
                }
            }
            return linkedList;
        }
    }

    public long getUnpackSize() {
        long j = this.totalOutputStreams;
        if (j == 0) {
            return 0L;
        }
        for (int i7 = ((int) j) - 1; i7 >= 0; i7--) {
            if (findBindPairForOutStream(i7) < 0) {
                return this.unpackSizes[i7];
            }
        }
        return 0L;
    }

    public long getUnpackSizeForCoder(Coder coder) {
        if (this.coders == null) {
            return 0L;
        }
        int i7 = 0;
        while (true) {
            Coder[] coderArr = this.coders;
            if (i7 >= coderArr.length) {
                return 0L;
            }
            if (coderArr[i7] == coder) {
                return this.unpackSizes[i7];
            }
            i7++;
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Folder with ");
        sb.append(this.coders.length);
        sb.append(" coders, ");
        sb.append(this.totalInputStreams);
        sb.append(" input streams, ");
        sb.append(this.totalOutputStreams);
        sb.append(" output streams, ");
        sb.append(this.bindPairs.length);
        sb.append(" bind pairs, ");
        sb.append(this.packedStreams.length);
        sb.append(" packed streams, ");
        sb.append(this.unpackSizes.length);
        sb.append(" unpack sizes, ");
        if (this.hasCrc) {
            str = "with CRC " + this.crc;
        } else {
            str = "without CRC";
        }
        sb.append(str);
        sb.append(" and ");
        return okio.a.l(sb, this.numUnpackSubStreams, " unpack streams");
    }
}
