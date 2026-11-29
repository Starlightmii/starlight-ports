package fa;

import com.oplus.drs.core.reconciliation.UploadFailReason;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8909a;

    static {
        int[] iArr = new int[UploadFailReason.values().length];
        f8909a = iArr;
        try {
            iArr[UploadFailReason.NETWORK_ERROR.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8909a[UploadFailReason.NO_NETWORK.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f8909a[UploadFailReason.MISSING_SECRET.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f8909a[UploadFailReason.INPUT_JSON_ERROR.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f8909a[UploadFailReason.OUTPUT_JSON_ERROR.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f8909a[UploadFailReason.SERVER_GATEWAY_ERROR.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f8909a[UploadFailReason.SERVER_BUSINESS_ERROR.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f8909a[UploadFailReason.SERVER_APP_ID_NOT_SUPPORTED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f8909a[UploadFailReason.HTTP_4XX.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f8909a[UploadFailReason.HTTP_429.ordinal()] = 10;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f8909a[UploadFailReason.HTTP_5XX.ordinal()] = 11;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f8909a[UploadFailReason.HTTP_503.ordinal()] = 12;
        } catch (NoSuchFieldError unused12) {
        }
        try {
            f8909a[UploadFailReason.SERVER_TIMEOUT.ordinal()] = 13;
        } catch (NoSuchFieldError unused13) {
        }
    }
}
