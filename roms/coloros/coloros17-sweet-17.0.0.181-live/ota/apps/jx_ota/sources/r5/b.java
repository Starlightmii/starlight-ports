package r5;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import hg.c;
import java.lang.ref.WeakReference;
import o9.e;

/* JADX INFO: loaded from: classes.dex */
public final class b extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f12768a;

    public b(BottomSheetBehavior bottomSheetBehavior) {
        this.f12768a = bottomSheetBehavior;
    }

    @Override // hg.c
    public final void M(int i9) {
        if (i9 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f12768a;
            if (bottomSheetBehavior.I) {
                bottomSheetBehavior.j(1);
            }
        }
    }

    @Override // hg.c
    public final void N(View view, int i9, int i10) {
        this.f12768a.c(i10);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:6:0x000d  */
    @Override // hg.c
    public final void O(View view, float f3, float f10) {
        int i9 = 6;
        BottomSheetBehavior bottomSheetBehavior = this.f12768a;
        if (f10 < 0.0f) {
            if (bottomSheetBehavior.f5361b) {
                i9 = 3;
            } else {
                int top = view.getTop();
                System.currentTimeMillis();
                bottomSheetBehavior.getClass();
                if (top <= bottomSheetBehavior.C) {
                    i9 = 3;
                }
            }
        } else if (bottomSheetBehavior.G && bottomSheetBehavior.k(view, f10)) {
            if (Math.abs(f3) >= Math.abs(f10) || f10 <= 500.0f) {
                if (view.getTop() > (bottomSheetBehavior.f() + bottomSheetBehavior.Q) / 2) {
                    i9 = 5;
                } else if (bottomSheetBehavior.f5361b || Math.abs(view.getTop() - bottomSheetBehavior.f()) < Math.abs(view.getTop() - bottomSheetBehavior.C)) {
                    i9 = 3;
                }
            } else {
                i9 = 5;
            }
        } else if (f10 == 0.0f || Math.abs(f3) > Math.abs(f10)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.f5361b) {
                int i10 = bottomSheetBehavior.C;
                if (top2 < i10) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.E)) {
                        i9 = 3;
                    } else {
                        bottomSheetBehavior.getClass();
                    }
                } else if (Math.abs(top2 - i10) < Math.abs(top2 - bottomSheetBehavior.E)) {
                    bottomSheetBehavior.getClass();
                } else {
                    i9 = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.B) < Math.abs(top2 - bottomSheetBehavior.E)) {
                i9 = 3;
            } else {
                i9 = 4;
            }
        } else if (bottomSheetBehavior.f5361b) {
            i9 = 4;
        } else {
            int top3 = view.getTop();
            if (Math.abs(top3 - bottomSheetBehavior.C) < Math.abs(top3 - bottomSheetBehavior.E)) {
                bottomSheetBehavior.getClass();
            } else {
                i9 = 4;
            }
        }
        bottomSheetBehavior.getClass();
        bottomSheetBehavior.l(view, i9, true);
    }

    @Override // hg.c
    public final boolean V(View view, int i9) {
        BottomSheetBehavior bottomSheetBehavior = this.f12768a;
        int i10 = bottomSheetBehavior.J;
        if (i10 == 1 || bottomSheetBehavior.X) {
            return false;
        }
        if (i10 == 3 && bottomSheetBehavior.V == i9) {
            WeakReference weakReference = bottomSheetBehavior.S;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        System.currentTimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.R;
        return weakReference2 != null && weakReference2.get() == view;
    }

    @Override // hg.c
    public final int e(View view, int i9) {
        return view.getLeft();
    }

    @Override // hg.c
    public final int f(View view, int i9) {
        BottomSheetBehavior bottomSheetBehavior = this.f12768a;
        return e.i(i9, bottomSheetBehavior.f(), bottomSheetBehavior.G ? bottomSheetBehavior.Q : bottomSheetBehavior.E);
    }

    @Override // hg.c
    public final int y() {
        BottomSheetBehavior bottomSheetBehavior = this.f12768a;
        return bottomSheetBehavior.G ? bottomSheetBehavior.Q : bottomSheetBehavior.E;
    }
}
