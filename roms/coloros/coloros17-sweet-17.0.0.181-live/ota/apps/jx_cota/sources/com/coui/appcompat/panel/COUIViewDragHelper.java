package com.coui.appcompat.panel;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import i0.o0;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.apache.commons.compress.archivers.tar.TarArchiveEntry;

/* JADX INFO: loaded from: classes.dex */
public class COUIViewDragHelper {
    private static final int BASE_SETTLE_DURATION = 256;
    public static final int DIRECTION_ALL = 3;
    public static final int DIRECTION_HORIZONTAL = 1;
    public static final int DIRECTION_VERTICAL = 2;
    public static final int EDGE_ALL = 15;
    public static final int EDGE_BOTTOM = 8;
    public static final int EDGE_LEFT = 1;
    public static final int EDGE_RIGHT = 2;
    private static final int EDGE_SIZE = 20;
    public static final int EDGE_TOP = 4;
    public static final int INVALID_POINTER = -1;
    private static final int MAX_SETTLE_DURATION = 600;
    public static final int STATE_DRAGGING = 1;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SETTLING = 2;
    private static final String TAG = "COUIViewDragHelper";
    private static final Interpolator sInterpolator = new Interpolator() { // from class: com.coui.appcompat.panel.COUIViewDragHelper.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f2) {
            float f10 = f2 - 1.0f;
            return (f10 * f10 * f10 * f10 * f10) + 1.0f;
        }
    };
    private final Callback mCallback;
    private View mCapturedView;
    private final int mDefaultEdgeSize;
    private int mDragState;
    private int[] mEdgeDragsInProgress;
    private int[] mEdgeDragsLocked;
    private int mEdgeSize;
    private int[] mInitialEdgesTouched;
    private float[] mInitialMotionX;
    private float[] mInitialMotionY;
    private float[] mLastMotionX;
    private float[] mLastMotionY;
    private float mMaxVelocity;
    private float mMinVelocity;
    private final ViewGroup mParentView;
    private int mPointersDown;
    private boolean mReleaseInProgress;
    private OverScroller mScroller;
    private int mTouchSlop;
    private int mTrackingEdges;
    private VelocityTracker mVelocityTracker;
    private int mActivePointerId = -1;
    private final Runnable mSetIdleRunnable = new Runnable() { // from class: com.coui.appcompat.panel.COUIViewDragHelper.2
        @Override // java.lang.Runnable
        public void run() {
            COUIViewDragHelper.this.setDragState(0);
        }
    };

    public static abstract class Callback {
        public int clampViewPositionHorizontal(View view, int i7, int i10) {
            return 0;
        }

        public int clampViewPositionVertical(View view, int i7, int i10) {
            return 0;
        }

        public int getOrderedChildIndex(int i7) {
            return i7;
        }

        public int getViewHorizontalDragRange(View view) {
            return 0;
        }

        public int getViewVerticalDragRange(View view) {
            return 0;
        }

        public void onEdgeDragStarted(int i7, int i10) {
        }

        public boolean onEdgeLock(int i7) {
            return false;
        }

        public void onEdgeTouched(int i7, int i10) {
        }

        public void onViewCaptured(View view, int i7) {
        }

        public void onViewDragStateChanged(int i7) {
        }

        public void onViewPositionChanged(View view, int i7, int i10, int i11, int i12) {
        }

        public void onViewReleased(View view, float f2, float f10) {
        }

        public abstract boolean tryCaptureView(View view, int i7);
    }

    private COUIViewDragHelper(Context context, ViewGroup viewGroup, Callback callback) {
        if (viewGroup == null) {
            throw new IllegalArgumentException("Parent view may not be null");
        }
        if (callback == null) {
            throw new IllegalArgumentException("Callback may not be null");
        }
        this.mParentView = viewGroup;
        this.mCallback = callback;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        int i7 = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
        this.mDefaultEdgeSize = i7;
        this.mEdgeSize = i7;
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMaxVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mMinVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
    }

    private boolean checkNewEdgeDrag(float f2, float f10, int i7, int i10) {
        float fAbs = Math.abs(f2);
        float fAbs2 = Math.abs(f10);
        if ((this.mInitialEdgesTouched[i7] & i10) == i10 && (this.mTrackingEdges & i10) != 0 && (this.mEdgeDragsLocked[i7] & i10) != i10 && (this.mEdgeDragsInProgress[i7] & i10) != i10) {
            int i11 = this.mTouchSlop;
            if (fAbs > i11 || fAbs2 > i11) {
                if (fAbs < fAbs2 * 0.5f && this.mCallback.onEdgeLock(i10)) {
                    int[] iArr = this.mEdgeDragsLocked;
                    iArr[i7] = iArr[i7] | i10;
                    return false;
                }
                if ((this.mEdgeDragsInProgress[i7] & i10) == 0 && fAbs > this.mTouchSlop) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean checkTouchSlop(View view, float f2, float f10) {
        if (view == null) {
            return false;
        }
        boolean z10 = this.mCallback.getViewHorizontalDragRange(view) > 0;
        boolean z11 = this.mCallback.getViewVerticalDragRange(view) > 0;
        if (z10 && z11) {
            float f11 = (f10 * f10) + (f2 * f2);
            int i7 = this.mTouchSlop;
            return f11 > ((float) (i7 * i7));
        }
        if (z10) {
            return Math.abs(f2) > ((float) this.mTouchSlop);
        }
        return z11 && Math.abs(f10) > ((float) this.mTouchSlop);
    }

    private int clampMag(int i7, int i10, int i11) {
        int iAbs = Math.abs(i7);
        if (iAbs < i10) {
            return 0;
        }
        if (iAbs > i11) {
            return i7 > 0 ? i11 : -i11;
        }
        return i7;
    }

    private void clearMotionHistory() {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.mInitialMotionY, 0.0f);
        Arrays.fill(this.mLastMotionX, 0.0f);
        Arrays.fill(this.mLastMotionY, 0.0f);
        Arrays.fill(this.mInitialEdgesTouched, 0);
        Arrays.fill(this.mEdgeDragsInProgress, 0);
        Arrays.fill(this.mEdgeDragsLocked, 0);
        this.mPointersDown = 0;
    }

    private int computeAxisDuration(int i7, int i10, int i11) {
        int iAbs;
        if (i7 == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f2 = width / 2;
        float fDistanceInfluenceForSnapDuration = (distanceInfluenceForSnapDuration(Math.min(1.0f, Math.abs(i7) / width)) * f2) + f2;
        int iAbs2 = Math.abs(i10);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i7) / (i11 == 0 ? 1 : Math.abs(i11))) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, MAX_SETTLE_DURATION);
    }

    private int computeSettleDuration(View view, int i7, int i10, int i11, int i12) {
        float f2;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        int iClampMag = clampMag(i11, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iClampMag2 = clampMag(i12, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iAbs = Math.abs(i7);
        int iAbs2 = Math.abs(i10);
        int iAbs3 = Math.abs(iClampMag);
        int iAbs4 = Math.abs(iClampMag2);
        int i13 = iAbs3 + iAbs4;
        int i14 = iAbs + iAbs2;
        if (i13 <= 0) {
            if (i14 > 0) {
                f11 = i14;
                f2 = iAbs / f11;
                f12 = iAbs2;
            } else {
                f2 = 0.5f;
                f10 = 0.5f;
            }
            return (int) ((computeAxisDuration(i10, iClampMag2, this.mCallback.getViewVerticalDragRange(view)) * f10) + (computeAxisDuration(i7, iClampMag, this.mCallback.getViewHorizontalDragRange(view)) * f2));
        }
        if (iClampMag != 0) {
            f13 = iAbs3;
            f14 = i13;
        } else {
            f13 = iAbs;
            f14 = i14;
        }
        f2 = f13 / f14;
        if (iClampMag2 != 0) {
            f12 = iAbs4;
            f11 = i13;
        } else {
            f12 = iAbs2;
            f11 = i14;
        }
        f10 = f12 / f11;
        return (int) ((computeAxisDuration(i10, iClampMag2, this.mCallback.getViewVerticalDragRange(view)) * f10) + (computeAxisDuration(i7, iClampMag, this.mCallback.getViewHorizontalDragRange(view)) * f2));
    }

    public static COUIViewDragHelper create(ViewGroup viewGroup, Callback callback) {
        return new COUIViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    private void dispatchViewReleased(float f2, float f10) {
        this.mReleaseInProgress = true;
        this.mCallback.onViewReleased(this.mCapturedView, f2, f10);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            setDragState(0);
        }
    }

    private float distanceInfluenceForSnapDuration(float f2) {
        return (float) Math.sin((f2 - 0.5f) * 0.47123894f);
    }

    private void dragTo(int i7, int i10, int i11, int i12) {
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        if (i11 != 0) {
            i7 = this.mCallback.clampViewPositionHorizontal(this.mCapturedView, i7, i11);
            WeakHashMap weakHashMap = o0.f6329a;
            this.mCapturedView.offsetLeftAndRight(i7 - left);
        }
        int i13 = i7;
        if (i12 != 0) {
            i10 = this.mCallback.clampViewPositionVertical(this.mCapturedView, i10, i12);
            WeakHashMap weakHashMap2 = o0.f6329a;
            this.mCapturedView.offsetTopAndBottom(i10 - top);
        }
        int i14 = i10;
        if (i11 == 0 && i12 == 0) {
            return;
        }
        this.mCallback.onViewPositionChanged(this.mCapturedView, i13, i14, i13 - left, i14 - top);
    }

    private void ensureMotionHistorySizeForId(int i7) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= i7) {
            int i10 = i7 + 1;
            float[] fArr2 = new float[i10];
            float[] fArr3 = new float[i10];
            float[] fArr4 = new float[i10];
            float[] fArr5 = new float[i10];
            int[] iArr = new int[i10];
            int[] iArr2 = new int[i10];
            int[] iArr3 = new int[i10];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
    }

    private boolean forceSettleCapturedViewAt(int i7, int i10, int i11, int i12) {
        int left = i7 - this.mCapturedView.getLeft();
        int top = i10 - this.mCapturedView.getTop();
        if (left == 0 && top == 0) {
            setDragState(0);
            return false;
        }
        computeSettleDuration(this.mCapturedView, left, top, i11, i12);
        setDragState(2);
        return true;
    }

    private int getEdgesTouched(int i7, int i10) {
        int i11 = i7 < this.mParentView.getLeft() + this.mEdgeSize ? 1 : 0;
        if (i10 < this.mParentView.getTop() + this.mEdgeSize) {
            i11 |= 4;
        }
        if (i7 > this.mParentView.getRight() - this.mEdgeSize) {
            i11 |= 2;
        }
        return i10 > this.mParentView.getBottom() - this.mEdgeSize ? i11 | 8 : i11;
    }

    private boolean isValidPointerForActionMove(int i7) {
        if (isPointerDown(i7)) {
            return true;
        }
        Log.e(TAG, "Ignoring pointerId=" + i7 + " because ACTION_DOWN was not received for this pointer before ACTION_MOVE. It likely happened because  COUIViewDragHelper did not receive all the events in the event stream.");
        return false;
    }

    private void releaseViewForPointerUp() {
        this.mVelocityTracker.computeCurrentVelocity(TarArchiveEntry.MILLIS_PER_SECOND, this.mMaxVelocity);
        dispatchViewReleased(clampMag(this.mVelocityTracker.getXVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity), clampMag(this.mVelocityTracker.getYVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.coui.appcompat.panel.COUIViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void reportNewEdgeDrags(float f2, float f10, int i7) {
        int i10;
        boolean zCheckNewEdgeDrag = checkNewEdgeDrag(f2, f10, i7, 1);
        ?? r5 = zCheckNewEdgeDrag;
        if (checkNewEdgeDrag(f10, f2, i7, 4)) {
            r5 = (zCheckNewEdgeDrag ? 1 : 0) | 4;
        }
        ?? r10 = r5;
        if (checkNewEdgeDrag(f2, f10, i7, 2)) {
            r10 = (r5 == true ? 1 : 0) | 2;
        }
        ?? r11 = r10;
        if (checkNewEdgeDrag(f10, f2, i7, 8)) {
            i10 = (r10 == true ? 1 : 0) | 8;
        }
        if (r11 == 0) {
            r11 = i10;
            return;
        }
        r11 = i10;
        int[] iArr = this.mEdgeDragsInProgress;
        iArr[i7] = (iArr[i7] | r11) == true ? 1 : 0;
        this.mCallback.onEdgeDragStarted(r11, i7);
    }

    private void saveInitialMotion(float f2, float f10, int i7) {
        ensureMotionHistorySizeForId(i7);
        float[] fArr = this.mInitialMotionX;
        this.mLastMotionX[i7] = f2;
        fArr[i7] = f2;
        float[] fArr2 = this.mInitialMotionY;
        this.mLastMotionY[i7] = f10;
        fArr2[i7] = f10;
        this.mInitialEdgesTouched[i7] = getEdgesTouched((int) f2, (int) f10);
        this.mPointersDown |= 1 << i7;
    }

    private void saveLastMotion(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i7 = 0; i7 < pointerCount; i7++) {
            int pointerId = motionEvent.getPointerId(i7);
            if (isValidPointerForActionMove(pointerId)) {
                float x5 = motionEvent.getX(i7);
                float y5 = motionEvent.getY(i7);
                this.mLastMotionX[pointerId] = x5;
                this.mLastMotionY[pointerId] = y5;
            }
        }
    }

    public void abort() {
        cancel();
        if (this.mDragState == 2) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mScroller.abortAnimation();
            int currX2 = this.mScroller.getCurrX();
            int currY2 = this.mScroller.getCurrY();
            this.mCallback.onViewPositionChanged(this.mCapturedView, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        setDragState(0);
    }

    public boolean canScroll(View view, boolean z10, int i7, int i10, int i11, int i12) {
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i14 = i11 + scrollX;
                if (i14 >= childAt.getLeft() && i14 < childAt.getRight() && (i13 = i12 + scrollY) >= childAt.getTop() && i13 < childAt.getBottom() && canScroll(childAt, true, i7, i10, i14 - childAt.getLeft(), i13 - childAt.getTop())) {
                    return true;
                }
            }
        }
        if (z10) {
            return view.canScrollHorizontally(-i7) || view.canScrollVertically(-i10);
        }
        return false;
    }

    public void cancel() {
        this.mActivePointerId = -1;
        clearMotionHistory();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    public void captureChildView(View view, int i7) {
        if (view.getParent() != this.mParentView) {
            throw new IllegalArgumentException("captureChildView: parameter must be a descendant of the COUIViewDragHelper's tracked parent view (" + this.mParentView + ")");
        }
        this.mCapturedView = view;
        this.mActivePointerId = i7;
        this.mCallback.onViewCaptured(view, i7);
        setDragState(1);
    }

    public boolean continueSettling(boolean z10) {
        if (this.mDragState == 2) {
            boolean zComputeScrollOffset = this.mScroller.computeScrollOffset();
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            int left = currX - this.mCapturedView.getLeft();
            int top = currY - this.mCapturedView.getTop();
            if (left != 0) {
                View view = this.mCapturedView;
                WeakHashMap weakHashMap = o0.f6329a;
                view.offsetLeftAndRight(left);
            }
            if (top != 0) {
                View view2 = this.mCapturedView;
                WeakHashMap weakHashMap2 = o0.f6329a;
                view2.offsetTopAndBottom(top);
            }
            if (left != 0 || top != 0) {
                this.mCallback.onViewPositionChanged(this.mCapturedView, currX, currY, left, top);
            }
            if (zComputeScrollOffset && currX == this.mScroller.getFinalX() && currY == this.mScroller.getFinalY()) {
                this.mScroller.abortAnimation();
                zComputeScrollOffset = false;
            }
            if (!zComputeScrollOffset) {
                if (z10) {
                    this.mParentView.post(this.mSetIdleRunnable);
                } else {
                    setDragState(0);
                }
            }
        }
        return this.mDragState == 2;
    }

    public View findTopChildUnder(int i7, int i10) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = this.mParentView.getChildAt(this.mCallback.getOrderedChildIndex(childCount));
            if (i7 >= childAt.getLeft() && i7 < childAt.getRight() && i10 >= childAt.getTop() && i10 < childAt.getBottom()) {
                return childAt;
            }
        }
        return null;
    }

    public void flingCapturedView(int i7, int i10, int i11, int i12) {
        if (!this.mReleaseInProgress) {
            throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
        }
        this.mScroller.fling(this.mCapturedView.getLeft(), this.mCapturedView.getTop(), (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId), i7, i11, i10, i12);
        setDragState(2);
    }

    public int getActivePointerId() {
        return this.mActivePointerId;
    }

    public View getCapturedView() {
        return this.mCapturedView;
    }

    public int getDefaultEdgeSize() {
        return this.mDefaultEdgeSize;
    }

    public int getEdgeSize() {
        return this.mEdgeSize;
    }

    public float getMinVelocity() {
        return this.mMinVelocity;
    }

    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public int getViewDragState() {
        return this.mDragState;
    }

    public boolean isCapturedViewUnder(int i7, int i10) {
        return isViewUnder(this.mCapturedView, i7, i10);
    }

    public boolean isEdgeTouched(int i7) {
        int length = this.mInitialEdgesTouched.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (isEdgeTouched(i7, i10)) {
                return true;
            }
        }
        return false;
    }

    public boolean isPointerDown(int i7) {
        return (this.mPointersDown & (1 << i7)) != 0;
    }

    public boolean isViewUnder(View view, int i7, int i10) {
        return view != null && i7 >= view.getLeft() && i7 < view.getRight() && i10 >= view.getTop() && i10 < view.getBottom();
    }

    public void processTouchEvent(MotionEvent motionEvent) {
        int i7;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i10 = 0;
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            View viewFindTopChildUnder = findTopChildUnder((int) x5, (int) y5);
            saveInitialMotion(x5, y5, pointerId);
            tryCaptureViewForDrag(viewFindTopChildUnder, pointerId);
            int i11 = this.mInitialEdgesTouched[pointerId];
            int i12 = this.mTrackingEdges;
            if ((i11 & i12) != 0) {
                this.mCallback.onEdgeTouched(i11 & i12, pointerId);
                return;
            }
            return;
        }
        if (actionMasked == 1) {
            if (this.mDragState == 1) {
                releaseViewForPointerUp();
            }
            cancel();
            return;
        }
        if (actionMasked == 2) {
            if (this.mDragState == 1) {
                if (isValidPointerForActionMove(this.mActivePointerId)) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                    float x7 = motionEvent.getX(iFindPointerIndex);
                    float y6 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.mLastMotionX;
                    int i13 = this.mActivePointerId;
                    int i14 = (int) (x7 - fArr[i13]);
                    int i15 = (int) (y6 - this.mLastMotionY[i13]);
                    dragTo(this.mCapturedView.getLeft() + i14, this.mCapturedView.getTop() + i15, i14, i15);
                    saveLastMotion(motionEvent);
                    return;
                }
                return;
            }
            int pointerCount = motionEvent.getPointerCount();
            while (i10 < pointerCount) {
                int pointerId2 = motionEvent.getPointerId(i10);
                if (isValidPointerForActionMove(pointerId2)) {
                    float x10 = motionEvent.getX(i10);
                    float y10 = motionEvent.getY(i10);
                    float f2 = x10 - this.mInitialMotionX[pointerId2];
                    float f10 = y10 - this.mInitialMotionY[pointerId2];
                    reportNewEdgeDrags(f2, f10, pointerId2);
                    if (this.mDragState != 1) {
                        View viewFindTopChildUnder2 = findTopChildUnder((int) x10, (int) y10);
                        if (checkTouchSlop(viewFindTopChildUnder2, f2, f10) && tryCaptureViewForDrag(viewFindTopChildUnder2, pointerId2)) {
                            break;
                        }
                    } else {
                        break;
                    }
                }
                i10++;
            }
            saveLastMotion(motionEvent);
            return;
        }
        if (actionMasked == 3) {
            if (this.mDragState == 1) {
                dispatchViewReleased(0.0f, 0.0f);
            }
            cancel();
            return;
        }
        if (actionMasked == 5) {
            int pointerId3 = motionEvent.getPointerId(actionIndex);
            float x11 = motionEvent.getX(actionIndex);
            float y11 = motionEvent.getY(actionIndex);
            saveInitialMotion(x11, y11, pointerId3);
            if (this.mDragState != 0) {
                if (isCapturedViewUnder((int) x11, (int) y11)) {
                    tryCaptureViewForDrag(this.mCapturedView, pointerId3);
                    return;
                }
                return;
            } else {
                tryCaptureViewForDrag(findTopChildUnder((int) x11, (int) y11), pointerId3);
                int i16 = this.mInitialEdgesTouched[pointerId3];
                int i17 = this.mTrackingEdges;
                if ((i16 & i17) != 0) {
                    this.mCallback.onEdgeTouched(i16 & i17, pointerId3);
                    return;
                }
                return;
            }
        }
        if (actionMasked != 6) {
            return;
        }
        int pointerId4 = motionEvent.getPointerId(actionIndex);
        if (this.mDragState == 1 && pointerId4 == this.mActivePointerId) {
            int pointerCount2 = motionEvent.getPointerCount();
            while (true) {
                if (i10 >= pointerCount2) {
                    i7 = -1;
                    break;
                }
                int pointerId5 = motionEvent.getPointerId(i10);
                if (pointerId5 != this.mActivePointerId) {
                    View viewFindTopChildUnder3 = findTopChildUnder((int) motionEvent.getX(i10), (int) motionEvent.getY(i10));
                    View view = this.mCapturedView;
                    if (viewFindTopChildUnder3 == view && tryCaptureViewForDrag(view, pointerId5)) {
                        i7 = this.mActivePointerId;
                        break;
                    }
                }
                i10++;
            }
            if (i7 == -1) {
                releaseViewForPointerUp();
            }
        }
        clearMotionHistory(pointerId4);
    }

    public void setCapturedView(View view) {
        this.mCapturedView = view;
    }

    public void setDragState(int i7) {
        this.mParentView.removeCallbacks(this.mSetIdleRunnable);
        if (this.mDragState != i7) {
            this.mDragState = i7;
            this.mCallback.onViewDragStateChanged(i7);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    public void setEdgeSize(int i7) {
        this.mEdgeSize = i7;
    }

    public void setEdgeTrackingEnabled(int i7) {
        this.mTrackingEdges = i7;
    }

    public void setMinVelocity(float f2) {
        this.mMinVelocity = f2;
    }

    public boolean settleCapturedViewAt(int i7, int i10) {
        if (this.mReleaseInProgress) {
            return forceSettleCapturedViewAt(i7, i10, (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:63:0x0101  */
    public boolean shouldInterceptTouchEvent(MotionEvent motionEvent) {
        View viewFindTopChildUnder;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        if (actionMasked == 0) {
            float x5 = motionEvent.getX();
            float y5 = motionEvent.getY();
            int pointerId = motionEvent.getPointerId(0);
            saveInitialMotion(x5, y5, pointerId);
            View viewFindTopChildUnder2 = findTopChildUnder((int) x5, (int) y5);
            if (viewFindTopChildUnder2 == this.mCapturedView && this.mDragState == 2) {
                tryCaptureViewForDrag(viewFindTopChildUnder2, pointerId);
            }
            int i7 = this.mInitialEdgesTouched[pointerId];
            int i10 = this.mTrackingEdges;
            if ((i7 & i10) != 0) {
                this.mCallback.onEdgeTouched(i7 & i10, pointerId);
            }
        } else if (actionMasked == 1) {
            cancel();
        } else if (actionMasked != 2) {
            if (actionMasked == 3) {
                cancel();
            } else if (actionMasked == 5) {
                int pointerId2 = motionEvent.getPointerId(actionIndex);
                float x7 = motionEvent.getX(actionIndex);
                float y6 = motionEvent.getY(actionIndex);
                saveInitialMotion(x7, y6, pointerId2);
                int i11 = this.mDragState;
                if (i11 == 0) {
                    int i12 = this.mInitialEdgesTouched[pointerId2];
                    int i13 = this.mTrackingEdges;
                    if ((i12 & i13) != 0) {
                        this.mCallback.onEdgeTouched(i12 & i13, pointerId2);
                    }
                } else if (i11 == 2 && (viewFindTopChildUnder = findTopChildUnder((int) x7, (int) y6)) == this.mCapturedView) {
                    tryCaptureViewForDrag(viewFindTopChildUnder, pointerId2);
                }
            } else if (actionMasked == 6) {
                clearMotionHistory(motionEvent.getPointerId(actionIndex));
            }
        } else if (this.mInitialMotionX != null && this.mInitialMotionY != null) {
            int pointerCount = motionEvent.getPointerCount();
            for (int i14 = 0; i14 < pointerCount; i14++) {
                int pointerId3 = motionEvent.getPointerId(i14);
                if (isValidPointerForActionMove(pointerId3)) {
                    float x10 = motionEvent.getX(i14);
                    float y10 = motionEvent.getY(i14);
                    float f2 = x10 - this.mInitialMotionX[pointerId3];
                    float f10 = y10 - this.mInitialMotionY[pointerId3];
                    View viewFindTopChildUnder3 = findTopChildUnder((int) x10, (int) y10);
                    boolean z10 = viewFindTopChildUnder3 != null && checkTouchSlop(viewFindTopChildUnder3, f2, f10);
                    if (!z10) {
                        reportNewEdgeDrags(f2, f10, pointerId3);
                        if (this.mDragState != 1) {
                            break;
                        }
                    } else {
                        int left = viewFindTopChildUnder3.getLeft();
                        int i15 = (int) f2;
                        int iClampViewPositionHorizontal = this.mCallback.clampViewPositionHorizontal(viewFindTopChildUnder3, left + i15, i15);
                        int top = viewFindTopChildUnder3.getTop();
                        int i16 = (int) f10;
                        int iClampViewPositionVertical = this.mCallback.clampViewPositionVertical(viewFindTopChildUnder3, top + i16, i16);
                        int viewHorizontalDragRange = this.mCallback.getViewHorizontalDragRange(viewFindTopChildUnder3);
                        int viewVerticalDragRange = this.mCallback.getViewVerticalDragRange(viewFindTopChildUnder3);
                        if ((viewHorizontalDragRange == 0 || (viewHorizontalDragRange > 0 && iClampViewPositionHorizontal == left)) && (viewVerticalDragRange == 0 || (viewVerticalDragRange > 0 && iClampViewPositionVertical == top))) {
                            break;
                        }
                        reportNewEdgeDrags(f2, f10, pointerId3);
                        if (this.mDragState != 1 || (z10 && tryCaptureViewForDrag(viewFindTopChildUnder3, pointerId3))) {
                            break;
                        }
                    }
                }
            }
            saveLastMotion(motionEvent);
        }
        return this.mDragState == 1;
    }

    public boolean smoothSlideViewTo(View view, int i7, int i10) {
        this.mCapturedView = view;
        this.mActivePointerId = -1;
        boolean zForceSettleCapturedViewAt = forceSettleCapturedViewAt(i7, i10, 0, 0);
        if (!zForceSettleCapturedViewAt && this.mDragState == 0 && this.mCapturedView != null) {
            this.mCapturedView = null;
        }
        return zForceSettleCapturedViewAt;
    }

    public boolean tryCaptureViewForDrag(View view, int i7) {
        if (view == this.mCapturedView && this.mActivePointerId == i7) {
            return true;
        }
        if (view == null || !this.mCallback.tryCaptureView(view, i7)) {
            return false;
        }
        this.mActivePointerId = i7;
        captureChildView(view, i7);
        return true;
    }

    private float clampMag(float f2, float f10, float f11) {
        float fAbs = Math.abs(f2);
        if (fAbs < f10) {
            return 0.0f;
        }
        if (fAbs > f11) {
            return f2 > 0.0f ? f11 : -f11;
        }
        return f2;
    }

    public static COUIViewDragHelper create(ViewGroup viewGroup, float f2, Callback callback) {
        COUIViewDragHelper cOUIViewDragHelperCreate = create(viewGroup, callback);
        cOUIViewDragHelperCreate.mTouchSlop = (int) ((1.0f / f2) * cOUIViewDragHelperCreate.mTouchSlop);
        return cOUIViewDragHelperCreate;
    }

    public boolean isEdgeTouched(int i7, int i10) {
        return isPointerDown(i10) && (this.mInitialEdgesTouched[i10] & i7) != 0;
    }

    public boolean checkTouchSlop(int i7) {
        int length = this.mInitialMotionX.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (checkTouchSlop(i7, i10)) {
                return true;
            }
        }
        return false;
    }

    public boolean checkTouchSlop(int i7, int i10) {
        if (!isPointerDown(i10)) {
            return false;
        }
        boolean z10 = (i7 & 1) == 1;
        boolean z11 = (i7 & 2) == 2;
        float f2 = this.mLastMotionX[i10] - this.mInitialMotionX[i10];
        float f10 = this.mLastMotionY[i10] - this.mInitialMotionY[i10];
        if (z10 && z11) {
            float f11 = (f10 * f10) + (f2 * f2);
            int i11 = this.mTouchSlop;
            return f11 > ((float) (i11 * i11));
        }
        if (z10) {
            return Math.abs(f2) > ((float) this.mTouchSlop);
        }
        return z11 && Math.abs(f10) > ((float) this.mTouchSlop);
    }

    private void clearMotionHistory(int i7) {
        if (this.mInitialMotionX == null || !isPointerDown(i7)) {
            return;
        }
        this.mInitialMotionX[i7] = 0.0f;
        this.mInitialMotionY[i7] = 0.0f;
        this.mLastMotionX[i7] = 0.0f;
        this.mLastMotionY[i7] = 0.0f;
        this.mInitialEdgesTouched[i7] = 0;
        this.mEdgeDragsInProgress[i7] = 0;
        this.mEdgeDragsLocked[i7] = 0;
        this.mPointersDown = (~(1 << i7)) & this.mPointersDown;
    }
}
