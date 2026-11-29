package org.apache.commons.compress.compressors.deflate64;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class HuffmanState {
    public static final HuffmanState DYNAMIC_CODES;
    public static final HuffmanState FIXED_CODES;
    public static final HuffmanState INITIAL;
    public static final HuffmanState STORED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ HuffmanState[] f12308a;

    static {
        HuffmanState huffmanState = new HuffmanState("INITIAL", 0);
        INITIAL = huffmanState;
        HuffmanState huffmanState2 = new HuffmanState("STORED", 1);
        STORED = huffmanState2;
        HuffmanState huffmanState3 = new HuffmanState("DYNAMIC_CODES", 2);
        DYNAMIC_CODES = huffmanState3;
        HuffmanState huffmanState4 = new HuffmanState("FIXED_CODES", 3);
        FIXED_CODES = huffmanState4;
        f12308a = new HuffmanState[]{huffmanState, huffmanState2, huffmanState3, huffmanState4};
    }

    public static HuffmanState valueOf(String str) {
        return (HuffmanState) Enum.valueOf(HuffmanState.class, str);
    }

    public static HuffmanState[] values() {
        return (HuffmanState[]) f12308a.clone();
    }
}
