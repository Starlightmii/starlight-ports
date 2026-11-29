package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class g2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2110b;
    public int c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2111e;

    public final boolean a() {
        int i9;
        int i10;
        int i11;
        int i12 = this.f2109a;
        int i13 = 2;
        if ((i12 & 7) != 0) {
            int i14 = this.d;
            int i15 = this.f2110b;
            if (i14 > i15) {
                i11 = 1;
            } else {
                i11 = i14 == i15 ? 2 : 4;
            }
            if ((i11 & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 112) != 0) {
            int i16 = this.d;
            int i17 = this.c;
            if (i16 > i17) {
                i10 = 1;
            } else {
                i10 = i16 == i17 ? 2 : 4;
            }
            if (((i10 << 4) & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 1792) != 0) {
            int i18 = this.f2111e;
            int i19 = this.f2110b;
            if (i18 > i19) {
                i9 = 1;
            } else {
                i9 = i18 == i19 ? 2 : 4;
            }
            if (((i9 << 8) & i12) == 0) {
                return false;
            }
        }
        if ((i12 & 28672) != 0) {
            int i20 = this.f2111e;
            int i21 = this.c;
            if (i20 > i21) {
                i13 = 1;
            } else if (i20 != i21) {
                i13 = 4;
            }
            if (((i13 << 12) & i12) == 0) {
                return false;
            }
        }
        return true;
    }
}
