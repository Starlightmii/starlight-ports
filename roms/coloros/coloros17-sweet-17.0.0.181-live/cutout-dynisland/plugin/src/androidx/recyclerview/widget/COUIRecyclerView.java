package androidx.recyclerview.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.channel.server.factory.AlwaysPuller;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.A0;
import com.oplus.systemui.plugins.r8.AbstractC0586u4;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.C0085c4;
import com.oplus.systemui.plugins.r8.C0113d4;
import com.oplus.systemui.plugins.r8.C0140e4;
import com.oplus.systemui.plugins.r8.C0168f4;
import com.oplus.systemui.plugins.r8.C0196g4;
import com.oplus.systemui.plugins.r8.C0530s4;
import com.oplus.systemui.plugins.r8.C0558t4;
import com.oplus.systemui.plugins.r8.C0632vm;
import com.oplus.systemui.plugins.r8.C0643w5;
import com.oplus.systemui.plugins.r8.InterfaceC0252i4;
import com.oplus.systemui.plugins.r8.N4;
import com.oplus.systemui.plugins.r8.O4;
import com.oplus.systemui.plugins.r8.P4;
import com.oplus.systemui.plugins.r8.T7;
import com.oplus.systemui.plugins.r8.Wi;
import com.oplus.systemui.plugins.r8.Yp;
import com.oplus.systemui.plugins.r8.fr;
import java.util.ArrayList;
import java.util.WeakHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public class COUIRecyclerView extends RecyclerView implements N4 {
    public static final int CENTER_ALIGN = 2;
    private static final boolean COUI_DEBUG;
    private static final int CUSTOM_TOUCH_SLOP = 2;
    private static final int DEBUG_PAINT_TEXT_OFFSET_Y = 50;
    private static final int DEBUG_PAINT_TEXT_SIZE = 30;
    private static final float DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE = 20.0f;
    private static final int DEFAULT_INTERACTING_NESTED_SCROLL_VELOCITY_THRESHOLD = 2500;
    private static final double DEGREE_TO_ARC_CONSTANT = 0.017453292519943295d;
    private static final int FLING_SCROLL_THRESHOLD = 1000;
    private static final int FLING_SCROLL_THRESHOLD_WHILE_OVER_SCROLLING = 6000;
    private static final float HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE = 3.2f;
    private static final int INVALID_POINTER = -1;
    private static final int OVER_SCROLL_TOUCH_DURATION_THRESHOLD;
    private static final int OVER_SCROLL_TOUCH_OFFSET_THRESHOLD = 10;
    private static final int SLOW_SCROLL_THRESHOLD = 2500;
    public static final int START_ALIGN = 1;
    static final String TAG = "COUIRecyclerView";
    private static final float VERTICAL_SPRING_BACK_TENSION_MULTIPLE = 2.15f;
    final int FLING;
    final int OVER_FLING;
    final int OVER_SCROLLING;
    private final int SCROLLBARS_NONE;
    private final int SCROLLBARS_VERTICAL;
    final int SCROLLING;
    private float mAbortVelocityX;
    private float mAbortVelocityY;
    private boolean mAvoidAccidentalTouch;
    private C0558t4 mCOUILocateOverScroller;
    private COUIRecyclerDividerManager mCOUIRecyclerDividerManager;
    private P4 mCOUIScrollBar;
    private float mClickVelocityX;
    private float mClickVelocityY;
    private float mDebugAbortVelocityX;
    private float mDebugAbortVelocityY;
    private Paint mDebugPaint;
    private int mDispatchEventVelocityThreshold;
    private boolean mEnableDispatchEventWhileOverScrolling;
    private boolean mEnableDispatchEventWhileScrolling;
    private boolean mEnableFlingSpeedIncrease;
    private boolean mEnableOptimizedScroll;
    private boolean mEnablePointerDown;
    private boolean mEnableVibrator;
    private float mEventFilterAngle;
    private float mFastFlingVelocity;
    private boolean mFixScrollTypeForOverScrolling;
    private float mFlingRatio;
    private float mFlingVelocityX;
    private float mFlingVelocityY;
    private C0140e4 mGradualStopHelper;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private RecyclerView.OnItemTouchListener mInterceptingOnItemTouchListener;
    private boolean mIsOverScrollingReverseFling;
    private boolean mIsTouchDownWhileOverScrolling;
    private boolean mIsTouchDownWhileSlowScrolling;
    private boolean mIsUseNativeOverScroll;
    private boolean mItemClickableWhileOverScrolling;
    private boolean mItemClickableWhileSlowScrolling;
    private int mLastTouchX;
    private int mLastTouchY;
    private C0113d4 mLocateHelper;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mNestedOffsets;
    private RecyclerView.OnFlingListener mOnFlingListener;
    private ArrayList<RecyclerView.OnItemTouchListener> mOnItemTouchListeners;
    boolean mOverScrollEnable;
    private InterfaceC0252i4 mOverScroller;
    private int mOverflingDistance;
    private int mOverscrollDistance;
    private int mScreenHeight;
    private int mScreenWidth;
    private final int[] mScrollOffset;
    private int mScrollPointerId;
    private int mScrollState;
    private int mScrollType;
    private Drawable mScrollbarThumbVertical;
    private int mScrollbars;
    private int mScrollbarsSize;
    private int mSlowScrollThreshold;
    private boolean mSmoothScrollFlag;
    private C0632vm mSpringOverScroller;
    private int mStyle;
    private int mTouchSlop;
    private long mTouchTime;
    private VelocityTracker mVelocityTracker;
    private float mVerticalSpringOverTension;
    private ViewFlinger mViewFlinger;

    public static class COUIDividerItemDecoration extends RecyclerView.ItemDecoration {
        private Drawable mDivider;
        private int mDividerColor;
        private int mDividerStrokeWidth;
        private int mOriginAlpha;
        private Paint mPaint;
        private int mPressDividerAlpha;
        private int mPressDividerPos;
        private int mPrevTop;

        public COUIDividerItemDecoration(Context context) {
            init(context);
        }

        private void init(Context context) {
            this.mDividerColor = fr.s(context, R.attr.couiColorDivider);
            this.mDividerStrokeWidth = Math.round(context.getResources().getDimension(R.dimen.coui_list_divider_height));
            Paint paint = new Paint(1);
            this.mPaint = paint;
            paint.setColor(this.mDividerColor);
            int alpha = this.mPaint.getAlpha();
            this.mOriginAlpha = alpha;
            this.mPressDividerAlpha = alpha;
        }

        public void drawDividerOuterBackground(Canvas canvas, RecyclerView recyclerView, View view) {
        }

        public void drawExpandableDivider(Canvas canvas, RecyclerView.ViewHolder viewHolder) {
            View view = viewHolder.itemView;
            boolean z = view.getLayoutDirection() == 1;
            int measuredHeight = view.getMeasuredHeight() - Math.max(1, this.mDividerStrokeWidth);
            int measuredHeight2 = view.getMeasuredHeight();
            int x = (int) (view.getX() + (z ? getDividerInsetEnd(viewHolder) : getDividerInsetStart(viewHolder)));
            int x2 = (int) ((view.getX() + view.getWidth()) - (z ? getDividerInsetStart(viewHolder) : getDividerInsetEnd(viewHolder)));
            Drawable drawable = this.mDivider;
            if (drawable == null) {
                canvas.drawRect(x, measuredHeight, x2, measuredHeight2, this.mPaint);
            } else {
                drawable.setBounds(x, measuredHeight, x2, measuredHeight2);
                this.mDivider.draw(canvas);
            }
        }

        public Drawable getDivider() {
            return this.mDivider;
        }

        public int getDividerColor() {
            return this.mDividerColor;
        }

        public int getDividerInsetEnd(RecyclerView.ViewHolder viewHolder) {
            return 0;
        }

        public int getDividerInsetStart(RecyclerView.ViewHolder viewHolder) {
            return 0;
        }

        public int getDividerStrokeWidth() {
            return this.mDividerStrokeWidth;
        }

        public Paint getPaint() {
            return this.mPaint;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
            int childCount = recyclerView.getChildCount();
            this.mPrevTop = -1;
            int i = 0;
            while (i < childCount) {
                View childAt = recyclerView.getChildAt(i);
                if (shouldDrawDivider(recyclerView, i)) {
                    drawDividerOuterBackground(canvas, recyclerView, childAt);
                    boolean z = childAt.getLayoutDirection() == 1;
                    int y = (int) (childAt.getY() + childAt.getHeight());
                    if (this.mPrevTop != y) {
                        this.mPrevTop = y;
                        int iMax = Math.max(1, this.mDividerStrokeWidth) + y;
                        int x = (int) (childAt.getX() + (z ? getDividerInsetEnd(recyclerView, i) : getDividerInsetStart(recyclerView, i)));
                        int x2 = (int) ((childAt.getX() + childAt.getWidth()) - (z ? getDividerInsetStart(recyclerView, i) : getDividerInsetEnd(recyclerView, i)));
                        int i2 = this.mPressDividerPos;
                        int i3 = (i2 == i || i2 + (-1) == i) ? this.mPressDividerAlpha : this.mOriginAlpha;
                        Drawable drawable = this.mDivider;
                        if (drawable == null) {
                            this.mPaint.setAlpha(i3);
                            canvas.drawRect(x, y, x2, iMax, this.mPaint);
                        } else {
                            drawable.setAlpha(i3);
                            this.mDivider.setBounds(x, y, x2, iMax);
                            this.mDivider.draw(canvas);
                        }
                    }
                }
                i++;
            }
        }

        public void setDivider(RecyclerView recyclerView, Drawable drawable) {
            this.mDivider = drawable;
            if (recyclerView != null) {
                recyclerView.invalidateItemDecorations();
            }
        }

        public void setDividerColor(RecyclerView recyclerView, int i) {
            this.mDividerColor = i;
            this.mPaint.setColor(i);
            if (recyclerView != null) {
                recyclerView.invalidateItemDecorations();
            }
        }

        public void setDividerStrokeWidth(RecyclerView recyclerView, int i) {
            this.mDividerStrokeWidth = i;
            this.mPaint.setStrokeWidth(i);
            if (recyclerView != null) {
                recyclerView.invalidateItemDecorations();
            }
        }

        public void setPressDividerAlpha(int i) {
            this.mPressDividerAlpha = i;
        }

        public void setPressDividerPos(int i) {
            this.mPressDividerPos = i;
        }

        public boolean shouldDrawDivider(RecyclerView recyclerView, int i) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            return adapter == null || adapter.getItemCount() - 1 != i;
        }

        public int getDividerInsetEnd(RecyclerView recyclerView, int i) {
            return 0;
        }

        public int getDividerInsetStart(RecyclerView recyclerView, int i) {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    public interface ICOUIDividerDecorationInterface {
        default boolean drawDivider() {
            return false;
        }

        default View getDividerEndAlignView() {
            return null;
        }

        default int getDividerEndInset() {
            return 0;
        }

        default View getDividerStartAlignView() {
            return null;
        }

        default int getDividerStartInset() {
            return 0;
        }
    }

    public class ViewFlinger implements Runnable {
        private int mLastFlingX;
        private int mLastFlingY;
        Interpolator mInterpolator = RecyclerView.sQuinticInterpolator;
        private boolean mEatRunOnAnimationRequest = false;
        private boolean mReSchedulePostAnimationCallback = false;

        public ViewFlinger() {
        }

        private int computeScrollDuration(int i, int i2, int i3, int i4) {
            int iRound;
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            int iSqrt = (int) Math.sqrt((i4 * i4) + (i3 * i3));
            int iSqrt2 = (int) Math.sqrt((i2 * i2) + (i * i));
            COUIRecyclerView cOUIRecyclerView = COUIRecyclerView.this;
            int width = z ? cOUIRecyclerView.getWidth() : cOUIRecyclerView.getHeight();
            int i5 = width / 2;
            float f = width;
            float f2 = i5;
            float fDistanceInfluenceForSnapDuration = (distanceInfluenceForSnapDuration(Math.min(1.0f, (iSqrt2 * 1.0f) / f)) * f2) + f2;
            if (iSqrt > 0) {
                iRound = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iSqrt) * 1000.0f) * 4;
            } else {
                if (!z) {
                    iAbs = iAbs2;
                }
                iRound = (int) (((iAbs / f) + 1.0f) * 300.0f);
            }
            return Math.min(iRound, VibrateUtils.STRENGTH_MAX_STEP);
        }

        private float distanceInfluenceForSnapDuration(float f) {
            return (float) Math.sin((f - 0.5f) * 0.47123894f);
        }

        private void internalPostOnAnimation() {
            COUIRecyclerView.this.removeCallbacks(this);
            COUIRecyclerView cOUIRecyclerView = COUIRecyclerView.this;
            WeakHashMap weakHashMap = Yp.a;
            cOUIRecyclerView.postOnAnimation(this);
        }

        /* JADX WARN: Code duplicated, block: B:100:0x022e  */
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
        public void fling(int i, int i2) {
            View viewA;
            int i3;
            int iRound;
            int position;
            int decoratedStart;
            int decoratedMeasurement;
            View view;
            COUIRecyclerView.this.mFlingVelocityX = i;
            COUIRecyclerView.this.mFlingVelocityY = i2;
            COUIRecyclerView.this.setScrollState(2);
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            Interpolator interpolator = this.mInterpolator;
            Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
            if (interpolator != interpolator2) {
                this.mInterpolator = interpolator2;
                if (COUIRecyclerView.this.mOverScroller != null) {
                    COUIRecyclerView.this.mOverScroller.d(interpolator2);
                }
            }
            if (COUIRecyclerView.this.mOverScroller != null) {
                COUIRecyclerView.this.mOverScroller.fling(0, 0, i, i2, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
                int iH = COUIRecyclerView.this.mOverScroller.h();
                InterfaceC0252i4 interfaceC0252i4 = COUIRecyclerView.this.mOverScroller;
                C0113d4 c0113d4 = COUIRecyclerView.this.mLocateHelper;
                RecyclerView.LayoutManager layoutManager = c0113d4.d;
                if (layoutManager == null || layoutManager != c0113d4.a.getLayoutManager()) {
                    c0113d4.d = c0113d4.a.getLayoutManager();
                }
                RecyclerView.LayoutManager layoutManager2 = c0113d4.d;
                int itemCount = layoutManager2.getItemCount();
                int i4 = -1;
                if (itemCount != 0 && (viewA = c0113d4.a(layoutManager2)) != null) {
                    int position2 = layoutManager2.getPosition(viewA);
                    int i5 = itemCount - 1;
                    PointF pointFComputeScrollVectorForPosition = ((RecyclerView.SmoothScroller.ScrollVectorProvider) layoutManager2).computeScrollVectorForPosition(i5);
                    if (pointFComputeScrollVectorForPosition != null) {
                        float f = 1.0f;
                        if (layoutManager2.canScrollHorizontally()) {
                            OrientationHelper orientationHelperB = c0113d4.b(layoutManager2);
                            int childCount = layoutManager2.getChildCount();
                            if (childCount == 0) {
                                i3 = 1;
                            } else {
                                int i6 = 0;
                                int i7 = Integer.MAX_VALUE;
                                int i8 = Integer.MIN_VALUE;
                                i3 = 1;
                                View view2 = null;
                                View view3 = null;
                                while (i6 < childCount) {
                                    View childAt = layoutManager2.getChildAt(i6);
                                    int i9 = i6;
                                    int position3 = layoutManager2.getPosition(childAt);
                                    if (position3 != i4 && position3 != layoutManager2.getItemCount() - 1 && position3 != 0) {
                                        if (position3 < i7) {
                                            view2 = childAt;
                                            i7 = position3;
                                        }
                                        if (position3 > i8) {
                                            view3 = childAt;
                                            i8 = position3;
                                        }
                                    }
                                    i6 = i9 + 1;
                                    i4 = -1;
                                }
                                View view4 = view2;
                                if (view4 != null && (view = view3) != null) {
                                    int iMax = Math.max(orientationHelperB.getDecoratedEnd(view4), orientationHelperB.getDecoratedEnd(view)) - Math.min(orientationHelperB.getDecoratedStart(view4), orientationHelperB.getDecoratedStart(view));
                                    if (iMax != 0) {
                                        f = (iMax * 1.0f) / ((i8 - i7) + 1);
                                    }
                                }
                            }
                            iRound = Math.round(iH / f);
                            if (pointFComputeScrollVectorForPosition.x < 0.0f) {
                                iRound = -iRound;
                            }
                        } else {
                            i3 = 1;
                            iRound = 0;
                        }
                        int i10 = iRound + position2;
                        if (i10 == position2 || i10 < 0 || i10 >= itemCount) {
                            i4 = -1;
                        } else {
                            int i11 = c0113d4.b;
                            if (i11 == 2) {
                                View childAt2 = (layoutManager2.getPosition(viewA) != 0 || layoutManager2.getChildCount() == 0) ? null : layoutManager2.getChildAt(layoutManager2.getChildCount() - 1);
                                if (layoutManager2.getPosition(viewA) == i5 && layoutManager2.getChildCount() != 0) {
                                    childAt2 = layoutManager2.getChildAt(0);
                                }
                                int totalSpace = (c0113d4.b(layoutManager2).getTotalSpace() / 2) + c0113d4.b(layoutManager2).getStartAfterPadding();
                                if (childAt2 != null) {
                                    position = C0113d4.c(c0113d4.e) ? -((int) ((i10 - layoutManager2.getPosition(childAt2)) * f)) : (int) ((i10 - layoutManager2.getPosition(childAt2)) * f);
                                    decoratedStart = c0113d4.b(layoutManager2).getDecoratedStart(childAt2);
                                    decoratedMeasurement = c0113d4.b(layoutManager2).getDecoratedMeasurement(childAt2) / 2;
                                } else {
                                    position = C0113d4.c(c0113d4.e) ? -((int) ((i10 - layoutManager2.getPosition(viewA)) * f)) : (int) ((i10 - layoutManager2.getPosition(viewA)) * f);
                                    decoratedStart = c0113d4.b(layoutManager2).getDecoratedStart(viewA);
                                    decoratedMeasurement = c0113d4.b(layoutManager2).getDecoratedMeasurement(viewA) / 2;
                                }
                                i4 = ((decoratedMeasurement + decoratedStart) + position) - totalSpace;
                            } else if (i11 == i3) {
                                int endAfterPadding = C0113d4.c(c0113d4.e) ? c0113d4.b(layoutManager2).getEndAfterPadding() : c0113d4.b(layoutManager2).getStartAfterPadding();
                                int decoratedEnd = C0113d4.c(c0113d4.e) ? c0113d4.b(layoutManager2).getDecoratedEnd(viewA) : c0113d4.b(layoutManager2).getDecoratedStart(viewA);
                                int i12 = (int) ((i10 - position2) * f);
                                if (C0113d4.c(c0113d4.e)) {
                                    i12 = -i12;
                                }
                                i4 = (decoratedEnd + i12) - endAfterPadding;
                            } else {
                                i4 = -1;
                            }
                        }
                    }
                }
                interfaceC0252i4.setFinalX(i4);
            }
            postOnAnimation();
        }

        public void postOnAnimation() {
            if (this.mEatRunOnAnimationRequest) {
                this.mReSchedulePostAnimationCallback = true;
            } else {
                internalPostOnAnimation();
            }
        }

        /* JADX WARN: Code duplicated, block: B:55:0x0164  */
        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            int i4;
            int i5;
            COUIRecyclerView cOUIRecyclerView = COUIRecyclerView.this;
            if (cOUIRecyclerView.mLayout == null) {
                stop();
                return;
            }
            this.mReSchedulePostAnimationCallback = false;
            this.mEatRunOnAnimationRequest = true;
            cOUIRecyclerView.consumePendingUpdateOperations();
            InterfaceC0252i4 interfaceC0252i4 = COUIRecyclerView.this.mOverScroller;
            if (interfaceC0252i4 != null && interfaceC0252i4.computeScrollOffset()) {
                int iB = interfaceC0252i4.b();
                int i6 = interfaceC0252i4.i();
                int i7 = iB - this.mLastFlingX;
                int i8 = i6 - this.mLastFlingY;
                this.mLastFlingX = iB;
                this.mLastFlingY = i6;
                COUIRecyclerView cOUIRecyclerView2 = COUIRecyclerView.this;
                int[] iArr = cOUIRecyclerView2.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                if (cOUIRecyclerView2.dispatchNestedPreScroll(i7, i8, iArr, null, 1)) {
                    int[] iArr2 = COUIRecyclerView.this.mReusableIntPair;
                    i7 -= iArr2[0];
                    i8 -= iArr2[1];
                }
                COUIRecyclerView cOUIRecyclerView3 = COUIRecyclerView.this;
                if (cOUIRecyclerView3.mAdapter != null) {
                    int[] iArr3 = cOUIRecyclerView3.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    cOUIRecyclerView3.scrollStep(i7, i8, iArr3);
                    COUIRecyclerView cOUIRecyclerView4 = COUIRecyclerView.this;
                    int[] iArr4 = cOUIRecyclerView4.mReusableIntPair;
                    int i9 = iArr4[0];
                    int i10 = iArr4[1];
                    i7 -= i9;
                    i8 -= i10;
                    RecyclerView.SmoothScroller smoothScroller = cOUIRecyclerView4.mLayout.mSmoothScroller;
                    if (smoothScroller != null && !smoothScroller.isPendingInitialRun() && smoothScroller.isRunning()) {
                        int itemCount = COUIRecyclerView.this.mState.getItemCount();
                        if (itemCount == 0) {
                            smoothScroller.stop();
                        } else if (smoothScroller.getTargetPosition() >= itemCount) {
                            smoothScroller.setTargetPosition(itemCount - 1);
                            smoothScroller.onAnimation(i9, i10);
                        } else {
                            smoothScroller.onAnimation(i9, i10);
                        }
                    }
                    i2 = i10;
                    i = i9;
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i11 = i7;
                int i12 = i8;
                if (!COUIRecyclerView.this.mItemDecorations.isEmpty()) {
                    COUIRecyclerView.this.invalidate();
                }
                COUIRecyclerView cOUIRecyclerView5 = COUIRecyclerView.this;
                int[] iArr5 = cOUIRecyclerView5.mReusableIntPair;
                iArr5[0] = 0;
                iArr5[1] = 0;
                cOUIRecyclerView5.dispatchNestedScroll(i, i2, i11, i12, null, 1, iArr5);
                COUIRecyclerView cOUIRecyclerView6 = COUIRecyclerView.this;
                int[] iArr6 = cOUIRecyclerView6.mReusableIntPair;
                int i13 = i11 - iArr6[0];
                int i14 = i12 - iArr6[1];
                if (i != 0 || i2 != 0) {
                    cOUIRecyclerView6.dispatchOnScrolled(i, i2);
                }
                if (!COUIRecyclerView.this.mSmoothScrollFlag || (i13 == 0 && i14 == 0)) {
                    i3 = i14;
                    i4 = i13;
                } else {
                    interfaceC0252i4.abortAnimation();
                    COUIRecyclerView.this.mSmoothScrollFlag = false;
                    i4 = 0;
                    i3 = 0;
                }
                if (i3 != 0) {
                    COUIRecyclerView cOUIRecyclerView7 = COUIRecyclerView.this;
                    if (cOUIRecyclerView7.mOverScrollEnable) {
                        cOUIRecyclerView7.mScrollType = 3;
                        COUIRecyclerView.this.performFeedback();
                        COUIRecyclerView cOUIRecyclerView8 = COUIRecyclerView.this;
                        cOUIRecyclerView8.overScrollBy(0, i3, 0, cOUIRecyclerView8.getScrollY(), 0, 0, 0, COUIRecyclerView.this.mOverflingDistance, false);
                        i5 = i3;
                        if (COUIRecyclerView.this.mIsUseNativeOverScroll) {
                            if (COUIRecyclerView.this.mSpringOverScroller != null) {
                                COUIRecyclerView.this.mSpringOverScroller.j(interfaceC0252i4.f());
                                COUIRecyclerView.this.mSpringOverScroller.notifyVerticalEdgeReached(i5, 0, COUIRecyclerView.this.mOverflingDistance);
                            }
                        } else if (COUIRecyclerView.this.mOverScroller != null) {
                            COUIRecyclerView.this.mOverScroller.notifyVerticalEdgeReached(i5, 0, COUIRecyclerView.this.mOverflingDistance);
                        }
                    } else {
                        i5 = i3;
                    }
                } else {
                    i5 = i3;
                }
                if (i4 != 0) {
                    COUIRecyclerView cOUIRecyclerView9 = COUIRecyclerView.this;
                    if (cOUIRecyclerView9.mOverScrollEnable) {
                        cOUIRecyclerView9.mScrollType = 3;
                        COUIRecyclerView.this.performFeedback();
                        COUIRecyclerView cOUIRecyclerView10 = COUIRecyclerView.this;
                        cOUIRecyclerView10.overScrollBy(i4, 0, cOUIRecyclerView10.getScrollX(), 0, 0, 0, COUIRecyclerView.this.mOverflingDistance, 0, false);
                        if (COUIRecyclerView.this.mIsUseNativeOverScroll) {
                            if (COUIRecyclerView.this.mSpringOverScroller != null) {
                                COUIRecyclerView.this.mSpringOverScroller.e(interfaceC0252i4.a());
                                COUIRecyclerView.this.mSpringOverScroller.notifyHorizontalEdgeReached(i4, 0, COUIRecyclerView.this.mOverflingDistance);
                            }
                        } else if (COUIRecyclerView.this.mOverScroller != null) {
                            COUIRecyclerView.this.mOverScroller.notifyHorizontalEdgeReached(i4, 0, COUIRecyclerView.this.mOverflingDistance);
                        }
                    }
                }
                if (!COUIRecyclerView.this.awakenScrollBars()) {
                    COUIRecyclerView.this.invalidate();
                }
                boolean z = interfaceC0252i4.g() || (((interfaceC0252i4.b() == interfaceC0252i4.h()) || i4 != 0) && ((interfaceC0252i4.i() == interfaceC0252i4.c()) || i5 != 0));
                RecyclerView.SmoothScroller smoothScroller2 = COUIRecyclerView.this.mLayout.mSmoothScroller;
                if ((smoothScroller2 != null && smoothScroller2.isPendingInitialRun()) || !z) {
                    postOnAnimation();
                    COUIRecyclerView cOUIRecyclerView11 = COUIRecyclerView.this;
                    GapWorker gapWorker = cOUIRecyclerView11.mGapWorker;
                    if (gapWorker != null) {
                        gapWorker.postFromTraversal(cOUIRecyclerView11, i, i2);
                    }
                } else if (RecyclerView.ALLOW_THREAD_GAP_WORK) {
                    COUIRecyclerView.this.mPrefetchRegistry.clearPrefetchPositions();
                }
            }
            RecyclerView.SmoothScroller smoothScroller3 = COUIRecyclerView.this.mLayout.mSmoothScroller;
            if (smoothScroller3 != null && smoothScroller3.isPendingInitialRun()) {
                smoothScroller3.onAnimation(0, 0);
            }
            this.mEatRunOnAnimationRequest = false;
            if (this.mReSchedulePostAnimationCallback) {
                internalPostOnAnimation();
            } else {
                if (COUIRecyclerView.this.mScrollType == 3 && COUIRecyclerView.this.mOverScrollEnable) {
                    return;
                }
                COUIRecyclerView.this.setScrollState(0);
                COUIRecyclerView.this.stopNestedScroll(1);
            }
        }

        public void smoothScrollBy(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = computeScrollDuration(i, i2, 0, 0);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.sQuinticInterpolator;
            }
            if (this.mInterpolator != interpolator) {
                this.mInterpolator = interpolator;
                if (COUIRecyclerView.this.mOverScroller != null) {
                    COUIRecyclerView.this.mOverScroller.d(interpolator);
                }
            }
            this.mLastFlingY = 0;
            this.mLastFlingX = 0;
            COUIRecyclerView.this.setScrollState(2);
            if (COUIRecyclerView.this.mOverScroller != null) {
                COUIRecyclerView.this.mOverScroller.startScroll(0, 0, i, i2, i4);
            }
            postOnAnimation();
        }

        public boolean springBackToCenter() {
            int i;
            int i2;
            int i3;
            int i4;
            C0632vm c0632vm = COUIRecyclerView.this.mSpringOverScroller;
            boolean z = false;
            if (c0632vm instanceof C0196g4) {
                this.mLastFlingX = 0;
                this.mLastFlingY = 0;
                RecyclerView.LayoutManager layoutManager = COUIRecyclerView.this.getLayoutManager();
                int orientation = layoutManager instanceof LinearLayoutManager ? ((LinearLayoutManager) layoutManager).getOrientation() : 0;
                C0196g4 c0196g4 = (C0196g4) c0632vm;
                int iA = (int) c0196g4.o.a();
                if (iA != 0) {
                    if (C0196g4.p) {
                        Log.d("GradualStopOverScroller", c0196g4 + " childCenterDiff " + iA + " ]");
                    }
                    if (orientation == 0) {
                        i2 = iA;
                        i = 0;
                        i4 = i2;
                        i3 = 0;
                    } else {
                        i = iA;
                        i2 = 0;
                        i3 = i;
                        i4 = 0;
                    }
                    c0196g4.springBack(0, 0, i2, i4, i, i3);
                    z = true;
                }
                if (z) {
                    postOnAnimation();
                }
            }
            return z;
        }

        public void stop() {
            COUIRecyclerView.this.removeCallbacks(this);
            COUIRecyclerView cOUIRecyclerView = COUIRecyclerView.this;
            cOUIRecyclerView.initOverScroller(cOUIRecyclerView.getContext());
            COUIRecyclerView cOUIRecyclerView2 = COUIRecyclerView.this;
            float f = 0.0f;
            cOUIRecyclerView2.mAbortVelocityX = (cOUIRecyclerView2.mOverScroller == null || COUIRecyclerView.this.mOverScroller.a() == 0.0f) ? 0.0f : COUIRecyclerView.this.mFlingVelocityX;
            COUIRecyclerView cOUIRecyclerView3 = COUIRecyclerView.this;
            if (cOUIRecyclerView3.mOverScroller != null && COUIRecyclerView.this.mOverScroller.f() != 0.0f) {
                f = COUIRecyclerView.this.mFlingVelocityY;
            }
            cOUIRecyclerView3.mAbortVelocityY = f;
            if (COUIRecyclerView.this.mOverScroller != null) {
                COUIRecyclerView.this.mOverScroller.abortAnimation();
            }
            if (COUIRecyclerView.this.mSpringOverScroller != null) {
                COUIRecyclerView.this.mSpringOverScroller.abortAnimation();
            }
        }
    }

    static {
        COUI_DEBUG = AbstractC0586u4.a || Log.isLoggable(TAG, 3);
        OVER_SCROLL_TOUCH_DURATION_THRESHOLD = ViewConfiguration.getLongPressTimeout();
    }

    public COUIRecyclerView(Context context) {
        this(context, null);
    }

    private void cancelScroll() {
        resetScroll();
        setScrollState(0);
        AbstractC0594uc.F(this, 0);
        AbstractC0594uc.G(this, 0);
        this.mScrollType = 0;
    }

    private void cancelScrollWithAction() {
        resetScroll();
        setScrollState(0);
    }

    private void changeState() {
        if (this.mScrollState != 0) {
            this.mScrollState = 0;
            dispatchOnScrollStateChanged(0);
        }
    }

    private void createCOUIScrollDelegate(Context context) {
        int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_wight);
        int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_min_height);
        int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_margin_top);
        int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_margin_bottom);
        int dimensionPixelSize5 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_drawable_default_inset);
        int dimensionPixelSize6 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R.dimen.coui_scrollbar_drawable_pressed_inset);
        int iA = T7.a(getCOUIScrollableView().getContext(), R.color.coui_scrollbar_color);
        int iA2 = T7.a(getCOUIScrollableView().getContext(), R.color.coui_scrollbar_color);
        StateListDrawable stateListDrawable = new StateListDrawable();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(iA2);
        float f = dimensionPixelSize / 2.0f;
        gradientDrawable.setCornerRadius(f);
        stateListDrawable.addState(P4.k, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize6, dimensionPixelSize3, dimensionPixelSize6, dimensionPixelSize4));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColor(iA);
        gradientDrawable2.setCornerRadius(f);
        stateListDrawable.addState(P4.l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize5, dimensionPixelSize3, dimensionPixelSize5, dimensionPixelSize4));
        this.mCOUIScrollBar = new P4(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
    }

    private boolean dispatchClickEvent(View view, MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = true;
        int[] iArr = {0, 1};
        for (int i = 0; i < 2; i++) {
            motionEvent.setAction(iArr[i]);
            zDispatchTouchEvent &= view.dispatchTouchEvent(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    private boolean dispatchToOnItemTouchListeners(MotionEvent motionEvent) {
        RecyclerView.OnItemTouchListener onItemTouchListener = this.mInterceptingOnItemTouchListener;
        if (onItemTouchListener == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return findInterceptingOnItemTouchListener(motionEvent);
        }
        onItemTouchListener.onTouchEvent(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.mInterceptingOnItemTouchListener = null;
        }
        return true;
    }

    private boolean findInterceptingOnItemTouchListener(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            RecyclerView.OnItemTouchListener onItemTouchListener = this.mOnItemTouchListeners.get(i);
            if (onItemTouchListener.onInterceptTouchEvent(this, motionEvent) && action != 3) {
                this.mInterceptingOnItemTouchListener = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    private View findViewToDispatchClickEvent(MotionEvent motionEvent) {
        if (!isClickEvent(motionEvent)) {
            return null;
        }
        Rect rect = new Rect();
        View view = null;
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                childAt.getHitRect(rect);
                boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                if (zContains && dispatchClickEvent(childAt, motionEventObtain)) {
                    view = childAt;
                }
                motionEventObtain.recycle();
                if (COUI_DEBUG) {
                    childAt.setBackground(childAt == view ? new ColorDrawable(Color.parseColor("#80FF0000")) : null);
                }
            }
        }
        return view;
    }

    private String getFullClassName(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return COUIRecyclerView.class.getPackage().getName() + '.' + str;
    }

    private float getVelocityAlongScrollableDirection() {
        InterfaceC0252i4 interfaceC0252i4;
        InterfaceC0252i4 interfaceC0252i5;
        RecyclerView.LayoutManager layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0.0f;
        }
        if (layoutManager.canScrollHorizontally() && (interfaceC0252i5 = this.mOverScroller) != null) {
            return interfaceC0252i5.a();
        }
        if (!layoutManager.canScrollVertically() || (interfaceC0252i4 = this.mOverScroller) == null) {
            return 0.0f;
        }
        return interfaceC0252i4.f();
    }

    private boolean hookIfNeedInterceptMoveEvent(float f, float f2) {
        return !(this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling())) || f == 0.0f || ((double) Math.abs(f2 / f)) > Math.tan(((double) this.mEventFilterAngle) * DEGREE_TO_ARC_CONSTANT);
    }

    private void initAttr(Context context, AttributeSet attributeSet, int i) {
        if (attributeSet == null || attributeSet.getStyleAttribute() == 0) {
            this.mStyle = i;
        } else {
            this.mStyle = attributeSet.getStyleAttribute();
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, Wi.a, i, 0);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(3, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(2);
            this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(0, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initOnItemTouchListeners() {
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initOverScroller(Context context) {
        if (this.mOverScroller == null) {
            this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
            this.mSpringOverScroller = new C0632vm(context);
            C0558t4 c0558t4 = new C0558t4(context, null);
            c0558t4.a = new C0530s4(context);
            c0558t4.b = new C0530s4(context);
            c0558t4.c = C0558t4.f;
            c0558t4.e = new C0643w5();
            this.mCOUILocateOverScroller = c0558t4;
            enableFrameRate(true);
            setIsUseNativeOverScroll(false);
            setEnableFlingSpeedIncrease(this.mEnableFlingSpeedIncrease);
        }
    }

    private void initProperty(Context context) {
        int i = context.getResources().getDisplayMetrics().heightPixels;
        this.mOverscrollDistance = i;
        this.mOverflingDistance = i;
    }

    private void initViewFlinger() {
        if (this.mViewFlinger == null) {
            this.mViewFlinger = new ViewFlinger();
        }
    }

    private boolean isClickEvent(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() - this.mInitialTouchX);
        int y = (int) (motionEvent.getY() - this.mInitialTouchY);
        int iSqrt = (int) Math.sqrt((y * y) + (x * x));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mTouchTime;
        if (COUI_DEBUG) {
            Log.d(TAG, "onTouchEvent: ACTION_UP. touchDuration = " + jCurrentTimeMillis + ", offset = " + iSqrt);
        }
        return jCurrentTimeMillis < ((long) OVER_SCROLL_TOUCH_DURATION_THRESHOLD) && iSqrt < 10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDrawDivider(View view, int i) {
        return this.mCOUIRecyclerDividerManager.isDrawDivider(view, i);
    }

    private boolean isFastFling(float f, float f2) {
        return !this.mAvoidAccidentalTouch || Math.abs(f) > this.mFastFlingVelocity || Math.abs(f2) > this.mFastFlingVelocity;
    }

    private boolean isOverScrolling() {
        if (!this.mOverScrollEnable) {
            return false;
        }
        int i = this.mScrollType;
        return (i == 2 || i == 3) && isOverScrollingInScrollableDirection();
    }

    private boolean isOverScrollingInScrollableDirection() {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            return false;
        }
        if (layoutManager.canScrollVertically() && this.mLayout.canScrollHorizontally()) {
            return (getScrollY() == 0 || getScrollX() == 0) ? false : true;
        }
        if (this.mLayout.canScrollVertically()) {
            return getScrollY() != 0;
        }
        return this.mLayout.canScrollHorizontally() && getScrollX() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onSizeChanged$0() {
        C0140e4 c0140e4 = this.mGradualStopHelper;
        RecyclerView.LayoutManager layoutManagerE = c0140e4.e();
        if (layoutManagerE == null) {
            return;
        }
        OrientationHelper orientationHelperF = c0140e4.f(layoutManagerE);
        int childCount = layoutManagerE.getChildCount();
        View view = null;
        if (childCount != 0) {
            int totalSpace = (orientationHelperF.getTotalSpace() / 2) + orientationHelperF.getStartAfterPadding();
            int i = IntCompanionObject.MAX_VALUE;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = layoutManagerE.getChildAt(i2);
                int iAbs = Math.abs(((layoutManagerE.getDecoratedMeasuredWidth(childAt) / 2) + layoutManagerE.getDecoratedLeft(childAt)) - totalSpace);
                if (iAbs < i) {
                    view = childAt;
                    i = iAbs;
                }
            }
        }
        if (view == null) {
            return;
        }
        int totalSpace2 = (orientationHelperF.getTotalSpace() / 2) + orientationHelperF.getStartAfterPadding();
        int itemCount = layoutManagerE.getItemCount() - 1;
        if (layoutManagerE.getPosition(view) == 0) {
            totalSpace2 = c0140e4.g(c0140e4.b) ? orientationHelperF.getEndAfterPadding() - (orientationHelperF.getDecoratedMeasurement(view) / 2) : (orientationHelperF.getDecoratedMeasurement(view) / 2) + orientationHelperF.getStartAfterPadding();
        }
        if (layoutManagerE.getPosition(view) == itemCount) {
            totalSpace2 = c0140e4.g(c0140e4.b) ? (orientationHelperF.getDecoratedMeasurement(view) / 2) + orientationHelperF.getStartAfterPadding() : orientationHelperF.getEndAfterPadding() - (orientationHelperF.getDecoratedMeasurement(view) / 2);
        }
        int decoratedMeasurement = ((orientationHelperF.getDecoratedMeasurement(view) / 2) + orientationHelperF.getDecoratedStart(view)) - totalSpace2;
        if (Math.abs(decoratedMeasurement) > 1.0f) {
            if ((layoutManagerE instanceof LinearLayoutManager) && ((LinearLayoutManager) layoutManagerE).getOrientation() == 1) {
                c0140e4.a.smoothScrollBy(0, decoratedMeasurement);
            } else {
                c0140e4.a.smoothScrollBy(decoratedMeasurement, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onSizeChanged$1() {
        C0113d4 c0113d4 = this.mLocateHelper;
        if (c0113d4.b != 0) {
            c0113d4.d();
        }
    }

    private boolean needLocate() {
        return getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager) && ((LinearLayoutManager) getLayoutManager()).getOrientation() == 0;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:13:0x001c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0025  */
    /* JADX WARN: Code duplicated, block: B:17:0x0029  */
    /* JADX WARN: Code duplicated, block: B:20:0x002f  */
    /* JADX WARN: Code duplicated, block: B:22:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0066 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:27:0x0068  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x006e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:37:0x0096  */
    /* JADX WARN: Code duplicated, block: B:39:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x010a  */
    /* JADX WARN: Code duplicated, block: B:62:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119  */
    /* JADX WARN: Code duplicated, block: B:65:0x011d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0124  */
    /* JADX WARN: Code duplicated, block: B:69:0x0129  */
    /* JADX WARN: Code duplicated, block: B:72:0x012e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0133  */
    /* JADX WARN: Code duplicated, block: B:88:0x0183  */
    /* JADX WARN: Code duplicated, block: B:91:0x0210  */
    /* JADX WARN: Code duplicated, block: B:94:0x0225  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00ab, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0183, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    private boolean onInterceptTouchEventInternal(MotionEvent motionEvent) {
        RecyclerView.LayoutManager layoutManager;
        boolean zCanScrollHorizontally;
        boolean zCanScrollVertically;
        int actionMasked;
        int iMin;
        InterfaceC0252i4 interfaceC0252i4;
        float fA;
        InterfaceC0252i4 interfaceC0252i5;
        float f;
        boolean zIsFastFling;
        boolean zIsFastFling2;
        int i;
        int iFindPointerIndex;
        int x;
        int y;
        boolean z;
        P4 p4 = this.mCOUIScrollBar;
        if (p4 == null) {
            if (!this.mLayoutSuppressed) {
                this.mInterceptingOnItemTouchListener = null;
                if (findInterceptingOnItemTouchListener(motionEvent)) {
                    cancelScroll();
                    return true;
                }
                layoutManager = this.mLayout;
                if (layoutManager != null) {
                    zCanScrollHorizontally = layoutManager.canScrollHorizontally();
                    zCanScrollVertically = this.mLayout.canScrollVertically();
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    iMin = Math.min(Math.max(0, motionEvent.getActionIndex()), motionEvent.getPointerCount() - 1);
                    if (actionMasked != 0) {
                        if (this.mIgnoreMotionEventTillDown) {
                            this.mIgnoreMotionEventTillDown = false;
                        }
                        interfaceC0252i4 = this.mOverScroller;
                        if (interfaceC0252i4 != null) {
                            fA = interfaceC0252i4.a();
                        } else {
                            fA = 0.0f;
                        }
                        interfaceC0252i5 = this.mOverScroller;
                        if (interfaceC0252i5 != null) {
                            f = interfaceC0252i5.f();
                        } else {
                            f = 0.0f;
                        }
                        zIsFastFling = isFastFling(this.mFlingVelocityX, this.mAbortVelocityX);
                        zIsFastFling2 = isFastFling(this.mFlingVelocityY, this.mAbortVelocityY);
                        this.mIsTouchDownWhileSlowScrolling = (Math.abs(fA) <= 0.0f && Math.abs(fA) < ((float) this.mSlowScrollThreshold) && zIsFastFling) || (Math.abs(f) > 0.0f && Math.abs(f) < ((float) this.mSlowScrollThreshold) && zIsFastFling2);
                        this.mIsTouchDownWhileOverScrolling = isOverScrolling();
                        this.mTouchTime = System.currentTimeMillis();
                        if (COUI_DEBUG) {
                            this.mClickVelocityX = fA;
                            this.mClickVelocityY = f;
                            this.mDebugAbortVelocityX = this.mAbortVelocityX;
                            this.mDebugAbortVelocityY = this.mAbortVelocityY;
                            Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fA) + ", isFastFlingX=:" + zIsFastFling + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(f) + ", isFastFlingY=:" + zIsFastFling2 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                        }
                        this.mScrollPointerId = motionEvent.getPointerId(0);
                        int x2 = (int) (motionEvent.getX() + 0.5f);
                        this.mLastTouchX = x2;
                        this.mInitialTouchX = x2;
                        int y2 = (int) (motionEvent.getY() + 0.5f);
                        this.mLastTouchY = y2;
                        this.mInitialTouchY = y2;
                        if (this.mScrollState == 2) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            setScrollState(1);
                            stopNestedScroll(1);
                        }
                        int[] iArr = this.mNestedOffsets;
                        iArr[1] = 0;
                        iArr[0] = 0;
                        i = zCanScrollHorizontally;
                        if (zCanScrollVertically) {
                            i = (zCanScrollHorizontally ? 1 : 0) | 2;
                        }
                        startNestedScroll(i, 0);
                        this.mSmoothScrollFlag = false;
                    } else if (actionMasked != 1) {
                        this.mVelocityTracker.clear();
                        stopNestedScroll(0);
                    } else if (actionMasked != 2) {
                        iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.mScrollState != 1) {
                            int i2 = x - this.mInitialTouchX;
                            int i3 = y - this.mInitialTouchY;
                            if (zCanScrollHorizontally || Math.abs(i2) <= this.mTouchSlop || !hookIfNeedInterceptMoveEvent(i3, i2)) {
                                z = false;
                            } else {
                                this.mLastTouchX = x;
                                z = true;
                            }
                            if (zCanScrollVertically && Math.abs(i3) > this.mTouchSlop && hookIfNeedInterceptMoveEvent(i2, i3)) {
                                this.mLastTouchY = y;
                                z = true;
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                    } else if (actionMasked != 3) {
                        cancelScrollWithAction();
                    } else if (actionMasked != 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iMin);
                        int x3 = (int) (motionEvent.getX(iMin) + 0.5f);
                        this.mLastTouchX = x3;
                        this.mInitialTouchX = x3;
                        int y3 = (int) (motionEvent.getY(iMin) + 0.5f);
                        this.mLastTouchY = y3;
                        this.mInitialTouchY = y3;
                        if (!this.mEnablePointerDown) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    } else if (actionMasked == 6) {
                        onPointerUp(motionEvent);
                    }
                    if (this.mScrollState == 1) {
                    }
                }
            }
            return false;
        }
        if (!(motionEvent.getActionMasked() == 0 ? p4.c(motionEvent) : false)) {
            if (!this.mLayoutSuppressed) {
                this.mInterceptingOnItemTouchListener = null;
                if (findInterceptingOnItemTouchListener(motionEvent)) {
                    cancelScroll();
                    return true;
                }
                layoutManager = this.mLayout;
                if (layoutManager != null) {
                    zCanScrollHorizontally = layoutManager.canScrollHorizontally();
                    zCanScrollVertically = this.mLayout.canScrollVertically();
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    iMin = Math.min(Math.max(0, motionEvent.getActionIndex()), motionEvent.getPointerCount() - 1);
                    if (actionMasked != 0) {
                        if (this.mIgnoreMotionEventTillDown) {
                            this.mIgnoreMotionEventTillDown = false;
                        }
                        interfaceC0252i4 = this.mOverScroller;
                        if (interfaceC0252i4 != null) {
                            fA = interfaceC0252i4.a();
                        } else {
                            fA = 0.0f;
                        }
                        interfaceC0252i5 = this.mOverScroller;
                        if (interfaceC0252i5 != null) {
                            f = interfaceC0252i5.f();
                        } else {
                            f = 0.0f;
                        }
                        zIsFastFling = isFastFling(this.mFlingVelocityX, this.mAbortVelocityX);
                        zIsFastFling2 = isFastFling(this.mFlingVelocityY, this.mAbortVelocityY);
                        this.mIsTouchDownWhileSlowScrolling = (Math.abs(fA) <= 0.0f && Math.abs(fA) < ((float) this.mSlowScrollThreshold) && zIsFastFling) || (Math.abs(f) > 0.0f && Math.abs(f) < ((float) this.mSlowScrollThreshold) && zIsFastFling2);
                        this.mIsTouchDownWhileOverScrolling = isOverScrolling();
                        this.mTouchTime = System.currentTimeMillis();
                        if (COUI_DEBUG) {
                            this.mClickVelocityX = fA;
                            this.mClickVelocityY = f;
                            this.mDebugAbortVelocityX = this.mAbortVelocityX;
                            this.mDebugAbortVelocityY = this.mAbortVelocityY;
                            Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fA) + ", isFastFlingX=:" + zIsFastFling + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(f) + ", isFastFlingY=:" + zIsFastFling2 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                        }
                        this.mScrollPointerId = motionEvent.getPointerId(0);
                        int x4 = (int) (motionEvent.getX() + 0.5f);
                        this.mLastTouchX = x4;
                        this.mInitialTouchX = x4;
                        int y4 = (int) (motionEvent.getY() + 0.5f);
                        this.mLastTouchY = y4;
                        this.mInitialTouchY = y4;
                        if (this.mScrollState == 2) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            setScrollState(1);
                            stopNestedScroll(1);
                        }
                        int[] iArr2 = this.mNestedOffsets;
                        iArr2[1] = 0;
                        iArr2[0] = 0;
                        i = zCanScrollHorizontally;
                        if (zCanScrollVertically) {
                            i = (zCanScrollHorizontally ? 1 : 0) | 2;
                        }
                        startNestedScroll(i, 0);
                        this.mSmoothScrollFlag = false;
                    } else if (actionMasked != 1) {
                        this.mVelocityTracker.clear();
                        stopNestedScroll(0);
                    } else if (actionMasked != 2) {
                        iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        if (this.mScrollState != 1) {
                            int i4 = x - this.mInitialTouchX;
                            int i5 = y - this.mInitialTouchY;
                            if (zCanScrollHorizontally) {
                                z = false;
                            } else {
                                z = false;
                            }
                            if (zCanScrollVertically) {
                                this.mLastTouchY = y;
                                z = true;
                            }
                            if (z) {
                                setScrollState(1);
                            }
                        }
                    } else if (actionMasked != 3) {
                        cancelScrollWithAction();
                    } else if (actionMasked != 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iMin);
                        int x5 = (int) (motionEvent.getX(iMin) + 0.5f);
                        this.mLastTouchX = x5;
                        this.mInitialTouchX = x5;
                        int y5 = (int) (motionEvent.getY(iMin) + 0.5f);
                        this.mLastTouchY = y5;
                        this.mInitialTouchY = y5;
                        if (!this.mEnablePointerDown) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    } else if (actionMasked == 6) {
                        onPointerUp(motionEvent);
                    }
                    if (this.mScrollState == 1) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    private void onPointerUp(MotionEvent motionEvent) {
        int iMin = Math.min(Math.max(0, motionEvent.getActionIndex()), motionEvent.getPointerCount() - 1);
        if (motionEvent.getPointerId(iMin) == this.mScrollPointerId) {
            int i = iMin == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.mLastTouchY = y;
            this.mInitialTouchY = y;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void performFeedback() {
        if (this.mEnableVibrator) {
            performHapticFeedback(307);
        }
    }

    private void performOverScrollingReverseFling(float f, float f2) {
        this.mIsOverScrollingReverseFling = true;
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            c0632vm.k(getScrollX(), getScrollY(), (int) f, (int) f2);
        }
        changeState();
    }

    private void performSpringBack() {
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm == null || !c0632vm.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0)) {
            return;
        }
        changeState();
    }

    private void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
    }

    private void stopScrollersInternal() {
        initViewFlinger();
        this.mViewFlinger.stop();
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager != null) {
            layoutManager.stopSmoothScroller();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        initOnItemTouchListeners();
        this.mOnItemTouchListeners.add(onItemTouchListener);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        P4 p4 = this.mCOUIScrollBar;
        if (p4 == null) {
            return super.awakenScrollBars();
        }
        p4.a(AlwaysPuller.INTERVAL_REBIND);
        return false;
    }

    public void cancelHorizontalItemAlign() {
        C0113d4 c0113d4 = this.mLocateHelper;
        c0113d4.b = 0;
        c0113d4.a.removeOnScrollListener(c0113d4.f);
    }

    @Override // android.view.View
    public void computeScroll() {
        C0632vm c0632vm;
        if (this.mIsOverScrollingReverseFling) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (scrollX == 0 && scrollY == 0) {
                overScrollBy(-scrollX, -scrollY, scrollX, scrollY, 0, 0, 0, 0, false);
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
                this.mIsOverScrollingReverseFling = false;
                C0632vm c0632vm2 = this.mSpringOverScroller;
                int iA = c0632vm2 != null ? (int) c0632vm2.a() : 0;
                C0632vm c0632vm3 = this.mSpringOverScroller;
                int iF = c0632vm3 != null ? (int) c0632vm3.f() : 0;
                C0632vm c0632vm4 = this.mSpringOverScroller;
                if (c0632vm4 != null) {
                    c0632vm4.abortAnimation();
                }
                setScrollState(0);
                fling(iA, iF);
                return;
            }
        }
        if (this.mOverScrollEnable) {
            int i = this.mScrollType;
            if ((i == 2 || i == 3) && (c0632vm = this.mSpringOverScroller) != null && c0632vm.computeScrollOffset()) {
                int scrollX2 = getScrollX();
                int scrollY2 = getScrollY();
                int iB = c0632vm.b();
                int i2 = c0632vm.i();
                if (scrollX2 != iB || scrollY2 != i2) {
                    int i3 = this.mOverflingDistance;
                    overScrollBy(iB - scrollX2, i2 - scrollY2, scrollX2, scrollY2, 0, 0, i3, i3, false);
                    onScrollChanged(getScrollX(), getScrollY(), scrollX2, scrollY2);
                }
                if (c0632vm.g()) {
                    setScrollState(0);
                } else {
                    setScrollState(2);
                }
                if (awakenScrollBars()) {
                    return;
                }
                postInvalidateOnAnimation();
            }
        }
    }

    public boolean disallowInterceptWhenIsOverScrolling() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x010d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0133  */
    /* JADX WARN: Code duplicated, block: B:31:? A[RETURN, SYNTHETIC] */
    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z;
        super.dispatchDraw(canvas);
        if (COUI_DEBUG) {
            this.mDebugPaint.setTextSize(30.0f);
            this.mDebugPaint.setColor(-65536);
            canvas.drawText("isOverScrolling: " + isOverScrolling(), getWidth() / 2.0f, (getHeight() / 2.0f) - 50.0f, this.mDebugPaint);
            canvas.drawText("X: FlingVX: " + this.mFlingVelocityX + ", ClickVX: " + this.mClickVelocityX, getWidth() / 2.0f, getHeight() / 2.0f, this.mDebugPaint);
            canvas.drawText("Y: FlingVY: " + this.mFlingVelocityY + ", ClickVY: " + this.mClickVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 50.0f, this.mDebugPaint);
            canvas.drawText("AbortVX:" + this.mDebugAbortVelocityX + ", AbortVY:" + this.mDebugAbortVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 100.0f, this.mDebugPaint);
        }
        P4 p4 = this.mCOUIScrollBar;
        if (p4 != null) {
            if (!p4.i) {
                O4 o4 = p4.g;
                int i = o4.h;
                if (i == 0) {
                    return;
                }
                if (i == 2) {
                    z = true;
                    if (o4.d == null) {
                        o4.d = new float[1];
                    }
                    float[] fArr = o4.d;
                    if (o4.f.timeToValues(fArr) == android.graphics.Interpolator.Result.FREEZE_END) {
                        o4.h = 0;
                    } else {
                        p4.d.setAlpha(Math.round(fArr[0]));
                    }
                } else {
                    p4.d.setAlpha(255);
                }
                if (p4.d(0)) {
                    int scrollY = p4.a.getScrollY();
                    int scrollX = p4.a.getScrollX();
                    Drawable drawable = p4.d;
                    Rect rect = p4.c;
                    drawable.setBounds(rect.left + scrollX, rect.top + scrollY, rect.right + scrollX, rect.bottom + scrollY);
                    p4.d.draw(canvas);
                }
                if (z) {
                    p4.a.invalidate();
                }
            }
            p4.d.setAlpha(255);
            z = false;
            if (p4.d(0)) {
                int scrollY2 = p4.a.getScrollY();
                int scrollX2 = p4.a.getScrollX();
                Drawable drawable2 = p4.d;
                Rect rect2 = p4.c;
                drawable2.setBounds(rect2.left + scrollX2, rect2.top + scrollY2, rect2.right + scrollX2, rect2.bottom + scrollY2);
                p4.d.draw(canvas);
            }
            if (z) {
                p4.a.invalidate();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mCOUIRecyclerDividerManager.dispatchTouchEvent(motionEvent);
        if (motionEvent.getActionMasked() == 1 && isOverScrolling() && this.mScrollType == 3) {
            this.mScrollType = 2;
        }
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && isOverScrolling())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                InterfaceC0252i4 interfaceC0252i4 = this.mOverScroller;
                float f = 0.0f;
                this.mAbortVelocityX = (interfaceC0252i4 == null || interfaceC0252i4.a() == 0.0f) ? 0.0f : this.mFlingVelocityX;
                InterfaceC0252i4 interfaceC0252i5 = this.mOverScroller;
                if (interfaceC0252i5 != null && interfaceC0252i5.f() != 0.0f) {
                    f = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f;
                InterfaceC0252i4 interfaceC0252i6 = this.mOverScroller;
                if (interfaceC0252i6 != null) {
                    interfaceC0252i6.abortAnimation();
                }
                stopScroll();
            }
        }
        if (isOverScrolling() && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            performSpringBack();
            if (!isClickEvent(motionEvent)) {
                performFeedback();
            }
            postInvalidateOnAnimation();
        }
        if (motionEvent.getActionMasked() != 5 || this.mEnablePointerDown) {
            return super.dispatchTouchEvent(motionEvent);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void enableFrameRate(boolean z) {
        this.mSpringOverScroller.j.a(z);
        this.mCOUILocateOverScroller.e.a(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.mLayoutSuppressed) {
            return false;
        }
        int iCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (iCanScrollHorizontally == 0 || Math.abs(i) < this.mMinFlingVelocity) {
            i = 0;
        }
        if (!zCanScrollVertically || Math.abs(i2) < this.mMinFlingVelocity) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (!dispatchNestedPreFling(f, f2)) {
            this.mScrollType = 1;
            boolean z = iCanScrollHorizontally != 0 || zCanScrollVertically;
            dispatchNestedFling(f, f2, z);
            RecyclerView.OnFlingListener onFlingListener = this.mOnFlingListener;
            if (onFlingListener != null && onFlingListener.onFling(i, i2)) {
                return true;
            }
            if (z) {
                if (zCanScrollVertically) {
                    iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                }
                startNestedScroll(iCanScrollHorizontally, 1);
                int i3 = this.mMaxFlingVelocity;
                int iMax = Math.max(-i3, Math.min(i, i3));
                int i4 = this.mMaxFlingVelocity;
                this.mViewFlinger.fling(iMax, Math.max(-i4, Math.min(i2, i4)));
                return true;
            }
        }
        return false;
    }

    public P4 getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // com.oplus.systemui.plugins.r8.N4
    public View getCOUIScrollableView() {
        return this;
    }

    public int getHorizontalItemAlign() {
        return this.mLocateHelper.b;
    }

    public boolean getIsUseNativeOverScroll() {
        return this.mIsUseNativeOverScroll;
    }

    public C0113d4 getLocateHelper() {
        return this.mLocateHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getMaxFlingVelocity() {
        return this.mMaxFlingVelocity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getMinFlingVelocity() {
        return this.mMinFlingVelocity;
    }

    public C0558t4 getNativeOverScroller() {
        return this.mCOUILocateOverScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public RecyclerView.OnFlingListener getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getScrollState() {
        return this.mScrollState;
    }

    public int getSnapNestedScrollOffset() {
        return computeVerticalScrollOffset();
    }

    public ViewFlinger getViewFlinger() {
        return this.mViewFlinger;
    }

    public void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public boolean isEnableFlingSpeedIncrease() {
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            return c0632vm.e;
        }
        return false;
    }

    public boolean isSnapNestedScrollIdle() {
        return getScrollState() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        cancelScroll();
        P4 p4 = this.mCOUIScrollBar;
        if (p4 != null) {
            p4.b();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            c0632vm.i = true;
        }
        P4 p4 = this.mCOUIScrollBar;
        if (p4 != null) {
            p4.a = null;
            this.mCOUIScrollBar = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean zOnInterceptTouchEventInternal = onInterceptTouchEventInternal(motionEvent);
        if (zOnInterceptTouchEventInternal) {
            this.mCOUIRecyclerDividerManager.onInterceptTouchEvent(motionEvent);
        }
        return zOnInterceptTouchEventInternal;
    }

    @Override // android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (getScrollY() == i2 && getScrollX() == i) {
            return;
        }
        if (COUI_DEBUG) {
            Log.d(TAG, "onOverScrolled: scrollX: " + i + " scrollY: " + i2);
        }
        if (this.mScrollType == 3) {
            float f = this.mScreenWidth * 0.3731f;
            i = (int) (((int) (((double) (i * f)) / Math.sqrt((f * f) + (i * i)))) * this.mFlingRatio);
            float f2 = this.mScreenHeight * 0.3731f;
            i2 = (int) (((int) (((double) (i2 * f2)) / Math.sqrt((f2 * f2) + (i2 * i2)))) * this.mFlingRatio);
        }
        onScrollChanged(i, i2, getScrollX(), getScrollY());
        AbstractC0594uc.F(this, i);
        AbstractC0594uc.G(this, i2);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        if (this.mOverScroller instanceof C0196g4) {
            if (this.mGradualStopHelper != null) {
                final int i5 = 0;
                post(new Runnable(this) { // from class: com.oplus.systemui.plugins.r8.J4
                    public final /* synthetic */ COUIRecyclerView c;

                    {
                        this.c = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i6 = i5;
                        COUIRecyclerView cOUIRecyclerView = this.c;
                        switch (i6) {
                            case 0:
                                cOUIRecyclerView.lambda$onSizeChanged$0();
                                break;
                            default:
                                cOUIRecyclerView.lambda$onSizeChanged$1();
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        if (this.mLocateHelper != null) {
            final int i6 = 1;
            post(new Runnable(this) { // from class: com.oplus.systemui.plugins.r8.J4
                public final /* synthetic */ COUIRecyclerView c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    int i7 = i6;
                    COUIRecyclerView cOUIRecyclerView = this.c;
                    switch (i7) {
                        case 0:
                            cOUIRecyclerView.lambda$onSizeChanged$0();
                            break;
                        default:
                            cOUIRecyclerView.lambda$onSizeChanged$1();
                            break;
                    }
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0178  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v7 */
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
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC0252i4 interfaceC0252i4;
        C0632vm c0632vm;
        COUIRecyclerView cOUIRecyclerView;
        boolean z;
        boolean z2;
        P4 p4 = this.mCOUIScrollBar;
        if (p4 != null && p4.c(motionEvent)) {
            return true;
        }
        boolean z3 = false;
        if (!this.mLayoutSuppressed && !this.mIgnoreMotionEventTillDown) {
            if (dispatchToOnItemTouchListeners(motionEvent)) {
                cancelScroll();
                return true;
            }
            RecyclerView.LayoutManager layoutManager = this.mLayout;
            if (layoutManager != null) {
                int iCanScrollHorizontally = layoutManager.canScrollHorizontally();
                boolean zCanScrollVertically = this.mLayout.canScrollVertically();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int iMin = Math.min(Math.max(0, motionEvent.getActionIndex()), motionEvent.getPointerCount() - 1);
                if (actionMasked == 0) {
                    int[] iArr = this.mNestedOffsets;
                    iArr[1] = 0;
                    iArr[0] = 0;
                }
                int[] iArr2 = this.mNestedOffsets;
                motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
                if (this.mOverScrollEnable) {
                    this.mVelocityTracker.addMovement(motionEventObtain);
                }
                float f = 0.0f;
                if (actionMasked == 0) {
                    COUIRecyclerView cOUIRecyclerView2 = this;
                    cOUIRecyclerView2.mScrollPointerId = motionEvent.getPointerId(0);
                    int x = (int) (motionEvent.getX() + 0.5f);
                    cOUIRecyclerView2.mLastTouchX = x;
                    cOUIRecyclerView2.mInitialTouchX = x;
                    int y = (int) (motionEvent.getY() + 0.5f);
                    cOUIRecyclerView2.mLastTouchY = y;
                    cOUIRecyclerView2.mInitialTouchY = y;
                    if (cOUIRecyclerView2.mOverScrollEnable && (((interfaceC0252i4 = cOUIRecyclerView2.mOverScroller) != null && !interfaceC0252i4.g()) || ((c0632vm = cOUIRecyclerView2.mSpringOverScroller) != null && !c0632vm.g()))) {
                        InterfaceC0252i4 interfaceC0252i5 = cOUIRecyclerView2.mOverScroller;
                        cOUIRecyclerView2.mAbortVelocityX = (interfaceC0252i5 == null || interfaceC0252i5.a() == 0.0f) ? 0.0f : cOUIRecyclerView2.mFlingVelocityX;
                        InterfaceC0252i4 interfaceC0252i6 = cOUIRecyclerView2.mOverScroller;
                        if (interfaceC0252i6 != null && interfaceC0252i6.f() != 0.0f) {
                            f = cOUIRecyclerView2.mFlingVelocityY;
                        }
                        cOUIRecyclerView2.mAbortVelocityY = f;
                        InterfaceC0252i4 interfaceC0252i7 = cOUIRecyclerView2.mOverScroller;
                        if (interfaceC0252i7 != null) {
                            interfaceC0252i7.abortAnimation();
                        }
                        C0632vm c0632vm2 = cOUIRecyclerView2.mSpringOverScroller;
                        if (c0632vm2 != null) {
                            c0632vm2.abortAnimation();
                        }
                    }
                    if (zCanScrollVertically) {
                        iCanScrollHorizontally = (iCanScrollHorizontally == true ? 1 : 0) | 2;
                    }
                    cOUIRecyclerView2.startNestedScroll(iCanScrollHorizontally, 0);
                    cOUIRecyclerView = cOUIRecyclerView2;
                } else if (actionMasked == 1) {
                    COUIRecyclerView cOUIRecyclerView3 = this;
                    if (cOUIRecyclerView3.mOverScrollEnable) {
                        z = false;
                    } else {
                        cOUIRecyclerView3.mVelocityTracker.addMovement(motionEventObtain);
                        z = true;
                    }
                    cOUIRecyclerView3.mVelocityTracker.computeCurrentVelocity(1000, cOUIRecyclerView3.mMaxFlingVelocity);
                    float f2 = iCanScrollHorizontally != 0 ? -cOUIRecyclerView3.mVelocityTracker.getXVelocity(cOUIRecyclerView3.mScrollPointerId) : 0.0f;
                    float f3 = zCanScrollVertically ? -cOUIRecyclerView3.mVelocityTracker.getYVelocity(cOUIRecyclerView3.mScrollPointerId) : 0.0f;
                    boolean zIsOverScrolling = cOUIRecyclerView3.isOverScrolling();
                    boolean z4 = cOUIRecyclerView3.mItemClickableWhileSlowScrolling && cOUIRecyclerView3.mIsTouchDownWhileSlowScrolling;
                    boolean z5 = cOUIRecyclerView3.mItemClickableWhileOverScrolling && cOUIRecyclerView3.mIsTouchDownWhileOverScrolling && zIsOverScrolling;
                    if (z4 || z5) {
                        cOUIRecyclerView3.findViewToDispatchClickEvent(motionEvent);
                    }
                    if (zIsOverScrolling) {
                        if (cOUIRecyclerView3.mOverScroller != null && Math.abs(f2) > 6000.0f) {
                            cOUIRecyclerView3.mOverScroller.e(f2);
                            if (cOUIRecyclerView3.getScrollX() * f2 < 0.0f) {
                                z3 = true;
                            }
                        }
                        if (cOUIRecyclerView3.mOverScroller != null && Math.abs(f3) > 6000.0f) {
                            cOUIRecyclerView3.mOverScroller.j(f3);
                            if (cOUIRecyclerView3.getScrollY() * f3 < 0.0f) {
                                z3 = true;
                            }
                        }
                        if (z3) {
                            cOUIRecyclerView3.performOverScrollingReverseFling(f2, f3);
                        } else {
                            cOUIRecyclerView3.performSpringBack();
                        }
                        cOUIRecyclerView3.postInvalidateOnAnimation();
                    } else if (((f2 == 0.0f && f3 == 0.0f) || !cOUIRecyclerView3.fling((int) f2, (int) f3)) && !cOUIRecyclerView3.mViewFlinger.springBackToCenter()) {
                        cOUIRecyclerView3.setScrollState(0);
                    }
                    cOUIRecyclerView3.resetScroll();
                    z3 = z;
                    cOUIRecyclerView = cOUIRecyclerView3;
                } else if (actionMasked != 2) {
                    if (actionMasked == 3) {
                        C0632vm c0632vm3 = this.mSpringOverScroller;
                        if (c0632vm3 != null) {
                            c0632vm3.i = true;
                        }
                        cancelScrollWithAction();
                    } else if (actionMasked == 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iMin);
                        int x2 = (int) (motionEvent.getX(iMin) + 0.5f);
                        this.mLastTouchX = x2;
                        this.mInitialTouchX = x2;
                        int y2 = (int) (motionEvent.getY(iMin) + 0.5f);
                        this.mLastTouchY = y2;
                        this.mInitialTouchY = y2;
                    } else if (actionMasked == 6) {
                        onPointerUp(motionEvent);
                    }
                    cOUIRecyclerView = this;
                } else {
                    InterfaceC0252i4 interfaceC0252i8 = this.mOverScroller;
                    if ((interfaceC0252i8 instanceof C0632vm) && this.mEnableOptimizedScroll) {
                        C0632vm c0632vm4 = (C0632vm) interfaceC0252i8;
                        c0632vm4.getClass();
                        if (C0632vm.m) {
                            Log.d("SpringOverScroller", "removeChoreographerCallback: remove Callback");
                        }
                        Choreographer choreographer = Choreographer.getInstance();
                        A0 a0 = c0632vm4.k;
                        choreographer.removeFrameCallback(a0);
                        if (C0632vm.m) {
                            Log.d("SpringOverScroller", "postChoreographerCallback: post Callback");
                        }
                        Choreographer.getInstance().postFrameCallback(a0);
                        c0632vm4.i = false;
                        c0632vm4.a.z = false;
                        c0632vm4.b.z = false;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                    if (iFindPointerIndex < 0) {
                        Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                        motionEventObtain.recycle();
                        return false;
                    }
                    int x3 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                    int y3 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                    int i = this.mLastTouchX - x3;
                    int i2 = this.mLastTouchY - y3;
                    int[] iArr3 = this.mReusableIntPair;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    COUIRecyclerView cOUIRecyclerView4 = this;
                    if (dispatchNestedPreScroll(i, i2, iArr3, this.mScrollOffset, 0)) {
                        int[] iArr4 = cOUIRecyclerView4.mReusableIntPair;
                        i -= iArr4[0];
                        i2 -= iArr4[1];
                        int[] iArr5 = cOUIRecyclerView4.mScrollOffset;
                        motionEventObtain.offsetLocation(iArr5[0], iArr5[1]);
                        int[] iArr6 = cOUIRecyclerView4.mNestedOffsets;
                        int i3 = iArr6[0];
                        int[] iArr7 = cOUIRecyclerView4.mScrollOffset;
                        iArr6[0] = i3 + iArr7[0];
                        iArr6[1] = iArr6[1] + iArr7[1];
                        cOUIRecyclerView4.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    if (cOUIRecyclerView4.mScrollState != 1) {
                        if (iCanScrollHorizontally != 0) {
                            int iAbs = Math.abs(i);
                            int i4 = cOUIRecyclerView4.mTouchSlop;
                            if (iAbs > i4) {
                                i = i > 0 ? i - i4 : i + i4;
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z2 = false;
                        }
                        if (zCanScrollVertically) {
                            int iAbs2 = Math.abs(i2);
                            int i5 = cOUIRecyclerView4.mTouchSlop;
                            if (iAbs2 > i5) {
                                i2 = i2 > 0 ? i2 - i5 : i2 + i5;
                                z2 = true;
                            }
                        }
                        if (z2) {
                            cOUIRecyclerView4.setScrollState(1);
                        }
                    }
                    int i6 = cOUIRecyclerView4.mScrollState;
                    cOUIRecyclerView = cOUIRecyclerView4;
                    if (i6 == 1) {
                        int[] iArr8 = cOUIRecyclerView4.mScrollOffset;
                        cOUIRecyclerView4.mLastTouchX = x3 - iArr8[0];
                        cOUIRecyclerView4.mLastTouchY = y3 - iArr8[1];
                        if (cOUIRecyclerView4.mOverScrollEnable) {
                            cOUIRecyclerView4.mScrollType = 0;
                        }
                        if (cOUIRecyclerView4.scrollByInternal(iCanScrollHorizontally != 0 ? i : 0, zCanScrollVertically ? i2 : 0, motionEventObtain) || (cOUIRecyclerView4.isOverScrollingInScrollableDirection() && cOUIRecyclerView4.disallowInterceptWhenIsOverScrolling())) {
                            cOUIRecyclerView4.getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        GapWorker gapWorker = cOUIRecyclerView4.mGapWorker;
                        cOUIRecyclerView = cOUIRecyclerView4;
                        cOUIRecyclerView = cOUIRecyclerView4;
                        if (gapWorker != null && (i != 0 || i2 != 0)) {
                            gapWorker.postFromTraversal(cOUIRecyclerView4, i, i2);
                            cOUIRecyclerView = cOUIRecyclerView4;
                        }
                    }
                }
                if (!z3 && !cOUIRecyclerView.mOverScrollEnable) {
                    cOUIRecyclerView.mVelocityTracker.addMovement(motionEventObtain);
                }
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            cancelScroll();
            C0632vm c0632vm = this.mSpringOverScroller;
            if (c0632vm != null) {
                c0632vm.abortAnimation();
            }
        }
        P4 p4 = this.mCOUIScrollBar;
        if (p4 == null || i != 0) {
            return;
        }
        View view2 = p4.a;
        WeakHashMap weakHashMap = Yp.a;
        if (view2.isAttachedToWindow()) {
            p4.b();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        P4 p4 = this.mCOUIScrollBar;
        if (p4 == null || i != 0) {
            return;
        }
        p4.b();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        int i9 = i + i3;
        int i10 = i2 + i4;
        if ((i3 < 0 && i9 > 0) || (i3 > 0 && i9 < 0)) {
            i9 = 0;
        }
        if ((i4 < 0 && i10 > 0) || (i4 > 0 && i10 < 0)) {
            i10 = 0;
        }
        onOverScrolled(i9, i10, false, false);
        return false;
    }

    public void refresh() {
        TypedArray typedArrayObtainStyledAttributes = null;
        String resourceTypeName = this.mStyle == 0 ? null : getResources().getResourceTypeName(this.mStyle);
        if (!TextUtils.isEmpty(resourceTypeName) && "style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, Wi.a, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(2);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == 512) {
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                P4 p4 = this.mCOUIScrollBar;
                p4.d = drawable;
                p4.d(0);
            } else {
                P4 p5 = this.mCOUIScrollBar;
                Drawable drawable2 = p5.d;
                if (drawable2 instanceof StateListDrawable) {
                    StateListDrawable stateListDrawable = (StateListDrawable) drawable2;
                    if (stateListDrawable.getStateCount() >= 1) {
                        int iA = T7.a(p5.a.getContext(), R.color.coui_scrollbar_color);
                        Drawable stateDrawable = stateListDrawable.getStateDrawable(0);
                        if (stateDrawable instanceof InsetDrawable) {
                            Drawable drawable3 = ((InsetDrawable) stateDrawable).getDrawable();
                            if (drawable3 instanceof GradientDrawable) {
                                ((GradientDrawable) drawable3).setColor(iA);
                            }
                        }
                        int iA2 = T7.a(p5.a.getContext(), R.color.coui_scrollbar_color);
                        Drawable stateDrawable2 = stateListDrawable.getStateDrawable(1);
                        if (stateDrawable2 instanceof InsetDrawable) {
                            Drawable drawable4 = ((InsetDrawable) stateDrawable2).getDrawable();
                            if (drawable4 instanceof GradientDrawable) {
                                ((GradientDrawable) drawable4).setColor(iA2);
                            }
                        }
                    }
                }
            }
        }
        invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void removeOnItemTouchListener(RecyclerView.OnItemTouchListener onItemTouchListener) {
        this.mOnItemTouchListeners.remove(onItemTouchListener);
        if (this.mInterceptingOnItemTouchListener == onItemTouchListener) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.mOnItemTouchListeners.size();
        for (int i = 0; i < size; i++) {
            this.mOnItemTouchListeners.get(i).onRequestDisallowInterceptTouchEvent(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void scrollBy(int i, int i2) {
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        boolean zCanScrollHorizontally = layoutManager.canScrollHorizontally();
        boolean zCanScrollVertically = this.mLayout.canScrollVertically();
        if (zCanScrollHorizontally || zCanScrollVertically) {
            if (!zCanScrollHorizontally) {
                i = 0;
            }
            if (!zCanScrollVertically) {
                i2 = 0;
            }
            scrollByInternal(i, i2, null);
        }
    }

    public boolean scrollByInternal(int i, int i2, MotionEvent motionEvent) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        consumePendingUpdateOperations();
        if (this.mAdapter == null || (i == 0 && i2 == 0)) {
            i3 = 0;
            i4 = 0;
            i5 = 0;
            i6 = 0;
        } else {
            if (!this.mOverScrollEnable || ((getScrollY() >= 0 || i2 <= 0) && ((getScrollY() <= 0 || i2 >= 0) && ((getScrollX() >= 0 || i <= 0) && (getScrollX() <= 0 || i >= 0))))) {
                int[] iArr = this.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                scrollStep(i, i2, iArr);
                int[] iArr2 = this.mReusableIntPair;
                i7 = iArr2[0];
                i8 = iArr2[1];
                i5 = i - i7;
                i6 = i2 - i8;
            } else {
                i8 = 0;
                i7 = 0;
                i5 = 0;
                i6 = 0;
            }
            if (COUI_DEBUG) {
                StringBuilder sbN = com.heytap.log.a.n("scrollByInternal: y: ", i2, i8, " consumedY: ", " unconsumedY: ");
                sbN.append(i6);
                Log.d(TAG, sbN.toString());
            }
            int i9 = i7;
            i4 = i8;
            i3 = i9;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i3, i4, i5, i6, this.mScrollOffset, 0, iArr3);
        int i10 = i3;
        int i11 = i4;
        int[] iArr4 = this.mReusableIntPair;
        int i12 = i5 - iArr4[0];
        int i13 = i6 - iArr4[1];
        int i14 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i15 = iArr5[0];
        this.mLastTouchX = i14 - i15;
        int i16 = this.mLastTouchY;
        int i17 = iArr5[1];
        this.mLastTouchY = i16 - i17;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i15, i17);
        }
        int[] iArr6 = this.mNestedOffsets;
        int i18 = iArr6[0];
        int[] iArr7 = this.mScrollOffset;
        iArr6[0] = i18 + iArr7[0];
        iArr6[1] = iArr6[1] + iArr7[1];
        if (getOverScrollMode() != 2 && motionEvent != null && this.mOverScrollEnable && (AbstractC0594uc.p(motionEvent, 4098) || AbstractC0594uc.p(motionEvent, 8194))) {
            if (i13 != 0 || i12 != 0) {
                this.mScrollType = 2;
            }
            if (Math.abs(i13) == 0 && Math.abs(i11) < 2 && Math.abs(i2) < 2 && Math.abs(getScrollY()) > 2) {
                this.mScrollType = 2;
            }
            if (i13 == 0 && i11 == 0 && Math.abs(i2) > 2) {
                this.mScrollType = 2;
            }
            if (Math.abs(i12) == 0 && Math.abs(i10) < 2 && Math.abs(i) < 2 && Math.abs(getScrollX()) > 2) {
                this.mScrollType = 2;
            }
            if (i12 == 0 && i10 == 0 && Math.abs(i) > 2) {
                this.mScrollType = 2;
            }
            if (this.mFixScrollTypeForOverScrolling && (getScrollX() != 0 || getScrollY() != 0)) {
                this.mScrollType = 2;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int iF = (int) (fr.f(i13, scrollY, this.mOverscrollDistance) * this.mFlingRatio);
            int iF2 = (int) (fr.f(i12, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            if ((scrollY < 0 && i2 > 0) || (scrollY > 0 && i2 < 0)) {
                iF = (int) (fr.f(i2, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if ((scrollX < 0 && i > 0) || (scrollX > 0 && i < 0)) {
                iF2 = (int) (fr.f(i, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if (iF != 0 || iF2 != 0) {
                int i19 = this.mOverscrollDistance;
                overScrollBy(iF2, iF, scrollX, scrollY, 0, 0, i19, i19, true);
            }
        }
        if (i10 != 0 || i11 != 0) {
            dispatchOnScrolled(i10, i11);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i10 == 0 && i11 == 0) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i) {
        cancelScroll();
        super.scrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        super.setAdapter(adapter);
        if (adapter instanceof COUIGradualStopAdapter) {
            C0140e4 c0140e4 = new C0140e4();
            c0140e4.d = null;
            c0140e4.e = -1;
            this.mGradualStopHelper = c0140e4;
            c0140e4.a = this;
            c0140e4.b = getContext();
            Context context = getContext();
            C0140e4 c0140e5 = this.mGradualStopHelper;
            C0196g4 c0196g4 = new C0196g4(context);
            c0196g4.o = c0140e5;
            c0196g4.a = new C0168f4(c0140e5);
            c0196g4.b = new C0168f4(c0140e5);
            this.mSpringOverScroller = c0196g4;
            setIsUseNativeOverScroll(this.mIsUseNativeOverScroll);
        }
    }

    public void setAvoidAccidentalTouch(boolean z) {
        this.mAvoidAccidentalTouch = z;
    }

    public void setCustomTouchSlop(int i) {
        Log.w(TAG, "setTouchSlop: set touchSlop from " + this.mTouchSlop + " to " + i);
        this.mTouchSlop = i;
    }

    public void setDispatchEventWhileOverScrolling(boolean z) {
        this.mEnableDispatchEventWhileOverScrolling = z;
    }

    public void setDispatchEventWhileScrolling(boolean z) {
        this.mEnableDispatchEventWhileScrolling = z;
    }

    public void setDispatchEventWhileScrollingThreshold(int i) {
        this.mDispatchEventVelocityThreshold = i;
    }

    public void setEnableFlingSpeedIncrease(boolean z) {
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm == null || c0632vm.e == z) {
            return;
        }
        c0632vm.e = z;
        c0632vm.g = 0L;
        c0632vm.f = 0;
        c0632vm.h = 1.0f;
    }

    public void setEnablePointerDownAction(boolean z) {
        this.mEnablePointerDown = z;
    }

    public void setEnableVibrator(boolean z) {
        this.mEnableVibrator = z;
    }

    public void setEventFilterTangent(float f) {
        this.mEventFilterAngle = f;
    }

    public void setFastFlingThreshold(float f) {
        this.mFastFlingVelocity = Math.max(f, 0.0f);
    }

    public void setFlingRatio(float f) {
        this.mFlingRatio = f;
    }

    public void setHorizontalFlingDurationRatio(float f) {
        C0558t4 c0558t4 = this.mCOUILocateOverScroller;
        c0558t4.a.i = f;
        c0558t4.b.i = f;
    }

    public void setHorizontalFlingFriction(float f) {
        C0558t4 c0558t4 = this.mCOUILocateOverScroller;
        if (c0558t4 != null) {
            c0558t4.a.o = f;
            c0558t4.b.o = f;
        }
    }

    public void setHorizontalFlingVelocityRatio(float f) {
        C0558t4 c0558t4 = this.mCOUILocateOverScroller;
        c0558t4.a.j = f;
        c0558t4.b.j = f;
    }

    public void setHorizontalItemAlign(int i) {
        if (needLocate()) {
            setIsUseNativeOverScroll(true);
            C0113d4 c0113d4 = this.mLocateHelper;
            c0113d4.b = i;
            c0113d4.a.addOnScrollListener(c0113d4.f);
        }
    }

    public void setIsUseNativeOverScroll(boolean z) {
        this.mIsUseNativeOverScroll = z;
        if (z) {
            this.mOverScroller = this.mCOUILocateOverScroller;
        } else {
            this.mOverScroller = this.mSpringOverScroller;
        }
    }

    public void setIsUseOptimizedScroll(boolean z) {
        this.mEnableOptimizedScroll = z;
    }

    public void setItemClickableWhileOverScrolling(boolean z) {
        this.mItemClickableWhileOverScrolling = z;
    }

    public void setItemClickableWhileSlowScrolling(boolean z) {
        this.mItemClickableWhileSlowScrolling = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        super.setLayoutManager(layoutManager);
        if (layoutManager == null || this.mSpringOverScroller == null) {
            return;
        }
        if (layoutManager.canScrollHorizontally()) {
            C0632vm c0632vm = this.mSpringOverScroller;
            c0632vm.a.r = HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE;
            c0632vm.b.r = HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE;
        } else {
            C0632vm c0632vm2 = this.mSpringOverScroller;
            float f = this.mVerticalSpringOverTension;
            c0632vm2.a.r = f;
            c0632vm2.b.r = f;
        }
    }

    public void setNativeOverScroller(C0558t4 c0558t4) {
        this.mCOUILocateOverScroller = c0558t4;
        if (this.mIsUseNativeOverScroll) {
            this.mOverScroller = c0558t4;
        }
    }

    public void setNewCOUIScrollDelegate(P4 p4) {
        if (p4 == null) {
            throw new IllegalArgumentException("setNewCOUIScrollDelegate must NOT be NULL.");
        }
        this.mCOUIScrollBar = p4;
        p4.b();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnFlingListener(RecyclerView.OnFlingListener onFlingListener) {
        this.mOnFlingListener = onFlingListener;
    }

    public void setOverScrollEnable(boolean z) {
        this.mOverScrollEnable = z;
    }

    public void setOverScrollingFixed(boolean z) {
        this.mFixScrollTypeForOverScrolling = z;
    }

    public void setPressHideDivider(boolean z) {
        this.mCOUIRecyclerDividerManager.setEnablePressHideDivider(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i) {
        if (i == this.mScrollState) {
            return;
        }
        this.mScrollState = i;
        if (i != 2) {
            stopScrollersInternal();
        }
        super.setScrollState(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.mTouchSlop = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w(TAG, "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
    }

    public void setSlowScrollThreshold(int i) {
        Log.d(TAG, "Slow scroll threshold set to " + i);
        this.mSlowScrollThreshold = i;
    }

    public void setSpringBackFriction(float f) {
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            c0632vm.getClass();
            synchronized (C0632vm.class) {
                C0632vm.l = f;
            }
        }
    }

    public void setSpringBackTension(float f) {
        this.mVerticalSpringOverTension = f;
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            c0632vm.a.r = f;
            c0632vm.b.r = f;
        }
    }

    public void setSpringOverScrollerDebug(boolean z) {
        C0632vm c0632vm = this.mSpringOverScroller;
        if (c0632vm != null) {
            c0632vm.getClass();
            C0632vm.m = z;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2) {
        smoothScrollBy(i, i2, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i) {
        cancelScroll();
        super.smoothScrollToPosition(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void stopScroll() {
        super.stopScroll();
        setScrollState(0);
        stopScrollersInternal();
    }

    @Override // com.oplus.systemui.plugins.r8.N4
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // com.oplus.systemui.plugins.r8.N4
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // com.oplus.systemui.plugins.r8.N4
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // com.oplus.systemui.plugins.r8.N4
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator) {
        smoothScrollBy(i, i2, interpolator, Integer.MIN_VALUE);
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.SCROLLBARS_NONE = 0;
        this.SCROLLBARS_VERTICAL = 512;
        this.mFixScrollTypeForOverScrolling = true;
        this.mOverScrollEnable = true;
        this.SCROLLING = 0;
        this.FLING = 1;
        this.OVER_SCROLLING = 2;
        this.OVER_FLING = 3;
        this.mIsOverScrollingReverseFling = false;
        this.mScreenHeight = 0;
        this.mScreenWidth = 0;
        this.mItemClickableWhileSlowScrolling = true;
        this.mItemClickableWhileOverScrolling = true;
        this.mFastFlingVelocity = 1000.0f;
        this.mAvoidAccidentalTouch = true;
        this.mDebugPaint = new Paint();
        this.mEnableFlingSpeedIncrease = true;
        this.mEnableOptimizedScroll = true;
        this.mSmoothScrollFlag = false;
        this.mEnableDispatchEventWhileScrolling = false;
        this.mEnableDispatchEventWhileOverScrolling = false;
        this.mDispatchEventVelocityThreshold = 2500;
        this.mEventFilterAngle = DEFAULT_INTERACTING_NESTED_SCROLL_ANGLE;
        this.mScrollbars = 0;
        this.mSlowScrollThreshold = 2500;
        this.mScrollState = 0;
        this.mScrollPointerId = -1;
        this.mScrollOffset = new int[2];
        this.mNestedOffsets = new int[2];
        this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
        this.mEnablePointerDown = true;
        this.mFlingRatio = 1.0f;
        this.mEnableVibrator = true;
        initAttr(context, attributeSet, i);
        initViewFlinger();
        initOnItemTouchListeners();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setSlowScrollThreshold(2500);
        initProperty(context);
        if (COUI_DEBUG) {
            Log.d(TAG, "COUIRecyclerView: overscroll_mode: " + getOverScrollMode() + " mOverScrollEnable: " + this.mOverScrollEnable);
        }
        initOverScroller(context);
        C0113d4 c0113d4 = new C0113d4();
        c0113d4.b = 0;
        c0113d4.f = new C0085c4(c0113d4);
        this.mLocateHelper = c0113d4;
        c0113d4.a = this;
        c0113d4.e = getContext();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        this.mCOUIRecyclerDividerManager = new COUIRecyclerDividerManager(this, this.mTouchSlop);
        if (this.mScrollbars == 512) {
            createCOUIScrollDelegate(context);
            int i2 = this.mScrollbarsSize;
            if (i2 != 0) {
                P4 p4 = this.mCOUIScrollBar;
                Rect rect = p4.c;
                rect.left = rect.right - i2;
                p4.d(0);
            }
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                P4 p5 = this.mCOUIScrollBar;
                p5.d = drawable;
                p5.d(0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3) {
        smoothScrollBy(i, i2, interpolator, i3, false);
    }

    /* JADX INFO: loaded from: classes2.dex */
    public static class COUIRecyclerViewItemDecoration extends COUIDividerItemDecoration {
        private final int[] mChildLocation;
        private final int[] mItemLocation;

        public COUIRecyclerViewItemDecoration(Context context) {
            super(context);
            this.mItemLocation = new int[2];
            this.mChildLocation = new int[2];
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public int getDividerInsetEnd(RecyclerView recyclerView, int i) {
            View childAt = recyclerView.getChildAt(i);
            return childAt != null ? getDividerInsetEnd(recyclerView.getChildViewHolder(childAt)) : super.getDividerInsetEnd(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public int getDividerInsetStart(RecyclerView recyclerView, int i) {
            View childAt = recyclerView.getChildAt(i);
            return childAt != null ? getDividerInsetStart(recyclerView.getChildViewHolder(childAt)) : super.getDividerInsetStart(recyclerView, i);
        }

        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public boolean shouldDrawDivider(RecyclerView recyclerView, int i) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt == null) {
                return true;
            }
            if ((recyclerView instanceof COUIRecyclerView) && !((COUIRecyclerView) recyclerView).isDrawDivider(childAt, i)) {
                return false;
            }
            Object childViewHolder = recyclerView.getChildViewHolder(childAt);
            if (childViewHolder instanceof ICOUIDividerDecorationInterface) {
                return ((ICOUIDividerDecorationInterface) childViewHolder).drawDivider();
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public int getDividerInsetEnd(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof ICOUIDividerDecorationInterface) {
                View view = viewHolder.itemView;
                boolean z = view.getLayoutDirection() == 1;
                ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (ICOUIDividerDecorationInterface) viewHolder;
                View dividerEndAlignView = iCOUIDividerDecorationInterface.getDividerEndAlignView();
                if (dividerEndAlignView != null) {
                    view.getLocationInWindow(this.mItemLocation);
                    dividerEndAlignView.getLocationInWindow(this.mChildLocation);
                    if (z) {
                        return (dividerEndAlignView.getPaddingEnd() + this.mChildLocation[0]) - this.mItemLocation[0];
                    }
                    return (view.getWidth() + this.mItemLocation[0]) - ((dividerEndAlignView.getWidth() + this.mChildLocation[0]) - dividerEndAlignView.getPaddingEnd());
                }
                return iCOUIDividerDecorationInterface.getDividerEndInset();
            }
            return super.getDividerInsetEnd(viewHolder);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // androidx.recyclerview.widget.COUIRecyclerView.COUIDividerItemDecoration
        public int getDividerInsetStart(RecyclerView.ViewHolder viewHolder) {
            if (viewHolder instanceof ICOUIDividerDecorationInterface) {
                View view = viewHolder.itemView;
                boolean z = view.getLayoutDirection() == 1;
                ICOUIDividerDecorationInterface iCOUIDividerDecorationInterface = (ICOUIDividerDecorationInterface) viewHolder;
                View dividerStartAlignView = iCOUIDividerDecorationInterface.getDividerStartAlignView();
                if (dividerStartAlignView != null) {
                    view.getLocationInWindow(this.mItemLocation);
                    dividerStartAlignView.getLocationInWindow(this.mChildLocation);
                    if (z) {
                        return (view.getWidth() + this.mItemLocation[0]) - ((dividerStartAlignView.getWidth() + this.mChildLocation[0]) - dividerStartAlignView.getPaddingStart());
                    }
                    return (dividerStartAlignView.getPaddingStart() + this.mChildLocation[0]) - this.mItemLocation[0];
                }
                return iCOUIDividerDecorationInterface.getDividerStartInset();
            }
            return super.getDividerInsetStart(viewHolder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        if (isOverScrolling()) {
            cancelScroll();
        }
        this.mSmoothScrollFlag = true;
        RecyclerView.LayoutManager layoutManager = this.mLayout;
        if (layoutManager == null) {
            Log.e(TAG, "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.mLayoutSuppressed) {
            return;
        }
        if (!layoutManager.canScrollHorizontally()) {
            i = 0;
        }
        if (!this.mLayout.canScrollVertically()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        this.mScrollType = 0;
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            startNestedScroll(i4, 1);
        }
        this.mViewFlinger.smoothScrollBy(i, i2, i3, interpolator);
    }
}
