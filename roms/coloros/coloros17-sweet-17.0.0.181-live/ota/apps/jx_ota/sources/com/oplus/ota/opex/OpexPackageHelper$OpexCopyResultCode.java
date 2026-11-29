package com.oplus.ota.opex;

import com.oplus.thirdkit.sdk.util.Constants;
import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"com/oplus/ota/opex/OpexPackageHelper$OpexCopyResultCode", "", "Lcom/oplus/ota/opex/OpexPackageHelper$OpexCopyResultCode;", Constants.REPAIR_RESULT_SUCCESS, "FAILED_COPY_FAIL", "FAILED_SIGNATURE_MISMATCH", "FAILED_NEW_OTA_VERSION_MISMATCH", "FAILED_FILE_PATH_EMPTY", "OTA_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class OpexPackageHelper$OpexCopyResultCode {
    public static final OpexPackageHelper$OpexCopyResultCode FAILED_COPY_FAIL;
    public static final OpexPackageHelper$OpexCopyResultCode FAILED_FILE_PATH_EMPTY;
    public static final OpexPackageHelper$OpexCopyResultCode FAILED_NEW_OTA_VERSION_MISMATCH;
    public static final OpexPackageHelper$OpexCopyResultCode FAILED_SIGNATURE_MISMATCH;
    public static final OpexPackageHelper$OpexCopyResultCode SUCCESS;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ OpexPackageHelper$OpexCopyResultCode[] f8031a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f8032b;

    static {
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode = new OpexPackageHelper$OpexCopyResultCode(Constants.REPAIR_RESULT_SUCCESS, 0);
        SUCCESS = opexPackageHelper$OpexCopyResultCode;
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode2 = new OpexPackageHelper$OpexCopyResultCode("FAILED_COPY_FAIL", 1);
        FAILED_COPY_FAIL = opexPackageHelper$OpexCopyResultCode2;
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode3 = new OpexPackageHelper$OpexCopyResultCode("FAILED_SIGNATURE_MISMATCH", 2);
        FAILED_SIGNATURE_MISMATCH = opexPackageHelper$OpexCopyResultCode3;
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode4 = new OpexPackageHelper$OpexCopyResultCode("FAILED_NEW_OTA_VERSION_MISMATCH", 3);
        FAILED_NEW_OTA_VERSION_MISMATCH = opexPackageHelper$OpexCopyResultCode4;
        OpexPackageHelper$OpexCopyResultCode opexPackageHelper$OpexCopyResultCode5 = new OpexPackageHelper$OpexCopyResultCode("FAILED_FILE_PATH_EMPTY", 4);
        FAILED_FILE_PATH_EMPTY = opexPackageHelper$OpexCopyResultCode5;
        OpexPackageHelper$OpexCopyResultCode[] opexPackageHelper$OpexCopyResultCodeArr = {opexPackageHelper$OpexCopyResultCode, opexPackageHelper$OpexCopyResultCode2, opexPackageHelper$OpexCopyResultCode3, opexPackageHelper$OpexCopyResultCode4, opexPackageHelper$OpexCopyResultCode5};
        f8031a = opexPackageHelper$OpexCopyResultCodeArr;
        f8032b = kotlin.enums.b.a(opexPackageHelper$OpexCopyResultCodeArr);
    }

    public static kotlin.enums.a getEntries() {
        return f8032b;
    }

    public static OpexPackageHelper$OpexCopyResultCode valueOf(String str) {
        return (OpexPackageHelper$OpexCopyResultCode) Enum.valueOf(OpexPackageHelper$OpexCopyResultCode.class, str);
    }

    public static OpexPackageHelper$OpexCopyResultCode[] values() {
        return (OpexPackageHelper$OpexCopyResultCode[]) f8031a.clone();
    }
}
