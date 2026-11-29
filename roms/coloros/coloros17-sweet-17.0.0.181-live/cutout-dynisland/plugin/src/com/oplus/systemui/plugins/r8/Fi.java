package com.oplus.systemui.plugins.r8;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Fi extends A2 {
    public C0131dm[] f;
    public C0131dm[] g;
    public int h;
    public Ei i;

    @Override // com.oplus.systemui.plugins.r8.A2
    public final C0131dm d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            C0131dm[] c0131dmArr = this.f;
            C0131dm c0131dm = c0131dmArr[i2];
            if (!zArr[c0131dm.b]) {
                Ei ei = this.i;
                ei.b = c0131dm;
                int i3 = 8;
                if (i != -1) {
                    C0131dm c0131dm2 = c0131dmArr[i];
                    while (i3 >= 0) {
                        float f = c0131dm2.h[i3];
                        float f2 = ei.b.h[i3];
                        if (f2 != f) {
                            if (f2 >= f) {
                                break;
                            }
                            i = i2;
                            break;
                            break;
                        }
                        i3--;
                    }
                } else {
                    while (i3 >= 0) {
                        float f3 = ei.b.h[i3];
                        if (f3 > 0.0f) {
                            break;
                        }
                        if (f3 < 0.0f) {
                            i = i2;
                            break;
                        }
                        i3--;
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // com.oplus.systemui.plugins.r8.A2
    public final void h(A2 a2, boolean z) {
        C0131dm c0131dm = a2.a;
        if (c0131dm == null) {
            return;
        }
        InterfaceC0724z2 interfaceC0724z2 = a2.d;
        int iD = interfaceC0724z2.d();
        for (int i = 0; i < iD; i++) {
            C0131dm c0131dmH = interfaceC0724z2.h(i);
            float fA = interfaceC0724z2.a(i);
            Ei ei = this.i;
            ei.b = c0131dmH;
            boolean z2 = c0131dmH.a;
            float[] fArr = c0131dm.h;
            if (z2) {
                boolean z3 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ei.b.h;
                    float f = (fArr[i2] * fA) + fArr2[i2];
                    fArr2[i2] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        ei.b.h[i2] = 0.0f;
                    } else {
                        z3 = false;
                    }
                }
                if (z3) {
                    ei.c.j(ei.b);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f2 = fArr[i3];
                    if (f2 != 0.0f) {
                        float f3 = f2 * fA;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        ei.b.h[i3] = f3;
                    } else {
                        ei.b.h[i3] = 0.0f;
                    }
                }
                i(c0131dmH);
            }
            this.b = (a2.b * fA) + this.b;
        }
        j(c0131dm);
    }

    public final void i(C0131dm c0131dm) {
        int i;
        int i2 = this.h + 1;
        C0131dm[] c0131dmArr = this.f;
        if (i2 > c0131dmArr.length) {
            C0131dm[] c0131dmArr2 = (C0131dm[]) Arrays.copyOf(c0131dmArr, c0131dmArr.length * 2);
            this.f = c0131dmArr2;
            this.g = (C0131dm[]) Arrays.copyOf(c0131dmArr2, c0131dmArr2.length * 2);
        }
        C0131dm[] c0131dmArr3 = this.f;
        int i3 = this.h;
        c0131dmArr3[i3] = c0131dm;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && c0131dmArr3[i3].b > c0131dm.b) {
            int i5 = 0;
            while (true) {
                i = this.h;
                if (i5 >= i) {
                    break;
                }
                this.g[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(this.g, 0, i, new N0(4));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        c0131dm.a = true;
        c0131dm.a(this);
    }

    public final void j(C0131dm c0131dm) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == c0131dm) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        c0131dm.a = false;
                        return;
                    } else {
                        C0131dm[] c0131dmArr = this.f;
                        int i3 = i + 1;
                        c0131dmArr[i] = c0131dmArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // com.oplus.systemui.plugins.r8.A2
    public final String toString() {
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            C0131dm c0131dm = this.f[i];
            Ei ei = this.i;
            ei.b = c0131dm;
            str = str + ei + " ";
        }
        return str;
    }
}
