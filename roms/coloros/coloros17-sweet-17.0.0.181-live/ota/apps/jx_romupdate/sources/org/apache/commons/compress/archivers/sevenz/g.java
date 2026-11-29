package org.apache.commons.compress.archivers.sevenz;

import defpackage.k3;
import java.io.IOException;
import java.util.Collections;
import java.util.LinkedList;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class g {
    static final g[] EMPTY_FOLDER_ARRAY = new g[0];
    c[] bindPairs;
    d[] coders;
    long crc;
    boolean hasCrc;
    int numUnpackSubStreams;
    long[] packedStreams;
    long totalInputStreams;
    long totalOutputStreams;
    long[] unpackSizes;

    public int findBindPairForInStream(int i) {
        if (this.bindPairs == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            c[] cVarArr = this.bindPairs;
            if (i2 >= cVarArr.length) {
                return -1;
            }
            if (cVarArr[i2].inIndex == i) {
                return i2;
            }
            i2++;
        }
    }

    public int findBindPairForOutStream(int i) {
        if (this.bindPairs == null) {
            return -1;
        }
        int i2 = 0;
        while (true) {
            c[] cVarArr = this.bindPairs;
            if (i2 >= cVarArr.length) {
                return -1;
            }
            if (cVarArr[i2].outIndex == i) {
                return i2;
            }
            i2++;
        }
    }

    public Iterable<d> getOrderedCoders() throws IOException {
        d[] dVarArr;
        long[] jArr = this.packedStreams;
        if (jArr == null || (dVarArr = this.coders) == null || jArr.length == 0 || dVarArr.length == 0) {
            return Collections.EMPTY_LIST;
        }
        LinkedList linkedList = new LinkedList();
        long j = this.packedStreams[0];
        loop0: while (true) {
            for (int i = (int) j; i >= 0; i = -1) {
                d[] dVarArr2 = this.coders;
                if (i >= dVarArr2.length) {
                    break loop0;
                }
                if (linkedList.contains(dVarArr2[i])) {
                    k3.y("folder uses the same coder more than once in coder chain");
                    return null;
                }
                linkedList.addLast(this.coders[i]);
                int iFindBindPairForOutStream = findBindPairForOutStream(i);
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
        for (int i = ((int) j) - 1; i >= 0; i--) {
            if (findBindPairForOutStream(i) < 0) {
                return this.unpackSizes[i];
            }
        }
        return 0L;
    }

    public long getUnpackSizeForCoder(d dVar) {
        if (this.coders == null) {
            return 0L;
        }
        int i = 0;
        while (true) {
            d[] dVarArr = this.coders;
            if (i >= dVarArr.length) {
                return 0L;
            }
            if (dVarArr[i] == dVar) {
                return this.unpackSizes[i];
            }
            i++;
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
        sb.append(this.numUnpackSubStreams);
        sb.append(" unpack streams");
        return sb.toString();
    }
}
