package com.oplus.ota.shelf.query;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult {
    public static final CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult HAS_NEW_UPDATE;
    public static final CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult NO_UPDATE;
    public static final CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult QUERY_ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult[] f8172a;

    static {
        CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult = new CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult("HAS_NEW_UPDATE", 0);
        HAS_NEW_UPDATE = checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult;
        CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult2 = new CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult("NO_UPDATE", 1);
        NO_UPDATE = checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult2;
        CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult3 = new CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult("QUERY_ERROR", 2);
        QUERY_ERROR = checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult3;
        f8172a = new CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult[]{checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult, checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult2, checkNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult3};
    }

    public static CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult valueOf(String str) {
        return (CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult) Enum.valueOf(CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult.class, str);
    }

    public static CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult[] values() {
        return (CheckNewShelfOtaUpdateRunnable$ShelfQueryUpdateResult[]) f8172a.clone();
    }
}
