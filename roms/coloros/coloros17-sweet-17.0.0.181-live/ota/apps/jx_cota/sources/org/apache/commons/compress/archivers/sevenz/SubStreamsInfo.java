package org.apache.commons.compress.archivers.sevenz;

import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
final class SubStreamsInfo {
    final long[] crcs;
    final BitSet hasCrc;
    final long[] unpackSizes;

    public SubStreamsInfo(int i7) {
        this.unpackSizes = new long[i7];
        this.hasCrc = new BitSet(i7);
        this.crcs = new long[i7];
    }
}
