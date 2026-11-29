package com.google.android.material.appbar;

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
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.ScrollView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.AppBarBlurHelper;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$integer;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.internal.ThemeEnforcement;
import i0.f0;
import i0.i1;
import i0.o0;
import i0.p;
import i0.u;
import j0.j;
import j0.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import w6.h;

/* JADX INFO: loaded from: classes.dex */
public class COUIAppBarLayout extends LinearLayout implements v.a {
    private static final int DEF_STYLE_RES = R$style.Widget_Design_AppBarLayout;
    private static final int INVALID_SCROLL_RANGE = -1;
    static final int PENDING_ACTION_ANIMATE_ENABLED = 4;
    static final int PENDING_ACTION_COLLAPSED = 2;
    static final int PENDING_ACTION_EXPANDED = 1;
    static final int PENDING_ACTION_FORCE = 8;
    static final int PENDING_ACTION_NONE = 0;
    public static final int SCROLL_SOURCE_DRAG_HEADER = 1;
    public static final int SCROLL_SOURCE_NESTED_LIST = 0;
    private Behavior behavior;
    private int currentOffset;
    private int downPreScrollRange;
    private int downScrollRange;
    private ValueAnimator elevationOverlayAnimator;
    private boolean haveChildWithInterpolator;
    private i1 lastInsets;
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
    private int pendingAction;
    private Drawable statusBarForeground;
    private int[] tmpStatesArray;
    private int totalScrollRange;

    public static class BaseBehavior<T extends COUIAppBarLayout> extends COUIHeaderBehavior<T> {
        private static final int MAX_OFFSET_ANIMATION_DURATION = 600;
        private WeakReference<View> lastNestedScrollingChildRef;
        private int lastStartedType;
        private ValueAnimator offsetAnimator;
        private int offsetDelta;
        private BaseDragCallback onDragCallback;
        private SavedState savedState;

        public static abstract class BaseDragCallback<T extends COUIAppBarLayout> {
            public abstract boolean canDrag(T t9);
        }

        public BaseBehavior() {
        }

        private void addAccessibilityScrollActions(final CoordinatorLayout coordinatorLayout, final T t9, final View view) {
            if (getTopBottomOffsetForScrollingSibling() != (-t9.getTotalScrollRange()) && view.canScrollVertically(1)) {
                addActionToExpand(coordinatorLayout, t9, j0.b.f6396h, false);
            }
            if (getTopBottomOffsetForScrollingSibling() != 0) {
                if (!view.canScrollVertically(-1)) {
                    addActionToExpand(coordinatorLayout, t9, j0.b.f6397i, true);
                    return;
                }
                final int i7 = -t9.getDownNestedPreScrollRange();
                if (i7 != 0) {
                    o0.i(coordinatorLayout, j0.b.f6397i, new r() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.2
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
                        @Override // j0.r
                        public boolean perform(View view2, j jVar) {
                            BaseBehavior.this.onNestedPreScroll(coordinatorLayout, t9, view, 0, i7, new int[]{0, 0}, 1);
                            return true;
                        }
                    });
                }
            }
        }

