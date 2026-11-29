package x4;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class k0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10577a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f10578b;

    public /* synthetic */ k0(q0 q0Var, int i7) {
        this.f10577a = i7;
        this.f10578b = q0Var;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x007b A[PHI: r3 r7
      0x007b: PHI (r3v29 int) = (r3v28 int), (r3v32 int) binds: [B:28:0x0086, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x007b: PHI (r7v24 int) = (r7v22 int), (r7v25 int) binds: [B:28:0x0086, B:24:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // x4.h0
    public final void a(i0 i0Var) {
        int i7;
        int iHeight;
        int i10;
        int i11;
        switch (this.f10577a) {
            case 0:
                int iCenterX = i0Var.f10543c.centerX();
                q0 q0Var = this.f10578b;
                int i12 = q0Var.f10617z;
                int iMin = iCenterX - (i12 / 2);
                Rect rect = q0Var.f10598f;
                int i13 = rect.right;
                int i14 = rect.left;
                if (i13 - i14 >= i12) {
                    iMin = Math.min(Math.max(iMin, i14), q0Var.f10598f.right - q0Var.f10617z);
                }
                Rect rect2 = i0Var.d;
                rect2.set(iMin, rect2.top, q0Var.f10617z + iMin, rect2.bottom);
                break;
            case 1:
                int iCenterY = i0Var.f10543c.centerY();
                q0 q0Var2 = this.f10578b;
                int i15 = q0Var2.A;
                int iMin2 = iCenterY - (i15 / 2);
                Rect rect3 = q0Var2.f10598f;
                int i16 = rect3.bottom;
                int i17 = rect3.top;
                if (i16 - i17 >= i15) {
                    iMin2 = Math.min(Math.max(iMin2, i17), q0Var2.f10598f.bottom - q0Var2.A);
                }
                Rect rect4 = i0Var.d;
                rect4.set(rect4.left, iMin2, rect4.right, q0Var2.A + iMin2);
                break;
            case 2:
                q0 q0Var3 = this.f10578b;
                int iCenterX2 = q0Var3.f10595b.f10543c.centerX();
                int i18 = q0Var3.f10617z;
                int iCenterX3 = iCenterX2 - (i18 / 2);
                Rect rect5 = q0Var3.f10598f;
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
                    iCenterX3 = rect5.centerX() - (q0Var3.f10617z / 2);
                }
                if (q0.O) {
                    StringBuilder sb = new StringBuilder("mMainMenuLocateXRule mAnchor [left ");
                    i0 i0Var2 = q0Var3.f10595b;
                    sb.append(i0Var2.f10543c.left);
                    sb.append(" top ");
                    sb.append(i0Var2.f10543c.top);
                    sb.append(" right ");
                    sb.append(i0Var2.f10543c.right);
                    sb.append(" bottom ");
                    sb.append(i0Var2.f10543c.bottom);
                    sb.append("] mMainMenuWidth ");
                    sb.append(q0Var3.f10617z);
                    sb.append(" mAvailableBounds [left ");
                    sb.append(rect5.left);
                    sb.append(" top ");
                    sb.append(rect5.top);
                    sb.append(" right ");
                    sb.append(rect5.right);
                    sb.append(" bottom ");
                    sb.append(rect5.bottom);
                    sb.append("] result x = ");
                    sb.append(iCenterX3);
                    Log.d("PopupMenuLocateHelper", sb.toString());
                }
                Rect rect6 = i0Var.d;
                rect6.set(iCenterX3, rect6.top, q0Var3.f10617z + iCenterX3, rect6.bottom);
                break;
            case 3:
                q0 q0Var4 = this.f10578b;
                if (!q0Var4.c()) {
                    int iWidth = (int) (i0Var.d.width() * 0.9f);
                    Rect rect7 = i0Var.d;
                    int iHeight2 = (int) (rect7.height() * 0.9f);
                    int iCenterX4 = rect7.centerX() - (iWidth / 2);
                    int iCenterY2 = rect7.centerY() - (iHeight2 / 2);
                    i0Var.f10544e.set(iCenterX4, iCenterY2, iWidth + iCenterX4, iHeight2 + iCenterY2);
                } else {
                    int iWidth2 = (int) (i0Var.d.width() * 0.9f);
                    Rect rect8 = i0Var.d;
                    int iHeight3 = (int) (rect8.height() * 0.9f);
                    int i22 = rect8.left;
                    int i23 = rect8.top;
                    Rect rect9 = i0Var.f10544e;
                    rect9.set(i22, i23, iWidth2 + i22, iHeight3 + i23);
                    int iWidth3 = rect8.width() - rect9.width();
                    int iCenterX5 = i0Var.f10543c.centerX();
                    int iCenterX6 = rect8.centerX();
                    if (iCenterX5 < iCenterX6 - 1) {
                        iWidth3 = 0;
                    } else if (iCenterX5 <= iCenterX6 + 1) {
                        iWidth3 /= 2;
                    }
                    int i24 = rect8.top;
                    int i25 = q0Var4.G;
                    int i26 = q0Var4.C;
                    int i27 = i24 + i25 + i26;
                    int i28 = q0Var4.f10598f.bottom;
                    rect9.offset(iWidth3, i27 >= i28 ? ((i28 - i26) - i25) - i24 : 0);
                }
                break;
            default:
                Rect rect10 = i0Var.f10545f;
                q0 q0Var5 = this.f10578b;
                rect10.set(0, 0, q0Var5.B, q0Var5.C);
                boolean zC = q0Var5.c();
                Rect rect11 = i0Var.f10544e;
                Rect rect12 = i0Var.d;
                if (zC) {
                    i7 = rect12.left;
                } else {
                    boolean z10 = q0Var5.J;
                    Rect rect13 = q0Var5.f10598f;
                    int i29 = q0Var5.H;
                    if (z10) {
                        i7 = rect11.right - i29;
                        int i30 = q0Var5.B;
                        if (i7 + i30 >= rect13.right) {
                            i7 = (rect11.left + i29) - i30;
                        }
                    } else {
                        i7 = (rect11.left + i29) - q0Var5.B;
                        if (i7 <= rect13.left) {
                            i7 = rect11.right - i29;
                        }
                    }
                }
                boolean zC2 = q0Var5.c();
                Rect rect14 = q0Var5.f10598f;
                Rect rect15 = q0Var5.f10599g;
                if (zC2) {
                    iHeight = ((int) (((rect12.height() > 0 ? rect11.height() / rect12.height() : 1.0f) * (rect15.top - rect12.top)) + rect11.top)) - q0Var5.I;
                    i10 = q0Var5.C;
                    int i31 = iHeight + i10;
                    i11 = rect14.bottom;
                    if (i31 >= i11) {
                        iHeight = i11 - i10;
                    }
                } else {
                    iHeight = rect15.top;
                    i10 = q0Var5.C;
                    int i32 = iHeight + i10;
                    i11 = rect14.bottom;
                    if (i32 >= i11) {
                        iHeight = i11 - i10;
                    }
                }
                i0Var.f10545f.offset(i7, iHeight);
                break;
        }
    }
}
