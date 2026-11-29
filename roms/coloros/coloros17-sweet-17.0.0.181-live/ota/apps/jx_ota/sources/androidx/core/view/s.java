package androidx.core.view;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewParent f1405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ViewParent f1406b;
    public final ViewGroup c;
    public boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f1407e;

    public s(ViewGroup viewGroup) {
        this.c = viewGroup;
    }

    public final boolean a(float f3, float f10, boolean z10) {
        ViewParent viewParentF;
        if (!this.d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return w0.a(viewParentF, this.c, f3, f10, z10);
        } catch (AbstractMethodError e3) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedFling", e3);
            return false;
        }
    }

    public final boolean b(float f3, float f10) {
        ViewParent viewParentF;
        if (!this.d || (viewParentF = f(0)) == null) {
            return false;
        }
        try {
            return w0.b(viewParentF, this.c, f3, f10);
        } catch (AbstractMethodError e3) {
            Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreFling", e3);
            return false;
        }
    }

    public final boolean c(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        ViewParent viewParentF;
        int i12;
        int i13;
        int[] iArr3;
        if (!this.d || (viewParentF = f(i11)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0) {
            if (iArr2 == null) {
                return false;
            }
            iArr2[0] = 0;
            iArr2[1] = 0;
            return false;
        }
        ViewGroup viewGroup = this.c;
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            int i14 = iArr2[0];
            i13 = iArr2[1];
            i12 = i14;
        } else {
            i12 = 0;
            i13 = 0;
        }
        if (iArr == null) {
            if (this.f1407e == null) {
                this.f1407e = new int[2];
            }
            iArr3 = this.f1407e;
        } else {
            iArr3 = iArr;
        }
        iArr3[0] = 0;
        iArr3[1] = 0;
        if (viewParentF instanceof t) {
            ((t) viewParentF).c(viewGroup, i9, i10, iArr3, i11);
        } else if (i11 == 0) {
            try {
                w0.c(viewParentF, viewGroup, i9, i10, iArr3);
            } catch (AbstractMethodError e3) {
                Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedPreScroll", e3);
            }
        }
        if (iArr2 != null) {
            viewGroup.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i12;
            iArr2[1] = iArr2[1] - i13;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    public final void d(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        e(0, i9, 0, i10, iArr, i11, iArr2);
    }

    public final boolean e(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        ViewParent viewParentF;
        int i14;
        int i15;
        int[] iArr3;
        if (!this.d || (viewParentF = f(i13)) == null) {
            return false;
        }
        if (i9 == 0 && i10 == 0 && i11 == 0 && i12 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        ViewGroup viewGroup = this.c;
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            i14 = iArr[0];
            i15 = iArr[1];
        } else {
            i14 = 0;
            i15 = 0;
        }
        if (iArr2 == null) {
            if (this.f1407e == null) {
                this.f1407e = new int[2];
            }
            int[] iArr4 = this.f1407e;
            iArr4[0] = 0;
            iArr4[1] = 0;
            iArr3 = iArr4;
        } else {
            iArr3 = iArr2;
        }
        if (viewParentF instanceof u) {
            ((u) viewParentF).g(viewGroup, i9, i10, i11, i12, i13, iArr3);
        } else {
            iArr3[0] = iArr3[0] + i11;
            iArr3[1] = iArr3[1] + i12;
            if (viewParentF instanceof t) {
                ((t) viewParentF).i(viewGroup, i9, i10, i11, i12, i13);
            } else if (i13 == 0) {
                try {
                    w0.d(viewParentF, viewGroup, i9, i10, i11, i12);
                } catch (AbstractMethodError e3) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onNestedScroll", e3);
                }
            }
        }
        if (iArr != null) {
            viewGroup.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i14;
            iArr[1] = iArr[1] - i15;
        }
        return true;
    }

    public final ViewParent f(int i9) {
        if (i9 == 0) {
            return this.f1405a;
        }
        if (i9 != 1) {
            return null;
        }
        return this.f1406b;
    }

    public final boolean g(int i9) {
        return f(i9) != null;
    }

    public final boolean h(int i9, int i10) {
        boolean zF;
        if (g(i10)) {
            return true;
        }
        if (this.d) {
            ViewGroup viewGroup = this.c;
            View view = viewGroup;
            for (ViewParent parent = viewGroup.getParent(); parent != null; parent = parent.getParent()) {
                boolean z10 = parent instanceof t;
                if (z10) {
                    zF = ((t) parent).j(view, viewGroup, i9, i10);
                } else if (i10 == 0) {
                    try {
                        zF = w0.f(parent, view, viewGroup, i9);
                    } catch (AbstractMethodError e3) {
                        Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onStartNestedScroll", e3);
                        zF = false;
                    }
                } else {
                    zF = false;
                }
                if (zF) {
                    if (i10 == 0) {
                        this.f1405a = parent;
                    } else if (i10 == 1) {
                        this.f1406b = parent;
                    }
                    if (z10) {
                        ((t) parent).a(view, viewGroup, i9, i10);
                    } else if (i10 == 0) {
                        try {
                            w0.e(parent, view, viewGroup, i9);
                        } catch (AbstractMethodError e10) {
                            Log.e("ViewParentCompat", "ViewParent " + parent + " does not implement interface method onNestedScrollAccepted", e10);
                        }
                    }
                    return true;
                }
                if (parent instanceof View) {
                    view = (View) parent;
                }
            }
        }
        return false;
    }

    public final void i(int i9) {
        ViewParent viewParentF = f(i9);
        if (viewParentF != null) {
            boolean z10 = viewParentF instanceof t;
            ViewGroup viewGroup = this.c;
            if (z10) {
                ((t) viewParentF).b(viewGroup, i9);
            } else if (i9 == 0) {
                try {
                    w0.g(viewParentF, viewGroup);
                } catch (AbstractMethodError e3) {
                    Log.e("ViewParentCompat", "ViewParent " + viewParentF + " does not implement interface method onStopNestedScroll", e3);
                }
            }
            if (i9 == 0) {
                this.f1405a = null;
            } else {
                if (i9 != 1) {
                    return;
                }
                this.f1406b = null;
            }
        }
    }
}