        private void addActionToExpand(CoordinatorLayout coordinatorLayout, final T t9, j0.b bVar, final boolean z10) {
            o0.i(coordinatorLayout, bVar, new r() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.3
                @Override // j0.r
                public boolean perform(View view, j jVar) {
                    t9.setExpanded(z10);
                    return true;
                }
            });
        }

        private void animateOffsetWithDuration(final CoordinatorLayout coordinatorLayout, final T t9, int i7, int i10) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            if (topBottomOffsetForScrollingSibling == i7) {
                ValueAnimator valueAnimator = this.offsetAnimator;
                if (valueAnimator == null || !valueAnimator.isRunning()) {
                    return;
                }
                this.offsetAnimator.cancel();
                return;
            }
            ValueAnimator valueAnimator2 = this.offsetAnimator;
            if (valueAnimator2 == null) {
                ValueAnimator valueAnimator3 = new ValueAnimator();
                this.offsetAnimator = valueAnimator3;
                valueAnimator3.setInterpolator(c6.a.f2695e);
                this.offsetAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator4) {
                        BaseBehavior.this.setHeaderTopBottomOffset(coordinatorLayout, t9, ((Integer) valueAnimator4.getAnimatedValue()).intValue());
                    }
                });
            } else {
                valueAnimator2.cancel();
            }
            this.offsetAnimator.setDuration(Math.min(i10, MAX_OFFSET_ANIMATION_DURATION));
            this.offsetAnimator.setIntValues(topBottomOffsetForScrollingSibling, i7);
            this.offsetAnimator.start();
        }

        private int calculateSnapOffset(int i7, int i10, int i11) {
            return i7 < (i10 + i11) / 2 ? i10 : i11;
        }

        private boolean canScrollChildren(CoordinatorLayout coordinatorLayout, T t9, View view) {
            return t9.hasScrollableChildren() && coordinatorLayout.getHeight() - view.getHeight() <= t9.getHeight();
        }

        private static boolean checkFlag(int i7, int i10) {
            return (i7 & i10) == i10;
        }

        private View findFirstScrollingChild(CoordinatorLayout coordinatorLayout) {
            int childCount = coordinatorLayout.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if ((childAt instanceof p) || (childAt instanceof ListView) || (childAt instanceof ScrollView)) {
                    return childAt;
                }
            }
            return null;
        }

        private static View getAppBarChildOnOffset(COUIAppBarLayout cOUIAppBarLayout, int i7) {
            int iAbs = Math.abs(i7);
            int childCount = cOUIAppBarLayout.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = cOUIAppBarLayout.getChildAt(i10);
                if (iAbs >= childAt.getTop() && iAbs <= childAt.getBottom()) {
                    return childAt;
                }
            }
            return null;
        }

        private int getChildIndexOnOffset(T t9, int i7) {
            int childCount = t9.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t9.getChildAt(i10);
                int top = childAt.getTop();
                int bottom = childAt.getBottom();
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (checkFlag(layoutParams.getScrollFlags(), 32)) {
                    top -= ((LinearLayout.LayoutParams) layoutParams).topMargin;
                    bottom += ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                }
                int i11 = -i7;
                if (top <= i11 && bottom >= i11) {
                    return i10;
                }
            }
            return -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private int getCurrentNestedScrollTargetOffset(View view) {
            if (view == 0) {
                return 0;
            }
            if (view instanceof d4.a) {
                return ((d4.a) view).getSnapNestedScrollOffset();
            }
            return view instanceof RecyclerView ? ((RecyclerView) view).computeVerticalScrollOffset() : view.getScrollY();
        }

        private int interpolateOffset(T t9, int i7) {
            int iAbs = Math.abs(i7);
            int childCount = t9.getChildCount();
            int topInset = 0;
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = t9.getChildAt(i10);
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
                            WeakHashMap weakHashMap = o0.f6329a;
                            topInset -= childAt.getMinimumHeight();
                        }
                    }
                    WeakHashMap weakHashMap2 = o0.f6329a;
                    if (childAt.getFitsSystemWindows()) {
                        topInset -= t9.getTopInset();
                    }
                    if (topInset <= 0) {
                        break;
                    }
                    float f2 = topInset;
                    return (childAt.getTop() + Math.round(scrollInterpolator.getInterpolation((iAbs - childAt.getTop()) / f2) * f2)) * Integer.signum(i7);
                }
            }
            return i7;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private boolean isNestedScrollTargetIdle(View view) {
            if (view == 0) {
                return false;
            }
            if (view instanceof d4.a) {
                return ((d4.a) view).isSnapNestedScrollIdle();
            }
            if (view instanceof RecyclerView) {
                return ((RecyclerView) view).getScrollState() == 0;
            }
            if (view instanceof AbsListView) {
                return view.getScrollY() == 0;
            }
            return (view instanceof ScrollView) && view.getScrollY() == 0;
        }

        private boolean shouldJumpElevationState(CoordinatorLayout coordinatorLayout, T t9) {
            ArrayList arrayListP = coordinatorLayout.p(t9);
            int size = arrayListP.size();
            for (int i7 = 0; i7 < size; i7++) {
                v.b bVar = ((v.e) ((View) arrayListP.get(i7)).getLayoutParams()).f9690a;
                if (bVar instanceof ScrollingViewBehavior) {
                    if (((ScrollingViewBehavior) bVar).getOverlayTop() != 0) {
                        return true;
                    }
                }
            }
            return false;
        }

        private void updateAccessibilityActions(CoordinatorLayout coordinatorLayout, T t9) {
            o0.g(coordinatorLayout, j0.b.f6396h.a());
            o0.h(coordinatorLayout, j0.b.f6397i.a());
            o0.e(coordinatorLayout, 0);
            View viewFindFirstScrollingChild = findFirstScrollingChild(coordinatorLayout);
            if (viewFindFirstScrollingChild == null || t9.getTotalScrollRange() == 0 || !(((v.e) viewFindFirstScrollingChild.getLayoutParams()).f9690a instanceof ScrollingViewBehavior)) {
                return;
            }
            addAccessibilityScrollActions(coordinatorLayout, t9, viewFindFirstScrollingChild);
        }

        /* JADX WARN: Code duplicated, block: B:13:0x0030  */
        private void updateAppBarLayoutDrawableState(CoordinatorLayout coordinatorLayout, T t9, int i7, int i10, boolean z10) {
            boolean z11 = true;
            View appBarChildOnOffset = getAppBarChildOnOffset(t9, i7);
            boolean zShouldLift = false;
            if (appBarChildOnOffset != null) {
                int scrollFlags = ((LayoutParams) appBarChildOnOffset.getLayoutParams()).getScrollFlags();
                if ((scrollFlags & 1) != 0) {
                    WeakHashMap weakHashMap = o0.f6329a;
                    int minimumHeight = appBarChildOnOffset.getMinimumHeight();
                    if (i10 > 0 && (scrollFlags & 12) != 0) {
                        if ((-i7) < (appBarChildOnOffset.getBottom() - minimumHeight) - t9.getTopInset()) {
                            z11 = false;
                        }
                        zShouldLift = z11;
                    } else if ((scrollFlags & 2) != 0) {
                        if ((-i7) < (appBarChildOnOffset.getBottom() - minimumHeight) - t9.getTopInset()) {
                            z11 = false;
                        }
                        zShouldLift = z11;
                    }
                }
            }
            if (t9.isLiftOnScroll()) {
                zShouldLift = t9.shouldLift(findFirstScrollingChild(coordinatorLayout));
            }
            boolean liftedState = t9.setLiftedState(zShouldLift);
            if (z10 || (liftedState && shouldJumpElevationState(coordinatorLayout, t9))) {
                t9.jumpDrawablesToCurrentState();
            }
        }

        public void animateOffsetTo(CoordinatorLayout coordinatorLayout, T t9, int i7, float f2) {
            int iAbs = Math.abs(getTopBottomOffsetForScrollingSibling() - i7);
            float fAbs = Math.abs(f2);
            animateOffsetWithDuration(coordinatorLayout, t9, i7, fAbs > 0.0f ? Math.round((iAbs / fAbs) * 1000.0f) * 3 : (int) (((iAbs / t9.getHeight()) + 1.0f) * 150.0f));
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getTopBottomOffsetForScrollingSibling() {
            return getTopAndBottomOffset() + this.offsetDelta;
        }

        public boolean isOffsetAnimatorRunning() {
            ValueAnimator valueAnimator = this.offsetAnimator;
            return valueAnimator != null && valueAnimator.isRunning();
        }

        public void prepareSnapListScrollCompensation(View view, int i7, int i10, int i11, int i12) {
        }

        public void restoreScrollState(SavedState savedState, boolean z10) {
            if (this.savedState == null || z10) {
                this.savedState = savedState;
            }
        }

        public SavedState saveScrollState(Parcelable parcelable, T t9) {
            int topAndBottomOffset = getTopAndBottomOffset();
            int childCount = t9.getChildCount();
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = t9.getChildAt(i7);
                int bottom = childAt.getBottom() + topAndBottomOffset;
                if (childAt.getTop() + topAndBottomOffset <= 0 && bottom >= 0) {
                    if (parcelable == null) {
                        parcelable = AbsSavedState.EMPTY_STATE;
                    }
                    SavedState savedState = new SavedState(parcelable);
                    boolean z10 = topAndBottomOffset == 0;
                    savedState.fullyExpanded = z10;
                    savedState.fullyScrolled = !z10 && (-topAndBottomOffset) >= t9.getTotalScrollRange();
                    savedState.firstVisibleChildIndex = i7;
                    WeakHashMap weakHashMap = o0.f6329a;
                    savedState.firstVisibleChildAtMinimumHeight = bottom == t9.getTopInset() + childAt.getMinimumHeight();
                    savedState.firstVisibleChildPercentageShown = bottom / childAt.getHeight();
                    return savedState;
                }
            }
            return null;
        }

        public void setDragCallback(BaseDragCallback baseDragCallback) {
            this.onDragCallback = baseDragCallback;
        }

        public void snapListScrollCompensationActive(boolean z10) {
        }

        public void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, T t9) {
            snapToChildIfNeeded(coordinatorLayout, t9, null);
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public boolean canDragView(T t9) {
            BaseDragCallback baseDragCallback = this.onDragCallback;
            if (baseDragCallback != null) {
                return baseDragCallback.canDrag(t9);
            }
            WeakReference<View> weakReference = this.lastNestedScrollingChildRef;
            if (weakReference == null) {
                return true;
            }
            View view = weakReference.get();
            return (view == null || !view.isShown() || view.canScrollVertically(-1)) ? false : true;
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getMaxDragOffset(T t9) {
            return -t9.getDownNestedScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int getScrollRangeForDragFling(T t9) {
            return t9.getTotalScrollRange();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public void onFlingFinished(CoordinatorLayout coordinatorLayout, T t9) {
            snapToChildIfNeeded(coordinatorLayout, t9);
            if (t9.isLiftOnScroll()) {
                t9.setLiftedState(t9.shouldLift(findFirstScrollingChild(coordinatorLayout)));
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, v.b
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, T t9, int i7) {
            int iRound;
            boolean zOnLayoutChild = super.onLayoutChild(coordinatorLayout, t9, i7);
            int pendingAction = t9.getPendingAction();
            SavedState savedState = this.savedState;
            if (savedState == null || (pendingAction & 8) != 0) {
                if (pendingAction != 0) {
                    boolean z10 = (pendingAction & 4) != 0;
                    if ((pendingAction & 2) != 0) {
                        int i10 = -t9.getUpNestedPreScrollRange();
                        if (z10) {
                            animateOffsetTo(coordinatorLayout, t9, i10, 0.0f);
                        } else {
                            setHeaderTopBottomOffset(coordinatorLayout, t9, i10);
                        }
                    } else if ((pendingAction & 1) != 0) {
                        if (z10) {
                            animateOffsetTo(coordinatorLayout, t9, 0, 0.0f);
                        } else {
                            setHeaderTopBottomOffset(coordinatorLayout, t9, 0);
                        }
                    }
                }
            } else if (savedState.fullyScrolled) {
                setHeaderTopBottomOffset(coordinatorLayout, t9, -t9.getTotalScrollRange());
            } else if (savedState.fullyExpanded) {
                setHeaderTopBottomOffset(coordinatorLayout, t9, 0);
            } else {
                View childAt = t9.getChildAt(savedState.firstVisibleChildIndex);
                int i11 = -childAt.getBottom();
                if (this.savedState.firstVisibleChildAtMinimumHeight) {
                    WeakHashMap weakHashMap = o0.f6329a;
                    iRound = t9.getTopInset() + childAt.getMinimumHeight() + i11;
                } else {
                    iRound = Math.round(childAt.getHeight() * this.savedState.firstVisibleChildPercentageShown) + i11;
                }
                setHeaderTopBottomOffset(coordinatorLayout, t9, iRound);
            }
            t9.resetPendingAction();
            this.savedState = null;
            setTopAndBottomOffset(t2.d.f(getTopAndBottomOffset(), -t9.getTotalScrollRange(), 0));
            updateAppBarLayoutDrawableState(coordinatorLayout, t9, getTopAndBottomOffset(), 0, true);
            t9.onOffsetChanged(getTopAndBottomOffset());
            updateAccessibilityActions(coordinatorLayout, t9);
            return zOnLayoutChild;
        }

        @Override // v.b
        public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, T t9, int i7, int i10, int i11, int i12) {
            if (((ViewGroup.MarginLayoutParams) ((v.e) t9.getLayoutParams())).height != -2) {
                return super.onMeasureChild(coordinatorLayout, (View) t9, i7, i10, i11, i12);
            }
            coordinatorLayout.x(t9, i7, i10, View.MeasureSpec.makeMeasureSpec(0, 0), i12);
            return true;
        }

        /* JADX WARN: Code duplicated, block: B:9:0x0023  */
        @Override // v.b
        public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, T t9, View view, int i7, int i10, int[] iArr, int i11) {
            T t10;
            int i12;
            int downNestedPreScrollRange;
            if (i10 == 0) {
                t10 = t9;
            } else {
                if (i10 < 0) {
                    i12 = -t9.getTotalScrollRange();
                    downNestedPreScrollRange = t9.getDownNestedPreScrollRange() + i12;
                } else {
                    i12 = -t9.getUpNestedPreScrollRange();
                    downNestedPreScrollRange = 0;
                }
                int i13 = i12;
                int i14 = downNestedPreScrollRange;
                if (i13 != i14) {
                    t10 = t9;
                    scroll(coordinatorLayout, t10, i10, i13, i14, 0);
                } else {
                    t10 = t9;
                }
            }
            if (t10.isLiftOnScroll()) {
                t10.setLiftedState(t10.shouldLift(view));
            }
        }

        @Override // v.b
        public void onNestedScroll(CoordinatorLayout coordinatorLayout, T t9, View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
            if (i12 < 0) {
                iArr[1] = scroll(coordinatorLayout, t9, i12, -t9.getDownNestedScrollRange(), 0, 0);
            }
            if (i12 == 0) {
                updateAccessibilityActions(coordinatorLayout, t9);
            }
        }

        @Override // v.b
        public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, T t9, Parcelable parcelable) {
            if (parcelable instanceof SavedState) {
                restoreScrollState((SavedState) parcelable, true);
                super.onRestoreInstanceState(coordinatorLayout, (View) t9, this.savedState.getSuperState());
            } else {
                super.onRestoreInstanceState(coordinatorLayout, (View) t9, parcelable);
                this.savedState = null;
            }
        }

        @Override // v.b
        public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, T t9) {
            Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(coordinatorLayout, (View) t9);
            SavedState savedStateSaveScrollState = saveScrollState(parcelableOnSaveInstanceState, t9);
            return savedStateSaveScrollState == null ? parcelableOnSaveInstanceState : savedStateSaveScrollState;
        }

        @Override // v.b
        public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, T t9, View view, View view2, int i7, int i10) {
            ValueAnimator valueAnimator;
            boolean z10 = (i7 & 2) != 0 && (t9.isLiftOnScroll() || canScrollChildren(coordinatorLayout, t9, view));
            if (z10 && (valueAnimator = this.offsetAnimator) != null) {
                valueAnimator.cancel();
            }
            this.lastNestedScrollingChildRef = null;
            this.lastStartedType = i10;
            return z10;
        }

        @Override // v.b
        public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, T t9, View view, int i7) {
            if (this.lastStartedType == 0 || i7 == 1) {
                snapToChildIfNeeded(coordinatorLayout, t9, view);
                if (t9.isLiftOnScroll()) {
                    t9.setLiftedState(t9.shouldLift(view));
                }
            }
            this.lastNestedScrollingChildRef = new WeakReference<>(view);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior
        public int setHeaderTopBottomOffset(CoordinatorLayout coordinatorLayout, T t9, int i7, int i10, int i11) {
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling();
            int i12 = 0;
            if (i10 == 0 || topBottomOffsetForScrollingSibling < i10 || topBottomOffsetForScrollingSibling > i11) {
                this.offsetDelta = 0;
            } else {
                int iF = t2.d.f(i7, i10, i11);
                if (topBottomOffsetForScrollingSibling != iF) {
                    int iInterpolateOffset = t9.hasChildWithInterpolator() ? interpolateOffset(t9, iF) : iF;
                    boolean topAndBottomOffset = setTopAndBottomOffset(iInterpolateOffset);
                    int i13 = topBottomOffsetForScrollingSibling - iF;
                    this.offsetDelta = iF - iInterpolateOffset;
                    if (topAndBottomOffset) {
                        while (i12 < t9.getChildCount()) {
                            LayoutParams layoutParams = (LayoutParams) t9.getChildAt(i12).getLayoutParams();
                            ChildScrollEffect scrollEffect = layoutParams.getScrollEffect();
                            if (scrollEffect != null && (layoutParams.getScrollFlags() & 1) != 0) {
                                scrollEffect.onOffsetChanged(t9, t9.getChildAt(i12), getTopAndBottomOffset());
                            }
                            i12++;
                        }
                    }
                    if (!topAndBottomOffset && t9.hasChildWithInterpolator()) {
                        coordinatorLayout.m(t9);
                    }
                    t9.onOffsetChanged(getTopAndBottomOffset());
                    updateAppBarLayoutDrawableState(coordinatorLayout, t9, iF, iF < topBottomOffsetForScrollingSibling ? -1 : 1, false);
                    i12 = i13;
                }
            }
            updateAccessibilityActions(coordinatorLayout, t9);
            return i12;
        }

        public void snapToChildIfNeeded(CoordinatorLayout coordinatorLayout, T t9, View view) {
            BaseBehavior<T> baseBehavior;
            int paddingTop = t9.getPaddingTop() + t9.getTopInset();
            int topBottomOffsetForScrollingSibling = getTopBottomOffsetForScrollingSibling() - paddingTop;
            int childIndexOnOffset = getChildIndexOnOffset(t9, topBottomOffsetForScrollingSibling);
            if (childIndexOnOffset >= 0) {
                View childAt = t9.getChildAt(childIndexOnOffset);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int scrollFlags = layoutParams.getScrollFlags();
                if ((scrollFlags & 17) == 17) {
                    int topInset = -childAt.getTop();
                    int minimumHeight = -childAt.getBottom();
                    if (childIndexOnOffset == 0) {
                        WeakHashMap weakHashMap = o0.f6329a;
                        if (t9.getFitsSystemWindows() && childAt.getFitsSystemWindows()) {
                            topInset -= t9.getTopInset();
                        }
                    }
                    if (checkFlag(scrollFlags, 2)) {
                        WeakHashMap weakHashMap2 = o0.f6329a;
                        minimumHeight += childAt.getMinimumHeight();
                    } else if (checkFlag(scrollFlags, 5)) {
                        WeakHashMap weakHashMap3 = o0.f6329a;
                        int minimumHeight2 = childAt.getMinimumHeight() + minimumHeight;
                        if (topBottomOffsetForScrollingSibling < minimumHeight2) {
                            topInset = minimumHeight2;
                        } else {
                            minimumHeight = minimumHeight2;
                        }
                    }
                    if (checkFlag(scrollFlags, 32)) {
                        topInset += ((LinearLayout.LayoutParams) layoutParams).topMargin;
                        minimumHeight -= ((LinearLayout.LayoutParams) layoutParams).bottomMargin;
                    }
                    int iF = t2.d.f(calculateSnapOffset(topBottomOffsetForScrollingSibling, minimumHeight, topInset) + paddingTop, -t9.getTotalScrollRange(), 0);
                    int topBottomOffsetForScrollingSibling2 = getTopBottomOffsetForScrollingSibling();
                    if (view == null || iF <= topBottomOffsetForScrollingSibling2 || iF != 0 || !isNestedScrollTargetIdle(view)) {
                        baseBehavior = this;
                        baseBehavior.snapListScrollCompensationActive(false);
                    } else {
                        int currentNestedScrollTargetOffset = getCurrentNestedScrollTargetOffset(view);
                        snapListScrollCompensationActive(true);
                        baseBehavior = this;
                        baseBehavior.prepareSnapListScrollCompensation(view, topBottomOffsetForScrollingSibling2, iF, currentNestedScrollTargetOffset, iF);
                    }
                    baseBehavior.animateOffsetTo(coordinatorLayout, t9, iF, 0.0f);
                }
            }
        }

        public static class SavedState extends AbsSavedState {
            public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior.SavedState.1
                @Override // android.os.Parcelable.Creator
                public SavedState[] newArray(int i7) {
                    return new SavedState[i7];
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
            public void writeToParcel(Parcel parcel, int i7) {
                super.writeToParcel(parcel, i7);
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
        void onOffsetChanged(T t9, int i7);
    }

    public static class Behavior extends BaseBehavior<COUIAppBarLayout> {

        public static abstract class DragCallback extends BaseBehavior.BaseDragCallback<COUIAppBarLayout> {
        }

        public Behavior() {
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
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, v.b
        public /* bridge */ /* synthetic */ boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(coordinatorLayout, view, motionEvent);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7) {
            return super.onLayoutChild(coordinatorLayout, cOUIAppBarLayout, i7);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, int i7, int i10, int i11, int i12) {
            return super.onMeasureChild(coordinatorLayout, cOUIAppBarLayout, i7, i10, i11, i12);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedPreScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7, int i10, int[] iArr, int i11) {
            super.onNestedPreScroll(coordinatorLayout, cOUIAppBarLayout, view, i7, i10, iArr, i11);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
            super.onNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i7, i10, i11, i12, i13, iArr);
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
        public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, View view2, int i7, int i10) {
            return super.onStartNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, view2, i7, i10);
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseBehavior
        public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, COUIAppBarLayout cOUIAppBarLayout, View view, int i7) {
            super.onStopNestedScroll(coordinatorLayout, cOUIAppBarLayout, view, i7);
        }

        @Override // com.google.android.material.appbar.COUIHeaderBehavior, v.b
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
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i7) {
            return super.setLeftAndRightOffset(i7);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i7) {
            return super.setTopAndBottomOffset(i7);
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
        public abstract void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f2);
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
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, View view, float f2) {
            updateRelativeRect(this.relativeRect, cOUIAppBarLayout, view);
            float fAbs = this.relativeRect.top - Math.abs(f2);
            if (fAbs > 0.0f) {
                WeakHashMap weakHashMap = o0.f6329a;
                view.setClipBounds(null);
                view.setTranslationY(0.0f);
                return;
            }
            float fE = 1.0f - t2.d.e(Math.abs(fAbs / this.relativeRect.height()), 0.0f, 1.0f);
            float fHeight = (-fAbs) - ((this.relativeRect.height() * COMPRESS_DISTANCE_FACTOR) * (1.0f - (fE * fE)));
            view.setTranslationY(fHeight);
            view.getDrawingRect(this.ghostRect);
            this.ghostRect.offset(0, (int) (-fHeight));
            Rect rect = this.ghostRect;
            WeakHashMap weakHashMap2 = o0.f6329a;
            view.setClipBounds(rect);
        }
    }

    public interface LiftOnScrollListener {
        void onUpdate(float f2, int i7);
    }

    public interface OnOffsetChangedListener extends BaseOnOffsetChangedListener<COUIAppBarLayout> {
        @Override // com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i7);
    }

    public static class ScrollingViewBehavior extends COUIHeaderScrollingViewBehavior {
        public ScrollingViewBehavior() {
        }

        private static int getAppBarLayoutOffset(COUIAppBarLayout cOUIAppBarLayout) {
            v.b bVar = ((v.e) cOUIAppBarLayout.getLayoutParams()).f9690a;
            if (bVar instanceof BaseBehavior) {
                return ((BaseBehavior) bVar).getTopBottomOffsetForScrollingSibling();
            }
            return 0;
        }

        private void offsetChildAsNeeded(View view, View view2) {
            v.b bVar = ((v.e) view2.getLayoutParams()).f9690a;
            if (bVar instanceof BaseBehavior) {
                int bottom = ((((BaseBehavior) bVar).offsetDelta + (view2.getBottom() - view.getTop())) + getVerticalLayoutGap()) - getOverlapPixelsForOffset(view2);
                WeakHashMap weakHashMap = o0.f6329a;
                view.offsetTopAndBottom(bottom);
            }
        }

        private void updateLiftedStateIfNeeded(View view, View view2) {
            if (view2 instanceof COUIAppBarLayout) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view2;
                if (cOUIAppBarLayout.isLiftOnScroll()) {
                    cOUIAppBarLayout.setLiftedState(cOUIAppBarLayout.shouldLift(view));
                }
            }
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public /* bridge */ /* synthetic */ View findFirstDependency(List list) {
            return findFirstDependency((List<View>) list);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getLeftAndRightOffset() {
            return super.getLeftAndRightOffset();
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public float getOverlapRatioForOffset(View view) {
            int i7;
            if (view instanceof COUIAppBarLayout) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) view;
                int totalScrollRange = cOUIAppBarLayout.getTotalScrollRange();
                int downNestedPreScrollRange = cOUIAppBarLayout.getDownNestedPreScrollRange();
                int appBarLayoutOffset = getAppBarLayoutOffset(cOUIAppBarLayout);
                if ((downNestedPreScrollRange == 0 || totalScrollRange + appBarLayoutOffset > downNestedPreScrollRange) && (i7 = totalScrollRange - downNestedPreScrollRange) != 0) {
                    return (appBarLayoutOffset / i7) + 1.0f;
                }
            }
            return 0.0f;
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public int getScrollRange(View view) {
            return view instanceof COUIAppBarLayout ? ((COUIAppBarLayout) view).getTotalScrollRange() : super.getScrollRange(view);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ int getTopAndBottomOffset() {
            return super.getTopAndBottomOffset();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isHorizontalOffsetEnabled() {
            return super.isHorizontalOffsetEnabled();
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean isVerticalOffsetEnabled() {
            return super.isVerticalOffsetEnabled();
        }

        @Override // v.b
        public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
            return view2 instanceof COUIAppBarLayout;
        }

        @Override // v.b
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
            offsetChildAsNeeded(view, view2);
            updateLiftedStateIfNeeded(view, view2);
            return false;
        }

        @Override // v.b
        public void onDependentViewRemoved(CoordinatorLayout coordinatorLayout, View view, View view2) {
            if (view2 instanceof COUIAppBarLayout) {
                o0.g(coordinatorLayout, j0.b.f6396h.a());
                o0.h(coordinatorLayout, j0.b.f6397i.a());
                o0.e(coordinatorLayout, 0);
            }
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior, v.b
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i7) {
            return super.onLayoutChild(coordinatorLayout, view, i7);
        }

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior, v.b
        public /* bridge */ /* synthetic */ boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i7, int i10, int i11, int i12) {
            return super.onMeasureChild(coordinatorLayout, view, i7, i10, i11, i12);
        }

        @Override // v.b
        public boolean onRequestChildRectangleOnScreen(CoordinatorLayout coordinatorLayout, View view, Rect rect, boolean z10) {
            COUIAppBarLayout cOUIAppBarLayoutFindFirstDependency = findFirstDependency((List<View>) coordinatorLayout.o(view));
            if (cOUIAppBarLayoutFindFirstDependency != null) {
                rect.offset(view.getLeft(), view.getTop());
                Rect rect2 = this.tempRect1;
                rect2.set(0, 0, coordinatorLayout.getWidth(), coordinatorLayout.getHeight());
                if (!rect2.contains(rect)) {
                    cOUIAppBarLayoutFindFirstDependency.setExpanded(false, !z10);
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ void setHorizontalOffsetEnabled(boolean z10) {
            super.setHorizontalOffsetEnabled(z10);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setLeftAndRightOffset(int i7) {
            return super.setLeftAndRightOffset(i7);
        }

        @Override // com.google.android.material.appbar.COUIViewOffsetBehavior
        public /* bridge */ /* synthetic */ boolean setTopAndBottomOffset(int i7) {
            return super.setTopAndBottomOffset(i7);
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

        @Override // com.google.android.material.appbar.COUIHeaderScrollingViewBehavior
        public COUIAppBarLayout findFirstDependency(List<View> list) {
            int size = list.size();
            for (int i7 = 0; i7 < size; i7++) {
                View view = list.get(i7);
                if (view instanceof COUIAppBarLayout) {
                    return (COUIAppBarLayout) view;
                }
            }
            return null;
        }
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
        int i7;
        if (this.liftOnScrollTargetView == null && (i7 = this.liftOnScrollTargetViewId) != -1) {
            View viewFindViewById = view != null ? view.findViewById(i7) : null;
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
        for (int i7 = 0; i7 < childCount; i7++) {
            if (((LayoutParams) getChildAt(i7).getLayoutParams()).isCollapsible()) {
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
        if (getChildCount() > 0) {
            View childAt = getChildAt(0);
            if (childAt.getVisibility() != 8) {
                WeakHashMap weakHashMap = o0.f6329a;
                if (!childAt.getFitsSystemWindows()) {
                    return true;
                }
            }
        }
        return false;
    }

    private void startLiftOnScrollElevationOverlayAnimation(final h hVar, boolean z10) {
        float dimension = getResources().getDimension(R$dimen.design_appbar_elevation);
        float f2 = z10 ? 0.0f : dimension;
        if (!z10) {
            dimension = 0.0f;
        }
        ValueAnimator valueAnimator = this.elevationOverlayAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, dimension);
        this.elevationOverlayAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(getResources().getInteger(R$integer.app_bar_elevation_anim_duration));
        this.elevationOverlayAnimator.setInterpolator(c6.a.f2692a);
        this.elevationOverlayAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUIAppBarLayout.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                hVar.k(fFloatValue);
                if (COUIAppBarLayout.this.statusBarForeground instanceof h) {
                    ((h) COUIAppBarLayout.this.statusBarForeground).k(fFloatValue);
                }
                Iterator it = COUIAppBarLayout.this.liftOnScrollListeners.iterator();
                while (it.hasNext()) {
                    ((LiftOnScrollListener) it.next()).onUpdate(fFloatValue, hVar.f10083u);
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

    @Override // v.a
    public v.b getBehavior() {
        Behavior behavior = new Behavior();
        this.behavior = behavior;
        return behavior;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0047  */
    /* JADX WARN: Code duplicated, block: B:20:0x004f  */
    public int getDownNestedPreScrollRange() {
        int iMin;
        int minimumHeight;
        int i7 = this.downPreScrollRange;
        if (i7 != -1) {
            return i7;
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
                    WeakHashMap weakHashMap = o0.f6329a;
                    minimumHeight = childAt.getMinimumHeight();
                } else {
                    if ((i11 & 2) != 0) {
                        WeakHashMap weakHashMap2 = o0.f6329a;
                        minimumHeight = measuredHeight - childAt.getMinimumHeight();
                    } else {
                        iMin = i12 + measuredHeight;
                    }
                    if (childCount == 0) {
                        WeakHashMap weakHashMap3 = o0.f6329a;
                        if (childAt.getFitsSystemWindows()) {
                            iMin = Math.min(iMin, measuredHeight - getTopInset());
                        }
                    }
                    i10 += iMin;
                }
                iMin = minimumHeight + i12;
                if (childCount == 0) {
                    WeakHashMap weakHashMap4 = o0.f6329a;
                    if (childAt.getFitsSystemWindows()) {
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
        int i7 = this.downScrollRange;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + childAt.getMeasuredHeight();
            int i11 = layoutParams.scrollFlags;
            if ((i11 & 1) == 0) {
                break;
            }
            minimumHeight += measuredHeight;
            if ((i11 & 2) != 0) {
                WeakHashMap weakHashMap = o0.f6329a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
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
        WeakHashMap weakHashMap = o0.f6329a;
        int minimumHeight = getMinimumHeight();
        if (minimumHeight == 0) {
            int childCount = getChildCount();
            minimumHeight = childCount >= 1 ? getChildAt(childCount - 1).getMinimumHeight() : 0;
            if (minimumHeight == 0) {
                return getHeight() / 3;
            }
        }
        return (minimumHeight * 2) + topInset;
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
        i1 i1Var = this.lastInsets;
        if (i1Var != null) {
            return i1Var.d();
        }
        return 0;
    }

    public final int getTotalScrollRange() {
        int i7 = this.totalScrollRange;
        if (i7 != -1) {
            return i7;
        }
        int childCount = getChildCount();
        int minimumHeight = 0;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = getChildAt(i10);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            int measuredHeight = childAt.getMeasuredHeight();
            int i11 = layoutParams.scrollFlags;
            if ((i11 & 1) == 0) {
                break;
            }
            int topInset = measuredHeight + ((LinearLayout.LayoutParams) layoutParams).topMargin + ((LinearLayout.LayoutParams) layoutParams).bottomMargin + minimumHeight;
            if (i10 == 0) {
                WeakHashMap weakHashMap = o0.f6329a;
                if (childAt.getFitsSystemWindows()) {
                    topInset -= getTopInset();
                }
            }
            minimumHeight = topInset;
            if ((i11 & 2) != 0) {
                WeakHashMap weakHashMap2 = o0.f6329a;
                minimumHeight -= childAt.getMinimumHeight();
                break;
            }
        }
        int iMax = Math.max(0, minimumHeight);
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

    public void loadExpandableContent(int i7) {
        clearExpandableContent();
        View viewInflate = LayoutInflater.from(getContext()).inflate(i7, (ViewGroup) this, false);
        this.mExpandableContent = viewInflate;
        addView(viewInflate);
        this.mHasExpandableArea = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        t2.d.v(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i7) {
        if (this.tmpStatesArray == null) {
            this.tmpStatesArray = new int[4];
        }
        int[] iArr = this.tmpStatesArray;
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i7 + iArr.length);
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
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        boolean z11 = true;
        super.onLayout(z10, i7, i10, i11, i12);
        WeakHashMap weakHashMap = o0.f6329a;
        if (getFitsSystemWindows() && shouldOffsetFirstChild()) {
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
    public void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        int mode = View.MeasureSpec.getMode(i10);
        if (mode != 1073741824) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (getFitsSystemWindows() && shouldOffsetFirstChild()) {
                int measuredHeight = getMeasuredHeight();
                if (mode == Integer.MIN_VALUE) {
                    measuredHeight = t2.d.f(getTopInset() + getMeasuredHeight(), 0, View.MeasureSpec.getSize(i10));
                } else if (mode == 0) {
                    measuredHeight += getTopInset();
                }
                setMeasuredDimension(getMeasuredWidth(), measuredHeight);
            }
        }
        invalidateScrollRanges();
    }

    public void onOffsetChanged(int i7) {
        this.currentOffset = i7;
        if (!willNotDraw()) {
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
        }
        List<BaseOnOffsetChangedListener> list = this.listeners;
        if (list != null) {
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                BaseOnOffsetChangedListener baseOnOffsetChangedListener = this.listeners.get(i10);
                if (baseOnOffsetChangedListener != null) {
                    baseOnOffsetChangedListener.onOffsetChanged(this, i7);
                }
            }
        }
    }

    public i1 onWindowInsetChanged(i1 i1Var) {
        WeakHashMap weakHashMap = o0.f6329a;
        i1 i1Var2 = getFitsSystemWindows() ? i1Var : null;
        if (!Objects.equals(this.lastInsets, i1Var2)) {
            this.lastInsets = i1Var2;
            updateWillNotDraw();
            requestLayout();
        }
        return i1Var;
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
    public void setElevation(float f2) {
        super.setElevation(f2);
        t2.d.s(this, f2);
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
        WeakHashMap weakHashMap = o0.f6329a;
        setExpanded(z10, isLaidOut());
    }

    public void setGradientBlurEnabled(boolean z10) {
        if (this.mGradientBlurEnabled == z10) {
            return;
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

    public void setLiftOnScrollTargetViewId(int i7) {
        this.liftOnScrollTargetViewId = i7;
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

    @Override // android.widget.LinearLayout
    public void setOrientation(int i7) {
        if (i7 != 1) {
            throw new IllegalArgumentException("AppBarLayout is always vertical and does not support horizontal orientation");
        }
        super.setOrientation(i7);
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
                WeakHashMap weakHashMap = o0.f6329a;
                b0.b.b(drawable3, getLayoutDirection());
                this.statusBarForeground.setVisible(getVisibility() == 0, false);
                this.statusBarForeground.setCallback(this);
            }
            updateWillNotDraw();
            WeakHashMap weakHashMap2 = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarForegroundColor(int i7) {
        setStatusBarForeground(new ColorDrawable(i7));
    }

    public void setStatusBarForegroundResource(int i7) {
        setStatusBarForeground(pa.e.n(getContext(), i7));
    }

    @Deprecated
    public void setTargetElevation(float f2) {
        ViewUtilsLollipop.setDefaultAppBarLayoutStateListAnimator(this, f2);
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z10 = i7 == 0;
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
        if (view != null) {
            return view.canScrollVertically(-1) || view.getScrollY() > 0;
        }
        return false;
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
        if (!this.liftOnScroll || !(getBackground() instanceof h)) {
            return true;
        }
        startLiftOnScrollElevationOverlayAnimation((h) getBackground(), z10);
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUIAppBarLayout(Context context, AttributeSet attributeSet, int i7) {
        int i10 = DEF_STYLE_RES;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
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
        ViewUtilsLollipop.setStateListAnimatorFromAttrs(this, attributeSet, i7, i10);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, R$styleable.AppBarLayout, i7, i10, new int[0]);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R$styleable.AppBarLayout_android_background);
        WeakHashMap weakHashMap = o0.f6329a;
        setBackground(drawable);
        if (getBackground() instanceof ColorDrawable) {
            ColorDrawable colorDrawable = (ColorDrawable) getBackground();
            h hVar = new h();
            hVar.l(ColorStateList.valueOf(colorDrawable.getColor()));
            hVar.j(context2);
            setBackground(hVar);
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
        f0.u(this, new u() { // from class: com.google.android.material.appbar.COUIAppBarLayout.1
            @Override // i0.u
            public i1 onApplyWindowInsets(View view, i1 i1Var) {
                return COUIAppBarLayout.this.onWindowInsetChanged(i1Var);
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
            int i7 = R$styleable.AppBarLayout_Layout_layout_scrollInterpolator;
            if (typedArrayObtainStyledAttributes.hasValue(i7)) {
                this.scrollInterpolator = AnimationUtils.loadInterpolator(context, typedArrayObtainStyledAttributes.getResourceId(i7, 0));
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        private ChildScrollEffect createScrollEffectFromInt(int i7) {
            if (i7 != 1) {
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
            int i7 = this.scrollFlags;
            return (i7 & 1) == 1 && (i7 & 10) != 0;
        }

        public void setScrollEffect(ChildScrollEffect childScrollEffect) {
            this.scrollEffect = childScrollEffect;
        }

        public void setScrollFlags(int i7) {
            this.scrollFlags = i7;
        }

        public void setScrollInterpolator(Interpolator interpolator) {
            this.scrollInterpolator = interpolator;
        }

        public LayoutParams(int i7, int i10) {
            super(i7, i10);
            this.scrollFlags = 1;
        }

        public LayoutParams(int i7, int i10, float f2) {
            super(i7, i10, f2);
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
