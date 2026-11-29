package com.google.common.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class FileWriteMode {
    public static final FileWriteMode APPEND;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ FileWriteMode[] f6628a;

    static {
        FileWriteMode fileWriteMode = new FileWriteMode("APPEND", 0);
        APPEND = fileWriteMode;
        f6628a = new FileWriteMode[]{fileWriteMode};
    }

    public static FileWriteMode valueOf(String str) {
        return (FileWriteMode) Enum.valueOf(FileWriteMode.class, str);
    }

    public static FileWriteMode[] values() {
        return (FileWriteMode[]) f6628a.clone();
    }
}
