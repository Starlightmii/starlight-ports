package org.apache.commons.compress.archivers.sevenz;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    final long[] crcs;
    final BitSet hasCrc;
    final long[] unpackSizes;

    public l(int i) {
        this.unpackSizes = new long[i];
        this.hasCrc = new BitSet(i);
        this.crcs = new long[i];
    }
}
