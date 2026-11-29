package org.apache.commons.compress.compressors.lz77support;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class LZ77Compressor$Block$BlockType {
    public static final LZ77Compressor$Block$BlockType BACK_REFERENCE;
    public static final LZ77Compressor$Block$BlockType EOD;
    public static final LZ77Compressor$Block$BlockType LITERAL;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LZ77Compressor$Block$BlockType[] f12312a;

    static {
        LZ77Compressor$Block$BlockType lZ77Compressor$Block$BlockType = new LZ77Compressor$Block$BlockType("LITERAL", 0);
        LITERAL = lZ77Compressor$Block$BlockType;
        LZ77Compressor$Block$BlockType lZ77Compressor$Block$BlockType2 = new LZ77Compressor$Block$BlockType("BACK_REFERENCE", 1);
        BACK_REFERENCE = lZ77Compressor$Block$BlockType2;
        LZ77Compressor$Block$BlockType lZ77Compressor$Block$BlockType3 = new LZ77Compressor$Block$BlockType("EOD", 2);
        EOD = lZ77Compressor$Block$BlockType3;
        f12312a = new LZ77Compressor$Block$BlockType[]{lZ77Compressor$Block$BlockType, lZ77Compressor$Block$BlockType2, lZ77Compressor$Block$BlockType3};
    }

    public static LZ77Compressor$Block$BlockType valueOf(String str) {
        return (LZ77Compressor$Block$BlockType) Enum.valueOf(LZ77Compressor$Block$BlockType.class, str);
    }

    public static LZ77Compressor$Block$BlockType[] values() {
        return (LZ77Compressor$Block$BlockType[]) f12312a.clone();
    }
}
