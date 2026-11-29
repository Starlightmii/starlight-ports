package gg;

/* JADX INFO: loaded from: classes2.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f9251b = new int[10];

    public final int a() {
        if ((this.f9250a & 128) != 0) {
            return this.f9251b[7];
        }
        return 65535;
    }

    public final void b(c0 other) {
        kotlin.jvm.internal.j.g(other, "other");
        for (int i9 = 0; i9 < 10; i9++) {
            if (((1 << i9) & other.f9250a) != 0) {
                c(i9, other.f9251b[i9]);
            }
        }
    }

    public final void c(int i9, int i10) {
        if (i9 >= 0) {
            int[] iArr = this.f9251b;
            if (i9 >= iArr.length) {
                return;
            }
            this.f9250a = (1 << i9) | this.f9250a;
            iArr[i9] = i10;
        }
    }
}
