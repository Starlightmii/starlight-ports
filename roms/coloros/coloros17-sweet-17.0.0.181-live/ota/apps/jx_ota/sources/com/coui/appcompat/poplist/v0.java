package com.coui.appcompat.poplist;

import android.graphics.Rect;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class v0 implements q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f4137a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f4138b;

    public v0(a1 a1Var) {
        this.f4138b = a1Var;
    }

    @Override // com.coui.appcompat.poplist.q0
    public final void a(s0 s0Var) {
        Rect rect = new Rect();
        s0Var.Y(rect);
        a1 a1Var = this.f4138b;
        int i9 = a1Var.f3918g.top;
        this.f4137a = i9;
        int iMax = Math.max(rect.bottom, i9);
        int i10 = rect.top;
        Rect rect2 = a1Var.f3918g;
        int iMin = Math.min(i10, rect2.bottom);
        Rect rect3 = a1Var.f3918g;
        int i11 = rect3.bottom - iMax;
        int i12 = a1Var.B;
        if (i11 >= i12) {
            this.f4137a = iMax;
        } else if (iMin - rect3.top >= i12) {
            this.f4137a = iMin - i12;
        }
        if (a1.R) {
            Log.d("PopupMenuLocateHelper", "mMainMenuLocateYRule anchorBounds [left " + rect.left + " top " + rect.top + " right " + rect.right + " bottom " + rect.bottom + "] mMainMenuHeight " + a1Var.B + " mAvailableBounds [left " + rect2.left + " top " + rect2.top + " right " + rect2.right + " bottom " + rect2.bottom + "] result y = " + this.f4137a);
        }
        Rect rect4 = s0Var.f4114j;
        int i13 = rect4.left;
        int i14 = this.f4137a;
        rect4.set(i13, i14, rect4.right, a1Var.B + i14);
    }
}
