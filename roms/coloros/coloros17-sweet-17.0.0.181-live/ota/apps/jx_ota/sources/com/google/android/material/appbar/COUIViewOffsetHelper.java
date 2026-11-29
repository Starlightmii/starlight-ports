package com.google.android.material.appbar;

import android.util.Log;
import android.view.View;
import androidx.core.view.t0;
import g1.i;
import g1.j;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
class COUIViewOffsetHelper {
    private static final boolean DEBUG;
    private static final float DEFAULT_SPRING_BOUNCE = 0.0f;
    private static final float DEFAULT_SPRING_RESPONSE = 0.25f;
    private static final String TAG = "COUIViewOffsetHelper";
    private OnAnimateUpdateListener mAnimateUpdateListener;
    private List<OnOffsetChangedListener> mOffsetChangedListeners;
    private i mScrollSpringAnimation;
    private androidx.dynamicanimation.animation.h mScrollValueHolder;
    private final View view;
    private boolean verticalOffsetEnabled = true;
    private boolean horizontalOffsetEnabled = true;
    private int offsetTop = 0;
    private int offsetLeft = 0;
    private int layoutTop = 0;
    private int layoutLeft = 0;
    private int mAnimateOffsetTop = 0;

    public interface OnAnimateUpdateListener {
        void onAnimateUpdate(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9);
    }

    public interface OnOffsetChangedListener {
        void onOffsetAnimating(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9, float f3, float f10);

