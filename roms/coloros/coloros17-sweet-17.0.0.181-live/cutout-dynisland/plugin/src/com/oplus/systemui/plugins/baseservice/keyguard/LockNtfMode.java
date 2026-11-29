package com.oplus.systemui.plugins.baseservice.keyguard;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LockNtfMode {
    public static final LockNtfMode b;
    public static final LockNtfMode c;
    public static final LockNtfMode d;
    public static final /* synthetic */ LockNtfMode[] e;

    static {
        LockNtfMode lockNtfMode = new LockNtfMode("MODE_LIST", 0);
        b = lockNtfMode;
        LockNtfMode lockNtfMode2 = new LockNtfMode("MODE_CAPSULE", 1);
        c = lockNtfMode2;
        LockNtfMode lockNtfMode3 = new LockNtfMode("MODE_IMMERSIVE", 2);
        d = lockNtfMode3;
        LockNtfMode[] lockNtfModeArr = {lockNtfMode, lockNtfMode2, lockNtfMode3};
        e = lockNtfModeArr;
        kotlin.enums.a.a(lockNtfModeArr);
    }

    public static LockNtfMode valueOf(String str) {
        return (LockNtfMode) Enum.valueOf(LockNtfMode.class, str);
    }

    public static LockNtfMode[] values() {
        return (LockNtfMode[]) e.clone();
    }
}
