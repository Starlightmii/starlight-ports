package x4;

import android.graphics.Rect;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10579a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q0 f10580b;

    public l0(q0 q0Var) {
        this.f10580b = q0Var;
    }

    @Override // x4.h0
    public final void a(i0 i0Var) {
        Rect rect = new Rect();
        i0Var.o(rect);
        q0 q0Var = this.f10580b;
        int i7 = q0Var.f10598f.top;
        this.f10579a = i7;
        int iMax = Math.max(rect.bottom, i7);
        int i10 = rect.top;
        Rect rect2 = q0Var.f10598f;
        int iMin = Math.min(i10, rect2.bottom);
        Rect rect3 = q0Var.f10598f;
        int i11 = rect3.bottom - iMax;
        int i12 = q0Var.A;
        if (i11 >= i12) {
            this.f10579a = iMax;
        } else if (iMin - rect3.top >= i12) {
            this.f10579a = iMin - i12;
        }
        if (q0.O) {
            StringBuilder sb = new StringBuilder("mMainMenuLocateYRule anchorBounds [left ");
            sb.append(rect.left);
            sb.append(" top ");
            sb.append(rect.top);
            sb.append(" right ");
            sb.append(rect.right);
            sb.append(" bottom ");
            sb.append(rect.bottom);
            sb.append("] mMainMenuHeight ");
            sb.append(q0Var.A);
            sb.append(" mAvailableBounds [left ");
            sb.append(rect2.left);
            sb.append(" top ");
            sb.append(rect2.top);
            sb.append(" right ");
            sb.append(rect2.right);
            sb.append(" bottom ");
            sb.append(rect2.bottom);
            sb.append("] result y = ");
            a0.c.y(sb, this.f10579a, "PopupMenuLocateHelper");
        }
        Rect rect4 = i0Var.d;
        int i13 = rect4.left;
        int i14 = this.f10579a;
        rect4.set(i13, i14, rect4.right, q0Var.A + i14);
    }
}
