package q0;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f8385c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f8386e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f8387f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f8388g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f8389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f8390i;
    public final b4.d j;

    public j() {
        this.f8383a = Math.sqrt(1500.0d);
        this.f8384b = 0.5d;
        this.f8385c = false;
        this.f8390i = Double.MAX_VALUE;
        this.j = new b4.d(3);
    }

    public final void a(float f2) {
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f8384b = f2;
        this.f8385c = false;
    }

    public final void b(float f2) {
        if (f2 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f8383a = Math.sqrt(f2);
        this.f8385c = false;
    }

    public final b4.d c(double d, double d2, long j) {
        double dSin;
        double dCos;
        if (!this.f8385c) {
            if (this.f8390i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d9 = this.f8384b;
            if (d9 > 1.0d) {
                double d10 = this.f8383a;
                this.f8387f = (Math.sqrt((d9 * d9) - 1.0d) * d10) + ((-d9) * d10);
                double d11 = this.f8384b;
                double d12 = this.f8383a;
                this.f8388g = ((-d11) * d12) - (Math.sqrt((d11 * d11) - 1.0d) * d12);
            } else if (d9 >= 0.0d && d9 < 1.0d) {
                this.f8389h = Math.sqrt(1.0d - (d9 * d9)) * this.f8383a;
            }
            this.f8385c = true;
        }
        double d13 = j / 1000.0d;
        double d14 = d - this.f8390i;
        double d15 = this.f8384b;
        if (d15 > 1.0d) {
            double d16 = this.f8388g;
            double d17 = ((d16 * d14) - d2) / (d16 - this.f8387f);
            double d18 = d14 - d17;
            dSin = (Math.pow(2.718281828459045d, this.f8387f * d13) * d17) + (Math.pow(2.718281828459045d, d16 * d13) * d18);
            double d19 = this.f8388g;
            double dPow = Math.pow(2.718281828459045d, d19 * d13) * d18 * d19;
            double d20 = this.f8387f;
            dCos = (Math.pow(2.718281828459045d, d20 * d13) * d17 * d20) + dPow;
        } else if (d15 == 1.0d) {
            double d21 = this.f8383a;
            double d22 = (d21 * d14) + d2;
            double d23 = (d22 * d13) + d14;
            double dPow2 = Math.pow(2.718281828459045d, (-d21) * d13) * d23;
            double dPow3 = Math.pow(2.718281828459045d, (-this.f8383a) * d13) * d23;
            double d24 = -this.f8383a;
            dCos = (Math.pow(2.718281828459045d, d24 * d13) * d22) + (dPow3 * d24);
            dSin = dPow2;
        } else {
            double d25 = 1.0d / this.f8389h;
            double d26 = this.f8383a;
            double d27 = ((d15 * d26 * d14) + d2) * d25;
            dSin = ((Math.sin(this.f8389h * d13) * d27) + (Math.cos(this.f8389h * d13) * d14)) * Math.pow(2.718281828459045d, (-d15) * d26 * d13);
            double d28 = this.f8383a;
            double d29 = this.f8384b;
            double d30 = (-d28) * dSin * d29;
            double dPow4 = Math.pow(2.718281828459045d, (-d29) * d28 * d13);
            double d31 = this.f8389h;
            double dSin2 = Math.sin(d31 * d13) * (-d31) * d14;
            double d32 = this.f8389h;
            dCos = (((Math.cos(d32 * d13) * d27 * d32) + dSin2) * dPow4) + d30;
        }
        float f2 = (float) (dSin + this.f8390i);
        b4.d dVar = this.j;
        dVar.f2545b = f2;
        dVar.f2546c = (float) dCos;
        return dVar;
    }

    public j(float f2) {
        this.f8383a = Math.sqrt(1500.0d);
        this.f8384b = 0.5d;
        this.f8385c = false;
        this.j = new b4.d(3);
        this.f8390i = f2;
    }
}
