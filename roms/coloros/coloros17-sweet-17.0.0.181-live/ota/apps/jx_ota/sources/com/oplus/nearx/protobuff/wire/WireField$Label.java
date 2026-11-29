package com.oplus.nearx.protobuff.wire;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class WireField$Label {
    public static final WireField$Label ONE_OF;
    public static final WireField$Label OPTIONAL;
    public static final WireField$Label PACKED;
    public static final WireField$Label REPEATED;
    public static final WireField$Label REQUIRED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ WireField$Label[] f7902a;

    static {
        WireField$Label wireField$Label = new WireField$Label("REQUIRED", 0);
        REQUIRED = wireField$Label;
        WireField$Label wireField$Label2 = new WireField$Label("OPTIONAL", 1);
        OPTIONAL = wireField$Label2;
        WireField$Label wireField$Label3 = new WireField$Label("REPEATED", 2);
        REPEATED = wireField$Label3;
        WireField$Label wireField$Label4 = new WireField$Label("ONE_OF", 3);
        ONE_OF = wireField$Label4;
        WireField$Label wireField$Label5 = new WireField$Label("PACKED", 4);
        PACKED = wireField$Label5;
        f7902a = new WireField$Label[]{wireField$Label, wireField$Label2, wireField$Label3, wireField$Label4, wireField$Label5};
    }

    public static WireField$Label valueOf(String str) {
        return (WireField$Label) Enum.valueOf(WireField$Label.class, str);
    }

    public static WireField$Label[] values() {
        return (WireField$Label[]) f7902a.clone();
    }

    public boolean isOneOf() {
        return this == ONE_OF;
    }

    public boolean isPacked() {
        return this == PACKED;
    }

    public boolean isRepeated() {
        return this == REPEATED || this == PACKED;
    }
}
