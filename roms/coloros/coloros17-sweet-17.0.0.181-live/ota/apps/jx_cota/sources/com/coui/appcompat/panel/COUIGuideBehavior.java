package com.coui.appcompat.panel;

import android.R;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import i0.f0;
import i0.o0;
import j0.j;
import j0.r;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import o0.e;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import w6.h;
import w6.m;

/* JADX INFO: loaded from: classes.dex */
public class COUIGuideBehavior<V extends View> extends BottomSheetBehavior<V> {
    private static final int CORNER_ANIMATION_DURATION = 500;
    private static final int DEF_STYLE_RES = R$style.Widget_Design_BottomSheet_Modal;
    private static final float HIDE_FRICTION = 0.1f;
    private static final float HIDE_THRESHOLD = 0.5f;
    public static final int PEEK_HEIGHT_AUTO = -1;
    public static final int SAVE_ALL = -1;
    public static final int SAVE_FIT_TO_CONTENTS = 2;
    public static final int SAVE_HIDEABLE = 4;
    public static final int SAVE_NONE = 0;
    public static final int SAVE_PEEK_HEIGHT = 1;
    public static final int SAVE_SKIP_COLLAPSED = 8;
    private static final int SIGNIFICANT_VEL_THRESHOLD = 500;
    public static final int STATE_COLLAPSED = 4;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_EXPANDED = 3;
    public static final int STATE_HALF_EXPANDED = 6;
    public static final int STATE_HIDDEN = 5;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "BottomSheetBehavior";
    private static final int VERTICAL_SLIDING_PARAMETER_THRESHOLD = 2;
    int activePointerId;
    private final ArrayList<COUIBottomSheetCallback> callbacks;
    int collapsedOffset;
    private final o0.d dragCallback;
    private boolean draggable;
    float elevation;
    int expandedOffset;
    private boolean fitToContents;
    int fitToContentsOffset;
    private boolean gestureInsetBottomIgnored;
    int halfExpandedOffset;
    float halfExpandedRatio;
    boolean hideable;
    private boolean ignoreEvents;
    private Map<View, Integer> importantForAccessibilityMap;
    private int initialX;
    private int initialY;
    private ValueAnimator interpolatorAnimator;
    private boolean isShapeExpanded;
    private int lastNestedScrollDy;
    COUIPanelDragListener mCOUIPanelDragListener;
    private boolean mCanHideKeyboard;
    private boolean mIsIgnoreExpandedOffsetChange;
    private COUIPanelPullUpListener mPullUpListener;
    private h materialShapeDrawable;
    private float maximumVelocity;
    private boolean nestedScrolled;
    WeakReference<View> nestedScrollingChildRef;
    int parentHeight;
    int parentWidth;
    private int peekHeight;
    private boolean peekHeightAuto;
    private int peekHeightMin;
    private int saveFlags;
    private COUIGuideBehavior<V>.SettleRunnable settleRunnable;
    private m shapeAppearanceModelDefault;
    private boolean shapeThemingEnabled;
    private boolean skipCollapsed;
    int state;
    boolean touchingScrollingChild;
    private boolean updateImportantForAccessibilityOnSiblings;
    private VelocityTracker velocityTracker;
    e viewDragHelper;
    WeakReference<V> viewRef;

    public static abstract class COUIBottomSheetCallback {
        public abstract void onSlide(View view, float f2);

        public abstract void onStateChanged(View view, int i7);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SaveFlags {
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.SavedState.1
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
                return new SavedState(parcel, (ClassLoader) null);
            }
        };
        boolean fitToContents;
        boolean hideable;
        int peekHeight;
        boolean skipCollapsed;
        final int state;

