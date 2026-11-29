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
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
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
import com.allawn.cryptography.util.cbor.CborTagType;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import okio.Segment;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements androidx.core.view.r {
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
    y1 mAccessibilityDelegate;
    private final AccessibilityManager mAccessibilityManager;
    t0 mAdapter;
    b mAdapterHelper;
    boolean mAdapterUpdateDuringMeasure;
    private EdgeEffect mBottomGlow;
    private w0 mChildDrawingOrderCallback;
    m mChildHelper;
    boolean mClipToPadding;
    boolean mDataSetHasChangedAfterLayout;
    boolean mDispatchItemsChangedEvent;
    private int mDispatchScrollCounter;
    private int mEatenAccessibilityChangeFlags;
    private x0 mEdgeEffectFactory;
    boolean mEnableFastScroller;
    boolean mFirstLayoutComplete;
    b0 mGapWorker;
    boolean mHasFixedSize;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private int mInterceptRequestLayoutDepth;
    private i1 mInterceptingOnItemTouchListener;
    boolean mIsAttached;
    a1 mItemAnimator;
    private y0 mItemAnimatorListener;
    private Runnable mItemAnimatorRunner;
    final ArrayList<b1> mItemDecorations;
    boolean mItemsAddedOrRemoved;
    boolean mItemsChanged;
    private int mLastAutoMeasureNonExactMeasuredHeight;
    private int mLastAutoMeasureNonExactMeasuredWidth;
    private boolean mLastAutoMeasureSkippedDueToExact;
    private int mLastTouchX;
    private int mLastTouchY;
    e1 mLayout;
    private int mLayoutOrScrollCounter;
    boolean mLayoutSuppressed;
    boolean mLayoutWasDefered;
    private EdgeEffect mLeftGlow;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mMinMaxLayoutPositions;
    private final int[] mNestedOffsets;
    private final o1 mObserver;
    private List<g1> mOnChildAttachStateListeners;
    private h1 mOnFlingListener;
    private final ArrayList<i1> mOnItemTouchListeners;
    final List<w1> mPendingAccessibilityImportanceChange;
    SavedState mPendingSavedState;
    boolean mPostedAnimatorRunner;
    z mPrefetchRegistry;
    private boolean mPreserveFocusAfterLayout;
    final m1 mRecycler;
    n1 mRecyclerListener;
    final List<n1> mRecyclerListeners;
    final int[] mReusableIntPair;
    private EdgeEffect mRightGlow;
    private float mScaledHorizontalScrollFactor;
    private float mScaledVerticalScrollFactor;
    private j1 mScrollListener;
    private List<j1> mScrollListeners;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private androidx.core.view.s mScrollingChildHelper;
    final t1 mState;
    final Rect mTempRect;
    private final Rect mTempRect2;
    final RectF mTempRectF;
    private EdgeEffect mTopGlow;
    private int mTouchSlop;
    final Runnable mUpdateChildViewsRunnable;
    private VelocityTracker mVelocityTracker;
    final v1 mViewFlinger;
    private final i2 mViewInfoProcessCallback;
    final j2 mViewInfoStore;
    private static final int[] NESTED_SCROLLING_ATTRS = {R.attr.nestedScrollingEnabled};
    static final boolean FORCE_INVALIDATE_DISPLAY_LIST = false;
    static final boolean ALLOW_SIZE_IN_UNSPECIFIED_SPEC = true;
    static final boolean POST_UPDATES_ON_ANIMATION = true;
    static final boolean ALLOW_THREAD_GAP_WORK = true;
    private static final boolean FORCE_ABS_FOCUS_SEARCH_DIRECTION = false;
    private static final boolean IGNORE_DETACHED_FOCUSED_CHILD = false;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new p1();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Parcelable f2003a;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f2003a = parcel.readParcelable(classLoader == null ? e1.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i9) {
            super.writeToParcel(parcel, i9);
            parcel.writeParcelable(this.f2003a, 0);
        }
    }

    static {
        Class cls = Integer.TYPE;
        LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE = new Class[]{Context.class, AttributeSet.class, cls, cls};
        sQuinticInterpolator = new q0();
    }

    public RecyclerView(Context context) {
        this(context, null);
    }

    public static void clearNestedRecyclerViewIfNotNested(w1 w1Var) {
        WeakReference<RecyclerView> weakReference = w1Var.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == w1Var.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            w1Var.mNestedRecyclerView = null;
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
        for (int i9 = 0; i9 < childCount; i9++) {
            RecyclerView recyclerViewFindNestedRecyclerView = findNestedRecyclerView(viewGroup.getChildAt(i9));
            if (recyclerViewFindNestedRecyclerView != null) {
                return recyclerViewFindNestedRecyclerView;
            }
        }
        return null;
    }

    public static w1 getChildViewHolderInt(View view) {
        if (view == null) {
            return null;
        }
        return ((f1) view.getLayoutParams()).f2095a;
    }

    public static void getDecoratedBoundsWithMarginsInt(View view, Rect rect) {
        f1 f1Var = (f1) view.getLayoutParams();
        Rect rect2 = f1Var.f2096b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) f1Var).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) f1Var).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) f1Var).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) f1Var).bottomMargin);
    }

    private androidx.core.view.s getScrollingChildHelper() {
        if (this.mScrollingChildHelper == null) {
            this.mScrollingChildHelper = new androidx.core.view.s(this);
        }
        return this.mScrollingChildHelper;
    }

    public final void a(w1 w1Var) {
        View view = w1Var.itemView;
        boolean z10 = view.getParent() == this;
        this.mRecycler.k(getChildViewHolder(view));
        if (w1Var.isTmpDetached()) {
            this.mChildHelper.b(view, -1, view.getLayoutParams(), true);
            return;
        }
        if (!z10) {
            this.mChildHelper.a(view, -1, true);
            return;
        }
        m mVar = this.mChildHelper;
        int iIndexOfChild = mVar.f2160a.f2195a.indexOfChild(view);
        if (iIndexOfChild >= 0) {
            mVar.f2161b.i(iIndexOfChild);
            mVar.i(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    public void absorbGlows(int i9, int i10) {
        if (i9 < 0) {
            ensureLeftGlow();
            if (this.mLeftGlow.isFinished()) {
                this.mLeftGlow.onAbsorb(-i9);
            }
        } else if (i9 > 0) {
            ensureRightGlow();
            if (this.mRightGlow.isFinished()) {
                this.mRightGlow.onAbsorb(i9);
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
        if (i9 == 0 && i10 == 0) {
            return;
        }
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.k(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i9, int i10) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.getClass();
        }
        super.addFocusables(arrayList, i9, i10);
    }

    public void addItemDecoration(b1 b1Var, int i9) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.c("Cannot add item decoration during a scroll  or layout");
        }
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i9 < 0) {
            this.mItemDecorations.add(b1Var);
        } else {
            this.mItemDecorations.add(i9, b1Var);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void addOnChildAttachStateChangeListener(g1 g1Var) {
        if (this.mOnChildAttachStateListeners == null) {
            this.mOnChildAttachStateListeners = new ArrayList();
        }
        this.mOnChildAttachStateListeners.add(g1Var);
    }

    public void addOnItemTouchListener(i1 i1Var) {
        this.mOnItemTouchListeners.add(i1Var);
    }

    public void addOnScrollListener(j1 j1Var) {
        if (this.mScrollListeners == null) {
            this.mScrollListeners = new ArrayList();
        }
        this.mScrollListeners.add(j1Var);
    }

    public void addRecyclerListener(n1 n1Var) {
        v6.a.f("'listener' arg cannot be null.", n1Var != null);
        this.mRecyclerListeners.add(n1Var);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    public void animateAppearance(w1 w1Var, z0 z0Var, z0 z0Var2) {
        boolean zG;
        w1Var.setIsRecyclable(false);
        t tVar = (t) this.mItemAnimator;
        if (z0Var != null) {
            tVar.getClass();
            int i9 = z0Var.f2267a;
            int i10 = z0Var2.f2267a;
            if (i9 == i10 && z0Var.f2268b == z0Var2.f2268b) {
                tVar.l(w1Var);
                w1Var.itemView.setAlpha(0.0f);
                tVar.f2209i.add(w1Var);
                zG = true;
            } else {
                zG = tVar.g(w1Var, i9, z0Var.f2268b, i10, z0Var2.f2268b);
            }
        } else {
            tVar.l(w1Var);
            w1Var.itemView.setAlpha(0.0f);
            tVar.f2209i.add(w1Var);
            zG = true;
        }
        if (zG) {
            postAnimationRunner();
        }
    }

    public void animateDisappearance(w1 w1Var, z0 z0Var, z0 z0Var2) {
        boolean zG;
        a(w1Var);
        w1Var.setIsRecyclable(false);
        t tVar = (t) this.mItemAnimator;
        tVar.getClass();
        int i9 = z0Var.f2267a;
        int i10 = z0Var.f2268b;
        View view = w1Var.itemView;
        int left = z0Var2 == null ? view.getLeft() : z0Var2.f2267a;
        int top = z0Var2 == null ? view.getTop() : z0Var2.f2268b;
        if (w1Var.isRemoved() || (i9 == left && i10 == top)) {
            tVar.l(w1Var);
            tVar.f2208h.add(w1Var);
            zG = true;
        } else {
            view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
            zG = tVar.g(w1Var, i9, i10, left, top);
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
            throw new IllegalStateException(androidx.view.e.i(this, androidx.view.e.s(str)));
        }
        throw new IllegalStateException(androidx.view.e.i(this, new StringBuilder("Cannot call this method unless RecyclerView is computing a layout or scrolling")));
    }

    public void assertNotInLayoutOrScroll(String str) {
        if (isComputingLayout()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException(androidx.view.e.i(this, new StringBuilder("Cannot call this method while RecyclerView is computing a layout or scrolling")));
        }
        if (this.mDispatchScrollCounter > 0) {
            Log.w(TAG, "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException(androidx.view.e.i(this, new StringBuilder(""))));
        }
    }

    public final void b() {
        h2 h2Var;
        this.mState.a(1);
        fillRemainingScrollValues(this.mState);
        this.mState.f2225i = false;
        startInterceptRequestLayout();
        j2 j2Var = this.mViewInfoStore;
        j2Var.f2140a.clear();
        j2Var.f2141b.b();
        onEnterLayoutOrScroll();
        h();
        View focusedChild = (this.mPreserveFocusAfterLayout && hasFocus() && this.mAdapter != null) ? getFocusedChild() : null;
        w1 w1VarFindContainingViewHolder = focusedChild == null ? null : findContainingViewHolder(focusedChild);
        if (w1VarFindContainingViewHolder == null) {
            t1 t1Var = this.mState;
            t1Var.f2229m = -1L;
            t1Var.f2228l = -1;
            t1Var.f2230n = -1;
        } else {
            this.mState.f2229m = this.mAdapter.hasStableIds() ? w1VarFindContainingViewHolder.getItemId() : -1L;
            t1 t1Var2 = this.mState;
            t1Var2.f2228l = this.mDataSetHasChangedAfterLayout ? -1 : w1VarFindContainingViewHolder.isRemoved() ? w1VarFindContainingViewHolder.mOldPosition : w1VarFindContainingViewHolder.getAbsoluteAdapterPosition();
            t1 t1Var3 = this.mState;
            View focusedChild2 = w1VarFindContainingViewHolder.itemView;
            int id2 = focusedChild2.getId();
            while (!focusedChild2.isFocused() && (focusedChild2 instanceof ViewGroup) && focusedChild2.hasFocus()) {
                focusedChild2 = ((ViewGroup) focusedChild2).getFocusedChild();
                if (focusedChild2.getId() != -1) {
                    id2 = focusedChild2.getId();
                }
            }
            t1Var3.f2230n = id2;
        }
        t1 t1Var4 = this.mState;
        t1Var4.f2224h = t1Var4.f2226j && this.mItemsChanged;
        this.mItemsChanged = false;
        this.mItemsAddedOrRemoved = false;
        t1Var4.f2223g = t1Var4.f2227k;
        t1Var4.f2221e = this.mAdapter.getItemCount();
        e(this.mMinMaxLayoutPositions);
        if (this.mState.f2226j) {
            int iE = this.mChildHelper.e();
            for (int i9 = 0; i9 < iE; i9++) {
                w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i9));
                if (!childViewHolderInt.shouldIgnore() && (!childViewHolderInt.isInvalid() || this.mAdapter.hasStableIds())) {
                    a1 a1Var = this.mItemAnimator;
                    a1.b(childViewHolderInt);
                    childViewHolderInt.getUnmodifiedPayloads();
                    a1Var.getClass();
                    z0 z0Var = new z0();
                    z0Var.a(childViewHolderInt);
                    k.j jVar = this.mViewInfoStore.f2140a;
                    h2 h2VarA = (h2) jVar.getOrDefault(childViewHolderInt, null);
                    if (h2VarA == null) {
                        h2VarA = h2.a();
                        jVar.put(childViewHolderInt, h2VarA);
                    }
                    h2VarA.f2125b = z0Var;
                    h2VarA.f2124a |= 4;
                    if (this.mState.f2224h && childViewHolderInt.isUpdated() && !childViewHolderInt.isRemoved() && !childViewHolderInt.shouldIgnore() && !childViewHolderInt.isInvalid()) {
                        this.mViewInfoStore.f2141b.e(childViewHolderInt, getChangedHolderKey(childViewHolderInt));
                    }
                }
            }
        }
        if (this.mState.f2227k) {
            saveOldPositions();
            t1 t1Var5 = this.mState;
            boolean z10 = t1Var5.f2222f;
            t1Var5.f2222f = false;
            this.mLayout.e0(this.mRecycler, t1Var5);
            this.mState.f2222f = z10;
            for (int i10 = 0; i10 < this.mChildHelper.e(); i10++) {
                w1 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i10));
                if (!childViewHolderInt2.shouldIgnore() && ((h2Var = (h2) this.mViewInfoStore.f2140a.getOrDefault(childViewHolderInt2, null)) == null || (h2Var.f2124a & 4) == 0)) {
                    a1.b(childViewHolderInt2);
                    boolean zHasAnyOfTheFlags = childViewHolderInt2.hasAnyOfTheFlags(Segment.SIZE);
                    a1 a1Var2 = this.mItemAnimator;
                    childViewHolderInt2.getUnmodifiedPayloads();
                    a1Var2.getClass();
                    z0 z0Var2 = new z0();
                    z0Var2.a(childViewHolderInt2);
                    if (zHasAnyOfTheFlags) {
                        recordAnimationInfoIfBouncedHiddenView(childViewHolderInt2, z0Var2);
                    } else {
                        k.j jVar2 = this.mViewInfoStore.f2140a;
                        h2 h2VarA2 = (h2) jVar2.getOrDefault(childViewHolderInt2, null);
                        if (h2VarA2 == null) {
                            h2VarA2 = h2.a();
                            jVar2.put(childViewHolderInt2, h2VarA2);
                        }
                        h2VarA2.f2124a |= 2;
                        h2VarA2.f2125b = z0Var2;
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
        this.mState.f2221e = this.mAdapter.getItemCount();
        this.mState.c = 0;
        if (this.mPendingSavedState != null && this.mAdapter.canRestoreState()) {
            Parcelable parcelable = this.mPendingSavedState.f2003a;
            if (parcelable != null) {
                this.mLayout.g0(parcelable);
            }
            this.mPendingSavedState = null;
        }
        t1 t1Var = this.mState;
        t1Var.f2223g = false;
        this.mLayout.e0(this.mRecycler, t1Var);
        t1 t1Var2 = this.mState;
        t1Var2.f2222f = false;
        t1Var2.f2226j = t1Var2.f2226j && this.mItemAnimator != null;
        t1Var2.d = 4;
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
    }

    public boolean canReuseUpdatedViewHolder(w1 w1Var) {
        a1 a1Var = this.mItemAnimator;
        if (a1Var != null) {
            t tVar = (t) a1Var;
            if (w1Var.getUnmodifiedPayloads().isEmpty() && tVar.f2207g && !w1Var.isInvalid()) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof f1) && this.mLayout.f((f1) layoutParams);
    }

    public void clearOldPositions() {
        int iH = this.mChildHelper.h();
        for (int i9 = 0; i9 < iH; i9++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i9));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.clearOldPosition();
            }
        }
        m1 m1Var = this.mRecycler;
        ArrayList arrayList = m1Var.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((w1) arrayList.get(i10)).clearOldPosition();
        }
        ArrayList arrayList2 = m1Var.f2162a;
        int size2 = arrayList2.size();
        for (int i11 = 0; i11 < size2; i11++) {
            ((w1) arrayList2.get(i11)).clearOldPosition();
        }
        ArrayList arrayList3 = m1Var.f2163b;
        if (arrayList3 != null) {
            int size3 = arrayList3.size();
            for (int i12 = 0; i12 < size3; i12++) {
                ((w1) m1Var.f2163b.get(i12)).clearOldPosition();
            }
        }
    }

    public void clearOnChildAttachStateChangeListeners() {
        List<g1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            list.clear();
        }
    }

    public void clearOnScrollListeners() {
        List<j1> list = this.mScrollListeners;
        if (list != null) {
            list.clear();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.d()) {
            return this.mLayout.j(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.d()) {
            return this.mLayout.k(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.d()) {
            return this.mLayout.l(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.e()) {
            return this.mLayout.m(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.e()) {
            return this.mLayout.n(this.mState);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        e1 e1Var = this.mLayout;
        if (e1Var != null && e1Var.e()) {
            return this.mLayout.o(this.mState);
        }
        return 0;
    }

    public void considerReleasingGlowsOnScroll(int i9, int i10) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.mLeftGlow;
        if (edgeEffect == null || edgeEffect.isFinished() || i9 <= 0) {
            zIsFinished = false;
        } else {
            this.mLeftGlow.onRelease();
            zIsFinished = this.mLeftGlow.isFinished();
        }
        EdgeEffect edgeEffect2 = this.mRightGlow;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i9 < 0) {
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
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.k(this);
        }
    }

    public void consumePendingUpdateOperations() {
        if (!this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout) {
            androidx.core.os.h.a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
            dispatchLayout();
            androidx.core.os.h.b();
            return;
        }
        if (this.mAdapterHelper.g()) {
            b bVar = this.mAdapterHelper;
            int i9 = bVar.f2041f;
            if ((i9 & 4) == 0 || (i9 & 11) != 0) {
                if (bVar.g()) {
                    androidx.core.os.h.a(TRACE_ON_DATA_SET_CHANGE_LAYOUT_TAG);
                    dispatchLayout();
                    androidx.core.os.h.b();
                    return;
                }
                return;
            }
            androidx.core.os.h.a(TRACE_HANDLE_ADAPTER_UPDATES_TAG);
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            this.mAdapterHelper.j();
            if (!this.mLayoutWasDefered) {
                int iE = this.mChildHelper.e();
                for (int i10 = 0; i10 < iE; i10++) {
                    w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i10));
                    if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.isUpdated()) {
                        dispatchLayout();
                    }
                }
                this.mAdapterHelper.b();
            }
            stopInterceptRequestLayout(true);
            onExitLayoutOrScroll();
            androidx.core.os.h.b();
        }
    }

    public final boolean d(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i9 = 0; i9 < size; i9++) {
            x xVar = (x) this.mOnItemTouchListeners.get(i9);
            if (xVar.f(motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = xVar;
                return true;
            }
        }
        return false;
    }

    public void defaultOnMeasure(int i9, int i10) {
        int paddingRight = getPaddingRight() + getPaddingLeft();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        setMeasuredDimension(e1.g(i9, paddingRight, androidx.core.view.e0.e(this)), e1.g(i10, getPaddingBottom() + getPaddingTop(), androidx.core.view.e0.d(this)));
    }

    public void dispatchChildAttached(View view) {
        w1 childViewHolderInt = getChildViewHolderInt(view);
        onChildAttachedToWindow(view);
        t0 t0Var = this.mAdapter;
        if (t0Var != null && childViewHolderInt != null) {
            t0Var.onViewAttachedToWindow(childViewHolderInt);
        }
        List<g1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).a(view);
            }
        }
    }

    public void dispatchChildDetached(View view) {
        w1 childViewHolderInt = getChildViewHolderInt(view);
        onChildDetachedFromWindow(view);
        t0 t0Var = this.mAdapter;
        if (t0Var != null && childViewHolderInt != null) {
            t0Var.onViewDetachedFromWindow(childViewHolderInt);
        }
        List<g1> list = this.mOnChildAttachStateListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mOnChildAttachStateListeners.get(size).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:170:0x0389  */
    /* JADX WARN: Code duplicated, block: B:172:0x0391  */
    /* JADX WARN: Code duplicated, block: B:175:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:177:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:183:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:185:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:190:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:193:0x03da  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e5 A[LOOP:3: B:189:0x03d1->B:196:0x03e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:199:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:202:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:205:0x0402 A[LOOP:4: B:198:0x03ee->B:205:0x0402, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x0407  */
    /* JADX WARN: Code duplicated, block: B:209:0x0410  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:241:0x03e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0405 A[EDGE_INSN: B:244:0x0405->B:206:0x0405 BREAK  A[LOOP:4: B:198:0x03ee->B:205:0x0402], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03ff A[SYNTHETIC] */
    public void dispatchLayout() {
        w1 w1VarFindViewHolderForItemId;
        int i9;
        int iB;
        int i10;
        int iMin;
        w1 w1VarFindViewHolderForAdapterPosition;
        w1 w1VarFindViewHolderForAdapterPosition2;
        int i11;
        View viewFindViewById;
        boolean zG;
        if (this.mAdapter == null) {
            Log.w(TAG, "No adapter attached; skipping layout");
            return;
        }
        if (this.mLayout == null) {
            Log.e(TAG, "No layout manager attached; skipping layout");
            return;
        }
        this.mState.f2225i = false;
        boolean z10 = this.mLastAutoMeasureSkippedDueToExact && !(this.mLastAutoMeasureNonExactMeasuredWidth == getWidth() && this.mLastAutoMeasureNonExactMeasuredHeight == getHeight());
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mLastAutoMeasureSkippedDueToExact = false;
        if (this.mState.d == 1) {
            b();
            this.mLayout.t0(this);
            c();
        } else {
            b bVar = this.mAdapterHelper;
            if ((bVar.c.isEmpty() || bVar.f2039b.isEmpty()) && !z10 && this.mLayout.f2091n == getWidth() && this.mLayout.f2092o == getHeight()) {
                this.mLayout.t0(this);
            } else {
                this.mLayout.t0(this);
                c();
            }
        }
        this.mState.a(4);
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        t1 t1Var = this.mState;
        t1Var.d = 1;
        View view = null;
        if (t1Var.f2226j) {
            for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
                w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(iE));
                if (!childViewHolderInt.shouldIgnore()) {
                    long changedHolderKey = getChangedHolderKey(childViewHolderInt);
                    this.mItemAnimator.getClass();
                    z0 z0Var = new z0();
                    z0Var.a(childViewHolderInt);
                    w1 w1Var = (w1) this.mViewInfoStore.f2141b.d(null, changedHolderKey);
                    if (w1Var == null || w1Var.shouldIgnore()) {
                        this.mViewInfoStore.a(childViewHolderInt, z0Var);
                    } else {
                        h2 h2Var = (h2) this.mViewInfoStore.f2140a.getOrDefault(w1Var, null);
                        boolean z11 = (h2Var == null || (h2Var.f2124a & 1) == 0) ? false : true;
                        h2 h2Var2 = (h2) this.mViewInfoStore.f2140a.getOrDefault(childViewHolderInt, null);
                        boolean z12 = (h2Var2 == null || (h2Var2.f2124a & 1) == 0) ? false : true;
                        if (z11 && w1Var == childViewHolderInt) {
                            this.mViewInfoStore.a(childViewHolderInt, z0Var);
                        } else {
                            z0 z0VarB = this.mViewInfoStore.b(w1Var, 4);
                            this.mViewInfoStore.a(childViewHolderInt, z0Var);
                            z0 z0VarB2 = this.mViewInfoStore.b(childViewHolderInt, 8);
                            if (z0VarB == null) {
                                int iE2 = this.mChildHelper.e();
                                for (int i12 = 0; i12 < iE2; i12++) {
                                    w1 childViewHolderInt2 = getChildViewHolderInt(this.mChildHelper.d(i12));
                                    if (childViewHolderInt2 != childViewHolderInt && getChangedHolderKey(childViewHolderInt2) == changedHolderKey) {
                                        t0 t0Var = this.mAdapter;
                                        if (t0Var == null || !t0Var.hasStableIds()) {
                                            StringBuilder sb2 = new StringBuilder("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:");
                                            sb2.append(childViewHolderInt2);
                                            sb2.append(" \n View Holder 2:");
                                            sb2.append(childViewHolderInt);
                                            throw new IllegalStateException(androidx.view.e.i(this, sb2));
                                        }
                                        StringBuilder sb3 = new StringBuilder("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:");
                                        sb3.append(childViewHolderInt2);
                                        sb3.append(" \n View Holder 2:");
                                        sb3.append(childViewHolderInt);
                                        throw new IllegalStateException(androidx.view.e.i(this, sb3));
                                    }
                                }
                                Log.e(TAG, "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + w1Var + " cannot be found but it is necessary for " + childViewHolderInt + exceptionLabel());
                            } else {
                                w1Var.setIsRecyclable(false);
                                if (z11) {
                                    a(w1Var);
                                }
                                if (w1Var != childViewHolderInt) {
                                    if (z12) {
                                        a(childViewHolderInt);
                                    }
                                    w1Var.mShadowedHolder = childViewHolderInt;
                                    a(w1Var);
                                    this.mRecycler.k(w1Var);
                                    childViewHolderInt.setIsRecyclable(false);
                                    childViewHolderInt.mShadowingHolder = w1Var;
                                }
                                if (this.mItemAnimator.a(w1Var, childViewHolderInt, z0VarB, z0VarB2)) {
                                    postAnimationRunner();
                                }
                            }
                        }
                    }
                }
            }
            j2 j2Var = this.mViewInfoStore;
            i2 i2Var = this.mViewInfoProcessCallback;
            k.j jVar = j2Var.f2140a;
            for (int i13 = jVar.c - 1; i13 >= 0; i13--) {
                w1 w1Var2 = (w1) jVar.h(i13);
                h2 h2Var3 = (h2) jVar.i(i13);
                int i14 = h2Var3.f2124a;
                if ((i14 & 3) == 3) {
                    RecyclerView recyclerView = ((r0) i2Var).f2195a;
                    recyclerView.mLayout.m0(w1Var2.itemView, recyclerView.mRecycler);
                } else if ((i14 & 1) != 0) {
                    z0 z0Var2 = h2Var3.f2125b;
                    if (z0Var2 == null) {
                        RecyclerView recyclerView2 = ((r0) i2Var).f2195a;
                        recyclerView2.mLayout.m0(w1Var2.itemView, recyclerView2.mRecycler);
                    } else {
                        z0 z0Var3 = h2Var3.c;
                        RecyclerView recyclerView3 = ((r0) i2Var).f2195a;
                        recyclerView3.mRecycler.k(w1Var2);
                        recyclerView3.animateDisappearance(w1Var2, z0Var2, z0Var3);
                    }
                } else if ((i14 & 14) == 14) {
                    ((r0) i2Var).f2195a.animateAppearance(w1Var2, h2Var3.f2125b, h2Var3.c);
                } else if ((i14 & 12) == 12) {
                    z0 z0Var4 = h2Var3.f2125b;
                    z0 z0Var5 = h2Var3.c;
                    r0 r0Var = (r0) i2Var;
                    r0Var.getClass();
                    w1Var2.setIsRecyclable(false);
                    RecyclerView recyclerView4 = r0Var.f2195a;
                    if (!recyclerView4.mDataSetHasChangedAfterLayout) {
                        t tVar = (t) recyclerView4.mItemAnimator;
                        tVar.getClass();
                        int i15 = z0Var4.f2267a;
                        int i16 = z0Var5.f2267a;
                        if (i15 == i16 && z0Var4.f2268b == z0Var5.f2268b) {
                            tVar.c(w1Var2);
                            zG = false;
                        } else {
                            zG = tVar.g(w1Var2, i15, z0Var4.f2268b, i16, z0Var5.f2268b);
                        }
                        if (zG) {
                            recyclerView4.postAnimationRunner();
                        }
                    } else if (recyclerView4.mItemAnimator.a(w1Var2, w1Var2, z0Var4, z0Var5)) {
                        recyclerView4.postAnimationRunner();
                    }
                } else if ((i14 & 4) != 0) {
                    z0 z0Var6 = h2Var3.f2125b;
                    RecyclerView recyclerView5 = ((r0) i2Var).f2195a;
                    recyclerView5.mRecycler.k(w1Var2);
                    recyclerView5.animateDisappearance(w1Var2, z0Var6, null);
                } else if ((i14 & 8) != 0) {
                    ((r0) i2Var).f2195a.animateAppearance(w1Var2, h2Var3.f2125b, h2Var3.c);
                }
                h2Var3.f2124a = 0;
                h2Var3.f2125b = null;
                h2Var3.c = null;
                h2.d.a(h2Var3);
            }
        }
        this.mLayout.l0(this.mRecycler);
        t1 t1Var2 = this.mState;
        t1Var2.f2220b = t1Var2.f2221e;
        this.mDataSetHasChangedAfterLayout = false;
        this.mDispatchItemsChangedEvent = false;
        t1Var2.f2226j = false;
        t1Var2.f2227k = false;
        this.mLayout.f2083f = false;
        ArrayList arrayList = this.mRecycler.f2163b;
        if (arrayList != null) {
            arrayList.clear();
        }
        e1 e1Var = this.mLayout;
        if (e1Var.f2088k) {
            e1Var.f2087j = 0;
            e1Var.f2088k = false;
            this.mRecycler.l();
        }
        this.mLayout.f0(this.mState);
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        j2 j2Var2 = this.mViewInfoStore;
        j2Var2.f2140a.clear();
        j2Var2.f2141b.b();
        int[] iArr = this.mMinMaxLayoutPositions;
        int i17 = iArr[0];
        int i18 = iArr[1];
        e(iArr);
        int[] iArr2 = this.mMinMaxLayoutPositions;
        if ((iArr2[0] == i17 && iArr2[1] == i18) ? false : true) {
            dispatchOnScrolled(0, 0);
        }
        if (this.mPreserveFocusAfterLayout && this.mAdapter != null && hasFocus() && getDescendantFocusability() != 393216 && (getDescendantFocusability() != 131072 || !isFocused())) {
            if (isFocused()) {
                if (this.mState.f2229m == -1) {
                    w1VarFindViewHolderForItemId = null;
                } else {
                    w1VarFindViewHolderForItemId = null;
                }
                if (w1VarFindViewHolderForItemId == null) {
                    if (this.mChildHelper.e() > 0) {
                        t1 t1Var3 = this.mState;
                        int i19 = t1Var3.f2228l;
                        if (i19 != -1) {
                        }
                        iB = t1Var3.b();
                        i10 = i9;
                        while (true) {
                            if (i10 >= iB) {
                                w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            for (iMin = Math.min(iB, i9) - 1; iMin >= 0; iMin--) {
                                w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (w1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (!this.mChildHelper.c.contains(w1VarFindViewHolderForItemId.itemView)) {
                    if (this.mChildHelper.e() > 0) {
                        t1 t1Var4 = this.mState;
                        int i110 = t1Var4.f2228l;
                        if (i110 != -1) {
                        }
                        iB = t1Var4.b();
                        i10 = i9;
                        while (true) {
                            if (i10 >= iB) {
                                w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (w1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (this.mChildHelper.e() > 0) {
                    t1 t1Var5 = this.mState;
                    int i111 = t1Var5.f2228l;
                    if (i111 != -1) {
                    }
                    iB = t1Var5.b();
                    i10 = i9;
                    while (true) {
                        if (i10 >= iB) {
                            w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                            if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                    view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                } else {
                                    i10++;
                                }
                            }
                        }
                        while (iMin >= 0) {
                            w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                            if (w1VarFindViewHolderForAdapterPosition != null) {
                                break;
                                break;
                            } else {
                                if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                    view = w1VarFindViewHolderForAdapterPosition.itemView;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (view != null) {
                    i11 = this.mState.f2230n;
                    if (i11 != -1) {
                        view = viewFindViewById;
                    }
                    view.requestFocus();
                }
            } else {
                View focusedChild = getFocusedChild();
                if (!IGNORE_DETACHED_FOCUSED_CHILD || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                    if (this.mChildHelper.c.contains(focusedChild)) {
                        if (this.mState.f2229m == -1 && this.mAdapter.hasStableIds()) {
                            w1VarFindViewHolderForItemId = findViewHolderForItemId(this.mState.f2229m);
                        } else {
                            w1VarFindViewHolderForItemId = null;
                        }
                        if (w1VarFindViewHolderForItemId == null) {
                            if (this.mChildHelper.e() > 0) {
                                t1 t1Var6 = this.mState;
                                int i112 = t1Var6.f2228l;
                                if (i112 != -1) {
                                }
                                iB = t1Var6.b();
                                i10 = i9;
                                while (true) {
                                    if (i10 >= iB) {
                                        w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                        if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                            if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                                view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                            } else {
                                                i10++;
                                            }
                                        }
                                    }
                                    while (iMin >= 0) {
                                        w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                        if (w1VarFindViewHolderForAdapterPosition != null) {
                                            break;
                                            break;
                                        } else {
                                            if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                                view = w1VarFindViewHolderForAdapterPosition.itemView;
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        } else if (!this.mChildHelper.c.contains(w1VarFindViewHolderForItemId.itemView) && w1VarFindViewHolderForItemId.itemView.hasFocusable()) {
                            view = w1VarFindViewHolderForItemId.itemView;
                        } else if (this.mChildHelper.e() > 0) {
                            t1 t1Var7 = this.mState;
                            int i113 = t1Var7.f2228l;
                            i9 = i113 != -1 ? i113 : 0;
                            iB = t1Var7.b();
                            i10 = i9;
                            while (true) {
                                if (i10 >= iB) {
                                    w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (w1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                    }
                                    if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                        if (view != null) {
                            i11 = this.mState.f2230n;
                            if (i11 != -1 && (viewFindViewById = view.findViewById(i11)) != null && viewFindViewById.isFocusable()) {
                                view = viewFindViewById;
                            }
                            view.requestFocus();
                        }
                    }
                } else if (this.mChildHelper.e() == 0) {
                    requestFocus();
                } else {
                    if (this.mState.f2229m == -1) {
                        w1VarFindViewHolderForItemId = null;
                    } else {
                        w1VarFindViewHolderForItemId = null;
                    }
                    if (w1VarFindViewHolderForItemId == null) {
                        if (this.mChildHelper.e() > 0) {
                            t1 t1Var8 = this.mState;
                            int i114 = t1Var8.f2228l;
                            if (i114 != -1) {
                            }
                            iB = t1Var8.b();
                            i10 = i9;
                            while (true) {
                                if (i10 >= iB) {
                                    w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (w1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                        break;
                                    } else {
                                        if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                            view = w1VarFindViewHolderForAdapterPosition.itemView;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (!this.mChildHelper.c.contains(w1VarFindViewHolderForItemId.itemView)) {
                        if (this.mChildHelper.e() > 0) {
                            t1 t1Var9 = this.mState;
                            int i115 = t1Var9.f2228l;
                            if (i115 != -1) {
                            }
                            iB = t1Var9.b();
                            i10 = i9;
                            while (true) {
                                if (i10 >= iB) {
                                    w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                    if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                        if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                            view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                        } else {
                                            i10++;
                                        }
                                    }
                                }
                                while (iMin >= 0) {
                                    w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                    if (w1VarFindViewHolderForAdapterPosition != null) {
                                        break;
                                        break;
                                    } else {
                                        if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                            view = w1VarFindViewHolderForAdapterPosition.itemView;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } else if (this.mChildHelper.e() > 0) {
                        t1 t1Var10 = this.mState;
                        int i116 = t1Var10.f2228l;
                        if (i116 != -1) {
                        }
                        iB = t1Var10.b();
                        i10 = i9;
                        while (true) {
                            if (i10 >= iB) {
                                w1VarFindViewHolderForAdapterPosition2 = findViewHolderForAdapterPosition(i10);
                                if (w1VarFindViewHolderForAdapterPosition2 == null) {
                                    if (w1VarFindViewHolderForAdapterPosition2.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition2.itemView;
                                    } else {
                                        i10++;
                                    }
                                }
                            }
                            while (iMin >= 0) {
                                w1VarFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(iMin);
                                if (w1VarFindViewHolderForAdapterPosition != null) {
                                    break;
                                    break;
                                } else {
                                    if (w1VarFindViewHolderForAdapterPosition.itemView.hasFocusable()) {
                                        view = w1VarFindViewHolderForAdapterPosition.itemView;
                                        break;
                                    }
                                }
                            }
                        }
                    }
                    if (view != null) {
                        i11 = this.mState.f2230n;
                        if (i11 != -1) {
                            view = viewFindViewById;
                        }
                        view.requestFocus();
                    }
                }
            }
        }
        t1 t1Var11 = this.mState;
        t1Var11.f2229m = -1L;
        t1Var11.f2228l = -1;
        t1Var11.f2230n = -1;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f3, float f10, boolean z10) {
        return getScrollingChildHelper().a(f3, f10, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f3, float f10) {
        return getScrollingChildHelper().b(f3, f10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().c(i9, i10, iArr, iArr2, 0);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr) {
        return getScrollingChildHelper().e(i9, i10, i11, i12, iArr, 0, null);
    }

    public void dispatchOnScrollStateChanged(int i9) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.i0(i9);
        }
        onScrollStateChanged(i9);
        j1 j1Var = this.mScrollListener;
        if (j1Var != null) {
            j1Var.onScrollStateChanged(this, i9);
        }
        List<j1> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrollStateChanged(this, i9);
            }
        }
    }

    public void dispatchOnScrolled(int i9, int i10) {
        this.mDispatchScrollCounter++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i9, scrollY - i10);
        onScrolled(i9, i10);
        j1 j1Var = this.mScrollListener;
        if (j1Var != null) {
            j1Var.onScrolled(this, i9, i10);
        }
        List<j1> list = this.mScrollListeners;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                this.mScrollListeners.get(size).onScrolled(this, i9, i10);
            }
        }
        this.mDispatchScrollCounter--;
    }

    public void dispatchPendingImportantForAccessibilityChanges() {
        int i9;
        for (int size = this.mPendingAccessibilityImportanceChange.size() - 1; size >= 0; size--) {
            w1 w1Var = this.mPendingAccessibilityImportanceChange.get(size);
            if (w1Var.itemView.getParent() == this && !w1Var.shouldIgnore() && (i9 = w1Var.mPendingAccessibilityState) != -1) {
                View view = w1Var.itemView;
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                androidx.core.view.e0.s(view, i9);
                w1Var.mPendingAccessibilityState = -1;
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
        for (int i9 = 0; i9 < size; i9++) {
            this.mItemDecorations.get(i9).c(canvas, this);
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
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.k(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        return super.drawChild(canvas, view, j2);
    }

    public final void e(int[] iArr) {
        int iE = this.mChildHelper.e();
        if (iE == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i9 = CborTagType.MAX_VALUE;
        int i10 = Integer.MIN_VALUE;
        for (int i11 = 0; i11 < iE; i11++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.d(i11));
            if (!childViewHolderInt.shouldIgnore()) {
                int layoutPosition = childViewHolderInt.getLayoutPosition();
                if (layoutPosition < i9) {
                    i9 = layoutPosition;
                }
                if (layoutPosition > i10) {
                    i10 = layoutPosition;
                }
            }
        }
        iArr[0] = i9;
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
        return " " + super.toString() + ", adapter:" + this.mAdapter + ", layout:" + this.mLayout + ", context:" + getContext();
    }

    public final void f(int i9, int i10, MotionEvent motionEvent) {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        int[] iArr = this.mReusableIntPair;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zD = e1Var.d();
        boolean zE = this.mLayout.e();
        startNestedScroll(zE ? (zD ? 1 : 0) | 2 : zD ? 1 : 0, 1);
        if (dispatchNestedPreScroll(zD ? i9 : 0, zE ? i10 : 0, this.mReusableIntPair, this.mScrollOffset, 1)) {
            int[] iArr2 = this.mReusableIntPair;
            i9 -= iArr2[0];
            i10 -= iArr2[1];
        }
        scrollByInternal(zD ? i9 : 0, zE ? i10 : 0, motionEvent, 1);
        b0 b0Var = this.mGapWorker;
        if (b0Var != null && (i9 != 0 || i10 != 0)) {
            b0Var.a(this, i9, i10);
        }
        stopNestedScroll(1);
    }

    public final void fillRemainingScrollValues(t1 t1Var) {
        if (getScrollState() != 2) {
            t1Var.getClass();
            return;
        }
        OverScroller overScroller = this.mViewFlinger.c;
        overScroller.getFinalX();
        overScroller.getCurrX();
        t1Var.getClass();
        overScroller.getFinalY();
        overScroller.getCurrY();
    }

    public View findChildViewUnder(float f3, float f10) {
        for (int iE = this.mChildHelper.e() - 1; iE >= 0; iE--) {
            View viewD = this.mChildHelper.d(iE);
            float translationX = viewD.getTranslationX();
            float translationY = viewD.getTranslationY();
            if (f3 >= viewD.getLeft() + translationX && f3 <= viewD.getRight() + translationX && f10 >= viewD.getTop() + translationY && f10 <= viewD.getBottom() + translationY) {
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

    public w1 findContainingViewHolder(View view) {
        View viewFindContainingItemView = findContainingItemView(view);
        if (viewFindContainingItemView == null) {
            return null;
        }
        return getChildViewHolder(viewFindContainingItemView);
    }

    public w1 findViewHolderForAdapterPosition(int i9) {
        w1 w1Var = null;
        if (this.mDataSetHasChangedAfterLayout) {
            return null;
        }
        int iH = this.mChildHelper.h();
        for (int i10 = 0; i10 < iH; i10++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && getAdapterPositionInRecyclerView(childViewHolderInt) == i9) {
                m mVar = this.mChildHelper;
                if (!mVar.c.contains(childViewHolderInt.itemView)) {
                    return childViewHolderInt;
                }
                w1Var = childViewHolderInt;
            }
        }
        return w1Var;
    }

    public w1 findViewHolderForItemId(long j2) {
        t0 t0Var = this.mAdapter;
        w1 w1Var = null;
        if (t0Var != null && t0Var.hasStableIds()) {
            int iH = this.mChildHelper.h();
            for (int i9 = 0; i9 < iH; i9++) {
                w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i9));
                if (childViewHolderInt != null && !childViewHolderInt.isRemoved() && childViewHolderInt.getItemId() == j2) {
                    m mVar = this.mChildHelper;
                    if (!mVar.c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    w1Var = childViewHolderInt;
                }
            }
        }
        return w1Var;
    }

    public w1 findViewHolderForLayoutPosition(int i9) {
        return findViewHolderForPosition(i9, false);
    }

    @Deprecated
    public w1 findViewHolderForPosition(int i9) {
        return findViewHolderForPosition(i9, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public boolean fling(int i9, int i10) {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        int iD = e1Var.d();
        boolean zE = this.mLayout.e();
        int i11 = (iD == 0 || Math.abs(i9) < this.mMinFlingVelocity) ? 0 : i9;
        int i12 = (!zE || Math.abs(i10) < this.mMinFlingVelocity) ? 0 : i10;
        if (i11 == 0 && i12 == 0) {
            return false;
        }
        float f3 = i11;
        float f10 = i12;
        if (!dispatchNestedPreFling(f3, f10)) {
            boolean z10 = iD != 0 || zE;
            dispatchNestedFling(f3, f10, z10);
            h1 h1Var = this.mOnFlingListener;
            if (h1Var != null && h1Var.a(i11, i12)) {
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
                v1 v1Var = this.mViewFlinger;
                RecyclerView recyclerView = v1Var.f2238g;
                recyclerView.setScrollState(2);
                v1Var.f2235b = 0;
                v1Var.f2234a = 0;
                Interpolator interpolator = v1Var.d;
                Interpolator interpolator2 = sQuinticInterpolator;
                if (interpolator != interpolator2) {
                    v1Var.d = interpolator2;
                    v1Var.c = new OverScroller(recyclerView.getContext(), interpolator2);
                }
                v1Var.c.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, CborTagType.MAX_VALUE, Integer.MIN_VALUE, CborTagType.MAX_VALUE);
                v1Var.a();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i9) {
        View viewU;
        int i10;
        byte b4;
        boolean z10;
        int i11 = i9;
        this.mLayout.getClass();
        boolean z11 = (this.mAdapter == null || this.mLayout == null || isComputingLayout() || this.mLayoutSuppressed) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i11 == 2 || i11 == 1)) {
            if (this.mLayout.e()) {
                int i12 = i11 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i12) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i11 = i12;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.mLayout.d()) {
                int i13 = (this.mLayout.E() == 1) ^ (i11 == 2) ? 66 : 17;
                z10 = focusFinder.findNextFocus(this, view, i13) == null;
                if (FORCE_ABS_FOCUS_SEARCH_DIRECTION) {
                    i11 = i13;
                }
            }
            if (z10) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                this.mLayout.U(view, i11, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            }
            viewU = focusFinder.findNextFocus(this, view, i11);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i11);
            if (viewFindNextFocus == null && z11) {
                consumePendingUpdateOperations();
                if (findContainingItemView(view) == null) {
                    return null;
                }
                startInterceptRequestLayout();
                viewU = this.mLayout.U(view, i11, this.mRecycler, this.mState);
                stopInterceptRequestLayout(false);
            } else {
                viewU = viewFindNextFocus;
            }
        }
        if (viewU != null && !viewU.hasFocusable()) {
            if (getFocusedChild() == null) {
                return super.focusSearch(view, i11);
            }
            i(viewU, null);
            return view;
        }
        if (viewU != null && viewU != this && viewU != view && findContainingItemView(viewU) != null) {
            if (view == null || findContainingItemView(view) == null) {
                return viewU;
            }
            this.mTempRect.set(0, 0, view.getWidth(), view.getHeight());
            this.mTempRect2.set(0, 0, viewU.getWidth(), viewU.getHeight());
            offsetDescendantRectToMyCoords(view, this.mTempRect);
            offsetDescendantRectToMyCoords(viewU, this.mTempRect2);
            int i14 = this.mLayout.E() == 1 ? -1 : 1;
            Rect rect = this.mTempRect;
            int i15 = rect.left;
            Rect rect2 = this.mTempRect2;
            int i16 = rect2.left;
            if ((i15 < i16 || rect.right <= i16) && rect.right < rect2.right) {
                i10 = 1;
            } else {
                int i17 = rect.right;
                int i18 = rect2.right;
                i10 = ((i17 > i18 || i15 >= i18) && i15 > i16) ? -1 : 0;
            }
            int i19 = rect.top;
            int i20 = rect2.top;
            if ((i19 < i20 || rect.bottom <= i20) && rect.bottom < rect2.bottom) {
                b4 = 1;
            } else {
                int i21 = rect.bottom;
                int i22 = rect2.bottom;
                b4 = ((i21 > i22 || i19 >= i22) && i19 > i20) ? (byte) -1 : (byte) 0;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 != 17) {
                        if (i11 != 33) {
                            if (i11 != 66) {
                                if (i11 != 130) {
                                    StringBuilder sb2 = new StringBuilder("Invalid direction: ");
                                    sb2.append(i11);
                                    throw new IllegalArgumentException(androidx.view.e.i(this, sb2));
                                }
                                if (b4 > 0) {
                                    return viewU;
                                }
                            } else if (i10 > 0) {
                                return viewU;
                            }
                        } else if (b4 < 0) {
                            return viewU;
                        }
                    } else if (i10 < 0) {
                        return viewU;
                    }
                } else {
                    if (b4 > 0) {
                        return viewU;
                    }
                    if (b4 == 0 && i10 * i14 > 0) {
                        return viewU;
                    }
                }
            } else {
                if (b4 < 0) {
                    return viewU;
                }
                if (b4 == 0 && i10 * i14 < 0) {
                    return viewU;
                }
            }
        }
        return super.focusSearch(view, i11);
    }

    public final void g(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.mScrollPointerId) {
            int i9 = actionIndex == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i9);
            int x = (int) (motionEvent.getX(i9) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y6 = (int) (motionEvent.getY(i9) + 0.5f);
            this.mLastTouchY = y6;
            this.mInitialTouchY = y6;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            return e1Var.r();
        }
        throw new IllegalStateException(androidx.view.e.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            return e1Var.s(getContext(), attributeSet);
        }
        throw new IllegalStateException(androidx.view.e.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public t0 getAdapter() {
        return this.mAdapter;
    }

    public int getAdapterPositionInRecyclerView(w1 w1Var) {
        if (w1Var.hasAnyOfTheFlags(524) || !w1Var.isBound()) {
            return -1;
        }
        b bVar = this.mAdapterHelper;
        int i9 = w1Var.mPosition;
        ArrayList arrayList = bVar.f2039b;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) arrayList.get(i10);
            int i11 = aVar.f2024a;
            if (i11 != 1) {
                if (i11 == 2) {
                    int i12 = aVar.f2025b;
                    if (i12 <= i9) {
                        int i13 = aVar.d;
                        if (i12 + i13 > i9) {
                            return -1;
                        }
                        i9 -= i13;
                    } else {
                        continue;
                    }
                } else if (i11 == 8) {
                    int i14 = aVar.f2025b;
                    if (i14 == i9) {
                        i9 = aVar.d;
                    } else {
                        if (i14 < i9) {
                            i9--;
                        }
                        if (aVar.d <= i9) {
                            i9++;
                        }
                    }
                }
            } else if (aVar.f2025b <= i9) {
                i9 += aVar.d;
            }
        }
        return i9;
    }

    @Override // android.view.View
    public int getBaseline() {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            return super.getBaseline();
        }
        e1Var.getClass();
        return -1;
    }

    public long getChangedHolderKey(w1 w1Var) {
        return this.mAdapter.hasStableIds() ? w1Var.getItemId() : w1Var.mPosition;
    }

    public int getChildAdapterPosition(View view) {
        w1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getAbsoluteAdapterPosition();
        }
        return -1;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i9, int i10) {
        return super.getChildDrawingOrder(i9, i10);
    }

    public long getChildItemId(View view) {
        w1 childViewHolderInt;
        t0 t0Var = this.mAdapter;
        if (t0Var == null || !t0Var.hasStableIds() || (childViewHolderInt = getChildViewHolderInt(view)) == null) {
            return -1L;
        }
        return childViewHolderInt.getItemId();
    }

    public int getChildLayoutPosition(View view) {
        w1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            return childViewHolderInt.getLayoutPosition();
        }
        return -1;
    }

    @Deprecated
    public int getChildPosition(View view) {
        return getChildAdapterPosition(view);
    }

    public w1 getChildViewHolder(View view) {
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

    public y1 getCompatAccessibilityDelegate() {
        return this.mAccessibilityDelegate;
    }

    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        getDecoratedBoundsWithMarginsInt(view, rect);
    }

    public x0 getEdgeEffectFactory() {
        return this.mEdgeEffectFactory;
    }

    public a1 getItemAnimator() {
        return this.mItemAnimator;
    }

    public Rect getItemDecorInsetsForChild(View view) {
        f1 f1Var = (f1) view.getLayoutParams();
        boolean z10 = f1Var.c;
        Rect rect = f1Var.f2096b;
        if (!z10) {
            return rect;
        }
        if (this.mState.f2223g && (f1Var.f2095a.isUpdated() || f1Var.f2095a.isInvalid())) {
            return rect;
        }
        rect.set(0, 0, 0, 0);
        int size = this.mItemDecorations.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.mTempRect.set(0, 0, 0, 0);
            this.mItemDecorations.get(i9).a(this.mTempRect, view, this, this.mState);
            int i10 = rect.left;
            Rect rect2 = this.mTempRect;
            rect.left = i10 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        f1Var.c = false;
        return rect;
    }

    public b1 getItemDecorationAt(int i9) {
        int itemDecorationCount = getItemDecorationCount();
        if (i9 >= 0 && i9 < itemDecorationCount) {
            return this.mItemDecorations.get(i9);
        }
        throw new IndexOutOfBoundsException(i9 + " is an invalid index for size " + itemDecorationCount);
    }

    public int getItemDecorationCount() {
        return this.mItemDecorations.size();
    }

    public e1 getLayoutManager() {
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

    public h1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.mPreserveFocusAfterLayout;
    }

    public l1 getRecycledViewPool() {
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
            bVar.k(bVar.f2039b);
            bVar.k(bVar.c);
            bVar.f2041f = 0;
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
        this.mState.f2226j = this.mFirstLayoutComplete && this.mItemAnimator != null && ((z10 = this.mDataSetHasChangedAfterLayout) || z12 || this.mLayout.f2083f) && (!z10 || this.mAdapter.hasStableIds());
        t1 t1Var = this.mState;
        if (t1Var.f2226j && z12 && !this.mDataSetHasChangedAfterLayout && this.mItemAnimator != null && this.mLayout.D0()) {
            z11 = true;
        }
        t1Var.f2227k = z11;
    }

    public boolean hasFixedSize() {
        return this.mHasFixedSize;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().g(0);
    }

    public boolean hasPendingAdapterUpdates() {
        return !this.mFirstLayoutComplete || this.mDataSetHasChangedAfterLayout || this.mAdapterHelper.g();
    }

    public final void i(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.mTempRect.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof f1) {
            f1 f1Var = (f1) layoutParams;
            if (!f1Var.c) {
                Rect rect = this.mTempRect;
                int i9 = rect.left;
                Rect rect2 = f1Var.f2096b;
                rect.left = i9 - rect2.left;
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
        this.mAdapterHelper = new b(new r0(this));
    }

    public void initFastScroller(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable == null || drawable == null || stateListDrawable2 == null || drawable2 == null) {
            throw new IllegalArgumentException(androidx.view.e.i(this, new StringBuilder("Trying to set fast scroller without both required drawables.")));
        }
        Resources resources = getContext().getResources();
        new x(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(R$dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(R$dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(R$dimen.fastscroll_margin));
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
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.c("Cannot invalidate item decorations during a scroll or layout");
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public boolean isAccessibilityEnabled() {
        AccessibilityManager accessibilityManager = this.mAccessibilityManager;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    public boolean isAnimating() {
        a1 a1Var = this.mItemAnimator;
        return a1Var != null && a1Var.f();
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
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.e0.k(this);
        }
    }

    public void jumpToPositionForSmoothScroller(int i9) {
        if (this.mLayout == null) {
            return;
        }
        setScrollState(2);
        this.mLayout.r0(i9);
        awakenScrollBars();
    }

    public final void k(t0 t0Var, boolean z10, boolean z11) {
        t0 t0Var2 = this.mAdapter;
        if (t0Var2 != null) {
            t0Var2.unregisterAdapterDataObserver(this.mObserver);
            this.mAdapter.onDetachedFromRecyclerView(this);
        }
        if (!z10 || z11) {
            removeAndRecycleViews();
        }
        b bVar = this.mAdapterHelper;
        bVar.k(bVar.f2039b);
        bVar.k(bVar.c);
        int i9 = 0;
        bVar.f2041f = 0;
        t0 t0Var3 = this.mAdapter;
        this.mAdapter = t0Var;
        if (t0Var != null) {
            t0Var.registerAdapterDataObserver(this.mObserver);
            t0Var.onAttachedToRecyclerView(this);
        }
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.S();
        }
        m1 m1Var = this.mRecycler;
        t0 t0Var4 = this.mAdapter;
        m1Var.f2162a.clear();
        m1Var.e();
        l1 l1VarC = m1Var.c();
        if (t0Var3 != null) {
            l1VarC.f2159b--;
        }
        if (!z10 && l1VarC.f2159b == 0) {
            while (true) {
                SparseArray sparseArray = l1VarC.f2158a;
                if (i9 >= sparseArray.size()) {
                    break;
                }
                ((k1) sparseArray.valueAt(i9)).f2146a.clear();
                i9++;
            }
        }
        if (t0Var4 != null) {
            l1VarC.f2159b++;
        } else {
            l1VarC.getClass();
        }
        this.mState.f2222f = true;
    }

    public void markItemDecorInsetsDirty() {
        int iH = this.mChildHelper.h();
        for (int i9 = 0; i9 < iH; i9++) {
            ((f1) this.mChildHelper.g(i9).getLayoutParams()).c = true;
        }
        ArrayList arrayList = this.mRecycler.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            f1 f1Var = (f1) ((w1) arrayList.get(i10)).itemView.getLayoutParams();
            if (f1Var != null) {
                f1Var.c = true;
            }
        }
    }

    public void markKnownViewsInvalid() {
        int iH = this.mChildHelper.h();
        for (int i9 = 0; i9 < iH; i9++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i9));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.addFlags(6);
            }
        }
        markItemDecorInsetsDirty();
        m1 m1Var = this.mRecycler;
        ArrayList arrayList = m1Var.c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            w1 w1Var = (w1) arrayList.get(i10);
            if (w1Var != null) {
                w1Var.addFlags(6);
                w1Var.addChangePayload(null);
            }
        }
        t0 t0Var = m1Var.f2167h.mAdapter;
        if (t0Var == null || !t0Var.hasStableIds()) {
            m1Var.e();
        }
    }

    public void nestedScrollBy(int i9, int i10) {
        f(i9, i10, null);
    }

    public void offsetChildrenHorizontal(int i9) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetLeftAndRight(i9);
        }
    }

    public void offsetChildrenVertical(int i9) {
        int iE = this.mChildHelper.e();
        for (int i10 = 0; i10 < iE; i10++) {
            this.mChildHelper.d(i10).offsetTopAndBottom(i9);
        }
    }

    public void offsetPositionRecordsForInsert(int i9, int i10) {
        int iH = this.mChildHelper.h();
        for (int i11 = 0; i11 < iH; i11++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i11));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && childViewHolderInt.mPosition >= i9) {
                childViewHolderInt.offsetPosition(i10, false);
                this.mState.f2222f = true;
            }
        }
        ArrayList arrayList = this.mRecycler.c;
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            w1 w1Var = (w1) arrayList.get(i12);
            if (w1Var != null && w1Var.mPosition >= i9) {
                w1Var.offsetPosition(i10, false);
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForMove(int i9, int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iH = this.mChildHelper.h();
        int i18 = -1;
        if (i9 < i10) {
            i12 = i9;
            i11 = i10;
            i13 = -1;
        } else {
            i11 = i9;
            i12 = i10;
            i13 = 1;
        }
        for (int i19 = 0; i19 < iH; i19++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i19));
            if (childViewHolderInt != null && (i17 = childViewHolderInt.mPosition) >= i12 && i17 <= i11) {
                if (i17 == i9) {
                    childViewHolderInt.offsetPosition(i10 - i9, false);
                } else {
                    childViewHolderInt.offsetPosition(i13, false);
                }
                this.mState.f2222f = true;
            }
        }
        m1 m1Var = this.mRecycler;
        m1Var.getClass();
        if (i9 < i10) {
            i15 = i9;
            i14 = i10;
        } else {
            i14 = i9;
            i18 = 1;
            i15 = i10;
        }
        ArrayList arrayList = m1Var.c;
        int size = arrayList.size();
        for (int i20 = 0; i20 < size; i20++) {
            w1 w1Var = (w1) arrayList.get(i20);
            if (w1Var != null && (i16 = w1Var.mPosition) >= i15 && i16 <= i14) {
                if (i16 == i9) {
                    w1Var.offsetPosition(i10 - i9, false);
                } else {
                    w1Var.offsetPosition(i18, false);
                }
            }
        }
        requestLayout();
    }

    public void offsetPositionRecordsForRemove(int i9, int i10, boolean z10) {
        int i11 = i9 + i10;
        int iH = this.mChildHelper.h();
        for (int i12 = 0; i12 < iH; i12++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i12));
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore()) {
                int i13 = childViewHolderInt.mPosition;
                if (i13 >= i11) {
                    childViewHolderInt.offsetPosition(-i10, z10);
                    this.mState.f2222f = true;
                } else if (i13 >= i9) {
                    childViewHolderInt.flagRemovedAndOffsetPosition(i9 - 1, -i10, z10);
                    this.mState.f2222f = true;
                }
            }
        }
        m1 m1Var = this.mRecycler;
        ArrayList arrayList = m1Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w1 w1Var = (w1) arrayList.get(size);
            if (w1Var != null) {
                int i14 = w1Var.mPosition;
                if (i14 >= i11) {
                    w1Var.offsetPosition(-i10, z10);
                } else if (i14 >= i9) {
                    w1Var.addFlags(8);
                    m1Var.f(size);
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
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.f2084g = true;
        }
        this.mPostedAnimatorRunner = false;
        if (ALLOW_THREAD_GAP_WORK) {
            ThreadLocal threadLocal = b0.f2042e;
            b0 b0Var = (b0) threadLocal.get();
            this.mGapWorker = b0Var;
            if (b0Var == null) {
                b0 b0Var2 = new b0();
                b0Var2.f2044a = new ArrayList();
                b0Var2.d = new ArrayList();
                this.mGapWorker = b0Var2;
                WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                Display displayB = androidx.core.view.f0.b(this);
                if (isInEditMode() || displayB == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayB.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                b0 b0Var3 = this.mGapWorker;
                b0Var3.c = (long) (1.0E9f / refreshRate);
                threadLocal.set(b0Var3);
            }
            this.mGapWorker.f2044a.add(this);
        }
    }

    public void onChildAttachedToWindow(View view) {
    }

    public void onChildDetachedFromWindow(View view) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        b0 b0Var;
        super.onDetachedFromWindow();
        a1 a1Var = this.mItemAnimator;
        if (a1Var != null) {
            a1Var.e();
        }
        stopScroll();
        this.mIsAttached = false;
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.f2084g = false;
            e1Var.T(this);
        }
        this.mPendingAccessibilityImportanceChange.clear();
        removeCallbacks(this.mItemAnimatorRunner);
        this.mViewInfoStore.getClass();
        while (h2.d.b() != null) {
        }
        if (!ALLOW_THREAD_GAP_WORK || (b0Var = this.mGapWorker) == null) {
            return;
        }
        b0Var.f2044a.remove(this);
        this.mGapWorker = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.mItemDecorations.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.mItemDecorations.get(i9).b(canvas, this);
        }
    }

    public void onEnterLayoutOrScroll() {
        this.mLayoutOrScrollCounter++;
    }

    public void onExitLayoutOrScroll() {
        onExitLayoutOrScroll(true);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f3;
        float axisValue;
        if (this.mLayout != null && !this.mLayoutSuppressed && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f3 = this.mLayout.e() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.mLayout.d() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.mLayout.e()) {
                    f3 = -axisValue2;
                } else if (this.mLayout.d()) {
                    axisValue = axisValue2;
                    f3 = 0.0f;
                } else {
                    f3 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f3 = 0.0f;
                axisValue = 0.0f;
            }
            if (f3 != 0.0f || axisValue != 0.0f) {
                f((int) (axisValue * this.mScaledHorizontalScrollFactor), (int) (f3 * this.mScaledVerticalScrollFactor), motionEvent);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.mLayoutSuppressed) {
            return false;
        }
        this.mInterceptingOnItemTouchListener = null;
        if (d(motionEvent)) {
            j();
            setScrollState(0);
            return true;
        }
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            return false;
        }
        boolean zD = e1Var.d();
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
            int x = (int) (motionEvent.getX() + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y6 = (int) (motionEvent.getY() + 0.5f);
            this.mLastTouchY = y6;
            this.mInitialTouchY = y6;
            if (this.mScrollState == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                stopNestedScroll(1);
            }
            int[] iArr = this.mNestedOffsets;
            iArr[1] = 0;
            iArr[0] = 0;
            int i9 = zD;
            if (zE) {
                i9 = (zD ? 1 : 0) | 2;
            }
            startNestedScroll(i9, 0);
        } else if (actionMasked == 1) {
            this.mVelocityTracker.clear();
            stopNestedScroll(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
            if (iFindPointerIndex < 0) {
                Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y9 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.mScrollState != 1) {
                int i10 = x2 - this.mInitialTouchX;
                int i11 = y9 - this.mInitialTouchY;
                if (!zD || Math.abs(i10) <= this.mTouchSlop) {
                    z10 = false;
                } else {
                    this.mLastTouchX = x2;
                    z10 = true;
                }
                if (zE && Math.abs(i11) > this.mTouchSlop) {
                    this.mLastTouchY = y9;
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
            int x4 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.mLastTouchX = x4;
            this.mInitialTouchX = x4;
            int y10 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.mLastTouchY = y10;
            this.mInitialTouchY = y10;
        } else if (actionMasked == 6) {
            g(motionEvent);
        }
        return this.mScrollState == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        androidx.core.os.h.a(TRACE_ON_LAYOUT_TAG);
        dispatchLayout();
        androidx.core.os.h.b();
        this.mFirstLayoutComplete = true;
    }

    @Override // android.view.View
    public void onMeasure(int i9, int i10) {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            defaultOnMeasure(i9, i10);
            return;
        }
        boolean z10 = false;
        if (e1Var.N()) {
            int mode = View.MeasureSpec.getMode(i9);
            int mode2 = View.MeasureSpec.getMode(i10);
            this.mLayout.f2081b.defaultOnMeasure(i9, i10);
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
            this.mLayout.u0(i9, i10);
            this.mState.f2225i = true;
            c();
            this.mLayout.w0(i9, i10);
            if (this.mLayout.z0()) {
                this.mLayout.u0(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.mState.f2225i = true;
                c();
                this.mLayout.w0(i9, i10);
            }
            this.mLastAutoMeasureNonExactMeasuredWidth = getMeasuredWidth();
            this.mLastAutoMeasureNonExactMeasuredHeight = getMeasuredHeight();
            return;
        }
        if (this.mHasFixedSize) {
            this.mLayout.f2081b.defaultOnMeasure(i9, i10);
            return;
        }
        if (this.mAdapterUpdateDuringMeasure) {
            startInterceptRequestLayout();
            onEnterLayoutOrScroll();
            h();
            onExitLayoutOrScroll();
            t1 t1Var = this.mState;
            if (t1Var.f2227k) {
                t1Var.f2223g = true;
            } else {
                this.mAdapterHelper.c();
                this.mState.f2223g = false;
            }
            this.mAdapterUpdateDuringMeasure = false;
            stopInterceptRequestLayout(false);
        } else if (this.mState.f2227k) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        t0 t0Var = this.mAdapter;
        if (t0Var != null) {
            this.mState.f2221e = t0Var.getItemCount();
        } else {
            this.mState.f2221e = 0;
        }
        startInterceptRequestLayout();
        this.mLayout.f2081b.defaultOnMeasure(i9, i10);
        stopInterceptRequestLayout(false);
        this.mState.f2223g = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i9, Rect rect) {
        if (isComputingLayout()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i9, rect);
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
            savedState.f2003a = savedState2.f2003a;
        } else {
            e1 e1Var = this.mLayout;
            if (e1Var != null) {
                savedState.f2003a = e1Var.h0();
            } else {
                savedState.f2003a = null;
            }
        }
        return savedState;
    }

    public void onScrollStateChanged(int i9) {
    }

    public void onScrolled(int i9, int i10) {
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (i9 == i11 && i10 == i12) {
            return;
        }
        invalidateGlows();
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0100 A[PHI: r0
      0x0100: PHI (r0v41 int) = (r0v31 int), (r0v45 int) binds: [B:50:0x00e9, B:54:0x00fc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zD;
        int i9;
        boolean z10;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        i1 i1Var = this.mInterceptingOnItemTouchListener;
        if (i1Var == null) {
            zD = motionEvent.getAction() == 0 ? false : d(motionEvent);
        } else {
            ((x) i1Var).g(motionEvent);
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
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            return false;
        }
        boolean zD2 = e1Var.d();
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
                this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                float f3 = zD2 ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f10 = zE ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                if ((f3 == 0.0f && f10 == 0.0f) || !fling((int) f3, (int) f10)) {
                    setScrollState(0);
                }
                j();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (iFindPointerIndex < 0) {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.mLastTouchX - x;
                int iMax2 = this.mLastTouchY - y6;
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
                    int i13 = i11;
                    int[] iArr7 = this.mScrollOffset;
                    this.mLastTouchX = x - iArr7[0];
                    this.mLastTouchY = y6 - iArr7[1];
                    if (scrollByInternal(zD2 ? i10 : 0, zE ? i13 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    b0 b0Var = this.mGapWorker;
                    if (b0Var != null && (i10 != 0 || i13 != 0)) {
                        b0Var.a(this, i10, i13);
                    }
                }
            } else if (actionMasked == 3) {
                j();
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(actionIndex);
                int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.mLastTouchX = x2;
                this.mInitialTouchX = x2;
                int y9 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.mLastTouchY = y9;
                this.mInitialTouchY = y9;
            } else if (actionMasked == 6) {
                g(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.mScrollPointerId = motionEvent.getPointerId(0);
        int x4 = (int) (motionEvent.getX() + 0.5f);
        this.mLastTouchX = x4;
        this.mInitialTouchX = x4;
        int y10 = (int) (motionEvent.getY() + 0.5f);
        this.mLastTouchY = y10;
        this.mInitialTouchY = y10;
        if (zE) {
            i9 = zD2;
            i9 = (zD2 ? 1 : 0) | 2;
        }
        i9 = zD2;
        startNestedScroll(i9, 0);
        this.mVelocityTracker.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    public void postAnimationRunner() {
        if (this.mPostedAnimatorRunner || !this.mIsAttached) {
            return;
        }
        Runnable runnable = this.mItemAnimatorRunner;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.m(this, runnable);
        this.mPostedAnimatorRunner = true;
    }

    public void processDataSetCompletelyChanged(boolean z10) {
        this.mDispatchItemsChangedEvent = z10 | this.mDispatchItemsChangedEvent;
        this.mDataSetHasChangedAfterLayout = true;
        markKnownViewsInvalid();
    }

    public void recordAnimationInfoIfBouncedHiddenView(w1 w1Var, z0 z0Var) {
        w1Var.setFlags(0, Segment.SIZE);
        if (this.mState.f2224h && w1Var.isUpdated() && !w1Var.isRemoved() && !w1Var.shouldIgnore()) {
            this.mViewInfoStore.f2141b.e(w1Var, getChangedHolderKey(w1Var));
        }
        k.j jVar = this.mViewInfoStore.f2140a;
        h2 h2VarA = (h2) jVar.getOrDefault(w1Var, null);
        if (h2VarA == null) {
            h2VarA = h2.a();
            jVar.put(w1Var, h2VarA);
        }
        h2VarA.f2125b = z0Var;
        h2VarA.f2124a |= 4;
    }

    public void removeAndRecycleViews() {
        a1 a1Var = this.mItemAnimator;
        if (a1Var != null) {
            a1Var.e();
        }
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.k0(this.mRecycler);
            this.mLayout.l0(this.mRecycler);
        }
        m1 m1Var = this.mRecycler;
        m1Var.f2162a.clear();
        m1Var.e();
    }

    public boolean removeAnimatingView(View view) {
        startInterceptRequestLayout();
        m mVar = this.mChildHelper;
        r0 r0Var = mVar.f2160a;
        int iIndexOfChild = r0Var.f2195a.indexOfChild(view);
        boolean z10 = true;
        if (iIndexOfChild == -1) {
            mVar.j(view);
        } else {
            l lVar = mVar.f2161b;
            if (lVar.d(iIndexOfChild)) {
                lVar.g(iIndexOfChild);
                mVar.j(view);
                r0Var.b(iIndexOfChild);
            } else {
                z10 = false;
            }
        }
        if (z10) {
            w1 childViewHolderInt = getChildViewHolderInt(view);
            this.mRecycler.k(childViewHolderInt);
            this.mRecycler.h(childViewHolderInt);
        }
        stopInterceptRequestLayout(!z10);
        return z10;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z10) {
        w1 childViewHolderInt = getChildViewHolderInt(view);
        if (childViewHolderInt != null) {
            if (childViewHolderInt.isTmpDetached()) {
                childViewHolderInt.clearTmpDetachFlag();
            } else if (!childViewHolderInt.shouldIgnore()) {
                StringBuilder sb2 = new StringBuilder("Called removeDetachedView with a view which is not flagged as tmp detached.");
                sb2.append(childViewHolderInt);
                throw new IllegalArgumentException(androidx.view.e.i(this, sb2));
            }
        }
        view.clearAnimation();
        dispatchChildDetached(view);
        super.removeDetachedView(view, z10);
    }

    public void removeItemDecoration(b1 b1Var) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            e1Var.c("Cannot remove item decoration during a scroll  or layout");
        }
        this.mItemDecorations.remove(b1Var);
        if (this.mItemDecorations.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        markItemDecorInsetsDirty();
        requestLayout();
    }

    public void removeItemDecorationAt(int i9) {
        int itemDecorationCount = getItemDecorationCount();
        if (i9 >= 0 && i9 < itemDecorationCount) {
            removeItemDecoration(getItemDecorationAt(i9));
            return;
        }
        throw new IndexOutOfBoundsException(i9 + " is an invalid index for size " + itemDecorationCount);
    }

    public void removeOnChildAttachStateChangeListener(g1 g1Var) {
        List<g1> list = this.mOnChildAttachStateListeners;
        if (list == null) {
            return;
        }
        list.remove(g1Var);
    }

    public void removeOnItemTouchListener(i1 i1Var) {
        this.mOnItemTouchListeners.remove(i1Var);
        if (this.mInterceptingOnItemTouchListener == i1Var) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    public void removeOnScrollListener(j1 j1Var) {
        List<j1> list = this.mScrollListeners;
        if (list != null) {
            list.remove(j1Var);
        }
    }

    public void removeRecyclerListener(n1 n1Var) {
        this.mRecyclerListeners.remove(n1Var);
    }

    public void repositionShadowingViews() {
        w1 w1Var;
        int iE = this.mChildHelper.e();
        for (int i9 = 0; i9 < iE; i9++) {
            View viewD = this.mChildHelper.d(i9);
            w1 childViewHolder = getChildViewHolder(viewD);
            if (childViewHolder != null && (w1Var = childViewHolder.mShadowingHolder) != null) {
                View view = w1Var.itemView;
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
        s1 s1Var = this.mLayout.f2082e;
        if ((s1Var == null || !s1Var.g()) && !isComputingLayout() && view2 != null) {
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
        for (int i9 = 0; i9 < size; i9++) {
            this.mOnItemTouchListeners.get(i9).getClass();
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
        for (int i9 = 0; i9 < iH; i9++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i9));
            if (!childViewHolderInt.shouldIgnore()) {
                childViewHolderInt.saveOldPosition();
            }
        }
    }

    @Override // android.view.View
    public void scrollBy(int i9, int i10) {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zD = e1Var.d();
        boolean zE = this.mLayout.e();
        if (zD || zE) {
            if (!zD) {
                i9 = 0;
            }
            if (!zE) {
                i10 = 0;
            }
            scrollByInternal(i9, i10, null, 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:32:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:35:0x010b A[DONT_INVERT, PHI: r4
      0x010b: PHI (r4v9 boolean) = (r4v7 boolean), (r4v10 boolean) binds: [B:33:0x00f2, B:31:0x00ee] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0115  */
    public boolean scrollByInternal(int i9, int i10, MotionEvent motionEvent, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        boolean z10;
        consumePendingUpdateOperations();
        if (this.mAdapter != null) {
            int[] iArr = this.mReusableIntPair;
            iArr[0] = 0;
            iArr[1] = 0;
            scrollStep(i9, i10, iArr);
            int[] iArr2 = this.mReusableIntPair;
            int i16 = iArr2[0];
            int i17 = iArr2[1];
            i12 = i17;
            i13 = i16;
            i14 = i9 - i16;
            i15 = i10 - i17;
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
        dispatchNestedScroll(i13, i12, i14, i15, this.mScrollOffset, i11, iArr3);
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
            if (motionEvent != null && !a.a.E(motionEvent, 8194)) {
                float x = motionEvent.getX();
                float f3 = i19;
                float y6 = motionEvent.getY();
                float f10 = i21;
                if (f3 < 0.0f) {
                    ensureLeftGlow();
                    androidx.core.widget.e.a(this.mLeftGlow, (-f3) / getWidth(), 1.0f - (y6 / getHeight()));
                } else {
                    if (f3 > 0.0f) {
                        ensureRightGlow();
                        androidx.core.widget.e.a(this.mRightGlow, f3 / getWidth(), y6 / getHeight());
                    } else {
                        z10 = false;
                    }
                    if (f10 < 0.0f) {
                        ensureTopGlow();
                        androidx.core.widget.e.a(this.mTopGlow, (-f10) / getHeight(), x / getWidth());
                    } else if (f10 > 0.0f) {
                        ensureBottomGlow();
                        androidx.core.widget.e.a(this.mBottomGlow, f10 / getHeight(), 1.0f - (x / getWidth()));
                    } else if (z10 || f3 != 0.0f || f10 != 0.0f) {
                        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
                        androidx.core.view.e0.k(this);
                    }
                    z10 = true;
                    if (z10) {
                        WeakHashMap weakHashMap2 = androidx.core.view.t0.f1408a;
                        androidx.core.view.e0.k(this);
                    } else {
                        WeakHashMap weakHashMap3 = androidx.core.view.t0.f1408a;
                        androidx.core.view.e0.k(this);
                    }
                }
                z10 = true;
                if (f10 < 0.0f) {
                    ensureTopGlow();
                    androidx.core.widget.e.a(this.mTopGlow, (-f10) / getHeight(), x / getWidth());
                } else if (f10 > 0.0f) {
                    ensureBottomGlow();
                    androidx.core.widget.e.a(this.mBottomGlow, f10 / getHeight(), 1.0f - (x / getWidth()));
                } else if (z10) {
                    WeakHashMap weakHashMap4 = androidx.core.view.t0.f1408a;
                    androidx.core.view.e0.k(this);
                } else {
                    WeakHashMap weakHashMap5 = androidx.core.view.t0.f1408a;
                    androidx.core.view.e0.k(this);
                }
                z10 = true;
                if (z10) {
                    WeakHashMap weakHashMap6 = androidx.core.view.t0.f1408a;
                    androidx.core.view.e0.k(this);
                } else {
                    WeakHashMap weakHashMap7 = androidx.core.view.t0.f1408a;
                    androidx.core.view.e0.k(this);
                }
            }
            considerReleasingGlowsOnScroll(i9, i10);
        }
        if (i13 != 0 || i12 != 0) {
            dispatchOnScrolled(i13, i12);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z11 && i13 == 0 && i12 == 0) ? false : true;
    }

    public void scrollStep(int i9, int i10, int[] iArr) {
        startInterceptRequestLayout();
        onEnterLayoutOrScroll();
        androidx.core.os.h.a(TRACE_SCROLL_TAG);
        fillRemainingScrollValues(this.mState);
        int iQ0 = i9 != 0 ? this.mLayout.q0(i9, this.mRecycler, this.mState) : 0;
        int iS0 = i10 != 0 ? this.mLayout.s0(i10, this.mRecycler, this.mState) : 0;
        androidx.core.os.h.b();
        repositionShadowingViews();
        onExitLayoutOrScroll();
        stopInterceptRequestLayout(false);
        if (iArr != null) {
            iArr[0] = iQ0;
            iArr[1] = iS0;
        }
    }

    @Override // android.view.View
    public void scrollTo(int i9, int i10) {
        Log.w(TAG, "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    public void scrollToPosition(int i9) {
        if (this.mLayoutSuppressed) {
            return;
        }
        stopScroll();
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            e1Var.r0(i9);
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

    public void setAccessibilityDelegateCompat(y1 y1Var) {
        this.mAccessibilityDelegate = y1Var;
        androidx.core.view.t0.j(this, y1Var);
    }

    public void setAdapter(t0 t0Var) {
        setLayoutFrozen(false);
        k(t0Var, false, true);
        processDataSetCompletelyChanged(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(w0 w0Var) {
        if (w0Var == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    public boolean setChildImportantForAccessibilityInternal(w1 w1Var, int i9) {
        if (isComputingLayout()) {
            w1Var.mPendingAccessibilityState = i9;
            this.mPendingAccessibilityImportanceChange.add(w1Var);
            return false;
        }
        View view = w1Var.itemView;
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.e0.s(view, i9);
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

    public void setEdgeEffectFactory(x0 x0Var) {
        x0Var.getClass();
        this.mEdgeEffectFactory = x0Var;
        invalidateGlows();
    }

    public void setHasFixedSize(boolean z10) {
        this.mHasFixedSize = z10;
    }

    public void setItemAnimator(a1 a1Var) {
        a1 a1Var2 = this.mItemAnimator;
        if (a1Var2 != null) {
            a1Var2.e();
            this.mItemAnimator.f2029a = null;
        }
        this.mItemAnimator = a1Var;
        if (a1Var != null) {
            a1Var.f2029a = this.mItemAnimatorListener;
        }
    }

    public void setItemViewCacheSize(int i9) {
        m1 m1Var = this.mRecycler;
        m1Var.f2164e = i9;
        m1Var.l();
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(e1 e1Var) {
        RecyclerView recyclerView;
        if (e1Var == this.mLayout) {
            return;
        }
        stopScroll();
        if (this.mLayout != null) {
            a1 a1Var = this.mItemAnimator;
            if (a1Var != null) {
                a1Var.e();
            }
            this.mLayout.k0(this.mRecycler);
            this.mLayout.l0(this.mRecycler);
            m1 m1Var = this.mRecycler;
            m1Var.f2162a.clear();
            m1Var.e();
            if (this.mIsAttached) {
                e1 e1Var2 = this.mLayout;
                e1Var2.f2084g = false;
                e1Var2.T(this);
            }
            this.mLayout.x0(null);
            this.mLayout = null;
        } else {
            m1 m1Var2 = this.mRecycler;
            m1Var2.f2162a.clear();
            m1Var2.e();
        }
        m mVar = this.mChildHelper;
        mVar.f2161b.h();
        ArrayList arrayList = mVar.c;
        int size = arrayList.size() - 1;
        while (true) {
            recyclerView = mVar.f2160a.f2195a;
            if (size < 0) {
                break;
            }
            w1 childViewHolderInt = getChildViewHolderInt((View) arrayList.get(size));
            if (childViewHolderInt != null) {
                childViewHolderInt.onLeftHiddenState(recyclerView);
            }
            arrayList.remove(size);
            size--;
        }
        int childCount = recyclerView.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = recyclerView.getChildAt(i9);
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeAllViews();
        this.mLayout = e1Var;
        if (e1Var != null) {
            if (e1Var.f2081b != null) {
                StringBuilder sb2 = new StringBuilder("LayoutManager ");
                sb2.append(e1Var);
                sb2.append(" is already attached to a RecyclerView:");
                throw new IllegalArgumentException(androidx.view.e.i(e1Var.f2081b, sb2));
            }
            e1Var.x0(this);
            if (this.mIsAttached) {
                this.mLayout.f2084g = true;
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
        androidx.core.view.s scrollingChildHelper = getScrollingChildHelper();
        if (scrollingChildHelper.d) {
            WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
            androidx.core.view.k0.z(scrollingChildHelper.c);
        }
        scrollingChildHelper.d = z10;
    }

    public void setOnFlingListener(h1 h1Var) {
        this.mOnFlingListener = h1Var;
    }

    @Deprecated
    public void setOnScrollListener(j1 j1Var) {
        this.mScrollListener = j1Var;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.mPreserveFocusAfterLayout = z10;
    }

    public void setRecycledViewPool(l1 l1Var) {
        m1 m1Var = this.mRecycler;
        l1 l1Var2 = m1Var.f2166g;
        if (l1Var2 != null) {
            l1Var2.f2159b--;
        }
        m1Var.f2166g = l1Var;
        if (l1Var == null || m1Var.f2167h.getAdapter() == null) {
            return;
        }
        m1Var.f2166g.f2159b++;
    }

    @Deprecated
    public void setRecyclerListener(n1 n1Var) {
    }

    public void setScrollState(int i9) {
        s1 s1Var;
        if (i9 == this.mScrollState) {
            return;
        }
        this.mScrollState = i9;
        if (i9 != 2) {
            v1 v1Var = this.mViewFlinger;
            v1Var.f2238g.removeCallbacks(v1Var);
            v1Var.c.abortAnimation();
            e1 e1Var = this.mLayout;
            if (e1Var != null && (s1Var = e1Var.f2082e) != null) {
                s1Var.o();
            }
        }
        dispatchOnScrollStateChanged(i9);
    }

    public void setScrollingTouchSlop(int i9) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i9 != 0) {
            if (i9 == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i9 + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(u1 u1Var) {
        this.mRecycler.getClass();
    }

    public boolean shouldDeferAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        if (!isComputingLayout()) {
            return false;
        }
        int iA = accessibilityEvent != null ? a0.b.a(accessibilityEvent) : 0;
        this.mEatenAccessibilityChangeFlags |= iA != 0 ? iA : 0;
        return true;
    }

    public void smoothScrollBy(int i9, int i10) {
        smoothScrollBy(i9, i10, null);
    }

    public void smoothScrollToPosition(int i9) {
        if (this.mLayoutSuppressed) {
            return;
        }
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            e1Var.B0(this, i9);
        }
    }

    public void startInterceptRequestLayout() {
        int i9 = this.mInterceptRequestLayoutDepth + 1;
        this.mInterceptRequestLayoutDepth = i9;
        if (i9 != 1 || this.mLayoutSuppressed) {
            return;
        }
        this.mLayoutWasDefered = false;
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i9) {
        return getScrollingChildHelper().h(i9, 0);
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
        getScrollingChildHelper().i(0);
    }

    public void stopScroll() {
        s1 s1Var;
        setScrollState(0);
        v1 v1Var = this.mViewFlinger;
        v1Var.f2238g.removeCallbacks(v1Var);
        v1Var.c.abortAnimation();
        e1 e1Var = this.mLayout;
        if (e1Var == null || (s1Var = e1Var.f2082e) == null) {
            return;
        }
        s1Var.o();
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

    public void swapAdapter(t0 t0Var, boolean z10) {
        setLayoutFrozen(false);
        k(t0Var, true, z10);
        processDataSetCompletelyChanged(true);
        requestLayout();
    }

    public void viewRangeUpdate(int i9, int i10, Object obj) {
        int i11;
        int i12;
        int iH = this.mChildHelper.h();
        int i13 = i10 + i9;
        for (int i14 = 0; i14 < iH; i14++) {
            View viewG = this.mChildHelper.g(i14);
            w1 childViewHolderInt = getChildViewHolderInt(viewG);
            if (childViewHolderInt != null && !childViewHolderInt.shouldIgnore() && (i12 = childViewHolderInt.mPosition) >= i9 && i12 < i13) {
                childViewHolderInt.addFlags(2);
                childViewHolderInt.addChangePayload(obj);
                ((f1) viewG.getLayoutParams()).c = true;
            }
        }
        m1 m1Var = this.mRecycler;
        ArrayList arrayList = m1Var.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            w1 w1Var = (w1) arrayList.get(size);
            if (w1Var != null && (i11 = w1Var.mPosition) >= i9 && i11 < i13) {
                w1Var.addFlags(2);
                m1Var.f(size);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.recyclerViewStyle);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:22:0x0038 A[SYNTHETIC] */
    public w1 findViewHolderForPosition(int i9, boolean z10) {
        m mVar;
        int iH = this.mChildHelper.h();
        w1 w1Var = null;
        for (int i10 = 0; i10 < iH; i10++) {
            w1 childViewHolderInt = getChildViewHolderInt(this.mChildHelper.g(i10));
            if (childViewHolderInt != null && !childViewHolderInt.isRemoved()) {
                if (z10) {
                    if (childViewHolderInt.mPosition != i9) {
                        continue;
                    } else {
                        mVar = this.mChildHelper;
                        if (mVar.c.contains(childViewHolderInt.itemView)) {
                            return childViewHolderInt;
                        }
                        w1Var = childViewHolderInt;
                    }
                } else if (childViewHolderInt.getLayoutPosition() != i9) {
                    continue;
                } else {
                    mVar = this.mChildHelper;
                    if (mVar.c.contains(childViewHolderInt.itemView)) {
                        return childViewHolderInt;
                    }
                    w1Var = childViewHolderInt;
                }
            }
        }
        return w1Var;
    }

    public void onExitLayoutOrScroll(boolean z10) {
        int i9 = this.mLayoutOrScrollCounter - 1;
        this.mLayoutOrScrollCounter = i9;
        if (i9 < 1) {
            this.mLayoutOrScrollCounter = 0;
            if (z10) {
                int i10 = this.mEatenAccessibilityChangeFlags;
                this.mEatenAccessibilityChangeFlags = 0;
                if (i10 != 0 && isAccessibilityEnabled()) {
                    AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                    accessibilityEventObtain.setEventType(2048);
                    a0.b.b(accessibilityEventObtain, i10);
                    sendAccessibilityEventUnchecked(accessibilityEventObtain);
                }
                dispatchPendingImportantForAccessibilityChanges();
            }
        }
    }

    public void smoothScrollBy(int i9, int i10, Interpolator interpolator) {
        smoothScrollBy(i9, i10, interpolator, Integer.MIN_VALUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecyclerView(Context context, AttributeSet attributeSet, int i9) {
        ClassLoader classLoader;
        Object[] objArr;
        Constructor constructor;
        super(context, attributeSet, i9);
        int i10 = 1;
        this.mObserver = new o1(this);
        this.mRecycler = new m1(this);
        this.mViewInfoStore = new j2();
        this.mUpdateChildViewsRunnable = new p0(0, this);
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
        this.mEdgeEffectFactory = new x0();
        t tVar = new t();
        tVar.f2029a = null;
        tVar.f2030b = new ArrayList();
        tVar.c = 120L;
        tVar.d = 120L;
        tVar.f2031e = 250L;
        tVar.f2032f = 250L;
        tVar.f2207g = true;
        tVar.f2208h = new ArrayList();
        tVar.f2209i = new ArrayList();
        tVar.f2210j = new ArrayList();
        tVar.f2211k = new ArrayList();
        tVar.f2212l = new ArrayList();
        tVar.f2213m = new ArrayList();
        tVar.f2214n = new ArrayList();
        tVar.f2215o = new ArrayList();
        tVar.f2216p = new ArrayList();
        tVar.f2217q = new ArrayList();
        tVar.f2218r = new ArrayList();
        this.mItemAnimator = tVar;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScaledHorizontalScrollFactor = Float.MIN_VALUE;
        this.mScaledVerticalScrollFactor = Float.MIN_VALUE;
        this.mPreserveFocusAfterLayout = true;
        this.mViewFlinger = new v1(this);
        this.mPrefetchRegistry = ALLOW_THREAD_GAP_WORK ? new z() : null;
        t1 t1Var = new t1();
        t1Var.f2219a = -1;
        t1Var.f2220b = 0;
        t1Var.c = 0;
        t1Var.d = 1;
        t1Var.f2221e = 0;
        t1Var.f2222f = false;
        t1Var.f2223g = false;
        t1Var.f2224h = false;
        t1Var.f2225i = false;
        t1Var.f2226j = false;
        t1Var.f2227k = false;
        this.mState = t1Var;
        this.mItemsAddedOrRemoved = false;
        this.mItemsChanged = false;
        this.mItemAnimatorListener = new r0(this);
        this.mPostedAnimatorRunner = false;
        this.mMinMaxLayoutPositions = new int[2];
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mReusableIntPair = new int[2];
        this.mPendingAccessibilityImportanceChange = new ArrayList();
        this.mItemAnimatorRunner = new p0(i10, this);
        this.mLastAutoMeasureNonExactMeasuredWidth = 0;
        this.mLastAutoMeasureNonExactMeasuredHeight = 0;
        this.mViewInfoProcessCallback = new r0(this);
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledHorizontalScrollFactor = androidx.core.view.u0.a(viewConfiguration);
        this.mScaledVerticalScrollFactor = androidx.core.view.u0.b(viewConfiguration);
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.mItemAnimator.f2029a = this.mItemAnimatorListener;
        initAdapterManager();
        this.mChildHelper = new m(new r0(this));
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        if (androidx.core.view.n0.b(this) == 0) {
            androidx.core.view.n0.l(this, 8);
        }
        if (androidx.core.view.e0.c(this) == 0) {
            androidx.core.view.e0.s(this, 1);
        }
        this.mAccessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new y1(this));
        int[] iArr = R$styleable.RecyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i9, 0);
        androidx.core.view.q0.c(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i9, 0);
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
                    Class<? extends U> clsAsSubclass = Class.forName(str, false, classLoader).asSubclass(e1.class);
                    try {
                        constructor = clsAsSubclass.getConstructor(LAYOUT_MANAGER_CONSTRUCTOR_SIGNATURE);
                        objArr = new Object[]{context, attributeSet, Integer.valueOf(i9), 0};
                    } catch (NoSuchMethodException e3) {
                        objArr = null;
                        try {
                            constructor = clsAsSubclass.getConstructor(null);
                        } catch (NoSuchMethodException e10) {
                            e10.initCause(e3);
                            throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + str, e10);
                        }
                    }
                    Object[] objArr2 = objArr;
                    constructor.setAccessible(true);
                    setLayoutManager((e1) constructor.newInstance(objArr2));
                } catch (ClassCastException e11) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + str, e11);
                } catch (ClassNotFoundException e12) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + str, e12);
                } catch (IllegalAccessException e13) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + str, e13);
                } catch (InstantiationException e14) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e14);
                } catch (InvocationTargetException e15) {
                    throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + str, e15);
                }
            }
        }
        int[] iArr2 = NESTED_SCROLLING_ATTRS;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i9, 0);
        androidx.core.view.q0.c(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i9, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
    }

    public boolean dispatchNestedPreScroll(int i9, int i10, int[] iArr, int[] iArr2, int i11) {
        return getScrollingChildHelper().c(i9, i10, iArr, iArr2, i11);
    }

    public boolean dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr, int i13) {
        return getScrollingChildHelper().e(i9, i10, i11, i12, iArr, i13, null);
    }

    public boolean hasNestedScrollingParent(int i9) {
        return getScrollingChildHelper().g(i9);
    }

    public void smoothScrollBy(int i9, int i10, Interpolator interpolator, int i11) {
        smoothScrollBy(i9, i10, interpolator, i11, false);
    }

    public boolean startNestedScroll(int i9, int i10) {
        return getScrollingChildHelper().h(i9, i10);
    }

    public void stopNestedScroll(int i9) {
        getScrollingChildHelper().i(i9);
    }

    public void smoothScrollBy(int i9, int i10, Interpolator interpolator, int i11, boolean z10) {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!e1Var.d()) {
            i9 = 0;
        }
        if (!this.mLayout.e()) {
            i10 = 0;
        }
        if (i9 == 0 && i10 == 0) {
            return;
        }
        if (i11 != Integer.MIN_VALUE && i11 <= 0) {
            scrollBy(i9, i10);
            return;
        }
        if (z10) {
            int i12 = i9 != 0 ? 1 : 0;
            if (i10 != 0) {
                i12 |= 2;
            }
            startNestedScroll(i12, 1);
        }
        this.mViewFlinger.b(i9, i10, interpolator, i11);
    }

    public final void dispatchNestedScroll(int i9, int i10, int i11, int i12, int[] iArr, int i13, int[] iArr2) {
        getScrollingChildHelper().e(i9, i10, i11, i12, iArr, i13, iArr2);
    }

    public void addItemDecoration(b1 b1Var) {
        addItemDecoration(b1Var, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        e1 e1Var = this.mLayout;
        if (e1Var != null) {
            return e1Var.t(layoutParams);
        }
        throw new IllegalStateException(androidx.view.e.i(this, new StringBuilder("RecyclerView has no LayoutManager")));
    }
}
