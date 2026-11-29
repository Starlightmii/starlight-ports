package m;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11499a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11501e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable$Type f11505i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11500b = -1;
    public int c = -1;
    public int d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11502f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f11503g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f11504h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c[] f11506j = new c[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11507k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f11508l = 0;

    public i(SolverVariable$Type solverVariable$Type) {
        this.f11505i = solverVariable$Type;
    }

    public final void a(c cVar) {
        int i9 = 0;
        while (true) {
            int i10 = this.f11507k;
            if (i9 >= i10) {
                c[] cVarArr = this.f11506j;
                if (i10 >= cVarArr.length) {
                    this.f11506j = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f11506j;
                int i11 = this.f11507k;
                cVarArr2[i11] = cVar;
                this.f11507k = i11 + 1;
                return;
            }
            if (this.f11506j[i9] == cVar) {
                return;
            } else {
                i9++;
            }
        }
    }

    public final void b(c cVar) {
        int i9 = this.f11507k;
        int i10 = 0;
        while (i10 < i9) {
            if (this.f11506j[i10] == cVar) {
                while (i10 < i9 - 1) {
                    c[] cVarArr = this.f11506j;
                    int i11 = i10 + 1;
                    cVarArr[i10] = cVarArr[i11];
                    i10 = i11;
                }
                this.f11507k--;
                return;
            }
            i10++;
        }
    }

    public final void c() {
        this.f11505i = SolverVariable$Type.UNKNOWN;
        this.d = 0;
        this.f11500b = -1;
        this.c = -1;
        this.f11501e = 0.0f;
        this.f11502f = false;
        int i9 = this.f11507k;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f11506j[i10] = null;
        }
        this.f11507k = 0;
        this.f11508l = 0;
        this.f11499a = false;
        Arrays.fill(this.f11504h, 0.0f);
    }

    public final void d(c cVar) {
        int i9 = this.f11507k;
        for (int i10 = 0; i10 < i9; i10++) {
            this.f11506j[i10].h(cVar, false);
        }
        this.f11507k = 0;
    }

    public final String toString() {
        return "" + this.f11500b;
    }
}