        public SavedState(Parcel parcel) {
            this(parcel, (ClassLoader) null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeInt(this.state);
            parcel.writeInt(this.peekHeight);
            parcel.writeInt(this.fitToContents ? 1 : 0);
            parcel.writeInt(this.hideable ? 1 : 0);
            parcel.writeInt(this.skipCollapsed ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.state = parcel.readInt();
            this.peekHeight = parcel.readInt();
            this.fitToContents = parcel.readInt() == 1;
            this.hideable = parcel.readInt() == 1;
            this.skipCollapsed = parcel.readInt() == 1;
        }

        public SavedState(Parcelable parcelable, COUIGuideBehavior<?> cOUIGuideBehavior) {
            super(parcelable);
            this.state = cOUIGuideBehavior.state;
            this.peekHeight = ((COUIGuideBehavior) cOUIGuideBehavior).peekHeight;
            this.fitToContents = ((COUIGuideBehavior) cOUIGuideBehavior).fitToContents;
            this.hideable = cOUIGuideBehavior.hideable;
            this.skipCollapsed = ((COUIGuideBehavior) cOUIGuideBehavior).skipCollapsed;
        }

        @Deprecated
        public SavedState(Parcelable parcelable, int i7) {
            super(parcelable);
            this.state = i7;
        }
    }

    public class SettleRunnable implements Runnable {
        private boolean isPosted;
        int targetState;
        private final View view;

        public SettleRunnable(View view, int i7) {
            this.view = view;
            this.targetState = i7;
        }

        @Override // java.lang.Runnable
        public void run() {
            e eVar = COUIGuideBehavior.this.viewDragHelper;
            if (eVar == null || !eVar.h()) {
                COUIGuideBehavior.this.setStateInternal(this.targetState);
            } else {
                View view = this.view;
                WeakHashMap weakHashMap = o0.f6329a;
                view.postOnAnimation(this);
            }
            this.isPosted = false;
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
    }

    public COUIGuideBehavior() {
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.settleRunnable = null;
        this.halfExpandedRatio = HIDE_THRESHOLD;
        this.elevation = -1.0f;
        this.draggable = true;
        this.state = 4;
        this.callbacks = new ArrayList<>();
        this.dragCallback = new o0.d() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.3
            private boolean releasedLow(View view) {
                int top = view.getTop();
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return top > (cOUIGuideBehavior.getExpandedOffset() + cOUIGuideBehavior.parentHeight) / 2;
            }

            @Override // o0.d
            public int clampViewPositionHorizontal(View view, int i7, int i10) {
                return view.getLeft();
            }

            @Override // o0.d
            public int clampViewPositionVertical(View view, int i7, int i10) {
                int iOnDragging;
                int i11;
                if (COUIGuideBehavior.this.mPullUpListener == null || ((i11 = COUIGuideBehavior.this.state) != 3 && (i11 != 1 || view.getTop() > COUIGuideBehavior.this.getExpandedOffset()))) {
                    iOnDragging = 0;
                } else {
                    COUIGuideBehavior.this.mIsIgnoreExpandedOffsetChange = true;
                    iOnDragging = COUIGuideBehavior.this.mPullUpListener.onDragging(i10, COUIGuideBehavior.this.getExpandedOffset());
                }
                int expandedOffset = COUIGuideBehavior.this.getExpandedOffset() - iOnDragging;
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return t2.d.f(i7, expandedOffset, cOUIGuideBehavior.hideable ? cOUIGuideBehavior.parentHeight : cOUIGuideBehavior.collapsedOffset);
            }

            @Override // o0.d
            public int getViewVerticalDragRange(View view) {
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return cOUIGuideBehavior.hideable ? cOUIGuideBehavior.parentHeight : cOUIGuideBehavior.collapsedOffset;
            }

            @Override // o0.d
            public void onViewDragStateChanged(int i7) {
                if (i7 == 1 && COUIGuideBehavior.this.draggable) {
                    COUIGuideBehavior.this.setStateInternal(1);
                }
            }

            @Override // o0.d
            public void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
                COUIGuideBehavior.this.dispatchOnSlide(i10);
            }

            @Override // o0.d
            public void onViewReleased(View view, float f2, float f10) {
                int i7;
                if (COUIGuideBehavior.this.mPullUpListener != null && COUIGuideBehavior.this.parentHeight - view.getHeight() < COUIGuideBehavior.this.getExpandedOffset() && view.getTop() < COUIGuideBehavior.this.getExpandedOffset()) {
                    COUIGuideBehavior.this.mPullUpListener.onReleased(COUIGuideBehavior.this.getExpandedOffset());
                    return;
                }
                int i10 = 6;
                if (f10 < 0.0f) {
                    if (COUIGuideBehavior.this.fitToContents) {
                        i7 = COUIGuideBehavior.this.fitToContentsOffset;
                    } else {
                        int top = view.getTop();
                        COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                        int i11 = cOUIGuideBehavior.halfExpandedOffset;
                        if (top > i11) {
                            i7 = i11;
                        } else {
                            i7 = cOUIGuideBehavior.expandedOffset;
                        }
                    }
                    i10 = 3;
                } else {
                    COUIGuideBehavior cOUIGuideBehavior2 = COUIGuideBehavior.this;
                    if (cOUIGuideBehavior2.hideable && cOUIGuideBehavior2.shouldHide(view, f10)) {
                        COUIPanelDragListener cOUIPanelDragListener = COUIGuideBehavior.this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener != null && cOUIPanelDragListener.onDragWhileEditing()) {
                            COUIGuideBehavior cOUIGuideBehavior3 = COUIGuideBehavior.this;
                            int i12 = cOUIGuideBehavior3.fitToContentsOffset;
                            cOUIGuideBehavior3.mCanHideKeyboard = false;
                            i7 = i12;
                        } else if ((Math.abs(f2) < Math.abs(f10) && f10 > 500.0f) || releasedLow(view)) {
                            COUIGuideBehavior cOUIGuideBehavior4 = COUIGuideBehavior.this;
                            int i13 = cOUIGuideBehavior4.parentHeight;
                            cOUIGuideBehavior4.mCanHideKeyboard = true;
                            i10 = 5;
                            i7 = i13;
                        } else if (COUIGuideBehavior.this.fitToContents) {
                            i7 = COUIGuideBehavior.this.fitToContentsOffset;
                        } else if (Math.abs(view.getTop() - COUIGuideBehavior.this.expandedOffset) < Math.abs(view.getTop() - COUIGuideBehavior.this.halfExpandedOffset)) {
                            i7 = COUIGuideBehavior.this.expandedOffset;
                        } else {
                            i7 = COUIGuideBehavior.this.halfExpandedOffset;
                        }
                        i10 = 3;
                    } else if (f10 == 0.0f || Math.abs(f2) > Math.abs(f10)) {
                        int top2 = view.getTop();
                        if (!COUIGuideBehavior.this.fitToContents) {
                            COUIGuideBehavior cOUIGuideBehavior5 = COUIGuideBehavior.this;
                            int i14 = cOUIGuideBehavior5.halfExpandedOffset;
                            if (top2 < i14) {
                                if (top2 < Math.abs(top2 - cOUIGuideBehavior5.collapsedOffset)) {
                                    i7 = COUIGuideBehavior.this.expandedOffset;
                                    i10 = 3;
                                } else {
                                    i7 = COUIGuideBehavior.this.halfExpandedOffset;
                                }
                            } else if (Math.abs(top2 - i14) < Math.abs(top2 - COUIGuideBehavior.this.collapsedOffset)) {
                                i7 = COUIGuideBehavior.this.halfExpandedOffset;
                            } else {
                                i7 = COUIGuideBehavior.this.collapsedOffset;
                                i10 = 4;
                            }
                        } else if (Math.abs(top2 - COUIGuideBehavior.this.fitToContentsOffset) < Math.abs(top2 - COUIGuideBehavior.this.collapsedOffset)) {
                            i7 = COUIGuideBehavior.this.fitToContentsOffset;
                            i10 = 3;
                        } else {
                            i7 = COUIGuideBehavior.this.collapsedOffset;
                            i10 = 4;
                        }
                    } else {
                        if (COUIGuideBehavior.this.fitToContents) {
                            i7 = COUIGuideBehavior.this.collapsedOffset;
                        } else {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - COUIGuideBehavior.this.halfExpandedOffset) < Math.abs(top3 - COUIGuideBehavior.this.collapsedOffset)) {
                                i7 = COUIGuideBehavior.this.halfExpandedOffset;
                            } else {
                                i7 = COUIGuideBehavior.this.collapsedOffset;
                            }
                        }
                        i10 = 4;
                    }
                }
                COUIGuideBehavior.this.startSettlingAnimation(view, i10, i7, true);
            }

            @Override // o0.d
            public boolean tryCaptureView(View view, int i7) {
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                int i10 = cOUIGuideBehavior.state;
                if (i10 == 1 || cOUIGuideBehavior.touchingScrollingChild) {
                    return false;
                }
                if (i10 == 3 && cOUIGuideBehavior.activePointerId == i7) {
                    WeakReference<View> weakReference = cOUIGuideBehavior.nestedScrollingChildRef;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = COUIGuideBehavior.this.viewRef;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
    }

    private void addAccessibilityActionForState(V v10, j0.b bVar, final int i7) {
        o0.i(v10, bVar, new r() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.4
            @Override // j0.r
            public boolean perform(View view, j jVar) {
                COUIGuideBehavior.this.setState(i7);
                return true;
            }
        });
    }

    private void calculateCollapsedOffset() {
        int iCalculatePeekHeight = calculatePeekHeight();
        if (this.fitToContents) {
            this.collapsedOffset = Math.max(this.parentHeight - iCalculatePeekHeight, this.fitToContentsOffset);
        } else {
            this.collapsedOffset = this.parentHeight - iCalculatePeekHeight;
        }
    }

    private void calculateHalfExpandedOffset() {
        this.halfExpandedOffset = (int) ((1.0f - this.halfExpandedRatio) * this.parentHeight);
    }

    private int calculatePeekHeight() {
        return this.peekHeightAuto ? Math.max(this.peekHeightMin, this.parentHeight - ((this.parentWidth * 9) / 16)) : this.peekHeight;
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z10) {
        createMaterialShapeDrawable(context, attributeSet, z10, null);
    }

    private void createShapeValueAnimator() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.interpolatorAnimator = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.interpolatorAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                if (COUIGuideBehavior.this.materialShapeDrawable != null) {
                    COUIGuideBehavior.this.materialShapeDrawable.m(fFloatValue);
                }
            }
        });
    }

    public static <V extends View> COUIGuideBehavior<V> from(V v10) {
        ViewGroup.LayoutParams layoutParams = v10.getLayoutParams();
        if (!(layoutParams instanceof v.e)) {
            throw new IllegalArgumentException("The view is not a child of CoordinatorLayout");
        }
        v.b bVar = ((v.e) layoutParams).f9690a;
        if (bVar instanceof BottomSheetBehavior) {
            return (COUIGuideBehavior) bVar;
        }
        throw new IllegalArgumentException("The view is not associated with BottomSheetBehavior");
    }

    private float getYVelocity() {
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.maximumVelocity);
        return this.velocityTracker.getYVelocity(this.activePointerId);
    }

    private void reset() {
        this.activePointerId = -1;
        VelocityTracker velocityTracker = this.velocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.velocityTracker = null;
        }
    }

    private void restoreOptionalState(SavedState savedState) {
        int i7 = this.saveFlags;
        if (i7 == 0) {
            return;
        }
        if (i7 == -1 || (i7 & 1) == 1) {
            this.peekHeight = savedState.peekHeight;
        }
        if (i7 == -1 || (i7 & 2) == 2) {
            this.fitToContents = savedState.fitToContents;
        }
        if (i7 == -1 || (i7 & 4) == 4) {
            this.hideable = savedState.hideable;
        }
        if (i7 == -1 || (i7 & 8) == 8) {
            this.skipCollapsed = savedState.skipCollapsed;
        }
    }

    private void setPanelPeekHeight(int i7, boolean z10) {
        V v10;
        if (i7 == -1) {
            if (this.peekHeightAuto) {
                return;
            } else {
                this.peekHeightAuto = true;
            }
        } else {
            if (!this.peekHeightAuto && this.peekHeight == i7) {
                return;
            }
            this.peekHeightAuto = false;
            this.peekHeight = Math.max(0, i7);
        }
        if (this.viewRef != null) {
            calculateCollapsedOffset();
            if (this.state != 4 || (v10 = this.viewRef.get()) == null) {
                return;
            }
            if (z10) {
                settleToStatePendingLayout(this.state);
            } else {
                v10.requestLayout();
            }
        }
    }

    private void setSystemGestureInsets(CoordinatorLayout coordinatorLayout) {
        WindowInsets rootWindowInsets;
        if (isGestureInsetBottomIgnored() || (rootWindowInsets = coordinatorLayout.getRootWindowInsets()) == null) {
            return;
        }
        this.peekHeight += rootWindowInsets.getSystemGestureInsets().bottom;
    }

    private void settleToStatePendingLayout(final int i7) {
        final V v10 = this.viewRef.get();
        if (v10 == null) {
            return;
        }
        ViewParent parent = v10.getParent();
        if (parent != null && parent.isLayoutRequested()) {
            WeakHashMap weakHashMap = o0.f6329a;
            if (v10.isAttachedToWindow()) {
                v10.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.1
                    @Override // java.lang.Runnable
                    public void run() {
                        COUIGuideBehavior.this.settleToState(v10, i7);
                    }
                });
                return;
            }
        }
        settleToState(v10, i7);
    }

    private void updateAccessibilityActions() {
        V v10;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        o0.h(v10, 524288);
        o0.e(v10, 0);
        o0.h(v10, 262144);
        o0.e(v10, 0);
        o0.h(v10, 1048576);
        o0.e(v10, 0);
        if (this.hideable && this.state != 5) {
            addAccessibilityActionForState(v10, j0.b.f6399l, 5);
        }
        int i7 = this.state;
        if (i7 == 3) {
            addAccessibilityActionForState(v10, j0.b.f6398k, this.fitToContents ? 4 : 6);
            return;
        }
        if (i7 == 4) {
            addAccessibilityActionForState(v10, j0.b.j, this.fitToContents ? 3 : 6);
        } else {
            if (i7 != 6) {
                return;
            }
            addAccessibilityActionForState(v10, j0.b.f6398k, 4);
            addAccessibilityActionForState(v10, j0.b.j, 3);
        }
    }

    private void updateDrawableForTargetState(int i7) {
        ValueAnimator valueAnimator;
        if (i7 == 2) {
            return;
        }
        boolean z10 = i7 == 3;
        if (this.isShapeExpanded != z10) {
            this.isShapeExpanded = z10;
            if (this.materialShapeDrawable == null || (valueAnimator = this.interpolatorAnimator) == null) {
                return;
            }
            if (valueAnimator.isRunning()) {
                this.interpolatorAnimator.reverse();
                return;
            }
            float f2 = z10 ? 0.0f : 1.0f;
            this.interpolatorAnimator.setFloatValues(1.0f - f2, f2);
            this.interpolatorAnimator.start();
        }
    }

    private void updateImportantForAccessibility(boolean z10) {
        Map<View, Integer> map;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = weakReference.get().getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z10) {
                if (this.importantForAccessibilityMap != null) {
                    return;
                } else {
                    this.importantForAccessibilityMap = new HashMap(childCount);
                }
            }
            for (int i7 = 0; i7 < childCount; i7++) {
                View childAt = coordinatorLayout.getChildAt(i7);
                if (childAt != this.viewRef.get()) {
                    if (z10) {
                        this.importantForAccessibilityMap.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.updateImportantForAccessibilityOnSiblings) {
                            WeakHashMap weakHashMap = o0.f6329a;
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.updateImportantForAccessibilityOnSiblings && (map = this.importantForAccessibilityMap) != null && map.containsKey(childAt)) {
                        int iIntValue = this.importantForAccessibilityMap.get(childAt).intValue();
                        WeakHashMap weakHashMap2 = o0.f6329a;
                        childAt.setImportantForAccessibility(iIntValue);
                    }
                }
            }
            if (z10) {
                return;
            }
            this.importantForAccessibilityMap = null;
        }
    }

    public void addBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        if (this.callbacks.contains(cOUIBottomSheetCallback)) {
            return;
        }
        this.callbacks.add(cOUIBottomSheetCallback);
    }

    public void disableShapeAnimations() {
        this.interpolatorAnimator = null;
    }

    public void dispatchOnSlide(int i7) {
        float f2;
        float expandedOffset;
        V v10 = this.viewRef.get();
        if (v10 == null || this.callbacks.isEmpty()) {
            return;
        }
        int i10 = this.collapsedOffset;
        if (i7 > i10 || i10 == getExpandedOffset()) {
            int i11 = this.collapsedOffset;
            f2 = i11 - i7;
            expandedOffset = this.parentHeight - i11;
        } else {
            int i12 = this.collapsedOffset;
            f2 = i12 - i7;
            expandedOffset = i12 - getExpandedOffset();
        }
        float f10 = f2 / expandedOffset;
        for (int i13 = 0; i13 < this.callbacks.size(); i13++) {
            this.callbacks.get(i13).onSlide(v10, f10);
        }
    }

    public View findScrollingChild(View view) {
        WeakHashMap weakHashMap = o0.f6329a;
        if (f0.p(view) && view.getVisibility() == 0) {
            return view;
        }
        if (!(view instanceof ViewGroup) || view.getVisibility() != 0) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View viewFindScrollingChild = findScrollingChild(viewGroup.getChildAt(i7));
            if (viewFindScrollingChild != null) {
                return viewFindScrollingChild;
            }
        }
        return null;
    }

    public COUIPanelDragListener getCOUIPanelDragListener() {
        return this.mCOUIPanelDragListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public int getExpandedOffset() {
        return this.fitToContents ? this.fitToContentsOffset : this.expandedOffset;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public float getHalfExpandedRatio() {
        return this.halfExpandedRatio;
    }

    public int getPeekHeight() {
        if (this.peekHeightAuto) {
            return -1;
        }
        return this.peekHeight;
    }

    public int getPeekHeightMin() {
        return this.peekHeightMin;
    }

    public int getSaveFlags() {
        return this.saveFlags;
    }

    public boolean getSkipCollapsed() {
        return this.skipCollapsed;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public int getState() {
        return this.state;
    }

    public boolean isCanHideKeyboard() {
        return this.mCanHideKeyboard;
    }

    public boolean isDraggable() {
        return this.draggable;
    }

    public boolean isFitToContents() {
        return this.fitToContents;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isGestureInsetBottomIgnored() {
        return this.gestureInsetBottomIgnored;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public boolean isHideable() {
        return this.hideable;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onAttachedToLayoutParams(v.e eVar) {
        super.onAttachedToLayoutParams(eVar);
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.viewRef = null;
        this.viewDragHelper = null;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        e eVar;
        if (!v10.isShown() || !this.draggable) {
            this.ignoreEvents = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.initialX = (int) motionEvent.getX();
            this.initialY = (int) motionEvent.getY();
            if (this.state != 2) {
                WeakReference<View> weakReference = this.nestedScrollingChildRef;
                View view = weakReference != null ? weakReference.get() : null;
                if (view != null && coordinatorLayout.u(view, this.initialX, this.initialY)) {
                    this.activePointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                    this.touchingScrollingChild = true;
                }
            }
            this.ignoreEvents = this.activePointerId == -1 && !coordinatorLayout.u(v10, this.initialX, this.initialY);
        } else if (actionMasked == 1) {
            COUIPanelPullUpListener cOUIPanelPullUpListener = this.mPullUpListener;
            if (cOUIPanelPullUpListener != null) {
                cOUIPanelPullUpListener.onCancel();
            }
        } else if (actionMasked == 3) {
            this.touchingScrollingChild = false;
            this.activePointerId = -1;
            if (this.ignoreEvents) {
                this.ignoreEvents = false;
                return false;
            }
        }
        if (!this.ignoreEvents && (eVar = this.viewDragHelper) != null && eVar.t(motionEvent)) {
            return true;
        }
        if (Math.abs(this.initialY - motionEvent.getY()) > Math.abs(this.initialX - motionEvent.getX()) * 2.0f && this.viewDragHelper != null && Math.abs(this.initialY - motionEvent.getY()) > this.viewDragHelper.f7454b) {
            return true;
        }
        WeakReference<View> weakReference2 = this.nestedScrollingChildRef;
        View view2 = weakReference2 != null ? weakReference2.get() : null;
        return (actionMasked != 2 || view2 == null || this.ignoreEvents || this.state == 1 || coordinatorLayout.u(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.viewDragHelper == null || Math.abs(((float) this.initialY) - motionEvent.getY()) <= ((float) this.viewDragHelper.f7454b)) ? false : true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v10, int i7) {
        h hVar;
        WeakHashMap weakHashMap = o0.f6329a;
        if (coordinatorLayout.getFitsSystemWindows() && !v10.getFitsSystemWindows()) {
            v10.setFitsSystemWindows(true);
        }
        if (this.viewRef == null) {
            this.peekHeightMin = coordinatorLayout.getResources().getDimensionPixelSize(R$dimen.design_bottom_sheet_peek_height_min);
            setSystemGestureInsets(coordinatorLayout);
            this.viewRef = new WeakReference<>(v10);
            if (this.shapeThemingEnabled && (hVar = this.materialShapeDrawable) != null) {
                v10.setBackground(hVar);
            }
            h hVar2 = this.materialShapeDrawable;
            if (hVar2 != null) {
                float fI = this.elevation;
                if (fI == -1.0f) {
                    fI = f0.i(v10);
                }
                hVar2.k(fI);
                boolean z10 = this.state == 3;
                this.isShapeExpanded = z10;
                this.materialShapeDrawable.m(z10 ? 0.0f : 1.0f);
            }
            updateAccessibilityActions();
            if (v10.getImportantForAccessibility() == 0) {
                v10.setImportantForAccessibility(1);
            }
        }
        if (this.viewDragHelper == null) {
            this.viewDragHelper = new e(coordinatorLayout.getContext(), coordinatorLayout, this.dragCallback);
        }
        int top = v10.getTop();
        coordinatorLayout.w(v10, i7);
        this.parentWidth = coordinatorLayout.getWidth();
        int height = coordinatorLayout.getHeight();
        this.parentHeight = height;
        if (!this.mIsIgnoreExpandedOffsetChange) {
            this.fitToContentsOffset = Math.max(0, height - v10.getHeight());
        }
        this.mIsIgnoreExpandedOffsetChange = false;
        calculateHalfExpandedOffset();
        calculateCollapsedOffset();
        int i10 = this.state;
        if (i10 == 3) {
            v10.offsetTopAndBottom(getExpandedOffset());
        } else if (i10 == 6) {
            v10.offsetTopAndBottom(this.halfExpandedOffset);
        } else if (this.hideable && i10 == 5) {
            v10.offsetTopAndBottom(this.parentHeight);
        } else if (i10 == 4) {
            v10.offsetTopAndBottom(this.collapsedOffset);
        } else if (i10 == 1 || i10 == 2) {
            v10.offsetTopAndBottom(top - v10.getTop());
        }
        this.nestedScrollingChildRef = new WeakReference<>(findScrollingChild(v10));
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v10, View view, float f2, float f10) {
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        return weakReference != null && view == weakReference.get() && (this.state != 3 || super.onNestedPreFling(coordinatorLayout, v10, view, f2, f10));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7, int i10, int[] iArr, int i11) {
        if (i11 == 1) {
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (view != (weakReference != null ? weakReference.get() : null)) {
            return;
        }
        int top = v10.getTop();
        int i12 = top - i10;
        if (i10 > 0) {
            if (i12 < getExpandedOffset()) {
                int expandedOffset = top - getExpandedOffset();
                iArr[1] = expandedOffset;
                int i13 = -expandedOffset;
                WeakHashMap weakHashMap = o0.f6329a;
                v10.offsetTopAndBottom(i13);
                setStateInternal(3);
            } else {
                if (!this.draggable) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap2 = o0.f6329a;
                v10.offsetTopAndBottom(-i10);
                setStateInternal(1);
            }
        } else if (i10 < 0 && !view.canScrollVertically(-1)) {
            int i14 = this.collapsedOffset;
            if (i12 > i14 && !this.hideable) {
                int i15 = top - i14;
                iArr[1] = i15;
                int i16 = -i15;
                WeakHashMap weakHashMap3 = o0.f6329a;
                v10.offsetTopAndBottom(i16);
                setStateInternal(4);
            } else {
                if (!this.draggable) {
                    return;
                }
                iArr[1] = i10;
                WeakHashMap weakHashMap4 = o0.f6329a;
                v10.offsetTopAndBottom(-i10);
                setStateInternal(1);
            }
        }
        dispatchOnSlide(v10.getTop());
        this.lastNestedScrollDy = i10;
        this.nestedScrolled = true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7, int i10, int i11, int i12, int i13, int[] iArr) {
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v10, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(coordinatorLayout, v10, savedState.getSuperState());
        restoreOptionalState(savedState);
        int i7 = savedState.state;
        if (i7 == 1 || i7 == 2) {
            this.state = 4;
        } else {
            this.state = i7;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v10) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, v10), (COUIGuideBehavior<?>) this);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, View view2, int i7, int i10) {
        this.lastNestedScrollDy = 0;
        this.nestedScrolled = false;
        return (i7 & 2) != 0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V v10, View view, int i7) {
        int i10;
        int i11 = 3;
        if (v10.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.nestedScrollingChildRef;
        if (weakReference != null && view == weakReference.get() && this.nestedScrolled) {
            if (this.lastNestedScrollDy > 0) {
                if (this.fitToContents) {
                    i10 = this.fitToContentsOffset;
                } else {
                    int top = v10.getTop();
                    int i12 = this.halfExpandedOffset;
                    if (top > i12) {
                        i11 = 6;
                        i10 = i12;
                    } else {
                        i10 = this.expandedOffset;
                    }
                }
            } else if (this.hideable && shouldHide(v10, getYVelocity())) {
                COUIPanelDragListener cOUIPanelDragListener = this.mCOUIPanelDragListener;
                if (cOUIPanelDragListener == null || !cOUIPanelDragListener.onDragWhileEditing()) {
                    i10 = this.parentHeight;
                    this.mCanHideKeyboard = true;
                    i11 = 5;
                } else {
                    i10 = this.fitToContentsOffset;
                    this.mCanHideKeyboard = false;
                }
            } else if (this.lastNestedScrollDy == 0) {
                int top2 = v10.getTop();
                if (!this.fitToContents) {
                    int i13 = this.halfExpandedOffset;
                    if (top2 < i13) {
                        if (top2 < Math.abs(top2 - this.collapsedOffset)) {
                            i10 = this.expandedOffset;
                        } else {
                            i10 = this.halfExpandedOffset;
                        }
                    } else if (Math.abs(top2 - i13) < Math.abs(top2 - this.collapsedOffset)) {
                        i10 = this.halfExpandedOffset;
                    } else {
                        i10 = this.collapsedOffset;
                        i11 = 4;
                    }
                    i11 = 6;
                } else if (Math.abs(top2 - this.fitToContentsOffset) < Math.abs(top2 - this.collapsedOffset)) {
                    i10 = this.fitToContentsOffset;
                } else {
                    i10 = this.collapsedOffset;
                    i11 = 4;
                }
            } else {
                if (this.fitToContents) {
                    i10 = this.collapsedOffset;
                } else {
                    int top3 = v10.getTop();
                    if (Math.abs(top3 - this.halfExpandedOffset) < Math.abs(top3 - this.collapsedOffset)) {
                        i10 = this.halfExpandedOffset;
                        i11 = 6;
                    } else {
                        i10 = this.collapsedOffset;
                    }
                }
                i11 = 4;
            }
            startSettlingAnimation(v10, i11, i10, false);
            this.nestedScrolled = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, v.b
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v10, MotionEvent motionEvent) {
        if (!v10.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.state == 1 && actionMasked == 0) {
            return true;
        }
        e eVar = this.viewDragHelper;
        if (eVar != null) {
            eVar.m(motionEvent);
        }
        if (actionMasked == 0) {
            reset();
        }
        if (this.velocityTracker == null) {
            this.velocityTracker = VelocityTracker.obtain();
        }
        this.velocityTracker.addMovement(motionEvent);
        if (actionMasked == 2 && !this.ignoreEvents && this.viewDragHelper != null) {
            float fAbs = Math.abs(this.initialY - motionEvent.getY());
            e eVar2 = this.viewDragHelper;
            if (fAbs > eVar2.f7454b) {
                eVar2.c(v10, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
        }
        return !this.ignoreEvents;
    }

    public void removeBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        this.callbacks.remove(cOUIBottomSheetCallback);
    }

    @Deprecated
    public void setBottomSheetCallback(COUIBottomSheetCallback cOUIBottomSheetCallback) {
        Log.w(TAG, "BottomSheetBehavior now supports multiple callbacks. `setBottomSheetCallback()` removes all existing callbacks, including ones set internally by library authors, which may result in unintended behavior. This may change in the future. Please use `addBottomSheetCallback()` and `removeBottomSheetCallback()` instead to set your own callbacks.");
        this.callbacks.clear();
        if (cOUIBottomSheetCallback != null) {
            this.callbacks.add(cOUIBottomSheetCallback);
        }
    }

    public void setCanHideKeyboard(boolean z10) {
        this.mCanHideKeyboard = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setDraggable(boolean z10) {
        this.draggable = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setExpandedOffset(int i7) {
        if (i7 < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.expandedOffset = i7;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setFitToContents(boolean z10) {
        if (this.fitToContents == z10) {
            return;
        }
        this.fitToContents = z10;
        if (this.viewRef != null) {
            calculateCollapsedOffset();
        }
        setStateInternal((this.fitToContents && this.state == 6) ? 3 : this.state);
        updateAccessibilityActions();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setGestureInsetBottomIgnored(boolean z10) {
        this.gestureInsetBottomIgnored = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setHalfExpandedRatio(float f2) {
        if (f2 <= 0.0f || f2 >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.halfExpandedRatio = f2;
        if (this.viewRef != null) {
            calculateHalfExpandedOffset();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    @SuppressLint({"WrongConstant"})
    public void setHideable(boolean z10) {
        if (this.hideable != z10) {
            this.hideable = z10;
            if (!z10 && this.state == 5) {
                setState(4);
            }
            updateAccessibilityActions();
        }
    }

    public void setPanelDragListener(COUIPanelDragListener cOUIPanelDragListener) {
        this.mCOUIPanelDragListener = cOUIPanelDragListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setPeekHeight(int i7) {
        setPanelPeekHeight(i7, false);
    }

    public void setPullUpListener(COUIPanelPullUpListener cOUIPanelPullUpListener) {
        this.mPullUpListener = cOUIPanelPullUpListener;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setSaveFlags(int i7) {
        this.saveFlags = i7;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setSkipCollapsed(boolean z10) {
        this.skipCollapsed = z10;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior
    public void setState(int i7) {
        if (i7 == this.state) {
            return;
        }
        if (this.viewRef != null) {
            settleToStatePendingLayout(i7);
            return;
        }
        if (i7 == 4 || i7 == 3 || i7 == 6 || (this.hideable && i7 == 5)) {
            this.state = i7;
        }
    }

    public void setStateInternal(int i7) {
        V v10;
        if (this.state == i7) {
            return;
        }
        this.state = i7;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || (v10 = weakReference.get()) == null) {
            return;
        }
        if (i7 == 3) {
            updateImportantForAccessibility(true);
        } else if (i7 == 6 || i7 == 5 || i7 == 4) {
            updateImportantForAccessibility(false);
        }
        updateDrawableForTargetState(i7);
        for (int i10 = 0; i10 < this.callbacks.size(); i10++) {
            this.callbacks.get(i10).onStateChanged(v10, i7);
        }
        updateAccessibilityActions();
    }

    public void setStateWithoutAnim(int i7, boolean z10) {
        V v10;
        if (this.state == i7) {
            return;
        }
        this.state = i7;
        WeakReference<V> weakReference = this.viewRef;
        if (weakReference == null || !z10 || (v10 = weakReference.get()) == null) {
            return;
        }
        for (int i10 = 0; i10 < this.callbacks.size(); i10++) {
            this.callbacks.get(i10).onStateChanged(v10, i7);
        }
    }

    public void setUpdateImportantForAccessibilityOnSiblings(boolean z10) {
        this.updateImportantForAccessibilityOnSiblings = z10;
    }

    public void settleToState(View view, int i7) {
        int expandedOffset;
        int i10;
        if (i7 == 4) {
            expandedOffset = this.collapsedOffset;
        } else if (i7 == 6) {
            expandedOffset = this.halfExpandedOffset;
            if (this.fitToContents && expandedOffset <= (i10 = this.fitToContentsOffset)) {
                i7 = 3;
                expandedOffset = i10;
            }
        } else if (i7 == 3) {
            expandedOffset = getExpandedOffset();
        } else {
            if (!this.hideable || i7 != 5) {
                throw new IllegalArgumentException(okio.a.f(i7, "Illegal state argument: "));
            }
            expandedOffset = this.parentHeight;
        }
        startSettlingAnimation(view, i7, expandedOffset, false);
    }

    public boolean shouldHide(View view, float f2) {
        if (this.skipCollapsed) {
            return true;
        }
        if (view.getTop() < this.collapsedOffset) {
            return false;
        }
        return Math.abs(((f2 * HIDE_FRICTION) + ((float) view.getTop())) - ((float) this.collapsedOffset)) / ((float) calculatePeekHeight()) > HIDE_THRESHOLD;
    }

    public void startSettlingAnimation(View view, int i7, int i10, boolean z10) {
        if (!(z10 ? this.viewDragHelper.s(view.getLeft(), i10) : this.viewDragHelper.u(view, view.getLeft(), i10))) {
            setStateInternal(i7);
            return;
        }
        setStateInternal(2);
        updateDrawableForTargetState(i7);
        if (this.settleRunnable == null) {
            this.settleRunnable = new SettleRunnable(view, i7);
        }
        if (((SettleRunnable) this.settleRunnable).isPosted) {
            this.settleRunnable.targetState = i7;
            return;
        }
        COUIGuideBehavior<V>.SettleRunnable settleRunnable = this.settleRunnable;
        settleRunnable.targetState = i7;
        WeakHashMap weakHashMap = o0.f6329a;
        view.postOnAnimation(settleRunnable);
        ((SettleRunnable) this.settleRunnable).isPosted = true;
    }

    private void createMaterialShapeDrawable(Context context, AttributeSet attributeSet, boolean z10, ColorStateList colorStateList) {
        if (this.shapeThemingEnabled) {
            this.shapeAppearanceModelDefault = m.b(context, attributeSet, R$attr.bottomSheetStyle, DEF_STYLE_RES).a();
            h hVar = new h(this.shapeAppearanceModelDefault);
            this.materialShapeDrawable = hVar;
            hVar.j(context);
            if (z10 && colorStateList != null) {
                this.materialShapeDrawable.l(colorStateList);
                return;
            }
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
            this.materialShapeDrawable.setTint(typedValue.data);
        }
    }

    public COUIGuideBehavior(Context context, AttributeSet attributeSet) {
        int i7;
        int resourceId;
        ColorStateList colorStateListQ;
        super(context, attributeSet);
        this.saveFlags = 0;
        this.fitToContents = true;
        this.updateImportantForAccessibilityOnSiblings = false;
        this.settleRunnable = null;
        this.halfExpandedRatio = HIDE_THRESHOLD;
        this.elevation = -1.0f;
        this.draggable = true;
        this.state = 4;
        this.callbacks = new ArrayList<>();
        this.dragCallback = new o0.d() { // from class: com.coui.appcompat.panel.COUIGuideBehavior.3
            private boolean releasedLow(View view) {
                int top = view.getTop();
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return top > (cOUIGuideBehavior.getExpandedOffset() + cOUIGuideBehavior.parentHeight) / 2;
            }

            @Override // o0.d
            public int clampViewPositionHorizontal(View view, int i10, int i11) {
                return view.getLeft();
            }

            @Override // o0.d
            public int clampViewPositionVertical(View view, int i10, int i11) {
                int iOnDragging;
                int i12;
                if (COUIGuideBehavior.this.mPullUpListener == null || ((i12 = COUIGuideBehavior.this.state) != 3 && (i12 != 1 || view.getTop() > COUIGuideBehavior.this.getExpandedOffset()))) {
                    iOnDragging = 0;
                } else {
                    COUIGuideBehavior.this.mIsIgnoreExpandedOffsetChange = true;
                    iOnDragging = COUIGuideBehavior.this.mPullUpListener.onDragging(i11, COUIGuideBehavior.this.getExpandedOffset());
                }
                int expandedOffset = COUIGuideBehavior.this.getExpandedOffset() - iOnDragging;
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return t2.d.f(i10, expandedOffset, cOUIGuideBehavior.hideable ? cOUIGuideBehavior.parentHeight : cOUIGuideBehavior.collapsedOffset);
            }

            @Override // o0.d
            public int getViewVerticalDragRange(View view) {
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                return cOUIGuideBehavior.hideable ? cOUIGuideBehavior.parentHeight : cOUIGuideBehavior.collapsedOffset;
            }

            @Override // o0.d
            public void onViewDragStateChanged(int i10) {
                if (i10 == 1 && COUIGuideBehavior.this.draggable) {
                    COUIGuideBehavior.this.setStateInternal(1);
                }
            }

            @Override // o0.d
            public void onViewPositionChanged(View view, int i10, int i11, int i12, int i13) {
                COUIGuideBehavior.this.dispatchOnSlide(i11);
            }

            @Override // o0.d
            public void onViewReleased(View view, float f2, float f10) {
                int i10;
                if (COUIGuideBehavior.this.mPullUpListener != null && COUIGuideBehavior.this.parentHeight - view.getHeight() < COUIGuideBehavior.this.getExpandedOffset() && view.getTop() < COUIGuideBehavior.this.getExpandedOffset()) {
                    COUIGuideBehavior.this.mPullUpListener.onReleased(COUIGuideBehavior.this.getExpandedOffset());
                    return;
                }
                int i11 = 6;
                if (f10 < 0.0f) {
                    if (COUIGuideBehavior.this.fitToContents) {
                        i10 = COUIGuideBehavior.this.fitToContentsOffset;
                    } else {
                        int top = view.getTop();
                        COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                        int i12 = cOUIGuideBehavior.halfExpandedOffset;
                        if (top > i12) {
                            i10 = i12;
                        } else {
                            i10 = cOUIGuideBehavior.expandedOffset;
                        }
                    }
                    i11 = 3;
                } else {
                    COUIGuideBehavior cOUIGuideBehavior2 = COUIGuideBehavior.this;
                    if (cOUIGuideBehavior2.hideable && cOUIGuideBehavior2.shouldHide(view, f10)) {
                        COUIPanelDragListener cOUIPanelDragListener = COUIGuideBehavior.this.mCOUIPanelDragListener;
                        if (cOUIPanelDragListener != null && cOUIPanelDragListener.onDragWhileEditing()) {
                            COUIGuideBehavior cOUIGuideBehavior3 = COUIGuideBehavior.this;
                            int i13 = cOUIGuideBehavior3.fitToContentsOffset;
                            cOUIGuideBehavior3.mCanHideKeyboard = false;
                            i10 = i13;
                        } else if ((Math.abs(f2) < Math.abs(f10) && f10 > 500.0f) || releasedLow(view)) {
                            COUIGuideBehavior cOUIGuideBehavior4 = COUIGuideBehavior.this;
                            int i14 = cOUIGuideBehavior4.parentHeight;
                            cOUIGuideBehavior4.mCanHideKeyboard = true;
                            i11 = 5;
                            i10 = i14;
                        } else if (COUIGuideBehavior.this.fitToContents) {
                            i10 = COUIGuideBehavior.this.fitToContentsOffset;
                        } else if (Math.abs(view.getTop() - COUIGuideBehavior.this.expandedOffset) < Math.abs(view.getTop() - COUIGuideBehavior.this.halfExpandedOffset)) {
                            i10 = COUIGuideBehavior.this.expandedOffset;
                        } else {
                            i10 = COUIGuideBehavior.this.halfExpandedOffset;
                        }
                        i11 = 3;
                    } else if (f10 == 0.0f || Math.abs(f2) > Math.abs(f10)) {
                        int top2 = view.getTop();
                        if (!COUIGuideBehavior.this.fitToContents) {
                            COUIGuideBehavior cOUIGuideBehavior5 = COUIGuideBehavior.this;
                            int i15 = cOUIGuideBehavior5.halfExpandedOffset;
                            if (top2 < i15) {
                                if (top2 < Math.abs(top2 - cOUIGuideBehavior5.collapsedOffset)) {
                                    i10 = COUIGuideBehavior.this.expandedOffset;
                                    i11 = 3;
                                } else {
                                    i10 = COUIGuideBehavior.this.halfExpandedOffset;
                                }
                            } else if (Math.abs(top2 - i15) < Math.abs(top2 - COUIGuideBehavior.this.collapsedOffset)) {
                                i10 = COUIGuideBehavior.this.halfExpandedOffset;
                            } else {
                                i10 = COUIGuideBehavior.this.collapsedOffset;
                                i11 = 4;
                            }
                        } else if (Math.abs(top2 - COUIGuideBehavior.this.fitToContentsOffset) < Math.abs(top2 - COUIGuideBehavior.this.collapsedOffset)) {
                            i10 = COUIGuideBehavior.this.fitToContentsOffset;
                            i11 = 3;
                        } else {
                            i10 = COUIGuideBehavior.this.collapsedOffset;
                            i11 = 4;
                        }
                    } else {
                        if (COUIGuideBehavior.this.fitToContents) {
                            i10 = COUIGuideBehavior.this.collapsedOffset;
                        } else {
                            int top3 = view.getTop();
                            if (Math.abs(top3 - COUIGuideBehavior.this.halfExpandedOffset) < Math.abs(top3 - COUIGuideBehavior.this.collapsedOffset)) {
                                i10 = COUIGuideBehavior.this.halfExpandedOffset;
                            } else {
                                i10 = COUIGuideBehavior.this.collapsedOffset;
                            }
                        }
                        i11 = 4;
                    }
                }
                COUIGuideBehavior.this.startSettlingAnimation(view, i11, i10, true);
            }

            @Override // o0.d
            public boolean tryCaptureView(View view, int i10) {
                COUIGuideBehavior cOUIGuideBehavior = COUIGuideBehavior.this;
                int i11 = cOUIGuideBehavior.state;
                if (i11 == 1 || cOUIGuideBehavior.touchingScrollingChild) {
                    return false;
                }
                if (i11 == 3 && cOUIGuideBehavior.activePointerId == i10) {
                    WeakReference<View> weakReference = cOUIGuideBehavior.nestedScrollingChildRef;
                    View view2 = weakReference != null ? weakReference.get() : null;
                    if (view2 != null && view2.canScrollVertically(-1)) {
                        return false;
                    }
                }
                WeakReference<V> weakReference2 = COUIGuideBehavior.this.viewRef;
                return weakReference2 != null && weakReference2.get() == view;
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.BottomSheetBehavior_Layout);
        this.shapeThemingEnabled = typedArrayObtainStyledAttributes.hasValue(R$styleable.BottomSheetBehavior_Layout_shapeAppearance);
        int i10 = R$styleable.BottomSheetBehavior_Layout_backgroundTint;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        if (zHasValue) {
            createMaterialShapeDrawable(context, attributeSet, zHasValue, (!typedArrayObtainStyledAttributes.hasValue(i10) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(i10, 0)) == 0 || (colorStateListQ = x1.d.q(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(i10) : colorStateListQ);
        } else {
            createMaterialShapeDrawable(context, attributeSet, zHasValue);
        }
        createShapeValueAnimator();
        this.elevation = typedArrayObtainStyledAttributes.getDimension(R$styleable.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i11 = R$styleable.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i11);
        if (typedValuePeekValue != null && (i7 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i7);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, -1));
        }
        setHideable(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_hideable, false));
        setGestureInsetBottomIgnored(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        setFitToContents(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        setSkipCollapsed(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(R$styleable.BottomSheetBehavior_Layout_behavior_draggable, true));
        setSaveFlags(typedArrayObtainStyledAttributes.getInt(R$styleable.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        setHalfExpandedRatio(typedArrayObtainStyledAttributes.getFloat(R$styleable.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, HIDE_THRESHOLD));
        int i12 = R$styleable.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i12);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            setExpandedOffset(typedValuePeekValue2.data);
        } else {
            setExpandedOffset(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i12, 0));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.maximumVelocity = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
        this.mCanHideKeyboard = false;
    }
}
