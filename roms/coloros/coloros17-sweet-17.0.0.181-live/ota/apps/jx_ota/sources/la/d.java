package la;

import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;
import com.oplus.drs.core.upload.executor.UploadOutcome$AppErrorType;
import com.oplus.drs.core.upload.executor.UploadOutcome$Type;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final UploadOutcome$Type f11429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11430b;
    public final int c;
    public final FailureScenarioClassifier$FailureScenario d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final AreaConfig f11431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f11432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final UploadOutcome$AppErrorType f11433g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Throwable f11434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f11435i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f11436j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11437k;

    public d(UploadOutcome$Type uploadOutcome$Type, int i9, int i10, FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, AreaConfig areaConfig, String str, UploadOutcome$AppErrorType uploadOutcome$AppErrorType, Throwable th, boolean z10, long j2, int i11) {
        this.f11429a = uploadOutcome$Type;
        this.f11430b = i9;
        this.c = i10;
        this.d = failureScenarioClassifier$FailureScenario;
        this.f11431e = areaConfig;
        this.f11432f = str;
        this.f11433g = uploadOutcome$AppErrorType;
        this.f11434h = th;
        this.f11435i = z10;
        this.f11436j = Math.max(0L, j2);
        this.f11437k = Math.max(0, i11);
    }

    public static d a() {
        return b(FailureScenarioClassifier$FailureScenario.REQUEST_BUILD_FAILED, 2, 2, UploadOutcome$AppErrorType.BAD_REQUEST, false, 0L);
    }

    public static d b(FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, int i9, int i10, UploadOutcome$AppErrorType uploadOutcome$AppErrorType, boolean z10, long j2) {
        UploadOutcome$Type uploadOutcome$Type = UploadOutcome$Type.APP_ERROR;
        StringBuilder sb2 = new StringBuilder("APP_ERROR: ");
        sb2.append(failureScenarioClassifier$FailureScenario);
        sb2.append("(resultCode=");
        sb2.append(i9);
        sb2.append(", httpCode=");
        return new d(uploadOutcome$Type, i9, i10, failureScenarioClassifier$FailureScenario, null, dc.a.h(sb2, i10, ")"), uploadOutcome$AppErrorType, null, z10, j2, 0);
    }

    public final boolean c() {
        return this.f11429a == UploadOutcome$Type.SUCCESS;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("UploadOutcome{type=");
        sb2.append(this.f11429a);
        sb2.append(", resultCode=");
        sb2.append(this.f11430b);
        sb2.append(", httpCode=");
        sb2.append(this.c);
        FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario = this.d;
        if (failureScenarioClassifier$FailureScenario != null) {
            sb2.append(", failureScenario=");
            sb2.append(failureScenarioClassifier$FailureScenario);
        }
        UploadOutcome$AppErrorType uploadOutcome$AppErrorType = this.f11433g;
        if (uploadOutcome$AppErrorType != null) {
            sb2.append(", appErrorType=");
            sb2.append(uploadOutcome$AppErrorType);
        }
        String str = this.f11432f;
        if (str != null) {
            sb2.append(", message='");
            sb2.append(str);
            sb2.append("'");
        }
        if (this.f11435i) {
            sb2.append(", businessResponse=true");
        }
        long j2 = this.f11436j;
        if (j2 > 0) {
            sb2.append(", retryAfterMs=");
            sb2.append(j2);
        }
        int i9 = this.f11437k;
        if (i9 > 0) {
            sb2.append(", actualAttempts=");
            sb2.append(i9);
        }
        sb2.append("}");
        return sb2.toString();
    }
}
