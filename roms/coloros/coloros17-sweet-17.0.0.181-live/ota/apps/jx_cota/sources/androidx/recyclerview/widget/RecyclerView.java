package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.R$attr;
import androidx.recyclerview.R$dimen;
import androidx.recyclerview.R$styleable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements i0.x, i0.p {
    static final boolean DEBUG = false;
    static final int DEFAULT_ORIENTATION = 1;
    static final boolean DISPATCH_TEMP_DETACH = false;
    static final long FOREVER_NS = Long.MAX_VALUE;
    public static final int HORIZONTAL = 0;
    private static final int INVALID_POINTER = -1;
    public static final int INVALID_TYPE = -1;
    private static final Class<?>[] LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE;
    static final int MAX_SCROLL_DURATION = 2000;
    public static final long NO_ID = -1;
    public static final int NO_POSITION = -1;
    public static final int SCROLL_STATE_DRAGGING = 1;
    public static final int SCROLL_STATE_IDLE = 0;
    public static final int SCROLL_STATE_SETTLING = 2;
    static final String TAG = "RecyclerView";
    public static final int TOUCH_SLOP_DEFAULT = 0;
    public static final int TOUCH_SLOP_PAGING = 1;
    static final String TRACE_BIND_VIEW_TAG = "RV OnBindView";
    static final String TRACE_CREATE_VIEW_TAG = "RV CreateView";
    private static final String TRACE_HANDLE_ADAPTER_UPDATES_TAG = "RV PartialInvalidate";
    static final String TRACE_NESTED_PREFETCH_TAG = "RV Nested Prefetch";
    private static final String TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG = "RV FullInvalidate";
    private static final String TRACE_ON_LAYOUT_TAG = "RV OnLayout";
    static final String TRACE_PREFETCH_TAG = "RV Prefetch";
    static final String TRACE_SCROLL_TAG = "RV Scroll";
    public static final int UNDEFINED_DURATION = Integer.MIN_VALUE;
    static final boolean VERBOSE_TRACING = false;
    public static final int VERTICAL = 1;
    static final Interpolator sQuinticInterpolator;
    u1 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    p0 mAdapter;
    b mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private s0 mChildDrawingOrderCallback;
    i mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private t0 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    x mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private e1 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    w0 mItemAnimator;
    private u0 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<x0> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    a1 mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final k1 mObserver;
    private List<c1> mOnChildAttachStateListeners;
    private d1 mOnFlingListener;
    private final ArrayList<e1> mOnItemTouchListeners;
    final List<s1> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    v mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final i1 mRecycler;
    j1 mRecyclerListener;
    final List<j1> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private f1 mScrollListener;
    private List<f1> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private i0.q mScrollingChildHelper;
    final p1 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final r1 mViewFlinger;
    private final e2 mViewInfoProcessCallback;
    final f2 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new l1();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Parcelable f1813a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f1813a = parcel.readParcelable(classLoader == null ? a1.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeParcelable(this.f1813a, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new m0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public static void clearNestedRecyclerViewIfNotNested(s1 s1Var) {
        WeakReference<RecyclerView> weakReference = s1Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == s1Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            s1Var.mNestedRecyclerView = null;
        }
    }

    public static RecyclerView findNestedRecyclerView(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i7));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    public static s1 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((b1) view.getLayoutParams()).f1860a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        b1 b1Var = (b1) view.getLayoutParams();
        Rect rect2 = b1Var.f1861b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) b1Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) b1Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) b1Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) b1Var).bottomMargin);
    }

    private i0.q getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new i0.q(this);
        }
        return this.mScrollingChildHelper;
    }

    public final void a(s1 s1Var) {
        View view = s1Var.itemView;
        boolean z10 = view.getParent() == this;
        this.mRecycler.k(getChildViewHolder(view));
        if (s1Var.isTmpDetached()) {
            this.mChildHelper.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.mChildHelper.a(view, -1, true);
            return;
        }
        i iVar = this.mChildHelper;
        int iIndexOfChild = iVar.f1949a.f1993a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            iVar.f1950b.i(iIndexOfChild);
            iVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void absorbGlows(int i7, int i10) {
        if (i7 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i7);
            }
        } else if (i7 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i7);
            }
        }
        if (i10 < 0) {
            ensureTopGlow();
            if (this.mTopGlow.isFinished()) {
                this.mTopGlow.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            ensureBottomGlow();
            if (this.mBottomGlow.isFinished()) {
                this.mBottomGlow.onAbsorb(i10);
            }
        }
        if (i7 == 0 && i10 == 0) {
            return;
        }
        WeakHashMap weakHashMap = i0.o0.f6329a;
        postInvalidateOnAnimation();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i7, int i10) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.getClass();
        }
        super.addFocusables(arrayList, i7, i10);
    }

    public void addItemDecoration(x0 x0Var, int i7) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.c("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i7 < 0) {
            this.mItemDecorations.add(x0Var);
        } else {
            this.mItemDecorations.add(i7, x0Var);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(c1 c1Var) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(c1Var);
    }

    public void addOnItemTouchListener(e1 e1Var) {
        this.mOnItemTouchListeners.add(e1Var);
    }

    public void addOnScrollListener(f1 f1Var) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(f1Var);
    }

    public void addRecyclerListener(j1 j1Var) {
        x1.d.c("'listener' arg cannot be null.", j1Var != null);
        this.mRecyclerListeners.add(j1Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001b  */
    public void animateAppearance(s1 s1Var, v0 v0Var, v0 v0Var2) {
        boolean zG;
        s1Var.setIsRecyclable(false);
        p pVar = (p) this.mItemAnimator;
        if (v0Var != null) {
            pVar.getClass();
            int i7 = v0Var.f2070a;
            int i10 = v0Var2.f2070a;
            if (i7 == i10 && v0Var.f2071b == v0Var2.f2071b) {
                pVar.l(s1Var);
                s1Var.itemView.setAlpha(0.0f);
                pVar.f2010i.add(s1Var);
                zG = true;
            } else {
                zG = pVar.g(s1Var, i7, v0Var.f2071b, i10, v0Var2.f2071b);
            }
        } else {
            pVar.l(s1Var);
            s1Var.itemView.setAlpha(0.0f);
            pVar.f2010i.add(s1Var);
            zG = true;
        }
        if (zG) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(s1 s1Var, v0 v0Var, v0 v0Var2) {
        boolean zG;
        a(s1Var);
        s1Var.setIsRecyclable(false);
        p pVar = (p) this.mItemAnimator;
        pVar.getClass();
        int i7 = v0Var.f2070a;
        int i10 = v0Var.f2071b;
        View view = s1Var.itemView;
        int left = v0Var2 == null ? view.getLeft() : v0Var2.f2070a;
        int top = v0Var2 == null ? view.getTop() : v0Var2.f2071b;
        if (s1Var.isRemoved() || (i7 == left && i10 == top)) {
            pVar.l(s1Var);
            pVar.f2009h.add(s1Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = pVar.g(s1Var, i7, i10, left, top);
        }
        if (zG) {
            postAnimationRunner();
        }
    }

    public void assertInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            return;
        }
        if (str != null) {
            throw new IllegalStateException(a0.c.k(this, n.f.a(str)));
        }
        throw new IllegalStateException(a0.c.k(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(a0.c.k(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(a0.c.k(this, new StringBuilder(""))));
        }
    }

    public final void b() {
        d2 d2Var;
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f2026i = false;
        startInterceptRequestLayout();
        f2 f2Var = this.mViewInfoStore;
        f2Var.f1922a.clear();
        f2Var.f1923b.a();
        onEnterLayoutOrScroll();
        h();
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        s1 s1VarFindContainingViewHolder = focusedChild == null ? null : findContainingViewHolder(focusedChild);
        if (s1VarFindContainingViewHolder == null) {
            p1 p1Var = this.mState;
            p1Var.f2029m = -1L;
            p1Var.f2028l = -1;
            p1Var.f2030n = -1;
        } else {
            this.mState.f2029m = this.mAdapter.hasStableIds() ? s1VarFindContainingViewHolder.getItemId() : -1L;
            p1 p1Var2 = this.mState;
            p1Var2.f2028l = this.mDataSetHasChangedAfterLayout ? -1 : s1VarFindContainingViewHolder.isRemoved() ? s1VarFindContainingViewHolder.mOldPosition : s1VarFindContainingViewHolder.getAbsoluteAdapterPosition();
            p1 p1Var3 = this.mState;
            View focusedChild2 = s1VarFindContainingViewHolder.itemView;
            int id = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id = focusedChild2.getId();
                }
            }
            p1Var3.f2030n = id;
        }
        p1 p1Var4 = this.mState;
        p1Var4.f2025h = p1Var4.j && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        p1Var4.f2024g = p1Var4.f2027k;
        p1Var4.f2022e = this.mAdapter.getItemCount();
        e(this.mMinMaxLayoutPositions);
        if (this.mState.j) {
            int iE = this.mChildHelper.e();
            for (int i7 = 0; i7 < iE; i7++) {
                s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i7));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    w0 w0Var = this.mItemAnimator;
                    w0.b(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    w0Var.getClass();
                    v0 v0Var = new v0();
                    v0Var.a(childViewHolderInt);
                    l.l lVar = this.mViewInfoStore.f1922a;
                    d2 d2VarA = (d2) lVar.getOrDefault(childViewHolderInt, null);
                    if (d2VarA == null) {
                        d2VarA = d2.a();
                        lVar.put(childViewHolderInt, d2VarA);
                    }
                    d2VarA.f1892b = v0Var;
                    d2VarA.f1891a |= 4;
                    if (this.mState.f2025h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f1923b.e(childViewHolderInt, getChangedHolderKey(childViewHolderInt));
                    }
                }
            }
        }
        if (this.mState.f2027k) {
            saveOldPositions();
            p1 p1Var5 = this.mState;
            boolean z10 = p1Var5.f2023f;
            p1Var5.f2023f = false;
            this.mLayout.e0(this.mRecycler, p1Var5);
            this.mState.f2023f = z10;
            for (int i10 = 0; i10 < this.mChildHelper.e(); i10++) {
                s1 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i10));
                if (!childViewHolderInt2.shouldIgnore() && ((d2Var = (d2) this.mViewInfoStore.f1922a.getOrDefault(childViewHolderInt2, null)) == null || (d2Var.f1891a & 4) == 0)) {
                    w0.b(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(8192);
                    w0 w0Var2 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    w0Var2.getClass();
                    v0 v0Var2 = new v0();
                    v0Var2.a(childViewHolderInt2);
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, v0Var2);
                    } else {
                        l.l lVar2 = this.mViewInfoStore.f1922a;
                        d2 d2VarA2 = (d2) lVar2.getOrDefault(childViewHolderInt2, null);
                        if (d2VarA2 == null) {
                            d2VarA2 = d2.a();
                            lVar2.put(childViewHolderInt2, d2VarA2);
                        }
                        d2VarA2.f1891a |= 2;
                        d2VarA2.f1892b = v0Var2;
                    }
                }
            }
            clearOldPositions();
        } else {
            clearOldPositions();
        }
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        this.mState.d = 2;
    }

    public final void c() {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        this.mState.a(6);
        this.mAdapterHelper.c();
        this.mState.f2022e = this.mAdapter.getItemCount();
        this.mState.f2021c = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f1813a;
            if (parcelable != null) {
                this.mLayout.g0(parcelable);
            }
            this.mPendingSavedState = null;
        }
        p1 p1Var = this.mState;
        p1Var.f2024g = false;
        this.mLayout.e0(this.mRecycler, p1Var);
        p1 p1Var2 = this.mState;
        p1Var2.f2023f = false;
        p1Var2.j = p1Var2.j && this.mItemAnimator != null;
        p1Var2.d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    public boolean canReuseUpdatedViewHolder(s1 s1Var) {
        w0 w0Var = this.mItemAnimator;
        if (w0Var != null) {
            return (s1Var.getUnmodifiedPayloads().isEmpty() && ((p) w0Var).f2008g && !s1Var.isInvalid()) ? false : true;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof b1) && this.mLayout.f((b1) layoutParams);
    }

    public void clearOldPositions() {
        int iH = this.mChildHelper.h();
        for (int i7 = 0; i7 < iH; i7++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i7));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        i1 i1Var = this.mRecycler;
        ArrayList arrayList = i1Var.f1954c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((s1) arrayList.get(i10)).clearOldPosition();
        }
        ArrayList arrayList2 = i1Var.f1952a;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((s1) arrayList2.get(i11)).clearOldPosition();
        }
        ArrayList arrayList3 = i1Var.f1953b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                ((s1) i1Var.f1953b.get(i12)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<c1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<f1> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.d()) {
            return this.mLayout.j(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.d()) {
            return this.mLayout.k(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.d()) {
            return this.mLayout.l(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.e()) {
            return this.mLayout.m(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.e()) {
            return this.mLayout.n(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        a1 a1Var = this.mLayout;
        if (a1Var != null && a1Var.e()) {
            return this.mLayout.o(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i7, int i10) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i7 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i7 < 0) {
            this.mRightGlow.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i10 > 0) {
            this.mTopGlow.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i10 < 0) {
            this.mBottomGlow.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            Trace.endSection();
            return;
        }
        if (this.mAdapterHelper.g()) {
            b bVar = this.mAdapterHelper;
            int i7 = bVar.f1859f;
            if ((i7 & 4) == 0 || (i7 & 11) != 0) {
                if (bVar.g()) {
                    Trace.beginSection(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    Trace.endSection();
                    return;
                }
                return;
            }
            Trace.beginSection(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.j();
            if (!this.mLayoutWasDefered) {
                int iE = this.mChildHelper.e();
                for (int i10 = 0; i10 < iE; i10++) {
                    s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i10));
                    if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                        dispatchLayout();
                    }
                }
                this.mAdapterHelper.b();
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            Trace.endSection();
        }
    }

    public final boolean d(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i7 = 0; i7 < size; i7++) {
            t tVar = (t) this.mOnItemTouchListeners.get(i7);
            if (tVar.c(motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = tVar;
                return true;
            }
        }
        return false;
    }

    public void defaultOnMeasure(int i7, int i10) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        setMeasuredDimension(a1.g(i7, paddingRight, getMinimumWidth()), a1.g(i10, getPaddingBottom() + getPaddingTop(), getMinimumHeight()));
    }

    public void dispatchChildAttached(View view) {
        s1 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        p0 p0Var = this.mAdapter;
        if (p0Var != null && childViewHolderInt != null) {
            p0Var.onViewAttachedToWindow(childViewHolderInt);
        }
        List<c1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).a(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        s1 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        p0 p0Var = this.mAdapter;
        if (p0Var != null && childViewHolderInt != null) {
            p0Var.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<c1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0291  */
    /* JADX WARN: Code duplicated, block: B:172:0x0391  */
    /* JADX WARN: Code duplicated, block: B:174:0x0399  */
    /* JADX WARN: Code duplicated, block: B:177:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:179:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:181:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:189:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:192:0x03db  */
    /* JADX WARN: Code duplicated, block: B:195:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ed A[LOOP:3: B:191:0x03d9->B:198:0x03ed, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:204:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:207:0x040a A[LOOP:4: B:200:0x03f6->B:207:0x040a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:209:0x040f  */
    /* JADX WARN: Code duplicated, block: B:211:0x0418  */
    /* JADX WARN: Code duplicated, block: B:233:0x02bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x040d A[EDGE_INSN: B:241:0x040d->B:208:0x040d BREAK  A[LOOP:4: B:200:0x03f6->B:207:0x040a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0407 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v59 */
    /* JADX WARN: Type inference failed for: r1v74 */
    public void dispatchLayout() {
        s1 s1VarFindViewHolderForItemId;
        int i7;
        int iB;
        int i10;
        int iMin;
        s1 s1VarFindViewHolderForAdapterPosition;
        s1 s1VarFindViewHolderForAdapterPosition2;
        int i11;
        View viewFindViewById;
        boolean z10;
        boolean zG;
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f2026i = false;
        boolean z11 = true;
        ?? r5 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.d == 1) {
            b();
            this.mLayout.t0(this);
            c();
        } else {
            b bVar = this.mAdapterHelper;
            if ((bVar.f1857c.isEmpty() || bVar.f1856b.isEmpty()) && !r5 == true && this.mLayout.f1853n == getWidth() && this.mLayout.f1854o == getHeight()) {
                this.mLayout.t0(this);
            } else {
                this.mLayout.t0(this);
                c();
            }
        }
        this.mState.a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        p1 p1Var = this.mState;
        p1Var.d = 1;
        View view = null;
        if (p1Var.j) {
            for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
                s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(iE));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    this.mItemAnimator.getClass();
                    v0 v0Var = new v0();
                    v0Var.a(childViewHolderInt);
                    s1 s1Var = (s1) this.mViewInfoStore.f1923b.c(changedHolderKey, null);
                    if (s1Var == null || s1Var.shouldIgnore()) {
                        this.mViewInfoStore.a(childViewHolderInt, v0Var);
                    } else {
                        d2 d2Var = (d2) this.mViewInfoStore.f1922a.getOrDefault(s1Var, null);
                        ?? r12 = (d2Var == null || (d2Var.f1891a & 1) == 0) ? false : true;
                        d2 d2Var2 = (d2) this.mViewInfoStore.f1922a.getOrDefault(childViewHolderInt, null);
                        ?? r13 = (d2Var2 == null || (d2Var2.f1891a & 1) == 0) ? false : true;
                        if (r12 == true && s1Var == childViewHolderInt) {
                            this.mViewInfoStore.a(childViewHolderInt, v0Var);
                        } else {
                            v0 v0VarB = this.mViewInfoStore.b(s1Var, 4);
                            this.mViewInfoStore.a(childViewHolderInt, v0Var);
                            v0 v0VarB2 = this.mViewInfoStore.b(childViewHolderInt, 8);
                            if (v0VarB == null) {
                                int iE2 = this.mChildHelper.e();
                                for (int i12 = 0; i12 < iE2; i12++) {
                                    s1 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i12));
                                    if (childViewHolderInt2 != childViewHolderInt && getChangedHolderKey(childViewHolderInt2) == changedHolderKey) {
                                        p0 p0Var = this.mAdapter;
                                        if (p0Var == null || !p0Var.hasStableIds()) {
                                            StringBuilder sb = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb.append(childViewHolderInt2);
                                            sb.append(" \n View Holder 2:");
                                            sb.append(childViewHolderInt);
                                            throw new IllegalStateException(a0.c.k(this, sb));
                                        }
                                        StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb2.append(childViewHolderInt2);
                                        sb2.append(" \n View Holder 2:");
                                        sb2.append(childViewHolderInt);
                                        throw new IllegalStateException(a0.c.k(this, sb2));
                                    }
                                }
                                Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + s1Var + " cannot be found but it is necessary for " + childViewHolderInt + exceptionLabel());
                            } else {
                                s1Var.setIsRecyclable(false);
                                if (r12 != false) {
                                    a(s1Var);
                                }
                                if (s1Var != childViewHolderInt) {
                                    if (r13 != false) {
                                        a(childViewHolderInt);
                                    }
                                    s1Var.mShadowedHolder = childViewHolderInt;
                                    a(s1Var);
                                    this.mRecycler.k(s1Var);
                                    childViewHolderInt.setIsRecyclable(false);
                                    childViewHolderInt.mShadowingHolder = s1Var;
                                }
                                if (this.mItemAnimator.a(s1Var, childViewHolderInt, v0VarB, v0VarB2)) {
                                    postAnimationRunner();
                                }
                            }
                        }
                    }
                }
            }
            f2 f2Var = this.mViewInfoStore;
            e2 e2Var = this.mViewInfoProcessCallback;
            l.l lVar = f2Var.f1922a;
            int i13 = lVar.f6872c - 1;
            while (i13 >= 0) {
                s1 s1Var2 = (s1) lVar.h(i13);
                d2 d2Var3 = (d2) lVar.j(i13);
                int i14 = d2Var3.f1891a;
                if ((i14 & 3) == 3) {
                    RecyclerView recyclerView = ((n0) e2Var).f1993a;
                    recyclerView.mLayout.m0(s1Var2.itemView, recyclerView.mRecycler);
                } else if ((i14 & 1) != 0) {
                    v0 v0Var2 = d2Var3.f1892b;
                    if (v0Var2 == null) {
                        RecyclerView recyclerView2 = ((n0) e2Var).f1993a;
                        recyclerView2.mLayout.m0(s1Var2.itemView, recyclerView2.mRecycler);
                    } else {
                        v0 v0Var3 = d2Var3.f1893c;
                        RecyclerView recyclerView3 = ((n0) e2Var).f1993a;
                        recyclerView3.mRecycler.k(s1Var2);
                        recyclerView3.animateDisappearance(s1Var2, v0Var2, v0Var3);
                    }
                } else if ((i14 & 14) == 14) {
                    ((n0) e2Var).f1993a.animateAppearance(s1Var2, d2Var3.f1892b, d2Var3.f1893c);
                } else {
                    if ((i14 & 12) == 12) {
                        v0 v0Var4 = d2Var3.f1892b;
                        v0 v0Var5 = d2Var3.f1893c;
                        n0 n0Var = (n0) e2Var;
                        n0Var.getClass();
                        s1Var2.setIsRecyclable(false);
                        RecyclerView recyclerView4 = n0Var.f1993a;
                        if (!recyclerView4.mDataSetHasChangedAfterLayout) {
                            p pVar = (p) recyclerView4.mItemAnimator;
                            pVar.getClass();
                            int i15 = v0Var4.f2070a;
                            int i16 = v0Var5.f2070a;
                            if (i15 == i16) {
                                z10 = z11;
                                if (v0Var4.f2071b == v0Var5.f2071b) {
                                    pVar.c(s1Var2);
                                    zG = false;
                                }
                                if (zG) {
                                    recyclerView4.postAnimationRunner();
                                }
                            } else {
                                z10 = z11;
                            }
                            zG = pVar.g(s1Var2, i15, v0Var4.f2071b, i16, v0Var5.f2071b);
                            if (zG) {
                                recyclerView4.postAnimationRunner();
                            }
                        } else if (recyclerView4.mItemAnimator.a(s1Var2, s1Var2, v0Var4, v0Var5)) {
                            recyclerView4.postAnimationRunner();
                        }
                    } else {
                        z10 = z11;
                        if ((i14 & 4) != 0) {
                            v0 v0Var6 = d2Var3.f1892b;
                            RecyclerView recyclerView5 = ((n0) e2Var).f1993a;
                            recyclerView5.mRecycler.k(s1Var2);
                            recyclerView5.animateDisappearance(s1Var2, v0Var6, null);
                        } else if ((i14 & 8) != 0) {
                            ((n0) e2Var).f1993a.animateAppearance(s1Var2, d2Var3.f1892b, d2Var3.f1893c);
                        }
                    }
                    d2Var3.f1891a = 0;
                    d2Var3.f1892b = null;
                    d2Var3.f1893c = null;
                    d2.d.c(d2Var3);
                    i13--;
                    z11 = z10;
                }
                z10 = z11;
                d2Var3.f1891a = 0;
                d2Var3.f1892b = null;
                d2Var3.f1893c = null;
                d2.d.c(d2Var3);
                i13--;
                z11 = z10;
            }
        }
        boolean z12 = z11;
        this.mLayout.l0(this.mRecycler);
        p1 p1Var2 = this.mState;
        p1Var2.f2020b = p1Var2.f2022e;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        p1Var2.j = false;
        p1Var2.f2027k = false;
        this.mLayout.f1846f = false;
        ArrayList arrayList = this.mRecycler.f1953b;
        if (arrayList != null) {
            arrayList.clear();
        }
        a1 a1Var = this.mLayout;
        if (a1Var.f1850k) {
            a1Var.j = 0;
            a1Var.f1850k = false;
            this.mRecycler.l();
        }
        this.mLayout.f0(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        f2 f2Var2 = this.mViewInfoStore;
        f2Var2.f1922a.clear();
        f2Var2.f1923b.a();
        int[] iArr = this.mMinMaxLayoutPositions;
        int i17 = iArr[0];
        int i18 = iArr[z12 ? 1 : 0];
        e(iArr);
        int[] iArr2 = this.mMinMaxLayoutPositions;
        if (((iArr2[0] == i17 && iArr2[z12 ? 1 : 0] == i18) ? 0 : z12 ? 1 : 0) != 0) {
            dispatchOnScrolled(0, 0);
        }
        if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (this.mState.f2029m == -1) {
                    s1VarFindViewHolderForItemId = null;
                } else {
                    s1VarFindViewHolderForItemId = null;
                }
                if (s1VarFindViewHolderForItemId == null) {
                    if (this.mChildHelper.e() > 0) {
                        p1 p1Var3 = this.mState;
                        int i19 = p1Var3.f2028l;
                        if (i19 != -1) {
                        }
                        iB = p1Var3.b();
                        i10 = i7;
                        while (true) {
                            if (i10 >= iB) {
                                s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            for (iMin = Math.min(iB, i7) - 1; iMin >= 0; iMin--) {
                                s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (s1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (!this.mChildHelper.f1951c.contains(s1VarFindViewHolderForItemId.itemView)) {
                    if (this.mChildHelper.e() > 0) {
                        p1 p1Var4 = this.mState;
                        int i110 = p1Var4.f2028l;
                        if (i110 != -1) {
                        }
                        iB = p1Var4.b();
                        i10 = i7;
                        while (true) {
                            if (i10 >= iB) {
                                s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (s1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (this.mChildHelper.e() > 0) {
                    p1 p1Var5 = this.mState;
                    int i111 = p1Var5.f2028l;
                    if (i111 != -1) {
                    }
                    iB = p1Var5.b();
                    i10 = i7;
                    while (true) {
                        if (i10 >= iB) {
                            s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                            if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                    view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                            if (s1VarFindViewHolderForAdapterPosition != null) {
                                break;
                                break;
                            } else {
                                if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                    view = s1VarFindViewHolderForAdapterPosition.itemView;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (view != null) {
                    i11 = this.mState.f2030n;
                    if (i11 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else {
                View focusedChild = getFocusedChild();
                if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                    if (this.mChildHelper.f1951c.contains(focusedChild)) {
                        if (this.mState.f2029m == -1 && this.mAdapter.hasStableIds()) {
                            s1VarFindViewHolderForItemId = findViewHolderForItemId(this.mState.f2029m);
                        } else {
                            s1VarFindViewHolderForItemId = null;
                        }
                        if (s1VarFindViewHolderForItemId == null) {
                            if (this.mChildHelper.e() > 0) {
                                p1 p1Var6 = this.mState;
                                int i112 = p1Var6.f2028l;
                                if (i112 != -1) {
                                }
                                iB = p1Var6.b();
                                i10 = i7;
                                while (true) {
                                    if (i10 >= iB) {
                                        s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                        if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                            if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                                view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                    while (iMin >= 0) {
                                        s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                        if (s1VarFindViewHolderForAdapterPosition != null) {
                                            break;
                                            break;
                                        } else {
                                            if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                                view = s1VarFindViewHolderForAdapterPosition.itemView;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!this.mChildHelper.f1951c.contains(s1VarFindViewHolderForItemId.itemView) && s1VarFindViewHolderForItemId.itemView.hasFocusable()) {
                            view = s1VarFindViewHolderForItemId.itemView;
                        } else if (this.mChildHelper.e() > 0) {
                            p1 p1Var7 = this.mState;
                            int i113 = p1Var7.f2028l;
                            i7 = i113 != -1 ? i113 : 0;
                            iB = p1Var7.b();
                            i10 = i7;
                            while (true) {
                                if (i10 >= iB) {
                                    s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (s1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                    }
                                    if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                        if (view != null) {
                            i11 = this.mState.f2030n;
                            if (i11 != -1 && (viewFindViewById = view.findViewById(i11)) != null && viewFindViewById.isFocusable()) {
                                view = viewFindViewById;
                            }
                            view.requestFocus();
                        }
                    }
                } else if (this.mChildHelper.e() == 0) {
                    requestFocus();
                } else {
                    if (this.mState.f2029m == -1) {
                        s1VarFindViewHolderForItemId = null;
                    } else {
                        s1VarFindViewHolderForItemId = null;
                    }
                    if (s1VarFindViewHolderForItemId == null) {
                        if (this.mChildHelper.e() > 0) {
                            p1 p1Var8 = this.mState;
                            int i114 = p1Var8.f2028l;
                            if (i114 != -1) {
                            }
                            iB = p1Var8.b();
                            i10 = i7;
                            while (true) {
                                if (i10 >= iB) {
                                    s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (s1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                        break;
                                    } else {
                                        if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                            view = s1VarFindViewHolderForAdapterPosition.itemView;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (!this.mChildHelper.f1951c.contains(s1VarFindViewHolderForItemId.itemView)) {
                        if (this.mChildHelper.e() > 0) {
                            p1 p1Var9 = this.mState;
                            int i115 = p1Var9.f2028l;
                            if (i115 != -1) {
                            }
                            iB = p1Var9.b();
                            i10 = i7;
                            while (true) {
                                if (i10 >= iB) {
                                    s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (s1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                        break;
                                    } else {
                                        if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                            view = s1VarFindViewHolderForAdapterPosition.itemView;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (this.mChildHelper.e() > 0) {
                        p1 p1Var10 = this.mState;
                        int i116 = p1Var10.f2028l;
                        if (i116 != -1) {
                        }
                        iB = p1Var10.b();
                        i10 = i7;
                        while (true) {
                            if (i10 >= iB) {
                                s1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (s1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (s1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                s1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (s1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (s1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = s1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (view != null) {
                        i11 = this.mState.f2030n;
                        if (i11 != -1) {
                            view = viewFindViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
        }
        p1 p1Var11 = this.mState;
        p1Var11.f2029m = -1L;
        p1Var11.f2028l = -1;
        p1Var11.f2030n = -1;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f2, float f10, boolean z10) {
        return getScrollingChildHelper().a(f2, f10, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f2, float f10) {
        return getScrollingChildHelper().b(f2, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i7, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i7, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i7, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().d(i7, i10, i11, i12, iArr, 0, null);
    }

    public void dispatchOnScrollStateChanged(int i7) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.i0(i7);
        }
        onScrollStateChanged(i7);
        f1 f1Var = this.mScrollListener;
        if (f1Var != null) {
            f1Var.onScrollStateChanged(this, i7);
        }
        List<f1> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i7);
            }
        }
    }

    public void dispatchOnScrolled(int i7, int i10) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i7, scrollY - i10);
        onScrolled(i7, i10);
        f1 f1Var = this.mScrollListener;
        if (f1Var != null) {
            f1Var.onScrolled(this, i7, i10);
        }
        List<f1> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i7, i10);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i7;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            s1 s1Var = this.mPendingAccessibilityImportanceChange.get(size);
            if (s1Var.itemView.getParent() == this && !s1Var.shouldIgnore() && (i7 = s1Var.mPendingAccessibilityState) != -1) {
                View view = s1Var.itemView;
                WeakHashMap weakHashMap = i0.o0.f6329a;
                view.setImportantForAccessibility(i7);
                s1Var.mPendingAccessibilityState = -1;
            }
        }
        this.mPendingAccessibilityImportanceChange.clear();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.mItemDecorations.size();
        boolean z11 = false;
        for (int i7 = 0; i7 < size; i7++) {
            this.mItemDecorations.get(i7).onDrawOver(canvas, this, this.mState);
        }
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.mClipToPadding ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.mLeftGlow;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.mTopGlow;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.mClipToPadding) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.mTopGlow;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.mRightGlow;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.mClipToPadding ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.mRightGlow;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.mBottomGlow;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.mClipToPadding) {
                canvas.translate(getPaddingRight() + (-getWidth()), getPaddingBottom() + (-getHeight()));
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.mBottomGlow;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.mItemAnimator == null || this.mItemDecorations.size() <= 0 || !this.mItemAnimator.f()) ? z10 : true) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    public final void e(int[] iArr) {
        int iE = this.mChildHelper.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i7 = Integer.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < iE; i11++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i11));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i7) {
                    i7 = layoutPosition;
                }
                if (layoutPosition > i10) {
                    i10 = layoutPosition;
                }
            }
        }
        iArr[0] = i7;
        iArr[1] = i10;
    }

    public void ensureBottomGlow() {
        if (this.mBottomGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mBottomGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void ensureLeftGlow() {
        if (this.mLeftGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mLeftGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureRightGlow() {
        if (this.mRightGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mRightGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffect.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    public void ensureTopGlow() {
        if (this.mTopGlow != null) {
            return;
        }
        this.mEdgeEffectFactory.getClass();
        EdgeEffect edgeEffect = new EdgeEffect(getContext());
        this.mTopGlow = edgeEffect;
        if (this.mClipToPadding) {
            edgeEffect.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffect.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public String exceptionLabel() {
        return StringUtils.SPACE + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void f(int i7, int i10, MotionEvent motionEvent) {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zD = a1Var.d();
        boolean zE = this.mLayout.e();
        startNestedScroll(zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0, 1);
        if (dispatchNestedPreScroll(zD ? i7 : 0, zE ? i10 : 0, this.mReusableIntPair, this.mScrollOffset, 1)) {
            int[] iArr2 = this.mReusableIntPair;
            i7 -= iArr2[0];
            i10 -= iArr2[1];
        }
        scrollByInternal(zD ? i7 : 0, zE ? i10 : 0, motionEvent, 1);
        x xVar = this.mGapWorker;
        if (xVar != null && (i7 != 0 || i10 != 0)) {
            xVar.a(this, i7, i10);
        }
        stopNestedScroll(1);
    }

    public final void fillRemainingScrollValues(p1 p1Var) {
        if (getScrollState() != 2) {
            p1Var.getClass();
            return;
        }
        OverScroller overScroller = this.mViewFlinger.f2036c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        p1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View findChildViewUnder(float f2, float f10) {
        for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
            View viewD = this.mChildHelper.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (f2 >= viewD.getLeft() + translationX && f2 <= viewD.getRight() + translationX && f10 >= viewD.getTop() + translationY && f10 <= viewD.getBottom() + translationY) {
                return viewD;
            }
        }
        return null;
    }

    public View findContainingItemView(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    public s1 findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public s1 findViewHolderForAdapterPosition(int i7) {
        s1 s1Var = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iH = this.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i7) {
                i iVar = this.mChildHelper;
                if (!iVar.f1951c.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                s1Var = childViewHolderInt;
            }
        }
        return s1Var;
    }

    public s1 findViewHolderForItemId(long j) {
        p0 p0Var = this.mAdapter;
        s1 s1Var = null;
        if (p0Var != null && p0Var.hasStableIds()) {
            int iH = this.mChildHelper.h();
            for (int i7 = 0; i7 < iH; i7++) {
                s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i7));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j) {
                    i iVar = this.mChildHelper;
                    if (!iVar.f1951c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    s1Var = childViewHolderInt;
                }
            }
        }
        return s1Var;
    }

    public s1 findViewHolderForLayoutPosition(int i7) {
        return findViewHolderForPosition(i7, false);
    }

    @Deprecated
    public s1 findViewHolderForPosition(int i7) {
        return findViewHolderForPosition(i7, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public boolean fling(int i7, int i10) {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.mLayoutSuppressed) {
            int iD = a1Var.d();
            boolean zE = this.mLayout.e();
            int i11 = (iD == 0 || Math.abs(i7) < this.mMinFlingVelocity) ? 0 : i7;
            int i12 = (!zE || Math.abs(i10) < this.mMinFlingVelocity) ? 0 : i10;
            if (i11 != 0 || i12 != 0) {
                float f2 = i11;
                float f10 = i12;
                if (!dispatchNestedPreFling(f2, f10)) {
                    boolean z10 = iD != 0 || zE;
                    dispatchNestedFling(f2, f10, z10);
                    d1 d1Var = this.mOnFlingListener;
                    if (d1Var != null && d1Var.a(i11, i12)) {
                        return true;
                    }
                    if (z10) {
                        if (zE) {
                            iD = (iD == true ? 1 : 0) | 2;
                        }
                        startNestedScroll(iD, 1);
                        int i13 = this.mMaxFlingVelocity;
                        int iMax = Math.max(-i13, Math.min(i11, i13));
                        int i14 = this.mMaxFlingVelocity;
                        int iMax2 = Math.max(-i14, Math.min(i12, i14));
                        r1 r1Var = this.mViewFlinger;
                        RecyclerView recyclerView = r1Var.f2039g;
                        recyclerView.setScrollState(2);
                        r1Var.f2035b = 0;
                        r1Var.f2034a = 0;
                        Interpolator interpolator = r1Var.d;
                        Interpolator interpolator2 = sQuinticInterpolator;
                        if (interpolator != interpolator2) {
                            r1Var.d = interpolator2;
                            r1Var.f2036c = new OverScroller(recyclerView.getContext(), interpolator2);
                        }
                        r1Var.f2036c.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                        r1Var.a();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:116:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0172  */
    /* JADX WARN: Code duplicated, block: B:121:0x0176  */
    /* JADX WARN: Code duplicated, block: B:123:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x017d  */
    /* JADX WARN: Code duplicated, block: B:127:0x0191 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x0194 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:133:0x019a  */
    /* JADX WARN: Code duplicated, block: B:134:0x019c  */
    /* JADX WARN: Code duplicated, block: B:135:0x019e  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:140:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:87:0x0122  */
    /* JADX WARN: Code duplicated, block: B:88:0x0124  */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x017a, code lost:
    
        if (r16 > 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0191, code lost:
    
        if (r5 > 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0194, code lost:
    
        if (r16 < 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0197, code lost:
    
        if (r5 < 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x019f, code lost:
    
        if ((r5 * r6) <= 0) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x01a7, code lost:
    
        if ((r5 * r6) >= 0) goto L143;
     */
    @Override // android.view.ViewGroup, android.view.ViewParent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View focusSearch(android.view.View r18, int r19) {
        /*
            Method dump skipped, instruction units count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.RecyclerView.focusSearch(android.view.View, int):android.view.View");
    }

    public final void g(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i7 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i7);
            int x5 = (int) (motionEvent.getX(i7) + 0.5f);
            this.mLastTouchX = x5;
            this.mInitialTouchX = x5;
            int y5 = (int) (motionEvent.getY(i7) + 0.5f);
            this.mLastTouchY = y5;
            this.mInitialTouchY = y5;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            return a1Var.r();
        }
        throw new IllegalStateException(a0.c.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            return a1Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(a0.c.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public p0 getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(s1 s1Var) {
        if (s1Var.hasAnyOfTheFlags(524) || !s1Var.isBound()) {
            return -1;
        }
        b bVar = this.mAdapterHelper;
        int i7 = s1Var.mPosition;
        ArrayList arrayList = bVar.f1856b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f1836a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = aVar.f1837b;
                    if (i12 <= i7) {
                        int i13 = aVar.d;
                        if (i12 + i13 > i7) {
                            return -1;
                        }
                        i7 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = aVar.f1837b;
                    if (i14 == i7) {
                        i7 = aVar.d;
                    } else {
                        if (i14 < i7) {
                            i7--;
                        }
                        if (aVar.d <= i7) {
                            i7++;
                        }
                    }
                }
            } else if (aVar.f1837b <= i7) {
                i7 += aVar.d;
            }
        }
        return i7;
    }

    @Override // android.view.View
    public int getBaseline() {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            return super.getBaseline();
        }
        a1Var.getClass();
        return -1;
    }

    public long getChangedHolderKey(s1 s1Var) {
        return this.mAdapter.hasStableIds() ? s1Var.getItemId() : s1Var.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        s1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i7, int i10) {
        return super.getChildDrawingOrder(i7, i10);
    }

    public long getChildItemId(View view) {
        s1 childViewHolderInt;
        p0 p0Var = this.mAdapter;
        if (p0Var == null || !p0Var.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        s1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public s1 getChildViewHolder(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return getChildViewHolderInt(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.mClipToPadding;
    }

    public u1 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public t0 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public w0 getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        b1 b1Var = (b1) view.getLayoutParams();
        boolean z10 = b1Var.f1862c;
        Rect rect = b1Var.f1861b;
        if (!z10 || (this.mState.f2024g && (b1Var.f1860a.isUpdated() || b1Var.f1860a.isInvalid()))) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i7).getItemOffsets(this.mTempRect, view, this, this.mState);
            int i10 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i10 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        b1Var.f1862c = false;
        return rect;
    }

    public x0 getItemDecorationAt(int i7) {
        int itemDecorationCount = getItemDecorationCount();
        if (i7 >= 0 && i7 < itemDecorationCount) {
            return this.mItemDecorations.get(i7);
        }
        throw new IndexOutOfBoundsException(i7 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public a1 getLayoutManager() {
        return this.mLayout;
    }

    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public long getNanoTime() {
        if (ALLOW_THREAD_GAP_WORK) {
            return System.nanoTime();
        }
        return 0L;
    }

    public d1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public h1 getRecycledViewPool() {
        return this.mRecycler.c();
    }

    public int getScrollState() {
        return this.mScrollState;
    }

    public final void h() {
        boolean z10;
        boolean z11 = false;
        if (this.mDataSetHasChangedAfterLayout) {
            b bVar = this.mAdapterHelper;
            bVar.k(bVar.f1856b);
            bVar.k(bVar.f1857c);
            bVar.f1859f = 0;
            if (this.mDispatchItemsChangedEvent) {
                this.mLayout.a0();
            }
        }
        if (this.mItemAnimator == null || !this.mLayout.D0()) {
            this.mAdapterHelper.c();
        } else {
            this.mAdapterHelper.j();
        }
        boolean z12 = this.mItemsAddedOrRemoved || this.mItemsChanged;
        this.mState.j = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z10 = this.mDataSetHasChangedAfterLayout) || z12 || this.mLayout.f1846f) && (!z10 || this.mAdapter.hasStableIds());
        p1 p1Var = this.mState;
        if (p1Var.j && z12 && !this.mDataSetHasChangedAfterLayout && this.mItemAnimator != null && this.mLayout.D0()) {
            z11 = true;
        }
        p1Var.f2027k = z11;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().f(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.g();
    }

    public final void i(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof b1) {
            b1 b1Var = (b1) layoutParams;
            if (!b1Var.f1862c) {
                Rect rect = this.mTempRect;
                int i7 = rect.left;
                Rect rect2 = b1Var.f1861b;
                rect.left = i7 - rect2.left;
                rect.right += rect2.right;
                rect.top -= rect2.top;
                rect.bottom += rect2.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.mTempRect);
            offsetRectIntoDescendantCoords(view, this.mTempRect);
        }
        this.mLayout.o0(this, view, this.mTempRect, !this.mFirstLayoutComplete, view2 == null);
    }

    public void initAdapterManager() {
        this.mAdapterHelper = new b(new n0(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(a0.c.k(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new t(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
    }

    public void invalidateGlows() {
        this.mBottomGlow = null;
        this.mTopGlow = null;
        this.mRightGlow = null;
        this.mLeftGlow = null;
    }

    public void invalidateItemDecorations() {
        if (this.mItemDecorations.size() == 0) {
            return;
        }
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.c("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        w0 w0Var = this.mItemAnimator;
        return w0Var != null && w0Var.f();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.mIsAttached;
    }

    public boolean isComputingLayout() {
        return this.mLayoutOrScrollCounter > 0;
    }

    @Deprecated
    public boolean isLayoutFrozen() {
        return isLayoutSuppressed();
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.mLayoutSuppressed;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().d;
    }

    public final void j() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        boolean zIsFinished = false;
        stopNestedScroll(0);
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mTopGlow;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.mTopGlow.isFinished();
        }
        EdgeEffect edgeEffect3 = this.mRightGlow;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.mRightGlow.isFinished();
        }
        EdgeEffect edgeEffect4 = this.mBottomGlow;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.mBottomGlow.isFinished();
        }
        if (zIsFinished) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void jumpToPositionForSmoothScroller(int i7) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.r0(i7);
        awakenScrollBars();
    }

    public final void k(p0 p0Var, boolean z10, boolean z11) {
        p0 p0Var2 = this.mAdapter;
        if (p0Var2 != null) {
            p0Var2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            removeAndRecycleViews();
        }
        b bVar = this.mAdapterHelper;
        bVar.k(bVar.f1856b);
        bVar.k(bVar.f1857c);
        int i7 = 0;
        bVar.f1859f = 0;
        p0 p0Var3 = this.mAdapter;
        this.mAdapter = p0Var;
        if (p0Var != null) {
            p0Var.registerAdapterDataObserver(this.mObserver);
            p0Var.onAttachedToRecyclerView(this);
        }
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.S();
        }
        i1 i1Var = this.mRecycler;
        p0 p0Var4 = this.mAdapter;
        i1Var.f1952a.clear();
        i1Var.e();
        h1 h1VarC = i1Var.c();
        if (p0Var3 != null) {
            h1VarC.f1948b--;
        }
        if (!z10 && h1VarC.f1948b == 0) {
            while (true) {
                SparseArray sparseArray = h1VarC.f1947a;
                if (i7 >= sparseArray.size()) {
                    break;
                }
                ((g1) sparseArray.valueAt(i7)).f1932a.clear();
                i7++;
            }
        }
        if (p0Var4 != null) {
            h1VarC.f1948b++;
        } else {
            h1VarC.getClass();
        }
        this.mState.f2023f = true;
    }

    public void markItemDecorInsetsDirty() {
        int iH = this.mChildHelper.h();
        for (int i7 = 0; i7 < iH; i7++) {
            ((b1) this.mChildHelper.g(i7).getLayoutParams()).f1862c = true;
        }
        ArrayList arrayList = this.mRecycler.f1954c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            b1 b1Var = (b1) ((s1) arrayList.get(i10)).itemView.getLayoutParams();
            if (b1Var != null) {
                b1Var.f1862c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int iH = this.mChildHelper.h();
        for (int i7 = 0; i7 < iH; i7++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i7));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        i1 i1Var = this.mRecycler;
        ArrayList arrayList = i1Var.f1954c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            s1 s1Var = (s1) arrayList.get(i10);
            if (s1Var != null) {
                s1Var.addFlags(6);
                s1Var.addChangePayload(null);
            }
        }
        p0 p0Var = i1Var.f1958h.mAdapter;
        if (p0Var == null || !p0Var.hasStableIds()) {
            i1Var.e();
        }
    }

    public void nestedScrollBy(int i7, int i10) {
        f(i7, i10, null);
    }

    public void offsetChildrenHorizontal(int i7) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetLeftAndRight(i7);
        }
    }

    public void offsetChildrenVertical(int i7) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetTopAndBottom(i7);
        }
    }

    public void offsetPositionRecordsForInsert(int i7, int i10) {
        int iH = this.mChildHelper.h();
        for (int i11 = 0; i11 < iH; i11++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i11));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i7) {
                childViewHolderInt.offsetPosition(i10, false);
                this.mState.f2023f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.f1954c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            s1 s1Var = (s1) arrayList.get(i12);
            if (s1Var != null && s1Var.mPosition >= i7) {
                s1Var.offsetPosition(i10, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i7, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iH = this.mChildHelper.h();
        int i18 = -1;
        if (i7 < i10) {
            i12 = i7;
            i11 = i10;
            i13 = -1;
        } else {
            i11 = i7;
            i12 = i10;
            i13 = 1;
        }
        for (int i19 = 0; i19 < iH; i19++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i19));
            if (childViewHolderInt != null && (i17 = childViewHolderInt.mPosition) >= i12 && i17 <= i11) {
                if (i17 == i7) {
                    childViewHolderInt.offsetPosition(i10 - i7, false);
                } else {
                    childViewHolderInt.offsetPosition(i13, false);
                }
                this.mState.f2023f = true;
            }
        }
        i1 i1Var = this.mRecycler;
        i1Var.getClass();
        if (i7 < i10) {
            i15 = i7;
            i14 = i10;
        } else {
            i14 = i7;
            i18 = 1;
            i15 = i10;
        }
        ArrayList arrayList = i1Var.f1954c;
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            s1 s1Var = (s1) arrayList.get(i20);
            if (s1Var != null && (i16 = s1Var.mPosition) >= i15 && i16 <= i14) {
                if (i16 == i7) {
                    s1Var.offsetPosition(i10 - i7, false);
                } else {
                    s1Var.offsetPosition(i18, false);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i7, int i10, boolean z10) {
        int i11 = i7 + i10;
        int iH = this.mChildHelper.h();
        for (int i12 = 0; i12 < iH; i12++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i12));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i13 = childViewHolderInt.mPosition;
                if (i13 >= i11) {
                    childViewHolderInt.offsetPosition(-i10, z10);
                    this.mState.f2023f = true;
                } else if (i13 >= i7) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i7 - 1, -i10, z10);
                    this.mState.f2023f = true;
                }
            }
        }
        i1 i1Var = this.mRecycler;
        ArrayList arrayList = i1Var.f1954c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s1 s1Var = (s1) arrayList.get(size);
            if (s1Var != null) {
                int i14 = s1Var.mPosition;
                if (i14 >= i11) {
                    s1Var.offsetPosition(-i10, z10);
                } else if (i14 >= i7) {
                    s1Var.addFlags(8);
                    i1Var.f(size);
                }
            }
        }
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.mLayoutOrScrollCounter = 0;
        this.mIsAttached = true;
        this.mFirstLayoutComplete = this.mFirstLayoutComplete && !isLayoutRequested();
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.f1847g = true;
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal = x.f2090e;
            x xVar = (x) threadLocal.get();
            this.mGapWorker = xVar;
            if (xVar == null) {
                x xVar2 = new x();
                xVar2.f2092a = new ArrayList();
                xVar2.d = new ArrayList();
                this.mGapWorker = xVar2;
                WeakHashMap weakHashMap = i0.o0.f6329a;
                Display display = getDisplay();
                if (isInEditMode() || display == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = display.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                x xVar3 = this.mGapWorker;
                xVar3.f2094c = (long) (1.0E9f / refreshRate);
                threadLocal.set(xVar3);
            }
            this.mGapWorker.f2092a.add(this);
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        x xVar;
        super.onDetachedFromWindow();
        w0 w0Var = this.mItemAnimator;
        if (w0Var != null) {
            w0Var.e();
        }
        stopScroll();
        this.mIsAttached = false;
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.f1847g = false;
            a1Var.T(this);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        while (d2.d.a() != null) {
        }
        if (!ALLOW_THREAD_GAP_WORK || (xVar = this.mGapWorker) == null) {
            return;
        }
        xVar.f2092a.remove(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mItemDecorations.get(i7).onDraw(canvas, this, this.mState);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0064  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f2;
        float axisValue;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f2 = this.mLayout.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.mLayout.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.mLayout.e()) {
                    f2 = -axisValue2;
                } else if (this.mLayout.d()) {
                    axisValue = axisValue2;
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f2 = 0.0f;
                axisValue = 0.0f;
            }
            if (f2 != 0.0f || axisValue != 0.0f) {
                f((int) (axisValue * this.mScaledHorizontalScrollFactor), (int) (f2 * this.mScaledVerticalScrollFactor), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (!this.mLayoutSuppressed) {
            this.mInterceptingOnItemTouchListener = null;
            if (d(motionEvent)) {
                j();
                setScrollState(0);
                return true;
            }
            a1 a1Var = this.mLayout;
            if (a1Var != null) {
                boolean zD = a1Var.d();
                boolean zE = this.mLayout.e();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                this.mVelocityTracker.addMovement(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    if (this.mIgnoreMotionEventTillDown) {
                        this.mIgnoreMotionEventTillDown = false;
                    }
                    this.mScrollPointerId = motionEvent.getPointerId(0);
                    int x5 = (int) (motionEvent.getX() + 0.5f);
                    this.mLastTouchX = x5;
                    this.mInitialTouchX = x5;
                    int y5 = (int) (motionEvent.getY() + 0.5f);
                    this.mLastTouchY = y5;
                    this.mInitialTouchY = y5;
                    if (this.mScrollState == 2) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                        setScrollState(1);
                        stopNestedScroll(1);
                    }
                    int[] iArr = this.mNestedOffsets;
                    iArr[1] = 0;
                    iArr[0] = 0;
                    int i7 = zD;
                    if (zE) {
                        i7 = (zD ? 1 : 0) | 2;
                    }
                    startNestedScroll(i7, 0);
                } else if (actionMasked == 1) {
                    this.mVelocityTracker.clear();
                    stopNestedScroll(0);
                } else if (actionMasked == 2) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                    if (iFindPointerIndex < 0) {
                        Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                        return false;
                    }
                    int x7 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    if (this.mScrollState != 1) {
                        int i10 = x7 - this.mInitialTouchX;
                        int i11 = y6 - this.mInitialTouchY;
                        if (!zD || Math.abs(i10) <= this.mTouchSlop) {
                            z10 = false;
                        } else {
                            this.mLastTouchX = x7;
                            z10 = true;
                        }
                        if (zE && Math.abs(i11) > this.mTouchSlop) {
                            this.mLastTouchY = y6;
                            z10 = true;
                        }
                        if (z10) {
                            setScrollState(1);
                        }
                    }
                } else if (actionMasked == 3) {
                    j();
                    setScrollState(0);
                } else if (actionMasked == 5) {
                    this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                    int x10 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                    this.mLastTouchX = x10;
                    this.mInitialTouchX = x10;
                    int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                    this.mLastTouchY = y10;
                    this.mInitialTouchY = y10;
                } else if (actionMasked == 6) {
                    g(motionEvent);
                }
                if (this.mScrollState == 1) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        Trace.beginSection(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        Trace.endSection();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i7, int i10) {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            defaultOnMeasure(i7, i10);
            return;
        }
        boolean z10 = false;
        if (a1Var.N()) {
            int mode = View.MeasureSpec.getMode(i7);
            int mode2 = View.MeasureSpec.getMode(i10);
            this.mLayout.f1843b.defaultOnMeasure(i7, i10);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.mLastAutoMeasureSkippedDueToExact = z10;
            if (z10 || this.mAdapter == null) {
                return;
            }
            if (this.mState.d == 1) {
                b();
            }
            this.mLayout.u0(i7, i10);
            this.mState.f2026i = true;
            c();
            this.mLayout.w0(i7, i10);
            if (this.mLayout.z0()) {
                this.mLayout.u0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.f2026i = true;
                c();
                this.mLayout.w0(i7, i10);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.f1843b.defaultOnMeasure(i7, i10);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            h();
            onExitLayoutOrScroll();
            p1 p1Var = this.mState;
            if (p1Var.f2027k) {
                p1Var.f2024g = true;
            } else {
                this.mAdapterHelper.c();
                this.mState.f2024g = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f2027k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        p0 p0Var = this.mAdapter;
        if (p0Var != null) {
            this.mState.f2022e = p0Var.getItemCount();
        } else {
            this.mState.f2022e = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.f1843b.defaultOnMeasure(i7, i10);
        stopInterceptRequestLayout(false);
        this.mState.f2024g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i7, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i7, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.mPendingSavedState = savedState;
        super.onRestoreInstanceState(savedState.getSuperState());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.mPendingSavedState;
        if (savedState2 != null) {
            savedState.f1813a = savedState2.f1813a;
            return savedState;
        }
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            savedState.f1813a = a1Var.h0();
            return savedState;
        }
        savedState.f1813a = null;
        return savedState;
    }

    public void onScrollStateChanged(int i7) {
    }

    public void onScrolled(int i7, int i10) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        if (i7 == i11 && i10 == i12) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0101 A[PHI: r1
      0x0101: PHI (r1v49 int) = (r1v30 int), (r1v53 int) binds: [B:50:0x00ea, B:54:0x00fd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zD;
        int i7;
        boolean z10;
        if (!this.mLayoutSuppressed && !this.mIgnoreMotionEventTillDown) {
            e1 e1Var = this.mInterceptingOnItemTouchListener;
            if (e1Var == null) {
                zD = motionEvent.getAction() == 0 ? false : d(motionEvent);
            } else {
                ((t) e1Var).d(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.mInterceptingOnItemTouchListener = null;
                }
                zD = true;
            }
            if (zD) {
                j();
                setScrollState(0);
                return true;
            }
            a1 a1Var = this.mLayout;
            if (a1Var != null) {
                boolean zD2 = a1Var.d();
                boolean zE = this.mLayout.e();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                int actionMasked = motionEvent.getActionMasked();
                int actionIndex = motionEvent.getActionIndex();
                if (actionMasked == 0) {
                    int[] iArr = this.mNestedOffsets;
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                int[] iArr2 = this.mNestedOffsets;
                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        this.mVelocityTracker.addMovement(motionEventObtain);
                        this.mVelocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.mMaxFlingVelocity);
                        float f2 = zD2 ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                        float f10 = zE ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                        if ((f2 == 0.0f && f10 == 0.0f) || !fling((int) f2, (int) f10)) {
                            setScrollState(0);
                        }
                        j();
                    } else if (actionMasked == 2) {
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int iMax = this.mLastTouchX - x5;
                        int iMax2 = this.mLastTouchY - y5;
                        if (this.mScrollState != 1) {
                            if (zD2) {
                                iMax = iMax > 0 ? Math.max(0, iMax - this.mTouchSlop) : Math.min(0, iMax + this.mTouchSlop);
                                if (iMax != 0) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                            } else {
                                z10 = false;
                            }
                            if (zE) {
                                iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.mTouchSlop) : Math.min(0, iMax2 + this.mTouchSlop);
                                if (iMax2 != 0) {
                                    z10 = true;
                                }
                            }
                            if (z10) {
                                setScrollState(1);
                            }
                        }
                        int i10 = iMax;
                        int i11 = iMax2;
                        if (this.mScrollState == 1) {
                            int[] iArr3 = this.mReusableIntPair;
                            iArr3[0] = 0;
                            iArr3[1] = 0;
                            if (dispatchNestedPreScroll(zD2 ? i10 : 0, zE ? i11 : 0, iArr3, this.mScrollOffset, 0)) {
                                int[] iArr4 = this.mReusableIntPair;
                                i10 -= iArr4[0];
                                i11 -= iArr4[1];
                                int[] iArr5 = this.mNestedOffsets;
                                int i12 = iArr5[0];
                                int[] iArr6 = this.mScrollOffset;
                                iArr5[0] = i12 + iArr6[0];
                                iArr5[1] = iArr5[1] + iArr6[1];
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            int[] iArr7 = this.mScrollOffset;
                            this.mLastTouchX = x5 - iArr7[0];
                            this.mLastTouchY = y5 - iArr7[1];
                            if (scrollByInternal(zD2 ? i10 : 0, zE ? i11 : 0, motionEvent, 0)) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            x xVar = this.mGapWorker;
                            if (xVar != null && (i10 != 0 || i11 != 0)) {
                                xVar.a(this, i10, i11);
                            }
                        }
                    } else if (actionMasked == 3) {
                        j();
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                        int x7 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                        this.mLastTouchX = x7;
                        this.mInitialTouchX = x7;
                        int y6 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                        this.mLastTouchY = y6;
                        this.mInitialTouchY = y6;
                    } else if (actionMasked == 6) {
                        g(motionEvent);
                    }
                    motionEventObtain.recycle();
                    return true;
                }
                this.mScrollPointerId = motionEvent.getPointerId(0);
                int x10 = (int) (motionEvent.getX() + 0.5f);
                this.mLastTouchX = x10;
                this.mInitialTouchX = x10;
                int y10 = (int) (motionEvent.getY() + 0.5f);
                this.mLastTouchY = y10;
                this.mInitialTouchY = y10;
                if (zE) {
                    i7 = zD2;
                    i7 = (zD2 ? 1 : 0) | 2;
                }
                i7 = zD2;
                startNestedScroll(i7, 0);
                this.mVelocityTracker.addMovement(motionEventObtain);
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        Runnable runnable = this.mItemAnimatorRunner;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        postOnAnimation(runnable);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z10) {
        this.mDispatchItemsChangedEvent = z10 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(s1 s1Var, v0 v0Var) {
        s1Var.setFlags(0, 8192);
        if (this.mState.f2025h && s1Var.isUpdated() && !s1Var.isRemoved() && !s1Var.shouldIgnore()) {
            this.mViewInfoStore.f1923b.e(s1Var, getChangedHolderKey(s1Var));
        }
        l.l lVar = this.mViewInfoStore.f1922a;
        d2 d2VarA = (d2) lVar.getOrDefault(s1Var, null);
        if (d2VarA == null) {
            d2VarA = d2.a();
            lVar.put(s1Var, d2VarA);
        }
        d2VarA.f1892b = v0Var;
        d2VarA.f1891a |= 4;
    }

    public void removeAndRecycleViews() {
        w0 w0Var = this.mItemAnimator;
        if (w0Var != null) {
            w0Var.e();
        }
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.k0(this.mRecycler);
            this.mLayout.l0(this.mRecycler);
        }
        i1 i1Var = this.mRecycler;
        i1Var.f1952a.clear();
        i1Var.e();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        i iVar = this.mChildHelper;
        n0 n0Var = iVar.f1949a;
        int iIndexOfChild = n0Var.f1993a.indexOfChild(view);
        boolean z10 = true;
        if (iIndexOfChild == -1) {
            iVar.j(view);
        } else {
            l9.g gVar = iVar.f1950b;
            if (gVar.d(iIndexOfChild)) {
                gVar.g(iIndexOfChild);
                iVar.j(view);
                n0Var.b(iIndexOfChild);
            } else {
                z10 = false;
            }
        }
        if (z10) {
            s1 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.k(childViewHolderInt);
            this.mRecycler.h(childViewHolderInt);
        }
        stopInterceptRequestLayout(!z10);
        return z10;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        s1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb.append(childViewHolderInt);
                throw new IllegalArgumentException(a0.c.k(this, sb));
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z10);
    }

    public void removeItemDecoration(x0 x0Var) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            a1Var.c("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(x0Var);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i7) {
        int itemDecorationCount = getItemDecorationCount();
        if (i7 >= 0 && i7 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i7));
            return;
        }
        throw new IndexOutOfBoundsException(i7 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(c1 c1Var) {
        List<c1> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(c1Var);
    }

    public void removeOnItemTouchListener(e1 e1Var) {
        this.mOnItemTouchListeners.remove(e1Var);
        if (this.mInterceptingOnItemTouchListener == e1Var) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(f1 f1Var) {
        List<f1> list = this.mScrollListeners;
        if (list != null) {
            list.remove(f1Var);
        }
    }

    public void removeRecyclerListener(j1 j1Var) {
        this.mRecyclerListeners.remove(j1Var);
    }

    public void repositionShadowingViews() {
        s1 s1Var;
        int iE = this.mChildHelper.e();
        for (int i7 = 0; i7 < iE; i7++) {
            View viewD = this.mChildHelper.d(i7);
            s1 childViewHolder = getChildViewHolder(viewD);
            if (childViewHolder != null && (s1Var = childViewHolder.mShadowingHolder) != null) {
                View view = s1Var.itemView;
                int left = viewD.getLeft();
                int top = viewD.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        o1 o1Var = this.mLayout.f1845e;
        if ((o1Var == null || !o1Var.g()) && !isComputingLayout() && view2 != null) {
            i(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.mLayout.o0(this, view, rect, z10, false);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mOnItemTouchListeners.get(i7).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.mInterceptRequestLayoutDepth != 0 || this.mLayoutSuppressed) {
            this.mLayoutWasDefered = true;
        } else {
            super.requestLayout();
        }
    }

    public void saveOldPositions() {
        int iH = this.mChildHelper.h();
        for (int i7 = 0; i7 < iH; i7++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i7));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i7, int i10) {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zD = a1Var.d();
        boolean zE = this.mLayout.e();
        if (zD || zE) {
            if (!zD) {
                i7 = 0;
            }
            if (!zE) {
                i10 = 0;
            }
            scrollByInternal(i7, i10, null, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:35:0x0102 A[DONT_INVERT, PHI: r7
      0x0102: PHI (r7v9 boolean) = (r7v7 boolean), (r7v10 boolean) binds: [B:33:0x00e9, B:31:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x0104  */
    /* JADX WARN: Code duplicated, block: B:40:0x010c  */
    public boolean scrollByInternal(int i7, int i10, MotionEvent motionEvent, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        float f2;
        boolean z10;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i7, i10, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            i14 = i7 - i16;
            i15 = i10 - i17;
            i13 = i17;
            i12 = i16;
        } else {
            i12 = 0;
            i13 = 0;
            i14 = 0;
            i15 = 0;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i12, i13, i14, i15, this.mScrollOffset, i11, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i18 = iArr4[0];
        int i19 = i14 - i18;
        int i20 = iArr4[1];
        int i21 = i15 - i20;
        boolean z11 = (i18 == 0 && i20 == 0) ? false : true;
        int i22 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i23 = iArr5[0];
        this.mLastTouchX = i22 - i23;
        int i24 = this.mLastTouchY;
        int i25 = iArr5[1];
        this.mLastTouchY = i24 - i25;
        int[] iArr6 = this.mNestedOffsets;
        iArr6[0] = iArr6[0] + i23;
        iArr6[1] = iArr6[1] + i25;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !ra.i.e(motionEvent, 8194)) {
                float x5 = motionEvent.getX();
                float f10 = i19;
                float y5 = motionEvent.getY();
                float f11 = i21;
                if (f10 < 0.0f) {
                    ensureLeftGlow();
                    f2 = 0.0f;
                    androidx.core.widget.e.a(this.mLeftGlow, (-f10) / getWidth(), 1.0f - (y5 / getHeight()));
                } else {
                    f2 = 0.0f;
                    if (f10 > 0.0f) {
                        ensureRightGlow();
                        androidx.core.widget.e.a(this.mRightGlow, f10 / getWidth(), y5 / getHeight());
                    } else {
                        z10 = false;
                    }
                    if (f11 < f2) {
                        ensureTopGlow();
                        androidx.core.widget.e.a(this.mTopGlow, (-f11) / getHeight(), x5 / getWidth());
                    } else if (f11 > f2) {
                        ensureBottomGlow();
                        androidx.core.widget.e.a(this.mBottomGlow, f11 / getHeight(), 1.0f - (x5 / getWidth()));
                    } else if (z10 || f10 != f2 || f11 != f2) {
                        WeakHashMap weakHashMap = i0.o0.f6329a;
                        postInvalidateOnAnimation();
                    }
                    z10 = true;
                    if (z10) {
                        WeakHashMap weakHashMap2 = i0.o0.f6329a;
                        postInvalidateOnAnimation();
                    } else {
                        WeakHashMap weakHashMap3 = i0.o0.f6329a;
                        postInvalidateOnAnimation();
                    }
                }
                z10 = true;
                if (f11 < f2) {
                    ensureTopGlow();
                    androidx.core.widget.e.a(this.mTopGlow, (-f11) / getHeight(), x5 / getWidth());
                } else if (f11 > f2) {
                    ensureBottomGlow();
                    androidx.core.widget.e.a(this.mBottomGlow, f11 / getHeight(), 1.0f - (x5 / getWidth()));
                } else if (z10) {
                    WeakHashMap weakHashMap4 = i0.o0.f6329a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap5 = i0.o0.f6329a;
                    postInvalidateOnAnimation();
                }
                z10 = true;
                if (z10) {
                    WeakHashMap weakHashMap6 = i0.o0.f6329a;
                    postInvalidateOnAnimation();
                } else {
                    WeakHashMap weakHashMap7 = i0.o0.f6329a;
                    postInvalidateOnAnimation();
                }
            }
            considerReleasingGlowsOnScroll(i7, i10);
        }
        if (i12 != 0 || i13 != 0) {
            dispatchOnScrolled(i12, i13);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z11 && i12 == 0 && i13 == 0) ? false : true;
    }

    public void scrollStep(int i7, int i10, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        Trace.beginSection(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iQ0 = i7 != 0 ? this.mLayout.q0(i7, this.mRecycler, this.mState) : 0;
        int iS0 = i10 != 0 ? this.mLayout.s0(i10, this.mRecycler, this.mState) : 0;
        Trace.endSection();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iQ0;
            iArr[1] = iS0;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i7, int i10) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i7) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            a1Var.r0(i7);
            awakenScrollBars();
        }
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (shouldDeferAccessibilityEvent(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(u1 u1Var) {
        this.mAccessibilityDelegate = u1Var;
        i0.o0.j(this, u1Var);
    }

    public void setAdapter(p0 p0Var) {
        setLayoutFrozen(false);
        k(p0Var, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(s0 s0Var) {
        if (s0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(s1 s1Var, int i7) {
        if (isComputingLayout()) {
            s1Var.mPendingAccessibilityState = i7;
            this.mPendingAccessibilityImportanceChange.add(s1Var);
            return false;
        }
        View view = s1Var.itemView;
        WeakHashMap weakHashMap = i0.o0.f6329a;
        view.setImportantForAccessibility(i7);
        return true;
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.mClipToPadding) {
            invalidateGlows();
        }
        this.mClipToPadding = z10;
        super.setClipToPadding(z10);
        if (this.mFirstLayoutComplete) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(t0 t0Var) {
        t0Var.getClass();
        this.mEdgeEffectFactory = t0Var;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z10) {
        this.mHasFixedSize = z10;
    }

    public void setItemAnimator(w0 w0Var) {
        w0 w0Var2 = this.mItemAnimator;
        if (w0Var2 != null) {
            w0Var2.e();
            this.mItemAnimator.f2079a = null;
        }
        this.mItemAnimator = w0Var;
        if (w0Var != null) {
            w0Var.f2079a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i7) {
        i1 i1Var = this.mRecycler;
        i1Var.f1955e = i7;
        i1Var.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(a1 a1Var) {
        RecyclerView recyclerView;
        if (a1Var == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            w0 w0Var = this.mItemAnimator;
            if (w0Var != null) {
                w0Var.e();
            }
            this.mLayout.k0(this.mRecycler);
            this.mLayout.l0(this.mRecycler);
            i1 i1Var = this.mRecycler;
            i1Var.f1952a.clear();
            i1Var.e();
            if (this.mIsAttached) {
                a1 a1Var2 = this.mLayout;
                a1Var2.f1847g = false;
                a1Var2.T(this);
            }
            this.mLayout.x0(null);
            this.mLayout = null;
        } else {
            i1 i1Var2 = this.mRecycler;
            i1Var2.f1952a.clear();
            i1Var2.e();
        }
        i iVar = this.mChildHelper;
        iVar.f1950b.h();
        ArrayList arrayList = iVar.f1951c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = iVar.f1949a.f1993a;
            if (size < 0) {
                break;
            }
            s1 childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = recyclerView.getChildAt(i7);
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.mLayout = a1Var;
        if (a1Var != null) {
            if (a1Var.f1843b != null) {
                StringBuilder sb = new StringBuilder("LayoutManager ");
                sb.append(a1Var);
                sb.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(a0.c.k(a1Var.f1843b, sb));
            }
            a1Var.x0(this);
            if (this.mIsAttached) {
                this.mLayout.f1847g = true;
            }
        }
        this.mRecycler.l();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        i0.q scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = i0.o0.f6329a;
            i0.f0.z(scrollingChildHelper.f6334c);
        }
        scrollingChildHelper.d = z10;
    }

    public void setOnFlingListener(d1 d1Var) {
        this.mOnFlingListener = d1Var;
    }

    @Deprecated
    public void setOnScrollListener(f1 f1Var) {
        this.mScrollListener = f1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.mPreserveFocusAfterLayout = z10;
    }

    public void setRecycledViewPool(h1 h1Var) {
        i1 i1Var = this.mRecycler;
        h1 h1Var2 = i1Var.f1957g;
        if (h1Var2 != null) {
            h1Var2.f1948b--;
        }
        i1Var.f1957g = h1Var;
        if (h1Var == null || i1Var.f1958h.getAdapter() == null) {
            return;
        }
        i1Var.f1957g.f1948b++;
    }

    @Deprecated
    public void setRecyclerListener(j1 j1Var) {
    }

    public void setScrollState(int i7) {
        o1 o1Var;
        if (i7 == this.mScrollState) {
            return;
        }
        this.mScrollState = i7;
        if (i7 != 2) {
            r1 r1Var = this.mViewFlinger;
            r1Var.f2039g.removeCallbacks(r1Var);
            r1Var.f2036c.abortAnimation();
            a1 a1Var = this.mLayout;
            if (a1Var != null && (o1Var = a1Var.f1845e) != null) {
                o1Var.o();
            }
        }
        dispatchOnScrollStateChanged(i7);
    }

    public void setScrollingTouchSlop(int i7) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i7 != 0) {
            if (i7 == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i7 + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(q1 q1Var) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int contentChangeTypes = accessibilityEvent != null ? accessibilityEvent.getContentChangeTypes() : 0;
        this.mEatenAccessibilityChangeFlags |= contentChangeTypes != 0 ? contentChangeTypes : 0;
        return true;
    }

    public void smoothScrollBy(int i7, int i10) {
        smoothScrollBy(i7, i10, null);
    }

    public void smoothScrollToPosition(int i7) {
        if (this.mLayoutSuppressed) {
            return;
        }
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            a1Var.B0(this, i7);
        }
    }

    public void startInterceptRequestLayout() {
        int i7 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i7;
        if (i7 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i7) {
        return getScrollingChildHelper().g(i7, 0);
    }

    public void stopInterceptRequestLayout(boolean z10) {
        if (this.mInterceptRequestLayoutDepth < 1) {
            this.mInterceptRequestLayoutDepth = 1;
        }
        if (!z10 && !this.mLayoutSuppressed) {
            this.mLayoutWasDefered = false;
        }
        if (this.mInterceptRequestLayoutDepth == 1) {
            if (z10 && this.mLayoutWasDefered && !this.mLayoutSuppressed && this.mLayout != null && this.mAdapter != null) {
                dispatchLayout();
            }
            if (!this.mLayoutSuppressed) {
                this.mLayoutWasDefered = false;
            }
        }
        this.mInterceptRequestLayoutDepth--;
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().h(0);
    }

    public void stopScroll() {
        o1 o1Var;
        setScrollState(0);
        r1 r1Var = this.mViewFlinger;
        r1Var.f2039g.removeCallbacks(r1Var);
        r1Var.f2036c.abortAnimation();
        a1 a1Var = this.mLayout;
        if (a1Var == null || (o1Var = a1Var.f1845e) == null) {
            return;
        }
        o1Var.o();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.mLayoutSuppressed) {
            assertNotInLayoutOrScroll("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.mLayoutSuppressed = true;
                this.mIgnoreMotionEventTillDown = true;
                stopScroll();
                return;
            }
            this.mLayoutSuppressed = false;
            if (this.mLayoutWasDefered && this.mLayout != null && this.mAdapter != null) {
                requestLayout();
            }
            this.mLayoutWasDefered = false;
        }
    }

    public void swapAdapter(p0 p0Var, boolean z10) {
        setLayoutFrozen(false);
        k(p0Var, true, z10);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i7, int i10, Object obj) {
        int i11;
        int i12;
        int iH = this.mChildHelper.h();
        int i13 = i10 + i7;
        for (int i14 = 0; i14 < iH; i14++) {
            View viewG = this.mChildHelper.g(i14);
            s1 childViewHolderInt = getChildViewHolderInt(viewG);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i7 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((b1) viewG.getLayoutParams()).f1862c = true;
            }
        }
        i1 i1Var = this.mRecycler;
        ArrayList arrayList = i1Var.f1954c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            s1 s1Var = (s1) arrayList.get(size);
            if (s1Var != null && (i11 = s1Var.mPosition) >= i7 && i11 < i13) {
                s1Var.addFlags(2);
                i1Var.f(size);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    public s1 findViewHolderForPosition(int i7, boolean z10) {
        i iVar;
        int iH = this.mChildHelper.h();
        s1 s1Var = null;
        for (int i10 = 0; i10 < iH; i10++) {
            s1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z10) {
                    if (childViewHolderInt.mPosition != i7) {
                        continue;
                    } else {
                        iVar = this.mChildHelper;
                        if (iVar.f1951c.contains(childViewHolderInt.itemView)) {
                            return childViewHolderInt;
                        }
                        s1Var = childViewHolderInt;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i7) {
                    continue;
                } else {
                    iVar = this.mChildHelper;
                    if (iVar.f1951c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    s1Var = childViewHolderInt;
                }
            }
        }
        return s1Var;
    }

    public void onExitLayoutOrScroll(boolean z10) {
        int i7 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i7;
        if (i7 < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z10) {
                int i10 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if (i10 != 0 && isAccessibilityEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    accessibilityEventObtain.setContentChangeTypes(i10);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i7, int i10, Interpolator interpolator) {
        smoothScrollBy(i7, i10, interpolator, Integer.MIN_VALUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet, int i7) {
        ClassLoader classLoader;
        Constructor constructor;
        super(context, attributeSet, i7);
        int i10 = 1;
        this.mObserver = new k1(this);
        this.mRecycler = new i1(this);
        this.mViewInfoStore = new f2();
        this.mUpdateChildViewsRunnable = new l0(this, 0);
        this.mTempRect = new Rect();
        this.mTempRect2 = new Rect();
        this.mTempRectF = new RectF();
        this.mRecyclerListeners = new ArrayList();
        this.mItemDecorations = new ArrayList<>();
        this.mOnItemTouchListeners = new ArrayList<>();
        this.mInterceptRequestLayoutDepth = 0;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        this.mLayoutOrScrollCounter = 0;
        this.mDispatchScrollCounter = 0;
        this.mEdgeEffectFactory = new t0();
        p pVar = new p();
        Object[] objArr = null;
        pVar.f2079a = null;
        pVar.f2080b = new ArrayList();
        pVar.f2081c = 120L;
        pVar.d = 120L;
        pVar.f2082e = 250L;
        pVar.f2083f = 250L;
        pVar.f2008g = true;
        pVar.f2009h = new ArrayList();
        pVar.f2010i = new ArrayList();
        pVar.j = new ArrayList();
        pVar.f2011k = new ArrayList();
        pVar.f2012l = new ArrayList();
        pVar.f2013m = new ArrayList();
        pVar.f2014n = new ArrayList();
        pVar.f2015o = new ArrayList();
        pVar.f2016p = new ArrayList();
        pVar.f2017q = new ArrayList();
        pVar.f2018r = new ArrayList();
        this.mItemAnimator = pVar;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new r1(this);
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new v() : null;
        p1 p1Var = new p1();
        p1Var.f2019a = -1;
        p1Var.f2020b = 0;
        p1Var.f2021c = 0;
        p1Var.d = 1;
        p1Var.f2022e = 0;
        p1Var.f2023f = false;
        p1Var.f2024g = false;
        p1Var.f2025h = false;
        p1Var.f2026i = false;
        p1Var.j = false;
        p1Var.f2027k = false;
        this.mState = p1Var;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new n0(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new l0(this, i10);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new n0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = i0.p0.a(viewConfiguration);
        this.mScaledVerticalScrollFactor = i0.p0.b(viewConfiguration);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.f2079a = this.mItemAnimatorListener;
        initAdapterManager();
        this.mChildHelper = new i(new n0(this));
        WeakHashMap weakHashMap = i0.o0.f6329a;
        if (i0.i0.c(this) == 0) {
            i0.i0.m(this, 8);
        }
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new u1(this));
        int[] iArr = R$styleable.RecyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        i0.l0.d(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i7, 0);
        String string = typedArrayObtainStyledAttributes.getString(R$styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(R$styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.mClipToPadding = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_android_clipToPadding, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.RecyclerView_fastScrollEnabled, false);
        this.mEnableFastScroller = z10;
        if (z10) {
            initFastScroller((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(R$styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        if (string != null) {
            String strTrim = string.trim();
            if (!strTrim.isEmpty()) {
                if (strTrim.charAt(0) == '.') {
                    strTrim = context.getPackageName() + strTrim;
                } else if (!strTrim.contains(".")) {
                    strTrim = RecyclerView.class.getPackage().getName() + '.' + strTrim;
                }
                String str = strTrim;
                try {
                    if (isInEditMode()) {
                        classLoader = getClass().getClassLoader();
                    } else {
                        classLoader = context.getClassLoader();
                    }
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(a1.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i7), 0};
                    } catch (NoSuchMethodException e10) {
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e11) {
                            e11.initCause(e10);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e11);
                        }
                    }
                    constructor.setAccessible(true);
                    setLayoutManager((a1) constructor.newInstance(objArr));
                } catch (ClassCastException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e12);
                } catch (ClassNotFoundException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e13);
                } catch (IllegalAccessException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e14);
                } catch (InstantiationException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                } catch (InvocationTargetException e16) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e16);
                }
            }
        }
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i7, 0);
        i0.l0.d(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i7, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
    }

    public boolean dispatchNestedPreScroll(int i7, int i10, int[] iArr, int[] iArr2, int i11) {
        return getScrollingChildHelper().c(i7, i10, iArr, iArr2, i11);
    }

    public boolean dispatchNestedScroll(int i7, int i10, int i11, int i12, int[] iArr, int i13) {
        return getScrollingChildHelper().d(i7, i10, i11, i12, iArr, i13, null);
    }

    public boolean hasNestedScrollingParent(int i7) {
        return getScrollingChildHelper().f(i7);
    }

    public void smoothScrollBy(int i7, int i10, Interpolator interpolator, int i11) {
        smoothScrollBy(i7, i10, interpolator, i11, false);
    }

    public boolean startNestedScroll(int i7, int i10) {
        return getScrollingChildHelper().g(i7, i10);
    }

    public void stopNestedScroll(int i7) {
        getScrollingChildHelper().h(i7);
    }

    public void smoothScrollBy(int i7, int i10, Interpolator interpolator, int i11, boolean z10) {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!a1Var.d()) {
            i7 = 0;
        }
        if (!this.mLayout.e()) {
            i10 = 0;
        }
        if (i7 == 0 && i10 == 0) {
            return;
        }
        if (i11 != Integer.MIN_VALUE && i11 <= 0) {
            scrollBy(i7, i10);
            return;
        }
        if (z10) {
            int i12 = i7 != 0 ? 1 : 0;
            if (i10 != 0) {
                i12 |= 2;
            }
            startNestedScroll(i12, 1);
        }
        this.mViewFlinger.b(i7, i10, interpolator, i11);
    }

    public final void dispatchNestedScroll(int i7, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().d(i7, i10, i11, i12, iArr, i13, iArr2);
    }

    public void addItemDecoration(x0 x0Var) {
        addItemDecoration(x0Var, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        a1 a1Var = this.mLayout;
        if (a1Var != null) {
            return a1Var.t(layoutParams);
        }
        throw new IllegalStateException(a0.c.k(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
