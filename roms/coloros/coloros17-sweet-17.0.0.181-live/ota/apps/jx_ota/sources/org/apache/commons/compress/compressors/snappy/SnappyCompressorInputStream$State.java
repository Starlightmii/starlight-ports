package org.apache.commons.compress.compressors.snappy;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class SnappyCompressorInputStream$State {
    public static final SnappyCompressorInputStream$State IN_BACK_REFERENCE;
    public static final SnappyCompressorInputStream$State IN_LITERAL;
    public static final SnappyCompressorInputStream$State NO_BLOCK;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ SnappyCompressorInputStream$State[] f12316a;

    static {
        SnappyCompressorInputStream$State snappyCompressorInputStream$State = new SnappyCompressorInputStream$State("NO_BLOCK", 0);
        NO_BLOCK = snappyCompressorInputStream$State;
        SnappyCompressorInputStream$State snappyCompressorInputStream$State2 = new SnappyCompressorInputStream$State("IN_LITERAL", 1);
        IN_LITERAL = snappyCompressorInputStream$State2;
        SnappyCompressorInputStream$State snappyCompressorInputStream$State3 = new SnappyCompressorInputStream$State("IN_BACK_REFERENCE", 2);
        IN_BACK_REFERENCE = snappyCompressorInputStream$State3;
        f12316a = new SnappyCompressorInputStream$State[]{snappyCompressorInputStream$State, snappyCompressorInputStream$State2, snappyCompressorInputStream$State3};
    }

    public static SnappyCompressorInputStream$State valueOf(String str) {
        return (SnappyCompressorInputStream$State) Enum.valueOf(SnappyCompressorInputStream$State.class, str);
    }

    public static SnappyCompressorInputStream$State[] values() {
        return (SnappyCompressorInputStream$State[]) f12316a.clone();
    }
}
