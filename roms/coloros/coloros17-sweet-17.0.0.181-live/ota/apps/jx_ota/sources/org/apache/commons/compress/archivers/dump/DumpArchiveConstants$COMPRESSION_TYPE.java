package org.apache.commons.compress.archivers.dump;

/* JADX INFO: loaded from: classes2.dex */
public enum DumpArchiveConstants$COMPRESSION_TYPE {
    UNKNOWN(-1),
    ZLIB(0),
    BZLIB(1),
    LZO(2);

    final int code;

    DumpArchiveConstants$COMPRESSION_TYPE(int i9) {
        this.code = i9;
    }

    public static DumpArchiveConstants$COMPRESSION_TYPE find(int i9) {
        for (DumpArchiveConstants$COMPRESSION_TYPE dumpArchiveConstants$COMPRESSION_TYPE : values()) {
            if (dumpArchiveConstants$COMPRESSION_TYPE.code == i9) {
                return dumpArchiveConstants$COMPRESSION_TYPE;
            }
        }
        return UNKNOWN;
    }
}
