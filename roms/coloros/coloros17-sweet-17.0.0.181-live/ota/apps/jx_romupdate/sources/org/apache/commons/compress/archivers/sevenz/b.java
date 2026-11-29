package org.apache.commons.compress.archivers.sevenz;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    long[] packCrcs;
    BitSet packCrcsDefined;
    long packPos;
    k streamMap;
    l subStreamsInfo;
    long[] packSizes = new long[0];
    g[] folders = g.EMPTY_FOLDER_ARRAY;
    SevenZArchiveEntry[] files = SevenZArchiveEntry.EMPTY_SEVEN_Z_ARCHIVE_ENTRY_ARRAY;

    private static String lengthOf(long[] jArr) {
        return jArr == null ? "(null)" : Integer.toString(jArr.length);
    }

    public String toString() {
        return "Archive with packed streams starting at offset " + this.packPos + ", " + lengthOf(this.packSizes) + " pack sizes, " + lengthOf(this.packCrcs) + " CRCs, " + lengthOf(this.folders) + " folders, " + lengthOf(this.files) + " files and " + this.streamMap;
    }

    private static String lengthOf(Object[] objArr) {
        return objArr == null ? "(null)" : Integer.toString(objArr.length);
    }
}
