package e6;

import a8.k;
import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import i0.o0;
import java.util.WeakHashMap;
import o0.d;

/* JADX INFO: loaded from: classes.dex */
public final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f5593b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ SwipeDismissBehavior f5594c;

    public a(SwipeDismissBehavior swipeDismissBehavior) {
        this.f5594c = swipeDismissBehavior;
    }

    @Override // o0.d
    public final int clampViewPositionHorizontal(View view, int i7, int i10) {
        int width;
        int width2;
        int width3;
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = view.getLayoutDirection() == 1;
        int i11 = this.f5594c.f4234c;
        if (i11 == 0) {
            if (z10) {
                width = this.f5592a - view.getWidth();
                width2 = this.f5592a;
            } else {
                width = this.f5592a;
                width3 = view.getWidth();
                width2 = width3 + width;
            }
        } else if (i11 != 1) {
            width = this.f5592a - view.getWidth();
            width2 = this.f5592a + view.getWidth();
        } else if (z10) {
            width = this.f5592a;
            width3 = view.getWidth();
            width2 = width3 + width;
        } else {
            width = this.f5592a - view.getWidth();
            width2 = this.f5592a;
        }
        return Math.min(Math.max(width, i7), width2);
    }

    @Override // o0.d
    public final int clampViewPositionVertical(View view, int i7, int i10) {
        return view.getTop();
    }

    @Override // o0.d
    public final int getViewHorizontalDragRange(View view) {
        return view.getWidth();
    }

    @Override // o0.d
    public final void onViewCaptured(View view, int i7) {
        this.f5593b = i7;
        this.f5592a = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    @Override // o0.d
    public final void onViewDragStateChanged(int i7) {
    }

    @Override // o0.d
    public final void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
        float f2 = this.f5592a;
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f5594c;
        float f10 = (width * swipeDismissBehavior.d) + f2;
        float width2 = (view.getWidth() * swipeDismissBehavior.f4235e) + this.f5592a;
        float f11 = i7;
        if (f11 <= f10) {
            view.setAlpha(1.0f);
        } else if (f11 >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((f11 - f10) / (width2 - f10))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x005e  */
    @Override // o0.d
    public final void onViewReleased(View view, float f2, float f10) {
        int left;
        int i7;
        int i10;
        this.f5593b = -1;
        int width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.f5594c;
        boolean z10 = true;
        if (f2 != 0.0f) {
            WeakHashMap weakHashMap = o0.f6329a;
            boolean z11 = view.getLayoutDirection() == 1;
            int i11 = swipeDismissBehavior.f4234c;
            if (i11 != 2 && (i11 != 0 ? i11 != 1 || (!z11 ? f2 < 0.0f : f2 > 0.0f) : !z11 ? f2 > 0.0f : f2 < 0.0f)) {
                i10 = this.f5592a;
                z10 = false;
            } else {
                left = view.getLeft();
                i7 = this.f5592a;
                if (left < i7) {
                    i10 = i7 - width;
                } else {
                    i10 = i7 + width;
                }
            }
        } else {
            if (Math.abs(view.getLeft() - this.f5592a) >= Math.round(view.getWidth() * 0.5f)) {
                left = view.getLeft();
                i7 = this.f5592a;
                if (left < i7) {
                    i10 = i7 - width;
                } else {
                    i10 = i7 + width;
                }
            } else {
                i10 = this.f5592a;
                z10 = false;
            }
        }
        if (swipeDismissBehavior.f4232a.s(i10, view.getTop())) {
            k kVar = new k(swipeDismissBehavior, view, z10);
            WeakHashMap weakHashMap2 = o0.f6329a;
            view.postOnAnimation(kVar);
        }
    }

    @Override // o0.d
    public final boolean tryCaptureView(View view, int i7) {
        int i10 = this.f5593b;
        return (i10 == -1 || i10 == i7) && this.f5594c.a(view);
    }
}
