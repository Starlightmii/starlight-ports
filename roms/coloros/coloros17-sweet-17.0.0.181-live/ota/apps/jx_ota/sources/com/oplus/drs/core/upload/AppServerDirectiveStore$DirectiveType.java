package com.oplus.drs.core.upload;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class AppServerDirectiveStore$DirectiveType {
    public static final AppServerDirectiveStore$DirectiveType BACKOFF;
    public static final AppServerDirectiveStore$DirectiveType NONE;
    public static final AppServerDirectiveStore$DirectiveType REJECTED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AppServerDirectiveStore$DirectiveType[] f7542a;

    static {
        AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType = new AppServerDirectiveStore$DirectiveType("NONE", 0);
        NONE = appServerDirectiveStore$DirectiveType;
        AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType2 = new AppServerDirectiveStore$DirectiveType("REJECTED", 1);
        REJECTED = appServerDirectiveStore$DirectiveType2;
        AppServerDirectiveStore$DirectiveType appServerDirectiveStore$DirectiveType3 = new AppServerDirectiveStore$DirectiveType("BACKOFF", 2);
        BACKOFF = appServerDirectiveStore$DirectiveType3;
        f7542a = new AppServerDirectiveStore$DirectiveType[]{appServerDirectiveStore$DirectiveType, appServerDirectiveStore$DirectiveType2, appServerDirectiveStore$DirectiveType3};
    }

    public static AppServerDirectiveStore$DirectiveType valueOf(String str) {
        return (AppServerDirectiveStore$DirectiveType) Enum.valueOf(AppServerDirectiveStore$DirectiveType.class, str);
    }

    public static AppServerDirectiveStore$DirectiveType[] values() {
        return (AppServerDirectiveStore$DirectiveType[]) f7542a.clone();
    }
}
