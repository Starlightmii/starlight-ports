package com.coui.appcompat.panel;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.google.android.material.bottomsheet.n;
import com.oplus.dynamicframerate.AnimationVelocityCalculator;
import com.oplus.dynamicframerate.DynamicFrameRateManager;
import com.oplus.wrapper.view.ViewTreeObserver;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$id;
import com.support.panel.R$attr;
import com.support.panel.R$bool;
import com.support.panel.R$color;
import com.support.panel.R$drawable;
import com.support.panel.R$integer;
import com.support.panel.R$layout;
import com.support.panel.R$style;
import com.support.panel.R$styleable;
import i0.g0;
import i0.i1;
import i0.o0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import q0.e;
import q0.i;
import q0.j;
import u3.l;
import y3.f;
import y3.g;
import y3.h;

/* JADX INFO: loaded from: classes.dex */
public class COUIBottomSheetDialog extends n implements e, q0.d, l {
    private static final float ALPHA_OPAQUE = 1.0f;
    private static final float ALPHA_TRANSPARENT = 0.0f;
    private static final int ANIMATION_TYPE_DIALOG_ALPHA = 8;
    public static final int ANIMATION_TYPE_ID = 10101;
    private static final int ANIMATION_TYPE_OUTSIDE_ALPHA = 2;
    private static final int ANIMATION_TYPE_SCALE = 4;
    private static final int ANIMATION_TYPE_TRANSLATION = 1;
    private static final boolean DEBUG;
    private static final float DEFAULT_ALPHA_HIDE_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION = 183.0f;
    private static final float DEFAULT_ALPHA_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_HIDE_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_CENTER_SHOW_SPRING_RESPONSE = 0.25f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_DISMISS = 10.0f;
    private static final float DEFAULT_MINIMUM_VISIBLE_CHANGE_SHOW = 1.0f;
    private static final int DEFAULT_MOVE_PX = 1;
    private static final float DEFAULT_SPRING_DAMPING_RATIO = 0.7f;
    private static final int DEFAULT_SPRING_FACTOR = 10000;
    private static final float DEFAULT_SPRING_STIFFNESS = 200.0f;
    private static final float DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION = 333.0f;
    static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_LARGE = 0.37f;
    static final float DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_SMALL = 0.18f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_LARGE = 0.45f;
    private static final float DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_SMALL = 0.25f;
    private static final float DEFAULT_TRANSLATION_SPRING_BOUNCE = 0.0f;
    private static final float DIALOG_SHOW_SCALE_DELTA = 0.2f;
    private static final float DIALOG_SHOW_SCALE_START = 0.8f;
    private static final Interpolator DISMISS_ALPHA_ANIM_INTERPOLATOR;
    private static final float ELEVATION_VALUE = 24.0f;
    private static final int FINAL_POSITION = 100;
    private static final float FIRST_TIER_ALPHA = 0.75f;
    private static final float FLOAT_ONE = 1.0f;
    private static final float FLOAT_POINT_FIVE = 0.5f;
    private static final int HUNDRED = 100;
    private static final int INT_TWO = 2;
    private static final float MAX_ALPHA = 255.0f;
    private static final long NAV_COLOR_ANIM_DURATION = 200;
    private static final float NO_ELEVATION_VALUE = 0.0f;
    private static final Interpolator OUTSIDE_ALPHA_ANIM_INTERPOLATOR;
    private static final float PHYSICS_UNSET = Float.MIN_VALUE;
    private static final float PULL_UP_FRICTION = 0.8f;
    private static final int PULL_UP_REBOUND_BOUNCINESS = 6;
    private static final int PULL_UP_REBOUND_SPEED = 42;
    private static final int SDK_SUB_VERSION_FOR_COMPUTE = 10;
    private static final int SDK_SUB_VERSION_FOR_FRAME_RATE = 10;
    private static final int SDK_VERSION_FOR_COMPUTE = 34;
    private static final float SECOND_TIER_ALPHA = 0.5f;
    private static final int SHADOW_EDGE_CORNER_TYPE = 2;
    private static final float SHADOW_EDGE_FADE_ALPHA_IN_DARK = 0.2f;
    private static final float SHADOW_EDGE_FADE_ALPHA_IN_LIGHT = 1.0f;
    private static final float SHADOW_EDGE_FADE_ALPHA_OUT_DARK = 0.2f;
    private static final float SHADOW_EDGE_FADE_ALPHA_OUT_LIGHT = 1.0f;
    private static final float SHADOW_EDGE_FADE_WIDTH_SCALE = 1.0f;
    private static final float SHADOW_EDGE_LINE_ALPHA_DARK = 0.4f;
    private static final float SHADOW_EDGE_LINE_ALPHA_LIGHT = 1.0f;
    private static final float SHADOW_EDGE_LINE_ANGLE = 0.0f;
    private static final float SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN = 167.0f;
    private static final Interpolator SHOW_HEIGHT_ANIM_INTERPOLATOR;
    private static final float SPRING_ANIM_CONTENT_CHANGE_BOUNCE = 0.0f;
    private static final float SPRING_ANIM_CONTENT_CHANGE_MINIMUM_VISIBLE_CHANGE = 95.0f;
    private static final float SPRING_ANIM_CONTENT_CHANGE_RESPONSE = 0.4f;
    private static final String STATE_FOCUS_CHANGES = "state_focus_changes";
    private static final String STATE_LAST_STATIC_CHANGES = "last_static_state";
    private static final String TAG = "COUIBottomSheetDialog";
    private static final float THIRD_TIER_ALPHA = 0.25f;
    private static final double THREE_POINT_EIGHT = 3.8d;
    private static final double TWENTY = 20.0d;
    private static final int UNSET_SIZE = -1;
    private static final double ZERO = 0.0d;
    protected boolean isLargeScreenLimitMaxSize;
    private int mADFRFeatureType;
    private WeakReference<Activity> mActivityWeakReference;
    private ViewGroup mAdjustLayout;
    private boolean mAdjustResizeEnable;
    private COUIPanelAdjustResizeHelper mAdjustResizeHelper;
    private h mAlphaSpringAnimation;
    private y3.e mAlphaSpringEndListener;
    private f mAlphaSpringUpdateListener;
    private View mAnchorView;
    private int mAnimationFlag;
    private OnAnimationListener mAnimationListener;
    private float mAppearDampingRatio;
    private i mAppearSpringAnim;
    private j mAppearSpringForce;
    private float mAppearStiffness;
    private WindowInsets mApplyWindowInsets;
    private v5.c mBackgroundBlurBuilder;
    private float[] mBlendColorDark;
    private float[] mBlendColorLight;
    private int mBlurRadius;
    private v5.b mBlurryStateChangeListener;
    private View mBottomSheetDialogAlphaView;
    private BottomSheetDialogAnimatorListener mBottomSheetDialogAnimatorListener;
    private boolean mCanPerformHapticFeedback;
    private boolean mCanPullUp;
    private boolean mCancelable;
    private boolean mCanceledOnTouchOutside;
    private int mColorMask;
    private ComponentCallbacks mComponentCallbacks;
    private Configuration mConfiguration;
    private IgnoreWindowInsetsFrameLayout mContainerFrameLayout;
    private View mContentView;
    private View mCoordinatorLayout;
    protected int mCoordinatorLayoutMinInsetsTop;
    private int mCoordinatorLayoutPaddingExtra;
    private int mCornerRadius;
    private boolean mCouiPanelEdgeToEdgeEnable;
    private float mCurrentOutSideAlphaStateHidden;
    private float mCurrentOutSideAlphaStateShow;
    private float mCurrentOutsideAlpha;
    private float mCurrentParentViewTranslationY;
    private int mCurrentSpringTotalOffset;
    private int mDefaultPaddingBottom;
    private COUIPanelPercentFrameLayout mDesignBottomSheetFrameLayout;
    private DialogOffsetListener mDialogOffsetListener;
    private a6.d mDisableFastCloseFeedbackSpring;
    private boolean mDisableSubExpand;
    protected COUIPanelContentLayout mDraggableConstraintLayout;
    private float mEndValueOfTranslateAnimation;
    private View mFeedBackView;

    @Deprecated
    private int mFinalNavColorAfterDismiss;
    private boolean mFirstShowCollapsed;
    private Boolean mFocusChange;
    private boolean mFrameRate;
    private boolean mGlobalDrag;
    private GradientDrawable mGradientDrawable;
    private boolean mHandleViewHasPressAnim;
    private int mHideDragViewHeight;
    private InputMethodManager mInputMethodManager;
    private boolean mIsAnimationInFirst;
    private boolean mIsAppearSpringAnimStared;
    private boolean mIsDraggable;
    private boolean mIsEntering;

    @Deprecated
    private boolean mIsExecuteNavColorAnimAfterDismiss;
    private boolean mIsExecutingDismissAnim;
    private boolean mIsFullScreenInTinyScreen;
    private boolean mIsGestureNavigation;
    private boolean mIsHandlePanel;
    private boolean mIsInTinyScreen;
    private boolean mIsInWindowFloatingMode;
    private boolean mIsInterruptingAnim;
    private boolean mIsNeedOutsideViewAnim;
    private boolean mIsNeedShowKeyboard;
    private boolean mIsRevertAnimationFromSettlingAnimation;
    private boolean mIsShowInDialogFragment;
    private boolean mIsShowInMaxHeight;
    private boolean mIsVSdk;
    private int mLastStaticState;
    private float[] mMixColorDark;
    private float[] mMixColorLight;
    private int mNavColor;
    private View mNavigationCustomView;
    private ViewTreeObserver.OnComputeInternalInsetsListener mOSDKComputeListener;
    private ViewTreeObserver mOSDKViewTreeObserver;
    private View.OnAttachStateChangeListener mOnAttatchStateChangeListener;
    private OnBackInvokedCallback mOnBackInvokedCallback;
    private OnBackInvokedLocalListener mOnBackInvokedLocalListener;
    private android.view.ViewTreeObserver.OnPreDrawListener mOnPreDrawListener;
    private int mOriginWidth;
    private View.OnTouchListener mOutSideViewTouchListener;
    private View mOutsideView;
    private float mOutsideViewBackgroundAlpha;
    private Drawable mPanelBackground;
    private int mPanelBackgroundTintColor;
    private COUIPanelBarView mPanelBarView;
    private Drawable mPanelDragViewDrawable;
    private int mPanelDragViewDrawableTintColor;
    private int mPanelHeight;
    private int mPanelPaddingBottom;
    private COUIPanelPullUpListener mPanelPullUpListener;
    private float mPanelRatio;
    private a6.d mPanelSpringBackAnim;
    private AnimatorSet mPanelViewTranslationAnimationSet;
    private int mPanelWidth;
    private int mParentViewPaddingBottom;
    private int mPeekHeight;
    private float mPhysicsDampingRatio;
    private float mPhysicsFrequency;
    private int mPreferWidth;
    private WindowInsets mProgressWindowInsets;
    private int mPullUpMaxOffset;
    private COUIBottomSheetBehavior.PullUpToDismissPanelListener mPullUpToDismissPanelListener;
    private View mPulledUpView;
    private boolean mRegisterConfigurationChangeCallBack;
    private h5.a mShadowEdgeDrawable;
    private boolean mShouldRegisterWindowInsetsListener;
    private boolean mSkipCollapsed;
    private int mSnapStartBottom;
    private y3.i mSpringForceAlpha;
    private y3.i mSpringForceTranslationAndScale;
    private float mStartValueOfTranslateAnimation;
    private int mStatusBarHeight;
    private boolean mSupportExitBlockingAnimation;
    private final Rect mTemtRect;
    private float mTranslateHidingDuration;
    private y3.e mTranslationAndScaleEndListener;
    private h mTranslationAndScaleSpringAnimation;
    private f mTranslationAndScaleUpdateListener;
    private boolean mUseNormalSmoothCorner;
    private boolean mWindowInsetsAnimEnable;
    private int mWindowInsetsLeft;
    private View.OnApplyWindowInsetsListener mWindowInsetsListener;
    private int mWindowInsetsTop;

    @Retention(RetentionPolicy.SOURCE)
    public @interface AnimationType {
    }

    public interface BottomSheetDialogAnimatorListener {
        void onBottomSheetDialogCollapsed();

        void onBottomSheetDialogExpanded();
    }

    public interface DialogOffsetListener {
        void onDialogOffsetChanged(float f2);
    }

    public interface OnAnimationListener {
        default void onDismissAnimationEnd() {
        }

        default void onDismissAnimationStart() {
        }

        default void onShowAnimationEnd() {
        }

        default void onShowAnimationStart() {
        }
    }

    public interface OnBackInvokedLocalListener {
        void onBackInvokedLocal();
    }

    static {
        x3.b bVar = new x3.b(1);
        SHOW_HEIGHT_ANIM_INTERPOLATOR = bVar;
        OUTSIDE_ALPHA_ANIM_INTERPOLATOR = new x3.b(0);
        DISMISS_ALPHA_ANIM_INTERPOLATOR = bVar;
        DEBUG = Log.isLoggable(TAG, 3);
    }

    public COUIBottomSheetDialog(Context context) {
        this(context, 0);
    }