        void onOffsetChanged(COUIViewOffsetHelper cOUIViewOffsetHelper, int i9, boolean z10);
    }

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
    }

    public COUIViewOffsetHelper(View view) {
        this.view = view;
    }

    private void dispatchOffsetAnimating(int i9, float f3, float f10) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            OnOffsetChangedListener onOffsetChangedListener = this.mOffsetChangedListeners.get(i10);
            if (onOffsetChangedListener != null) {
                onOffsetChangedListener.onOffsetAnimating(this, i9, f3, f10);
            }
        }
    }

    private void dispatchOffsetChanged(int i9, boolean z10) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            OnOffsetChangedListener onOffsetChangedListener = this.mOffsetChangedListeners.get(i10);
            if (onOffsetChangedListener != null) {
                onOffsetChangedListener.onOffsetChanged(this, i9, z10);
            }
        }
    }

    private void ensureSpringAnimation() {
        if (this.mScrollSpringAnimation != null) {
            return;
        }
        if (this.mScrollValueHolder == null) {
            this.mScrollValueHolder = new androidx.dynamicanimation.animation.h();
        }
        j jVar = new j();
        jVar.b(DEFAULT_SPRING_RESPONSE);
        jVar.a(DEFAULT_SPRING_BOUNCE);
        i iVar = new i(this.mScrollValueHolder);
        this.mScrollSpringAnimation = iVar;
        iVar.x = jVar;
        iVar.a(new g(this, 0));
        this.mScrollSpringAnimation.b(new g1.g() { // from class: com.google.android.material.appbar.h
            @Override // g1.g
            public final void a(g1.h hVar, float f3, float f10) {
                this.f5295a.lambda$ensureSpringAnimation$1(hVar, f3, f10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$0(g1.h hVar, boolean z10, float f3, float f10) {
        if (z10) {
            return;
        }
        applyOffsets(this.offsetTop);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureSpringAnimation$1(g1.h hVar, float f3, float f10) {
        int iRound = Math.round(f3);
        if (DEBUG) {
            StringBuilder sbR = androidx.view.e.r(iRound, "spring frameOffset: ", ", SimpleName: ");
            sbR.append(this.view.getClass().getSimpleName());
            e2.a.a(TAG, sbR.toString());
        }
        applyOffsets(iRound);
        OnAnimateUpdateListener onAnimateUpdateListener = this.mAnimateUpdateListener;
        if (onAnimateUpdateListener != null) {
            onAnimateUpdateListener.onAnimateUpdate(this, iRound);
        }
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        if (this.mOffsetChangedListeners == null) {
            this.mOffsetChangedListeners = new ArrayList();
        }
        if (onOffsetChangedListener == null || this.mOffsetChangedListeners.contains(onOffsetChangedListener)) {
            return;
        }
        this.mOffsetChangedListeners.add(onOffsetChangedListener);
    }

    public boolean animateTopAndBottomOffset(int i9, float f3, float f10, boolean z10) {
        if (DEBUG) {
            e2.a.a(TAG, "animateTopAndBottomOffset: offset=" + i9 + ", bounce=" + f3 + ", response=" + f10 + ", dispatchAnimating=" + z10 + ", verticalOffsetEnabled=" + this.verticalOffsetEnabled + ", offsetTop=" + this.offsetTop + ", animateOffsetTop=" + this.mAnimateOffsetTop + ", SimpleName: " + this.view.getClass().getSimpleName());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i9) {
            return false;
        }
        ensureSpringAnimation();
        this.mScrollSpringAnimation.j(this.mAnimateOffsetTop);
        j jVar = this.mScrollSpringAnimation.x;
        jVar.a(f3);
        jVar.b(f10);
        this.mScrollSpringAnimation.k(i9);
        this.offsetTop = i9;
        if (z10) {
            dispatchOffsetAnimating(i9, f3, f10);
            return true;
        }
        dispatchOffsetChanged(i9, false);
        return true;
    }

    public void applyOffsets() {
        applyOffsets(this.offsetTop);
    }

    public void cancelAnimateOffset() {
        if (DEBUG) {
            e2.a.a(TAG, "cancelAnimateOffset");
        }
        i iVar = this.mScrollSpringAnimation;
        if (iVar == null || !iVar.f9042i) {
            return;
        }
        iVar.c();
    }

    public int getAnimateTopAndBottomOffset() {
        return this.mAnimateOffsetTop;
    }

    public int getLayoutLeft() {
        return this.layoutLeft;
    }

    public int getLayoutTop() {
        return this.layoutTop;
    }

    public int getLeftAndRightOffset() {
        return this.offsetLeft;
    }

    public int getTopAndBottomOffset() {
        return this.offsetTop;
    }

    public boolean isAnimatingOffset() {
        i iVar = this.mScrollSpringAnimation;
        return iVar != null && iVar.f9042i;
    }

    public boolean isHorizontalOffsetEnabled() {
        return this.horizontalOffsetEnabled;
    }

    public boolean isVerticalOffsetEnabled() {
        return this.verticalOffsetEnabled;
    }

    public boolean layoutRequestTopAndBottomOffset(int i9) {
        if (DEBUG) {
            StringBuilder sbR = androidx.view.e.r(i9, "layoutRequestTopAndBottomOffset offset  : ", ", SimpleName: ");
            sbR.append(this.view.getClass().getSimpleName());
            e2.a.a(TAG, sbR.toString());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i9) {
            dispatchOffsetChanged(i9, true);
            return false;
        }
        this.offsetTop = i9;
        applyOffsets();
        dispatchOffsetChanged(i9, true);
        return true;
    }

    public final void onUpdateViewLayout(View view, int i9) {
        int height = view.getHeight() + i9;
        if (height != this.layoutTop) {
            this.layoutTop = height;
        }
        if (DEBUG) {
            e2.a.a(TAG, "onUpdateViewLayout dependencyHeader.getHeight(): " + view.getHeight() + " headerLayoutTop: " + i9 + " layoutTop: " + height + " layoutLeft: " + this.layoutLeft + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }

    public final void onViewLayout(COUIAppBarLayout cOUIAppBarLayout, int i9) {
        this.layoutTop = cOUIAppBarLayout.getHeight() + i9;
        if (DEBUG) {
            e2.a.a(TAG, "onViewLayout dependencyHeader.getHeight(): " + cOUIAppBarLayout.getHeight() + " headerLayoutTop: " + i9 + " getTop: " + this.view.getTop() + " SimpleName = " + this.view.getClass().getSimpleName());
        }
        this.layoutLeft = this.view.getLeft();
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        List<OnOffsetChangedListener> list = this.mOffsetChangedListeners;
        if (list == null || onOffsetChangedListener == null) {
            return;
        }
        list.remove(onOffsetChangedListener);
    }

    public void setHorizontalOffsetEnabled(boolean z10) {
        this.horizontalOffsetEnabled = z10;
    }

    public boolean setLeftAndRightOffset(int i9) {
        if (!this.horizontalOffsetEnabled || this.offsetLeft == i9) {
            return false;
        }
        this.offsetLeft = i9;
        applyOffsets();
        return true;
    }

    public void setOffsetTopValue(int i9) {
        if (DEBUG) {
            StringBuilder sbR = androidx.view.e.r(i9, "setOffsetTopValue offsetTop : ", " animateOffsetTop : ");
            sbR.append(this.mAnimateOffsetTop);
            e2.a.a(TAG, sbR.toString());
        }
        this.offsetTop = i9;
    }

    public void setOnAnimateUpdateListener(OnAnimateUpdateListener onAnimateUpdateListener) {
        this.mAnimateUpdateListener = onAnimateUpdateListener;
    }

    @Deprecated
    public void setOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        if (this.mOffsetChangedListeners == null) {
            this.mOffsetChangedListeners = new ArrayList();
        }
        if (onOffsetChangedListener == null || this.mOffsetChangedListeners.contains(onOffsetChangedListener)) {
            return;
        }
        this.mOffsetChangedListeners.add(onOffsetChangedListener);
    }

    public boolean setTopAndBottomOffset(int i9) {
        if (DEBUG) {
            StringBuilder sbR = androidx.view.e.r(i9, "setTopAndBottomOffset offset  : ", ", SimpleName: ");
            sbR.append(this.view.getClass().getSimpleName());
            e2.a.a(TAG, sbR.toString());
        }
        if (!this.verticalOffsetEnabled || this.offsetTop == i9) {
            return false;
        }
        this.offsetTop = i9;
        applyOffsets();
        dispatchOffsetChanged(i9, false);
        return true;
    }

    public void setTopAndBottomOffsetDirectly() {
        if (DEBUG) {
            e2.a.a(TAG, "setTopAndBottomOffsetDirectly offsetTop : " + this.offsetTop + " animateOffsetTop : " + this.mAnimateOffsetTop);
        }
        applyOffsets();
        dispatchOffsetChanged(this.offsetTop, false);
    }

    public void setVerticalOffsetEnabled(boolean z10) {
        this.verticalOffsetEnabled = z10;
    }

    public void applyOffsets(int i9) {
        boolean z10 = DEBUG;
        if (z10) {
            StringBuilder sb2 = new StringBuilder("before applyOffsets layoutTop: ");
            androidx.view.e.A(sb2, this.layoutTop, " frameOffsetTop: ", i9, " getBottom: ");
            sb2.append(this.view.getBottom());
            sb2.append(" getTop: ");
            sb2.append(this.view.getTop());
            sb2.append(" SimpleName = ");
            sb2.append(this.view.getClass().getSimpleName());
            e2.a.a(TAG, sb2.toString());
        }
        View view = this.view;
        int top = i9 - (view.getTop() - this.layoutTop);
        WeakHashMap weakHashMap = t0.f1408a;
        view.offsetTopAndBottom(top);
        View view2 = this.view;
        view2.offsetLeftAndRight(this.offsetLeft - (view2.getLeft() - this.layoutLeft));
        this.mAnimateOffsetTop = i9;
        if (z10) {
            e2.a.a(TAG, "after applyOffsets getBottom: " + this.view.getBottom() + " getTop: " + this.view.getTop() + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }

    public void onViewLayout() {
        this.layoutTop = this.view.getTop();
        this.layoutLeft = this.view.getLeft();
        if (DEBUG) {
            e2.a.a(TAG, "onViewLayout layoutTop: " + this.layoutTop + " SimpleName = " + this.view.getClass().getSimpleName());
        }
    }
}
