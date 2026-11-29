package b3;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.Log;
import android.view.DisplayCutout;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Rect f2610a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Rect f2611b;
    public static final int[] c = new int[2];
    public static final int[] d = new int[2];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Point f2612e = new Point();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Rect f2613f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Rect f2614g = new Rect();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f2615h = new int[2];

    public static Point a(Context context, int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        Rect rect = f2613f;
        if (f2611b == null) {
            Log.e("c", "The AnchorRectInWindow is null");
            return null;
        }
        Point point = new Point();
        Point point2 = f2612e;
        int i15 = point2.x - (i9 / 2);
        int i16 = c() ? point2.y : f2611b.bottom;
        int i17 = c() ? point2.y : f2611b.top;
        Rect rect2 = f2610a;
        int i18 = 0;
        if (rect2 == null) {
            e2.a.c("c", "The sDecorViewRectInWindow is null, must calling init() first");
            i11 = 0;
        } else {
            i11 = rect2.bottom - rect.bottom;
        }
        int i19 = i11 - i16;
        Rect rect3 = f2614g;
        int i20 = rect3.top;
        int i21 = rect3.bottom;
        if (i19 >= i10 + i20 + i21) {
            int i22 = i20 + i16 + i10;
            Rect rect4 = f2610a;
            if (rect4 == null) {
                e2.a.c("c", "The sDecorViewRectInWindow is null, must calling init() first");
                i14 = 0;
            } else {
                i14 = rect4.bottom - rect.bottom;
            }
            if (i22 < i14) {
                i16 += rect3.top;
            }
        } else {
            i16 = (i17 - i10) - i21;
        }
        Rect rect5 = f2610a;
        if (rect5 == null) {
            e2.a.c("c", "The sDecorViewRectInWindow is null, must calling init() first");
            i12 = 0;
        } else {
            i12 = rect5.right - rect.right;
        }
        int iMin = Math.min(i15, (i12 - rect3.right) - i9);
        Rect rect6 = f2610a;
        if (rect6 == null) {
            e2.a.c("c", "The sDecorViewRectInWindow is null, must calling init() first");
            i13 = 0;
        } else {
            i13 = rect6.left + rect.left;
        }
        int iMax = Math.max(i13 + rect3.left, iMin);
        Rect rect7 = f2610a;
        if (rect7 == null) {
            e2.a.c("c", "The sDecorViewRectInWindow is null, must calling init() first");
        } else {
            i18 = rect7.top + rect.top;
        }
        point.set(iMax, Math.max(i18 + rect3.top, i16));
        return point;
    }

    public static int b() {
        if (c()) {
            return d[1] + f2615h[1];
        }
        Rect rect = f2611b;
        if (rect != null) {
            return rect.centerY();
        }
        e2.a.c("c", "The AnchorRectInWindow is null, must calling init() first");
        return 0;
    }

    public static boolean c() {
        int[] iArr = d;
        return (iArr[0] == 0 && iArr[1] == 0) ? false : true;
    }

    public static void d(View view, int i9, int i10) {
        DisplayCutout displayCutout;
        int[] iArr = d;
        int iCenterX = 0;
        iArr[0] = 0;
        iArr[1] = 0;
        f2613f.set(0, 0, 0, 0);
        f2614g.set(0, 0, 0, 0);
        if (i9 != 0 || i10 != 0) {
            iArr[0] = i9;
            iArr[1] = i10;
        }
        int[] iArr2 = new int[2];
        f2610a = new Rect();
        f2611b = new Rect();
        view.getWindowVisibleDisplayFrame(f2610a);
        view.getGlobalVisibleRect(f2611b);
        Rect rect = new Rect();
        view.getRootView().getGlobalVisibleRect(rect);
        view.getRootView().getLocationOnScreen(iArr2);
        rect.offset(iArr2[0], iArr2[1]);
        Rect rect2 = f2610a;
        rect2.left = Math.max(rect2.left, rect.left);
        Rect rect3 = f2610a;
        rect3.top = Math.max(rect3.top, rect.top);
        Rect rect4 = f2610a;
        rect4.right = Math.min(rect4.right, rect.right);
        Rect rect5 = f2610a;
        rect5.bottom = Math.min(rect5.bottom, rect.bottom);
        view.getRootView().getLocationOnScreen(iArr2);
        int i11 = iArr2[0];
        int i12 = iArr2[1];
        view.getRootView().getLocationInWindow(iArr2);
        int i13 = iArr2[0];
        int i14 = iArr2[1];
        int[] iArr3 = c;
        int i15 = i11 - i13;
        iArr3[0] = i15;
        int i16 = i12 - i14;
        iArr3[1] = i16;
        f2610a.offset(-i15, -i16);
        int[] iArr4 = f2615h;
        view.getLocationInWindow(iArr4);
        Point point = f2612e;
        if (c()) {
            iCenterX = iArr[0] + iArr4[0];
        } else {
            Rect rect6 = f2611b;
            if (rect6 == null) {
                e2.a.c("c", "The AnchorRectInWindow is null, must calling init() first");
            } else {
                iCenterX = rect6.centerX();
            }
        }
        point.x = iCenterX;
        point.y = b();
        if (view.getRootWindowInsets() == null || (displayCutout = view.getRootWindowInsets().getDisplayCutout()) == null) {
            return;
        }
        for (Rect rect7 : displayCutout.getBoundingRects()) {
            int i17 = rect7.top;
            if (i17 == 0) {
                Rect rect8 = f2610a;
                rect8.top = Math.max(rect8.top, rect7.bottom);
            } else {
                int i18 = rect7.bottom;
                Rect rect9 = f2610a;
                int i19 = rect9.bottom;
                if (i18 == i19) {
                    rect9.bottom = Math.min(i19, i17);
                } else {
                    int i20 = rect7.left;
                    if (i20 == 0) {
                        rect9.left = Math.max(rect9.left, rect7.right);
                    } else {
                        int i21 = rect7.right;
                        int i22 = rect9.right;
                        if (i21 == i22) {
                            rect9.right = Math.min(i22, i20);
                        }
                    }
                }
            }
        }
    }
}
