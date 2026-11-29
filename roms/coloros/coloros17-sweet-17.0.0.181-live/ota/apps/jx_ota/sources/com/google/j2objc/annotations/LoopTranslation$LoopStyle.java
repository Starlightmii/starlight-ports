package com.google.j2objc.annotations;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LoopTranslation$LoopStyle {
    public static final LoopTranslation$LoopStyle FAST_ENUMERATION;
    public static final LoopTranslation$LoopStyle JAVA_ITERATOR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LoopTranslation$LoopStyle[] f7096a;

    static {
        LoopTranslation$LoopStyle loopTranslation$LoopStyle = new LoopTranslation$LoopStyle("JAVA_ITERATOR", 0);
        JAVA_ITERATOR = loopTranslation$LoopStyle;
        LoopTranslation$LoopStyle loopTranslation$LoopStyle2 = new LoopTranslation$LoopStyle("FAST_ENUMERATION", 1);
        FAST_ENUMERATION = loopTranslation$LoopStyle2;
        f7096a = new LoopTranslation$LoopStyle[]{loopTranslation$LoopStyle, loopTranslation$LoopStyle2};
    }

    public static LoopTranslation$LoopStyle valueOf(String str) {
        return (LoopTranslation$LoopStyle) Enum.valueOf(LoopTranslation$LoopStyle.class, str);
    }

    public static LoopTranslation$LoopStyle[] values() {
        return (LoopTranslation$LoopStyle[]) f7096a.clone();
    }
}
