package la;

import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11415a;

    static {
        int[] iArr = new int[FailureScenarioClassifier$FailureScenario.values().length];
        f11415a = iArr;
        try {
            iArr[FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f11415a[FailureScenarioClassifier$FailureScenario.APP_DATA_INVALID.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f11415a[FailureScenarioClassifier$FailureScenario.APP_ID_REJECTED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f11415a[FailureScenarioClassifier$FailureScenario.APP_RATE_LIMITED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f11415a[FailureScenarioClassifier$FailureScenario.SERVER_BACKOFF.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f11415a[FailureScenarioClassifier$FailureScenario.TRANSIENT_CONNECTION_FAILURE.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
