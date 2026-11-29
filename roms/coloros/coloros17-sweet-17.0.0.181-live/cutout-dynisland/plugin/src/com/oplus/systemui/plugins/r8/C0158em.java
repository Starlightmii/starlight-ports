package com.oplus.systemui.plugins.r8;

import java.util.Arrays;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.em, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0158em implements InterfaceC0724z2 {
    public int a = 16;
    public final int[] b = new int[16];
    public int[] c = new int[16];
    public int[] d = new int[16];
    public float[] e = new float[16];
    public int[] f = new int[16];
    public int[] g = new int[16];
    public int h = 0;
    public int i = -1;
    public final C0652we j;
    public final R7 k;

    public C0158em(C0652we c0652we, R7 r7) {
        this.j = c0652we;
        this.k = r7;
        clear();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final float a(int i) {
        int i2 = this.h;
        int i3 = this.i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.e[i3];
            }
            i3 = this.g[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final void b(C0131dm c0131dm, float f) {
        if (f > -0.001f && f < 0.001f) {
            g(c0131dm, true);
            return;
        }
        int i = 0;
        if (this.h == 0) {
            m(0, c0131dm, f);
            l(c0131dm, 0);
            this.i = 0;
            return;
        }
        int iN = n(c0131dm);
        if (iN != -1) {
            this.e[iN] = f;
            return;
        }
        int i2 = this.h + 1;
        int i3 = this.a;
        if (i2 >= i3) {
            int i4 = i3 * 2;
            this.d = Arrays.copyOf(this.d, i4);
            this.e = Arrays.copyOf(this.e, i4);
            this.f = Arrays.copyOf(this.f, i4);
            this.g = Arrays.copyOf(this.g, i4);
            this.c = Arrays.copyOf(this.c, i4);
            for (int i5 = this.a; i5 < i4; i5++) {
                this.d[i5] = -1;
                this.c[i5] = -1;
            }
            this.a = i4;
        }
        int i6 = this.h;
        int i7 = this.i;
        int i8 = -1;
        for (int i9 = 0; i9 < i6; i9++) {
            int i10 = this.d[i7];
            int i11 = c0131dm.b;
            if (i10 == i11) {
                this.e[i7] = f;
                return;
            }
            if (i10 < i11) {
                i8 = i7;
            }
            i7 = this.g[i7];
            if (i7 == -1) {
                break;
            }
        }
        while (true) {
            if (i >= this.a) {
                i = -1;
                break;
            } else if (this.d[i] == -1) {
                break;
            } else {
                i++;
            }
        }
        m(i, c0131dm, f);
        if (i8 != -1) {
            this.f[i] = i8;
            int[] iArr = this.g;
            iArr[i] = iArr[i8];
            iArr[i8] = i;
        } else {
            this.f[i] = -1;
            if (this.h > 0) {
                this.g[i] = this.i;
                this.i = i;
            } else {
                this.g[i] = -1;
            }
        }
        int i12 = this.g[i];
        if (i12 != -1) {
            this.f[i12] = i;
        }
        l(c0131dm, i);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final float c(A2 a2, boolean z) {
        float fE = e(a2.a);
        g(a2.a, z);
        C0158em c0158em = (C0158em) a2.d;
        int i = c0158em.h;
        int i2 = 0;
        int i3 = 0;
        while (i2 < i) {
            int i4 = c0158em.d[i3];
            if (i4 != -1) {
                k(((C0131dm[]) this.k.d)[i4], c0158em.e[i3] * fE, z);
                i2++;
            }
            i3++;
        }
        return fE;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final void clear() {
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            C0131dm c0131dmH = h(i2);
            if (c0131dmH != null) {
                c0131dmH.b(this.j);
            }
        }
        for (int i3 = 0; i3 < this.a; i3++) {
            this.d[i3] = -1;
            this.c[i3] = -1;
        }
        for (int i4 = 0; i4 < 16; i4++) {
            this.b[i4] = -1;
        }
        this.h = 0;
        this.i = -1;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final int d() {
        return this.h;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final float e(C0131dm c0131dm) {
        int iN = n(c0131dm);
        if (iN != -1) {
            return this.e[iN];
        }
        return 0.0f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final boolean f(C0131dm c0131dm) {
        return n(c0131dm) != -1;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final float g(C0131dm c0131dm, boolean z) {
        int[] iArr;
        int i;
        int iN = n(c0131dm);
        if (iN == -1) {
            return 0.0f;
        }
        int i2 = c0131dm.b;
        int i3 = i2 % 16;
        int[] iArr2 = this.b;
        int i4 = iArr2[i3];
        if (i4 != -1) {
            if (this.d[i4] == i2) {
                int[] iArr3 = this.c;
                iArr2[i3] = iArr3[i4];
                iArr3[i4] = -1;
            } else {
                while (true) {
                    iArr = this.c;
                    i = iArr[i4];
                    if (i == -1 || this.d[i] == i2) {
                        break;
                    }
                    i4 = i;
                }
                if (i != -1 && this.d[i] == i2) {
                    iArr[i4] = iArr[i];
                    iArr[i] = -1;
                }
            }
        }
        float f = this.e[iN];
        if (this.i == iN) {
            this.i = this.g[iN];
        }
        this.d[iN] = -1;
        int[] iArr4 = this.f;
        int i5 = iArr4[iN];
        if (i5 != -1) {
            int[] iArr5 = this.g;
            iArr5[i5] = iArr5[iN];
        }
        int i6 = this.g[iN];
        if (i6 != -1) {
            iArr4[i6] = iArr4[iN];
        }
        this.h--;
        c0131dm.l--;
        if (z) {
            c0131dm.b(this.j);
        }
        return f;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final C0131dm h(int i) {
        int i2 = this.h;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.i;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return ((C0131dm[]) this.k.d)[this.d[i3]];
            }
            i3 = this.g[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final void i(float f) {
        int i = this.h;
        int i2 = this.i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.e;
            fArr[i2] = fArr[i2] / f;
            i2 = this.g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final void j() {
        int i = this.h;
        int i2 = this.i;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.e;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.g[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0724z2
    public final void k(C0131dm c0131dm, float f, boolean z) {
        if (f <= -0.001f || f >= 0.001f) {
            int iN = n(c0131dm);
            if (iN == -1) {
                b(c0131dm, f);
                return;
            }
            float[] fArr = this.e;
            float f2 = fArr[iN] + f;
            fArr[iN] = f2;
            if (f2 <= -0.001f || f2 >= 0.001f) {
                return;
            }
            fArr[iN] = 0.0f;
            g(c0131dm, z);
        }
    }

    public final void l(C0131dm c0131dm, int i) {
        int[] iArr;
        int i2 = c0131dm.b % 16;
        int[] iArr2 = this.b;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.c;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.c[i] = -1;
    }

    public final void m(int i, C0131dm c0131dm, float f) {
        this.d[i] = c0131dm.b;
        this.e[i] = f;
        this.f[i] = -1;
        this.g[i] = -1;
        c0131dm.a(this.j);
        c0131dm.l++;
        this.h++;
    }

    public final int n(C0131dm c0131dm) {
        if (this.h == 0) {
            return -1;
        }
        int i = c0131dm.b;
        int i2 = this.b[i % 16];
        if (i2 == -1) {
            return -1;
        }
        if (this.d[i2] == i) {
            return i2;
        }
        do {
            i2 = this.c[i2];
            if (i2 == -1) {
                break;
            }
        } while (this.d[i2] != i);
        if (i2 != -1 && this.d[i2] == i) {
            return i2;
        }
        return -1;
    }

    public final String toString() {
        String strF;
        String strF2;
        String strF3 = hashCode() + " { ";
        int i = this.h;
        for (int i2 = 0; i2 < i; i2++) {
            C0131dm c0131dmH = h(i2);
            if (c0131dmH != null) {
                String str = strF3 + c0131dmH + " = " + a(i2) + " ";
                int iN = n(c0131dmH);
                String strF4 = com.heytap.log.a.f(str, "[p: ");
                int i3 = this.f[iN];
                R7 r7 = this.k;
                if (i3 != -1) {
                    StringBuilder sbM = com.heytap.log.a.m(strF4);
                    sbM.append(((C0131dm[]) r7.d)[this.d[this.f[iN]]]);
                    strF = sbM.toString();
                } else {
                    strF = com.heytap.log.a.f(strF4, "none");
                }
                String strF5 = com.heytap.log.a.f(strF, ", n: ");
                if (this.g[iN] != -1) {
                    StringBuilder sbM2 = com.heytap.log.a.m(strF5);
                    sbM2.append(((C0131dm[]) r7.d)[this.d[this.g[iN]]]);
                    strF2 = sbM2.toString();
                } else {
                    strF2 = com.heytap.log.a.f(strF5, "none");
                }
                strF3 = com.heytap.log.a.f(strF2, "]");
            }
        }
        return com.heytap.log.a.f(strF3, " }");
    }
}
