package com.google.android.material.bottomsheet;

import android.view.View;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class c extends o0.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f4287a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f4288b;

    public c(BottomSheetBehavior bottomSheetBehavior) {
        this.f4288b = bottomSheetBehavior;
    }

    @Override // o0.d
    public final int clampViewPositionHorizontal(View view, int i7, int i10) {
        return view.getLeft();
    }

    @Override // o0.d
    public final int clampViewPositionVertical(View view, int i7, int i10) {
        BottomSheetBehavior bottomSheetBehavior = this.f4288b;
        return t2.d.f(i7, bottomSheetBehavior.getExpandedOffset(), bottomSheetBehavior.hideable ? bottomSheetBehavior.parentHeight : bottomSheetBehavior.collapsedOffset);
    }

    @Override // o0.d
    public final int getViewVerticalDragRange(View view) {
        BottomSheetBehavior bottomSheetBehavior = this.f4288b;
        return bottomSheetBehavior.hideable ? bottomSheetBehavior.parentHeight : bottomSheetBehavior.collapsedOffset;
    }

    @Override // o0.d
    public final void onViewDragStateChanged(int i7) {
        if (i7 == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.f4288b;
            if (bottomSheetBehavior.draggable) {
                bottomSheetBehavior.setStateInternal(1);
            }
        }
    }

    @Override // o0.d
    public final void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
        this.f4288b.dispatchOnSlide(i10);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:6:0x0010  */
    @Override // o0.d
    public final void onViewReleased(View view, float f2, float f10) {
        int i7 = 6;
        BottomSheetBehavior bottomSheetBehavior = this.f4288b;
        if (f10 < 0.0f) {
            if (bottomSheetBehavior.fitToContents) {
                i7 = 3;
            } else {
                int top = view.getTop();
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f4287a;
                if (bottomSheetBehavior.shouldSkipHalfExpandedStateWhenDragging()) {
                    if (!bottomSheetBehavior.shouldExpandOnUpwardDrag(jCurrentTimeMillis, (top * 100.0f) / bottomSheetBehavior.parentHeight)) {
                        i7 = 4;
                    }
                } else if (top <= bottomSheetBehavior.halfExpandedOffset) {
                }
                i7 = 3;
            }
        } else if (bottomSheetBehavior.hideable && bottomSheetBehavior.shouldHide(view, f10)) {
            if (Math.abs(f2) >= Math.abs(f10) || f10 <= 500.0f) {
                if (view.getTop() > (bottomSheetBehavior.getExpandedOffset() + bottomSheetBehavior.parentHeight) / 2) {
                    i7 = 5;
                } else if (bottomSheetBehavior.fitToContents || Math.abs(view.getTop() - bottomSheetBehavior.getExpandedOffset()) < Math.abs(view.getTop() - bottomSheetBehavior.halfExpandedOffset)) {
                    i7 = 3;
                }
            } else {
                i7 = 5;
            }
        } else if (f10 == 0.0f || Math.abs(f2) > Math.abs(f10)) {
            int top2 = view.getTop();
            if (!bottomSheetBehavior.fitToContents) {
                int i10 = bottomSheetBehavior.halfExpandedOffset;
                if (top2 < i10) {
                    if (top2 < Math.abs(top2 - bottomSheetBehavior.collapsedOffset)) {
                        i7 = 3;
                    } else if (bottomSheetBehavior.shouldSkipHalfExpandedStateWhenDragging()) {
                        i7 = 4;
                    }
                } else if (Math.abs(top2 - i10) >= Math.abs(top2 - bottomSheetBehavior.collapsedOffset) || bottomSheetBehavior.shouldSkipHalfExpandedStateWhenDragging()) {
                    i7 = 4;
                }
            } else if (Math.abs(top2 - bottomSheetBehavior.fitToContentsOffset) < Math.abs(top2 - bottomSheetBehavior.collapsedOffset)) {
                i7 = 3;
            } else {
                i7 = 4;
            }
        } else if (bottomSheetBehavior.fitToContents) {
            i7 = 4;
        } else {
            int top3 = view.getTop();
            if (Math.abs(top3 - bottomSheetBehavior.halfExpandedOffset) >= Math.abs(top3 - bottomSheetBehavior.collapsedOffset) || bottomSheetBehavior.shouldSkipHalfExpandedStateWhenDragging()) {
                i7 = 4;
            }
        }
        bottomSheetBehavior.c(view, i7, bottomSheetBehavior.shouldSkipSmoothAnimation());
    }

    @Override // o0.d
    public final boolean tryCaptureView(View view, int i7) {
        BottomSheetBehavior bottomSheetBehavior = this.f4288b;
        int i10 = bottomSheetBehavior.state;
        if (i10 == 1 || bottomSheetBehavior.touchingScrollingChild) {
            return false;
        }
        if (i10 == 3 && bottomSheetBehavior.activePointerId == i7) {
            WeakReference<View> weakReference = bottomSheetBehavior.nestedScrollingChildRef;
            View view2 = weakReference != null ? weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        this.f4287a = System.currentTimeMillis();
        Reference reference = bottomSheetBehavior.viewRef;
        return reference != null && reference.get() == view;
    }
}
