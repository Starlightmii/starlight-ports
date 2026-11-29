package com.google.android.material.appbar;

import a0.j;
import a0.r;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.g0;
import androidx.core.view.h0;
import androidx.core.view.k0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.core.view.w;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.toolbar.AppBarBlurHelper;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$integer;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class COUIAppBarLayout extends LinearLayout implements p.a {
    private static final boolean DEBUG;
    private static final float DEFAULT_BOUNCE = 0.0f;
    private static final float DEFAULT_RESPONSE = 0.0f;
    private static final int DEF_STYLE_RES;
    private static final int INVALID_SCROLL_RANGE = -1;
    static final int PENDING_ACTION_ANIMATE_ENABLED = 4;
    static final int PENDING_ACTION_COLLAPSED = 2;
    static final int PENDING_ACTION_EXPANDED = 1;
    static final int PENDING_ACTION_FORCE = 8;
    static final int PENDING_ACTION_NONE = 0;
    public static final int SCROLL_SOURCE_DRAG_HEADER = 1;
    public static final int SCROLL_SOURCE_NESTED_LIST = 0;
    private static final String TAG = "COUIAppBarLayout";
    private Behavior behavior;
    private int currentOffset;
    private int downPreScrollRange;
    private int downScrollRange;
    private ValueAnimator elevationOverlayAnimator;
    private boolean haveChildWithInterpolator;
    private n1 lastInsets;
    private boolean liftOnScroll;
    private final List<LiftOnScrollListener> liftOnScrollListeners;
    private WeakReference<View> liftOnScrollTargetView;
    private int liftOnScrollTargetViewId;
    private boolean liftable;
    private boolean liftableOverride;
    private boolean lifted;
    private List<BaseOnOffsetChangedListener> listeners;
    private View mExpandableContent;
    private boolean mGradientBlurEnabled;
    private boolean mHasExpandableArea;
    private boolean mNormalBlurEnabled;
    private int pendingAction;
    private Drawable statusBarForeground;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    public static class BaseBehavior<T extends COUIAppBarLayout> extends COUIHeaderBehavior<T> {
        private static final int MAX_OFFSET_ANIMATION_DURATION = 600;
        private WeakReference<View> lastNestedScrollingChildRef;
        private int lastStartedType;
        private boolean mNestedScrollInProgress;
        private WeakReference<View> mNestedScrollingTargetRef;
        private int mSpringDispatchDirection;
        private boolean mSpringDispatchListenerInstalled;
        private ValueAnimator offsetAnimator;
        private int offsetDelta;
        private BaseDragCallback onDragCallback;
        private SavedState savedState;

        public static abstract class BaseDragCallback<T extends COUIAppBarLayout> {
            public abstract boolean canDrag(T t4);
        }

        public BaseBehavior() {
            this.mSpringDispatchDirection = 1;
        }

        private void addAccessibilityScrollActions(final CoordinatorLayout coordinatorLayout, final T t4, final View view) {
            if (getTopBottomOffsetForScrollingSibling() != (-t4.getTotalScrollRange()) && view.canScrollVertically(1)) {
                addActionToExpand(coordinatorLayout, t4, a0.c.f21h, false);
            }
            if (getTopBottomOffsetForScrollingSibling() != 0) {
                if (!view.canScrollVertically(-1)) {
                    addActionToExpand(coordinatorLayout, t4, a0.c.f22i, true);
                    return;
                }
                final int i9 = -t4.getDownNestedPreScrollRange();
                if (i9 != 0) {
                    t0.i(coordinatorLayout, a0.c.f22i, new r() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.2
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Type inference fix 'apply assigned field type' failed
                        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
                        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
                        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                         */
                        @Override // a0.r
                        public boolean perform(View view2, j jVar) {
                            BaseBehavior.this.onNestedPreScroll(coordinatorLayout, t4, view, 0, i9, new int[]{0, 0}, 1);
                            return true;
                        }
                    });
                }
            }
        }

        private void addActionToExpand(CoordinatorLayout coordinatorLayout, final T t4, a0.c cVar, final boolean z10) {
            t0.i(coordinatorLayout, cVar, new r() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.3
                @Override // a0.r
                public boolean perform(View view, j jVar) {
                    t4.setExpanded(z10);
                    return true;
                }
            });
        }

        private int calculateSnapOffset(int i9, int i10, int i11) {
            return i9 < (i10 + i11) / 2 ? i10 : i11;
        }

        private boolean canScrollChildren(CoordinatorLayout coordinatorLayout, T t4, View view) {
            return t4.hasScrollableChildren() && coordinatorLayout.getHeight() - view.getHeight() <= t4.getHeight();
        }

        private void cancelOffsetAnimation() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                return;
            }
            this.offsetAnimator.cancel();
        }

        private static boolean checkFlag(int i9, int i10) {
            return (i9 & i10) == i10;
        }

        private void clearNestedScrollInProgress() {
            this.mNestedScrollInProgress = false;
            this.mNestedScrollingTargetRef = null;
        }

        private View findFirstScrollingChild(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = coordinatorLayout.getChildAt(i9);
                if ((childAt instanceof androidx.core.view.r) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View getAppBarChildOnOffset(COUIAppBarLayout cOUIAppBarLayout, int i9) {
            int iAbs = Math.abs(i9);
            int childCount = cOUIAppBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = cOUIAppBarLayout.getChildAt(i10);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int getChildIndexOnOffset(T t4, int i9) {
            int childCount = t4.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t4.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (checkFlag(layoutParams.getScrollFlags(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i11 = -i9;
                if (top <= i11 && bottom >= i11) {
                    return i10;
                }
            }
            return -1;
        }

        private void installSpringDispatchListener(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10) {
            COUIViewOffsetHelper cOUIViewOffsetHelper;
            this.mSpringDispatchDirection = i9 < i10 ? -1 : 1;
            if (this.mSpringDispatchListenerInstalled || (cOUIViewOffsetHelper = this.mViewOffsetHelper) == null) {
                return;
            }
            cOUIViewOffsetHelper.setOnAnimateUpdateListener(new a(this, 0, t4, coordinatorLayout));
            this.mSpringDispatchListenerInstalled = true;
        }

        private int interpolateOffset(T t4, int i9) {
            int iAbs = Math.abs(i9);
            int childCount = t4.getChildCount();
            int topInset = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t4.getChildAt(i10);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Interpolator scrollInterpolator = layoutParams.getScrollInterpolator();
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    if (scrollInterpolator == null) {
                        break;
                    }
                    int scrollFlags = layoutParams.getScrollFlags();
                    if ((scrollFlags & 1) != 0) {
                        topInset = childAt.getHeight() + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                        if ((scrollFlags & 2) != 0) {
                            WeakHashMap weakHashMap = t0.f1408a;
                            topInset -= e0.d(childAt);
                        }
                    }
                    WeakHashMap weakHashMap2 = t0.f1408a;
                    if (e0.b(childAt)) {
                        topInset -= t4.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f3 = topInset;
                    return (childAt.getTop() + Math.round(scrollInterpolator.getInterpolation((iAbs - childAt.getTop()) / f3) * f3)) * Integer.signum(i9);
                }
            }
            return i9;
        }

        private boolean isNestedScrollInProgress() {
            if (!this.mNestedScrollInProgress) {
                return false;
            }
            WeakReference<View> weakReference = this.mNestedScrollingTargetRef;
            View view = weakReference != null ? weakReference.get() : null;
            if (view != null && view.isAttachedToWindow()) {
                return true;
            }
            clearNestedScrollInProgress();
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$installSpringDispatchListener$0(COUIAppBarLayout cOUIAppBarLayout, CoordinatorLayout coordinatorLayout, COUIViewOffsetHelper cOUIViewOffsetHelper, int i9) {
            if (COUIAppBarLayout.DEBUG) {
                e2.a.a(COUIAppBarLayout.TAG, "mSpringDispatchListenerInstalled currentOffset: " + i9);
            }
            for (int i10 = 0; i10 < cOUIAppBarLayout.getChildCount(); i10++) {
                LayoutParams layoutParams = (LayoutParams) cOUIAppBarLayout.getChildAt(i10).getLayoutParams();
                ChildScrollEffect scrollEffect = layoutParams.getScrollEffect();
                if (scrollEffect != null && (layoutParams.getScrollFlags() & 1) != 0) {
                    scrollEffect.onOffsetChanged(cOUIAppBarLayout, cOUIAppBarLayout.getChildAt(i10), i9);
                }
            }
            cOUIAppBarLayout.onOffsetChanged(i9);
            updateAppBarLayoutDrawableState(coordinatorLayout, cOUIAppBarLayout, i9, this.mSpringDispatchDirection, false);
        }

        private View resolveScrollingView(T t4) {
            RecyclerView recyclerView;
            View view;
            WeakReference<View> weakReference = this.lastNestedScrollingChildRef;
            if (weakReference != null && (view = weakReference.get()) != null) {
                return view;
            }
            if ((t4 instanceof COUIDividerAppBarLayout) && (recyclerView = ((COUIDividerAppBarLayout) t4).mTargetView) != null) {
                return recyclerView;
            }
            ViewParent parent = t4.getParent();
            if (!(parent instanceof ViewGroup)) {
                return null;
            }
            ViewGroup viewGroup = (ViewGroup) parent;
            if (viewGroup instanceof CoordinatorLayout) {
                return findFirstScrollingChild((CoordinatorLayout) viewGroup);
            }
            return null;
        }

        private void setNestedScrollInProgress(View view) {
            this.mNestedScrollInProgress = true;
            this.mNestedScrollingTargetRef = new WeakReference<>(view);
        }

        private boolean shouldJumpElevationState(CoordinatorLayout coordinatorLayout, T t4) {
            ArrayList arrayListP = coordinatorLayout.p(t4);
            int size = arrayListP.size();
            for (int i9 = 0; i9 < size; i9++) {
                p.b bVar = ((p.e) ((View) arrayListP.get(i9)).getLayoutParams()).f12474a;
                if (bVar instanceof ScrollingViewBehavior) {
                    return ((ScrollingViewBehavior) bVar).getOverlayTop() != 0;
                }
            }
            return false;
        }

        private void updateAccessibilityActions(CoordinatorLayout coordinatorLayout, T t4) {
            t0.g(coordinatorLayout, a0.c.f21h.a());
            t0.h(coordinatorLayout, a0.c.f22i.a());
            t0.e(coordinatorLayout, 0);
            View viewFindFirstScrollingChild = findFirstScrollingChild(coordinatorLayout);
            if (viewFindFirstScrollingChild == null || t4.getTotalScrollRange() == 0 || !(((p.e) viewFindFirstScrollingChild.getLayoutParams()).f12474a instanceof ScrollingViewBehavior)) {
                return;
            }
            addAccessibilityScrollActions(coordinatorLayout, t4, viewFindFirstScrollingChild);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0030  */
        private void updateAppBarLayoutDrawableState(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10, boolean z10) {
            boolean z11 = true;
            View appBarChildOnOffset = getAppBarChildOnOffset(t4, i9);
            boolean zShouldLift = false;
            if (appBarChildOnOffset != null) {
                int scrollFlags = ((LayoutParams) appBarChildOnOffset.getLayoutParams()).getScrollFlags();
                if ((scrollFlags & 1) != 0) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    int iD = e0.d(appBarChildOnOffset);
                    if (i10 > 0 && (scrollFlags & 12) != 0) {
                        if ((-i9) < (appBarChildOnOffset.getBottom() - iD) - t4.getTopInset()) {
                            z11 = false;
                        }
                        zShouldLift = z11;
                    } else if ((scrollFlags & 2) != 0) {
                        if ((-i9) < (appBarChildOnOffset.getBottom() - iD) - t4.getTopInset()) {
                            z11 = false;
                        }
                        zShouldLift = z11;
                    }
                }
            }
            if (t4.isLiftOnScroll()) {
                zShouldLift = t4.shouldLift(findFirstScrollingChild(coordinatorLayout));
            }
            boolean liftedState = t4.setLiftedState(zShouldLift);
            if (z10 || (liftedState && shouldJumpElevationState(coordinatorLayout, t4))) {
                t4.jumpDrawablesToCurrentState();
            }
        }

        public void animateOffsetTo(CoordinatorLayout coordinatorLayout, T t4, int i9, float f3) {
            int iAbs = Math.abs(getTopBottomOffsetForScrollingSibling() - i9);
            float fAbs = Math.abs(f3);
            animateOffsetWithDuration(coordinatorLayout, t4, i9, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t4.getHeight()) + 1.0f) * 150.0f));
        }

        public void animateOffsetWithDuration(final CoordinatorLayout coordinatorLayout, final T t4, int i9, int i10) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            cancelOffsetAnimation();
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbT = androidx.view.e.t("animateOffsetWithDuration offset: ", i9, " (valueAnimator; duration=", i10, ") currentOffset:");
                sbT.append(topBottomOffsetForScrollingSibling);
                e2.a.a(COUIAppBarLayout.TAG, sbT.toString());
            }
            if (topBottomOffsetForScrollingSibling == i9) {
                return;
            }
            if (this.offsetAnimator == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.offsetAnimator = valueAnimator;
                valueAnimator.setInterpolator(n5.a.f11832e);
                this.offsetAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                        BaseBehavior.this.setHeaderTopBottomOffset(coordinatorLayout, t4, ((Integer) valueAnimator2.getAnimatedValue()).intValue());
                    }
                });
            }
            this.offsetAnimator.setDuration(Math.min(i10, 600));
            this.offsetAnimator.setIntValues(topBottomOffsetForScrollingSibling, i9);
            this.offsetAnimator.start();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getTopBottomOffsetForScrollingSibling() {
            return getTopAndBottomOffset() + this.offsetDelta;
        }

        public boolean isOffsetAnimatorRunning() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            return (valueAnimator != null && valueAnimator.isRunning()) || isAnimatingOffset();
        }

        public boolean isUseSpring() {
            return false;
        }

        @Override // p.b
        public void onDetachedFromLayoutParams() {
            clearNestedScrollInProgress();
            super.onDetachedFromLayoutParams();
        }

        public void restoreScrollState(SavedState savedState, boolean z10) {
            if (this.savedState == null || z10) {
                this.savedState = savedState;
            }
        }

        public SavedState saveScrollState(Parcelable parcelable, T t4) {
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t4.getChildCount();
            for (int i9 = 0; i9 < childCount; i9++) {
                View childAt = t4.getChildAt(i9);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z10 = topAndBottomOffset == 0;
                    savedState.fullyExpanded = z10;
                    savedState.fullyScrolled = !z10 && (-topAndBottomOffset) >= t4.getTotalScrollRange();
                    savedState.firstVisibleChildIndex = i9;
                    WeakHashMap weakHashMap = t0.f1408a;
                    savedState.firstVisibleChildAtMinimumHeight = bottom == t4.getTopInset() + e0.d(childAt);
                    savedState.firstVisibleChildPercentageShown = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public void setDragCallback(BaseDragCallback baseDragCallback) {
            this.onDragCallback = baseDragCallback;
        }

        public final int setHeaderTopBottomOffsetInternal(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10, int i11, boolean z10, float f3, float f10, boolean z11, boolean z12) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbT = androidx.view.e.t("setHeaderTopBottomOffset.start newOffset: ", i9, " curOffset=", topBottomOffsetForScrollingSibling, " minOffset=");
                androidx.view.e.A(sbT, i10, " maxOffset=", i11, " isSpring=");
                sbT.append(z10);
                e2.a.a(COUIAppBarLayout.TAG, sbT.toString());
            }
            int i12 = 0;
            if (i10 == 0 || topBottomOffsetForScrollingSibling < i10 || topBottomOffsetForScrollingSibling > i11) {
                this.offsetDelta = 0;
            } else {
                int i13 = o9.e.i(i9, i10, i11);
                if (topBottomOffsetForScrollingSibling != i13) {
                    int iInterpolateOffset = t4.hasChildWithInterpolator() ? interpolateOffset(t4, i13) : i13;
                    if (z10) {
                        installSpringDispatchListener(coordinatorLayout, t4, i13, topBottomOffsetForScrollingSibling);
                        animateTopAndBottomOffset(iInterpolateOffset, f3, f10, z11);
                        this.offsetDelta = i13 - iInterpolateOffset;
                        i12 = topBottomOffsetForScrollingSibling - i13;
                    } else {
                        boolean zLayoutRequestTopAndBottomOffset = z12 ? layoutRequestTopAndBottomOffset(iInterpolateOffset) : setTopAndBottomOffset(iInterpolateOffset);
                        int i14 = topBottomOffsetForScrollingSibling - i13;
                        this.offsetDelta = i13 - iInterpolateOffset;
                        if (zLayoutRequestTopAndBottomOffset) {
                            while (i12 < t4.getChildCount()) {
                                LayoutParams layoutParams = (LayoutParams) t4.getChildAt(i12).getLayoutParams();
                                ChildScrollEffect scrollEffect = layoutParams.getScrollEffect();
                                if (scrollEffect != null && (layoutParams.getScrollFlags() & 1) != 0) {
                                    scrollEffect.onOffsetChanged(t4, t4.getChildAt(i12), getTopAndBottomOffset());
                                }
                                i12++;
                            }
                        }
                        if (!zLayoutRequestTopAndBottomOffset && t4.hasChildWithInterpolator()) {
                            coordinatorLayout.m(t4);
                        }
                        t4.onOffsetChanged(getTopAndBottomOffset());
                        updateAppBarLayoutDrawableState(coordinatorLayout, t4, i13, i13 < topBottomOffsetForScrollingSibling ? -1 : 1, false);
                        i12 = i14;
                    }
                }
                i9 = i13;
            }
            updateAccessibilityActions(coordinatorLayout, t4);
            if (COUIAppBarLayout.DEBUG) {
                StringBuilder sbR = androidx.view.e.r(i12, "setHeaderTopBottomOffset.end consumed: ", " offsetDelta=");
                sbR.append(this.offsetDelta);
                sbR.append(" newOffset=");
                sbR.append(i9);
                e2.a.a(COUIAppBarLayout.TAG, sbR.toString());
            }
            return i12;
        }

        public void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, T t4) {
            int paddingTop = t4.getPaddingTop() + t4.getTopInset();
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - paddingTop;
            int childIndexOnOffset = getChildIndexOnOffset(t4, topBottomOffsetForScrollingSibling);
            if (childIndexOnOffset >= 0) {
                View childAt = t4.getChildAt(childIndexOnOffset);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int scrollFlags = layoutParams.getScrollFlags();
                if ((scrollFlags & 17) == 17) {
                    int topInset = -childAt.getTop();
                    int iD = -childAt.getBottom();
                    if (childIndexOnOffset == 0) {
                        WeakHashMap weakHashMap = t0.f1408a;
                        if (e0.b(t4) && e0.b(childAt)) {
                            topInset -= t4.getTopInset();
                        }
                    }
                    if (checkFlag(scrollFlags, 2)) {
                        WeakHashMap weakHashMap2 = t0.f1408a;
                        iD += e0.d(childAt);
                    } else if (checkFlag(scrollFlags, 5)) {
                        WeakHashMap weakHashMap3 = t0.f1408a;
                        int iD2 = e0.d(childAt) + iD;
                        if (topBottomOffsetForScrollingSibling < iD2) {
                            topInset = iD2;
                        } else {
                            iD = iD2;
                        }
                    }
                    if (checkFlag(scrollFlags, 32)) {
                        topInset += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        iD -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    animateOffsetTo(coordinatorLayout, t4, o9.e.i(calculateSnapOffset(topBottomOffsetForScrollingSibling, iD, topInset) + paddingTop, -t4.getTotalScrollRange(), 0), 0.0f);
                }
            }
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(T t4) {
            View viewResolveScrollingView;
            BaseDragCallback baseDragCallback = this.onDragCallback;
            if (baseDragCallback != null) {
                return baseDragCallback.canDrag(t4);
            }
            if (isNestedScrollInProgress()) {
                return false;
            }
            if ((!(t4 instanceof COUIDividerAppBarLayout) || ((COUIDividerAppBarLayout) t4).mTargetViewState == 0) && (viewResolveScrollingView = resolveScrollingView(t4)) != null && viewResolveScrollingView.isShown()) {
                return !viewResolveScrollingView.canScrollVertically(-1);
            }
            return false;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getMaxDragOffset(T t4) {
            return -t4.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getScrollRangeForDragFling(T t4) {
            return t4.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int layoutRequestHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t4, int i9) {
            return setHeaderTopBottomOffset(coordinatorLayout, t4, i9, Integer.MIN_VALUE, CborTagType.MAX_VALUE, false, 0.0f, 0.0f, true);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public void onFlingFinished(CoordinatorLayout coordinatorLayout, T t4) {
            snapToChildIfNeeded(coordinatorLayout, t4);
            if (t4.isLiftOnScroll()) {
                t4.setLiftedState(t4.shouldLift(findFirstScrollingChild(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, p.b
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, T t4, int i9) {
            int iRound;
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, t4, i9);
            int pendingAction = t4.getPendingAction();
            SavedState savedState = this.savedState;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i10 = -t4.getUpNestedPreScrollRange();
                        if (z10) {
                            animateOffsetTo(coordinatorLayout, t4, i10, 0.0f);
                        } else {
                            layoutRequestHeaderTopBottomOffset(coordinatorLayout, (COUIAppBarLayout) t4, i10);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            animateOffsetTo(coordinatorLayout, t4, 0, 0.0f);
                        } else {
                            layoutRequestHeaderTopBottomOffset(coordinatorLayout, (COUIAppBarLayout) t4, 0);
                        }
                    }
                }
            } else if (savedState.fullyScrolled) {
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (COUIAppBarLayout) t4, -t4.getTotalScrollRange());
            } else if (savedState.fullyExpanded) {
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (COUIAppBarLayout) t4, 0);
            } else {
                View childAt = t4.getChildAt(savedState.firstVisibleChildIndex);
                int i11 = -childAt.getBottom();
                if (this.savedState.firstVisibleChildAtMinimumHeight) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    iRound = t4.getTopInset() + e0.d(childAt) + i11;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.savedState.firstVisibleChildPercentageShown) + i11;
                }
                layoutRequestHeaderTopBottomOffset(coordinatorLayout, (COUIAppBarLayout) t4, iRound);
            }
            t4.resetPendingAction();
            this.savedState = null;
            layoutRequestTopAndBottomOffset(o9.e.i(getTopAndBottomOffset(), -t4.getTotalScrollRange(), 0));
            updateAppBarLayoutDrawableState(coordinatorLayout, t4, getAnimateTopAndBottomOffset(), 0, true);
            t4.onOffsetChanged(getAnimateTopAndBottomOffset());
            updateAccessibilityActions(coordinatorLayout, t4);
            return zOnLayoutChild;
        }

        @Override // p.b
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10, int i11, int i12) {
            if (((ViewGroup.MarginLayoutParams) ((p.e) t4.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, (View) t4, i9, i10, i11, i12);
            }
            coordinatorLayout.x(t4, i9, i10, View.MeasureSpec.makeMeasureSpec(0, 0), i12);
            return true;
        }

        @Override // p.b
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, T t4, View view, int i9, int i10, int[] iArr, int i11) {
            int i12;
            int downNestedPreScrollRange;
            if (i10 != 0) {
                if (i10 < 0) {
                    i12 = -t4.getTotalScrollRange();
                    downNestedPreScrollRange = t4.getDownNestedPreScrollRange() + i12;
                } else {
                    i12 = -t4.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i13 = i12;
                int i14 = downNestedPreScrollRange;
                if (i13 != i14) {
                    iArr[1] = scroll(coordinatorLayout, t4, i10, i13, i14, 0);
                }
            }
            if (t4.isLiftOnScroll()) {
                t4.setLiftedState(t4.shouldLift(view));
            }
        }

        @Override // p.b
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, T t4, View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
            if (i12 < 0) {
                iArr[1] = scroll(coordinatorLayout, t4, i12, -t4.getDownNestedScrollRange(), 0, 0);
            }
            if (i12 == 0) {
                updateAccessibilityActions(coordinatorLayout, t4);
            }
        }

        @Override // p.b
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, T t4, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                restoreScrollState((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, (View) t4, this.savedState.getSuperState());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, (View) t4, parcelable);
                this.savedState = null;
            }
        }

        @Override // p.b
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, T t4) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, (View) t4);
            SavedState savedStateSaveScrollState = saveScrollState(parcelableOnSaveInstanceState, t4);
            return savedStateSaveScrollState == null ? parcelableOnSaveInstanceState : savedStateSaveScrollState;
        }

        @Override // p.b
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, T t4, View view, View view2, int i9, int i10) {
            boolean z10 = (i9 & 2) != 0 && (t4.isLiftOnScroll() || canScrollChildren(coordinatorLayout, t4, view));
            if (z10) {
                cancelOffsetAnimation();
                setNestedScrollInProgress(view2);
            }
            this.lastNestedScrollingChildRef = null;
            this.lastStartedType = i10;
            return z10;
        }

        @Override // p.b
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, T t4, View view, int i9) {
            if (this.lastStartedType == 0 || i9 == 1) {
                snapToChildIfNeeded(coordinatorLayout, t4);
                if (t4.isLiftOnScroll()) {
                    t4.setLiftedState(t4.shouldLift(view));
                }
            }
            this.lastNestedScrollingChildRef = new WeakReference<>(view);
            clearNestedScrollInProgress();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10, int i11) {
            return setHeaderTopBottomOffset(coordinatorLayout, t4, i9, i10, i11, false, 0.0f, 0.0f, false);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.mSpringDispatchDirection = 1;
        }

        public final int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t4, int i9, int i10, int i11, boolean z10, float f3, float f10, boolean z11) {
            return setHeaderTopBottomOffsetInternal(coordinatorLayout, t4, i9, i10, i11, z10, f3, f10, false, z11);
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.SavedState.1
                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i9) {
                    return new SavedState[i9];
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // android.os.Parcelable.ClassLoaderCreator
                public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                    return new SavedState(parcel, classLoader);
                }

                @Override // android.os.Parcelable.Creator
                public SavedState createFromParcel(Parcel parcel) {
                    return new SavedState(parcel, null);
                }
            };
            boolean firstVisibleChildAtMinimumHeight;
            int firstVisibleChildIndex;
            float firstVisibleChildPercentageShown;
            boolean fullyExpanded;
            boolean fullyScrolled;

            public SavedState(Parcel parcel, ClassLoader classLoader) {
                super(parcel, classLoader);
                this.fullyScrolled = parcel.readByte() != 0;
                this.fullyExpanded = parcel.readByte() != 0;
                this.firstVisibleChildIndex = parcel.readInt();
                this.firstVisibleChildPercentageShown = parcel.readFloat();
                this.firstVisibleChildAtMinimumHeight = parcel.readByte() != 0;
            }

            @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i9) {
                super.writeToParcel(parcel, i9);
                parcel.writeByte(this.fullyScrolled ? (byte) 1 : (byte) 0);
                parcel.writeByte(this.fullyExpanded ? (byte) 1 : (byte) 0);
                parcel.writeInt(this.firstVisibleChildIndex);
                parcel.writeFloat(this.firstVisibleChildPercentageShown);
                parcel.writeByte(this.firstVisibleChildAtMinimumHeight ? (byte) 1 : (byte) 0);
            }

            public SavedState(Parcelable parcelable) {
                super(parcelable);
            }
        }
    }

    public interface BaseOnOffsetChangedListener<T extends COUIAppBarLayout> {
        void onOffsetChanged(T t4, int i9);
    }

    public static class Behavior extends BaseBehavior<COUIAppBarLayout> {

        public static abstract class DragCallback extends BaseBehavior.BaseDragCallback<COUIAppBarLayout> {
        }

        public Behavior() {
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean animateTopAndBottomOffset(int i9, float f3, float f10, boolean z10) {
            return super.animateTopAndBottomOffset(i9, f3, f10, z10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void cancelAnimateOffset() {
            super.cancelAnimateOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getAnimateTopAndBottomOffset() {
            return super.getAnimateTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isAnimatingOffset() {
            return super.isAnimatingOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean layoutRequestTopAndBottomOffset(int i9) {
            return super.layoutRequestTopAndBottomOffset(i9);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior, p.b
        public /* bridge */ /* synthetic */ void onDetachedFromLayoutParams() {
            super.onDetachedFromLayoutParams();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, p.b
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i9) {
            return super.onLayoutChild(coordinatorLayout, cOUIAppBarLayout, i9);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i9, int i10, int i11, int i12) {
            return super.onMeasureChild(coordinatorLayout, cOUIAppBarLayout, i9, i10, i11, i12);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9, int i10, int[] iArr, int i11) {
            super.onNestedPreScroll(coordinatorLayout, cOUIAppBarLayout, view, i9, i10, iArr, i11);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9, int i10, int i11, int i12, int i13, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9, i10, i11, i12, i13, iArr);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, Parcelable parcelable) {
            super.onRestoreInstanceState(coordinatorLayout, cOUIAppBarLayout, parcelable);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout) {
            return super.onSaveInstanceState(coordinatorLayout, cOUIAppBarLayout);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i9, int i10) {
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i9, i10);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i9) {
            super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i9);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, p.b
        public /* bridge */ /* synthetic */ boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void setDragCallback(BaseBehavior.BaseDragCallback baseDragCallback) {
            super.setDragCallback(baseDragCallback);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z10) {
            super.setHorizontalOffsetEnabled(z10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i9) {
            return super.setLeftAndRightOffset(i9);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
            super.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i9) {
            return super.setTopAndBottomOffset(i9);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z10) {
            super.setVerticalOffsetEnabled(z10);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static abstract class ChildScrollEffect {
        public abstract void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f3);
    }

    public static class CompressChildScrollEffect extends ChildScrollEffect {
        private static final float COMPRESS_DISTANCE_FACTOR = 0.3f;
        private final Rect relativeRect = new Rect();
        private final Rect ghostRect = new Rect();

        private static void updateRelativeRect(Rect rect, COUIAppBarLayout cOUIAppBarLayout, View view) {
            view.getDrawingRect(rect);
            cOUIAppBarLayout.offsetDescendantRectToMyCoords(view, rect);
            rect.offset(0, -cOUIAppBarLayout.getTopInset());
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.ChildScrollEffect
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f3) {
            updateRelativeRect(this.relativeRect, cOUIAppBarLayout, view);
            float fAbs = this.relativeRect.top - Math.abs(f3);
            if (fAbs > 0.0f) {
                WeakHashMap weakHashMap = t0.f1408a;
                g0.c(view, null);
                view.setTranslationY(0.0f);
                return;
            }
            float fH = 1.0f - o9.e.h(Math.abs(fAbs / this.relativeRect.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.relativeRect.height() * COMPRESS_DISTANCE_FACTOR) * (1.0f - (fH * fH)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.ghostRect);
            this.ghostRect.offset(0, (int) (-fHeight));
            Rect rect = this.ghostRect;
            WeakHashMap weakHashMap2 = t0.f1408a;
            g0.c(view, rect);
        }
    }

    public interface LiftOnScrollListener {
        void onUpdate(float f3, int i9);
    }

    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<COUIAppBarLayout> {
        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i9);
    }

    public static class ScrollingViewBehavior extends COUIHeaderScrollingViewBehavior {
        private COUICoordinatorScrollingViewAnimator mCoordinatorLayoutAnimator;

        public ScrollingViewBehavior() {
        }

        private void appBarOffsetChildAsNeeded(View view, View view2) {
            p.b bVar = ((p.e) view2.getLayoutParams()).f12474a;
            if (bVar instanceof AppBarLayout.BaseBehavior) {
                AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) bVar;
                int bottom = (((view2.getBottom() - view.getTop()) + (baseBehavior.getTopBottomOffsetForScrollingSibling() - baseBehavior.getTopAndBottomOffset())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                WeakHashMap weakHashMap = t0.f1408a;
                view.offsetTopAndBottom(bottom);
            }
        }

        private void couiAppBarOffsetChildAsNeeded(View view, final View view2) {
            p.b bVar = ((p.e) view2.getLayoutParams()).f12474a;
            if (bVar instanceof BaseBehavior) {
                final BaseBehavior baseBehavior = (BaseBehavior) bVar;
                if (!baseBehavior.isUseSpring()) {
                    int bottom = ((baseBehavior.offsetDelta + (view2.getBottom() - view.getTop())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                    WeakHashMap weakHashMap = t0.f1408a;
                    view.offsetTopAndBottom(bottom);
                    return;
                }
                COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator = this.mCoordinatorLayoutAnimator;
                if (cOUICoordinatorScrollingViewAnimator != null) {
                    if (view2 instanceof COUIAppBarLayout) {
                        cOUICoordinatorScrollingViewAnimator.updateChildLayoutTop(view2);
                    }
                    this.mCoordinatorLayoutAnimator.applyChildOffset();
                    return;
                }
                COUIViewOffsetHelper cOUIViewOffsetHelper = baseBehavior.mViewOffsetHelper;
                COUIViewOffsetHelper cOUIViewOffsetHelper2 = this.mViewOffsetHelper;
                if (cOUIViewOffsetHelper != null && cOUIViewOffsetHelper2 != null) {
                    COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator2 = new COUICoordinatorScrollingViewAnimator(view2, view, cOUIViewOffsetHelper, cOUIViewOffsetHelper2, new COUICoordinatorScrollingViewAnimator.OffsetParamsProvider() { // from class: com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior.1
                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getOffsetDelta() {
                            return baseBehavior.offsetDelta;
                        }

                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getOverlapPixels() {
                            return ScrollingViewBehavior.this.getOverlapPixelsForOffset(view2);
                        }

                        @Override // com.google.android.material.appbar.COUICoordinatorScrollingViewAnimator.OffsetParamsProvider
                        public int getVerticalLayoutGap() {
                            return ScrollingViewBehavior.this.getVerticalLayoutGap();
                        }
                    });
                    this.mCoordinatorLayoutAnimator = cOUICoordinatorScrollingViewAnimator2;
                    cOUICoordinatorScrollingViewAnimator2.initialize();
                } else {
                    int bottom2 = ((baseBehavior.offsetDelta + (view2.getBottom() - view.getTop())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                    WeakHashMap weakHashMap2 = t0.f1408a;
                    view.offsetTopAndBottom(bottom2);
                }
            }
        }

        private View findAppBarDependency(CoordinatorLayout coordinatorLayout, View view) {
            ArrayList arrayListO = coordinatorLayout.o(view);
            int size = arrayListO.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view2 = (View) arrayListO.get(i9);
                if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                    return view2;
                }
            }
            return null;
        }

        private static int getAppBarLayoutOffset(View view) {
            p.b bVar = ((p.e) view.getLayoutParams()).f12474a;
            if (bVar instanceof BaseBehavior) {
                return ((BaseBehavior) bVar).getTopBottomOffsetForScrollingSibling();
            }
            if (bVar instanceof AppBarLayout.BaseBehavior) {
                return ((AppBarLayout.BaseBehavior) bVar).getTopBottomOffsetForScrollingSibling();
            }
            return 0;
        }

        private void offsetChildAsNeeded(View view, View view2) {
            if (COUIAppBarLayout.DEBUG) {
                e2.a.a(COUIAppBarLayout.TAG, "offsetChildAsNeeded: " + view.getTop() + "child ScrollY = " + view.getScrollY() + " SimpleName: " + view.getClass().getSimpleName() + view);
            }
            if (view2 instanceof AppBarLayout) {
                appBarOffsetChildAsNeeded(view, view2);
            } else {
                couiAppBarOffsetChildAsNeeded(view, view2);
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) {
            if (view2 instanceof COUIAppBarLayout) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
                if (cOUIAppBarLayout.isLiftOnScroll()) {
                    cOUIAppBarLayout.setLiftedState(cOUIAppBarLayout.shouldLift(view));
                    return;
                }
                return;
            }
            if (view2 instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) view2;
                if (appBarLayout.isLiftOnScroll()) {
                    appBarLayout.setLiftedState(appBarLayout.shouldLift(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean animateTopAndBottomOffset(int i9, float f3, float f10, boolean z10) {
            return super.animateTopAndBottomOffset(i9, f3, f10, z10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void cancelAnimateOffset() {
            super.cancelAnimateOffset();
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public View findFirstDependency(List<View> list) {
            int size = list.size();
            for (int i9 = 0; i9 < size; i9++) {
                View view = list.get(i9);
                if ((view instanceof COUIAppBarLayout) || (view instanceof AppBarLayout)) {
                    return view;
                }
            }
            return null;
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getAnimateTopAndBottomOffset() {
            return super.getAnimateTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x001d, code lost:
        
            if (r4 == 0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
        
            return (r5 / r4) + 1.0f;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003e, code lost:
        
            if (r4 == 0) goto L23;
         */
        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public float getOverlapRatioForOffset(android.view.View r5) {
            /*
                r4 = this;
                boolean r4 = r5 instanceof com.google.android.material.appbar.COUIAppBarLayout
                r0 = 1065353216(0x3f800000, float:1.0)
                r1 = 0
                if (r4 == 0) goto L24
                com.google.android.material.appbar.COUIAppBarLayout r5 = (com.google.android.material.appbar.COUIAppBarLayout) r5
                int r4 = r5.getTotalScrollRange()
                int r2 = r5.getDownNestedPreScrollRange()
                int r5 = getAppBarLayoutOffset(r5)
                if (r2 == 0) goto L1c
                int r3 = r4 + r5
                if (r3 > r2) goto L1c
                return r1
            L1c:
                int r4 = r4 - r2
                if (r4 == 0) goto L41
            L1f:
                float r5 = (float) r5
                float r4 = (float) r4
                float r5 = r5 / r4
                float r5 = r5 + r0
                return r5
            L24:
                boolean r4 = r5 instanceof com.google.android.material.appbar.AppBarLayout
                if (r4 == 0) goto L41
                com.google.android.material.appbar.AppBarLayout r5 = (com.google.android.material.appbar.AppBarLayout) r5
                int r4 = r5.getTotalScrollRange()
                int r2 = r5.getDownNestedPreScrollRange()
                int r5 = getAppBarLayoutOffset(r5)
                if (r2 == 0) goto L3d
                int r3 = r4 + r5
                if (r3 > r2) goto L3d
                return r1
            L3d:
                int r4 = r4 - r2
                if (r4 == 0) goto L41
                goto L1f
            L41:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.appbar.COUIAppBarLayout.ScrollingViewBehavior.getOverlapRatioForOffset(android.view.View):float");
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public int getScrollRange(View view) {
            if (view instanceof COUIAppBarLayout) {
                return ((COUIAppBarLayout) view).getTotalScrollRange();
            }
            return view instanceof AppBarLayout ? ((AppBarLayout) view).getTotalScrollRange() : super.getScrollRange(view);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isAnimatingOffset() {
            return super.isAnimatingOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // p.b
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return (view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean layoutRequestTopAndBottomOffset(int i9) {
            return super.layoutRequestTopAndBottomOffset(i9);
        }

        @Override // p.b
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // p.b
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if ((view2 instanceof COUIAppBarLayout) || (view2 instanceof AppBarLayout)) {
                t0.g(coordinatorLayout, a0.c.f21h.a());
                t0.h(coordinatorLayout, a0.c.f22i.a());
                t0.e(coordinatorLayout, 0);
            }
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0097  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:34:0x00aa  */
        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, p.b
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i9) {
            if (COUIAppBarLayout.DEBUG) {
                e2.a.a(COUIAppBarLayout.TAG, "ScrollingViewBehavior.onLayoutChild child Bottom = " + view.getBottom() + " SimpleName = " + view.getClass().getSimpleName());
            }
            View viewFindAppBarDependency = findAppBarDependency(coordinatorLayout, view);
            if (viewFindAppBarDependency instanceof AppBarLayout) {
                return super.onLayoutChild(coordinatorLayout, view, i9);
            }
            layoutChild(coordinatorLayout, view, i9);
            if (this.mViewOffsetHelper == null) {
                this.mViewOffsetHelper = new COUIViewOffsetHelper(view);
            }
            p.b bVar = viewFindAppBarDependency != null ? ((p.e) viewFindAppBarDependency.getLayoutParams()).f12474a : null;
            if (bVar == null || !(bVar instanceof BaseBehavior)) {
                this.mViewOffsetHelper.onViewLayout();
                if (this.mViewOffsetHelper.isAnimatingOffset()) {
                    COUIViewOffsetHelper cOUIViewOffsetHelper = this.mViewOffsetHelper;
                    cOUIViewOffsetHelper.applyOffsets(cOUIViewOffsetHelper.getAnimateTopAndBottomOffset());
                } else {
                    this.mViewOffsetHelper.applyOffsets();
                }
            } else {
                BaseBehavior baseBehavior = (BaseBehavior) bVar;
                if (baseBehavior.isUseSpring()) {
                    COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) viewFindAppBarDependency;
                    COUIViewOffsetHelper cOUIViewOffsetHelper2 = baseBehavior.mViewOffsetHelper;
                    this.mViewOffsetHelper.onViewLayout(cOUIAppBarLayout, cOUIViewOffsetHelper2 != null ? cOUIViewOffsetHelper2.getLayoutTop() : viewFindAppBarDependency.getTop());
                    if (this.mViewOffsetHelper.isAnimatingOffset()) {
                        COUIViewOffsetHelper cOUIViewOffsetHelper3 = this.mViewOffsetHelper;
                        cOUIViewOffsetHelper3.applyOffsets(cOUIViewOffsetHelper3.getAnimateTopAndBottomOffset());
                    } else {
                        COUICoordinatorScrollingViewAnimator cOUICoordinatorScrollingViewAnimator = this.mCoordinatorLayoutAnimator;
                        if (cOUICoordinatorScrollingViewAnimator != null) {
                            cOUICoordinatorScrollingViewAnimator.applyChildOffset();
                        } else {
                            this.mViewOffsetHelper.applyOffsets();
                        }
                    }
                } else {
                    this.mViewOffsetHelper.onViewLayout();
                    if (this.mViewOffsetHelper.isAnimatingOffset()) {
                        this.mViewOffsetHelper.applyOffsets();
                    } else {
                        COUIViewOffsetHelper cOUIViewOffsetHelper4 = this.mViewOffsetHelper;
                        cOUIViewOffsetHelper4.applyOffsets(cOUIViewOffsetHelper4.getAnimateTopAndBottomOffset());
                    }
                }
            }
            if (getTempTopBottomOffset() != 0) {
                this.mViewOffsetHelper.layoutRequestTopAndBottomOffset(getTempTopBottomOffset());
                setTempTopBottomOffset(0);
            }
            if (getTempLeftRightOffset() != 0) {
                this.mViewOffsetHelper.setLeftAndRightOffset(getTempLeftRightOffset());
                setTempLeftRightOffset(0);
            }
            if (!COUIAppBarLayout.DEBUG) {
                return true;
            }
            e2.a.a(COUIAppBarLayout.TAG, "after ScrollingViewBehavior.onLayoutChild child Bottom = " + view.getBottom() + " SimpleName = " + view.getClass().getSimpleName());
            return true;
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior, p.b
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i9, int i10, int i11, int i12) {
            return super.onMeasureChild(coordinatorLayout, view, i9, i10, i11, i12);
        }

        @Override // p.b
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            View viewFindFirstDependency = findFirstDependency(coordinatorLayout.o(view));
            if (viewFindFirstDependency != null) {
                if (shouldHeaderOverlapScrollingChild() && (viewFindFirstDependency instanceof COUIAppBarLayout)) {
                    this.tempRect2.set(rect);
                    this.tempRect2.offset(Math.round(view.getX()), Math.round(view.getY()));
                    this.tempRect1.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                    if (!this.tempRect1.contains(this.tempRect2)) {
                        ((COUIAppBarLayout) viewFindFirstDependency).setExpanded(false, !z10);
                        return true;
                    }
                } else {
                    rect.offset(view.getLeft(), view.getTop());
                    Rect rect2 = this.tempRect1;
                    rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                    if (!rect2.contains(rect)) {
                        if (viewFindFirstDependency instanceof COUIAppBarLayout) {
                            ((COUIAppBarLayout) viewFindFirstDependency).setExpanded(false, !z10);
                        } else if (viewFindFirstDependency instanceof AppBarLayout) {
                            ((AppBarLayout) viewFindFirstDependency).setExpanded(false, !z10);
                        }
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z10) {
            super.setHorizontalOffsetEnabled(z10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i9) {
            return super.setLeftAndRightOffset(i9);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setOnAnimateUpdateListener(COUIViewOffsetHelper.OnAnimateUpdateListener onAnimateUpdateListener) {
            super.setOnAnimateUpdateListener(onAnimateUpdateListener);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i9) {
            return super.setTopAndBottomOffset(i9);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setVerticalOffsetEnabled(boolean z10) {
            super.setVerticalOffsetEnabled(z10);
        }

        public ScrollingViewBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ScrollingViewBehavior_Layout);
            setOverlayTop(typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.ScrollingViewBehavior_Layout_behavior_overlapTop, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    static {
        DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
        DEF_STYLE_RES = R$style.Widget_Design_AppBarLayout;
    }

    public COUIAppBarLayout(Context context) {
        this(context, null);
    }

    private void clearLiftOnScrollTargetView() {
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.liftOnScrollTargetView = null;
    }

    private View findLiftOnScrollTargetView(View view) {
        int i9;
        if (this.liftOnScrollTargetView == null && (i9 = this.liftOnScrollTargetViewId) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i9) : null;
            if (viewFindViewById == null && (getParent() instanceof ViewGroup)) {
                viewFindViewById = ((ViewGroup) getParent()).findViewById(this.liftOnScrollTargetViewId);
            }
            if (viewFindViewById != null) {
                this.liftOnScrollTargetView = new WeakReference<>(viewFindViewById);
            }
        }
        WeakReference<View> weakReference = this.liftOnScrollTargetView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    private boolean hasCollapsibleChild() {
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            if (((LayoutParams) getChildAt(i9).getLayoutParams()).isCollapsible()) {
                return true;
            }
        }
        return false;
    }

    private void invalidateScrollRanges() {
        Behavior behavior = this.behavior;
        BaseBehavior.SavedState savedStateSaveScrollState = (behavior == null || this.totalScrollRange == -1 || this.pendingAction != 0) ? null : behavior.saveScrollState(AbsSavedState.EMPTY_STATE, this);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        if (savedStateSaveScrollState != null) {
            this.behavior.restoreScrollState(savedStateSaveScrollState, false);
        }
    }

    private boolean setLiftableState(boolean z10) {
        if (this.liftable == z10) {
            return false;
        }
        this.liftable = z10;
        refreshDrawableState();
        return true;
    }

    private boolean shouldDrawStatusBarForeground() {
        return this.statusBarForeground != null && getTopInset() > 0;
    }

    private boolean shouldOffsetFirstChild() {
        if (getChildCount() <= 0) {
            return false;
        }
        View childAt = getChildAt(0);
        if (childAt.getVisibility() == 8) {
            return false;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        return !e0.b(childAt);
    }

    private void startLiftOnScrollElevationOverlayAnimation(final i6.h hVar, boolean z10) {
        float dimension = getResources().getDimension(R$dimen.design_appbar_elevation);
        float f3 = z10 ? 0.0f : dimension;
        if (!z10) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.elevationOverlayAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f3, dimension);
        this.elevationOverlayAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R$integer.app_bar_elevation_anim_duration));
        this.elevationOverlayAnimator.setInterpolator(n5.a.f11830a);
        this.elevationOverlayAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                hVar.l(fFloatValue);
                if (COUIAppBarLayout.this.statusBarForeground instanceof i6.h) {
                    ((i6.h) COUIAppBarLayout.this.statusBarForeground).l(fFloatValue);
                }
                Iterator it = COUIAppBarLayout.this.liftOnScrollListeners.iterator();
                while (it.hasNext()) {
                    ((LiftOnScrollListener) it.next()).onUpdate(fFloatValue, hVar.A);
                }
            }
        });
        this.elevationOverlayAnimator.start();
    }

    private void updateWillNotDraw() {
        setWillNotDraw(!shouldDrawStatusBarForeground());
    }

    public void addLiftOnScrollListener(LiftOnScrollListener liftOnScrollListener) {
        this.liftOnScrollListeners.add(liftOnScrollListener);
    }

    public void addOnOffsetChangedListener(BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        if (this.listeners == null) {
            this.listeners = new ArrayList();
        }
        if (baseOnOffsetChangedListener == null || this.listeners.contains(baseOnOffsetChangedListener)) {
            return;
        }
        this.listeners.add(baseOnOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public void clearExpandableContent() {
        View view = this.mExpandableContent;
        if (view != null && view.getParent() == this) {
            removeView(this.mExpandableContent);
        }
        this.mExpandableContent = null;
    }

    public void clearLiftOnScrollListener() {
        this.liftOnScrollListeners.clear();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (shouldDrawStatusBarForeground()) {
            int iSave = canvas.save();
            canvas.translate(0.0f, -this.currentOffset);
            this.statusBarForeground.draw(canvas);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.statusBarForeground;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidateDrawable(drawable);
        }
    }

    @Override // p.a
    public p.b getBehavior() {
        Behavior behavior = new Behavior();
        this.behavior = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int iD;
        int i9 = this.downPreScrollRange;
        if (i9 != -1) {
            return i9;
        }
        int i10 = 0;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = layoutParams.scrollFlags;
            if ((i11 & 5) != 5) {
                if (i10 > 0) {
                    break;
                }
            } else {
                int i12 = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                if ((i11 & 8) != 0) {
                    WeakHashMap weakHashMap = t0.f1408a;
                    iD = e0.d(childAt);
                } else {
                    if ((i11 & 2) != 0) {
                        WeakHashMap weakHashMap2 = t0.f1408a;
                        iD = measuredHeight - e0.d(childAt);
                    } else {
                        iMin = i12 + measuredHeight;
                    }
                    if (childCount == 0) {
                        WeakHashMap weakHashMap3 = t0.f1408a;
                        if (e0.b(childAt)) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i10 += iMin;
                }
                iMin = iD + i12;
                if (childCount == 0) {
                    WeakHashMap weakHashMap4 = t0.f1408a;
                    if (e0.b(childAt)) {
                        iMin = Math.min(iMin, measuredHeight - getTopInset());
                    }
                }
                i10 += iMin;
            }
        }
        int iMax = Math.max(0, i10);
        this.downPreScrollRange = iMax;
        return iMax;
    }

    public int getDownNestedScrollRange() {
        int i9 = this.downScrollRange;
        if (i9 != -1) {
            return i9;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + childAt.getMeasuredHeight();
            int i11 = layoutParams.scrollFlags;
            if ((i11 & 1) == 0) {
                break;
            }
            iD += measuredHeight;
            if ((i11 & 2) != 0) {
                WeakHashMap weakHashMap = t0.f1408a;
                iD -= e0.d(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iD);
        this.downScrollRange = iMax;
        return iMax;
    }

    public View getExpandableContent() {
        return this.mExpandableContent;
    }

    public int getLiftOnScrollTargetViewId() {
        return this.liftOnScrollTargetViewId;
    }

    public final int getMinimumHeightForVisibleOverlappingContent() {
        int topInset = getTopInset();
        WeakHashMap weakHashMap = t0.f1408a;
        int iD = e0.d(this);
        if (iD == 0) {
            int childCount = getChildCount();
            iD = childCount >= 1 ? e0.d(getChildAt(childCount - 1)) : 0;
            if (iD == 0) {
                return getHeight() / 3;
            }
        }
        return (iD * 2) + topInset;
    }

    public int getPendingAction() {
        return this.pendingAction;
    }

    public Drawable getStatusBarForeground() {
        return this.statusBarForeground;
    }

    @Deprecated
    public float getTargetElevation() {
        return 0.0f;
    }

    public final int getTopInset() {
        n1 n1Var = this.lastInsets;
        if (n1Var != null) {
            return n1Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i9 = this.totalScrollRange;
        if (i9 != -1) {
            return i9;
        }
        int childCount = getChildCount();
        int iD = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = layoutParams.scrollFlags;
            if ((i11 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + iD;
            if (i10 == 0) {
                WeakHashMap weakHashMap = t0.f1408a;
                if (e0.b(childAt)) {
                    topInset -= getTopInset();
                }
            }
            iD = topInset;
            if ((i11 & 2) != 0) {
                WeakHashMap weakHashMap2 = t0.f1408a;
                iD -= e0.d(childAt);
                break;
            }
        }
        int iMax = Math.max(0, iD);
        this.totalScrollRange = iMax;
        return iMax;
    }

    public int getUpNestedPreScrollRange() {
        return getTotalScrollRange();
    }

    public boolean hasChildWithInterpolator() {
        return this.haveChildWithInterpolator;
    }

    public boolean hasScrollableChildren() {
        return getTotalScrollRange() != 0;
    }

    public boolean isGradientBlurEnabled() {
        return this.mGradientBlurEnabled;
    }

    public boolean isLiftOnScroll() {
        return this.liftOnScroll;
    }

    public boolean isLifted() {
        return this.lifted;
    }

    public boolean isNormalBackgroundBlurEnabled() {
        return this.mNormalBlurEnabled;
    }

    public void loadExpandableContent(int i9) {
        clearExpandableContent();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i9, (ViewGroup) this, false);
        this.mExpandableContent = viewInflate;
        addView(viewInflate);
        this.mHasExpandableArea = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        a.a.O(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i9) {
        if (this.tmpStatesArray == null) {
            this.tmpStatesArray = new int[4];
        }
        int[] iArr = this.tmpStatesArray;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i9 + iArr.length);
        boolean z10 = this.liftable;
        int i10 = R$attr.state_liftable;
        if (!z10) {
            i10 = -i10;
        }
        iArr[0] = i10;
        iArr[1] = (z10 && this.lifted) ? R$attr.state_lifted : -R$attr.state_lifted;
        int i11 = R$attr.state_collapsible;
        if (!z10) {
            i11 = -i11;
        }
        iArr[2] = i11;
        iArr[3] = (z10 && this.lifted) ? R$attr.state_collapsed : -R$attr.state_collapsed;
        return View.mergeDrawableStates(iArrOnCreateDrawableState, iArr);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        clearLiftOnScrollTargetView();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        boolean z11 = true;
        super.onLayout(z10, i9, i10, i11, i12);
        WeakHashMap weakHashMap = t0.f1408a;
        if (e0.b(this) && shouldOffsetFirstChild()) {
            int topInset = getTopInset();
            for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
                getChildAt(childCount).offsetTopAndBottom(topInset);
            }
        }
        invalidateScrollRanges();
        this.haveChildWithInterpolator = false;
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            if (((LayoutParams) getChildAt(i13).getLayoutParams()).getScrollInterpolator() != null) {
                this.haveChildWithInterpolator = true;
                break;
            }
        }
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setBounds(0, 0, getWidth(), getTopInset());
        }
        if (this.liftableOverride) {
            return;
        }
        if (!this.liftOnScroll && !hasCollapsibleChild()) {
            z11 = false;
        }
        setLiftableState(z11);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = t0.f1408a;
            if (e0.b(this) && shouldOffsetFirstChild()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = o9.e.i(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i10));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        invalidateScrollRanges();
    }

    public void onOffsetChanged(int i9) {
        this.currentOffset = i9;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = this.listeners.get(i10);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.onOffsetChanged(this, i9);
                }
            }
        }
    }

    public n1 onWindowInsetChanged(n1 n1Var) {
        WeakHashMap weakHashMap = t0.f1408a;
        n1 n1Var2 = e0.b(this) ? n1Var : null;
        if (!androidx.core.util.b.a(this.lastInsets, n1Var2)) {
            this.lastInsets = n1Var2;
            updateWillNotDraw();
            requestLayout();
        }
        return n1Var;
    }

    public boolean removeLiftOnScrollListener(LiftOnScrollListener liftOnScrollListener) {
        return this.liftOnScrollListeners.remove(liftOnScrollListener);
    }

    public void removeOnOffsetChangedListener(BaseOnOffsetChangedListener baseOnOffsetChangedListener) {
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list == null || baseOnOffsetChangedListener == null) {
            return;
        }
        list.remove(baseOnOffsetChangedListener);
    }

    public void resetPendingAction() {
        this.pendingAction = 0;
    }

    @Override // android.view.View
    public void setElevation(float f3) {
        super.setElevation(f3);
        a.a.M(this, f3);
    }

    public void setExpandableContent(View view) {
        clearExpandableContent();
        this.mExpandableContent = view;
        if (view != null) {
            this.mHasExpandableArea = true;
            addView(view);
            requestLayout();
        }
    }

    public void setExpanded(boolean z10) {
        WeakHashMap weakHashMap = t0.f1408a;
        setExpanded(z10, h0.c(this));
    }

    public void setGradientBlurEnabled(boolean z10) {
        if (this.mGradientBlurEnabled == z10) {
            return;
        }
        if (z10 && this.mNormalBlurEnabled) {
            this.mNormalBlurEnabled = false;
            AppBarBlurHelper.clearNormalBlurForAppBar(this);
        }
        this.mGradientBlurEnabled = z10;
        if (z10) {
            AppBarBlurHelper.setUpGradientBlurBackground(this);
        } else {
            if (z10) {
                return;
            }
            AppBarBlurHelper.clearGradientBlurForAppBar(this);
        }
    }

    public void setHasExpandableArea(boolean z10) {
        if (this.mHasExpandableArea != z10) {
            this.mHasExpandableArea = z10;
            if (!z10) {
                clearExpandableContent();
            }
            requestLayout();
        }
    }

    public void setLiftOnScroll(boolean z10) {
        this.liftOnScroll = z10;
    }

    public void setLiftOnScrollTargetViewId(int i9) {
        this.liftOnScrollTargetViewId = i9;
        clearLiftOnScrollTargetView();
    }

    public boolean setLiftable(boolean z10) {
        this.liftableOverride = true;
        return setLiftableState(z10);
    }

    public void setLiftableOverrideEnabled(boolean z10) {
        this.liftableOverride = z10;
    }

    public boolean setLifted(boolean z10) {
        return setLiftedState(z10, true);
    }

    public boolean setLiftedState(boolean z10) {
        return setLiftedState(z10, !this.liftableOverride);
    }

    public void setNormalBackgroundBlurEnabled(boolean z10) {
        if (this.mNormalBlurEnabled == z10) {
            return;
        }
        if (z10 && this.mGradientBlurEnabled) {
            this.mGradientBlurEnabled = false;
            AppBarBlurHelper.clearGradientBlurForAppBar(this);
        }
        this.mNormalBlurEnabled = z10;
        if (z10) {
            AppBarBlurHelper.setUpNormalBlurBackground(this);
        } else {
            if (z10) {
                return;
            }
            AppBarBlurHelper.clearNormalBlurForAppBar(this);
        }
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int i9) {
        if (i9 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i9);
    }

    public void setStatusBarForeground(Drawable drawable) {
        Drawable drawable2 = this.statusBarForeground;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.statusBarForeground = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.statusBarForeground.setState(getDrawableState());
                }
                Drawable drawable3 = this.statusBarForeground;
                WeakHashMap weakHashMap = t0.f1408a;
                v.c.b(drawable3, f0.d(this));
                this.statusBarForeground.setVisible(getVisibility() == 0, false);
                this.statusBarForeground.setCallback(this);
            }
            updateWillNotDraw();
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
    }

    public void setStatusBarForegroundColor(int i9) {
        setStatusBarForeground(new ColorDrawable(i9));
    }

    public void setStatusBarForegroundResource(int i9) {
        setStatusBarForeground(hg.c.s(getContext(), i9));
    }

    @Deprecated
    public void setTargetElevation(float f3) {
        ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(this, f3);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z10 = i9 == 0;
        Drawable drawable = this.statusBarForeground;
        if (drawable != null) {
            drawable.setVisible(z10, false);
        }
    }

    public boolean shouldLift(View view) {
        View viewFindLiftOnScrollTargetView = findLiftOnScrollTargetView(view);
        if (viewFindLiftOnScrollTargetView != null) {
            view = viewFindLiftOnScrollTargetView;
        }
        return view != null && (view.canScrollVertically(-1) || view.getScrollY() > 0);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.statusBarForeground;
    }

    public COUIAppBarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.appBarLayoutStyle);
    }

    public boolean setLiftedState(boolean z10, boolean z11) {
        if (!z11 || this.lifted == z10) {
            return false;
        }
        this.lifted = z10;
        refreshDrawableState();
        if (!this.liftOnScroll || !(getBackground() instanceof i6.h)) {
            return true;
        }
        startLiftOnScrollElevationOverlayAnimation((i6.h) getBackground(), z10);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIAppBarLayout(Context context, AttributeSet attributeSet, int i9) {
        int i10 = DEF_STYLE_RES;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
        this.totalScrollRange = -1;
        this.downPreScrollRange = -1;
        this.downScrollRange = -1;
        this.pendingAction = 0;
        this.liftOnScrollListeners = new ArrayList();
        Context context2 = getContext();
        setOrientation(1);
        if (getOutlineProvider() == ViewOutlineProvider.BACKGROUND) {
            ViewUtilsLollipop.setBoundsViewOutlineProvider(this);
        }
        ViewUtilsLollipop.setStateListAnimatorFromAttrs(this, attributeSet, i9, i10);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.AppBarLayout, i9, i10, new int[0]);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.AppBarLayout_android_background);
        WeakHashMap weakHashMap = t0.f1408a;
        e0.q(this, drawable);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            i6.h hVar = new i6.h();
            hVar.m(ColorStateList.valueOf(colorDrawable.getColor()));
            hVar.j(context2);
            e0.q(this, hVar);
        }
        int i11 = R$styleable.AppBarLayout_expanded;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            setExpanded(typedArrayObtainStyledAttributes.getBoolean(i11, false), false, false);
        }
        int i12 = R$styleable.AppBarLayout_elevation;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(this, typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, 0));
        }
        int i13 = R$styleable.AppBarLayout_android_keyboardNavigationCluster;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            setKeyboardNavigationCluster(typedArrayObtainStyledAttributes.getBoolean(i13, false));
        }
        int i14 = R$styleable.AppBarLayout_android_touchscreenBlocksFocus;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            setTouchscreenBlocksFocus(typedArrayObtainStyledAttributes.getBoolean(i14, false));
        }
        this.liftOnScroll = typedArrayObtainStyledAttributes.getBoolean(R$styleable.AppBarLayout_liftOnScroll, false);
        this.liftOnScrollTargetViewId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.AppBarLayout_liftOnScrollTargetViewId, -1);
        setStatusBarForeground(typedArrayObtainStyledAttributes.getDrawable(R$styleable.AppBarLayout_statusBarForeground));
        typedArrayObtainStyledAttributes.recycle();
        k0.u(this, new w() { // from class: com.google.android.material.appbar.COUIAppBarLayout.1
            @Override // androidx.core.view.w
            public n1 onApplyWindowInsets(View view, n1 n1Var) {
                return COUIAppBarLayout.this.onWindowInsetChanged(n1Var);
            }
        });
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -2);
    }

    public void removeOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        removeOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    public void setExpanded(boolean z10, boolean z11) {
        setExpanded(z10, z11, true);
    }

    private void setExpanded(boolean z10, boolean z11, boolean z12) {
        if (DEBUG) {
            e2.a.a(TAG, "setExpanded : " + z10);
        }
        this.pendingAction = (z10 ? 1 : 2) | (z11 ? 4 : 0) | (z12 ? 8 : 0);
        requestLayout();
    }

    public void addOnOffsetChangedListener(OnOffsetChangedListener onOffsetChangedListener) {
        addOnOffsetChangedListener((BaseOnOffsetChangedListener) onOffsetChangedListener);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            return new LayoutParams((LinearLayout.LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends LinearLayout.LayoutParams {
        static final int COLLAPSIBLE_FLAGS = 10;
        static final int FLAG_QUICK_RETURN = 5;
        static final int FLAG_SNAP = 17;
        private static final int SCROLL_EFFECT_COMPRESS = 1;
        private static final int SCROLL_EFFECT_NONE = 0;
        public static final int SCROLL_FLAG_ENTER_ALWAYS = 4;
        public static final int SCROLL_FLAG_ENTER_ALWAYS_COLLAPSED = 8;
        public static final int SCROLL_FLAG_EXIT_UNTIL_COLLAPSED = 2;
        public static final int SCROLL_FLAG_NO_SCROLL = 0;
        public static final int SCROLL_FLAG_SCROLL = 1;
        public static final int SCROLL_FLAG_SNAP = 16;
        public static final int SCROLL_FLAG_SNAP_MARGINS = 32;
        private ChildScrollEffect scrollEffect;
        int scrollFlags;
        Interpolator scrollInterpolator;

        @Retention(RetentionPolicy.SOURCE)
        public @interface ScrollFlags {
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.scrollFlags = 1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.AppBarLayout_Layout);
            this.scrollFlags = typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollFlags, 0);
            setScrollEffect(createScrollEffectFromInt(typedArrayObtainStyledAttributes.getInt(R$styleable.AppBarLayout_Layout_layout_scrollEffect, 0)));
            int i9 = R$styleable.AppBarLayout_Layout_layout_scrollInterpolator;
            if (typedArrayObtainStyledAttributes.hasValue(i9)) {
                this.scrollInterpolator = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i9, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private ChildScrollEffect createScrollEffectFromInt(int i9) {
            if (i9 != 1) {
                return null;
            }
            return new CompressChildScrollEffect();
        }

        public ChildScrollEffect getScrollEffect() {
            return this.scrollEffect;
        }

        public int getScrollFlags() {
            return this.scrollFlags;
        }

        public Interpolator getScrollInterpolator() {
            return this.scrollInterpolator;
        }

        public boolean isCollapsible() {
            int i9 = this.scrollFlags;
            return (i9 & 1) == 1 && (i9 & 10) != 0;
        }

        public void setScrollEffect(ChildScrollEffect childScrollEffect) {
            this.scrollEffect = childScrollEffect;
        }

        public void setScrollFlags(int i9) {
            this.scrollFlags = i9;
        }

        public void setScrollInterpolator(Interpolator interpolator) {
            this.scrollInterpolator = interpolator;
        }

        public LayoutParams(int i9, int i10) {
            super(i9, i10);
            this.scrollFlags = 1;
        }

        public LayoutParams(int i9, int i10, float f3) {
            super(i9, i10, f3);
            this.scrollFlags = 1;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(LinearLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.scrollFlags = 1;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((LinearLayout.LayoutParams) layoutParams);
            this.scrollFlags = 1;
            this.scrollFlags = layoutParams.scrollFlags;
            this.scrollInterpolator = layoutParams.scrollInterpolator;
        }
    }
}
