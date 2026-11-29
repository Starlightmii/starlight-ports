package org.apache.commons.codec;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CodecPolicy {
    public static final CodecPolicy LENIENT;
    public static final CodecPolicy STRICT;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CodecPolicy[] f12260a;

    static {
        CodecPolicy codecPolicy = new CodecPolicy("STRICT", 0);
        STRICT = codecPolicy;
        CodecPolicy codecPolicy2 = new CodecPolicy("LENIENT", 1);
        LENIENT = codecPolicy2;
        f12260a = new CodecPolicy[]{codecPolicy, codecPolicy2};
    }

    public static CodecPolicy valueOf(String str) {
        return (CodecPolicy) Enum.valueOf(CodecPolicy.class, str);
    }

    public static CodecPolicy[] values() {
        return (CodecPolicy[]) f12260a.clone();
    }
}
