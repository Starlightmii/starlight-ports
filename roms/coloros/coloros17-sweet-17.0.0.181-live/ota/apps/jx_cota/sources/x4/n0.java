package x4;

import android.graphics.Rect;
import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f10584b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q0 f10585c;

    public n0(q0 q0Var, int i7) {
        this.f10583a = i7;
        switch (i7) {
            case 1:
                this.f10585c = q0Var;
                this.f10584b = new Rect();
                break;
            case 2:
                this.f10585c = q0Var;
                this.f10584b = new Rect();
                break;
            case 3:
                this.f10585c = q0Var;
                this.f10584b = new Rect();
                break;
            default:
                this.f10585c = q0Var;
                this.f10584b = new Rect();
                break;
        }
    }

    @Override // x4.g0
    public final int getBarrierDirection() {
        switch (this.f10583a) {
            case 0:
                return 0;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                q0 q0Var = this.f10585c;
                DisplayCutout displayCutout = q0Var.M;
                if (displayCutout == null) {
                    return -1;
                }
                if (!displayCutout.getBoundingRectTop().isEmpty()) {
                    return 1;
                }
                if (!q0Var.M.getBoundingRectBottom().isEmpty()) {
                    return 3;
                }
                if (q0Var.M.getBoundingRectLeft().isEmpty()) {
                    return !q0Var.M.getBoundingRectRight().isEmpty() ? 2 : -1;
                }
                return 0;
        }
    }

    @Override // x4.g0
    public final Rect getDisplayFrame() {
        switch (this.f10583a) {
            case 0:
                q0 q0Var = this.f10585c;
                int iMax = Math.max(q0Var.D.margin(), q0Var.d.left);
                int iAbs = Math.abs(q0Var.f10594a.height());
                Rect rect = this.f10584b;
                rect.set(0, 0, iMax, iAbs);
                return rect;
            case 1:
                q0 q0Var2 = this.f10585c;
                int iMax2 = Math.max(q0Var2.D.margin(), q0Var2.f10594a.right - q0Var2.d.right);
                Rect rect2 = q0Var2.f10594a;
                int i7 = rect2.right;
                int iAbs2 = Math.abs(rect2.height());
                Rect rect3 = this.f10584b;
                rect3.set(i7 - iMax2, 0, i7, iAbs2);
                return rect3;
            case 2:
                q0 q0Var3 = this.f10585c;
                int iAbs3 = Math.abs(q0Var3.f10594a.width());
                int i10 = q0Var3.d.top + q0Var3.E;
                Rect rect4 = this.f10584b;
                rect4.set(0, 0, iAbs3, i10);
                return rect4;
            default:
                q0 q0Var4 = this.f10585c;
                DisplayCutout displayCutout = q0Var4.M;
                Rect rect5 = this.f10584b;
                if (displayCutout != null) {
                    if (!displayCutout.getBoundingRectTop().isEmpty()) {
                        rect5.set(0, 0, q0Var4.f10594a.width(), Math.max(q0Var4.d.top, q0Var4.M.getBoundingRectTop().bottom));
                    } else if (!q0Var4.M.getBoundingRectBottom().isEmpty()) {
                        rect5.set(0, q0Var4.M.getBoundingRectBottom().top, Math.abs(q0Var4.f10594a.width()), q0Var4.f10594a.bottom);
                    } else if (!q0Var4.M.getBoundingRectLeft().isEmpty()) {
                        rect5.set(0, 0, q0Var4.M.getBoundingRectLeft().right, Math.abs(q0Var4.f10594a.height()));
                    } else if (!q0Var4.M.getBoundingRectRight().isEmpty()) {
                        int i11 = q0Var4.M.getBoundingRectRight().left;
                        Rect rect6 = q0Var4.f10594a;
                        rect5.set(i11, 0, rect6.right, Math.abs(rect6.height()));
                    }
                }
                return rect5;
        }
    }

    @Override // x4.g0
    public final Rect getOutsets() {
        switch (this.f10583a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return q0.P;
    }

    @Override // x4.g0
    public final int getType() {
        switch (this.f10583a) {
        }
        return 2;
    }
}
