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
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import com.heytap.mcssdk.constant.MessageConstant;
import com.support.recyclerview.R$styleable;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import java.util.ArrayList;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes.dex */
public class COUIRecyclerView extends RecyclerView implements e5.a, d4.a {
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
    private d5.f mCOUILocateOverScroller;
    private g mCOUIRecyclerDividerManager;
    private e5.c mCOUIScrollBar;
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
    private d5.b mGradualStopHelper;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private e1 mInterceptingOnItemTouchListener;
    private boolean mIsOverScrollingReverseFling;
    private boolean mIsTouchDownWhileOverScrolling;
    private boolean mIsTouchDownWhileSlowScrolling;
    private boolean mIsUseNativeOverScroll;
    private boolean mItemClickableWhileOverScrolling;
    private boolean mItemClickableWhileSlowScrolling;
    private int mLastTouchX;
    private int mLastTouchY;
    private d5.a mLocateHelper;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mNestedOffsets;
    private d1 mOnFlingListener;
    private ArrayList<e1> mOnItemTouchListeners;
    boolean mOverScrollEnable;
    private d5.c mOverScroller;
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
    private d5.k mSpringOverScroller;
    private int mStyle;
    private int mTouchSlop;
    private long mTouchTime;
    private VelocityTracker mVelocityTracker;
    private float mVerticalSpringOverTension;
    private h mViewFlinger;

    static {
        COUI_DEBUG = w4.a.f10032b || Log.isLoggable(TAG, 3);
        OVER_SCROLL_TOUCH_DURATION_THRESHOLD = ViewConfiguration.getLongPressTimeout();
    }

    public COUIRecyclerView(Context context) {
        this(context, null);
    }

    public static boolean access$1300(COUIRecyclerView cOUIRecyclerView, View view, int i7) {
        g gVar = cOUIRecyclerView.mCOUIRecyclerDividerManager;
        if (gVar.f1924a) {
            gVar.f1925b.getChildAt(i7 + 1);
        }
        return true;
    }

    public static void access$300(COUIRecyclerView cOUIRecyclerView) {
        if (cOUIRecyclerView.mEnableVibrator) {
            cOUIRecyclerView.performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
        }
    }

