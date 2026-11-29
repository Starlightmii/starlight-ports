package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f1537a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f1538b;
    public boolean c;
    public double d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f1539e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public double f1540f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public double f1541g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public double f1542h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f1543i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f1544j;

    public j() {
        this.f1537a = Math.sqrt(1500.0d);
        this.f1538b = 0.5d;
        this.c = false;
        this.f1543i = Double.MAX_VALUE;
        this.f1544j = new d();
    }

    public final void a() {
        this.f1538b = 1.0f;
        this.c = false;
    }

    public final void b(float f3) {
        if (f3 <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f1537a = Math.sqrt(f3);
        this.c = false;
    }

    public final d c(double d, double d10, long j2) {
        double dCos;
        double dPow;
        if (!this.c) {
            if (this.f1543i == Double.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            double d11 = this.f1538b;
            if (d11 > 1.0d) {
                double d12 = this.f1537a;
                this.f1540f = (Math.sqrt((d11 * d11) - 1.0d) * d12) + ((-d11) * d12);
                double d13 = this.f1538b;
                double d14 = this.f1537a;
                this.f1541g = ((-d13) * d14) - (Math.sqrt((d13 * d13) - 1.0d) * d14);
            } else if (d11 >= 0.0d && d11 < 1.0d) {
                this.f1542h = Math.sqrt(1.0d - (d11 * d11)) * this.f1537a;
            }
            this.c = true;
        }
        double d15 = j2 / 1000.0d;
        double d16 = d - this.f1543i;
        double d17 = this.f1538b;
        if (d17 > 1.0d) {
            double d18 = this.f1541g;
            double d19 = ((d18 * d16) - d10) / (d18 - this.f1540f);
            double d20 = d16 - d19;
            dPow = (Math.pow(2.718281828459045d, this.f1540f * d15) * d19) + (Math.pow(2.718281828459045d, d18 * d15) * d20);
            double d21 = this.f1541g;
            double dPow2 = Math.pow(2.718281828459045d, d21 * d15) * d20 * d21;
            double d22 = this.f1540f;
            dCos = (Math.pow(2.718281828459045d, d22 * d15) * d19 * d22) + dPow2;
        } else if (d17 == 1.0d) {
            double d23 = this.f1537a;
            double d24 = (d23 * d16) + d10;
            double d25 = (d24 * d15) + d16;
            double dPow3 = Math.pow(2.718281828459045d, (-d23) * d15) * d25;
            double dPow4 = Math.pow(2.718281828459045d, (-this.f1537a) * d15) * d25;
            double d26 = -this.f1537a;
            dCos = (Math.pow(2.718281828459045d, d26 * d15) * d24) + (dPow4 * d26);
            dPow = dPow3;
        } else {
            double d27 = 1.0d / this.f1542h;
            double d28 = this.f1537a;
            double d29 = ((d17 * d28 * d16) + d10) * d27;
            double dSin = ((Math.sin(this.f1542h * d15) * d29) + (Math.cos(this.f1542h * d15) * d16)) * Math.pow(2.718281828459045d, (-d17) * d28 * d15);
            double d30 = this.f1537a;
            double d31 = this.f1538b;
            double d32 = (-d30) * dSin * d31;
            double dPow5 = Math.pow(2.718281828459045d, (-d31) * d30 * d15);
            double d33 = this.f1542h;
            double dSin2 = Math.sin(d33 * d15) * (-d33) * d16;
            double d34 = this.f1542h;
            dCos = (((Math.cos(d34 * d15) * d29 * d34) + dSin2) * dPow5) + d32;
            dPow = dSin;
        }
        float f3 = (float) (dPow + this.f1543i);
        d dVar = this.f1544j;
        dVar.f1515a = f3;
        dVar.f1516b = (float) dCos;
        return dVar;
    }

    public j(float f3) {
        this.f1537a = Math.sqrt(1500.0d);
        this.f1538b = 0.5d;
        this.c = false;
        this.f1544j = new d();
        this.f1543i = f3;
    }
}
