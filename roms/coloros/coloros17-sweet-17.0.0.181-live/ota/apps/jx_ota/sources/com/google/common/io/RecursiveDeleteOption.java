package com.google.common.io;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class RecursiveDeleteOption {
    public static final RecursiveDeleteOption ALLOW_INSECURE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ RecursiveDeleteOption[] f6630a;

    static {
        RecursiveDeleteOption recursiveDeleteOption = new RecursiveDeleteOption("ALLOW_INSECURE", 0);
        ALLOW_INSECURE = recursiveDeleteOption;
        f6630a = new RecursiveDeleteOption[]{recursiveDeleteOption};
    }

    public static RecursiveDeleteOption valueOf(String str) {
        return (RecursiveDeleteOption) Enum.valueOf(RecursiveDeleteOption.class, str);
    }

    public static RecursiveDeleteOption[] values() {
        return (RecursiveDeleteOption[]) f6630a.clone();
    }
}
