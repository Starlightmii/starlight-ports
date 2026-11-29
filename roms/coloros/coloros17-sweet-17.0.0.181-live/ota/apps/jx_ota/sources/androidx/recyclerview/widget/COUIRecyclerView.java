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
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.Interpolator;
import androidx.preference.Preference;
import com.allawn.cryptography.util.cbor.CborTagType;
import com.coui.appcompat.preference.ListSelectedItemLayout;
import com.coui.appcompat.uiutil.AnimLevel;
import com.heytap.mcssdk.mode.Message;
import com.support.recyclerview.R$styleable;
import com.support.scrollbar.R$color;
import com.support.scrollbar.R$dimen;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class COUIRecyclerView extends RecyclerView implements l2.a {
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
    private k2.f mCOUILocateOverScroller;
    private h mCOUIRecyclerDividerManager;
    private l2.c mCOUIScrollBar;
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
    private k2.b mGradualStopHelper;
    private boolean mIgnoreMotionEventTillDown;
    private int mInitialTouchX;
    private int mInitialTouchY;
    private i1 mInterceptingOnItemTouchListener;
    private boolean mIsOverScrollingReverseFling;
    private boolean mIsTouchDownWhileOverScrolling;
    private boolean mIsTouchDownWhileSlowScrolling;
    private boolean mIsUseNativeOverScroll;
    private boolean mItemClickableWhileOverScrolling;
    private boolean mItemClickableWhileSlowScrolling;
    private int mLastTouchX;
    private int mLastTouchY;
    private k2.a mLocateHelper;
    private final int mMaxFlingVelocity;
    private final int mMinFlingVelocity;
    private final int[] mNestedOffsets;
    private h1 mOnFlingListener;
    private ArrayList<i1> mOnItemTouchListeners;
    boolean mOverScrollEnable;
    private k2.d mOverScroller;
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
    private k2.k mSpringOverScroller;
    private int mStyle;
    private int mTouchSlop;
    private long mTouchTime;
    private VelocityTracker mVelocityTracker;
    private float mVerticalSpringOverTension;
    private k mViewFlinger;

    static {
        COUI_DEBUG = e2.a.f8630b || Log.isLoggable(TAG, 3);
        OVER_SCROLL_TOUCH_DURATION_THRESHOLD = ViewConfiguration.getLongPressTimeout();
    }

    public COUIRecyclerView(Context context) {
        this(context, null);
    }

    public static boolean access$1300(COUIRecyclerView cOUIRecyclerView, View view, int i9) {
        h hVar = cOUIRecyclerView.mCOUIRecyclerDividerManager;
        if (hVar.f2112a) {
            hVar.f2113b.getChildAt(i9 + 1);
        }
        return true;
    }

    public static void access$300(COUIRecyclerView cOUIRecyclerView) {
        if (cOUIRecyclerView.mEnableVibrator) {
            cOUIRecyclerView.performHapticFeedback(307);
        }
    }

    private float getVelocityAlongScrollableDirection() {
        k2.d dVar;
        k2.d dVar2;
        e1 layoutManager = getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager)) {
            return 0.0f;
        }
        if (layoutManager.d() && (dVar2 = this.mOverScroller) != null) {
            return dVar2.a();
        }
        if (!layoutManager.e() || (dVar = this.mOverScroller) == null) {
            return 0.0f;
        }
        return dVar.f();
    }

    public static void l(COUIRecyclerView cOUIRecyclerView) {
        k2.a aVar = cOUIRecyclerView.mLocateHelper;
        if (aVar.f10628b != 0) {
            aVar.d();
        }
    }

    public static void m(COUIRecyclerView cOUIRecyclerView) {
        cOUIRecyclerView.mGradualStopHelper.a();
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnItemTouchListener(i1 i1Var) {
        if (this.mOnItemTouchListeners == null) {
            this.mOnItemTouchListeners = new ArrayList<>();
        }
        this.mOnItemTouchListeners.add(i1Var);
    }

    @Override // android.view.View
    public boolean awakenScrollBars() {
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar == null) {
            return super.awakenScrollBars();
        }
        cVar.a(2000L);
        return false;
    }

    public void cancelHorizontalItemAlign() {
        k2.a aVar = this.mLocateHelper;
        aVar.f10628b = 0;
        aVar.f10627a.removeOnScrollListener(aVar.f10630f);
    }

    @Override // android.view.View
    public void computeScroll() {
        k2.k kVar;
        if (this.mIsOverScrollingReverseFling) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            if (scrollX == 0 && scrollY == 0) {
                overScrollBy(-scrollX, -scrollY, scrollX, scrollY, 0, 0, 0, 0, false);
                onScrollChanged(getScrollX(), getScrollY(), scrollX, scrollY);
                this.mIsOverScrollingReverseFling = false;
                k2.k kVar2 = this.mSpringOverScroller;
                int iA = kVar2 != null ? (int) kVar2.a() : 0;
                k2.k kVar3 = this.mSpringOverScroller;
                int iF = kVar3 != null ? (int) kVar3.f() : 0;
                k2.k kVar4 = this.mSpringOverScroller;
                if (kVar4 != null) {
                    kVar4.abortAnimation();
                }
                setScrollState(0);
                fling(iA, iF);
                return;
            }
        }
        if (this.mOverScrollEnable) {
            int i9 = this.mScrollType;
            if ((i9 == 2 || i9 == 3) && (kVar = this.mSpringOverScroller) != null && kVar.computeScrollOffset()) {
                int scrollX2 = getScrollX();
                int scrollY2 = getScrollY();
                int iB = kVar.b();
                int i10 = kVar.i();
                if (scrollX2 != iB || scrollY2 != i10) {
                    int i11 = this.mOverflingDistance;
                    overScrollBy(iB - scrollX2, i10 - scrollY2, scrollX2, scrollY2, 0, 0, i11, i11, false);
                    onScrollChanged(getScrollX(), getScrollY(), scrollX2, scrollY2);
                }
                if (kVar.g()) {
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
            canvas.drawText("isOverScrolling: " + t(), getWidth() / 2.0f, (getHeight() / 2.0f) - 50.0f, this.mDebugPaint);
            canvas.drawText("X: FlingVX: " + this.mFlingVelocityX + ", ClickVX: " + this.mClickVelocityX, getWidth() / 2.0f, getHeight() / 2.0f, this.mDebugPaint);
            canvas.drawText("Y: FlingVY: " + this.mFlingVelocityY + ", ClickVY: " + this.mClickVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 50.0f, this.mDebugPaint);
            canvas.drawText("AbortVX:" + this.mDebugAbortVelocityX + ", AbortVY:" + this.mDebugAbortVelocityY, getWidth() / 2.0f, (getHeight() / 2.0f) + 100.0f, this.mDebugPaint);
        }
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.b(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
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
    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        h hVar = this.mCOUIRecyclerDividerManager;
        float f3 = 0.0f;
        if (hVar.f2112a) {
            if (motionEvent.getAction() == 0) {
                hVar.f2116g = true;
                hVar.c = (int) (motionEvent.getY() + 0.5f);
                float x = motionEvent.getX();
                float y6 = motionEvent.getY();
                COUIRecyclerView cOUIRecyclerView = hVar.f2113b;
                View viewFindChildViewUnder = cOUIRecyclerView.findChildViewUnder(x, y6);
                if (viewFindChildViewUnder == 0) {
                    hVar.f2119j = -1;
                } else {
                    if (viewFindChildViewUnder instanceof ListSelectedItemLayout ? ((ListSelectedItemLayout) viewFindChildViewUnder).f4302b : true) {
                        if (cOUIRecyclerView.getAdapter() instanceof androidx.preference.u) {
                            Preference preferenceC = ((androidx.preference.u) cOUIRecyclerView.getAdapter()).c(cOUIRecyclerView.getChildAdapterPosition(viewFindChildViewUnder));
                            if (preferenceC == null || !preferenceC.m()) {
                                hVar.f2119j = -1;
                            } else {
                                hVar.f2119j = cOUIRecyclerView.indexOfChild(viewFindChildViewUnder);
                                z10 = true;
                            }
                        } else if (!(viewFindChildViewUnder instanceof f0) || ((f0) viewFindChildViewUnder).getItemEnabled()) {
                            hVar.f2119j = cOUIRecyclerView.indexOfChild(viewFindChildViewUnder);
                            z10 = true;
                        } else {
                            hVar.f2119j = -1;
                        }
                        if (z10) {
                            hVar.b();
                            hVar.f2117h.j(hVar.f2114e);
                            hVar.f2117h.k(0.0f);
                        }
                    } else {
                        hVar.f2119j = -1;
                    }
                }
                z10 = false;
                if (z10) {
                    hVar.b();
                    hVar.f2117h.j(hVar.f2114e);
                    hVar.f2117h.k(0.0f);
                }
            } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
                hVar.c();
            } else if (motionEvent.getAction() == 2 && Math.abs(((int) (motionEvent.getY() + 0.5f)) - hVar.c) > hVar.d && hVar.f2116g) {
                hVar.c();
            }
        }
        if (motionEvent.getActionMasked() == 1 && t() && this.mScrollType == 3) {
            this.mScrollType = 2;
        }
        if (this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && t())) {
            float velocityAlongScrollableDirection = getVelocityAlongScrollableDirection();
            if (motionEvent.getActionMasked() == 0 && this.mDispatchEventVelocityThreshold >= Math.abs(velocityAlongScrollableDirection)) {
                k2.d dVar = this.mOverScroller;
                this.mAbortVelocityX = (dVar == null || dVar.a() == 0.0f) ? 0.0f : this.mFlingVelocityX;
                k2.d dVar2 = this.mOverScroller;
                if (dVar2 != null && dVar2.f() != 0.0f) {
                    f3 = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f3;
                k2.d dVar3 = this.mOverScroller;
                if (dVar3 != null) {
                    dVar3.abortAnimation();
                }
                stopScroll();
            }
        }
        if (t() && (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3)) {
            k2.k kVar = this.mSpringOverScroller;
            if (kVar != null && kVar.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0) && this.mScrollState != 0) {
                this.mScrollState = 0;
                dispatchOnScrollStateChanged(0);
            }
            if (!r(motionEvent) && this.mEnableVibrator) {
                performHapticFeedback(307);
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
        this.mSpringOverScroller.f10692j.a(z10);
        this.mCOUILocateOverScroller.f10652e.a(z10);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x029f  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:66:0x011d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v55 */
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
    public boolean fling(int i9, int i10) {
        k kVar;
        View viewA;
        int iRound;
        int iJ;
        int iE;
        int iC;
        View view;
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
            this.mScrollType = 1;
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
                k kVar2 = this.mViewFlinger;
                COUIRecyclerView cOUIRecyclerView = kVar2.f2145f;
                cOUIRecyclerView.mFlingVelocityX = iMax;
                cOUIRecyclerView.mFlingVelocityY = iMax2;
                cOUIRecyclerView.setScrollState(2);
                kVar2.f2143b = 0;
                kVar2.f2142a = 0;
                Interpolator interpolator = kVar2.c;
                Interpolator interpolator2 = RecyclerView.sQuinticInterpolator;
                if (interpolator != interpolator2) {
                    kVar2.c = interpolator2;
                    if (cOUIRecyclerView.mOverScroller != null) {
                        cOUIRecyclerView.mOverScroller.d(interpolator2);
                    }
                }
                if (cOUIRecyclerView.mOverScroller != null) {
                    cOUIRecyclerView.mOverScroller.fling(0, 0, iMax, iMax2, Integer.MIN_VALUE, CborTagType.MAX_VALUE, Integer.MIN_VALUE, CborTagType.MAX_VALUE);
                    int iH = cOUIRecyclerView.mOverScroller.h();
                    k2.d dVar = cOUIRecyclerView.mOverScroller;
                    k2.a aVar = cOUIRecyclerView.mLocateHelper;
                    e1 e1Var2 = aVar.d;
                    if (e1Var2 == null || e1Var2 != aVar.f10627a.getLayoutManager()) {
                        aVar.d = aVar.f10627a.getLayoutManager();
                    }
                    e1 e1Var3 = aVar.d;
                    int iD2 = e1Var3.D();
                    int i15 = -1;
                    if (iD2 == 0 || (viewA = aVar.a(e1Var3)) == null) {
                        kVar = kVar2;
                    } else {
                        int iJ2 = e1.J(viewA);
                        int i16 = iD2 - 1;
                        PointF pointFA = ((r1) e1Var3).a(i16);
                        if (pointFA == null) {
                            kVar = kVar2;
                        } else {
                            float f11 = 1.0f;
                            if (e1Var3.d()) {
                                androidx.emoji2.text.f fVarB = aVar.b(e1Var3);
                                int iV = e1Var3.v();
                                if (iV == 0) {
                                    kVar = kVar2;
                                } else {
                                    int i17 = 0;
                                    int i18 = Integer.MAX_VALUE;
                                    int i19 = Integer.MIN_VALUE;
                                    View view2 = null;
                                    View view3 = null;
                                    while (i17 < iV) {
                                        View viewU = e1Var3.u(i17);
                                        int i20 = iV;
                                        int iJ3 = e1.J(viewU);
                                        if (iJ3 != i15 && iJ3 != e1Var3.D() - 1 && iJ3 != 0) {
                                            if (iJ3 < i18) {
                                                i18 = iJ3;
                                                view2 = viewU;
                                            }
                                            if (iJ3 > i19) {
                                                i19 = iJ3;
                                                view3 = viewU;
                                            }
                                        }
                                        i17++;
                                        iV = i20;
                                        i15 = -1;
                                    }
                                    View view4 = view2;
                                    if (view4 == null || (view = view3) == null) {
                                        kVar = kVar2;
                                    } else {
                                        kVar = kVar2;
                                        int iMax3 = Math.max(fVarB.b(view4), fVarB.b(view)) - Math.min(fVarB.e(view4), fVarB.e(view));
                                        if (iMax3 != 0) {
                                            f11 = (iMax3 * 1.0f) / ((i19 - i18) + 1);
                                        }
                                    }
                                }
                                iRound = Math.round(iH / f11);
                                if (pointFA.x < 0.0f) {
                                    iRound = -iRound;
                                }
                            } else {
                                kVar = kVar2;
                                iRound = 0;
                            }
                            int i21 = iRound + iJ2;
                            if (i21 == iJ2 || i21 < 0 || i21 >= iD2) {
                                i15 = -1;
                            } else {
                                int i22 = aVar.f10628b;
                                if (i22 == 2) {
                                    View viewU2 = (e1.J(viewA) != 0 || e1Var3.v() == 0) ? null : e1Var3.u(e1Var3.v() - 1);
                                    if (e1.J(viewA) == i16 && e1Var3.v() != 0) {
                                        viewU2 = e1Var3.u(0);
                                    }
                                    int iL = (aVar.b(e1Var3).l() / 2) + ((e1) ((m0) aVar.b(e1Var3)).f1554b).G();
                                    if (viewU2 != null) {
                                        iJ = k2.a.c(aVar.f10629e) ? -((int) ((i21 - e1.J(viewU2)) * f11)) : (int) ((i21 - e1.J(viewU2)) * f11);
                                        iE = aVar.b(e1Var3).e(viewU2);
                                        iC = aVar.b(e1Var3).c(viewU2) / 2;
                                    } else {
                                        iJ = k2.a.c(aVar.f10629e) ? -((int) ((i21 - e1.J(viewA)) * f11)) : (int) ((i21 - e1.J(viewA)) * f11);
                                        iE = aVar.b(e1Var3).e(viewA);
                                        iC = aVar.b(e1Var3).c(viewA) / 2;
                                    }
                                    i15 = ((iC + iE) + iJ) - iL;
                                } else if (i22 == 1) {
                                    int iG = k2.a.c(aVar.f10629e) ? aVar.b(e1Var3).g() : ((e1) ((m0) aVar.b(e1Var3)).f1554b).G();
                                    int iB = k2.a.c(aVar.f10629e) ? aVar.b(e1Var3).b(viewA) : aVar.b(e1Var3).e(viewA);
                                    int i23 = (int) ((i21 - iJ2) * f11);
                                    if (k2.a.c(aVar.f10629e)) {
                                        i23 = -i23;
                                    }
                                    i15 = (iB + i23) - iG;
                                } else {
                                    i15 = -1;
                                }
                            }
                        }
                    }
                    dVar.setFinalX(i15);
                } else {
                    kVar = kVar2;
                }
                kVar.a();
                return true;
            }
        }
        return false;
    }

    public l2.c getCOUIScrollDelegate() {
        return this.mCOUIScrollBar;
    }

    @Override // l2.a
    public View getCOUIScrollableView() {
        return this;
    }

    public int getHorizontalItemAlign() {
        return this.mLocateHelper.f10628b;
    }

    public boolean getIsUseNativeOverScroll() {
        return this.mIsUseNativeOverScroll;
    }

    public k2.a getLocateHelper() {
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

    public k2.f getNativeOverScroller() {
        return this.mCOUILocateOverScroller;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public h1 getOnFlingListener() {
        return this.mOnFlingListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public int getScrollState() {
        return this.mScrollState;
    }

    public int getSnapNestedScrollOffset() {
        return computeVerticalScrollOffset();
    }

    public k getViewFlinger() {
        return this.mViewFlinger;
    }

    public void invalidateParentIfNeeded() {
        if (isHardwareAccelerated() && (getParent() instanceof View)) {
            ((View) getParent()).invalidate();
        }
    }

    public boolean isEnableFlingSpeedIncrease() {
        k2.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            return kVar.f10687e;
        }
        return false;
    }

    public boolean isSnapNestedScrollIdle() {
        return getScrollState() == 0;
    }

    public final void n() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        stopNestedScroll(0);
        setScrollState(0);
        hg.c.S(this, 0);
        hg.c.T(this, 0);
        this.mScrollType = 0;
    }

    public final boolean o(MotionEvent motionEvent) {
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

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        n();
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k2.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.f10691i = true;
        }
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.f11320a = null;
            this.mCOUIScrollBar = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0017  */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    /* JADX WARN: Code duplicated, block: B:13:0x001e  */
    /* JADX WARN: Code duplicated, block: B:15:0x0027  */
    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    /* JADX WARN: Code duplicated, block: B:19:0x0031  */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0071  */
    /* JADX WARN: Code duplicated, block: B:33:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x007b  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:53:0x0101  */
    /* JADX WARN: Code duplicated, block: B:61:0x0119  */
    /* JADX WARN: Code duplicated, block: B:62:0x011e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x012c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0133  */
    /* JADX WARN: Code duplicated, block: B:69:0x0138  */
    /* JADX WARN: Code duplicated, block: B:72:0x013d  */
    /* JADX WARN: Code duplicated, block: B:73:0x0142  */
    /* JADX WARN: Code duplicated, block: B:88:0x0192  */
    /* JADX WARN: Code duplicated, block: B:91:0x021f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Instruction removed from duplicated block: B:43:0x00b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0192, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        e1 e1Var;
        boolean zD;
        boolean zE;
        int actionMasked;
        int iMin;
        k2.d dVar;
        float fA;
        k2.d dVar2;
        float f3;
        boolean zS;
        boolean zS2;
        int i9;
        int iFindPointerIndex;
        int x;
        int y6;
        boolean z10;
        VelocityTracker velocityTracker;
        l2.c cVar = this.mCOUIScrollBar;
        boolean z11 = true;
        if (cVar != null) {
            if (!(motionEvent.getActionMasked() == 0 ? cVar.d(motionEvent) : false)) {
                if (this.mLayoutSuppressed) {
                    z11 = false;
                } else {
                    this.mInterceptingOnItemTouchListener = null;
                    if (o(motionEvent)) {
                        n();
                    } else {
                        e1Var = this.mLayout;
                        if (e1Var == null) {
                            z11 = false;
                        } else {
                            zD = e1Var.d();
                            zE = this.mLayout.e();
                            if (this.mVelocityTracker == null) {
                                this.mVelocityTracker = VelocityTracker.obtain();
                            }
                            this.mVelocityTracker.addMovement(motionEvent);
                            actionMasked = motionEvent.getActionMasked();
                            int actionIndex = motionEvent.getActionIndex();
                            AnimLevel animLevel = b3.d.f2616a;
                            iMin = Math.min(Math.max(0, actionIndex), motionEvent.getPointerCount() - 1);
                            if (actionMasked != 0) {
                                if (this.mIgnoreMotionEventTillDown) {
                                    this.mIgnoreMotionEventTillDown = false;
                                }
                                dVar = this.mOverScroller;
                                if (dVar != null) {
                                    fA = dVar.a();
                                } else {
                                    fA = 0.0f;
                                }
                                dVar2 = this.mOverScroller;
                                if (dVar2 != null) {
                                    f3 = dVar2.f();
                                } else {
                                    f3 = 0.0f;
                                }
                                zS = s(this.mFlingVelocityX, this.mAbortVelocityX);
                                zS2 = s(this.mFlingVelocityY, this.mAbortVelocityY);
                                this.mIsTouchDownWhileSlowScrolling = (Math.abs(fA) <= 0.0f && Math.abs(fA) < ((float) this.mSlowScrollThreshold) && zS) || (Math.abs(f3) > 0.0f && Math.abs(f3) < ((float) this.mSlowScrollThreshold) && zS2);
                                this.mIsTouchDownWhileOverScrolling = t();
                                this.mTouchTime = System.currentTimeMillis();
                                if (COUI_DEBUG) {
                                    this.mClickVelocityX = fA;
                                    this.mClickVelocityY = f3;
                                    this.mDebugAbortVelocityX = this.mAbortVelocityX;
                                    this.mDebugAbortVelocityY = this.mAbortVelocityY;
                                    Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fA) + ", isFastFlingX=:" + zS + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(f3) + ", isFastFlingY=:" + zS2 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                                }
                                this.mScrollPointerId = motionEvent.getPointerId(0);
                                int x2 = (int) (motionEvent.getX() + 0.5f);
                                this.mLastTouchX = x2;
                                this.mInitialTouchX = x2;
                                int y9 = (int) (motionEvent.getY() + 0.5f);
                                this.mLastTouchY = y9;
                                this.mInitialTouchY = y9;
                                if (this.mScrollState == 2) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                    setScrollState(1);
                                    stopNestedScroll(1);
                                }
                                int[] iArr = this.mNestedOffsets;
                                iArr[1] = 0;
                                iArr[0] = 0;
                                i9 = zD;
                                if (zE) {
                                    i9 = (zD ? 1 : 0) | 2;
                                }
                                startNestedScroll(i9, 0);
                                this.mSmoothScrollFlag = false;
                            } else if (actionMasked != 1) {
                                this.mVelocityTracker.clear();
                                stopNestedScroll(0);
                            } else if (actionMasked != 2) {
                                iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                                if (iFindPointerIndex < 0) {
                                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                                } else {
                                    x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                                    y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                                    if (this.mScrollState != 1) {
                                        int i10 = x - this.mInitialTouchX;
                                        int i11 = y6 - this.mInitialTouchY;
                                        if (zD) {
                                            z10 = false;
                                        } else {
                                            z10 = false;
                                        }
                                        if (zE) {
                                            this.mLastTouchY = y6;
                                            z10 = true;
                                        }
                                        if (z10) {
                                            setScrollState(1);
                                        }
                                    }
                                }
                                z11 = false;
                            } else if (actionMasked != 3) {
                                velocityTracker = this.mVelocityTracker;
                                if (velocityTracker != null) {
                                    velocityTracker.clear();
                                }
                                stopNestedScroll(0);
                                setScrollState(0);
                            } else if (actionMasked != 5) {
                                this.mScrollPointerId = motionEvent.getPointerId(iMin);
                                int x4 = (int) (motionEvent.getX(iMin) + 0.5f);
                                this.mLastTouchX = x4;
                                this.mInitialTouchX = x4;
                                int y10 = (int) (motionEvent.getY(iMin) + 0.5f);
                                this.mLastTouchY = y10;
                                this.mInitialTouchY = y10;
                                if (!this.mEnablePointerDown) {
                                    getParent().requestDisallowInterceptTouchEvent(true);
                                }
                            } else if (actionMasked == 6) {
                                v(motionEvent);
                            }
                            if (this.mScrollState != 1) {
                                z11 = false;
                            }
                        }
                    }
                }
            }
        } else if (this.mLayoutSuppressed) {
            z11 = false;
        } else {
            this.mInterceptingOnItemTouchListener = null;
            if (o(motionEvent)) {
                n();
            } else {
                e1Var = this.mLayout;
                if (e1Var == null) {
                    z11 = false;
                } else {
                    zD = e1Var.d();
                    zE = this.mLayout.e();
                    if (this.mVelocityTracker == null) {
                        this.mVelocityTracker = VelocityTracker.obtain();
                    }
                    this.mVelocityTracker.addMovement(motionEvent);
                    actionMasked = motionEvent.getActionMasked();
                    int actionIndex2 = motionEvent.getActionIndex();
                    AnimLevel animLevel2 = b3.d.f2616a;
                    iMin = Math.min(Math.max(0, actionIndex2), motionEvent.getPointerCount() - 1);
                    if (actionMasked != 0) {
                        if (this.mIgnoreMotionEventTillDown) {
                            this.mIgnoreMotionEventTillDown = false;
                        }
                        dVar = this.mOverScroller;
                        if (dVar != null) {
                            fA = dVar.a();
                        } else {
                            fA = 0.0f;
                        }
                        dVar2 = this.mOverScroller;
                        if (dVar2 != null) {
                            f3 = dVar2.f();
                        } else {
                            f3 = 0.0f;
                        }
                        zS = s(this.mFlingVelocityX, this.mAbortVelocityX);
                        zS2 = s(this.mFlingVelocityY, this.mAbortVelocityY);
                        this.mIsTouchDownWhileSlowScrolling = (Math.abs(fA) <= 0.0f && Math.abs(fA) < ((float) this.mSlowScrollThreshold) && zS) || (Math.abs(f3) > 0.0f && Math.abs(f3) < ((float) this.mSlowScrollThreshold) && zS2);
                        this.mIsTouchDownWhileOverScrolling = t();
                        this.mTouchTime = System.currentTimeMillis();
                        if (COUI_DEBUG) {
                            this.mClickVelocityX = fA;
                            this.mClickVelocityY = f3;
                            this.mDebugAbortVelocityX = this.mAbortVelocityX;
                            this.mDebugAbortVelocityY = this.mAbortVelocityY;
                            Log.d(TAG, "onInterceptTouchEvent: ACTION_DOWN, isOverScrolling=:" + this.mIsTouchDownWhileOverScrolling + ", scrollVelocityX=:" + Math.abs(fA) + ", isFastFlingX=:" + zS + ", mFlingVelocityX=:" + this.mFlingVelocityX + ", mAbortVelocityX=:" + this.mAbortVelocityX + ", scrollVelocityY=:" + Math.abs(f3) + ", isFastFlingY=:" + zS2 + ", mFlingVelocityY=:" + this.mFlingVelocityY + ", mAbortVelocityY=:" + this.mAbortVelocityY);
                        }
                        this.mScrollPointerId = motionEvent.getPointerId(0);
                        int x10 = (int) (motionEvent.getX() + 0.5f);
                        this.mLastTouchX = x10;
                        this.mInitialTouchX = x10;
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
                        i9 = zD;
                        if (zE) {
                            i9 = (zD ? 1 : 0) | 2;
                        }
                        startNestedScroll(i9, 0);
                        this.mSmoothScrollFlag = false;
                    } else if (actionMasked != 1) {
                        this.mVelocityTracker.clear();
                        stopNestedScroll(0);
                    } else if (actionMasked != 2) {
                        iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                        if (iFindPointerIndex < 0) {
                            Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                        } else {
                            x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                            y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                            if (this.mScrollState != 1) {
                                int i12 = x - this.mInitialTouchX;
                                int i13 = y6 - this.mInitialTouchY;
                                if (zD || Math.abs(i12) <= this.mTouchSlop || !p(i13, i12)) {
                                    z10 = false;
                                } else {
                                    this.mLastTouchX = x;
                                    z10 = true;
                                }
                                if (zE && Math.abs(i13) > this.mTouchSlop && p(i12, i13)) {
                                    this.mLastTouchY = y6;
                                    z10 = true;
                                }
                                if (z10) {
                                    setScrollState(1);
                                }
                            }
                        }
                        z11 = false;
                    } else if (actionMasked != 3) {
                        velocityTracker = this.mVelocityTracker;
                        if (velocityTracker != null) {
                            velocityTracker.clear();
                        }
                        stopNestedScroll(0);
                        setScrollState(0);
                    } else if (actionMasked != 5) {
                        this.mScrollPointerId = motionEvent.getPointerId(iMin);
                        int x11 = (int) (motionEvent.getX(iMin) + 0.5f);
                        this.mLastTouchX = x11;
                        this.mInitialTouchX = x11;
                        int y12 = (int) (motionEvent.getY(iMin) + 0.5f);
                        this.mLastTouchY = y12;
                        this.mInitialTouchY = y12;
                        if (!this.mEnablePointerDown) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    } else if (actionMasked == 6) {
                        v(motionEvent);
                    }
                    if (this.mScrollState != 1) {
                        z11 = false;
                    }
                }
            }
        }
        if (z11) {
            h hVar = this.mCOUIRecyclerDividerManager;
            if (hVar.f2116g) {
                hVar.c();
            }
        }
        return z11;
    }

    @Override // android.view.View
    public void onOverScrolled(int i9, int i10, boolean z10, boolean z11) {
        if (getScrollY() == i10 && getScrollX() == i9) {
            return;
        }
        if (COUI_DEBUG) {
            Log.d(TAG, "onOverScrolled: scrollX: " + i9 + " scrollY: " + i10);
        }
        if (this.mScrollType == 3) {
            i9 = (int) (re.c.e(0, i9, this.mScreenWidth) * this.mFlingRatio);
            i10 = (int) (re.c.e(0, i10, this.mScreenHeight) * this.mFlingRatio);
        }
        onScrollChanged(i9, i10, getScrollX(), getScrollY());
        hg.c.S(this, i9);
        hg.c.T(this, i10);
        invalidateParentIfNeeded();
        awakenScrollBars();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        if ((this.mOverScroller instanceof k2.c) || this.mLocateHelper == null) {
            return;
        }
        final int i13 = 1;
        post(new Runnable(this) { // from class: androidx.recyclerview.widget.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ COUIRecyclerView f2127b;

            {
                this.f2127b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i14 = i13;
                COUIRecyclerView cOUIRecyclerView = this.f2127b;
                switch (i14) {
                    case 0:
                        COUIRecyclerView.m(cOUIRecyclerView);
                        throw null;
                    default:
                        COUIRecyclerView.l(cOUIRecyclerView);
                        return;
                }
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:169:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:202:0x036f  */
    /* JADX WARN: Code duplicated, block: B:226:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:229:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:232:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x017b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v2 */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zO;
        k2.d dVar;
        k2.k kVar;
        float f3;
        float f10;
        k2.d dVar2;
        float f11;
        k2.d dVar3;
        k2.k kVar2;
        boolean z10;
        boolean z11;
        int i9;
        VelocityTracker velocityTracker;
        boolean z12;
        boolean z13;
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar != null && cVar.d(motionEvent)) {
            return true;
        }
        int i10 = 0;
        if (this.mLayoutSuppressed || this.mIgnoreMotionEventTillDown) {
            return false;
        }
        i1 i1Var = this.mInterceptingOnItemTouchListener;
        if (i1Var == null) {
            zO = motionEvent.getAction() == 0 ? false : o(motionEvent);
        } else {
            ((x) i1Var).g(motionEvent);
            int action = motionEvent.getAction();
            if (action == 3 || action == 1) {
                this.mInterceptingOnItemTouchListener = null;
            }
            zO = true;
        }
        if (zO) {
            n();
            return true;
        }
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            return false;
        }
        int iD = e1Var.d();
        boolean zE = this.mLayout.e();
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        AnimLevel animLevel = b3.d.f2616a;
        int iMin = Math.min(Math.max(0, actionIndex), motionEvent.getPointerCount() - 1);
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
                float f12 = iD != 0 ? -this.mVelocityTracker.getXVelocity(this.mScrollPointerId) : 0.0f;
                float f13 = zE ? -this.mVelocityTracker.getYVelocity(this.mScrollPointerId) : 0.0f;
                boolean zT = t();
                boolean z14 = this.mItemClickableWhileSlowScrolling && this.mIsTouchDownWhileSlowScrolling;
                boolean z15 = this.mItemClickableWhileOverScrolling && this.mIsTouchDownWhileOverScrolling && zT;
                if ((z14 || z15) && r(motionEvent)) {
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
                if (zT) {
                    if (this.mOverScroller == null || Math.abs(f12) <= 6000.0f) {
                        z12 = false;
                    } else {
                        this.mOverScroller.e(f12);
                        if (getScrollX() * f12 < 0.0f) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                    }
                    if (this.mOverScroller != null && Math.abs(f13) > 6000.0f) {
                        this.mOverScroller.j(f13);
                        if (getScrollY() * f13 < 0.0f) {
                            z12 = true;
                        }
                    }
                    if (z12) {
                        this.mIsOverScrollingReverseFling = true;
                        k2.k kVar3 = this.mSpringOverScroller;
                        if (kVar3 != null) {
                            kVar3.k(getScrollX(), getScrollY(), (int) f12, (int) f13);
                        }
                        if (this.mScrollState != 0) {
                            this.mScrollState = 0;
                            dispatchOnScrollStateChanged(0);
                        }
                    } else {
                        k2.k kVar4 = this.mSpringOverScroller;
                        if (kVar4 != null && kVar4.springBack(getScrollX(), getScrollY(), 0, 0, 0, 0) && this.mScrollState != 0) {
                            this.mScrollState = 0;
                            dispatchOnScrollStateChanged(0);
                        }
                    }
                    postInvalidateOnAnimation();
                } else {
                    if ((f12 == 0.0f && f13 == 0.0f) || !fling((int) f12, (int) f13)) {
                        k2.k unused = this.mViewFlinger.f2145f.mSpringOverScroller;
                        i9 = 0;
                        setScrollState(0);
                    }
                    velocityTracker = this.mVelocityTracker;
                    if (velocityTracker != null) {
                        velocityTracker.clear();
                    }
                    stopNestedScroll(i9);
                    z10 = z11;
                }
                i9 = 0;
                velocityTracker = this.mVelocityTracker;
                if (velocityTracker != null) {
                    velocityTracker.clear();
                }
                stopNestedScroll(i9);
                z10 = z11;
            } else if (actionMasked == 2) {
                k2.d dVar4 = this.mOverScroller;
                if ((dVar4 instanceof k2.k) && this.mEnableOptimizedScroll) {
                    ((k2.k) dVar4).n();
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.mScrollPointerId);
                if (iFindPointerIndex < 0) {
                    Log.e(TAG, "Error processing scroll; pointer index for id " + this.mScrollPointerId + " not found. Did any MotionEvents get skipped?");
                    motionEventObtain.recycle();
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y6 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int i11 = this.mLastTouchX - x;
                int i12 = this.mLastTouchY - y6;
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
                    this.mLastTouchX = x - iArr9[0];
                    this.mLastTouchY = y6 - iArr9[1];
                    if (this.mOverScrollEnable) {
                        this.mScrollType = 0;
                    }
                    if (scrollByInternal(iD != 0 ? i11 : 0, zE ? i12 : 0, motionEventObtain) || (u() && disallowInterceptWhenIsOverScrolling())) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    b0 b0Var = this.mGapWorker;
                    if (b0Var != null && (i11 != 0 || i12 != 0)) {
                        b0Var.a(this, i11, i12);
                    }
                }
            } else if (actionMasked == 3) {
                k2.k kVar5 = this.mSpringOverScroller;
                if (kVar5 != null) {
                    kVar5.f10691i = true;
                }
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.clear();
                }
                stopNestedScroll(0);
                setScrollState(0);
            } else if (actionMasked == 5) {
                this.mScrollPointerId = motionEvent.getPointerId(iMin);
                int x2 = (int) (motionEvent.getX(iMin) + 0.5f);
                this.mLastTouchX = x2;
                this.mInitialTouchX = x2;
                int y9 = (int) (motionEvent.getY(iMin) + 0.5f);
                this.mLastTouchY = y9;
                this.mInitialTouchY = y9;
            } else if (actionMasked == 6) {
                v(motionEvent);
            }
            if (!z10 && !this.mOverScrollEnable) {
                this.mVelocityTracker.addMovement(motionEventObtain);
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
        if (this.mOverScrollEnable && (((dVar = this.mOverScroller) != null && !dVar.g()) || ((kVar = this.mSpringOverScroller) != null && !kVar.g()))) {
            k2.d dVar5 = this.mOverScroller;
            if (dVar5 != null) {
                f3 = 0.0f;
                if (dVar5.a() != 0.0f) {
                    f10 = this.mFlingVelocityX;
                }
                this.mAbortVelocityX = f10;
                dVar2 = this.mOverScroller;
                if (dVar2 != null || dVar2.f() == f3) {
                    f11 = f3;
                } else {
                    f11 = this.mFlingVelocityY;
                }
                this.mAbortVelocityY = f11;
                dVar3 = this.mOverScroller;
                if (dVar3 != null) {
                    dVar3.abortAnimation();
                }
                kVar2 = this.mSpringOverScroller;
                if (kVar2 != null) {
                    kVar2.abortAnimation();
                }
            } else {
                f3 = 0.0f;
            }
            f10 = f3;
            this.mAbortVelocityX = f10;
            dVar2 = this.mOverScroller;
            if (dVar2 != null) {
                f11 = f3;
            } else {
                f11 = f3;
            }
            this.mAbortVelocityY = f11;
            dVar3 = this.mOverScroller;
            if (dVar3 != null) {
                dVar3.abortAnimation();
            }
            kVar2 = this.mSpringOverScroller;
            if (kVar2 != null) {
                kVar2.abortAnimation();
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

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i9) {
        super.onVisibilityChanged(view, i9);
        if (i9 != 0) {
            n();
            k2.k kVar = this.mSpringOverScroller;
            if (kVar != null) {
                kVar.abortAnimation();
            }
        }
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar != null) {
            cVar.e(i9);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i9) {
        super.onWindowVisibilityChanged(i9);
        l2.c cVar = this.mCOUIScrollBar;
        if (cVar == null || i9 != 0) {
            return;
        }
        cVar.c();
    }

    @Override // android.view.View
    public boolean overScrollBy(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z10) {
        int i17 = i9 + i11;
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

    public final boolean p(float f3, float f10) {
        return !(this.mEnableDispatchEventWhileScrolling || (this.mEnableDispatchEventWhileOverScrolling && t())) || f3 == 0.0f || ((double) Math.abs(f10 / f3)) > Math.tan(((double) this.mEventFilterAngle) * DEGREE_TO_ARC_CONSTANT);
    }

    public final void q(Context context) {
        if (this.mOverScroller == null) {
            this.mVerticalSpringOverTension = VERTICAL_SPRING_BACK_TENSION_MULTIPLE;
            this.mSpringOverScroller = new k2.k(context);
            k2.f fVar = new k2.f(context, null);
            fVar.f10650a = new k2.e(context);
            fVar.f10651b = new k2.e(context);
            fVar.c = k2.f.f10649f;
            fVar.f10652e = new u8.a(false);
            this.mCOUILocateOverScroller = fVar;
            enableFrameRate(true);
            setIsUseNativeOverScroll(false);
            setEnableFlingSpeedIncrease(this.mEnableFlingSpeedIncrease);
        }
    }

    public final boolean r(MotionEvent motionEvent) {
        int x = (int) (motionEvent.getX() - this.mInitialTouchX);
        int y6 = (int) (motionEvent.getY() - this.mInitialTouchY);
        int iSqrt = (int) Math.sqrt((y6 * y6) + (x * x));
        long jCurrentTimeMillis = System.currentTimeMillis() - this.mTouchTime;
        if (COUI_DEBUG) {
            Log.d(TAG, "onTouchEvent: ACTION_UP. touchDuration = " + jCurrentTimeMillis + ", offset = " + iSqrt);
        }
        return jCurrentTimeMillis < ((long) OVER_SCROLL_TOUCH_DURATION_THRESHOLD) && iSqrt < 10;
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
    public void removeOnItemTouchListener(i1 i1Var) {
        this.mOnItemTouchListeners.remove(i1Var);
        if (this.mInterceptingOnItemTouchListener == i1Var) {
            this.mInterceptingOnItemTouchListener = null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.mOnItemTouchListeners.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.mOnItemTouchListeners.get(i9).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    public final boolean s(float f3, float f10) {
        return !this.mAvoidAccidentalTouch || Math.abs(f3) > this.mFastFlingVelocity || Math.abs(f10) > this.mFastFlingVelocity;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
            scrollByInternal(i9, i10, null);
        }
    }

    public boolean scrollByInternal(int i9, int i10, MotionEvent motionEvent) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        consumePendingUpdateOperations();
        if (this.mAdapter == null || (i9 == 0 && i10 == 0)) {
            i11 = 0;
            i12 = 0;
            i13 = 0;
            i14 = 0;
        } else {
            if (!this.mOverScrollEnable || ((getScrollY() >= 0 || i10 <= 0) && ((getScrollY() <= 0 || i10 >= 0) && ((getScrollX() >= 0 || i9 <= 0) && (getScrollX() <= 0 || i9 >= 0))))) {
                int[] iArr = this.mReusableIntPair;
                iArr[0] = 0;
                iArr[1] = 0;
                scrollStep(i9, i10, iArr);
                int[] iArr2 = this.mReusableIntPair;
                i15 = iArr2[0];
                i16 = iArr2[1];
                i17 = i9 - i15;
                i18 = i10 - i16;
            } else {
                i16 = 0;
                i15 = 0;
                i17 = 0;
                i18 = 0;
            }
            if (COUI_DEBUG) {
                StringBuilder sbT = androidx.view.e.t("scrollByInternal: y: ", i10, " consumedY: ", i16, " unconsumedY: ");
                sbT.append(i18);
                Log.d(TAG, sbT.toString());
            }
            i11 = i16;
            i12 = i15;
            i13 = i17;
            i14 = i18;
        }
        if (!this.mItemDecorations.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.mReusableIntPair;
        iArr3[0] = 0;
        iArr3[1] = 0;
        dispatchNestedScroll(i12, i11, i13, i14, this.mScrollOffset, 0, iArr3);
        int[] iArr4 = this.mReusableIntPair;
        int i19 = i13 - iArr4[0];
        int i20 = i14 - iArr4[1];
        int i21 = this.mLastTouchX;
        int[] iArr5 = this.mScrollOffset;
        int i22 = iArr5[0];
        this.mLastTouchX = i21 - i22;
        int i23 = this.mLastTouchY;
        int i24 = iArr5[1];
        this.mLastTouchY = i23 - i24;
        if (motionEvent != null) {
            motionEvent.offsetLocation(i22, i24);
        }
        int[] iArr6 = this.mNestedOffsets;
        int i25 = iArr6[0];
        int[] iArr7 = this.mScrollOffset;
        iArr6[0] = i25 + iArr7[0];
        iArr6[1] = iArr6[1] + iArr7[1];
        if (getOverScrollMode() != 2 && motionEvent != null && this.mOverScrollEnable && (a.a.E(motionEvent, Message.MESSAGE_APP) || a.a.E(motionEvent, 8194))) {
            if (i20 != 0 || i19 != 0) {
                this.mScrollType = 2;
            }
            if (Math.abs(i20) == 0 && Math.abs(i11) < 2 && Math.abs(i10) < 2 && Math.abs(getScrollY()) > 2) {
                this.mScrollType = 2;
            }
            if (i20 == 0 && i11 == 0 && Math.abs(i10) > 2) {
                this.mScrollType = 2;
            }
            if (Math.abs(i19) == 0 && Math.abs(i12) < 2 && Math.abs(i9) < 2 && Math.abs(getScrollX()) > 2) {
                this.mScrollType = 2;
            }
            if (i19 == 0 && i12 == 0 && Math.abs(i9) > 2) {
                this.mScrollType = 2;
            }
            if (this.mFixScrollTypeForOverScrolling && (getScrollX() != 0 || getScrollY() != 0)) {
                this.mScrollType = 2;
            }
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int iF = (int) (re.c.f(i20, scrollY, this.mOverscrollDistance) * this.mFlingRatio);
            int iF2 = (int) (re.c.f(i19, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            if ((scrollY < 0 && i10 > 0) || (scrollY > 0 && i10 < 0)) {
                iF = (int) (re.c.f(i10, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            int i26 = iF;
            if ((scrollX < 0 && i9 > 0) || (scrollX > 0 && i9 < 0)) {
                iF2 = (int) (re.c.f(i9, scrollX, this.mOverscrollDistance) * this.mFlingRatio);
            }
            if (i26 != 0 || iF2 != 0) {
                int i27 = this.mOverscrollDistance;
                overScrollBy(iF2, i26, scrollX, scrollY, 0, 0, i27, i27, true);
            }
        }
        if (i12 != 0 || i11 != 0) {
            dispatchOnScrolled(i12, i11);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (i12 == 0 && i11 == 0) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void scrollToPosition(int i9) {
        n();
        super.scrollToPosition(i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(t0 t0Var) {
        super.setAdapter(t0Var);
    }

    public void setAvoidAccidentalTouch(boolean z10) {
        this.mAvoidAccidentalTouch = z10;
    }

    public void setCustomTouchSlop(int i9) {
        Log.w(TAG, "setTouchSlop: set touchSlop from " + this.mTouchSlop + " to " + i9);
        this.mTouchSlop = i9;
    }

    public void setDispatchEventWhileOverScrolling(boolean z10) {
        this.mEnableDispatchEventWhileOverScrolling = z10;
    }

    public void setDispatchEventWhileScrolling(boolean z10) {
        this.mEnableDispatchEventWhileScrolling = z10;
    }

    public void setDispatchEventWhileScrollingThreshold(int i9) {
        this.mDispatchEventVelocityThreshold = i9;
    }

    public void setEnableFlingSpeedIncrease(boolean z10) {
        k2.k kVar = this.mSpringOverScroller;
        if (kVar == null || kVar.f10687e == z10) {
            return;
        }
        kVar.f10687e = z10;
        kVar.f10689g = 0L;
        kVar.f10688f = 0;
        kVar.f10690h = 1.0f;
    }

    public void setEnablePointerDownAction(boolean z10) {
        this.mEnablePointerDown = z10;
    }

    public void setEnableVibrator(boolean z10) {
        this.mEnableVibrator = z10;
    }

    public void setEventFilterTangent(float f3) {
        this.mEventFilterAngle = f3;
    }

    public void setFastFlingThreshold(float f3) {
        this.mFastFlingVelocity = Math.max(f3, 0.0f);
    }

    public void setFlingRatio(float f3) {
        this.mFlingRatio = f3;
    }

    public void setHorizontalFlingDurationRatio(float f3) {
        k2.f fVar = this.mCOUILocateOverScroller;
        fVar.f10650a.f10640i = f3;
        fVar.f10651b.f10640i = f3;
    }

    public void setHorizontalFlingFriction(float f3) {
        k2.f fVar = this.mCOUILocateOverScroller;
        if (fVar != null) {
            fVar.f10650a.f10646o = f3;
            fVar.f10651b.f10646o = f3;
        }
    }

    public void setHorizontalFlingVelocityRatio(float f3) {
        k2.f fVar = this.mCOUILocateOverScroller;
        fVar.f10650a.f10641j = f3;
        fVar.f10651b.f10641j = f3;
    }

    public void setHorizontalItemAlign(int i9) {
        if (getLayoutManager() != null && (getLayoutManager() instanceof LinearLayoutManager) && ((LinearLayoutManager) getLayoutManager()).f1989p == 0) {
            setIsUseNativeOverScroll(true);
            k2.a aVar = this.mLocateHelper;
            aVar.f10628b = i9;
            aVar.f10627a.addOnScrollListener(aVar.f10630f);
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
    public void setLayoutManager(e1 e1Var) {
        super.setLayoutManager(e1Var);
        if (e1Var == null || this.mSpringOverScroller == null) {
            return;
        }
        if (e1Var.d()) {
            this.mSpringOverScroller.m(HORIZONTAL_SPRING_BACK_TENSION_MULTIPLE);
        } else {
            this.mSpringOverScroller.m(this.mVerticalSpringOverTension);
        }
    }

    public void setNativeOverScroller(k2.f fVar) {
        this.mCOUILocateOverScroller = fVar;
        if (this.mIsUseNativeOverScroll) {
            this.mOverScroller = fVar;
        }
    }

    public void setNewCOUIScrollDelegate(l2.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("setNewCOUIScrollDelegate must NOT be NULL.");
        }
        this.mCOUIScrollBar = cVar;
        cVar.c();
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setOnFlingListener(h1 h1Var) {
        this.mOnFlingListener = h1Var;
    }

    public void setOverScrollEnable(boolean z10) {
        this.mOverScrollEnable = z10;
    }

    public void setOverScrollingFixed(boolean z10) {
        this.mFixScrollTypeForOverScrolling = z10;
    }

    public void setPressHideDivider(boolean z10) {
        this.mCOUIRecyclerDividerManager.d(z10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setScrollState(int i9) {
        s1 s1Var;
        if (i9 == this.mScrollState) {
            return;
        }
        this.mScrollState = i9;
        if (i9 != 2) {
            if (this.mViewFlinger == null) {
                this.mViewFlinger = new k(this);
            }
            this.mViewFlinger.c();
            e1 e1Var = this.mLayout;
            if (e1Var != null && (s1Var = e1Var.f2082e) != null) {
                s1Var.o();
            }
        }
        super.setScrollState(i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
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

    public void setSlowScrollThreshold(int i9) {
        Log.d(TAG, "Slow scroll threshold set to " + i9);
        this.mSlowScrollThreshold = i9;
    }

    public void setSpringBackFriction(float f3) {
        k2.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.getClass();
            synchronized (k2.k.class) {
                k2.k.f10682l = f3;
            }
        }
    }

    public void setSpringBackTension(float f3) {
        this.mVerticalSpringOverTension = f3;
        k2.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.m(f3);
        }
    }

    public void setSpringOverScrollerDebug(boolean z10) {
        k2.k kVar = this.mSpringOverScroller;
        if (kVar != null) {
            kVar.getClass();
            k2.k.f10683m = z10;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i9, int i10) {
        smoothScrollBy(i9, i10, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollToPosition(int i9) {
        n();
        super.smoothScrollToPosition(i9);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void stopScroll() {
        s1 s1Var;
        super.stopScroll();
        setScrollState(0);
        if (this.mViewFlinger == null) {
            this.mViewFlinger = new k(this);
        }
        this.mViewFlinger.c();
        e1 e1Var = this.mLayout;
        if (e1Var == null || (s1Var = e1Var.f2082e) == null) {
            return;
        }
        s1Var.o();
    }

    @Override // l2.a
    public int superComputeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override // l2.a
    public int superComputeVerticalScrollOffset() {
        return super.computeVerticalScrollOffset();
    }

    @Override // l2.a
    public int superComputeVerticalScrollRange() {
        return super.computeVerticalScrollRange();
    }

    @Override // l2.a
    public void superOnTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
    }

    public final boolean t() {
        int i9;
        return this.mOverScrollEnable && ((i9 = this.mScrollType) == 2 || i9 == 3) && u();
    }

    public final boolean u() {
        e1 e1Var = this.mLayout;
        if (e1Var == null) {
            return false;
        }
        if (e1Var.e() && this.mLayout.d()) {
            return (getScrollY() == 0 || getScrollX() == 0) ? false : true;
        }
        if (this.mLayout.e()) {
            return getScrollY() != 0;
        }
        return this.mLayout.d() && getScrollX() != 0;
    }

    public final void v(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        AnimLevel animLevel = b3.d.f2616a;
        int iMin = Math.min(Math.max(0, actionIndex), motionEvent.getPointerCount() - 1);
        if (motionEvent.getPointerId(iMin) == this.mScrollPointerId) {
            int i9 = iMin == 0 ? 1 : 0;
            this.mScrollPointerId = motionEvent.getPointerId(i9);
            int x = (int) (motionEvent.getX(i9) + 0.5f);
            this.mLastTouchX = x;
            this.mInitialTouchX = x;
            int y6 = (int) (motionEvent.getY(i9) + 0.5f);
            this.mLastTouchY = y6;
            this.mInitialTouchY = y6;
        }
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i9, int i10, Interpolator interpolator) {
        smoothScrollBy(i9, i10, interpolator, Integer.MIN_VALUE);
    }

    public COUIRecyclerView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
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
            this.mStyle = i9;
        }
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUIRecyclerView, i9, 0);
            this.mScrollbars = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIRecyclerView_couiScrollbars, 0);
            this.mScrollbarsSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIRecyclerView_couiScrollbarSize, 0);
            this.mScrollbarThumbVertical = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIRecyclerView_couiScrollbarThumbVertical);
            this.mEnableVibrator = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIRecyclerView_couiRecyclerViewEnableVibrator, true);
            typedArrayObtainStyledAttributes.recycle();
        }
        if (this.mViewFlinger == null) {
            this.mViewFlinger = new k(this);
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
        q(context);
        k2.a aVar = new k2.a();
        aVar.f10628b = 0;
        aVar.f10630f = new z1(aVar, 1);
        this.mLocateHelper = aVar;
        aVar.f10627a = this;
        aVar.f10629e = getContext();
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.mScreenWidth = displayMetrics.widthPixels;
        this.mScreenHeight = displayMetrics.heightPixels;
        int i11 = this.mTouchSlop;
        h hVar = new h();
        hVar.f2119j = -1;
        hVar.f2113b = this;
        hVar.d = i11;
        hVar.d(true);
        this.mCOUIRecyclerDividerManager = hVar;
        if (this.mScrollbars == 512) {
            int dimensionPixelSize = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_wight);
            int dimensionPixelSize2 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_min_height);
            int dimensionPixelSize3 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_top);
            int dimensionPixelSize4 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_margin_bottom);
            int dimensionPixelSize5 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_default_inset);
            int dimensionPixelSize6 = getCOUIScrollableView().getContext().getResources().getDimensionPixelSize(R$dimen.coui_scrollbar_drawable_pressed_inset);
            Context context2 = getCOUIScrollableView().getContext();
            int i12 = R$color.coui_scrollbar_color;
            int iA = r.d.a(context2, i12);
            int iA2 = r.d.a(getCOUIScrollableView().getContext(), i12);
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iA2);
            float f3 = dimensionPixelSize / 2.0f;
            gradientDrawable.setCornerRadius(f3);
            stateListDrawable.addState(l2.c.f11318k, new InsetDrawable((Drawable) gradientDrawable, dimensionPixelSize6, dimensionPixelSize3, dimensionPixelSize6, dimensionPixelSize4));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setColor(iA);
            gradientDrawable2.setCornerRadius(f3);
            stateListDrawable.addState(l2.c.f11319l, new InsetDrawable((Drawable) gradientDrawable2, dimensionPixelSize5, dimensionPixelSize3, dimensionPixelSize5, dimensionPixelSize4));
            l2.c cVar = new l2.c(this, dimensionPixelSize, dimensionPixelSize2, stateListDrawable);
            this.mCOUIScrollBar = cVar;
            int i13 = this.mScrollbarsSize;
            if (i13 != 0) {
                Rect rect = cVar.c;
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
    public void smoothScrollBy(int i9, int i10, Interpolator interpolator, int i11) {
        smoothScrollBy(i9, i10, interpolator, i11, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void smoothScrollBy(int i9, int i10, Interpolator interpolator, int i11, boolean z10) {
        if (t()) {
            n();
        }
        this.mSmoothScrollFlag = true;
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
        this.mScrollType = 0;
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
}
