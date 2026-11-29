package org.apache.commons.compress.compressors.snappy;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    static final /* synthetic */ int[] $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State;

    static {
        int[] iArr = new int[SnappyCompressorInputStream.a.values().length];
        $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State = iArr;
        try {
            iArr[SnappyCompressorInputStream.a.NO_BLOCK.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State[SnappyCompressorInputStream.a.IN_LITERAL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            $SwitchMap$org$apache$commons$compress$compressors$snappy$SnappyCompressorInputStream$State[SnappyCompressorInputStream.a.IN_BACK_REFERENCE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
