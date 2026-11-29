package com.oplus.otaui.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class LockScreenUtil$SecurityMode {
    public static final LockScreenUtil$SecurityMode None;
    public static final LockScreenUtil$SecurityMode Numeric;
    public static final LockScreenUtil$SecurityMode PIN;
    public static final LockScreenUtil$SecurityMode PINSix;
    public static final LockScreenUtil$SecurityMode Password;
    public static final LockScreenUtil$SecurityMode Pattern;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ LockScreenUtil$SecurityMode[] f8298a;

    static {
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode = new LockScreenUtil$SecurityMode("None", 0);
        None = lockScreenUtil$SecurityMode;
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode2 = new LockScreenUtil$SecurityMode("Pattern", 1);
        Pattern = lockScreenUtil$SecurityMode2;
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode3 = new LockScreenUtil$SecurityMode("Password", 2);
        Password = lockScreenUtil$SecurityMode3;
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode4 = new LockScreenUtil$SecurityMode("PIN", 3);
        PIN = lockScreenUtil$SecurityMode4;
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode5 = new LockScreenUtil$SecurityMode("PINSix", 4);
        PINSix = lockScreenUtil$SecurityMode5;
        LockScreenUtil$SecurityMode lockScreenUtil$SecurityMode6 = new LockScreenUtil$SecurityMode("Numeric", 5);
        Numeric = lockScreenUtil$SecurityMode6;
        f8298a = new LockScreenUtil$SecurityMode[]{lockScreenUtil$SecurityMode, lockScreenUtil$SecurityMode2, lockScreenUtil$SecurityMode3, lockScreenUtil$SecurityMode4, lockScreenUtil$SecurityMode5, lockScreenUtil$SecurityMode6};
    }

    public static LockScreenUtil$SecurityMode valueOf(String str) {
        return (LockScreenUtil$SecurityMode) Enum.valueOf(LockScreenUtil$SecurityMode.class, str);
    }

    public static LockScreenUtil$SecurityMode[] values() {
        return (LockScreenUtil$SecurityMode[]) f8298a.clone();
    }
}
