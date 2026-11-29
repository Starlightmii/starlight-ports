package ea;

import com.oplus.drs.core.ratelimit.QuotaCheckResult$Status;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final QuotaCheckResult$Status f8720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8721b;
    public final long c;

    public a(QuotaCheckResult$Status quotaCheckResult$Status, String str, long j2) {
        this.f8720a = quotaCheckResult$Status;
        this.f8721b = str;
        this.c = j2;
    }

    public static a a(String str, long j2, long j3) {
        return new a(QuotaCheckResult$Status.APP_EXCEEDED, "quota_app_exceeded: appId=" + str + ", used=" + j2 + ", limit=" + j3, j3 - j2);
    }

    public static a b(long j2, long j3) {
        StringBuilder sbK = dc.a.k("quota_global_exceeded: used=", j2, ", limit=");
        sbK.append(j3);
        return new a(QuotaCheckResult$Status.GLOBAL_EXCEEDED, sbK.toString(), j3 - j2);
    }

    public final boolean c() {
        return this.f8720a == QuotaCheckResult$Status.ALLOWED;
    }

    public final String toString() {
        return "QuotaCheckResult{status=" + this.f8720a + ", reason='" + this.f8721b + "', remainingBytes=" + this.c + '}';
    }
}
