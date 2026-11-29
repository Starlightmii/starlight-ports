package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: loaded from: classes.dex */
final class BindPair {
    final long inIndex;
    final long outIndex;

    public BindPair(long j, long j3) {
        this.inIndex = j;
        this.outIndex = j3;
    }

    public String toString() {
        return "BindPair binding input " + this.inIndex + " to output " + this.outIndex;
    }
}
