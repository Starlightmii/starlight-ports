package androidx.slidingpanelayout.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class g extends o0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SlidingPaneLayout f2142a;

    public g(SlidingPaneLayout slidingPaneLayout) {
        this.f2142a = slidingPaneLayout;
    }

    public final boolean a() {
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        if (slidingPaneLayout.j || slidingPaneLayout.getLockMode() == 3) {
            return false;
        }
        if (slidingPaneLayout.c() && slidingPaneLayout.getLockMode() == 1) {
            return false;
        }
        return slidingPaneLayout.c() || slidingPaneLayout.getLockMode() != 2;
    }

    @Override // o0.d
    public final int clampViewPositionHorizontal(View view, int i7, int i10) {
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        h hVar = (h) slidingPaneLayout.f2110f.getLayoutParams();
        if (!slidingPaneLayout.b()) {
            int paddingLeft = slidingPaneLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) hVar).leftMargin;
            return Math.min(Math.max(i7, paddingLeft), slidingPaneLayout.f2113i + paddingLeft);
        }
        int width = slidingPaneLayout.getWidth() - (slidingPaneLayout.f2110f.getWidth() + (slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) hVar).rightMargin));
        return Math.max(Math.min(i7, width), width - slidingPaneLayout.f2113i);
    }

    @Override // o0.d
    public final int clampViewPositionVertical(View view, int i7, int i10) {
        return view.getTop();
    }

    @Override // o0.d
    public final int getViewHorizontalDragRange(View view) {
        return this.f2142a.f2113i;
    }

    @Override // o0.d
    public final void onEdgeDragStarted(int i7, int i10) {
        if (a()) {
            SlidingPaneLayout slidingPaneLayout = this.f2142a;
            slidingPaneLayout.f2118o.c(slidingPaneLayout.f2110f, i10);
        }
    }

    @Override // o0.d
    public final void onEdgeTouched(int i7, int i10) {
        if (a()) {
            SlidingPaneLayout slidingPaneLayout = this.f2142a;
            slidingPaneLayout.f2118o.c(slidingPaneLayout.f2110f, i10);
        }
    }

    @Override // o0.d
    public final void onViewCaptured(View view, int i7) {
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        int childCount = slidingPaneLayout.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = slidingPaneLayout.getChildAt(i10);
            if (childAt.getVisibility() == 4) {
                childAt.setVisibility(0);
            }
        }
    }

    @Override // o0.d
    public final void onViewDragStateChanged(int i7) {
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        if (slidingPaneLayout.f2118o.f7453a == 0) {
            float f2 = slidingPaneLayout.f2111g;
            CopyOnWriteArrayList copyOnWriteArrayList = slidingPaneLayout.f2117n;
            if (f2 != 1.0f) {
                Iterator it = copyOnWriteArrayList.iterator();
                if (it.hasNext()) {
                    throw okio.a.e(it);
                }
                slidingPaneLayout.sendAccessibilityEvent(32);
                slidingPaneLayout.f2119p = true;
                return;
            }
            slidingPaneLayout.f(slidingPaneLayout.f2110f);
            Iterator it2 = copyOnWriteArrayList.iterator();
            if (it2.hasNext()) {
                throw okio.a.e(it2);
            }
            slidingPaneLayout.sendAccessibilityEvent(32);
            slidingPaneLayout.f2119p = false;
        }
    }

    @Override // o0.d
    public final void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        if (slidingPaneLayout.f2110f == null) {
            slidingPaneLayout.f2111g = 0.0f;
        } else {
            boolean zB = slidingPaneLayout.b();
            h hVar = (h) slidingPaneLayout.f2110f.getLayoutParams();
            int width = slidingPaneLayout.f2110f.getWidth();
            if (zB) {
                i7 = (slidingPaneLayout.getWidth() - i7) - width;
            }
            float paddingRight = (i7 - ((zB ? slidingPaneLayout.getPaddingRight() : slidingPaneLayout.getPaddingLeft()) + (zB ? ((ViewGroup.MarginLayoutParams) hVar).rightMargin : ((ViewGroup.MarginLayoutParams) hVar).leftMargin))) / slidingPaneLayout.f2113i;
            slidingPaneLayout.f2111g = paddingRight;
            if (slidingPaneLayout.f2114k != 0) {
                slidingPaneLayout.d(paddingRight);
            }
            Iterator it = slidingPaneLayout.f2117n.iterator();
            if (it.hasNext()) {
                throw okio.a.e(it);
            }
        }
        slidingPaneLayout.invalidate();
    }

    @Override // o0.d
    public final void onViewReleased(View view, float f2, float f10) {
        int paddingLeft;
        h hVar = (h) view.getLayoutParams();
        SlidingPaneLayout slidingPaneLayout = this.f2142a;
        if (slidingPaneLayout.b()) {
            int paddingRight = slidingPaneLayout.getPaddingRight() + ((ViewGroup.MarginLayoutParams) hVar).rightMargin;
            if (f2 < 0.0f || (f2 == 0.0f && slidingPaneLayout.f2111g > 0.5f)) {
                paddingRight += slidingPaneLayout.f2113i;
            }
            paddingLeft = (slidingPaneLayout.getWidth() - paddingRight) - slidingPaneLayout.f2110f.getWidth();
        } else {
            paddingLeft = ((ViewGroup.MarginLayoutParams) hVar).leftMargin + slidingPaneLayout.getPaddingLeft();
            if (f2 > 0.0f || (f2 == 0.0f && slidingPaneLayout.f2111g > 0.5f)) {
                paddingLeft += slidingPaneLayout.f2113i;
            }
        }
        slidingPaneLayout.f2118o.s(paddingLeft, view.getTop());
        slidingPaneLayout.invalidate();
    }

    @Override // o0.d
    public final boolean tryCaptureView(View view, int i7) {
        if (a()) {
            return ((h) view.getLayoutParams()).f2144b;
        }
        return false;
    }
}
