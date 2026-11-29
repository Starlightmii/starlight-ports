package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class u0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f4134b;

    public /* synthetic */ u0(a1 a1Var, int i9) {
        this.f4133a = i9;
        this.f4134b = a1Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[PHI: r3 r7
      0x007b: PHI (r3v29 int) = (r3v28 int), (r3v32 int) binds: [B:28:0x0086, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r7v24 int) = (r7v22 int), (r7v25 int) binds: [B:28:0x0086, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.coui.appcompat.poplist.q0
    public final void a(s0 s0Var) {
        int i9;
        int iHeight;
        int i10;
        int i11;
        switch (this.f4133a) {
            case 0:
                int iCenterX = s0Var.f4113i.centerX();
                a1 a1Var = this.f4134b;
                int i12 = a1Var.A;
                int iMin = iCenterX - (i12 / 2);
                Rect rect = a1Var.f3918g;
                int i13 = rect.right;
                int i14 = rect.left;
                if (i13 - i14 >= i12) {
                    iMin = Math.min(Math.max(iMin, i14), a1Var.f3918g.right - a1Var.A);
                }
                Rect rect2 = s0Var.f4114j;
                rect2.set(iMin, rect2.top, a1Var.A + iMin, rect2.bottom);
                break;
            case 1:
                int iCenterY = s0Var.f4113i.centerY();
                a1 a1Var2 = this.f4134b;
                int i15 = a1Var2.B;
                int iMin2 = iCenterY - (i15 / 2);
                Rect rect3 = a1Var2.f3918g;
                int i16 = rect3.bottom;
                int i17 = rect3.top;
                if (i16 - i17 >= i15) {
                    iMin2 = Math.min(Math.max(iMin2, i17), a1Var2.f3918g.bottom - a1Var2.B);
                }
                Rect rect4 = s0Var.f4114j;
                rect4.set(rect4.left, iMin2, rect4.right, a1Var2.B + iMin2);
                break;
            case 2:
                a1 a1Var3 = this.f4134b;
                int iCenterX2 = a1Var3.c.f4113i.centerX();
                int i18 = a1Var3.A;
                int iCenterX3 = iCenterX2 - (i18 / 2);
                Rect rect5 = a1Var3.f3918g;
                int i19 = rect5.left;
                if (iCenterX3 < i19) {
                    iCenterX3 = i19;
                }
                int i20 = iCenterX3 + i18;
                int i21 = rect5.right;
                if (i20 > i21) {
                    iCenterX3 = i21 - i18;
                }
                if (iCenterX3 < i19) {
                    iCenterX3 = rect5.centerX() - (a1Var3.A / 2);
                }
                if (a1.R) {
                    StringBuilder sb2 = new StringBuilder("mMainMenuLocateXRule mAnchor [left ");
                    s0 s0Var2 = a1Var3.c;
                    sb2.append(s0Var2.f4113i.left);
                    sb2.append(" top ");
                    sb2.append(s0Var2.f4113i.top);
                    sb2.append(" right ");
                    sb2.append(s0Var2.f4113i.right);
                    sb2.append(" bottom ");
                    sb2.append(s0Var2.f4113i.bottom);
                    sb2.append("] mMainMenuWidth ");
                    sb2.append(a1Var3.A);
                    sb2.append(" mAvailableBounds [left ");
                    sb2.append(rect5.left);
                    sb2.append(" top ");
                    sb2.append(rect5.top);
                    sb2.append(" right ");
                    sb2.append(rect5.right);
                    sb2.append(" bottom ");
                    sb2.append(rect5.bottom);
                    sb2.append("] result x = ");
                    sb2.append(iCenterX3);
                    Log.d("PopupMenuLocateHelper", sb2.toString());
                }
                Rect rect6 = s0Var.f4114j;
                rect6.set(iCenterX3, rect6.top, a1Var3.A + iCenterX3, rect6.bottom);
                break;
            case 3:
                a1 a1Var4 = this.f4134b;
                if (!a1Var4.d()) {
                    int iWidth = (int) (s0Var.f4114j.width() * 0.9f);
                    Rect rect7 = s0Var.f4114j;
                    int iHeight2 = (int) (rect7.height() * 0.9f);
                    int iCenterX4 = rect7.centerX() - (iWidth / 2);
                    int iCenterY2 = rect7.centerY() - (iHeight2 / 2);
                    s0Var.f4115k.set(iCenterX4, iCenterY2, iWidth + iCenterX4, iHeight2 + iCenterY2);
                } else {
                    int iWidth2 = (int) (s0Var.f4114j.width() * 0.9f);
                    Rect rect8 = s0Var.f4114j;
                    int iHeight3 = (int) (rect8.height() * 0.9f);
                    int i22 = rect8.left;
                    int i23 = rect8.top;
                    Rect rect9 = s0Var.f4115k;
                    rect9.set(i22, i23, iWidth2 + i22, iHeight3 + i23);
                    int iWidth3 = rect8.width() - rect9.width();
                    int iCenterX5 = s0Var.f4113i.centerX();
                    int iCenterX6 = rect8.centerX();
                    if (iCenterX5 < iCenterX6 - 1) {
                        iWidth3 = 0;
                    } else if (iCenterX5 <= iCenterX6 + 1) {
                        iWidth3 /= 2;
                    }
                    int i24 = rect8.top;
                    int i25 = a1Var4.H;
                    int i26 = a1Var4.D;
                    int i27 = i24 + i25 + i26;
                    int i28 = a1Var4.f3918g.bottom;
                    rect9.offset(iWidth3, i27 >= i28 ? ((i28 - i26) - i25) - i24 : 0);
                }
                break;
            default:
                Rect rect10 = s0Var.f4116l;
                a1 a1Var5 = this.f4134b;
                rect10.set(0, 0, a1Var5.C, a1Var5.D);
                boolean zD = a1Var5.d();
                Rect rect11 = s0Var.f4115k;
                Rect rect12 = s0Var.f4114j;
                if (zD) {
                    i9 = rect12.left;
                } else {
                    boolean z10 = a1Var5.K;
                    Rect rect13 = a1Var5.f3918g;
                    int i29 = a1Var5.I;
                    if (z10) {
                        i9 = rect11.right - i29;
                        int i30 = a1Var5.C;
                        if (i9 + i30 >= rect13.right) {
                            i9 = (rect11.left + i29) - i30;
                        }
                    } else {
                        i9 = (rect11.left + i29) - a1Var5.C;
                        if (i9 <= rect13.left) {
                            i9 = rect11.right - i29;
                        }
                    }
                }
                boolean zD2 = a1Var5.d();
                Rect rect14 = a1Var5.f3918g;
                Rect rect15 = a1Var5.f3919h;
                if (zD2) {
                    iHeight = ((int) (((rect12.height() > 0 ? rect11.height() / rect12.height() : 1.0f) * (rect15.top - rect12.top)) + rect11.top)) - a1Var5.J;
                    i10 = a1Var5.D;
                    int i31 = iHeight + i10;
                    i11 = rect14.bottom;
                    if (i31 >= i11) {
                        iHeight = i11 - i10;
                    }
                } else {
                    iHeight = rect15.top;
                    i10 = a1Var5.D;
                    int i32 = iHeight + i10;
                    i11 = rect14.bottom;
                    if (i32 >= i11) {
                        iHeight = i11 - i10;
                    }
                }
                s0Var.f4116l.offset(i9, iHeight);
                break;
        }
    }
}
