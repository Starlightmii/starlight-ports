package org.apache.commons.compress.compressors.lz4;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State;

    static {
        int[] iArr = new int[BlockLZ4CompressorInputStream.a.values().length];
        $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State = iArr;
        try {
            iArr[BlockLZ4CompressorInputStream.a.EOF.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State[BlockLZ4CompressorInputStream.a.NO_BLOCK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State[BlockLZ4CompressorInputStream.a.IN_LITERAL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State[BlockLZ4CompressorInputStream.a.LOOKING_FOR_BACK_REFERENCE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$lz4$BlockLZ4CompressorInputStream$State[BlockLZ4CompressorInputStream.a.IN_BACK_REFERENCE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
