package com.oplus.ota.opex;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"com/oplus/ota/opex/OpexPackageHelper$OpexIdCompareResult", "", "Lcom/oplus/ota/opex/OpexPackageHelper$OpexIdCompareResult;", "ERROR", "IS_SAME_LIST", "HAS_NEW_OPEX_ID", "HAS_OPEX_ID_DOWN", "OTA_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpexPackageHelper$OpexIdCompareResult {
    public static final OpexPackageHelper$OpexIdCompareResult ERROR;
    public static final OpexPackageHelper$OpexIdCompareResult HAS_NEW_OPEX_ID;
    public static final OpexPackageHelper$OpexIdCompareResult HAS_OPEX_ID_DOWN;
    public static final OpexPackageHelper$OpexIdCompareResult IS_SAME_LIST;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ OpexPackageHelper$OpexIdCompareResult[] f8033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f8034b;

    static {
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult = new OpexPackageHelper$OpexIdCompareResult("ERROR", 0);
        ERROR = opexPackageHelper$OpexIdCompareResult;
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult2 = new OpexPackageHelper$OpexIdCompareResult("IS_SAME_LIST", 1);
        IS_SAME_LIST = opexPackageHelper$OpexIdCompareResult2;
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult3 = new OpexPackageHelper$OpexIdCompareResult("HAS_NEW_OPEX_ID", 2);
        HAS_NEW_OPEX_ID = opexPackageHelper$OpexIdCompareResult3;
        OpexPackageHelper$OpexIdCompareResult opexPackageHelper$OpexIdCompareResult4 = new OpexPackageHelper$OpexIdCompareResult("HAS_OPEX_ID_DOWN", 3);
        HAS_OPEX_ID_DOWN = opexPackageHelper$OpexIdCompareResult4;
        OpexPackageHelper$OpexIdCompareResult[] opexPackageHelper$OpexIdCompareResultArr = {opexPackageHelper$OpexIdCompareResult, opexPackageHelper$OpexIdCompareResult2, opexPackageHelper$OpexIdCompareResult3, opexPackageHelper$OpexIdCompareResult4};
        f8033a = opexPackageHelper$OpexIdCompareResultArr;
        f8034b = kotlin.enums.b.a(opexPackageHelper$OpexIdCompareResultArr);
    }

    public static kotlin.enums.a getEntries() {
        return f8034b;
    }

    public static OpexPackageHelper$OpexIdCompareResult valueOf(String str) {
        return (OpexPackageHelper$OpexIdCompareResult) Enum.valueOf(OpexPackageHelper$OpexIdCompareResult.class, str);
    }

    public static OpexPackageHelper$OpexIdCompareResult[] values() {
        return (OpexPackageHelper$OpexIdCompareResult[]) f8033a.clone();
    }
}
