package y3;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f10780a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f10781b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f10782c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f10783e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f10784f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f10785g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f10786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f10787i;
    public final b4.d j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f10788k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f10789l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f10790m;

    public i() {
        this.f10780a = Math.sqrt(1500.0d);
        this.f10781b = 0.5d;
        this.f10782c = false;
        this.f10787i = Double.MAX_VALUE;
        this.j = new b4.d(4);
        this.f10788k = 0.0f;
        this.f10789l = 0.0f;
        this.f10790m = 0.0f;
    }

    public final void a(float f2) {
        float f10 = 1.0f - f2;
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f10781b = f10;
        this.f10782c = false;
    }

    public final void b(float f2) {
        if (f2 == 0.0f) {
            f2 = 1.0f;
        }
        float fPow = (float) Math.pow(6.283185307179586d / ((double) f2), 2.0d);
        if (fPow <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        if (fPow <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        double d = fPow;
        this.f10780a = Math.sqrt(d);
        float fSqrt = (float) (6.283185307179586d / Math.sqrt(d));
        this.f10788k = fSqrt;
        this.f10789l = fSqrt;
        this.f10782c = false;
    }

    public final b4.d c(double d, double d2, long j) {
        double dSin;
        double dCos;
        if (!this.f10782c) {
            if (this.f10787i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d9 = this.f10781b;
            if (d9 > 1.0d) {
                double d10 = this.f10780a;
                this.f10784f = (Math.sqrt((d9 * d9) - 1.0d) * d10) + ((-d9) * d10);
                double d11 = this.f10781b;
                double d12 = this.f10780a;
                this.f10785g = ((-d11) * d12) - (Math.sqrt((d11 * d11) - 1.0d) * d12);
            } else if (d9 >= 0.0d && d9 < 1.0d) {
                this.f10786h = Math.sqrt(1.0d - (d9 * d9)) * this.f10780a;
            }
            this.f10782c = true;
        }
        double d13 = j / 1000.0d;
        double d14 = d - this.f10787i;
        double d15 = this.f10781b;
        if (d15 > 1.0d) {
            double d16 = this.f10785g;
            double d17 = ((d16 * d14) - d2) / (d16 - this.f10784f);
            double d18 = d14 - d17;
            dSin = (Math.pow(2.718281828459045d, this.f10784f * d13) * d17) + (Math.pow(2.718281828459045d, d16 * d13) * d18);
            double d19 = this.f10785g;
            double dPow = Math.pow(2.718281828459045d, d19 * d13) * d18 * d19;
            double d20 = this.f10784f;
            dCos = (Math.pow(2.718281828459045d, d20 * d13) * d17 * d20) + dPow;
        } else if (d15 == 1.0d) {
            double d21 = this.f10780a;
            double d22 = (d21 * d14) + d2;
            double d23 = (d22 * d13) + d14;
            double dPow2 = Math.pow(2.718281828459045d, (-d21) * d13) * d23;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f10780a) * d13) * d23;
            double d24 = -this.f10780a;
            dCos = (Math.pow(2.718281828459045d, d24 * d13) * d22) + (dPow3 * d24);
            dSin = dPow2;
        } else {
            double d25 = 1.0d / this.f10786h;
            double d26 = this.f10780a;
            double d27 = ((d15 * d26 * d14) + d2) * d25;
            dSin = ((Math.sin(this.f10786h * d13) * d27) + (Math.cos(this.f10786h * d13) * d14)) * Math.pow(2.718281828459045d, (-d15) * d26 * d13);
            double d28 = this.f10780a;
            double d29 = this.f10781b;
            double d30 = (-d28) * dSin * d29;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d13);
            double d31 = this.f10786h;
            double dSin2 = Math.sin(d31 * d13) * (-d31) * d14;
            double d32 = this.f10786h;
            dCos = (((Math.cos(d32 * d13) * d27 * d32) + dSin2) * dPow4) + d30;
        }
        float f2 = (float) (dSin + this.f10787i);
        b4.d dVar = this.j;
        dVar.f2545b = f2;
        dVar.f2546c = (float) dCos;
        return dVar;
    }

    public i(float f2) {
        this.f10780a = Math.sqrt(1500.0d);
        this.f10781b = 0.5d;
        this.f10782c = false;
        this.j = new b4.d(4);
        this.f10788k = 0.0f;
        this.f10789l = 0.0f;
        this.f10790m = 0.0f;
        this.f10787i = f2;
    }
}