    private float getVelocityAlongScrollableDirection() {
        d5.c cVar;
        d5.c cVar2;
        a1 layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0.0f;
        }
        if (layoutManager.d() && (cVar2 = this.mOverScroller) != null) {
            return cVar2.b();
        }
        if (!layoutManager.e() || (cVar = this.mOverScroller) == null) {
            return 0.0f;
        }
        return cVar.g();
    }

    public static void l(COUIRecyclerView cOUIRecyclerView) {
        d5.a aVar = cOUIRecyclerView.mLocateHelper;
        if (aVar.f5418b != 0) {
            aVar.d();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnItemTouchListener(e1 e1Var) {
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
        this.mOnItemTouchListeners.add(e1Var);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar == null) {
            return super.awakenScrollBars();
        }
        cVar.a(2000L);
        return false;
    }

    public void cancelHorizontalItemAlign() {
        d5.a aVar = this.mLocateHelper;
        aVar.f5418b = 0;
        aVar.f5417a.removeOnScrollListener(aVar.f5421f);
    }

    @Override // android.view.View
    public void computeScroll() {
        d5.k kVar;
        if (this.mIsOverScrollingReverseFling) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (scrollX == 0 && scrollY == 0) {
                overScrollBy(-scrollX, -scrollY, scrollX, scrollY, 0, 0, 0, 0, false);
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
                this.mIsOverScrollingReverseFling = false;
                d5.k kVar2 = this.mSpringOverScroller;
                int iB = kVar2 != null ? (int) kVar2.b() : 0;
                d5.k kVar3 = this.mSpringOverScroller;
                int iG = kVar3 != null ? (int) kVar3.g() : 0;
                d5.k kVar4 = this.mSpringOverScroller;
                if (kVar4 != null) {
                    kVar4.abortAnimation();
                }
                setScrollState(0);
                fling(iB, iG);
                return;
            }
        }
        if (this.mOverScrollEnable) {
            int i7 = this.mScrollType;
            if ((i7 == 2 || i7 == 3) && (kVar = this.mSpringOverScroller) != null && kVar.computeScrollOffset()) {
                int scrollX2 = getScrollX();
                int scrollY2 = getScrollY();
                int iC = kVar.c();
                int iJ = kVar.j();
                if (scrollX2 != iC || scrollY2 != iJ) {
                    int i10 = this.mOverflingDistance;
                    overScrollBy(iC - scrollX2, iJ - scrollY2, scrollX2, scrollY2, 0, 0, i10, i10, false);
                    onScrollChanged(getScrollX(), getScrollY(), scrollX2, scrollY2);
                }
                if (kVar.h()) {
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

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (COUI_DEBUG) {
            this.mDebugPaint.setTextSize(30.0f);
            this.mDebugPaint.setColor(-65536);
            canvas.drawText("isOverScrolling: " + r(), getWidth() / 2.0f, (getHeight() / 2.0f) - 50.0f, this.mDebugPaint);
            canvas.drawText("X: FlingVX: " + this.mFlingVelocityX + ", ClickVX: " + this.mClickVelocityX, getWidth() / 2.0f, getHeight() / 2.0f, this.mDebugPaint);
            canvas.drawText("Y: FlingVY: " + this.mFlingVelocityY + ", ClickVY: " + this.mClickVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 50.0f, this.mDebugPaint);
            canvas.drawText("AbortVX:" + this.mDebugAbortVelocityX + ", AbortVY:" + this.mDebugAbortVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 100.0f, this.mDebugPaint);
        }
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.b(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        g gVar = this.mCOUIRecyclerDividerManager;
        float f2 = 0.0f;
        if (gVar.f1924a) {
            if (motionEvent.getAction() == 0) {
                gVar.f1929g = true;
                gVar.f1926c = (int) (motionEvent.getY() + 0.5f);
                float x5 = motionEvent.getX();
                float y5 = motionEvent.getY();
                COUIRecyclerView cOUIRecyclerView = gVar.f1925b;
                View viewFindChildViewUnder = cOUIRecyclerView.findChildViewUnder(x5, y5);
                gVar.j = viewFindChildViewUnder;
                if (viewFindChildViewUnder != null) {
                    cOUIRecyclerView.getAdapter();
                }
                KeyEvent.Callback callback = gVar.j;
                if (callback instanceof b0 ? ((b0) callback).getItemEnabled() : true) {
                    gVar.a();
                    gVar.f1930h.j(gVar.f1927e);
                    gVar.f1930h.k(0.0f);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                gVar.b();
            } else if (motionEvent.getAction() == 2 && Math.abs(((int) (motionEvent.getY() + 0.5f)) - gVar.f1926c) > gVar.d && gVar.f1929g) {
                gVar.b();
            }
        }
        if (motionEvent.getActionMasked() == 1 && r() && this.mScrollType == 3) {
            this.mScrollType = 2;
        }
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && r())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                d5.c cVar = this.mOverScroller;
                this.mAbortVelocityX = (cVar == null || cVar.b() == 0.0f) ? 0.0f : this.mFlingVelocityX;
                d5.c cVar2 = this.mOverScroller;
                if (cVar2 != null && cVar2.g() != 0.0f) {
                    f2 = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f2;
                d5.c cVar3 = this.mOverScroller;
                if (cVar3 != null) {
                    cVar3.abortAnimation();
                }
                stopScroll();
            }
        }
        if (r() && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            d5.k kVar = this.mSpringOverScroller;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0) && this.mScrollState != 0) {
                this.mScrollState = 0;
                dispatchOnScrollStateChanged(0);
            }
            if (!q(motionEvent) && this.mEnableVibrator) {
                performHapticFeedback(StatusLine.HTTP_TEMP_REDIRECT);
            }
            postInvalidateOnAnimation();
        }
        if (motionEvent.getActionMasked() != 5 || this.mEnablePointerDown) {
            return super.dispatchTouchEvent(motionEvent);
        }
        getParent().requestDisallowInterceptTouchEvent(true);
        return true;
    }

    public void enableFrameRate(boolean z10) {
        this.mSpringOverScroller.j.a(z10);
        this.mCOUILocateOverScroller.f5445e.a(z10);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f3  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v54 */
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
    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i7, int i10) {
        h hVar;
        View viewA;
        int i11;
        int iRound;
        int iJ;
        int iE;
        int iC;
        View view;
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            Log.e(TAG, "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (!this.mLayoutSuppressed) {
            int iD = a1Var.d();
            boolean zE = this.mLayout.e();
            int i12 = (iD == 0 || Math.abs(i7) < this.mMinFlingVelocity) ? 0 : i7;
            int i13 = (!zE || Math.abs(i10) < this.mMinFlingVelocity) ? 0 : i10;
            if (i12 != 0 || i13 != 0) {
                float f2 = i12;
                float f10 = i13;
                if (!dispatchNestedPreFling(f2, f10)) {
                    this.mScrollType = 1;
                    boolean z10 = iD != 0 || zE;
                    dispatchNestedFling(f2, f10, z10);
                    d1 d1Var = this.mOnFlingListener;
                    if (d1Var != null && d1Var.a(i12, i13)) {
                        return true;
                    }
                    if (z10) {
                        if (zE) {
                            iD = (iD == true ? 1 : 0) | 2;
                        }
                        startNestedScroll(iD, 1);
                        int i14 = this.mMaxFlingVelocity;
                        int iMax = Math.max(-i14, Math.min(i12, i14));
                        int i15 = this.mMaxFlingVelocity;
                        int iMax2 = Math.max(-i15, Math.min(i13, i15));
                        h hVar2 = this.mViewFlinger;
                        COUIRecyclerView cOUIRecyclerView = hVar2.f1939f;
                        cOUIRecyclerView.mFlingVelocityX = iMax;
                        cOUIRecyclerView.mFlingVelocityY = iMax2;
                        cOUIRecyclerView.setScrollState(2);
                        hVar2.f1936b = 0;
                        hVar2.f1935a = 0;
                        Interpolator interpolator = hVar2.f1937c;
                        Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
                        if (interpolator != interpolator2) {
                            hVar2.f1937c = interpolator2;
                            if (cOUIRecyclerView.mOverScroller != null) {
                                cOUIRecyclerView.mOverScroller.e(interpolator2);
                            }
                        }
                        if (cOUIRecyclerView.mOverScroller != null) {
                            cOUIRecyclerView.mOverScroller.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
                            int i16 = cOUIRecyclerView.mOverScroller.i();
                            d5.c cVar = cOUIRecyclerView.mOverScroller;
                            d5.a aVar = cOUIRecyclerView.mLocateHelper;
                            a1 a1Var2 = aVar.d;
                            if (a1Var2 == null || a1Var2 != aVar.f5417a.getLayoutManager()) {
                                aVar.d = aVar.f5417a.getLayoutManager();
                            }
                            a1 a1Var3 = aVar.d;
                            int iD2 = a1Var3.D();
                            int i17 = -1;
                            if (iD2 == 0 || (viewA = aVar.a(a1Var3)) == null) {
                                hVar = hVar2;
                            } else {
                                int iJ2 = a1.J(viewA);
                                int i18 = iD2 - 1;
                                PointF pointFA = ((n1) a1Var3).a(i18);
                                if (pointFA == null) {
                                    hVar = hVar2;
                                } else {
                                    float f11 = 1.0f;
                                    if (a1Var3.d()) {
                                        androidx.emoji2.text.f fVarB = aVar.b(a1Var3);
                                        int iV = a1Var3.v();
                                        if (iV == 0) {
                                            hVar = hVar2;
                                            i11 = 1;
                                        } else {
                                            int i19 = 0;
                                            i11 = 1;
                                            int i20 = Integer.MAX_VALUE;
                                            int i21 = Integer.MIN_VALUE;
                                            View view2 = null;
                                            View view3 = null;
                                            while (i19 < iV) {
                                                View viewU = a1Var3.u(i19);
                                                h hVar3 = hVar2;
                                                int iJ3 = a1.J(viewU);
                                                if (iJ3 != i17 && iJ3 != a1Var3.D() - 1 && iJ3 != 0) {
                                                    if (iJ3 < i20) {
                                                        i20 = iJ3;
                                                        view2 = viewU;
                                                    }
                                                    if (iJ3 > i21) {
                                                        i21 = iJ3;
                                                        view3 = viewU;
                                                    }
                                                }
                                                i19++;
                                                hVar2 = hVar3;
                                                i17 = -1;
                                            }
                                            hVar = hVar2;
                                            View view4 = view2;
                                            if (view4 != null && (view = view3) != null) {
                                                int iMax3 = Math.max(fVarB.b(view4), fVarB.b(view)) - Math.min(fVarB.e(view4), fVarB.e(view));
                                                if (iMax3 != 0) {
                                                    f11 = (iMax3 * 1.0f) / ((i21 - i20) + 1);
                                                }
                                            }
                                        }
                                        iRound = Math.round(i16 / f11);
                                        if (pointFA.x < 0.0f) {
                                            iRound = -iRound;
                                        }
                                    } else {
                                        hVar = hVar2;
                                        i11 = 1;
                                        iRound = 0;
                                    }
                                    int i22 = iRound + iJ2;
                                    if (i22 == iJ2 || i22 < 0 || i22 >= iD2) {
                                        i17 = -1;
                                    } else {
                                        int i23 = aVar.f5418b;
                                        if (i23 == 2) {
                                            View viewU2 = (a1.J(viewA) != 0 || a1Var3.v() == 0) ? null : a1Var3.u(a1Var3.v() - 1);
                                            if (a1.J(viewA) == i18 && a1Var3.v() != 0) {
                                                viewU2 = a1Var3.u(0);
                                            }
                                            int iL = (aVar.b(a1Var3).l() / 2) + ((a1) ((i0) aVar.b(a1Var3)).f1381b).G();
                                            if (viewU2 != null) {
                                                iJ = d5.a.c(aVar.f5420e) ? -((int) ((i22 - a1.J(viewU2)) * f11)) : (int) ((i22 - a1.J(viewU2)) * f11);
                                                iE = aVar.b(a1Var3).e(viewU2);
                                                iC = aVar.b(a1Var3).c(viewU2) / 2;
                                            } else {
                                                iJ = d5.a.c(aVar.f5420e) ? -((int) ((i22 - a1.J(viewA)) * f11)) : (int) ((i22 - a1.J(viewA)) * f11);
                                                iE = aVar.b(a1Var3).e(viewA);
                                                iC = aVar.b(a1Var3).c(viewA) / 2;
                                            }
                                            i17 = ((iC + iE) + iJ) - iL;
                                        } else if (i23 == i11) {
                                            int iG = d5.a.c(aVar.f5420e) ? aVar.b(a1Var3).g() : ((a1) ((i0) aVar.b(a1Var3)).f1381b).G();
                                            int iB = d5.a.c(aVar.f5420e) ? aVar.b(a1Var3).b(viewA) : aVar.b(a1Var3).e(viewA);
                                            int i24 = (int) ((i22 - iJ2) * f11);
                                            if (d5.a.c(aVar.f5420e)) {
                                                i24 = -i24;
                                            }
                                            i17 = (iB + i24) - iG;
                                        } else {
                                            i17 = -1;
                                        }
                                    }
                                }
                            }
                            cVar.a(i17);
                        } else {
                            hVar = hVar2;
                        }
                        hVar.a();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public e5.c getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // e5.a
    public View getCOUIScrollableView() {
        return this;
    }

    public int getHorizontalItemAlign() {
        return this.mLocateHelper.f5418b;
    }

    public boolean getIsUseNativeOverScroll() {
        return this.mIsUseNativeOverScroll;
    }

    public d5.a getLocateHelper() {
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

    public d5.f getNativeOverScroller() {
        return this.mCOUILocateOverScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public d1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getScrollState() {
        return this.mScrollState;
    }

    @Override // d4.a
    public int getSnapNestedScrollOffset() {
        return computeVerticalScrollOffset();
    }

    public h getViewFlinger() {
        return this.mViewFlinger;
    }

    public void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public boolean isEnableFlingSpeedIncrease() {
        d5.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            return kVar.f5483e;
        }
        return false;
    }

    @Override // d4.a
    public boolean isSnapNestedScrollIdle() {
        return getScrollState() == 0;
    }

    public final void m() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        setScrollState(0);
        androidx.appcompat.app.b.l(this, 0);
        androidx.appcompat.app.b.m(this, 0);
        this.mScrollType = 0;
    }

    public final boolean n(MotionEvent motionEvent) {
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

    public final boolean o(float f2, float f10) {
        return !(this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && r())) || f2 == 0.0f || ((double) Math.abs(f10 / f2)) > Math.tan(((double) this.mEventFilterAngle) * DEGREE_TO_ARC_CONSTANT);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m();
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d5.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.f5487i = true;
        }
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.f5584a = null;
            this.mCOUIScrollBar = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:109:0x0244  */
    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    /* JADX WARN: Code duplicated, block: B:112:0x0259  */
    /* JADX WARN: Code duplicated, block: B:12:0x001a  */
    /* JADX WARN: Code duplicated, block: B:13:0x001d  */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    /* JADX WARN: Code duplicated, block: B:19:0x0030  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0063  */
    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0070  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:61:0x010e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0113  */
    /* JADX WARN: Code duplicated, block: B:63:0x011d  */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x012d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:73:0x0137  */
    /* JADX WARN: Code duplicated, block: B:82:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x0177  */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x01b7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00ae, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a1 a1Var;
        boolean zD;
        boolean zE;
        int actionMasked;
        int iE;
        d5.c cVar;
        float fB;
        d5.c cVar2;
        float fG;
        boolean z10;
        boolean z11;
        int i7;
        int iFindPointerIndex;
        int x5;
        int y5;
        boolean z12;
        VelocityTracker velocityTracker;
        e5.c cVar3 = this.mCOUIScrollBar;
        boolean z13 = true;
        if (cVar3 != null) {
            if (!(motionEvent.getActionMasked() == 0 ? cVar3.d(motionEvent) : false)) {
                if (this.mLayoutSuppressed) {
                    z13 = false;
                } else {
                    this.mInterceptingOnItemTouchListener = null;
                    if (n(motionEvent)) {
                        m();
                    } else {
                        a1Var = this.mLayout;
                        if (a1Var == null) {
                            z13 = false;
                        } else {
                            zD = a1Var.d();
                            zE = this.mLayout.e();
                            if (this.mVelocityTracker == null) {
                                this.mVelocityTracker = VelocityTracker.obtain();
                            }
                            this.mVelocityTracker.addMovement(motionEvent);
                            actionMasked = motionEvent.getActionMasked();
                            iE = v5.f.e(motionEvent, motionEvent.getActionIndex());
                            if (actionMasked != 0) {
                                if (this.mIgnoreMotionEventTillDown) {
                                    this.mIgnoreMotionEventTillDown = false;
                                }
                                cVar = this.mOverScroller;
                                if (cVar != null) {
                                    fB = cVar.b();
                                } else {
                                    fB = 0.0f;
                                }
                                cVar2 = this.mOverScroller;
                                if (cVar2 != null) {
                                    fG = cVar2.g();
                                } else {
                                    fG = 0.0f;
                                }
                                float f2 = this.mFlingVelocityX;
                                float f10 = this.mAbortVelocityX;
                                if (this.mAvoidAccidentalTouch) {
                                    z10 = true;
                                } else {
                                    z10 = true;
                                }
                                float f11 = this.mFlingVelocityY;
                                float f12 = this.mAbortVelocityY;
                                if (this.mAvoidAccidentalTouch) {
                                    z11 = true;
                                } else {
                                    z11 = true;
                                }
                                this.mIsTouchDownWhileSlowScrolling = (Math.abs(fB) <= 0.0f && Math.abs(fB) < ((float) this.mSlowScrollThreshold) && z10) || (Math.abs(fG) > 0.0f && Math.abs(fG) < ((float) this.mSlowScrollThreshold) && z11);
                                this.mIsTouchDownWhileOverScrolling = r();
                                this.mTouchTime = System.currentTimeMillis();
                                if (COUI_DEBUG) {
                                    this.mClickVelocityX = fB;
                                    this.mClickVelocityY = fG;
                                    this.mDebugAbortVelocityX = this.mAbortVelocityX;
                                    this.mDebugAbortVelocityY = this.mAbortVelocityY;
                                    Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fB) + ", isFastFlingX=:" + z10 + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(fG) + ", isFastFlingY=:" + z11 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                                }
                                this.mScrollPointerId = motionEvent.getPointerId(0);
                                int x7 = (int) (motionEvent.getX() + 0.5f);
                                this.mLastTouchX = x7;
                                this.mInitialTouchX = x7;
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
                                i7 = zD;
                                if (zE) {
                                    i7 = (zD ? 1 : 0) | 2;
                                }
                                startNestedScroll(i7, 0);
                                this.mSmoothScrollFlag = false;
                            } else if (actionMasked != 1) {
                                this.mVelocityTracker.clear();
                                stopNestedScroll(0);
                            } else if (actionMasked != 2) {
                                iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                                if (iFindPointerIndex < 0) {
                                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                                } else {
                                    x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                                    y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                                    if (this.mScrollState != 1) {
                                        int i10 = x5 - this.mInitialTouchX;
                                        int i11 = y5 - this.mInitialTouchY;
                                        if (zD) {
                                            z12 = false;
                                        } else {
                                            z12 = false;
                                        }
                                        if (zE) {
                                            this.mLastTouchY = y5;
                                            z12 = true;
                                        }
                                        if (z12) {
                                            setScrollState(1);
                                        }
                                    }
                                }
                                z13 = false;
                            } else if (actionMasked != 3) {
                                velocityTracker = this.mVelocityTracker;
                                if (velocityTracker != null) {
                                    velocityTracker.clear();
                                }
                                stopNestedScroll(0);
                                setScrollState(0);
                            } else if (actionMasked != 5) {
                                this.mScrollPointerId = motionEvent.getPointerId(iE);
                                int x10 = (int) (motionEvent.getX(iE) + 0.5f);
                                this.mLastTouchX = x10;
                                this.mInitialTouchX = x10;
                                int y10 = (int) (motionEvent.getY(iE) + 0.5f);
                                this.mLastTouchY = y10;
                                this.mInitialTouchY = y10;
                                if (!this.mEnablePointerDown) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                            } else if (actionMasked == 6) {
                                t(motionEvent);
                            }
                            if (this.mScrollState != 1) {
                                z13 = false;
                            }
                        }
                    }
                }
            }
        } else if (this.mLayoutSuppressed) {
            z13 = false;
        } else {
            this.mInterceptingOnItemTouchListener = null;
            if (n(motionEvent)) {
                m();
            } else {
                a1Var = this.mLayout;
                if (a1Var == null) {
                    z13 = false;
                } else {
                    zD = a1Var.d();
                    zE = this.mLayout.e();
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    iE = v5.f.e(motionEvent, motionEvent.getActionIndex());
                    if (actionMasked != 0) {
                        if (this.mIgnoreMotionEventTillDown) {
                            this.mIgnoreMotionEventTillDown = false;
                        }
                        cVar = this.mOverScroller;
                        if (cVar != null) {
                            fB = cVar.b();
                        } else {
                            fB = 0.0f;
                        }
                        cVar2 = this.mOverScroller;
                        if (cVar2 != null) {
                            fG = cVar2.g();
                        } else {
                            fG = 0.0f;
                        }
                        float f13 = this.mFlingVelocityX;
                        float f14 = this.mAbortVelocityX;
                        if (this.mAvoidAccidentalTouch || Math.abs(f13) > this.mFastFlingVelocity || Math.abs(f14) > this.mFastFlingVelocity) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        float f15 = this.mFlingVelocityY;
                        float f16 = this.mAbortVelocityY;
                        if (this.mAvoidAccidentalTouch || Math.abs(f15) > this.mFastFlingVelocity || Math.abs(f16) > this.mFastFlingVelocity) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        this.mIsTouchDownWhileSlowScrolling = (Math.abs(fB) <= 0.0f && Math.abs(fB) < ((float) this.mSlowScrollThreshold) && z10) || (Math.abs(fG) > 0.0f && Math.abs(fG) < ((float) this.mSlowScrollThreshold) && z11);
                        this.mIsTouchDownWhileOverScrolling = r();
                        this.mTouchTime = System.currentTimeMillis();
                        if (COUI_DEBUG) {
                            this.mClickVelocityX = fB;
                            this.mClickVelocityY = fG;
                            this.mDebugAbortVelocityX = this.mAbortVelocityX;
                            this.mDebugAbortVelocityY = this.mAbortVelocityY;
                            Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fB) + ", isFastFlingX=:" + z10 + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(fG) + ", isFastFlingY=:" + z11 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                        }
                        this.mScrollPointerId = motionEvent.getPointerId(0);
                        int x11 = (int) (motionEvent.getX() + 0.5f);
                        this.mLastTouchX = x11;
                        this.mInitialTouchX = x11;
                        int y11 = (int) (motionEvent.getY() + 0.5f);
                        this.mLastTouchY = y11;
                        this.mInitialTouchY = y11;
                        if (this.mScrollState == 2) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            setScrollState(1);
                            stopNestedScroll(1);
                        }
                        int[] iArr2 = this.mNestedOffsets;
                        iArr2[1] = 0;
                        iArr2[0] = 0;
                        i7 = zD;
                        if (zE) {
                            i7 = (zD ? 1 : 0) | 2;
                        }
                        startNestedScroll(i7, 0);
                        this.mSmoothScrollFlag = false;
                    } else if (actionMasked != 1) {
                        this.mVelocityTracker.clear();
                        stopNestedScroll(0);
                    } else if (actionMasked != 2) {
                        iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                        } else {
                            x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            if (this.mScrollState != 1) {
                                int i12 = x5 - this.mInitialTouchX;
                                int i13 = y5 - this.mInitialTouchY;
                                if (zD || Math.abs(i12) <= this.mTouchSlop || !o(i13, i12)) {
                                    z12 = false;
                                } else {
                                    this.mLastTouchX = x5;
                                    z12 = true;
                                }
                                if (zE && Math.abs(i13) > this.mTouchSlop && o(i12, i13)) {
                                    this.mLastTouchY = y5;
                                    z12 = true;
                                }
                                if (z12) {
                                    setScrollState(1);
                                }
                            }
                        }
                        z13 = false;
                    } else if (actionMasked != 3) {
                        velocityTracker = this.mVelocityTracker;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                        stopNestedScroll(0);
                        setScrollState(0);
                    } else if (actionMasked != 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iE);
                        int x12 = (int) (motionEvent.getX(iE) + 0.5f);
                        this.mLastTouchX = x12;
                        this.mInitialTouchX = x12;
                        int y12 = (int) (motionEvent.getY(iE) + 0.5f);
                        this.mLastTouchY = y12;
                        this.mInitialTouchY = y12;
                        if (!this.mEnablePointerDown) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    } else if (actionMasked == 6) {
                        t(motionEvent);
                    }
                    if (this.mScrollState != 1) {
                        z13 = false;
                    }
                }
            }
        }
        if (z13) {
            g gVar = this.mCOUIRecyclerDividerManager;
            if (gVar.f1929g) {
                gVar.b();
            }
        }
        return z13;
    }

    @Override // android.view.View
    public void onOverScrolled(int i7, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i7) {
            return;
        }
        if (COUI_DEBUG) {
            Log.d(TAG, "onOverScrolled: scrollX: " + i7 + " scrollY: " + i10);
        }
        if (this.mScrollType == 3) {
            i7 = (int) (z7.d.a(0, i7, this.mScreenWidth) * this.mFlingRatio);
            i10 = (int) (z7.d.a(0, i10, this.mScreenHeight) * this.mFlingRatio);
        }
        onScrollChanged(i7, i10, getScrollX(), getScrollY());
        androidx.appcompat.app.b.l(this, i7);
        androidx.appcompat.app.b.m(this, i10);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        if (this.mLocateHelper != null) {
            post(new androidx.activity.b(5, this));
        }
    }

    /* JADX WARN: Code duplicated, block: B:174:0x02de  */
    /* JADX WARN: Code duplicated, block: B:207:0x0360  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v2 */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zN;
        d5.c cVar;
        d5.k kVar;
        boolean z10;
        boolean z11;
        int i7;
        VelocityTracker velocityTracker;
        boolean z12;
        boolean z13;
        e5.c cVar2 = this.mCOUIScrollBar;
        if (cVar2 != null && cVar2.d(motionEvent)) {
            return true;
        }
        int i10 = 0;
        if (!this.mLayoutSuppressed && !this.mIgnoreMotionEventTillDown) {
            e1 e1Var = this.mInterceptingOnItemTouchListener;
            if (e1Var == null) {
                zN = motionEvent.getAction() == 0 ? false : n(motionEvent);
            } else {
                ((t) e1Var).d(motionEvent);
                int action = motionEvent.getAction();
                if (action == 3 || action == 1) {
                    this.mInterceptingOnItemTouchListener = null;
                }
                zN = true;
            }
            if (zN) {
                m();
                return true;
            }
            a1 a1Var = this.mLayout;
            if (a1Var != null) {
                int iD = a1Var.d();
                boolean zE = this.mLayout.e();
                if (this.mVelocityTracker == null) {
                    this.mVelocityTracker = VelocityTracker.obtain();
                }
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                int actionMasked = motionEvent.getActionMasked();
                int iE = v5.f.e(motionEvent, motionEvent.getActionIndex());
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
                if (actionMasked != 0) {
                    if (actionMasked == 1) {
                        if (this.mOverScrollEnable) {
                            z11 = false;
                        } else {
                            this.mVelocityTracker.addMovement(motionEventObtain);
                            z11 = true;
                        }
                        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
                        float f2 = iD != 0 ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                        float f10 = zE ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                        boolean zR = r();
                        boolean z14 = this.mItemClickableWhileSlowScrolling && this.mIsTouchDownWhileSlowScrolling;
                        boolean z15 = this.mItemClickableWhileOverScrolling && this.mIsTouchDownWhileOverScrolling && zR;
                        if ((z14 || z15) && q(motionEvent)) {
                            Rect rect = new Rect();
                            int childCount = getChildCount() - 1;
                            View view = null;
                            while (childCount >= 0) {
                                View childAt = getChildAt(childCount);
                                if (childAt.getVisibility() == 0 || childAt.getAnimation() != null) {
                                    childAt.getHitRect(rect);
                                    boolean zContains = rect.contains(getScrollX() + ((int) motionEvent.getX()), getScrollY() + ((int) motionEvent.getY()));
                                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                                    motionEventObtain2.offsetLocation(getScrollX() - childAt.getLeft(), getScrollY() - childAt.getTop());
                                    if (zContains) {
                                        int[] iArr3 = {i10, 1};
                                        boolean zDispatchTouchEvent = true;
                                        while (i10 < 2) {
                                            motionEventObtain2.setAction(iArr3[i10]);
                                            zDispatchTouchEvent &= childAt.dispatchTouchEvent(motionEventObtain2);
                                            i10++;
                                        }
                                        if (zDispatchTouchEvent) {
                                            view = childAt;
                                        }
                                    }
                                    motionEventObtain2.recycle();
                                    if (COUI_DEBUG) {
                                        childAt.setBackground(childAt == view ? new ColorDrawable(Color.parseColor("#80FF0000")) : null);
                                    }
                                }
                                childCount--;
                                i10 = 0;
                                view = view;
                            }
                        }
                        if (zR) {
                            if (this.mOverScroller == null || Math.abs(f2) <= 6000.0f) {
                                z12 = false;
                            } else {
                                this.mOverScroller.f(f2);
                                if (getScrollX() * f2 < 0.0f) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            }
                            if (this.mOverScroller != null && Math.abs(f10) > 6000.0f) {
                                this.mOverScroller.k(f10);
                                if (getScrollY() * f10 < 0.0f) {
                                    z12 = true;
                                }
                            }
                            if (z12) {
                                this.mIsOverScrollingReverseFling = true;
                                d5.k kVar2 = this.mSpringOverScroller;
                                if (kVar2 != null) {
                                    kVar2.l(getScrollX(), getScrollY(), (int) f2, (int) f10);
                                }
                                if (this.mScrollState != 0) {
                                    this.mScrollState = 0;
                                    dispatchOnScrollStateChanged(0);
                                }
                            } else {
                                d5.k kVar3 = this.mSpringOverScroller;
                                if (kVar3 != null && kVar3.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0) && this.mScrollState != 0) {
                                    this.mScrollState = 0;
                                    dispatchOnScrollStateChanged(0);
                                }
                            }
                            postInvalidateOnAnimation();
                        } else {
                            if ((f2 == 0.0f && f10 == 0.0f) || !fling((int) f2, (int) f10)) {
                                d5.k unused = this.mViewFlinger.f1939f.mSpringOverScroller;
                                i7 = 0;
                                setScrollState(0);
                            }
                            velocityTracker = this.mVelocityTracker;
                            if (velocityTracker != null) {
                                velocityTracker.clear();
                            }
                            stopNestedScroll(i7);
                            z10 = z11;
                        }
                        i7 = 0;
                        velocityTracker = this.mVelocityTracker;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                        stopNestedScroll(i7);
                        z10 = z11;
                    } else if (actionMasked == 2) {
                        d5.c cVar3 = this.mOverScroller;
                        if ((cVar3 instanceof d5.k) && this.mEnableOptimizedScroll) {
                            ((d5.k) cVar3).o();
                        }
                        int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                            motionEventObtain.recycle();
                            return false;
                        }
                        int x5 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                        int y5 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                        int i11 = this.mLastTouchX - x5;
                        int i12 = this.mLastTouchY - y5;
                        int[] iArr4 = this.mReusableIntPair;
                        iArr4[0] = 0;
                        iArr4[1] = 0;
                        if (dispatchNestedPreScroll(i11, i12, iArr4, this.mScrollOffset, 0)) {
                            int[] iArr5 = this.mReusableIntPair;
                            i11 -= iArr5[0];
                            i12 -= iArr5[1];
                            int[] iArr6 = this.mScrollOffset;
                            motionEventObtain.offsetLocation(iArr6[0], iArr6[1]);
                            int[] iArr7 = this.mNestedOffsets;
                            int i13 = iArr7[0];
                            int[] iArr8 = this.mScrollOffset;
                            iArr7[0] = i13 + iArr8[0];
                            iArr7[1] = iArr7[1] + iArr8[1];
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                        if (this.mScrollState != 1) {
                            if (iD != 0) {
                                int iAbs = Math.abs(i11);
                                int i14 = this.mTouchSlop;
                                if (iAbs > i14) {
                                    i11 = i11 > 0 ? i11 - i14 : i11 + i14;
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                            } else {
                                z13 = false;
                            }
                            if (zE) {
                                int iAbs2 = Math.abs(i12);
                                int i15 = this.mTouchSlop;
                                if (iAbs2 > i15) {
                                    i12 = i12 > 0 ? i12 - i15 : i12 + i15;
                                    z13 = true;
                                }
                            }
                            if (z13) {
                                setScrollState(1);
                            }
                        }
                        if (this.mScrollState == 1) {
                            int[] iArr9 = this.mScrollOffset;
                            this.mLastTouchX = x5 - iArr9[0];
                            this.mLastTouchY = y5 - iArr9[1];
                            if (this.mOverScrollEnable) {
                                this.mScrollType = 0;
                            }
                            if (scrollByInternal(iD != 0 ? i11 : 0, zE ? i12 : 0, motionEventObtain) || (s() && disallowInterceptWhenIsOverScrolling())) {
                                getParent().requestDisallowInterceptTouchEvent(true);
                            }
                            x xVar = this.mGapWorker;
                            if (xVar != null && (i11 != 0 || i12 != 0)) {
                                xVar.a(this, i11, i12);
                            }
                        }
                    } else if (actionMasked == 3) {
                        d5.k kVar4 = this.mSpringOverScroller;
                        if (kVar4 != null) {
                            kVar4.f5487i = true;
                        }
                        VelocityTracker velocityTracker2 = this.mVelocityTracker;
                        if (velocityTracker2 != null) {
                            velocityTracker2.clear();
                        }
                        stopNestedScroll(0);
                        setScrollState(0);
                    } else if (actionMasked == 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iE);
                        int x7 = (int) (motionEvent.getX(iE) + 0.5f);
                        this.mLastTouchX = x7;
                        this.mInitialTouchX = x7;
                        int y6 = (int) (motionEvent.getY(iE) + 0.5f);
                        this.mLastTouchY = y6;
                        this.mInitialTouchY = y6;
                    } else if (actionMasked == 6) {
                        t(motionEvent);
                    }
                    if (!z10 && !this.mOverScrollEnable) {
                        this.mVelocityTracker.addMovement(motionEventObtain);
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
                if (this.mOverScrollEnable && (((cVar = this.mOverScroller) != null && !cVar.h()) || ((kVar = this.mSpringOverScroller) != null && !kVar.h()))) {
                    d5.c cVar4 = this.mOverScroller;
                    this.mAbortVelocityX = (cVar4 == null || cVar4.b() == 0.0f) ? 0.0f : this.mFlingVelocityX;
                    d5.c cVar5 = this.mOverScroller;
                    this.mAbortVelocityY = (cVar5 == null || cVar5.g() == 0.0f) ? 0.0f : this.mFlingVelocityY;
                    d5.c cVar6 = this.mOverScroller;
                    if (cVar6 != null) {
                        cVar6.abortAnimation();
                    }
                    d5.k kVar5 = this.mSpringOverScroller;
                    if (kVar5 != null) {
                        kVar5.abortAnimation();
                    }
                }
                if (zE) {
                    iD = (iD == true ? 1 : 0) | 2;
                }
                startNestedScroll(iD, 0);
                z10 = false;
                if (!z10) {
                    this.mVelocityTracker.addMovement(motionEventObtain);
                }
                motionEventObtain.recycle();
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i7) {
        super.onVisibilityChanged(view, i7);
        if (i7 != 0) {
            m();
            d5.k kVar = this.mSpringOverScroller;
            if (kVar != null) {
                kVar.abortAnimation();
            }
        }
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.e(i7);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i7) {
        super.onWindowVisibilityChanged(i7);
        e5.c cVar = this.mCOUIScrollBar;
        if (cVar == null || i7 != 0) {
            return;
        }
        cVar.c();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        int i17 = i7 + i11;
        int i18 = i10 + i12;
        if ((i11 < 0 && i17 > 0) || (i11 > 0 && i17 < 0)) {
            i17 = 0;
        }
        if ((i12 < 0 && i18 > 0) || (i12 > 0 && i18 < 0)) {
            i18 = 0;
        }
        onOverScrolled(i17, i18, false, false);
        return false;
    }

    public final void p(Context context) {
        if (this.mOverScroller == null) {
            this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
            this.mSpringOverScroller = new d5.k(context);
            d5.f fVar = new d5.f(context, null);
            fVar.f5442a = new d5.e(context);
            fVar.f5443b = new d5.e(context);
            fVar.f5444c = d5.f.f5441f;
            fVar.f5445e = new d5.g(false);
            this.mCOUILocateOverScroller = fVar;
            enableFrameRate(true);
            setIsUseNativeOverScroll(false);
            setEnableFlingSpeedIncrease(this.mEnableFlingSpeedIncrease);
        }
    }

    public final boolean q(MotionEvent motionEvent) {
        int x5 = (int) (motionEvent.getX() - this.mInitialTouchX);
        int y5 = (int) (motionEvent.getY() - this.mInitialTouchY);
        int iSqrt = (int) Math.sqrt((y5 * y5) + (x5 * x5));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mTouchTime;
        if (COUI_DEBUG) {
            Log.d(TAG, "onTouchEvent: ACTION_UP. touchDuration = " + jCurrentTimeMillis + ", offset = " + iSqrt);
        }
        return jCurrentTimeMillis < ((long) OVER_SCROLL_TOUCH_DURATION_THRESHOLD) && iSqrt < 10;
    }

    public final boolean r() {
        if (!this.mOverScrollEnable) {
            return false;
        }
        int i7 = this.mScrollType;
        return (i7 == 2 || i7 == 3) && s();
    }

    public void refresh() {
        TypedArray typedArrayObtainStyledAttributes = null;
        String resourceTypeName = this.mStyle == 0 ? null : getResources().getResourceTypeName(this.mStyle);
        if (!TextUtils.isEmpty(resourceTypeName) && "style".equals(resourceTypeName)) {
            typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIRecyclerView, 0, this.mStyle);
        }
        if (typedArrayObtainStyledAttributes != null) {
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIRecyclerView_couiScrollbarThumbVertical);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mScrollbars == 512) {
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                this.mCOUIScrollBar.g(drawable);
            } else {
                this.mCOUIScrollBar.f();
            }
        }
        invalidate();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void removeOnItemTouchListener(e1 e1Var) {
        this.mOnItemTouchListeners.remove(e1Var);
        if (this.mInterceptingOnItemTouchListener == e1Var) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i7 = 0; i7 < size; i7++) {
            this.mOnItemTouchListeners.get(i7).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public final boolean s() {
        a1 a1Var = this.mLayout;
        if (a1Var == null) {
            return false;
        }
        if (a1Var.e() && this.mLayout.d()) {
            return (getScrollY() == 0 || getScrollX() == 0) ? false : true;
        }
        if (this.mLayout.e()) {
            return getScrollY() != 0;
        }
        return this.mLayout.d() && getScrollX() != 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
            scrollByInternal(i7, i10, null);
        }
    }

    public boolean scrollByInternal(int i7, int i10, MotionEvent motionEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        consumePendingUpdateOperations();
        if (this.mAdapter == null || (i7 == 0 && i10 == 0)) {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        } else {
            if (!this.mOverScrollEnable || ((getScrollY() >= 0 || i10 <= 0) && ((getScrollY() <= 0 || i10 >= 0) && ((getScrollX() >= 0 || i7 <= 0) && (getScrollX() <= 0 || i7 >= 0))))) {
                int[] iArr = this.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                scrollStep(i7, i10, iArr);
                int[] iArr2 = this.mReusableIntPair;
                i15 = iArr2[0];
                i16 = iArr2[1];
                i13 = i7 - i15;
                i14 = i10 - i16;
            } else {
                i16 = 0;
                i15 = 0;
                i13 = 0;
                i14 = 0;
            }
            if (COUI_DEBUG) {
                a0.c.y(a0.c.r("scrollByInternal: y: ", i10, i16, " consumedY: ", " unconsumedY: "), i14, TAG);
            }
            int i17 = i15;
            i12 = i16;
            i11 = i17;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i11, i12, i13, i14, this.mScrollOffset, 0, iArr3);
        int i18 = i11;
        int i19 = i12;
        int[] iArr4 = this.mReusableIntPair;
        int i20 = i13 - iArr4[0];
        int i21 = i14 - iArr4[1];
        int i22 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i23 = iArr5[0];
        this.mLastTouchX = i22 - i23;
        int i24 = this.mLastTouchY;
        int i25 = iArr5[1];
        this.mLastTouchY = i24 - i25;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i23, i25);
        }
        int[] iArr6 = this.mNestedOffsets;
        int i26 = iArr6[0];
        int[] iArr7 = this.mScrollOffset;
        iArr6[0] = i26 + iArr7[0];
        iArr6[1] = iArr6[1] + iArr7[1];
        if (getOverScrollMode() != 2 && motionEvent != null && this.mOverScrollEnable && (ra.i.e(motionEvent, MessageConstant.MessageType.MESSAGE_APP) || ra.i.e(motionEvent, 8194))) {
            if (i21 != 0 || i20 != 0) {
                this.mScrollType = 2;
            }
            if (Math.abs(i21) == 0 && Math.abs(i19) < 2 && Math.abs(i10) < 2 && Math.abs(getScrollY()) > 2) {
                this.mScrollType = 2;
            }
            if (i21 == 0 && i19 == 0 && Math.abs(i10) > 2) {
                this.mScrollType = 2;
            }
            if (Math.abs(i20) == 0 && Math.abs(i18) < 2 && Math.abs(i7) < 2 && Math.abs(getScrollX()) > 2) {
                this.mScrollType = 2;
            }
            if (i20 == 0 && i18 == 0 && Math.abs(i7) > 2) {
                this.mScrollType = 2;
            }
            if (this.mFixScrollTypeForOverScrolling && (getScrollX() != 0 || getScrollY() != 0)) {
                this.mScrollType = 2;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int iB = (int) (z7.d.b(i21, scrollY, this.mOverscrollDistance) * this.mFlingRatio);
            int iB2 = (int) (z7.d.b(i20, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            if ((scrollY < 0 && i10 > 0) || (scrollY > 0 && i10 < 0)) {
                iB = (int) (z7.d.b(i10, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if ((scrollX < 0 && i7 > 0) || (scrollX > 0 && i7 < 0)) {
                iB2 = (int) (z7.d.b(i7, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if (iB != 0 || iB2 != 0) {
                int i27 = this.mOverscrollDistance;
                overScrollBy(iB2, iB, scrollX, scrollY, 0, 0, i27, i27, true);
            }
        }
        if (i18 != 0 || i19 != 0) {
            dispatchOnScrolled(i18, i19);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i18 == 0 && i19 == 0) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i7) {
        m();
        super.scrollToPosition(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(p0 p0Var) {
        super.setAdapter(p0Var);
    }

    public void setAvoidAccidentalTouch(boolean z10) {
        this.mAvoidAccidentalTouch = z10;
    }

    public void setCustomTouchSlop(int i7) {
        Log.w(TAG, "setTouchSlop: set touchSlop from " + this.mTouchSlop + " to " + i7);
        this.mTouchSlop = i7;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.mEnableDispatchEventWhileOverScrolling = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.mEnableDispatchEventWhileScrolling = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i7) {
        this.mDispatchEventVelocityThreshold = i7;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        d5.k kVar = this.mSpringOverScroller;
        if (kVar == null || kVar.f5483e == z10) {
            return;
        }
        kVar.f5483e = z10;
        kVar.f5485g = 0L;
        kVar.f5484f = 0;
        kVar.f5486h = 1.0f;
    }

    public void setEnablePointerDownAction(boolean z10) {
        this.mEnablePointerDown = z10;
    }

    public void setEnableVibrator(boolean z10) {
        this.mEnableVibrator = z10;
    }

    public void setEventFilterTangent(float f2) {
        this.mEventFilterAngle = f2;
    }

    public void setFastFlingThreshold(float f2) {
        this.mFastFlingVelocity = Math.max(f2, 0.0f);
    }

    public void setFlingRatio(float f2) {
        this.mFlingRatio = f2;
    }

    public void setHorizontalFlingDurationRatio(float f2) {
        d5.f fVar = this.mCOUILocateOverScroller;
        fVar.f5442a.f5433i = f2;
        fVar.f5443b.f5433i = f2;
    }

    public void setHorizontalFlingFriction(float f2) {
        d5.f fVar = this.mCOUILocateOverScroller;
        if (fVar != null) {
            fVar.f5442a.f5438o = f2;
            fVar.f5443b.f5438o = f2;
        }
    }

    public void setHorizontalFlingVelocityRatio(float f2) {
        d5.f fVar = this.mCOUILocateOverScroller;
        fVar.f5442a.j = f2;
        fVar.f5443b.j = f2;
    }

    public void setHorizontalItemAlign(int i7) {
        if (getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager) && ((LinearLayoutManager) getLayoutManager()).f1799p == 0) {
            setIsUseNativeOverScroll(true);
            d5.a aVar = this.mLocateHelper;
            aVar.f5418b = i7;
            aVar.f5417a.addOnScrollListener(aVar.f5421f);
        }
    }

    public void setIsUseNativeOverScroll(boolean z10) {
        this.mIsUseNativeOverScroll = z10;
        if (z10) {
            this.mOverScroller = this.mCOUILocateOverScroller;
        } else {
            this.mOverScroller = this.mSpringOverScroller;
        }
    }

    public void setIsUseOptimizedScroll(boolean z10) {
        this.mEnableOptimizedScroll = z10;
    }

    public void setItemClickableWhileOverScrolling(boolean z10) {
        this.mItemClickableWhileOverScrolling = z10;
    }

    public void setItemClickableWhileSlowScrolling(boolean z10) {
        this.mItemClickableWhileSlowScrolling = z10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(a1 a1Var) {
        super.setLayoutManager(a1Var);
        if (a1Var == null || this.mSpringOverScroller == null) {
            return;
        }
        if (a1Var.d()) {
            this.mSpringOverScroller.n(HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE);
        } else {
            this.mSpringOverScroller.n(this.mVerticalSpringOverTension);
        }
    }

    public void setNativeOverScroller(d5.f fVar) {
        this.mCOUILocateOverScroller = fVar;
        if (this.mIsUseNativeOverScroll) {
            this.mOverScroller = fVar;
        }
    }

    public void setNewCOUIScrollDelegate(e5.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("setNewCOUIScrollDelegate must NOT be NULL.");
        }
        this.mCOUIScrollBar = cVar;
        cVar.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnFlingListener(d1 d1Var) {
        this.mOnFlingListener = d1Var;
    }

    public void setOverScrollEnable(boolean z10) {
        this.mOverScrollEnable = z10;
    }

    public void setOverScrollingFixed(boolean z10) {
        this.mFixScrollTypeForOverScrolling = z10;
    }

    public void setPressHideDivider(boolean z10) {
        this.mCOUIRecyclerDividerManager.c(z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i7) {
        o1 o1Var;
        if (i7 == this.mScrollState) {
            return;
        }
        this.mScrollState = i7;
        if (i7 != 2) {
            if (this.mViewFlinger == null) {
                this.mViewFlinger = new h(this);
            }
            this.mViewFlinger.c();
            a1 a1Var = this.mLayout;
            if (a1Var != null && (o1Var = a1Var.f1845e) != null) {
                o1Var.o();
            }
        }
        super.setScrollState(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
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

    public void setSlowScrollThreshold(int i7) {
        Log.d(TAG, "Slow scroll threshold set to " + i7);
        this.mSlowScrollThreshold = i7;
    }

    public void setSpringBackFriction(float f2) {
        d5.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.getClass();
            synchronized (d5.k.class) {
                d5.k.f5477l = f2;
            }
        }
    }

    public void setSpringBackTension(float f2) {
        this.mVerticalSpringOverTension = f2;
        d5.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.n(f2);
        }
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        d5.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.getClass();
            d5.k.f5478m = z10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i7, int i10) {
        smoothScrollBy(i7, i10, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i7) {
        m();
        super.smoothScrollToPosition(i7);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void stopScroll() {
        o1 o1Var;
        super.stopScroll();
        setScrollState(0);
        if (this.mViewFlinger == null) {
            this.mViewFlinger = new h(this);
        }
        this.mViewFlinger.c();
        a1 a1Var = this.mLayout;
        if (a1Var == null || (o1Var = a1Var.f1845e) == null) {
            return;
        }
        o1Var.o();
    }

    @Override // e5.a
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // e5.a
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // e5.a
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // e5.a
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public final void t(MotionEvent motionEvent) {
        int iE = v5.f.e(motionEvent, motionEvent.getActionIndex());
        if (motionEvent.getPointerId(iE) == this.mScrollPointerId) {
            int i7 = iE == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i7);
            int x5 = (int) (motionEvent.getX(i7) + 0.5f);
            this.mLastTouchX = x5;
            this.mInitialTouchX = x5;
            int y5 = (int) (motionEvent.getY(i7) + 0.5f);
            this.mLastTouchY = y5;
            this.mInitialTouchY = y5;
        }
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i7, int i10, Interpolator interpolator) {
        smoothScrollBy(i7, i10, interpolator, Integer.MIN_VALUE);
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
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
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.mStyle = attributeSet.getStyleAttribute();
        } else {
            this.mStyle = i7;
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRecyclerView, i7, 0);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIRecyclerView_couiScrollbars, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRecyclerView_couiScrollbarSize, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIRecyclerView_couiScrollbarThumbVertical);
            this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRecyclerView_couiRecyclerViewEnableVibrator, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mViewFlinger == null) {
            this.mViewFlinger = new h(this);
        }
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        setSlowScrollThreshold(2500);
        int i10 = context.getResources().getDisplayMetrics().heightPixels;
        this.mOverscrollDistance = i10;
        this.mOverflingDistance = i10;
        if (COUI_DEBUG) {
            Log.d(TAG, "COUIRecyclerView: overscroll_mode: " + getOverScrollMode() + " mOverScrollEnable: " + this.mOverScrollEnable);
        }
        p(context);
        d5.a aVar = new d5.a();
        aVar.f5418b = 0;
        aVar.f5421f = new v1(1, aVar);
        this.mLocateHelper = aVar;
        aVar.f5417a = this;
        aVar.f5420e = getContext();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        int i11 = this.mTouchSlop;
        g gVar = new g();
        gVar.f1925b = this;
        gVar.d = i11;
        gVar.c(true);
        this.mCOUIRecyclerDividerManager = gVar;
        if (this.mScrollbars == 512) {
            int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
            int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
            int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
            int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
            int dimensionPixelSize5 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
            int dimensionPixelSize6 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
            Context context2 = getCOUIScrollableView().getContext();
            int i12 = R$color.coui_scrollbar_color;
            int iA = y.b.a(context2, i12);
            int iA2 = y.b.a(getCOUIScrollableView().getContext(), i12);
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iA2);
            float f2 = dimensionPixelSize / 2.0f;
            gradientDrawable.setCornerRadius(f2);
            stateListDrawable.addState(e5.c.f5582k, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize6, dimensionPixelSize3, dimensionPixelSize6, dimensionPixelSize4));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iA);
            gradientDrawable2.setCornerRadius(f2);
            stateListDrawable.addState(e5.c.f5583l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize5, dimensionPixelSize3, dimensionPixelSize5, dimensionPixelSize4));
            e5.c cVar = new e5.c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
            this.mCOUIScrollBar = cVar;
            int i13 = this.mScrollbarsSize;
            if (i13 != 0) {
                Rect rect = cVar.f5586c;
                rect.left = rect.right - i13;
                cVar.h(0);
            }
            Drawable drawable = this.mScrollbarThumbVertical;
            if (drawable != null) {
                this.mCOUIScrollBar.g(drawable);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i7, int i10, Interpolator interpolator, int i11) {
        smoothScrollBy(i7, i10, interpolator, i11, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i7, int i10, Interpolator interpolator, int i11, boolean z10) {
        if (r()) {
            m();
        }
        this.mSmoothScrollFlag = true;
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
        this.mScrollType = 0;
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
}
