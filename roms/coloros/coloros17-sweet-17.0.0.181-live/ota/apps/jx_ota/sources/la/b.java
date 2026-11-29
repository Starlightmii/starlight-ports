package la;

import androidx.view.e;
import com.oplus.drs.core.upload.executor.FailureScenarioClassifier$FailureScenario;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11416a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11417b;
    public final FailureScenarioClassifier$FailureScenario c;
    public final Exception d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f11418e = System.currentTimeMillis();

    public b(String str, int i9, FailureScenarioClassifier$FailureScenario failureScenarioClassifier$FailureScenario, Exception exc) {
        this.f11416a = str;
        this.f11417b = i9;
        this.c = failureScenarioClassifier$FailureScenario;
        this.d = exc;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DomainAttempt{domain='");
        sb2.append(this.f11416a);
        sb2.append("', httpCode=");
        sb2.append(this.f11417b);
        sb2.append(", failureScenario=");
        sb2.append(this.c);
        sb2.append(", exception=");
        Exception exc = this.d;
        sb2.append(exc != null ? exc.getClass().getSimpleName() : "null");
        sb2.append(", timestamp=");
        return e.n(sb2, this.f11418e, "}");
    }
}
