package n;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f7197a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f7200e;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f7206l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f7198b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f7199c = -1;
    public int d = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7201f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f7202g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f7203h = new float[9];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b[] f7204i = new b[16];
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7205k = 0;

    public g(int i7) {
        this.f7206l = i7;
    }

    public final void a(b bVar) {
        int i7 = 0;
        while (true) {
            int i10 = this.j;
            if (i7 >= i10) {
                b[] bVarArr = this.f7204i;
                if (i10 >= bVarArr.length) {
                    this.f7204i = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f7204i;
                int i11 = this.j;
                bVarArr2[i11] = bVar;
                this.j = i11 + 1;
                return;
            }
            if (this.f7204i[i7] == bVar) {
                return;
            } else {
                i7++;
            }
        }
    }

    public final void b(b bVar) {
        int i7 = this.j;
        int i10 = 0;
        while (i10 < i7) {
            if (this.f7204i[i10] == bVar) {
                while (i10 < i7 - 1) {
                    b[] bVarArr = this.f7204i;
                    int i11 = i10 + 1;
                    bVarArr[i10] = bVarArr[i11];
                    i10 = i11;
                }
                this.j--;
                return;
            }
            i10++;
        }
    }

    public final void c() {
        this.f7206l = 5;
        this.d = 0;
        this.f7198b = -1;
        this.f7199c = -1;
        this.f7200e = 0.0f;
        this.f7201f = false;
        int i7 = this.j;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f7204i[i10] = null;
        }
        this.j = 0;
        this.f7205k = 0;
        this.f7197a = false;
        Arrays.fill(this.f7203h, 0.0f);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f7198b - ((g) obj).f7198b;
    }

    public final void d(c cVar, float f2) {
        this.f7200e = f2;
        this.f7201f = true;
        int i7 = this.j;
        this.f7199c = -1;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f7204i[i10].h(cVar, this, false);
        }
        this.j = 0;
    }

    public final void e(c cVar, b bVar) {
        int i7 = this.j;
        for (int i10 = 0; i10 < i7; i10++) {
            this.f7204i[i10].i(cVar, bVar, false);
        }
        this.j = 0;
    }

    public final String toString() {
        return "" + this.f7198b;
    }
}
