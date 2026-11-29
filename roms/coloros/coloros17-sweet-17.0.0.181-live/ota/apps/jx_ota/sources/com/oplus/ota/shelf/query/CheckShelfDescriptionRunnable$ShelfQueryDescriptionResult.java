package com.oplus.ota.shelf.query;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult {
    public static final CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult HAS_DESCRIPTION;
    public static final CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult QUERY_ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult[] f8173a;

    static {
        CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult checkShelfDescriptionRunnable$ShelfQueryDescriptionResult = new CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult("HAS_DESCRIPTION", 0);
        HAS_DESCRIPTION = checkShelfDescriptionRunnable$ShelfQueryDescriptionResult;
        CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult checkShelfDescriptionRunnable$ShelfQueryDescriptionResult2 = new CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult("QUERY_ERROR", 1);
        QUERY_ERROR = checkShelfDescriptionRunnable$ShelfQueryDescriptionResult2;
        f8173a = new CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult[]{checkShelfDescriptionRunnable$ShelfQueryDescriptionResult, checkShelfDescriptionRunnable$ShelfQueryDescriptionResult2};
    }

    public static CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult valueOf(String str) {
        return (CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult) Enum.valueOf(CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult.class, str);
    }

    public static CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult[] values() {
        return (CheckShelfDescriptionRunnable$ShelfQueryDescriptionResult[]) f8173a.clone();
    }
}
