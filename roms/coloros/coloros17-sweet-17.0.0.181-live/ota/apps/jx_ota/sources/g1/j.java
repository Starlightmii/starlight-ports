package g1;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f9053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f9054b;
    public boolean c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f9055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f9056f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f9057g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f9058h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f9059i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.dynamicanimation.animation.d f9060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9063m;

    public j() {
        this.f9053a = Math.sqrt(1500.0d);
        this.f9054b = 0.5d;
        this.c = false;
        this.f9059i = Double.MAX_VALUE;
        this.f9060j = new androidx.dynamicanimation.animation.d();
        this.f9061k = 0.0f;
        this.f9062l = 0.0f;
        this.f9063m = 0.0f;
    }

    public final void a(float f3) {
        float f10 = 1.0f - f3;
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f9054b = f10;
        this.c = false;
    }

    public final void b(float f3) {
        if (f3 == 0.0f) {
            f3 = 1.0f;
        }
        float fPow = (float) Math.pow(6.283185307179586d / ((double) f3), 2.0d);
        if (fPow <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        if (fPow <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        double d = fPow;
        this.f9053a = Math.sqrt(d);
        float fSqrt = (float) (6.283185307179586d / Math.sqrt(d));
        this.f9061k = fSqrt;
        this.f9062l = fSqrt;
        this.c = false;
    }

    public final androidx.dynamicanimation.animation.d c(double d, double d10, long j2) {
        double dCos;
        double dPow;
        if (!this.c) {
            if (this.f9059i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d11 = this.f9054b;
            if (d11 > 1.0d) {
                double d12 = this.f9053a;
                this.f9056f = (Math.sqrt((d11 * d11) - 1.0d) * d12) + ((-d11) * d12);
                double d13 = this.f9054b;
                double d14 = this.f9053a;
                this.f9057g = ((-d13) * d14) - (Math.sqrt((d13 * d13) - 1.0d) * d14);
            } else if (d11 >= 0.0d && d11 < 1.0d) {
                this.f9058h = Math.sqrt(1.0d - (d11 * d11)) * this.f9053a;
            }
            this.c = true;
        }
        double d15 = j2 / 1000.0d;
        double d16 = d - this.f9059i;
        double d17 = this.f9054b;
        if (d17 > 1.0d) {
            double d18 = this.f9057g;
            double d19 = ((d18 * d16) - d10) / (d18 - this.f9056f);
            double d20 = d16 - d19;
            dPow = (Math.pow(2.718281828459045d, this.f9056f * d15) * d19) + (Math.pow(2.718281828459045d, d18 * d15) * d20);
            double d21 = this.f9057g;
            double dPow2 = Math.pow(2.718281828459045d, d21 * d15) * d20 * d21;
            double d22 = this.f9056f;
            dCos = (Math.pow(2.718281828459045d, d22 * d15) * d19 * d22) + dPow2;
        } else if (d17 == 1.0d) {
            double d23 = this.f9053a;
            double d24 = (d23 * d16) + d10;
            double d25 = (d24 * d15) + d16;
            double dPow3 = Math.pow(2.718281828459045d, (-d23) * d15) * d25;
            double dPow4 = Math.pow(2.718281828459045d, (-this.f9053a) * d15) * d25;
            double d26 = -this.f9053a;
            dCos = (Math.pow(2.718281828459045d, d26 * d15) * d24) + (dPow4 * d26);
            dPow = dPow3;
        } else {
            double d27 = 1.0d / this.f9058h;
            double d28 = this.f9053a;
            double d29 = ((d17 * d28 * d16) + d10) * d27;
            double dSin = ((Math.sin(this.f9058h * d15) * d29) + (Math.cos(this.f9058h * d15) * d16)) * Math.pow(2.718281828459045d, (-d17) * d28 * d15);
            double d30 = this.f9053a;
            double d31 = this.f9054b;
            double d32 = (-d30) * dSin * d31;
            double dPow5 = Math.pow(2.718281828459045d, (-d31) * d30 * d15);
            double d33 = this.f9058h;
            double dSin2 = Math.sin(d33 * d15) * (-d33) * d16;
            double d34 = this.f9058h;
            dCos = (((Math.cos(d34 * d15) * d29 * d34) + dSin2) * dPow5) + d32;
            dPow = dSin;
        }
        float f3 = (float) (dPow + this.f9059i);
        androidx.dynamicanimation.animation.d dVar = this.f9060j;
        dVar.f1515a = f3;
        dVar.f1516b = (float) dCos;
        return dVar;
    }

    public j(float f3) {
        this.f9053a = Math.sqrt(1500.0d);
        this.f9054b = 0.5d;
        this.c = false;
        this.f9060j = new androidx.dynamicanimation.animation.d();
        this.f9061k = 0.0f;
        this.f9062l = 0.0f;
        this.f9063m = 0.0f;
        this.f9059i = f3;
    }
}
