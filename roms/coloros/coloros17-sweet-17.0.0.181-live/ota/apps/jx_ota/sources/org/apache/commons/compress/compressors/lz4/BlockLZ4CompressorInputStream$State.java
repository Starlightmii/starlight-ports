package org.apache.commons.compress.compressors.lz4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class BlockLZ4CompressorInputStream$State {
    public static final BlockLZ4CompressorInputStream$State EOF;
    public static final BlockLZ4CompressorInputStream$State IN_BACK_REFERENCE;
    public static final BlockLZ4CompressorInputStream$State IN_LITERAL;
    public static final BlockLZ4CompressorInputStream$State LOOKING_FOR_BACK_REFERENCE;
    public static final BlockLZ4CompressorInputStream$State NO_BLOCK;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ BlockLZ4CompressorInputStream$State[] f12310a;

    static {
        BlockLZ4CompressorInputStream$State blockLZ4CompressorInputStream$State = new BlockLZ4CompressorInputStream$State("NO_BLOCK", 0);
        NO_BLOCK = blockLZ4CompressorInputStream$State;
        BlockLZ4CompressorInputStream$State blockLZ4CompressorInputStream$State2 = new BlockLZ4CompressorInputStream$State("IN_LITERAL", 1);
        IN_LITERAL = blockLZ4CompressorInputStream$State2;
        BlockLZ4CompressorInputStream$State blockLZ4CompressorInputStream$State3 = new BlockLZ4CompressorInputStream$State("LOOKING_FOR_BACK_REFERENCE", 2);
        LOOKING_FOR_BACK_REFERENCE = blockLZ4CompressorInputStream$State3;
        BlockLZ4CompressorInputStream$State blockLZ4CompressorInputStream$State4 = new BlockLZ4CompressorInputStream$State("IN_BACK_REFERENCE", 3);
        IN_BACK_REFERENCE = blockLZ4CompressorInputStream$State4;
        BlockLZ4CompressorInputStream$State blockLZ4CompressorInputStream$State5 = new BlockLZ4CompressorInputStream$State("EOF", 4);
        EOF = blockLZ4CompressorInputStream$State5;
        f12310a = new BlockLZ4CompressorInputStream$State[]{blockLZ4CompressorInputStream$State, blockLZ4CompressorInputStream$State2, blockLZ4CompressorInputStream$State3, blockLZ4CompressorInputStream$State4, blockLZ4CompressorInputStream$State5};
    }

    public static BlockLZ4CompressorInputStream$State valueOf(String str) {
        return (BlockLZ4CompressorInputStream$State) Enum.valueOf(BlockLZ4CompressorInputStream$State.class, str);
    }

    public static BlockLZ4CompressorInputStream$State[] values() {
        return (BlockLZ4CompressorInputStream$State[]) f12310a.clone();
    }
}
