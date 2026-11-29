package org.apache.commons.compress.archivers.zip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class Zip64Mode {
    public static final Zip64Mode Always;
    public static final Zip64Mode AlwaysWithCompatibility;
    public static final Zip64Mode AsNeeded;
    public static final Zip64Mode Never;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Zip64Mode[] f12277a;

    static {
        Zip64Mode zip64Mode = new Zip64Mode("Always", 0);
        Always = zip64Mode;
        Zip64Mode zip64Mode2 = new Zip64Mode("Never", 1);
        Never = zip64Mode2;
        Zip64Mode zip64Mode3 = new Zip64Mode("AsNeeded", 2);
        AsNeeded = zip64Mode3;
        Zip64Mode zip64Mode4 = new Zip64Mode("AlwaysWithCompatibility", 3);
        AlwaysWithCompatibility = zip64Mode4;
        f12277a = new Zip64Mode[]{zip64Mode, zip64Mode2, zip64Mode3, zip64Mode4};
    }

    public static Zip64Mode valueOf(String str) {
        return (Zip64Mode) Enum.valueOf(Zip64Mode.class, str);
    }

    public static Zip64Mode[] values() {
        return (Zip64Mode[]) f12277a.clone();
    }
}
