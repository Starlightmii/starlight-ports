package x4;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends v5.f {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final boolean f10541l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f10542b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f10543c;
    public Rect d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Rect f10544e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Rect f10545f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Rect f10546g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Rect f10547h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Rect f10548i;
    public Rect j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f10549k;

    static {
        f10541l = w4.a.f10032b || Log.isLoggable("PopupMenuDomain", 3);
    }

    public final void n() {
        Log.d("PopupMenuDomain", "mWindow = " + this.f10542b + " mAnchor = " + this.f10543c + " mAnchorOutsets = " + this.f10548i + " mWindowBarriers = " + this.j + " mMainMenu = " + this.d + " mMainMenuRelocated = " + this.f10544e + " mSubMenu = " + this.f10545f + " mSubMenuAnchor = " + this.f10547h + " mGlobalOffsetX = 0 mGlobalOffsetY = 0");
    }

    public final void o(Rect rect) {
        Rect rect2 = this.f10543c;
        int i7 = rect2.left;
        Rect rect3 = this.f10548i;
        rect.set(i7 - rect3.left, rect2.top - rect3.top, rect2.right + rect3.right, rect2.bottom + rect3.bottom);
    }

    public final void p(Rect rect) {
        Rect rect2 = this.f10542b;
        int i7 = rect2.left;
        Rect rect3 = this.j;
        rect.set(i7 + rect3.left, rect2.top + rect3.top, rect2.right - rect3.right, rect2.bottom - rect3.bottom);
        if (f10541l) {
            StringBuilder sb = new StringBuilder("PopupMenuDomain getAvailableRect mWindow.left ");
            sb.append(rect2.left);
            sb.append(" mWindowBarriers.left ");
            sb.append(rect3.left);
            sb.append(" mWindow.top ");
            sb.append(rect2.top);
            sb.append(" mWindowBarriers.top ");
            sb.append(rect3.top);
            sb.append(" mWindow.right ");
            sb.append(rect2.right);
            sb.append(" mWindowBarriers.right ");
            sb.append(rect3.right);
            sb.append(" mWindow.bottom ");
            sb.append(rect2.bottom);
            sb.append(" mWindowBarriers.bottom ");
            a0.c.y(sb, rect3.bottom, "PopupMenuDomain");
        }
    }

    public final int q() {
        Rect rect = this.f10542b;
        int i7 = rect.bottom;
        Rect rect2 = this.j;
        return (i7 - rect2.bottom) - (rect.top + rect2.top);
    }

    public final int r() {
        int iCenterX = this.f10543c.centerX();
        Rect rect = this.d;
        return Math.min(Math.max(iCenterX - rect.left, 0), rect.width());
    }

    public final int s() {
        Rect rect = this.d;
        if (rect.centerY() > this.f10543c.centerY()) {
            return 0;
        }
        return rect.height();
    }

    public final int t() {
        Rect rect = this.d;
        if (rect.isEmpty()) {
            return 1;
        }
        int iCenterX = this.f10543c.centerX();
        int iCenterX2 = rect.centerX();
        Rect rect2 = this.f10542b;
        int i7 = rect2.left;
        Rect rect3 = this.j;
        int i10 = i7 + rect3.left;
        int i11 = rect2.right - rect3.right;
        if (rect.left == i10) {
            return 0;
        }
        if (rect.right == i11) {
            return 2;
        }
        if (iCenterX2 == iCenterX) {
            return 1;
        }
        return iCenterX2 < iCenterX ? 0 : 2;
    }
}
