package org.apache.commons.compress.archivers.sevenz;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    final long inIndex;
    final long outIndex;

    public c(long j, long j2) {
        this.inIndex = j;
        this.outIndex = j2;
    }

    public String toString() {
        return "BindPair binding input " + this.inIndex + " to output " + this.outIndex;
    }
}
