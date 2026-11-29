package com.oplus.ota.shelf.query;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class CheckShelfOtaDownRunnable$ShelfQueryDownResult {
    public static final CheckShelfOtaDownRunnable$ShelfQueryDownResult DOWN;
    public static final CheckShelfOtaDownRunnable$ShelfQueryDownResult NO_DOWN;
    public static final CheckShelfOtaDownRunnable$ShelfQueryDownResult QUERY_ERROR;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ CheckShelfOtaDownRunnable$ShelfQueryDownResult[] f8174a;

    static {
        CheckShelfOtaDownRunnable$ShelfQueryDownResult checkShelfOtaDownRunnable$ShelfQueryDownResult = new CheckShelfOtaDownRunnable$ShelfQueryDownResult("DOWN", 0);
        DOWN = checkShelfOtaDownRunnable$ShelfQueryDownResult;
        CheckShelfOtaDownRunnable$ShelfQueryDownResult checkShelfOtaDownRunnable$ShelfQueryDownResult2 = new CheckShelfOtaDownRunnable$ShelfQueryDownResult("NO_DOWN", 1);
        NO_DOWN = checkShelfOtaDownRunnable$ShelfQueryDownResult2;
        CheckShelfOtaDownRunnable$ShelfQueryDownResult checkShelfOtaDownRunnable$ShelfQueryDownResult3 = new CheckShelfOtaDownRunnable$ShelfQueryDownResult("QUERY_ERROR", 2);
        QUERY_ERROR = checkShelfOtaDownRunnable$ShelfQueryDownResult3;
        f8174a = new CheckShelfOtaDownRunnable$ShelfQueryDownResult[]{checkShelfOtaDownRunnable$ShelfQueryDownResult, checkShelfOtaDownRunnable$ShelfQueryDownResult2, checkShelfOtaDownRunnable$ShelfQueryDownResult3};
    }

    public static CheckShelfOtaDownRunnable$ShelfQueryDownResult valueOf(String str) {
        return (CheckShelfOtaDownRunnable$ShelfQueryDownResult) Enum.valueOf(CheckShelfOtaDownRunnable$ShelfQueryDownResult.class, str);
    }

    public static CheckShelfOtaDownRunnable$ShelfQueryDownResult[] values() {
        return (CheckShelfOtaDownRunnable$ShelfQueryDownResult[]) f8174a.clone();
    }
}
