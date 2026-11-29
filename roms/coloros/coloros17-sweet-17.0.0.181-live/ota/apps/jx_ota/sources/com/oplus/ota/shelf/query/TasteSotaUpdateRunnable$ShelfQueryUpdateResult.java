package com.oplus.ota.shelf.query;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class TasteSotaUpdateRunnable$ShelfQueryUpdateResult {
    public static final TasteSotaUpdateRunnable$ShelfQueryUpdateResult HAS_NEW_UPDATE;
    public static final TasteSotaUpdateRunnable$ShelfQueryUpdateResult NO_UPDATE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ TasteSotaUpdateRunnable$ShelfQueryUpdateResult[] f8175a;

    static {
        TasteSotaUpdateRunnable$ShelfQueryUpdateResult tasteSotaUpdateRunnable$ShelfQueryUpdateResult = new TasteSotaUpdateRunnable$ShelfQueryUpdateResult("HAS_NEW_UPDATE", 0);
        HAS_NEW_UPDATE = tasteSotaUpdateRunnable$ShelfQueryUpdateResult;
        TasteSotaUpdateRunnable$ShelfQueryUpdateResult tasteSotaUpdateRunnable$ShelfQueryUpdateResult2 = new TasteSotaUpdateRunnable$ShelfQueryUpdateResult("NO_UPDATE", 1);
        NO_UPDATE = tasteSotaUpdateRunnable$ShelfQueryUpdateResult2;
        f8175a = new TasteSotaUpdateRunnable$ShelfQueryUpdateResult[]{tasteSotaUpdateRunnable$ShelfQueryUpdateResult, tasteSotaUpdateRunnable$ShelfQueryUpdateResult2};
    }

    public static TasteSotaUpdateRunnable$ShelfQueryUpdateResult valueOf(String str) {
        return (TasteSotaUpdateRunnable$ShelfQueryUpdateResult) Enum.valueOf(TasteSotaUpdateRunnable$ShelfQueryUpdateResult.class, str);
    }

    public static TasteSotaUpdateRunnable$ShelfQueryUpdateResult[] values() {
        return (TasteSotaUpdateRunnable$ShelfQueryUpdateResult[]) f8175a.clone();
    }
}
