package ga;

import com.oplus.drs.core.reconciliation.ReconciliationStage;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f9196a;

    static {
        int[] iArr = new int[ReconciliationStage.values().length];
        f9196a = iArr;
        try {
            iArr[ReconciliationStage.RECEIVED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f9196a[ReconciliationStage.VALIDATION_FAILED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f9196a[ReconciliationStage.FILTERED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f9196a[ReconciliationStage.CACHED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f9196a[ReconciliationStage.RATE_LIMITED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f9196a[ReconciliationStage.UPLOAD_ATTEMPT.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f9196a[ReconciliationStage.UPLOAD_FAILED.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        try {
            f9196a[ReconciliationStage.UPLOADED.ordinal()] = 8;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f9196a[ReconciliationStage.EXPIRED.ordinal()] = 9;
        } catch (NoSuchFieldError unused9) {
        }
    }
}
