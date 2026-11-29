package androidx.appcompat.app;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {
    public static r0 d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f509b;
    public int c;

    public final void a(double d10, double d11, long j2) {
        float f3 = (j2 - 946728000000L) / 8.64E7f;
        float f10 = (0.01720197f * f3) + 6.24006f;
        double d12 = f10;
        double dSin = (Math.sin(f10 * 3.0f) * 5.236000106378924E-6d) + (Math.sin(2.0f * f10) * 3.4906598739326E-4d) + (Math.sin(d12) * 0.03341960161924362d) + d12 + 1.796593063d + 3.141592653589793d;
        double d13 = (-d11) / 360.0d;
        double dSin2 = (Math.sin(2.0d * dSin) * (-0.0069d)) + (Math.sin(d12) * 0.0053d) + ((double) (Math.round(((double) (f3 - 9.0E-4f)) - d13) + 9.0E-4f)) + d13;
        double dAsin = Math.asin(Math.sin(0.4092797040939331d) * Math.sin(dSin));
        double d14 = 0.01745329238474369d * d10;
        double dSin3 = (Math.sin(-0.10471975803375244d) - (Math.sin(dAsin) * Math.sin(d14))) / (Math.cos(dAsin) * Math.cos(d14));
        if (dSin3 >= 1.0d) {
            this.c = 1;
            this.f508a = -1L;
            this.f509b = -1L;
        } else {
            if (dSin3 <= -1.0d) {
                this.c = 0;
                this.f508a = -1L;
                this.f509b = -1L;
                return;
            }
            double dAcos = (float) (Math.acos(dSin3) / 6.283185307179586d);
            this.f508a = Math.round((dSin2 + dAcos) * 8.64E7d) + 946728000000L;
            long jRound = Math.round((dSin2 - dAcos) * 8.64E7d) + 946728000000L;
            this.f509b = jRound;
            if (jRound >= j2 || this.f508a <= j2) {
                this.c = 1;
            } else {
                this.c = 0;
            }
        }
    }
}