    private void addAnimationFlag(int i7) {
        this.mAnimationFlag = i7 | this.mAnimationFlag;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addOSDKViewTreeObserver() {
        if (this.mOSDKViewTreeObserver == null) {
            ViewTreeObserver viewTreeObserver = new ViewTreeObserver(this.mOutsideView.getViewTreeObserver());
            this.mOSDKViewTreeObserver = viewTreeObserver;
            viewTreeObserver.addOnComputeInternalInsetsListener(this.mOSDKComputeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustResize(WindowInsets windowInsets, boolean z10) {
        if (z10) {
            boolean z11 = getContext().getResources().getBoolean(R$bool.is_coui_bottom_sheet_ime_adjust_in_constraint_layout);
            ViewGroup viewGroup = (ViewGroup) findViewById(R$id.design_bottom_sheet);
            ViewGroup viewGroup2 = (ViewGroup) findViewById(com.support.panel.R$id.coui_panel_content_layout);
            if (z11) {
                viewGroup = viewGroup2;
            }
            ViewGroup viewGroup3 = this.mAdjustLayout;
            if (viewGroup3 != (z11 ? this.mDraggableConstraintLayout : this.mDesignBottomSheetFrameLayout)) {
                COUIViewMarginUtil.setMargin(viewGroup3, 3, 0);
            }
            ViewGroup viewGroup4 = z11 ? this.mDraggableConstraintLayout : this.mDesignBottomSheetFrameLayout;
            this.mAdjustLayout = viewGroup4;
            if (viewGroup4 != null) {
                viewGroup = viewGroup4;
            }
            adjustResizeInternal(windowInsets, viewGroup);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void adjustResizeInternal(final WindowInsets windowInsets, final ViewGroup viewGroup) {
        if (viewGroup == null || !viewGroup.isLayoutRequested()) {
            getAdjustResizeHelper().adjustResize(getContext(), viewGroup, windowInsets, this.mCoordinatorLayout, getFocusChange());
        } else {
            viewGroup.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.12
                @Override // java.lang.Runnable
                public void run() {
                    COUIBottomSheetDialog.this.adjustResizeInternal(windowInsets, viewGroup);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationEnd() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            if (!isFollowHand() && !isFadeInCenter()) {
                this.mDesignBottomSheetFrameLayout.setTranslationY(this.mCurrentParentViewTranslationY);
            }
            if (getBehavior() != null && getBehavior().getState() == 3 && this.mCanPerformHapticFeedback) {
                this.mDesignBottomSheetFrameLayout.performHapticFeedback(14);
            }
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationEnd();
        }
        if (isFollowHand()) {
            haveEnoughSpace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animationStart() {
        if (getBehavior() != null && getBehavior().getState() == 5) {
            ((COUIBottomSheetBehavior) getBehavior()).setPanelState(this.mLastStaticState);
        }
        OnAnimationListener onAnimationListener = this.mAnimationListener;
        if (onAnimationListener != null) {
            onAnimationListener.onShowAnimationStart();
        }
    }

    private void applyBlurParams() {
        v5.c cVar = this.mBackgroundBlurBuilder;
        if (cVar == null) {
            return;
        }
        cVar.f9835q = this.mMixColorLight;
        cVar.f9836r = this.mMixColorDark;
        cVar.f9833o = this.mBlendColorLight;
        cVar.f9834p = this.mBlendColorDark;
        cVar.f9831m = this.mBlurRadius;
        cVar.f9841w = x1.d.v(getContext()) ? 2 : 4;
    }

    private void applyShadowEdgeParams() {
        if (this.mShadowEdgeDrawable == null) {
            return;
        }
        boolean zV = x1.d.v(getContext());
        this.mShadowEdgeDrawable.m(getContext().getResources().getFloat(R$dimen.weight_16_1_large));
        this.mShadowEdgeDrawable.c();
        this.mShadowEdgeDrawable.g(zV);
        this.mShadowEdgeDrawable.i();
        this.mShadowEdgeDrawable.f(1.0f);
        this.mShadowEdgeDrawable.l(h5.c.f6214b);
        this.mShadowEdgeDrawable.d(h5.b.f6211b);
        if (zV) {
            this.mShadowEdgeDrawable.k(BlendMode.PLUS);
            this.mShadowEdgeDrawable.j(getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_shadow_edge_width));
            this.mShadowEdgeDrawable.h(0.4f);
            this.mShadowEdgeDrawable.e(0.2f, 0.2f);
            return;
        }
        this.mShadowEdgeDrawable.k(BlendMode.DARKEN);
        this.mShadowEdgeDrawable.j(getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_shadow_edge_width));
        this.mShadowEdgeDrawable.h(1.0f);
        this.mShadowEdgeDrawable.e(1.0f, 1.0f);
    }

    private static float[] argbToRgbaFloats(int i7) {
        return new float[]{Color.red(i7) / MAX_ALPHA, Color.green(i7) / MAX_ALPHA, Color.blue(i7) / MAX_ALPHA, Color.alpha(i7) / MAX_ALPHA};
    }

    private int[] calculateFinalLocationOnScreen(View view) {
        int iNormalizePoints;
        ViewGroup viewGroup = (ViewGroup) view.getRootView();
        viewGroup.getChildAt(0);
        Rect locationRectInScreen = getLocationRectInScreen(view);
        Rect rect = new Rect(0, 0, getContext().getResources().getDisplayMetrics().widthPixels, getContext().getResources().getDisplayMetrics().heightPixels);
        Rect locationRectInScreen2 = getLocationRectInScreen(this.mDesignBottomSheetFrameLayout);
        WeakHashMap weakHashMap = o0.f6329a;
        i1 i1VarA = g0.a(viewGroup);
        if (i1VarA != null) {
            this.mWindowInsetsTop = i1VarA.d();
            this.mWindowInsetsLeft = i1VarA.b();
        }
        int measuredWidth = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_bottom);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_left);
        int iNormalizePoints2 = normalizePoints((((locationRectInScreen.left + locationRectInScreen.right) / 2) - (measuredWidth / 2)) - this.mWindowInsetsLeft, rect.right - measuredWidth);
        if (iNormalizePoints2 <= dimensionPixelOffset2) {
            iNormalizePoints2 = dimensionPixelOffset2;
        } else {
            int i7 = iNormalizePoints2 + measuredWidth + dimensionPixelOffset2;
            int i10 = rect.right;
            if (i7 >= i10) {
                iNormalizePoints2 = (i10 - dimensionPixelOffset2) - measuredWidth;
            }
        }
        int i11 = rect.bottom;
        int i12 = i11 - measuredHeight;
        int i13 = rect.right - locationRectInScreen.right;
        int i14 = locationRectInScreen.left - rect.left;
        int i15 = locationRectInScreen.top;
        int i16 = i15 - rect.top;
        int i17 = this.mCoordinatorLayoutMinInsetsTop;
        int i18 = (i16 - i17) - dimensionPixelOffset;
        int i19 = locationRectInScreen.bottom;
        int i20 = i11 - i19;
        if (measuredHeight < i18) {
            iNormalizePoints = normalizePoints(((((i15 - measuredHeight) - i17) + this.mStatusBarHeight) - dimensionPixelOffset) - this.mWindowInsetsTop, i12);
        } else if (measuredHeight < i20) {
            iNormalizePoints = normalizePoints((i19 - i17) + dimensionPixelOffset, i12);
        } else {
            int iNormalizePoints3 = normalizePoints((((i19 + i15) / 2) - (measuredHeight / 2)) - this.mWindowInsetsTop, i12);
            if (measuredWidth < i14) {
                iNormalizePoints2 = (locationRectInScreen.left - measuredWidth) - dimensionPixelOffset2;
            } else if (measuredWidth < i13) {
                iNormalizePoints2 = locationRectInScreen.right + dimensionPixelOffset2;
            }
            iNormalizePoints = iNormalizePoints3;
        }
        if (DEBUG) {
            Log.d(TAG, "calculateFinalLocationInScreen: \n anchorViewLocationRect = " + locationRectInScreen + ", \n anchorContentViewLocationRect = " + rect + ", \n dialogViewLocalRect = " + locationRectInScreen2 + "\n -> final : x = " + iNormalizePoints2 + ", y = " + iNormalizePoints + "\n -> insetTop: " + this.mWindowInsetsTop + " maxY: " + i12);
        }
        return new int[]{iNormalizePoints2, iNormalizePoints};
    }

    private void cancelAnim(h hVar) {
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        hVar.c();
    }

    private void checkInitState() {
        if (this.mContainerFrameLayout == null) {
            throw new IllegalArgumentException("container can not be null");
        }
        if (this.mCoordinatorLayout == null) {
            throw new IllegalArgumentException("coordinator can not be null");
        }
        if (this.mOutsideView == null) {
            throw new IllegalArgumentException("panel_outside can not be null");
        }
        if (this.mDesignBottomSheetFrameLayout == null) {
            throw new IllegalArgumentException("design_bottom_sheet can not be null");
        }
    }

    public static h createContentChangeSpringAnimation() {
        q0.h hVar = new q0.h(0.0f);
        y3.i iVar = new y3.i();
        iVar.a(0.0f);
        iVar.b(0.4f);
        h hVar2 = new h(hVar);
        hVar2.f10778y = iVar;
        hVar2.h(SPRING_ANIM_CONTENT_CHANGE_MINIMUM_VISIBLE_CHANGE);
        return hVar2;
    }

    private ValueAnimator createNavigationColorAnimation(int i7) {
        if (COUINavigationBarUtil.isNavigationBarShow(getContext()) && getWindow() != null) {
            final Window window = getWindow();
            int navigationBarColor = window.getNavigationBarColor();
            if (Color.alpha(i7) == 0) {
                i7 = Color.argb(1, Color.red(i7), Color.green(i7), Color.blue(i7));
            }
            if (navigationBarColor != i7) {
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(navigationBarColor), Integer.valueOf(i7));
                valueAnimatorOfObject.setDuration(NAV_COLOR_ANIM_DURATION);
                valueAnimatorOfObject.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.27
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        window.setNavigationBarColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                    }
                });
                return valueAnimatorOfObject;
            }
        }
        return null;
    }

    private ValueAnimator createOutsideAlphaAnimation(final boolean z10, float f2, PathInterpolator pathInterpolator) {
        final float f10 = this.mCurrentOutsideAlpha;
        final float f11 = z10 ? 1.0f : 0.0f;
        if (f10 == f11) {
            w4.a.e(TAG, "StartAlphaValue == endAlphaValue, No need to perform transparency animation anymore");
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f10, f11);
        valueAnimatorOfFloat.setDuration((long) f2);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.25
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                float f12 = f10;
                float f13 = f11;
                COUIBottomSheetDialog.this.outsideAlphaChange(f12 != f13 ? (fFloatValue - f12) / (f13 - f12) : 0.0f, z10);
            }
        });
        valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.26
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getAlpha() == 0.0f) {
                    COUIBottomSheetDialog.this.setAlphaViewAlpha(1.0f);
                }
                COUIBottomSheetDialog.this.mIsNeedShowKeyboard = false;
            }
        });
        return valueAnimatorOfFloat;
    }

    private void createPanelConstraintLayout() {
        COUIPanelContentLayout cOUIPanelContentLayout = (COUIPanelContentLayout) getLayoutInflater().inflate(this.mIsInTinyScreen ? R$layout.coui_panel_view_layout_tiny : R$layout.coui_panel_view_layout, (ViewGroup) null);
        Drawable drawable = this.mPanelDragViewDrawable;
        if (drawable != null) {
            drawable.setTint(this.mPanelDragViewDrawableTintColor);
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        if (this.mHandleViewHasPressAnim) {
            cOUIPanelContentLayout.setDragViewPressAnim(true);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (this.mIsHandlePanel) {
            return;
        }
        hideDragView();
    }

    private ValueAnimator createPanelTranslateAnimation(float f2, float f10, float f11, PathInterpolator pathInterpolator) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f10);
        valueAnimatorOfFloat.setDuration((long) f11);
        valueAnimatorOfFloat.setInterpolator(pathInterpolator);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.20
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                COUIBottomSheetDialog.this.translateUpdate(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        setFrameRate(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissWithAlphaAnim() {
        this.mIsEntering = false;
        this.mIsRevertAnimationFromSettlingAnimation = false;
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.14
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
                super.onAnimationCancel(animator);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mCurrentOutSideAlphaStateHidden = 0.0f;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
                super.onAnimationStart(animator);
            }
        };
        stopCurrentRunningViewTranslationAnim();
        this.mCurrentOutSideAlphaStateHidden = this.mCurrentOutsideAlpha;
        resetAnimationFlag();
        addAnimationFlag(2);
        doAlphaSpringAnimaion(animatorListenerAdapter);
    }

    private void dismissWithInterruptibleAnim() {
        doParentViewTranslationHidingAnim(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.13
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                if (COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener != null) {
                    COUIBottomSheetDialog.this.mBottomSheetDialogAnimatorListener.onBottomSheetDialogCollapsed();
                }
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = false;
                COUIBottomSheetDialog.this.superDismiss();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                COUIBottomSheetDialog.this.mIsExecutingDismissAnim = true;
                if (COUIBottomSheetDialog.this.mAnimationListener != null) {
                    COUIBottomSheetDialog.this.mAnimationListener.onDismissAnimationStart();
                }
            }
        });
    }

    private void doAlphaSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        if (this.mAlphaSpringAnimation == null) {
            this.mAlphaSpringAnimation = new h(new q0.h());
            y3.i iVar = new y3.i();
            this.mSpringForceAlpha = iVar;
            iVar.a(0.0f);
            this.mAlphaSpringAnimation.f10778y = this.mSpringForceAlpha;
        }
        if (hasAnimationFlag(2)) {
            if (!isFadeInCenter()) {
                this.mSpringForceAlpha.b(getTranslationResponse());
            } else if (this.mIsEntering) {
                this.mSpringForceAlpha.b(0.25f);
            } else {
                this.mSpringForceAlpha.b(0.25f);
            }
        }
        if (animatorListener != null) {
            this.mAlphaSpringAnimation.f(this.mAlphaSpringEndListener);
            y3.e eVar = new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.17
                @Override // y3.e
                public void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
                    if (z10) {
                        animatorListener.onAnimationCancel(null);
                    } else {
                        animatorListener.onAnimationEnd(null);
                    }
                    COUIBottomSheetDialog.this.mAlphaSpringAnimation.f(COUIBottomSheetDialog.this.mAlphaSpringEndListener);
                    h hVar = COUIBottomSheetDialog.this.mAlphaSpringAnimation;
                    f fVar = COUIBottomSheetDialog.this.mAlphaSpringUpdateListener;
                    ArrayList arrayList = hVar.f10775n;
                    int iIndexOf = arrayList.indexOf(fVar);
                    if (iIndexOf >= 0) {
                        arrayList.set(iIndexOf, null);
                    }
                }
            };
            this.mAlphaSpringEndListener = eVar;
            this.mAlphaSpringAnimation.a(eVar);
            animatorListener.onAnimationStart(null);
        }
        h hVar = this.mAlphaSpringAnimation;
        f fVar = this.mAlphaSpringUpdateListener;
        ArrayList arrayList = hVar.f10775n;
        int iIndexOf = arrayList.indexOf(fVar);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        this.mAlphaSpringUpdateListener = new f() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.18
            @Override // y3.f
            public void onAnimationUpdate(g gVar, float f2, float f10) {
                float fMax = COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation ? (f2 - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) : 0.0f;
                if (COUIBottomSheetDialog.this.hasAnimationFlag(2)) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.outsideAlphaChange(fMax, cOUIBottomSheetDialog.mIsEntering);
                }
                if (!COUIBottomSheetDialog.this.hasAnimationFlag(8) || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                if (!cOUIBottomSheetDialog2.mIsEntering) {
                    fMax = Math.max(0.0f, 1.0f - fMax);
                }
                cOUIBottomSheetDialog2.setAlphaViewAlpha(fMax);
            }
        };
        this.mAlphaSpringAnimation.f(this.mAlphaSpringEndListener);
        y3.e eVar2 = new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.19
            @Override // y3.e
            public void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
                if (z10 && COUIBottomSheetDialog.this.hasAnimationFlag(8) && COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                    COUIBottomSheetDialog.this.setAlphaViewAlpha(COUIBottomSheetDialog.this.mIsEntering ? 1.0f : 0.0f);
                }
                COUIBottomSheetDialog.this.mAlphaSpringAnimation.f(this);
            }
        };
        this.mAlphaSpringEndListener = eVar2;
        this.mAlphaSpringAnimation.a(eVar2);
        if (this.mIsRevertAnimationFromSettlingAnimation) {
            this.mCurrentOutSideAlphaStateShow = this.mOutsideView.getAlpha();
        } else {
            this.mCurrentOutSideAlphaStateShow = 0.0f;
        }
        this.mAlphaSpringAnimation.b(this.mAlphaSpringUpdateListener);
        this.mAlphaSpringAnimation.j(this.mStartValueOfTranslateAnimation);
        this.mAlphaSpringAnimation.k(this.mEndValueOfTranslateAnimation);
    }

    private void doBlur() {
        if (!this.mDesignBottomSheetFrameLayout.isAttachedToWindow()) {
            this.mDesignBottomSheetFrameLayout.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.8
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.setShadowEdgeDrawableCallback(cOUIBottomSheetDialog.mDesignBottomSheetFrameLayout);
                    COUIBottomSheetDialog.this.doBlurInternal();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    Log.d(COUIBottomSheetDialog.TAG, "mDesignBottomSheetFrameLayout onViewDetachedFromWindow");
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.removeOnAttachStateChangeListener(this);
                    COUIBottomSheetDialog.this.mBackgroundBlurBuilder.e();
                    COUIBottomSheetDialog.this.setShadowEdgeDrawableCallback(null);
                }
            });
            return;
        }
        h5.a aVar = this.mShadowEdgeDrawable;
        if (aVar != null) {
            aVar.setCallback(this.mDesignBottomSheetFrameLayout);
        }
        doBlurInternal();
    }

    private void doFeedbackAnimation(View view) {
        if (view == null) {
            return;
        }
        if (this.mDisableFastCloseFeedbackSpring == null || this.mFeedBackView != view) {
            this.mFeedBackView = view;
            a6.d dVarB = new a6.h(new a6.b(Choreographer.getInstance())).b();
            this.mDisableFastCloseFeedbackSpring = dVarB;
            double dPow = ((((Math.pow(117.8529411764706d, 3.0d) * 4.5E-7d) - (Math.pow(117.8529411764706d, 2.0d) * 3.32E-4d)) + 12.70454705882353d + 5.84d) * 0.8291709342560554d) + 0.0017082906574394463d;
            double d = dPow != 0.0d ? ((dPow - 8.0d) * 3.0d) + 25.0d : 0.0d;
            a6.e eVar = new a6.e();
            eVar.f118b = 512.0276470588235d;
            eVar.f117a = d;
            dVarB.f108a = eVar;
            this.mDisableFastCloseFeedbackSpring.f114h.add(new a6.g() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.28
                @Override // a6.g
                public void onSpringActivate(a6.d dVar) {
                }

                @Override // a6.g
                public void onSpringAtRest(a6.d dVar) {
                }

                @Override // a6.g
                public void onSpringEndStateChange(a6.d dVar) {
                }

                @Override // a6.g
                public void onSpringUpdate(a6.d dVar) {
                    if (COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring == null || COUIBottomSheetDialog.this.mFeedBackView == null) {
                        return;
                    }
                    int i7 = (int) dVar.f110c.f105a;
                    if (i7 >= 100) {
                        COUIBottomSheetDialog.this.mDisableFastCloseFeedbackSpring.c(0.0d);
                    }
                    COUIBottomSheetDialog.this.mFeedBackView.setTranslationY(i7);
                }
            });
        }
        this.mDisableFastCloseFeedbackSpring.c(100.0d);
    }

    private void doParentViewTranslationHidingAnim(Animator.AnimatorListener animatorListener) {
        if (reversalAnimation(animatorListener, false)) {
            this.mIsExecutingDismissAnim = true;
            return;
        }
        this.mIsEntering = false;
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationHidingAnim return directly for dialogMaxHeight is 0, but call superDismiss");
            superDismiss();
            return;
        }
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            startReleaseAnimInTinyScreen(this.mStartValueOfTranslateAnimation, this.mEndValueOfTranslateAnimation, this.mTranslateHidingDuration, animatorListener);
            return;
        }
        if (isFollowHand()) {
            setDefaultSpringStartEndValue();
            if (this.mDesignBottomSheetFrameLayout.getAlpha() != 1.0f) {
                setAlphaViewAlpha(1.0f);
            }
            if (haveEnoughSpace()) {
                addAnimationFlag(8);
            } else {
                addAnimationFlag(8);
                addAnimationFlag(2);
            }
        } else if (isFadeInCenter()) {
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = (int) this.mCurrentParentViewTranslationY;
            this.mEndValueOfTranslateAnimation = getTranslationDistance();
        }
        this.mIsAnimationInFirst = false;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doParentViewTranslationShowingAnim(int i7, Animator.AnimatorListener animatorListener) {
        this.mCurrentOutSideAlphaStateShow = 0.0f;
        if (reversalAnimation(animatorListener, true)) {
            this.mIsExecutingDismissAnim = false;
            return;
        }
        if (((COUIBottomSheetBehavior) getBehavior()).isPanelHeightChangeAnimRunning()) {
            this.mIsRevertAnimationFromSettlingAnimation = true;
            ((COUIBottomSheetBehavior) getBehavior()).stopSettlingAnimationIfRunning();
            this.mIsExecutingDismissAnim = false;
        }
        stopCurrentRunningViewTranslationAnim();
        resetAnimationFlag();
        if (getDialogMaxHeight() == 0) {
            Log.d(TAG, "doParentViewTranslationShowingAnim return directly for dialogMaxHeight is 0");
            return;
        }
        this.mIsEntering = true;
        getContentViewHeightWithMargins();
        this.mPanelViewTranslationAnimationSet = new AnimatorSet();
        if (this.mIsInTinyScreen) {
            startShowingAnimInTinyScreen(i7, animatorListener);
            return;
        }
        if (isFollowHand()) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getAlpha() != 0.0f) {
                setAlphaViewAlpha(0.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
            }
            setDefaultSpringStartEndValue();
            if (haveEnoughSpace()) {
                offsetViewTo();
                addAnimationFlag(8);
                addAnimationFlag(4);
            } else {
                updateBottomSheetCenterVertical();
                addAnimationFlag(8);
                addAnimationFlag(4);
                addAnimationFlag(2);
            }
        } else if (isFadeInCenter()) {
            if (this.mDesignBottomSheetFrameLayout != null) {
                setAlphaViewAlpha(0.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(0.8f);
                this.mDesignBottomSheetFrameLayout.setScaleY(0.8f);
            }
            addAnimationFlag(4);
            addAnimationFlag(2);
            addAnimationFlag(8);
            setDefaultSpringStartEndValue();
        } else {
            if (this.mDesignBottomSheetFrameLayout != null) {
                setAlphaViewAlpha(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleX(1.0f);
                this.mDesignBottomSheetFrameLayout.setScaleY(1.0f);
            }
            addAnimationFlag(1);
            addAnimationFlag(2);
            this.mStartValueOfTranslateAnimation = getTranslationDistance();
            this.mEndValueOfTranslateAnimation = 0.0f;
            if (this.mIsRevertAnimationFromSettlingAnimation) {
                this.mStartValueOfTranslateAnimation = this.mDesignBottomSheetFrameLayout.getTop();
            }
        }
        this.mIsAnimationInFirst = true;
        doTranslationAndScaleSpringAnimaion(animatorListener);
        doAlphaSpringAnimaion(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSpringBackReboundAnim(final int i7) {
        a6.d dVarB = new a6.h(new a6.b(Choreographer.getInstance())).b();
        this.mPanelSpringBackAnim = dVarB;
        double dPow = ((((Math.pow(246.94117647058823d, 3.0d) * 4.5E-7d) - (Math.pow(246.94117647058823d, 2.0d) * 3.32E-4d)) + 26.62025882352941d + 5.84d) * 0.7375778546712803d) + 0.002624221453287197d;
        double d = dPow != 0.0d ? ((dPow - 8.0d) * 3.0d) + 25.0d : 0.0d;
        a6.e eVar = new a6.e();
        eVar.f118b = 979.3270588235295d;
        eVar.f117a = d;
        dVarB.f108a = eVar;
        this.mCurrentSpringTotalOffset = 0;
        this.mPanelSpringBackAnim.f114h.add(new a6.g() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.32
            @Override // a6.g
            public void onSpringActivate(a6.d dVar) {
            }

            @Override // a6.g
            public void onSpringAtRest(a6.d dVar) {
                if ((COUIBottomSheetDialog.this.getBehavior() instanceof COUIBottomSheetBehavior) && COUIBottomSheetDialog.this.mPulledUpView != null) {
                    COUIBottomSheetDialog.this.mParentViewPaddingBottom = 0;
                    COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
                    ((COUIBottomSheetBehavior) COUIBottomSheetDialog.this.getBehavior()).setStateInternal(3);
                }
                COUIBottomSheetDialog.this.setCanPullUp(true);
            }

            @Override // a6.g
            public void onSpringEndStateChange(a6.d dVar) {
            }

            @Override // a6.g
            public void onSpringUpdate(a6.d dVar) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim == null || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                boolean z10 = dVar.f113g;
                a6.c cVar = dVar.f110c;
                if (z10 && cVar.f106b == 0.0d) {
                    COUIBottomSheetDialog.this.mPanelSpringBackAnim.b();
                    return;
                }
                int i10 = (int) cVar.f105a;
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.offsetTopAndBottom(i10 - COUIBottomSheetDialog.this.mCurrentSpringTotalOffset);
                COUIBottomSheetDialog.this.mCurrentSpringTotalOffset = i10;
                COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(i7 - i10);
            }
        });
        this.mPanelSpringBackAnim.c(i7);
    }

    private void doTranslationAndScaleSpringAnimaion(final Animator.AnimatorListener animatorListener) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        initTranslationAndScaleSpringAnimation();
        if (hasAnimationFlag(1)) {
            this.mSpringForceTranslationAndScale.b(getTranslationResponse());
        } else if (hasAnimationFlag(4)) {
            if (this.mIsEntering) {
                this.mSpringForceTranslationAndScale.b(0.25f);
            } else {
                this.mSpringForceTranslationAndScale.b(0.25f);
            }
        }
        this.mTranslationAndScaleSpringAnimation.f(this.mTranslationAndScaleEndListener);
        y3.e eVar = new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.15
            @Override // y3.e
            public void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
                if (z10) {
                    animatorListener.onAnimationCancel(null);
                } else {
                    animatorListener.onAnimationEnd(null);
                }
                COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation.f(COUIBottomSheetDialog.this.mTranslationAndScaleEndListener);
                h hVar = COUIBottomSheetDialog.this.mTranslationAndScaleSpringAnimation;
                f fVar = COUIBottomSheetDialog.this.mTranslationAndScaleUpdateListener;
                ArrayList arrayList = hVar.f10775n;
                int iIndexOf = arrayList.indexOf(fVar);
                if (iIndexOf >= 0) {
                    arrayList.set(iIndexOf, null);
                }
                if (COUIBottomSheetDialog.this.mAlphaSpringAnimation == null || !COUIBottomSheetDialog.this.mAlphaSpringAnimation.f10770h) {
                    return;
                }
                COUIBottomSheetDialog.this.mAlphaSpringAnimation.m();
            }
        };
        this.mTranslationAndScaleEndListener = eVar;
        this.mTranslationAndScaleSpringAnimation.a(eVar);
        animatorListener.onAnimationStart(null);
        h hVar = this.mTranslationAndScaleSpringAnimation;
        f fVar = this.mTranslationAndScaleUpdateListener;
        ArrayList arrayList = hVar.f10775n;
        int iIndexOf = arrayList.indexOf(fVar);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
        this.mTranslationAndScaleUpdateListener = new f() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.16
            @Override // y3.f
            public void onAnimationUpdate(g gVar, float f2, float f10) {
                float f11 = COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation != COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation ? (f2 - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) / (COUIBottomSheetDialog.this.mEndValueOfTranslateAnimation - COUIBottomSheetDialog.this.mStartValueOfTranslateAnimation) : 0.0f;
                if (COUIBottomSheetDialog.this.hasAnimationFlag(1)) {
                    COUIBottomSheetDialog.this.translateUpdate(f2);
                }
                if (!COUIBottomSheetDialog.this.hasAnimationFlag(4) || COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    return;
                }
                float fC = COUIBottomSheetDialog.this.mIsEntering ? (f11 * 0.2f) + 0.8f : okio.a.c(1.0f, f11, 0.2f, 0.8f);
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleX(fC);
                COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setScaleY(fC);
            }
        };
        if (!this.mSupportExitBlockingAnimation && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() != 2.0f) {
            if (this.mIsEntering) {
                this.mTranslationAndScaleSpringAnimation.h(1.0f);
            } else {
                this.mTranslationAndScaleSpringAnimation.h(DEFAULT_MINIMUM_VISIBLE_CHANGE_DISMISS);
            }
        }
        this.mTranslationAndScaleSpringAnimation.b(this.mTranslationAndScaleUpdateListener);
        setFrameRate(this.mTranslationAndScaleSpringAnimation);
        this.mTranslationAndScaleSpringAnimation.j(this.mStartValueOfTranslateAnimation);
        this.mTranslationAndScaleSpringAnimation.k(this.mIsEntering ? this.mEndValueOfTranslateAnimation : this.mEndValueOfTranslateAnimation + 1.0f);
    }

    private void enforceChangeScreenWidth() {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            this.mOriginWidth = configuration.screenWidthDp;
            configuration.screenWidthDp = this.mPreferWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
            }
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    private void ensureDraggableContentLayout() {
        if (this.mDraggableConstraintLayout == null) {
            createPanelConstraintLayout();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getContentViewHeightWithMargins() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return 0;
        }
        return COUIViewMarginUtil.getMargin(this.mDesignBottomSheetFrameLayout, 3) + cOUIPanelPercentFrameLayout.getMeasuredHeight();
    }

    private boolean getFocusChange() {
        Boolean bool = this.mFocusChange;
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    private Rect getLocationRectInScreen(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i7 = iArr[0];
        return new Rect(i7, iArr[1], view.getMeasuredWidth() + i7, view.getMeasuredHeight() + iArr[1]);
    }

    private int getNavColor() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        int i7 = this.mNavColor;
        if (i7 != Integer.MAX_VALUE) {
            return i7;
        }
        return (this.mIsHandlePanel || ((cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f)) ? this.mPanelBackgroundTintColor : this.mColorMask;
    }

    private Drawable getNavigationDrawable(int i7) {
        if (this.mGradientDrawable == null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            this.mGradientDrawable = gradientDrawable;
            gradientDrawable.setShape(0);
            this.mGradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
        }
        this.mGradientDrawable.setColors(new int[]{i7, i7, getSpecifiedTransparencyColor(i7, FIRST_TIER_ALPHA), getSpecifiedTransparencyColor(i7, 0.5f), getSpecifiedTransparencyColor(i7, 0.25f), 0});
        return this.mGradientDrawable;
    }

    private COUIPanelPullUpListener getPanelPullUpListener() {
        return new COUIPanelPullUpListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.31
            private int mLastPosition = -1;

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onCancel() {
                COUIBottomSheetDialog.this.setPulledUpViewPaddingBottom(0);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public int onDragging(int i7, int i10) {
                if (COUIBottomSheetDialog.this.mPanelSpringBackAnim != null && COUIBottomSheetDialog.this.mPanelSpringBackAnim.f110c.f106b != 0.0d) {
                    COUIBottomSheetDialog.this.mPanelSpringBackAnim.b();
                    return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
                }
                int iF = t2.d.f((int) ((COUIBottomSheetDialog.this.mPulledUpView.getPaddingBottom() - COUIBottomSheetDialog.this.mPanelPaddingBottom) - (i7 * 0.19999999f)), 0, Math.min(COUIBottomSheetDialog.this.mPullUpMaxOffset, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop()));
                if (COUIBottomSheetDialog.this.mParentViewPaddingBottom != iF) {
                    COUIBottomSheetDialog.this.mParentViewPaddingBottom = iF;
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.setPulledUpViewPaddingBottom(cOUIBottomSheetDialog.mParentViewPaddingBottom);
                }
                return COUIBottomSheetDialog.this.mParentViewPaddingBottom;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onDraggingPanel() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onOffsetChanged(float f2) {
                if (this.mLastPosition == -1) {
                    this.mLastPosition = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight();
                }
                if (COUIBottomSheetDialog.this.mDialogOffsetListener != null) {
                    COUIBottomSheetDialog.this.mDialogOffsetListener.onDialogOffsetChanged(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop());
                }
                if (COUIBottomSheetDialog.this.mIsNeedOutsideViewAnim && !COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                    float fMax = Math.max(0.0f, COUIBottomSheetDialog.this.getOutsideViewAlpha(f2));
                    COUIBottomSheetDialog.this.mOutsideView.setAlpha(fMax);
                    COUIBottomSheetDialog.this.mCurrentOutsideAlpha = fMax;
                    if (!COUIPanelMultiWindowUtils.isSmallScreen(COUIBottomSheetDialog.this.getContext(), null) && COUINavigationBarUtil.isNavigationBarShow(COUIBottomSheetDialog.this.getContext()) && ((!COUIBottomSheetDialog.this.mIsHandlePanel || COUIBottomSheetDialog.this.shouldHandlePanelUpdateNavBarColor()) && COUIBottomSheetDialog.this.getWindow() != null && ((int) (COUIBottomSheetDialog.this.mOutsideViewBackgroundAlpha * f2)) != 0 && !COUINavigationBarUtil.isGestureNavigation(COUIBottomSheetDialog.this.getContext()))) {
                        COUIBottomSheetDialog.this.setNavigationBarColorAlpha(fMax);
                    }
                }
                if (COUIBottomSheetDialog.this.mPanelBarView == null || f2 == 1.0f || !COUIBottomSheetDialog.this.mIsInTinyScreen) {
                    return;
                }
                COUIBottomSheetDialog.this.mPanelBarView.setPanelOffset(this.mLastPosition - ((int) (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight() * f2)));
                this.mLastPosition = (int) (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getHeight() * f2);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleased(int i7) {
                COUIBottomSheetDialog.this.setCanPullUp(false);
                int top = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getTop() - (i7 - COUIBottomSheetDialog.this.mParentViewPaddingBottom);
                COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog.doSpringBackReboundAnim(cOUIBottomSheetDialog.mParentViewPaddingBottom - top);
            }

            @Override // com.coui.appcompat.panel.COUIPanelPullUpListener
            public void onReleasedDrag() {
                boolean unused = COUIBottomSheetDialog.this.mIsInTinyScreen;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Animator.AnimatorListener getPanelShowAnimListener() {
        return new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.30
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                COUIBottomSheetDialog.this.animationEnd();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                COUIBottomSheetDialog.this.animationStart();
            }
        };
    }

    private float getRevertAnimationFinalPositionToHide() {
        return this.mIsAnimationInFirst ? this.mStartValueOfTranslateAnimation : this.mEndValueOfTranslateAnimation;
    }

    private float getRevertAnimationFinalPositionToShow() {
        return this.mIsAnimationInFirst ? this.mEndValueOfTranslateAnimation : this.mStartValueOfTranslateAnimation;
    }

    private int getSpecifiedTransparencyColor(int i7, float f2) {
        return Color.argb((int) ((Color.alpha(i7) / MAX_ALPHA) * f2 * MAX_ALPHA), Color.red(i7), Color.green(i7), Color.blue(i7));
    }

    private int getTranslationDistance() {
        int height = this.mDesignBottomSheetFrameLayout.getHeight() - this.mPanelPaddingBottom;
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        boolean z10 = inputMethodManager != null && inputMethodManager.isAcceptingText();
        if (!this.mIsEntering && isInMultiWindowMode() && z10) {
            this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(this.mTemtRect);
            height = Math.max(height, v5.f.h(getContext()) - this.mTemtRect.top);
        }
        COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
        if (cOUIBottomSheetBehavior.getState() != 3) {
            if (cOUIBottomSheetBehavior.getState() == 6) {
                return this.mCoordinatorLayout.getMeasuredHeight() - cOUIBottomSheetBehavior.halfExpandedOffset;
            }
            if (cOUIBottomSheetBehavior.getState() == 4) {
                return this.mPeekHeight;
            }
        }
        return height;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x007e  */
    private float getTranslationResponse() {
        float f2;
        float f10;
        int iH;
        float fMax;
        float fMax2;
        float f11;
        if (this.mIsEntering) {
            f2 = 0.25f;
            f10 = DEFAULT_TRANSLATION_SHOW_SPRING_RESPONSE_LARGE;
        } else {
            f2 = DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_SMALL;
            f10 = DEFAULT_TRANSLATION_HIDE_SPRING_RESPONSE_LARGE;
        }
        float height = this.mDesignBottomSheetFrameLayout.getHeight() - this.mPanelPaddingBottom;
        if (getBehavior().getState() != 4) {
            if (getBehavior().getState() == 6) {
                height = this.mCoordinatorLayout.getHeight() * getBehavior().getHalfExpandedRatio();
            } else if (getBehavior().getState() != 3) {
                iH = v5.f.h(getContext()) - this.mDesignBottomSheetFrameLayout.getTop();
            }
            fMax = Math.max(this.mCoordinatorLayout.getHeight() - this.mPeekHeight, 0.0f);
            fMax2 = Math.max(height - this.mPeekHeight, 0.0f);
            if (fMax != 0.0f) {
                f11 = fMax2 / fMax;
            } else {
                f11 = 1.0f;
            }
            return okio.a.c(f10, f2, Math.max(0.0f, f11), f2);
        }
        iH = this.mPeekHeight;
        height = iH;
        fMax = Math.max(this.mCoordinatorLayout.getHeight() - this.mPeekHeight, 0.0f);
        fMax2 = Math.max(height - this.mPeekHeight, 0.0f);
        if (fMax != 0.0f) {
            f11 = fMax2 / fMax;
        } else {
            f11 = 1.0f;
        }
        return okio.a.c(f10, f2, Math.max(0.0f, f11), f2);
    }

    private Drawable getTypedArrayDrawable(TypedArray typedArray, int i7, int i10) {
        Drawable drawable = typedArray != null ? typedArray.getDrawable(i7) : null;
        return drawable == null ? getContext().getResources().getDrawable(i10, getContext().getTheme()) : drawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBehaviorStateChange(View view, int i7) {
        if (i7 == 3 || i7 == 6 || i7 == 4) {
            this.mLastStaticState = i7;
        }
        if (i7 == 2) {
            if (needHideKeyboardWhenSettling()) {
                hideKeyboard();
            }
        } else if (i7 == 3) {
            this.mAdjustResizeEnable = true;
            this.mWindowInsetsAnimEnable = false;
        } else if (i7 == 5 && !this.mIsRevertAnimationFromSettlingAnimation) {
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean hasAnimationFlag(int i7) {
        return (this.mAnimationFlag & i7) > 0;
    }

    private boolean hasEditText(ViewGroup viewGroup) {
        for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
            View childAt = viewGroup.getChildAt(i7);
            if ((childAt instanceof EditText) || (childAt instanceof COUIInputView)) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && hasEditText((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean haveEnoughSpace() {
        View view;
        if (this.mDesignBottomSheetFrameLayout == null || (view = this.mAnchorView) == null) {
            return false;
        }
        Rect locationRectInScreen = getLocationRectInScreen(view);
        int measuredWidth = this.mDesignBottomSheetFrameLayout.getMeasuredWidth();
        int measuredHeight = this.mDesignBottomSheetFrameLayout.getMeasuredHeight();
        Rect locationRectInScreen2 = getLocationRectInScreen(((ViewGroup) this.mAnchorView.getRootView()).getChildAt(0));
        int navigationBarHeight = COUINavigationBarUtil.getNavigationBarHeight(getContext());
        int dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_bottom);
        int dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(com.support.dialog.R$dimen.coui_bottom_sheet_dialog_follow_hand_margin_right);
        if ((locationRectInScreen.left - measuredWidth) - dimensionPixelOffset2 <= locationRectInScreen2.left && locationRectInScreen.right + measuredWidth + dimensionPixelOffset2 >= locationRectInScreen2.right && ((locationRectInScreen.top - measuredHeight) - this.mCoordinatorLayoutMinInsetsTop) - dimensionPixelOffset <= locationRectInScreen2.top && locationRectInScreen.bottom + measuredHeight + navigationBarHeight + dimensionPixelOffset >= locationRectInScreen2.bottom) {
            Log.d(TAG, "anchor view have no enoughSpace anchorContentViewLocationRect: " + locationRectInScreen2);
            this.mDesignBottomSheetFrameLayout.setHasAnchor(false);
            this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
            this.mOutsideView.setAlpha(1.0f);
            return false;
        }
        Log.d(TAG, "anchor view haveEnoughSpace");
        this.mDesignBottomSheetFrameLayout.setHasAnchor(true);
        this.mDesignBottomSheetFrameLayout.setTop(0);
        this.mDesignBottomSheetFrameLayout.setBottom(measuredHeight);
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        int dimensionPixelOffset3 = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_dialog_elevation);
        int iA = y.b.a(getContext(), R$color.coui_panel_follow_hand_spot_shadow_color);
        cOUIPanelPercentFrameLayout.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP);
        v5.f.j(cOUIPanelPercentFrameLayout, 3, dimensionPixelOffset3, iA, 1.0f);
        this.mOutsideView.setAlpha(0.0f);
        setCanPullUp(false);
        getBehavior().setDraggable(false);
        return true;
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager = this.mInputMethodManager;
        if (inputMethodManager == null || !inputMethodManager.isActive()) {
            return;
        }
        if (getWindow() != null) {
            this.mAdjustResizeEnable = false;
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mInputMethodManager.hideSoftInputFromWindow(cOUIPanelPercentFrameLayout.getWindowToken(), 0);
        }
    }

    private void initBehavior() {
        int i7;
        boolean z10;
        if (!(getBehavior() instanceof COUIBottomSheetBehavior)) {
            throw new IllegalArgumentException("Must use COUIBottomSheetBehavior, check value of bottom_sheet_behavior in strings.xml");
        }
        COUIBottomSheetBehavior cOUIBottomSheetBehavior = (COUIBottomSheetBehavior) getBehavior();
        cOUIBottomSheetBehavior.applyPhysics(this.mPhysicsFrequency, this.mPhysicsDampingRatio);
        cOUIBottomSheetBehavior.setGlobalDrag(this.mGlobalDrag);
        cOUIBottomSheetBehavior.setIsInTinyScreen(this.mIsInTinyScreen);
        cOUIBottomSheetBehavior.setPanelPeekHeight(this.mPeekHeight);
        cOUIBottomSheetBehavior.setPanelSkipCollapsed(this.mSkipCollapsed);
        cOUIBottomSheetBehavior.setIsHandlePanel(this.mIsHandlePanel);
        cOUIBottomSheetBehavior.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        cOUIBottomSheetBehavior.setPanelPaddingBottom(this.mPanelPaddingBottom);
        if (this.mIsHandlePanel) {
            if (COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration)) {
                i7 = 4;
                z10 = true;
            } else {
                i7 = 6;
                z10 = false;
            }
            cOUIBottomSheetBehavior.setFitToContents(z10);
            cOUIBottomSheetBehavior.setGestureInsetBottomIgnored(true);
            setIsNeedOutsideViewAnim(false);
        } else {
            i7 = 3;
        }
        int i10 = this.mFirstShowCollapsed ? 4 : i7;
        cOUIBottomSheetBehavior.setPanelState(i10);
        this.mLastStaticState = i10;
        cOUIBottomSheetBehavior.addBottomSheetCallback(new COUIBottomSheetBehavior.COUIBottomSheetCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.4
            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
            public void onSlide(View view, float f2) {
            }

            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.COUIBottomSheetCallback
            public void onStateChanged(View view, int i11) {
                if (COUIBottomSheetDialog.DEBUG) {
                    Log.d(COUIBottomSheetDialog.TAG, "onStateChanged: newState=" + i11);
                }
                COUIBottomSheetDialog.this.handleBehaviorStateChange(view, i11);
            }
        });
        if (DEBUG) {
            Log.d(TAG, "initBehavior: peekHeight=" + this.mPeekHeight + " mSkipCollapsed=" + this.mSkipCollapsed + " mIsHandlePanel=" + this.mIsHandlePanel + " mFirstShowCollapsed=" + this.mFirstShowCollapsed + " state=" + i10);
        }
    }

    private void initBlurParams() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        refreshMixColorLight(R$color.coui_bottomdialog_list_mix_blur_light);
        int color = context.getColor(R$color.coui_bottomdialog_list_mix_blur_dark);
        int color2 = context.getColor(R$color.coui_bottomdialog_list_blend_blur_light);
        int color3 = context.getColor(R$color.coui_bottomdialog_list_blend_blur_dark);
        int integer = context.getResources().getInteger(R$integer.coui_bottomdialog_blur_radius);
        this.mMixColorDark = argbToRgbaFloats(color);
        this.mBlendColorLight = argbToRgbaFloats(color2);
        this.mBlendColorDark = argbToRgbaFloats(color3);
        this.mBlurRadius = integer;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initCoordinateInsets(WindowInsets windowInsets) {
        View view = this.mCoordinatorLayout;
        if (view == null || windowInsets == null) {
            return;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        boolean z10 = getContext().getResources().getConfiguration().smallestScreenWidthDp < 600;
        this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_bottom_sheet_margin_top_default);
        if (z10 && windowInsets.getSystemWindowInsetTop() > 0) {
            this.mCoordinatorLayoutMinInsetsTop = windowInsets.getSystemWindowInsetTop();
        }
        if (this.mIsInTinyScreen) {
            if (this.mIsFullScreenInTinyScreen) {
                this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_min_padding_top_tiny_screen);
            } else {
                this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_normal_padding_top_tiny_screen);
            }
        }
        int i7 = layoutParams.topMargin;
        int i10 = this.mCoordinatorLayoutMinInsetsTop;
        if (i7 != i10) {
            layoutParams.topMargin = i10;
            this.mCoordinatorLayout.setLayoutParams(layoutParams);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            Configuration configuration = this.mConfiguration;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            cOUIPanelContentLayout.setNavigationMargin(configuration, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        }
    }

    private void initDraggableConstraintLayoutSize() {
        setPanelWidth();
        setPanelHeight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMaxHeight(WindowInsets windowInsets) {
        boolean z10 = this.mPanelHeight >= COUIPanelMultiWindowUtils.getPanelMaxHeight(getContext(), null, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable);
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            cOUIPanelPercentFrameLayout.getLayoutParams().height = (this.mIsShowInMaxHeight || z10) ? -1 : -2;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            if (this.mIsShowInMaxHeight || z10) {
                cOUIPanelContentLayout.getLayoutParams().height = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initOrRefreshNavigationView() {
        if (unNeedNavigationCustomView()) {
            if (this.mNavigationCustomView == null || !(this.mContainerFrameLayout.getParent() instanceof FrameLayout)) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) this.mContainerFrameLayout.getParent();
            if (frameLayout.indexOfChild(this.mNavigationCustomView) != -1) {
                frameLayout.removeView(this.mNavigationCustomView);
            }
            this.mNavigationCustomView = null;
            return;
        }
        if (this.mNavigationCustomView == null) {
            this.mNavigationCustomView = new View(getContext());
        }
        setNavigationBarColor(getNavColor());
        if (this.mContainerFrameLayout.getParent() instanceof FrameLayout) {
            FrameLayout frameLayout2 = (FrameLayout) this.mContainerFrameLayout.getParent();
            if (frameLayout2.indexOfChild(this.mNavigationCustomView) != -1) {
                setNavigationCustomViewHeight(this.mApplyWindowInsets);
            } else {
                frameLayout2.addView(this.mNavigationCustomView, new FrameLayout.LayoutParams(-1, this.mApplyWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom, 80));
            }
        }
    }

    private void initPeekHeight() {
        if (this.mIsGestureNavigation) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height_in_gesture);
        } else if (this.mCouiPanelEdgeToEdgeEnable) {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height_panel_extend_to_navi);
        } else {
            this.mPeekHeight = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_default_peek_height);
        }
    }

    private void initPhysics() {
        if (this.mAppearStiffness == PHYSICS_UNSET) {
            this.mAppearStiffness = DEFAULT_SPRING_STIFFNESS;
        }
        if (this.mAppearDampingRatio == PHYSICS_UNSET) {
            this.mAppearDampingRatio = DEFAULT_SPRING_DAMPING_RATIO;
        }
        j jVar = new j(0.0f);
        jVar.b(this.mAppearStiffness);
        jVar.a(this.mAppearDampingRatio);
        this.mAppearSpringForce = jVar;
        i iVar = new i(new q0.h());
        iVar.f8381s = Float.MAX_VALUE;
        iVar.f8382t = false;
        iVar.f8380r = this.mAppearSpringForce;
        this.mAppearSpringAnim = iVar;
        if (iVar.f8374f) {
            throw new UnsupportedOperationException("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = iVar.f8378k;
        if (!arrayList.contains(this)) {
            arrayList.add(this);
        }
        ArrayList arrayList2 = this.mAppearSpringAnim.j;
        if (arrayList2.contains(this)) {
            return;
        }
        arrayList2.add(this);
    }

    private void initShadowEdgeDrawable() {
        this.mShadowEdgeDrawable = new h5.a();
        refreshShadowEdgeDrawableCorner();
        applyShadowEdgeParams();
        boolean z10 = u3.f.d() ? u3.f.f9601p : true;
        h5.a aVar = this.mShadowEdgeDrawable;
        if (aVar.d != z10) {
            aVar.d = z10;
            aVar.invalidateSelf();
        }
        this.mDesignBottomSheetFrameLayout.setForeground(this.mShadowEdgeDrawable);
        this.mDesignBottomSheetFrameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.7
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                if (COUIBottomSheetDialog.this.mShadowEdgeDrawable != null) {
                    COUIBottomSheetDialog.this.mShadowEdgeDrawable.setBounds(0, 0, i11 - i7, i12 - i10);
                }
            }
        });
    }

    private void initThemeResources(int i7) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, R$attr.couiBottomSheetDialogStyle, i7);
        this.mPanelDragViewDrawable = getTypedArrayDrawable(typedArrayObtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelDragViewIcon, R$drawable.coui_panel_drag_view);
        int color = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelDragViewTintColor, x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorControls));
        this.mPanelDragViewDrawableTintColor = color;
        this.mPanelDragViewDrawable.setTint(color);
        this.mPanelBackground = getTypedArrayDrawable(typedArrayObtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelBackground, R$drawable.coui_default_panel_bg_without_shadow);
        int color2 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelBackgroundTintColor, x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorSurface));
        this.mPanelBackgroundTintColor = color2;
        this.mBackgroundBlurBuilder.f9843y = color2;
        this.mHandleViewHasPressAnim = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiHandleViewHasPressAnim, true);
        this.mIsShowInMaxHeight = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiShowMaxHeight, true);
        this.mIsHandlePanel = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiIsHandlePanel, false);
        this.mDefaultPaddingBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIBottomSheetDialog_couiPanelPaddingBottom, getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_padding_bottom));
        this.mCouiPanelEdgeToEdgeEnable = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiPanelEdgeToEdge, false);
        this.mSupportExitBlockingAnimation = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIBottomSheetDialog_couiPanelSupportExitBlockingAnimation, false);
        getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        if (this.mIsHandlePanel && this.mSkipCollapsed) {
            this.mSkipCollapsed = false;
        }
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mPanelBackground;
        if (drawable != null) {
            drawable.setTint(this.mPanelBackgroundTintColor);
        }
    }

    private void initTranslationAndScaleSpringAnimation() {
        if (this.mTranslationAndScaleSpringAnimation == null) {
            this.mTranslationAndScaleSpringAnimation = new h(new q0.h());
            y3.i iVar = new y3.i();
            this.mSpringForceTranslationAndScale = iVar;
            iVar.a(0.0f);
            this.mTranslationAndScaleSpringAnimation.f10778y = this.mSpringForceTranslationAndScale;
        }
    }

    private void initValueResources() {
        this.mPullUpMaxOffset = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_pull_up_max_offset);
        this.mCoordinatorLayoutMinInsetsTop = (int) getContext().getResources().getDimension(com.support.panel.R$dimen.coui_panel_min_padding_top);
        this.mCoordinatorLayoutPaddingExtra = getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_normal_padding_top);
        refreshColorMask();
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext());
        initPeekHeight();
    }

    private void initView() {
        IgnoreWindowInsetsFrameLayout ignoreWindowInsetsFrameLayout = (IgnoreWindowInsetsFrameLayout) findViewById(com.support.panel.R$id.container);
        this.mContainerFrameLayout = ignoreWindowInsetsFrameLayout;
        if (ignoreWindowInsetsFrameLayout != null) {
            ignoreWindowInsetsFrameLayout.setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
        this.mOutsideView = findViewById(com.support.panel.R$id.panel_outside);
        operateBlockingAnimation();
        this.mCoordinatorLayout = findViewById(com.support.panel.R$id.coordinator);
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = (COUIPanelPercentFrameLayout) findViewById(R$id.design_bottom_sheet);
        this.mDesignBottomSheetFrameLayout = cOUIPanelPercentFrameLayout;
        cOUIPanelPercentFrameLayout.setUseNormalSmoothCorner(this.mUseNormalSmoothCorner);
        this.mDesignBottomSheetFrameLayout.setIsHandlePanel(this.mIsHandlePanel);
        this.mPanelBarView = (COUIPanelBarView) findViewById(com.support.panel.R$id.panel_drag_bar);
        this.mDesignBottomSheetFrameLayout.getLayoutParams().height = this.mIsShowInMaxHeight ? -1 : -2;
        if (isFollowHand()) {
            this.mDesignBottomSheetFrameLayout.post(new Runnable() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.5
                @Override // java.lang.Runnable
                public void run() {
                    if (COUIBottomSheetDialog.this.haveEnoughSpace()) {
                        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout;
                        int dimensionPixelOffset = COUIBottomSheetDialog.this.getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_bottom_sheet_dialog_elevation);
                        int iA = y.b.a(COUIBottomSheetDialog.this.getContext(), R$color.coui_panel_follow_hand_spot_shadow_color);
                        cOUIPanelPercentFrameLayout2.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP);
                        v5.f.j(cOUIPanelPercentFrameLayout2, 3, dimensionPixelOffset, iA, 1.0f);
                        COUIBottomSheetDialog.this.setCanPullUp(false);
                        COUIBottomSheetDialog.this.getBehavior().setDraggable(false);
                    }
                }
            });
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        }
        this.mPulledUpView = this.mDesignBottomSheetFrameLayout;
        checkInitState();
        this.mOutsideView.setOnClickListener(new View.OnClickListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (COUIBottomSheetDialog.this.mCancelable && COUIBottomSheetDialog.this.isShowing() && COUIBottomSheetDialog.this.mCanceledOnTouchOutside) {
                    COUIBottomSheetDialog.this.cancel();
                }
            }
        });
        if (!this.mBackgroundBlurBuilder.d) {
            this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        }
        updatePaddingBottom();
    }

    private void initWindow() {
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            window.setLayout(-1, -1);
            window.setGravity(80);
        }
    }

    private void initWindowInsetsListener() {
        if (this.mShouldRegisterWindowInsetsListener && getWindow() != null && this.mWindowInsetsListener == null) {
            View decorView = getWindow().getDecorView();
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = new View.OnApplyWindowInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.11
                @Override // android.view.View.OnApplyWindowInsetsListener
                public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    if (view == null || view.getLayoutParams() == null) {
                        return windowInsets;
                    }
                    if (windowInsets.equals(COUIBottomSheetDialog.this.mApplyWindowInsets)) {
                        w4.a.a(COUIBottomSheetDialog.TAG, "Window inset is not change, return!");
                        return windowInsets;
                    }
                    COUIBottomSheetDialog.this.initCoordinateInsets(windowInsets);
                    COUIBottomSheetDialog.this.initMaxHeight(windowInsets);
                    if (COUIBottomSheetDialog.this.mInputMethodManager == null) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.mInputMethodManager = (InputMethodManager) cOUIBottomSheetDialog.getContext().getSystemService("input_method");
                    }
                    COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog2.adjustResize(windowInsets, cOUIBottomSheetDialog2.mAdjustResizeEnable);
                    COUIBottomSheetDialog.this.largeScreenLimitMaxSize();
                    if (!COUIBottomSheetDialog.this.mIsExecutingDismissAnim && COUIBottomSheetDialog.this.shouldUpdatePanelMarginBottom(windowInsets)) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog3.updatePanelMarginBottom(cOUIBottomSheetDialog3.mConfiguration, windowInsets);
                    }
                    COUIBottomSheetDialog.this.mApplyWindowInsets = windowInsets;
                    view.onApplyWindowInsets(COUIBottomSheetDialog.this.mApplyWindowInsets);
                    COUIBottomSheetDialog.this.initOrRefreshNavigationView();
                    return COUIBottomSheetDialog.this.mApplyWindowInsets;
                }
            };
            this.mWindowInsetsListener = onApplyWindowInsetsListener;
            decorView.setOnApplyWindowInsetsListener(onApplyWindowInsetsListener);
        }
    }

    private boolean isBluring() {
        return this.mBackgroundBlurBuilder.f9842x;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFadeInCenter() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || cOUIPanelPercentFrameLayout.getRatio() != 2.0f) {
            return false;
        }
        if (getBehavior() != null) {
            return (getBehavior() == null || getBehavior().getState() == 4) ? false : true;
        }
        return true;
    }

    private boolean isFadeInCenterAllState() {
        return this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isFollowHand() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        return this.mAnchorView != null && (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) != null && cOUIPanelPercentFrameLayout.getRatio() == 2.0f && this.mAnchorView.isAttachedToWindow();
    }

    private boolean isInMultiWindowMode() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        return (weakReference == null || weakReference.get() == null || !COUIPanelMultiWindowUtils.isInMultiWindowMode(this.mActivityWeakReference.get())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$0(AnimationVelocityCalculator animationVelocityCalculator, ValueAnimator valueAnimator, ValueAnimator valueAnimator2) {
        float fCalculator = animationVelocityCalculator.calculator(this.mDesignBottomSheetFrameLayout.getHeight(), valueAnimator);
        w4.a.a(TAG, "DynamicFrameRateManager.getSuggestFrameRate: v " + fCalculator + " frame " + DynamicFrameRateManager.getSuggestFrameRate(fCalculator, 2));
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, ANIMATION_TYPE_ID, (int) fCalculator, (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setFrameRate$1(g gVar, float f2, float f10) {
        w4.a.a(TAG, "COUISpringAnimation DynamicFrameRateManager.getSuggestFrameRate: v " + Math.abs(f10) + " frame " + DynamicFrameRateManager.getSuggestFrameRate(f10, 2));
        DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, ANIMATION_TYPE_ID, Math.abs((int) f10), (Bundle) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void largeScreenLimitMaxSize() {
        if (this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i7 = getContext().getResources().getConfiguration().screenWidthDp;
        int i10 = getContext().getResources().getConfiguration().screenHeightDp;
        if (!this.isLargeScreenLimitMaxSize || !COUIResponsiveUtils.isLargePadWindow(getContext(), i7, i10) || COUIPanelMultiWindowUtils.isInMultiWindowMode(COUIPanelMultiWindowUtils.contextToActivity(getContext()))) {
            this.mDesignBottomSheetFrameLayout.restoreDefaultMaxSize();
            this.mDesignBottomSheetFrameLayout.setMaxHeight(getContext().getResources().getDimensionPixelOffset(com.support.panel.R$dimen.coui_panel_max_height));
            return;
        }
        int iMin = Math.min(v5.f.i(getContext()).y, v5.f.i(getContext()).x);
        int iMax = Math.max(v5.f.i(getContext()).y, v5.f.i(getContext()).x);
        this.mDesignBottomSheetFrameLayout.setMaxSize((int) COUIResponsiveUtils.calculateWidth(iMax, iMin, this.mDesignBottomSheetFrameLayout.getGridNumber(), this.mDesignBottomSheetFrameLayout.getPaddingType(), this.mDesignBottomSheetFrameLayout.getPaddingSize(), getContext()), iMin - (this.mCoordinatorLayoutMinInsetsTop * 2));
    }

    private boolean needHideKeyboardWhenSettling() {
        return ((COUIBottomSheetBehavior) getBehavior()).isCanHideKeyboard();
    }

    private int normalizePoints(int i7, int i10) {
        return Math.max(0, Math.min(i7, i10));
    }

    private void offsetViewTo() {
        int[] iArrCalculateFinalLocationOnScreen = calculateFinalLocationOnScreen(this.mAnchorView);
        this.mDesignBottomSheetFrameLayout.setX(iArrCalculateFinalLocationOnScreen[0]);
        this.mDesignBottomSheetFrameLayout.setY(iArrCalculateFinalLocationOnScreen[1]);
        this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getY();
    }

    private void operateBlockingAnimation() {
        View view = this.mOutsideView;
        if (view == null) {
            return;
        }
        if (!this.mSupportExitBlockingAnimation) {
            view.removeOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
            return;
        }
        if (this.mOSDKComputeListener == null) {
            this.mOSDKComputeListener = new ViewTreeObserver.OnComputeInternalInsetsListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.9
                public void onComputeInternalInsets(ViewTreeObserver.InternalInsetsInfo internalInsetsInfo) {
                    internalInsetsInfo.setTouchableInsets(ViewTreeObserver.InternalInsetsInfo.TOUCHABLE_INSETS_REGION);
                    if (!COUIBottomSheetDialog.this.mIsExecutingDismissAnim) {
                        internalInsetsInfo.getTouchableRegion().set(0, 0, COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getWidth(), COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRootView().getHeight());
                    } else {
                        COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getGlobalVisibleRect(COUIBottomSheetDialog.this.mTemtRect);
                        internalInsetsInfo.getTouchableRegion().set(COUIBottomSheetDialog.this.mTemtRect);
                    }
                }
            };
        }
        if (this.mOnAttatchStateChangeListener == null) {
            this.mOnAttatchStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.10
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    COUIBottomSheetDialog.this.addOSDKViewTreeObserver();
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    COUIBottomSheetDialog.this.removeOSDKViewTreeObserver();
                }
            };
        }
        this.mOutsideView.addOnAttachStateChangeListener(this.mOnAttatchStateChangeListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void outsideAlphaChange(float f2, boolean z10) {
        View view;
        View viewFindFocus;
        InputMethodManager inputMethodManager;
        float f10 = this.mCurrentOutSideAlphaStateHidden;
        if (f10 <= 0.0f) {
            f10 = 1.0f;
        }
        float f11 = this.mCurrentOutSideAlphaStateShow;
        if (f11 <= 0.0f) {
            f11 = 0.0f;
        }
        float outsideViewAlpha = getOutsideViewAlpha(f2);
        this.mCurrentOutsideAlpha = outsideViewAlpha;
        float fC = z10 ? okio.a.c(1.0f, f11, outsideViewAlpha, f11) : f10 * Math.max(0.0f, 1.0f - outsideViewAlpha);
        View view2 = this.mOutsideView;
        if (view2 != null) {
            view2.setAlpha(fC);
        }
        boolean z11 = isFollowHand() || isFadeInCenterAllState() || shouldHandlePanelUpdateNavBarColor();
        if (this.mOutsideView != null && COUIPanelMultiWindowUtils.isVirtualNavigation(getContext()) && z11 && !this.mIsInTinyScreen) {
            setNavigationBarColorAlpha(fC);
        } else if (this.mCouiPanelEdgeToEdgeEnable && (view = this.mNavigationCustomView) != null) {
            if (!this.mIsEntering) {
                f2 = Math.max(0.0f, 1.0f - f2);
            }
            view.setAlpha(f2);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || !this.mIsNeedShowKeyboard || (viewFindFocus = cOUIPanelContentLayout.findFocus()) == null || !z10 || (inputMethodManager = this.mInputMethodManager) == null) {
            return;
        }
        inputMethodManager.showSoftInput(viewFindFocus, 0);
    }

    private void refresBlurCorner() {
        if (this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f) {
            v5.c cVar = this.mBackgroundBlurBuilder;
            float f2 = this.mCornerRadius;
            cVar.f9828i = f2;
            cVar.j = f2;
            cVar.f9829k = f2;
            cVar.f9830l = f2;
            return;
        }
        v5.c cVar2 = this.mBackgroundBlurBuilder;
        float f10 = this.mCornerRadius;
        cVar2.f9828i = f10;
        cVar2.j = f10;
        cVar2.f9829k = 0.0f;
        cVar2.f9830l = 0.0f;
    }

    private void refreshColorMask() {
        int color = getContext().getResources().getColor(com.support.appcompat.R$color.coui_color_mask);
        this.mColorMask = color;
        this.mOutsideViewBackgroundAlpha = Color.alpha(color);
    }

    private void refreshMixColorLight(int i7) {
        this.mMixColorLight = argbToRgbaFloats(getContext().getColor(i7));
    }

    private void refreshParams() {
        if (COUIPanelMultiWindowUtils.isVirtualNavigation(getContext())) {
            return;
        }
        resetParentViewStyle(getContext().getResources().getConfiguration());
        resetNavigationBarColor();
    }

    private void refreshShadowEdgeDrawableCorner() {
        if (this.mShadowEdgeDrawable != null) {
            if (this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f) {
                this.mShadowEdgeDrawable.a(this.mCornerRadius);
                return;
            }
            h5.a aVar = this.mShadowEdgeDrawable;
            float f2 = this.mCornerRadius;
            aVar.b(f2, f2);
        }
    }

    private void registerApplicationConfigChangeListener() {
        getContext().registerComponentCallbacks(this.mComponentCallbacks);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerBackCallback(View view) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
            w4.a.b(TAG, "OnBackInvokedDispatcher is null！");
            return;
        }
        OnBackInvokedCallback onBackInvokedCallback = this.mOnBackInvokedCallback;
        if (onBackInvokedCallback != null) {
            try {
                onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
            } catch (Exception e10) {
                w4.a.b(TAG, "unregisterOnBackInvokedCallback fail: " + e10.getMessage());
            }
            this.mOnBackInvokedCallback = null;
        }
        OnBackInvokedCallback onBackInvokedCallback2 = new OnBackInvokedCallback() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.34
            @Override // android.window.OnBackInvokedCallback
            public void onBackInvoked() {
                if (COUIBottomSheetDialog.this.mOnBackInvokedLocalListener != null) {
                    COUIBottomSheetDialog.this.mOnBackInvokedLocalListener.onBackInvokedLocal();
                } else {
                    COUIBottomSheetDialog.this.onBackPressed();
                }
            }
        };
        this.mOnBackInvokedCallback = onBackInvokedCallback2;
        try {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback2);
        } catch (Exception e11) {
            w4.a.b(TAG, "registerOnBackInvokedCallback fail: " + e11.getMessage());
        }
    }

    private void registerBehaviorPullUpListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            this.mPanelPullUpListener = this.mCanPullUp ? getPanelPullUpListener() : null;
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
        }
    }

    private void registerPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().addOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void registerPullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(this.mPullUpToDismissPanelListener);
        }
    }

    private void releaseApplicationConfigChangeListener() {
        if (this.mComponentCallbacks != null) {
            getContext().unregisterComponentCallbacks(this.mComponentCallbacks);
        }
    }

    private void releaseApplyWindowInsetsListener() {
        Window window = getWindow();
        if (window != null) {
            window.getDecorView().setOnApplyWindowInsetsListener(null);
            this.mWindowInsetsListener = null;
        }
    }

    private void releaseBehaviorPullUpListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(null);
            this.mPanelPullUpListener = null;
        }
    }

    private void releasePullUpToDismissPanelListener() {
        if (getBehavior() instanceof COUIBottomSheetBehavior) {
            ((COUIBottomSheetBehavior) getBehavior()).setPullUpToDismissPanelListener(null);
        }
    }

    private void releaseResizeHelper() {
        COUIPanelAdjustResizeHelper cOUIPanelAdjustResizeHelper = this.mAdjustResizeHelper;
        if (cOUIPanelAdjustResizeHelper != null) {
            cOUIPanelAdjustResizeHelper.releaseData();
            this.mAdjustResizeHelper = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOSDKViewTreeObserver() {
        ViewTreeObserver viewTreeObserver = this.mOSDKViewTreeObserver;
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnComputeInternalInsetsListener(this.mOSDKComputeListener);
            this.mOSDKViewTreeObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeOnPreDrawListener() {
        View view = this.mOutsideView;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this.mOnPreDrawListener);
        }
    }

    private void resetAnimationFlag() {
        this.mAnimationFlag = 0;
    }

    private void resetNavigationBarColor() {
        setNavigationBarColor(getNavColor());
    }

    private void resetParentViewStyle(Configuration configuration) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null) {
            return;
        }
        COUIViewMarginUtil.setMargin(cOUIPanelPercentFrameLayout, 3, 0);
    }

    private void resetWindowImeAnimFlags() {
        this.mAdjustResizeEnable = true;
        int i7 = 0;
        this.mIsNeedShowKeyboard = false;
        Window window = getWindow();
        getAdjustResizeHelper().setWindowType(window.getAttributes().type);
        int i10 = window.getAttributes().softInputMode & 15;
        if (i10 != 5 || isInMultiWindowMode() || this.mIsInWindowFloatingMode) {
            i7 = i10;
        } else {
            this.mIsNeedShowKeyboard = true;
        }
        window.setSoftInputMode(i7 | 48);
    }

    public static int resolveDialogTheme(Context context, int i7) {
        if (((i7 >>> 24) & 255) >= 1) {
            return i7;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R$attr.couiBottomSheetDialogStyle, typedValue, true);
        return typedValue.resourceId;
    }

    private void restoreScreenWidth() {
        if (this.mOriginWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.screenWidthDp = this.mOriginWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "restoreScreenWidth : PreferWidth=" + this.mPreferWidth + " ,OriginWidth=" + this.mOriginWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.delPreferWidth();
            }
        } catch (Exception unused) {
            Log.d(TAG, "restoreScreenWidth : failed to updateConfiguration");
        }
    }

    private boolean reversalAnimation(final Animator.AnimatorListener animatorListener, boolean z10) {
        h hVar;
        h hVar2 = this.mTranslationAndScaleSpringAnimation;
        if (hVar2 == null || !hVar2.f10770h || (hVar = this.mAlphaSpringAnimation) == null || !hVar.f10770h) {
            return false;
        }
        if (z10) {
            hVar2.k(getRevertAnimationFinalPositionToShow());
            this.mAlphaSpringAnimation.k(getRevertAnimationFinalPositionToShow());
        } else {
            float revertAnimationFinalPositionToHide = getRevertAnimationFinalPositionToHide();
            if (this.mDesignBottomSheetFrameLayout.getRatio() == 1.0f) {
                revertAnimationFinalPositionToHide = Math.max(getRevertAnimationFinalPositionToHide(), getTranslationDistance());
            }
            this.mTranslationAndScaleSpringAnimation.k(revertAnimationFinalPositionToHide);
            this.mAlphaSpringAnimation.k(revertAnimationFinalPositionToHide);
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationStart();
            }
        }
        this.mTranslationAndScaleSpringAnimation.f(this.mTranslationAndScaleEndListener);
        y3.e eVar = new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.35
            @Override // y3.e
            public void onAnimationEnd(g gVar, boolean z11, float f2, float f10) {
                if (z11) {
                    animatorListener.onAnimationCancel(null);
                } else {
                    animatorListener.onAnimationEnd(null);
                }
            }
        };
        this.mTranslationAndScaleEndListener = eVar;
        this.mTranslationAndScaleSpringAnimation.a(eVar);
        return true;
    }

    private void saveActivityContextToGetMultiWindowInfo(Context context) {
        Activity activityD = v5.f.d(context);
        if (activityD != null) {
            this.mActivityWeakReference = new WeakReference<>(activityD);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAlphaViewAlpha(float f2) {
        View view = this.mBottomSheetDialogAlphaView;
        if (view != null) {
            view.setAlpha(f2);
        }
        if (isBluring()) {
            updateBlurAlphaParams(f2);
            h5.a aVar = this.mShadowEdgeDrawable;
            if (aVar != null) {
                aVar.setAlpha((int) (f2 * MAX_ALPHA));
            }
        }
    }

    private void setContentViewLocal(View view) {
        if (this.mIsShowInDialogFragment) {
            super.setContentView(view);
        } else {
            ensureDraggableContentLayout();
            this.mDraggableConstraintLayout.removeContentView();
            this.mDraggableConstraintLayout.addContentView(view);
            super.setContentView(this.mDraggableConstraintLayout);
        }
        this.mContentView = view;
    }

    private void setDefaultSpringStartEndValue() {
        this.mStartValueOfTranslateAnimation = 0.0f;
        this.mEndValueOfTranslateAnimation = 100.0f;
    }

    private void setFocusChangeFalseIfHasnotEdittext() {
        if (this.mFocusChange == null && hasEditText((ViewGroup) getWindow().getDecorView().getRootView())) {
            this.mFocusChange = Boolean.TRUE;
        }
    }

    private void setFrameRate(final ValueAnimator valueAnimator) {
        if (!this.mIsVSdk || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i7 = this.mADFRFeatureType;
        if (i7 == 2) {
            final AnimationVelocityCalculator animationVelocityCalculator = new AnimationVelocityCalculator(valueAnimator);
            valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.coui.appcompat.panel.b
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                    this.f3389a.lambda$setFrameRate$0(animationVelocityCalculator, valueAnimator, valueAnimator2);
                }
            });
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.21
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    w4.a.a(COUIBottomSheetDialog.TAG, "LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                }
            });
        } else if (i7 == 1) {
            valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.22
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    w4.a.a(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    w4.a.a(COUIBottomSheetDialog.TAG, "LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, COUIBottomSheetDialog.ANIMATION_TYPE_ID, -1, (Bundle) null);
                }
            });
        } else if (i7 == 0) {
            w4.a.a(TAG, "LEVEL_DEFAULT do nothing");
        }
    }

    private void setNavigation() {
        if (!this.mIsGestureNavigation) {
            getWindow().setDecorFitsSystemWindows(false);
            getWindow().setNavigationBarContrastEnforced(false);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 512);
            getWindow().setNavigationBarContrastEnforced(false);
            setNavigationBarColor(0);
        }
    }

    private void setNavigationBarColor(int i7) {
        if (unNeedNavigationCustomView()) {
            getWindow().setNavigationBarColor(i7);
        } else {
            getWindow().setNavigationBarColor(0);
        }
        setNavigationCustomViewColor(i7);
        w4.a.a(TAG, "setNavigationBarColor color: " + Integer.toHexString(i7));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNavigationBarColorAlpha(float f2) {
        if (this.mColorMask == 0) {
            return;
        }
        int i7 = (int) (f2 * this.mOutsideViewBackgroundAlpha);
        if (i7 > 0) {
            setNavigationBarColor(Color.argb(i7, 0, 0, 0));
        } else {
            setNavigationBarColor(0);
            getWindow().setNavigationBarContrastEnforced(false);
        }
    }

    private void setNavigationCustomViewColor(int i7) {
        View view;
        if (unNeedNavigationCustomView() || (view = this.mNavigationCustomView) == null) {
            return;
        }
        if (this.mCouiPanelEdgeToEdgeEnable) {
            view.setBackground(getNavigationDrawable(i7));
        } else {
            view.setBackgroundColor(i7);
        }
    }

    private void setNavigationCustomViewHeight(WindowInsets windowInsets) {
        if (unNeedNavigationCustomView() || windowInsets == null || this.mNavigationCustomView == null) {
            return;
        }
        int i7 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        this.mNavigationCustomView.getLayoutParams().height = Math.max(0, i7);
    }

    private void setPanelHeight() {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelContentLayout.getLayoutParams();
            int i7 = this.mPanelHeight;
            if (i7 != 0) {
                layoutParams.height = i7;
            }
            this.mDraggableConstraintLayout.setLayoutParams(layoutParams);
        }
        WindowInsets windowInsets = this.mApplyWindowInsets;
        if (windowInsets != null) {
            initMaxHeight(windowInsets);
        }
    }

    private void setPanelWidth() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            int i7 = this.mPanelWidth;
            if (i7 != 0) {
                layoutParams.width = i7;
            }
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPulledUpViewPaddingBottom(int i7) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout;
        if (this.mPulledUpView == null || (cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout) == null) {
            return;
        }
        if (TextUtils.equals(cOUIPanelPercentFrameLayout.getClass().getSimpleName(), this.mPulledUpView.getClass().getSimpleName())) {
            i7 += this.mPanelPaddingBottom;
        }
        View view = this.mPulledUpView;
        view.setPadding(view.getPaddingLeft(), this.mPulledUpView.getPaddingTop(), this.mPulledUpView.getPaddingRight(), i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setShadowEdgeDrawableCallback(View view) {
        h5.a aVar = this.mShadowEdgeDrawable;
        if (aVar != null) {
            aVar.setCallback(view);
        }
    }

    private void setSpringStartPosition(float f2) {
        i iVar = this.mAppearSpringAnim;
        iVar.f8371b = f2;
        iVar.f8372c = true;
    }

    private void setStatusBarTransparentAndFont(Window window) {
        if (window == null) {
            return;
        }
        View decorView = window.getDecorView();
        int systemUiVisibility = decorView.getSystemUiVisibility();
        int i7 = systemUiVisibility | 1024;
        window.setStatusBarColor(0);
        window.addFlags(Integer.MIN_VALUE);
        decorView.setSystemUiVisibility(x1.d.v(getContext()) ? i7 & (-8209) : systemUiVisibility | 9472);
    }

    private void setStrokeEffectEnable(boolean z10) {
        if (this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        if (this.mShadowEdgeDrawable == null) {
            initShadowEdgeDrawable();
        }
        if (!isBluring()) {
            h5.a aVar = this.mShadowEdgeDrawable;
            if (aVar.d) {
                aVar.d = false;
                aVar.invalidateSelf();
                return;
            }
            return;
        }
        if (z10) {
            h5.a aVar2 = this.mShadowEdgeDrawable;
            if (!aVar2.d) {
                aVar2.d = true;
                aVar2.invalidateSelf();
                return;
            }
            return;
        }
        h5.a aVar3 = this.mShadowEdgeDrawable;
        if (aVar3.d) {
            aVar3.d = false;
            aVar3.invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldHandlePanelUpdateNavBarColor() {
        if (this.mIsHandlePanel) {
            return COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldUpdatePanelMarginBottom(WindowInsets windowInsets) {
        return windowInsets == null || this.mApplyWindowInsets == null || this.mDesignBottomSheetFrameLayout == null || windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom != this.mApplyWindowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom || this.mPanelRatio != this.mDesignBottomSheetFrameLayout.getRatio();
    }

    private void snapToTop() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mSnapStartBottom = cOUIPanelPercentFrameLayout.getBottom();
        }
        this.mIsAppearSpringAnimStared = true;
        this.mAppearSpringAnim.d();
    }

    private void startListeningForBackCallbacks(View view) {
        if (view.isAttachedToWindow()) {
            registerBackCallback(view);
        } else {
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.33
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view2) {
                    COUIBottomSheetDialog.this.registerBackCallback(view2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view2) {
                    view2.removeOnAttachStateChangeListener(this);
                    if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout != null) {
                        COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                        cOUIBottomSheetDialog.stopListeningForBackCallbacks(cOUIBottomSheetDialog.mDesignBottomSheetFrameLayout);
                    }
                }
            });
        }
    }

    private void startReleaseAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startReleaseAnimInTinyScreen(float f2, float f10, float f11, Animator.AnimatorListener animatorListener) {
        this.mPanelViewTranslationAnimationSet.playTogether(createPanelTranslateAnimation(f2, f10, this.mTranslateHidingDuration, new x3.b(3)), createOutsideAlphaAnimation(false, DEFAULT_ALPHA_HIDING_ANIMATOR_DURATION, new x3.b(0)));
        startReleaseAnim(animatorListener);
    }

    private void startShowingAnim(Animator.AnimatorListener animatorListener) {
        if (animatorListener != null) {
            this.mPanelViewTranslationAnimationSet.addListener(animatorListener);
        }
        this.mPanelViewTranslationAnimationSet.start();
    }

    private void startShowingAnimInTinyScreen(int i7, Animator.AnimatorListener animatorListener) {
        this.mPanelViewTranslationAnimationSet.playTogether(createOutsideAlphaAnimation(true, SHOW_HEIGHT_ANIM_DURATION_IN_TINY_SCREEN, (PathInterpolator) OUTSIDE_ALPHA_ANIM_INTERPOLATOR));
        setSpringStartPosition(this.mFirstShowCollapsed ? this.mPeekHeight : getContentViewHeightWithMargins() + i7);
        snapToTop();
        startShowingAnim(animatorListener);
    }

    private void stopCurrentRunningViewTranslationAnim() {
        AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
        if (animatorSet != null && animatorSet.isRunning()) {
            this.mIsInterruptingAnim = true;
            this.mPanelViewTranslationAnimationSet.end();
        }
        h hVar = this.mTranslationAndScaleSpringAnimation;
        if (hVar != null && hVar.f10770h) {
            hVar.c();
        }
        h hVar2 = this.mAlphaSpringAnimation;
        if (hVar2 != null && hVar2.f10770h) {
            hVar2.c();
        }
        if (this.mIsInTinyScreen && this.mIsAppearSpringAnimStared) {
            i iVar = this.mAppearSpringAnim;
            iVar.getClass();
            if (Looper.myLooper() != Looper.getMainLooper()) {
                throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
            }
            if (iVar.f8374f) {
                iVar.a(true);
            }
        }
    }

    private void stopFeedbackAnimation() {
        a6.d dVar = this.mDisableFastCloseFeedbackSpring;
        if (dVar == null || dVar.f110c.f106b == 0.0d) {
            return;
        }
        dVar.b();
        this.mDisableFastCloseFeedbackSpring = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopListeningForBackCallbacks(View view) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = view.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null || (onBackInvokedCallback = this.mOnBackInvokedCallback) == null) {
            return;
        }
        onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        this.mOnBackInvokedCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void superDismiss() {
        if (DEBUG) {
            Log.d(TAG, "superDismiss");
        }
        try {
            this.mIsRevertAnimationFromSettlingAnimation = false;
            super.dismiss();
            OnAnimationListener onAnimationListener = this.mAnimationListener;
            if (onAnimationListener != null) {
                onAnimationListener.onDismissAnimationEnd();
            }
            this.mIsExecutingDismissAnim = false;
        } catch (Exception e10) {
            Log.e(TAG, e10.getMessage(), e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void translateUpdate(float f2) {
        if (this.mDesignBottomSheetFrameLayout != null) {
            if (!isBluring() || Color.alpha(this.mColorMask) <= 0) {
                this.mDesignBottomSheetFrameLayout.setTranslationY(f2);
            } else {
                this.mDesignBottomSheetFrameLayout.setTranslationY(Math.round(f2));
            }
            if (!this.mIsInterruptingAnim) {
                this.mCurrentParentViewTranslationY = f2;
            }
            this.mIsInterruptingAnim = false;
        }
    }

    private boolean unNeedNavigationCustomView() {
        return this.mIsGestureNavigation || this.mDesignBottomSheetFrameLayout == null;
    }

    private void updateBlurAlphaParams(float f2) {
        float fMax = Math.max(0.0f, Math.min(1.0f, f2));
        float[] fArr = this.mMixColorLight;
        float[] fArr2 = {fArr[0], fArr[1], fArr[2], fArr[3] * fMax};
        float[] fArr3 = this.mMixColorDark;
        float[] fArr4 = {fArr3[0], fArr3[1], fArr3[2], fArr3[3] * fMax};
        float[] fArr5 = this.mBlendColorLight;
        float[] fArr6 = {fArr5[0], fArr5[1], fArr5[2], fArr5[3] * fMax};
        float[] fArr7 = this.mBlendColorDark;
        float[] fArr8 = {fArr7[0], fArr7[1], fArr7[2], fArr7[3] * fMax};
        int iRound = Math.round(this.mBlurRadius * fMax);
        v5.c cVar = this.mBackgroundBlurBuilder;
        cVar.f9835q = fArr2;
        cVar.f9836r = fArr4;
        cVar.f9833o = fArr6;
        cVar.f9834p = fArr8;
        cVar.f9831m = iRound;
        cVar.c();
    }

    private void updateBottomSheetCenterVertical() {
        View view = this.mCoordinatorLayout;
        if (view == null) {
            Log.w(TAG, "updateBottomSheetCenterVertical: directly return for mCoordinatorLayout is null");
            return;
        }
        if (this.mDesignBottomSheetFrameLayout == null) {
            Log.i(TAG, "updateBottomSheetCenterVertical: directly return for mDesignBottomSheetFrameLayout is null");
            return;
        }
        int measuredHeight = view.getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = this.mDesignBottomSheetFrameLayout.getLayoutParams();
        int iMax = (int) Math.max(0.0f, ((measuredHeight - (layoutParams instanceof ViewGroup.MarginLayoutParams ? ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : 0)) / this.mDesignBottomSheetFrameLayout.getRatio()) - (this.mDesignBottomSheetFrameLayout.getHeight() / this.mDesignBottomSheetFrameLayout.getRatio()));
        if (this.mDesignBottomSheetFrameLayout.getBottom() + iMax <= measuredHeight) {
            this.mDesignBottomSheetFrameLayout.setY(iMax);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBottomSheetDialogAlphaView() {
        if (!isBluring()) {
            this.mBottomSheetDialogAlphaView = this.mDesignBottomSheetFrameLayout;
            return;
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mBottomSheetDialogAlphaView = cOUIPanelPercentFrameLayout.getChildAt(0);
        }
    }

    private void updateFitToContents() {
        if (this.mIsHandlePanel) {
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout == null) {
                Log.e(TAG, "updateFitToContents: mDesignBottomSheetFrameLayout is null");
            } else {
                COUIBottomSheetBehavior.from(cOUIPanelPercentFrameLayout).setFitToContents(COUIPanelMultiWindowUtils.isNormalLandScreen(getContext(), this.mConfiguration));
            }
        }
    }

    private void updateListeningForBackCallbacks() {
        if (this.mCancelable) {
            startListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
        } else {
            stopListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
        }
    }

    private void updatePaddingBottom() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            this.mPanelPaddingBottom = cOUIPanelPercentFrameLayout.getRatio() == 2.0f ? 0 : this.mDefaultPaddingBottom;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout2 = this.mDesignBottomSheetFrameLayout;
            cOUIPanelPercentFrameLayout2.setPaddingRelative(cOUIPanelPercentFrameLayout2.getPaddingStart(), this.mDesignBottomSheetFrameLayout.getPaddingTop(), this.mDesignBottomSheetFrameLayout.getPaddingEnd(), this.mPanelPaddingBottom);
            ((COUIBottomSheetBehavior) getBehavior()).setPanelPaddingBottom(this.mPanelPaddingBottom);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePanelMarginBottom(Configuration configuration, WindowInsets windowInsets) {
        if (windowInsets == null || configuration == null || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int panelMarginBottom = COUIPanelMultiWindowUtils.getPanelMarginBottom(getContext(), configuration, windowInsets, this.mIsHandlePanel, this.mCouiPanelEdgeToEdgeEnable);
        v.e eVar = (v.e) this.mDesignBottomSheetFrameLayout.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) eVar).bottomMargin != panelMarginBottom) {
            ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = panelMarginBottom;
        }
    }

    public boolean canPullUp() {
        return this.mCanPullUp;
    }

    public void delPreferWidth() {
        restoreScreenWidth();
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        Log.d(TAG, "delPreferWidth");
    }

    @Override // androidx.appcompat.app.n0, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        stopFeedbackAnimation();
        dismiss(true);
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        int action = motionEvent.getAction();
        if ((action == 1 || action == 3) && (cOUIPanelContentLayout = this.mDraggableConstraintLayout) != null && cOUIPanelContentLayout.mIsTurnOnAnim) {
            cOUIPanelContentLayout.mIsTurnOnAnim = false;
            cOUIPanelContentLayout.dragBgEndAnim();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public void doBlurInternal() {
        this.mDesignBottomSheetFrameLayout.setUseBackgroundBlur(this.mBackgroundBlurBuilder.d);
        v5.c cVar = this.mBackgroundBlurBuilder;
        if (cVar.d) {
            cVar.f9823c = this.mDesignBottomSheetFrameLayout;
            applyBlurParams();
            if (pa.d.l() <= 37) {
                this.mBackgroundBlurBuilder.f9832n = x1.j.g(getContext(), com.support.appcompat.R$attr.couiRoundCornerXXXXLWeight);
            } else {
                this.mBackgroundBlurBuilder.f9832n = getContext().getResources().getFloat(R$dimen.weight_16_1_large);
            }
            refresBlurCorner();
            this.mBackgroundBlurBuilder.a();
        }
    }

    public COUIPanelAdjustResizeHelper getAdjustResizeHelper() {
        if (this.mAdjustResizeHelper == null) {
            this.mAdjustResizeHelper = new COUIPanelAdjustResizeHelper();
        }
        return this.mAdjustResizeHelper;
    }

    public boolean getCanPerformHapticFeedback() {
        return this.mCanPerformHapticFeedback;
    }

    public Button getCenterButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(R.id.button3);
        }
        return null;
    }

    public View getContentView() {
        return this.mContentView;
    }

    public int getDialogHeight() {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            return cOUIPanelPercentFrameLayout.getHeight();
        }
        return 0;
    }

    public int getDialogMaxHeight() {
        View view = this.mCoordinatorLayout;
        if (view != null) {
            return view.getMeasuredHeight();
        }
        return 0;
    }

    public COUIPanelContentLayout getDragableLinearLayout() {
        return this.mDraggableConstraintLayout;
    }

    public boolean getIsHandlePanel() {
        return this.mIsHandlePanel;
    }

    public boolean getIsInWindowFloatingMode() {
        return this.mIsInWindowFloatingMode;
    }

    public Button getLeftButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(R.id.button2);
        }
        return null;
    }

    public float getOutsideViewAlpha(float f2) {
        return !this.mIsInTinyScreen ? f2 : Math.max(0.0f, f2 - 0.5f) * 2.0f;
    }

    public int getPeekHeight() {
        return this.mPeekHeight;
    }

    public Button getRightButton() {
        if (getWindow() != null) {
            return (Button) getWindow().findViewById(R.id.button1);
        }
        return null;
    }

    @Override // android.app.Dialog
    public void hide() {
        COUIPanelContentLayout cOUIPanelContentLayout;
        if (!this.mIsShowInDialogFragment || (cOUIPanelContentLayout = this.mDraggableConstraintLayout) == null || cOUIPanelContentLayout.findFocus() == null) {
            super.hide();
        }
    }

    public void hideDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(4);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        setHideDragViewHeight();
        this.mDraggableConstraintLayout.getDrawLayout().setVisibility(4);
        if (this.mDraggableConstraintLayout.getDragBgView() != null) {
            this.mDraggableConstraintLayout.getDragBgView().setVisibility(8);
        }
    }

    public boolean isFirstShowCollapsed() {
        return this.mFirstShowCollapsed;
    }

    public boolean isPanelHeightChangeAnimRunning() {
        return ((COUIBottomSheetBehavior) getBehavior()).isPanelHeightChangeAnimRunning();
    }

    public boolean isSkipCollapsed() {
        return this.mSkipCollapsed;
    }

    @Override // q0.d
    public void onAnimationEnd(q0.g gVar, boolean z10, float f2, float f10) {
        this.mIsAppearSpringAnimStared = false;
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null && this.mSnapStartBottom != -1) {
            cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), this.mSnapStartBottom);
        }
        this.mSnapStartBottom = -1;
        BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener = this.mBottomSheetDialogAnimatorListener;
        if (bottomSheetDialogAnimatorListener != null) {
            bottomSheetDialogAnimatorListener.onBottomSheetDialogExpanded();
        }
    }

    @Override // q0.e
    public void onAnimationUpdate(q0.g gVar, float f2, float f10) {
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout == null || this.mSnapStartBottom == -1) {
            return;
        }
        if (f2 < 0.0f) {
            cOUIPanelPercentFrameLayout.layout(cOUIPanelPercentFrameLayout.getLeft(), this.mDesignBottomSheetFrameLayout.getTop(), this.mDesignBottomSheetFrameLayout.getRight(), (int) (this.mSnapStartBottom - f2));
        }
        this.mDesignBottomSheetFrameLayout.setTranslationY(Math.round(f2));
        if (!this.mIsInterruptingAnim) {
            this.mCurrentParentViewTranslationY = this.mDesignBottomSheetFrameLayout.getTranslationY();
        }
        this.mIsInterruptingAnim = false;
    }

    @Override // com.google.android.material.bottomsheet.n, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        enforceChangeScreenWidth();
        refreshParams();
        resetWindowImeAnimFlags();
        setStatusBarTransparentAndFont(getWindow());
        registerPreDrawListener();
        registerApplicationConfigChangeListener();
        registerBehaviorPullUpListener();
        registerPullUpToDismissPanelListener();
        initWindowInsetsListener();
        setNavigation();
        if (this.mDesignBottomSheetFrameLayout != null) {
            updateListeningForBackCallbacks();
        }
        if (!this.mIsExecutingDismissAnim) {
            updatePanelMarginBottom(this.mConfiguration, this.mApplyWindowInsets);
        }
        doBlur();
        updateBottomSheetDialogAlphaView();
        u3.f.a(this);
    }

    @Override // androidx.activity.k, android.app.Dialog
    public void onBackPressed() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (weakReference != null && weakReference.get() != null && this.mIsExecutingDismissAnim) {
            this.mActivityWeakReference.get().onBackPressed();
        }
        super.onBackPressed();
    }

    @Override // com.google.android.material.bottomsheet.n, androidx.appcompat.app.n0, androidx.activity.k, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mConfiguration = getContext().getResources().getConfiguration();
        int identifier = getContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.mStatusBarHeight = getContext().getResources().getDimensionPixelSize(identifier);
        }
        if (this.mIsInTinyScreen) {
            initPhysics();
        }
        initBehavior();
        initWindow();
        initDraggableConstraintLayoutSize();
        if (this.mFrameRate && pa.d.a(34, 10)) {
            this.mADFRFeatureType = DynamicFrameRateManager.getDynamicFrameRateType();
            this.mIsVSdk = true;
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        releaseResizeHelper();
        releaseApplyWindowInsetsListener();
        cancelAnim(this.mPanelViewTranslationAnimationSet);
        cancelAnim(this.mTranslationAndScaleSpringAnimation);
        cancelAnim(this.mAlphaSpringAnimation);
        releaseApplicationConfigChangeListener();
        releaseBehaviorPullUpListener();
        releasePullUpToDismissPanelListener();
        restoreScreenWidth();
        setShadowEdgeDrawableCallback(null);
        u3.f.f(this);
        super.onDetachedFromWindow();
    }

    @Override // u3.l
    public CharSequence onDump() {
        StringBuilder sb = new StringBuilder("COUIBottomSheetDialog: strokeEnabled=");
        h5.a aVar = this.mShadowEdgeDrawable;
        sb.append(aVar != null && aVar.d);
        return sb.toString();
    }

    @Override // u3.l
    public void onMaterialStateChange(int i7, boolean z10) {
        if (i7 == 1) {
            setStrokeEffectEnable(z10);
        }
    }

    @Override // android.app.Dialog
    public void onRestoreInstanceState(Bundle bundle) {
        this.mFocusChange = Boolean.valueOf(bundle.getBoolean(STATE_FOCUS_CHANGES, getFocusChange()));
        this.mLastStaticState = bundle.getInt(STATE_LAST_STATIC_CHANGES, 3);
        super.onRestoreInstanceState(bundle);
    }

    @Override // androidx.activity.k, android.app.Dialog
    public Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.putBoolean(STATE_FOCUS_CHANGES, getFocusChange());
        bundleOnSaveInstanceState.putInt(STATE_LAST_STATIC_CHANGES, this.mLastStaticState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z10) {
        if (z10) {
            setFocusChangeFalseIfHasnotEdittext();
        }
        super.onWindowFocusChanged(z10);
    }

    public void refresh() {
        if (this.mDraggableConstraintLayout == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(null, R$styleable.COUIBottomSheetDialog, 0, R$style.DefaultBottomSheetDialog);
        this.mPanelDragViewDrawable = getTypedArrayDrawable(typedArrayObtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelDragViewIcon, R$drawable.coui_panel_drag_view);
        this.mPanelDragViewDrawableTintColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelDragViewTintColor, x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorControls));
        this.mPanelBackground = getTypedArrayDrawable(typedArrayObtainStyledAttributes, R$styleable.COUIBottomSheetDialog_panelBackground, R$drawable.coui_default_panel_bg_without_shadow);
        this.mPanelBackgroundTintColor = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIBottomSheetDialog_panelBackgroundTintColor, x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorSurface));
        typedArrayObtainStyledAttributes.recycle();
        Drawable drawable = this.mPanelDragViewDrawable;
        if (drawable != null && this.mDraggableConstraintLayout != null) {
            drawable.setTint(this.mPanelDragViewDrawableTintColor);
            this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
            this.mDraggableConstraintLayout.refresh();
        }
        this.mBackgroundBlurBuilder.f9843y = this.mPanelBackgroundTintColor;
        if (this.mPanelBackground != null) {
            if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
                setNavigationBarColor(getNavColor());
            }
            this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
            if (isBluring()) {
                applyBlurParams();
                if (this.mDesignBottomSheetFrameLayout.isAttachedToWindow()) {
                    doBlurInternal();
                }
            } else {
                COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
                if (cOUIPanelPercentFrameLayout != null) {
                    cOUIPanelPercentFrameLayout.setBackground(this.mPanelBackground);
                }
                COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
                if (cOUIPanelContentLayout != null) {
                    cOUIPanelContentLayout.setBackground(this.mIsShowInDialogFragment ? this.mPanelBackground : null);
                }
            }
        }
        if (this.mShadowEdgeDrawable != null) {
            applyShadowEdgeParams();
        }
    }

    public void setAnchorView(View view) {
        if (view != null) {
            Log.e(TAG, "setAnchorView: ---------");
            this.mAnchorView = view;
            getBehavior().setDraggable(false);
        }
    }

    public void setAnimationListener(OnAnimationListener onAnimationListener) {
        this.mAnimationListener = onAnimationListener;
    }

    public void setBackgroundBlur(boolean z10) {
        setBackgroundBlur(z10, v5.a.MID_END);
    }

    public void setBlurryStateChangeListener(v5.b bVar) {
        this.mBlurryStateChangeListener = bVar;
        bVar.onBlurryStateChanged(isBluring());
    }

    public void setBottomButtonBar(boolean z10, String str, View.OnClickListener onClickListener, String str2, View.OnClickListener onClickListener2, String str3, View.OnClickListener onClickListener3) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setUpBottomBar(z10, str, onClickListener, str2, onClickListener2, str3, onClickListener3);
    }

    public void setBottomSheetDialogAnimatorListener(BottomSheetDialogAnimatorListener bottomSheetDialogAnimatorListener) {
        this.mBottomSheetDialogAnimatorListener = bottomSheetDialogAnimatorListener;
    }

    public void setCanPerformHapticFeedback(boolean z10) {
        this.mCanPerformHapticFeedback = z10;
    }

    public void setCanPullUp(boolean z10) {
        if (this.mCanPullUp != z10) {
            this.mCanPullUp = z10;
            if (getBehavior() instanceof COUIBottomSheetBehavior) {
                this.mPanelPullUpListener = this.mCanPullUp ? getPanelPullUpListener() : null;
                ((COUIBottomSheetBehavior) getBehavior()).setPullUpListener(this.mPanelPullUpListener);
            }
        }
    }

    @Override // com.google.android.material.bottomsheet.n, android.app.Dialog
    public void setCancelable(boolean z10) {
        super.setCancelable(z10);
        if (this.mCancelable != z10) {
            this.mCancelable = z10;
            if (this.mDesignBottomSheetFrameLayout == null || getWindow() == null) {
                return;
            }
            updateListeningForBackCallbacks();
        }
    }

    @Override // com.google.android.material.bottomsheet.n, android.app.Dialog
    public void setCanceledOnTouchOutside(boolean z10) {
        super.setCanceledOnTouchOutside(z10);
        if (z10 && !this.mCancelable) {
            this.mCancelable = true;
            if (this.mDesignBottomSheetFrameLayout != null && getWindow() != null) {
                startListeningForBackCallbacks(this.mDesignBottomSheetFrameLayout);
            }
        }
        this.mCanceledOnTouchOutside = z10;
    }

    public void setCenterButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setCenterButton(str, onClickListener);
    }

    @Override // com.google.android.material.bottomsheet.n, androidx.appcompat.app.n0, androidx.activity.k, android.app.Dialog
    public void setContentView(int i7) {
        setContentView(getLayoutInflater().inflate(i7, (ViewGroup) null));
    }

    public void setCouiPanelEdgeToEdgeEnable(boolean z10) {
        if (this.mCouiPanelEdgeToEdgeEnable != z10) {
            this.mCouiPanelEdgeToEdgeEnable = z10;
            initPeekHeight();
            getAdjustResizeHelper().setCouiPanelEdgeToEdgeEnable(this.mCouiPanelEdgeToEdgeEnable);
        }
    }

    public void setDialogOffsetListener(DialogOffsetListener dialogOffsetListener) {
        this.mDialogOffsetListener = dialogOffsetListener;
    }

    public void setDisableSubExpand(boolean z10) {
        this.mDisableSubExpand = z10;
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout) {
        setDragableLinearLayout(cOUIPanelContentLayout, false);
    }

    public void setDraggable(boolean z10) {
        if (this.mIsDraggable != z10) {
            this.mIsDraggable = z10;
            getBehavior().setDraggable(this.mIsDraggable);
        }
    }

    @Deprecated
    public void setExecuteNavColorAnimAfterDismiss(boolean z10) {
        this.mIsExecuteNavColorAnimAfterDismiss = z10;
    }

    @Deprecated
    public void setFinalNavColorAfterDismiss(int i7) {
        this.mFinalNavColorAfterDismiss = i7;
    }

    public void setFirstShowCollapsed(boolean z10) {
        this.mFirstShowCollapsed = z10;
    }

    public void setFollowWindowChange(boolean z10) {
        this.mFocusChange = Boolean.valueOf(z10);
    }

    public void setGlobalDrag(boolean z10) {
        this.mGlobalDrag = z10;
    }

    public void setHandleViewHasPressAnim(boolean z10) {
        if (this.mHandleViewHasPressAnim != z10) {
            this.mHandleViewHasPressAnim = z10;
            COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
            if (cOUIPanelContentLayout == null) {
                return;
            }
            if (z10) {
                cOUIPanelContentLayout.setDragViewPressAnim(true);
            } else {
                cOUIPanelContentLayout.removeDragViewPressAnim();
            }
        }
    }

    public void setHeight(int i7) {
        this.mPanelHeight = i7;
        setPanelHeight();
    }

    public void setHeightChangeAnim(boolean z10) {
        ((COUIBottomSheetBehavior) getBehavior()).setHeightChangeAnim(z10);
    }

    public void setHideDragViewHeight(int i7) {
        COUIPanelContentLayout cOUIPanelContentLayout;
        this.mHideDragViewHeight = i7;
        if (this.mIsHandlePanel || (cOUIPanelContentLayout = this.mDraggableConstraintLayout) == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        setHideDragViewHeight();
    }

    public void setIsHandlePanel(boolean z10) {
        if (this.mIsHandlePanel != z10) {
            this.mIsHandlePanel = z10;
            if (this.mDraggableConstraintLayout == null) {
                return;
            }
            if (z10) {
                showDragView();
            } else {
                hideDragView();
            }
        }
    }

    public void setIsInTinyScreen(boolean z10, boolean z11) {
        this.mIsInTinyScreen = z10;
        this.mIsFullScreenInTinyScreen = z11;
    }

    public void setIsInWindowFloatingMode(boolean z10) {
        this.mIsInWindowFloatingMode = z10;
    }

    public void setIsNeedOutsideViewAnim(boolean z10) {
        this.mIsNeedOutsideViewAnim = z10;
    }

    public void setIsShowInMaxHeight(boolean z10) {
        this.mIsShowInMaxHeight = z10;
        int i7 = z10 ? -1 : -2;
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setLayoutAtMaxHeight(z10);
        }
        COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
        if (cOUIPanelPercentFrameLayout != null) {
            ViewGroup.LayoutParams layoutParams = cOUIPanelPercentFrameLayout.getLayoutParams();
            layoutParams.height = i7;
            this.mDesignBottomSheetFrameLayout.setLayoutParams(layoutParams);
            ((COUIBottomSheetBehavior) getBehavior()).setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
        }
    }

    public void setLeftButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setLeftButton(str, onClickListener);
    }

    public void setNavColor(int i7) {
        this.mNavColor = i7;
        if (getWindow() != null) {
            setNavigationBarColor(getNavColor());
        }
    }

    public void setOnBackInvokedLocalListener(OnBackInvokedLocalListener onBackInvokedLocalListener) {
        this.mOnBackInvokedLocalListener = onBackInvokedLocalListener;
    }

    public void setOnPanelHeightChangeAnimListener(COUIBottomSheetBehavior.OnPanelHeightChangeAnimListener onPanelHeightChangeAnimListener) {
        ((COUIBottomSheetBehavior) getBehavior()).setOnPanelHeightChangeAnimListener(onPanelHeightChangeAnimListener);
    }

    public void setOutSideViewTouchListener(View.OnTouchListener onTouchListener) {
        if (this.mOutsideView == null) {
            this.mOutsideView = findViewById(com.support.panel.R$id.panel_outside);
        }
        this.mOutSideViewTouchListener = onTouchListener;
        View view = this.mOutsideView;
        if (view != null) {
            view.setOnTouchListener(onTouchListener);
        }
    }

    public void setOutsideMaskColor(int i7) {
        this.mColorMask = i7;
        View view = this.mOutsideView;
        if (view != null) {
            view.setBackgroundColor(i7);
        }
    }

    public void setPanelBackground(Drawable drawable) {
        if (this.mDesignBottomSheetFrameLayout == null || drawable == null || this.mPanelBackground == drawable) {
            return;
        }
        this.mPanelBackground = drawable;
        if (this.mBackgroundBlurBuilder.d) {
            return;
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            if (!this.mIsShowInDialogFragment) {
                drawable = null;
            }
            cOUIPanelContentLayout.setBackground(drawable);
        }
        this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
    }

    public void setPanelBackgroundTintColor(int i7) {
        if (this.mDesignBottomSheetFrameLayout == null || this.mPanelBackground == null || this.mPanelBackgroundTintColor == i7) {
            return;
        }
        this.mPanelBackgroundTintColor = i7;
        if (getWindow() != null && !COUINavigationBarUtil.isGestureNavigation(getContext())) {
            setNavigationBarColor(getNavColor());
        }
        this.mPanelBackground.setTint(this.mPanelBackgroundTintColor);
        v5.c cVar = this.mBackgroundBlurBuilder;
        cVar.f9843y = i7;
        if (cVar.d) {
            if (this.mPanelBackgroundTintColor == x1.j.d(getContext(), com.support.appcompat.R$attr.couiColorSurfaceWithCard)) {
                refreshMixColorLight(R$color.coui_bottomdialog_list_mix_blur_light_with_card);
                applyBlurParams();
                this.mBackgroundBlurBuilder.c();
                return;
            }
            return;
        }
        this.mDesignBottomSheetFrameLayout.setBackground(this.mPanelBackground);
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout != null) {
            cOUIPanelContentLayout.setBackground(this.mIsShowInDialogFragment ? this.mPanelBackground : null);
        }
    }

    public void setPanelBarViewColor(int i7) {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setBarColor(i7);
        }
    }

    public void setPanelDismissTranslateDuration(float f2) {
        this.mTranslateHidingDuration = f2;
    }

    public void setPanelDragViewDrawable(Drawable drawable) {
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || drawable == null || this.mPanelDragViewDrawable == drawable) {
            return;
        }
        this.mPanelDragViewDrawable = drawable;
        cOUIPanelContentLayout.setDragViewDrawable(drawable);
    }

    public void setPanelDragViewDrawableTintColor(int i7) {
        Drawable drawable;
        if (this.mDraggableConstraintLayout == null || (drawable = this.mPanelDragViewDrawable) == null || this.mPanelDragViewDrawableTintColor == i7) {
            return;
        }
        this.mPanelDragViewDrawableTintColor = i7;
        drawable.setTint(i7);
        this.mDraggableConstraintLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
    }

    public void setPeekHeight(int i7) {
        this.mPeekHeight = i7;
    }

    public void setPhysicsParams(float f2, float f10) {
        this.mAppearStiffness = f2;
        this.mAppearDampingRatio = f10;
    }

    public void setPreferWidth(int i7) {
        this.mPreferWidth = i7;
        a0.c.y(new StringBuilder("setPreferWidth =："), this.mPreferWidth, TAG);
    }

    public void setRegisterConfigurationChangeCallBack(boolean z10) {
        this.mRegisterConfigurationChangeCallBack = z10;
    }

    public void setRightButton(String str, View.OnClickListener onClickListener) {
        ensureDraggableContentLayout();
        this.mDraggableConstraintLayout.setRightButton(str, onClickListener);
    }

    public void setShouldRegisterWindowInsetsListener(boolean z10) {
        this.mShouldRegisterWindowInsetsListener = z10;
    }

    public void setShowInDialogFragment(boolean z10) {
        this.mIsShowInDialogFragment = z10;
    }

    public void setSkipCollapsed(boolean z10) {
        this.mSkipCollapsed = z10;
    }

    public void setSupportExitBlockingAnimation(boolean z10) {
        if (!pa.d.a(34, 10) || this.mSupportExitBlockingAnimation == z10) {
            return;
        }
        this.mSupportExitBlockingAnimation = z10;
        operateBlockingAnimation();
    }

    public void setUseNormalSmoothCorner(boolean z10) {
        if (ra.i.g() && ra.i.h() && pa.d.l() > 37) {
            this.mUseNormalSmoothCorner = z10;
        }
    }

    public void setWidth(int i7) {
        this.mPanelWidth = i7;
        setPanelWidth();
    }

    @Override // android.app.Dialog
    public void show() {
        if (isShowing() && this.mIsExecutingDismissAnim && this.mSupportExitBlockingAnimation) {
            doParentViewTranslationShowingAnim(0, getPanelShowAnimListener());
        } else {
            super.show();
        }
    }

    public void showDragView() {
        COUIPanelBarView cOUIPanelBarView = this.mPanelBarView;
        if (cOUIPanelBarView != null) {
            cOUIPanelBarView.setVisibility(0);
        }
        COUIPanelContentLayout cOUIPanelContentLayout = this.mDraggableConstraintLayout;
        if (cOUIPanelContentLayout == null || cOUIPanelContentLayout.getDrawLayout() == null) {
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
        marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_height);
        marginLayoutParams.topMargin = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_shadow_margin_top);
        this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
        this.mDraggableConstraintLayout.getDrawLayout().setVisibility(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }

    public boolean updateFollowHandPanelLocation() {
        if (this.mDesignBottomSheetFrameLayout == null) {
            Log.e(TAG, "update follow hand panel while config change error.");
            return false;
        }
        boolean zIsFollowHand = isFollowHand();
        this.mDesignBottomSheetFrameLayout.setHasAnchor(zIsFollowHand);
        boolean zHaveEnoughSpace = haveEnoughSpace();
        if (zIsFollowHand && zHaveEnoughSpace) {
            this.mOutsideView.setAlpha(0.0f);
            this.mCurrentOutsideAlpha = 0.0f;
            offsetViewTo();
            return true;
        }
        updateBottomSheetCenterVertical();
        this.mDesignBottomSheetFrameLayout.setElevation(0.0f);
        this.mOutsideView.setAlpha(1.0f);
        this.mCurrentOutsideAlpha = 1.0f;
        this.mDesignBottomSheetFrameLayout.setTranslationY(0.0f);
        this.mDesignBottomSheetFrameLayout.setTranslationX(0.0f);
        return true;
    }

    public void updateLayoutWhileConfigChange(Configuration configuration) {
        refreshColorMask();
        enforceChangeScreenWidth(configuration);
        this.mConfiguration = configuration;
        this.mIsGestureNavigation = COUINavigationBarUtil.isGestureNavigation(getContext());
        getAdjustResizeHelper().resetInnerStatus();
        if (this.mDesignBottomSheetFrameLayout != null) {
            largeScreenLimitMaxSize();
            this.mDesignBottomSheetFrameLayout.updateLayoutWhileConfigChange(configuration);
            if (!this.mIsHandlePanel || COUIPanelMultiWindowUtils.isNormalScreen(getContext(), this.mConfiguration)) {
                resetNavigationBarColor();
            }
            setNavigation();
            if (this.mDesignBottomSheetFrameLayout.getRatio() != this.mPanelRatio && this.mBackgroundBlurBuilder.d) {
                refresBlurCorner();
                this.mBackgroundBlurBuilder.d();
                refreshShadowEdgeDrawableCorner();
            }
            this.mPanelRatio = this.mDesignBottomSheetFrameLayout.getRatio();
        }
        updateFitToContents();
        updatePaddingBottom();
        initCoordinateInsets(this.mApplyWindowInsets);
        if (this.mIsExecutingDismissAnim) {
            return;
        }
        updatePanelMarginBottom(this.mConfiguration, this.mApplyWindowInsets);
    }

    public COUIBottomSheetDialog(Context context, boolean z10, DialogInterface.OnCancelListener onCancelListener) {
        this(context, R$style.DefaultBottomSheetDialog);
        setCancelable(z10);
        setOnCancelListener(onCancelListener);
    }

    public void setBackgroundBlur(boolean z10, v5.a aVar) {
        if (!z10 || pa.d.l() < 40) {
            return;
        }
        this.mBackgroundBlurBuilder.g(z10, aVar);
    }

    @Override // com.google.android.material.bottomsheet.n, androidx.appcompat.app.n0, androidx.activity.k, android.app.Dialog
    public void setContentView(View view) {
        if (view == null) {
            throw new IllegalArgumentException("ContentView can't be null");
        }
        String str = s5.b.f8968b;
        s5.a.f8967a.a(getContext());
        setContentViewLocal(view);
        initView();
    }

    public void setDragableLinearLayout(COUIPanelContentLayout cOUIPanelContentLayout, boolean z10) {
        this.mDraggableConstraintLayout = cOUIPanelContentLayout;
        if (!this.mIsHandlePanel) {
            hideDragView();
        }
        if (cOUIPanelContentLayout != null) {
            this.mPulledUpView = (ViewGroup) this.mDraggableConstraintLayout.getParent();
            cOUIPanelContentLayout.setLayoutAtMaxHeight(this.mIsShowInMaxHeight);
            if (this.mHandleViewHasPressAnim) {
                cOUIPanelContentLayout.setDragViewPressAnim(true);
            }
            cOUIPanelContentLayout.setDragViewDrawable(this.mPanelDragViewDrawable);
        }
        if (z10) {
            refresh();
        } else if (cOUIPanelContentLayout != null) {
            WindowInsets windowInsets = this.mApplyWindowInsets;
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            cOUIPanelContentLayout.setNavigationMargin(null, windowInsets, cOUIPanelPercentFrameLayout != null && cOUIPanelPercentFrameLayout.getRatio() == 1.0f, this.mCouiPanelEdgeToEdgeEnable);
        }
        initDraggableConstraintLayoutSize();
    }

    private void cancelAnim(Animator animator) {
        if (animator == null || !animator.isRunning()) {
            return;
        }
        animator.end();
    }

    public void dismiss(boolean z10) {
        if (isShowing() && z10 && !this.mIsExecutingDismissAnim) {
            hideKeyboard();
            if (getBehavior().getState() != 5) {
                dismissWithInterruptibleAnim();
                return;
            }
            return;
        }
        superDismiss();
    }

    private void setHideDragViewHeight() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.mDraggableConstraintLayout.getDrawLayout().getLayoutParams();
        int i7 = this.mHideDragViewHeight;
        if (i7 > 0) {
            marginLayoutParams.height = i7;
        } else {
            marginLayoutParams.height = getContext().getResources().getDimensionPixelSize(com.support.panel.R$dimen.coui_panel_drag_view_hide_height);
        }
        marginLayoutParams.topMargin = 0;
        this.mDraggableConstraintLayout.getDrawLayout().setLayoutParams(marginLayoutParams);
    }

    public COUIBottomSheetDialog(Context context, int i7, float f2, float f10) {
        this(context, i7);
        this.mPhysicsFrequency = f2;
        this.mPhysicsDampingRatio = f10;
    }

    public COUIBottomSheetDialog(Context context, int i7) {
        super(context, resolveDialogTheme(context, i7));
        this.mTemtRect = new Rect();
        this.mHandleViewHasPressAnim = true;
        this.mIsShowInDialogFragment = false;
        this.mCancelable = true;
        this.mCanceledOnTouchOutside = true;
        this.mCanPullUp = true;
        this.mCurrentSpringTotalOffset = 0;
        this.mCoordinatorLayoutMinInsetsTop = 0;
        this.mCoordinatorLayoutPaddingExtra = 0;
        this.mPeekHeight = 0;
        this.mSkipCollapsed = true;
        this.mFirstShowCollapsed = false;
        this.mCurrentParentViewTranslationY = 0.0f;
        this.mCurrentOutsideAlpha = 0.0f;
        this.mIsInterruptingAnim = false;
        this.mWindowInsetsListener = null;
        this.mPanelPullUpListener = null;
        this.mNavColor = Integer.MAX_VALUE;
        this.mWindowInsetsAnimEnable = false;
        this.mIsInWindowFloatingMode = false;
        this.mCanPerformHapticFeedback = false;
        this.mRegisterConfigurationChangeCallBack = true;
        this.mIsNeedShowKeyboard = false;
        this.mIsNeedOutsideViewAnim = true;
        this.mFocusChange = null;
        this.mIsDraggable = true;
        this.mTranslateHidingDuration = DEFAULT_TRANSLATE_HIDING_ANIMATOR_DURATION;
        this.mPanelBarView = null;
        this.mBottomSheetDialogAnimatorListener = null;
        this.mDisableSubExpand = false;
        this.mGlobalDrag = true;
        this.mPhysicsFrequency = PHYSICS_UNSET;
        this.mPhysicsDampingRatio = PHYSICS_UNSET;
        this.mAnchorView = null;
        this.mStatusBarHeight = 0;
        this.mSnapStartBottom = -1;
        this.mAppearStiffness = PHYSICS_UNSET;
        this.mAppearDampingRatio = PHYSICS_UNSET;
        this.mIsAppearSpringAnimStared = false;
        this.mShouldRegisterWindowInsetsListener = true;
        this.mPreferWidth = -1;
        this.mOriginWidth = -1;
        this.isLargeScreenLimitMaxSize = false;
        this.mIsHandlePanel = false;
        this.mIsGestureNavigation = true;
        this.mHideDragViewHeight = 0;
        this.mFrameRate = true;
        this.mAnimationFlag = 0;
        this.mCurrentOutSideAlphaStateHidden = 0.0f;
        this.mCurrentOutSideAlphaStateShow = 0.0f;
        this.mPullUpToDismissPanelListener = new COUIBottomSheetBehavior.PullUpToDismissPanelListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.1
            @Override // com.coui.appcompat.panel.COUIBottomSheetBehavior.PullUpToDismissPanelListener
            public void onPullUpDismiss() {
                COUIBottomSheetDialog.this.dismissWithAlphaAnim();
            }
        };
        this.mIsAnimationInFirst = false;
        this.mOnAttatchStateChangeListener = null;
        this.mLastStaticState = 3;
        this.mPanelRatio = 1.0f;
        this.mComponentCallbacks = new ComponentCallbacks() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.2
            @Override // android.content.ComponentCallbacks
            public void onConfigurationChanged(Configuration configuration) {
                if (COUIBottomSheetDialog.this.mRegisterConfigurationChangeCallBack) {
                    COUIBottomSheetDialog.this.updateLayoutWhileConfigChange(configuration);
                }
            }

            @Override // android.content.ComponentCallbacks
            public void onLowMemory() {
            }
        };
        this.mOnPreDrawListener = new android.view.ViewTreeObserver.OnPreDrawListener() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.29
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                COUIBottomSheetDialog.this.removeOnPreDrawListener();
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout == null) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog.getPanelShowAnimListener());
                    return true;
                }
                int contentViewHeightWithMargins = COUIBottomSheetDialog.this.getContentViewHeightWithMargins();
                if (COUIBottomSheetDialog.this.mFirstShowCollapsed) {
                    contentViewHeightWithMargins = COUIBottomSheetDialog.this.mPeekHeight;
                }
                COUIPanelContentLayout cOUIPanelContentLayout = COUIBottomSheetDialog.this.mDraggableConstraintLayout;
                if ((cOUIPanelContentLayout == null || cOUIPanelContentLayout.findFocus() == null) && !COUIBottomSheetDialog.this.isFollowHand() && !COUIBottomSheetDialog.this.isFadeInCenter()) {
                    COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.setTranslationY(contentViewHeightWithMargins);
                }
                COUIBottomSheetDialog.this.mOutsideView.setAlpha(0.0f);
                if (COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout.getRatio() == 2.0f) {
                    COUIBottomSheetDialog cOUIBottomSheetDialog2 = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog2.doParentViewTranslationShowingAnim(cOUIBottomSheetDialog2.mCoordinatorLayout.getHeight() / 2, COUIBottomSheetDialog.this.getPanelShowAnimListener());
                } else {
                    COUIBottomSheetDialog cOUIBottomSheetDialog3 = COUIBottomSheetDialog.this;
                    cOUIBottomSheetDialog3.doParentViewTranslationShowingAnim(0, cOUIBottomSheetDialog3.getPanelShowAnimListener());
                }
                COUIBottomSheetDialog cOUIBottomSheetDialog4 = COUIBottomSheetDialog.this;
                cOUIBottomSheetDialog4.mPanelRatio = cOUIBottomSheetDialog4.mDesignBottomSheetFrameLayout.getRatio();
                return true;
            }
        };
        v5.c cVar = new v5.c(getContext());
        this.mBackgroundBlurBuilder = cVar;
        cVar.f9844z = new v5.b() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.3
            @Override // v5.b
            public void onBlurryStateChanged(boolean z10) {
                COUIBottomSheetDialog.this.updateBottomSheetDialogAlphaView();
                if (COUIBottomSheetDialog.this.mBlurryStateChangeListener != null) {
                    COUIBottomSheetDialog.this.mBlurryStateChangeListener.onBlurryStateChanged(z10);
                }
            }
        };
        initThemeResources(i7);
        initValueResources();
        saveActivityContextToGetMultiWindowInfo(context);
        initBlurParams();
        applyBlurParams();
        if (pa.d.l() > 37) {
            this.mCornerRadius = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_round_corner_xxxxl_radius_large_16_1);
        } else {
            this.mCornerRadius = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_round_corner_xxxxl);
        }
    }

    private void setFrameRate(h hVar) {
        if (!this.mIsVSdk || this.mDesignBottomSheetFrameLayout == null) {
            return;
        }
        int i7 = this.mADFRFeatureType;
        if (i7 == 2) {
            hVar.b(new a(0, this));
            hVar.a(new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.23
                @Override // y3.e
                public void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
                    w4.a.a(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_HIGH_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                }
            });
        } else if (i7 == 1) {
            w4.a.a(TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorStart: DynamicFrameRateManager.LOW_PRECISION_FRAME_RATE");
            DynamicFrameRateManager.setFrameRate(this.mDesignBottomSheetFrameLayout, ANIMATION_TYPE_ID, -1, (Bundle) null);
            hVar.a(new y3.e() { // from class: com.coui.appcompat.panel.COUIBottomSheetDialog.24
                @Override // y3.e
                public void onAnimationEnd(g gVar, boolean z10, float f2, float f10) {
                    w4.a.a(COUIBottomSheetDialog.TAG, "COUISpringAnimation LEVEL_LOW_PRECISION onAnimatorEnd: DynamicFrameRateManager.FRAME_RATE_END");
                    DynamicFrameRateManager.setFrameRate(COUIBottomSheetDialog.this.mDesignBottomSheetFrameLayout, COUIBottomSheetDialog.ANIMATION_TYPE_ID, -2, (Bundle) null);
                }
            });
        } else if (i7 == 0) {
            w4.a.a(TAG, "COUISpringAnimation LEVEL_DEFAULT do nothing");
        }
    }

    private void enforceChangeScreenWidth(Configuration configuration) {
        if (this.mPreferWidth == -1) {
            return;
        }
        try {
            Resources resources = getContext().getResources();
            this.mOriginWidth = configuration.screenWidthDp;
            configuration.screenWidthDp = this.mPreferWidth;
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
            Log.d(TAG, "enforceChangeScreenWidth : OriginWidth=" + this.mOriginWidth + " ,PreferWidth:" + this.mPreferWidth);
            COUIPanelPercentFrameLayout cOUIPanelPercentFrameLayout = this.mDesignBottomSheetFrameLayout;
            if (cOUIPanelPercentFrameLayout != null) {
                cOUIPanelPercentFrameLayout.setPreferWidth(this.mPreferWidth);
            }
        } catch (Exception unused) {
            Log.d(TAG, "enforceChangeScreenWidth : failed to updateConfiguration");
        }
    }

    public void doFeedbackAnimation() {
        if (this.mDesignBottomSheetFrameLayout != null) {
            AnimatorSet animatorSet = this.mPanelViewTranslationAnimationSet;
            if (animatorSet == null || !animatorSet.isRunning()) {
                h hVar = this.mTranslationAndScaleSpringAnimation;
                if (hVar == null || !hVar.f10770h) {
                    doFeedbackAnimation(this.mDesignBottomSheetFrameLayout);
                }
            }
        }
    }

    public void setFrameRate(boolean z10) {
        this.mFrameRate = z10;
    }
}
