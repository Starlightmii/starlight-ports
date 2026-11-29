package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f4144b;
    public final /* synthetic */ a1 c;

    public x0(a1 a1Var, int i9) {
        this.f4143a = i9;
        switch (i9) {
            case 1:
                this.c = a1Var;
                this.f4144b = new Rect();
                break;
            case 2:
                this.c = a1Var;
                this.f4144b = new Rect();
                break;
            case 3:
                this.c = a1Var;
                this.f4144b = new Rect();
                break;
            default:
                this.c = a1Var;
                this.f4144b = new Rect();
                break;
        }
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getBarrierDirection() {
        switch (this.f4143a) {
            case 0:
                return 0;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                a1 a1Var = this.c;
                DisplayCutout displayCutout = a1Var.P;
                if (displayCutout == null) {
                    return -1;
                }
                if (!displayCutout.getBoundingRectTop().isEmpty()) {
                    return 1;
                }
                if (!a1Var.P.getBoundingRectBottom().isEmpty()) {
                    return 3;
                }
                if (a1Var.P.getBoundingRectLeft().isEmpty()) {
                    return (a1Var.P.getBoundingRectRight().isEmpty() || a1Var.O) ? -1 : 2;
                }
                return a1Var.N ? -1 : 0;
        }
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getDisplayFrame() {
        switch (this.f4143a) {
            case 0:
                a1 a1Var = this.c;
                int iMax = Math.max(a1Var.E.margin(), a1Var.f3916e.left);
                int iAbs = Math.abs(a1Var.f3915b.height());
                Rect rect = this.f4144b;
                rect.set(0, 0, iMax, iAbs);
                return rect;
            case 1:
                a1 a1Var2 = this.c;
                int iMax2 = Math.max(a1Var2.E.margin(), a1Var2.f3915b.right - a1Var2.f3916e.right);
                Rect rect2 = a1Var2.f3915b;
                int i9 = rect2.right;
                int iAbs2 = Math.abs(rect2.height());
                Rect rect3 = this.f4144b;
                rect3.set(i9 - iMax2, 0, i9, iAbs2);
                return rect3;
            case 2:
                a1 a1Var3 = this.c;
                int iAbs3 = Math.abs(a1Var3.f3915b.width());
                int i10 = a1Var3.f3916e.top + a1Var3.F;
                Rect rect4 = this.f4144b;
                rect4.set(0, 0, iAbs3, i10);
                return rect4;
            default:
                Rect rect5 = this.f4144b;
                rect5.setEmpty();
                a1 a1Var4 = this.c;
                DisplayCutout displayCutout = a1Var4.P;
                if (displayCutout != null) {
                    if (!displayCutout.getBoundingRectTop().isEmpty()) {
                        rect5.set(0, 0, a1Var4.f3915b.width(), Math.max(a1Var4.f3916e.top, a1Var4.P.getBoundingRectTop().bottom));
                    } else if (!a1Var4.P.getBoundingRectBottom().isEmpty()) {
                        rect5.set(0, a1Var4.P.getBoundingRectBottom().top, Math.abs(a1Var4.f3915b.width()), a1Var4.f3915b.bottom);
                    } else if (a1Var4.P.getBoundingRectLeft().isEmpty()) {
                        if (!a1Var4.P.getBoundingRectRight().isEmpty() && !a1Var4.O) {
                            int i11 = a1Var4.P.getBoundingRectRight().left;
                            Rect rect6 = a1Var4.f3915b;
                            rect5.set(i11, 0, rect6.right, Math.abs(rect6.height()));
                        }
                    } else if (!a1Var4.N) {
                        rect5.set(0, 0, a1Var4.P.getBoundingRectLeft().right, Math.abs(a1Var4.f3915b.height()));
                    }
                }
                return rect5;
        }
    }

    @Override // com.coui.appcompat.poplist.p0
    public final Rect getOutsets() {
        switch (this.f4143a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return a1.S;
    }

    @Override // com.coui.appcompat.poplist.p0
    public final int getType() {
        switch (this.f4143a) {
        }
        return 2;
    }
}
