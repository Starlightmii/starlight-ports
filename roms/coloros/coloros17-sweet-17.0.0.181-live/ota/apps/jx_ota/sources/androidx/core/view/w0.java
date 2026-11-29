package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public abstract class w0 {
    public static boolean a(ViewParent viewParent, View view, float f3, float f10, boolean z10) {
        return viewParent.onNestedFling(view, f3, f10, z10);
    }

    public static boolean b(ViewParent viewParent, View view, float f3, float f10) {
        return viewParent.onNestedPreFling(view, f3, f10);
    }

    public static void c(ViewParent viewParent, View view, int i9, int i10, int[] iArr) {
        viewParent.onNestedPreScroll(view, i9, i10, iArr);
    }

    public static void d(ViewParent viewParent, View view, int i9, int i10, int i11, int i12) {
        viewParent.onNestedScroll(view, i9, i10, i11, i12);
    }

    public static void e(ViewParent viewParent, View view, View view2, int i9) {
        viewParent.onNestedScrollAccepted(view, view2, i9);
    }

    public static boolean f(ViewParent viewParent, View view, View view2, int i9) {
        return viewParent.onStartNestedScroll(view, view2, i9);
    }

    public static void g(ViewParent viewParent, View view) {
        viewParent.onStopNestedScroll(view);
    }
}
