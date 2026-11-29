package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.app.t;
import androidx.appcompat.widget.Toolbar;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarTextTransitionController;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.support.toolbar.R$styleable;
import i0.d0;
import i0.f0;
import i0.i1;
import i0.o0;
import i0.u;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Objects;
import java.util.WeakHashMap;
import x3.k;
import y3.g;
import y3.h;
import y3.i;

/* JADX INFO: loaded from: classes.dex */
public class COUICollapsingToolbarLayout extends FrameLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    private static final long DEFAULT_FADE_IN_ALPHA_ANIMATION_DURATION = 200;
    private static final float DEFAULT_FADE_MODE_EXPANSION_FRACTION = 0.15f;
    private static final float DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR = 0.02f;
    private static final float DEFAULT_FADE_MODE_START_FRACTION = 1.0f;
    private static final long DEFAULT_FADE_OUT_ALPHA_ANIMATION_DURATION = 150;
    private static final int DEFAULT_NORMAL_TEXT_COLOR_ALPHA = 255;
    private static final float DEFAULT_SCALE_MODE_START_FRACTION = 0.5f;
    private static final int DEFAULT_SCRIM_ANIMATION_DURATION = 600;
    private static final String ELLIPSIS_NORMAL = "…";
    private static final String ELLIPSIS_TWO_DOTS = "‥";
    private static final float FADE_MODE_EXPANSION_FRACTION_ERROR_WITH_SEARCH = 0.0075f;
    private static final float FADE_MODE_EXPANSION_FRACTION_WITH_SEARCH = 0.35f;
    private static final boolean IS_DEBUG_COUI = false;
    private static final String TAG_COUI = "COUICollapsingToolbar";
    private static final float TEXT_RENDER_EFFECT_MAX_VALUE = 15.0f;
    public static final int TITLE_COLLAPSE_MODE_FADE = 1;
    public static final int TITLE_COLLAPSE_MODE_SCALE = 0;
    private h mAlphaSpringAnimation;
    private Rect mCollapsedBounds;
    private int mCollapsedSubtitleMarginTopIfNotHidden;
    private ColorStateList mCollapsedTextColor;
    private final RectF mCollapsedTitleOverlayRectScratch;
    private float mCollapsedTitleTextSizeDefault;
    private float mCollapsedTitleTextSizeWithSubtitle;
    final COUICollapsingTextHelper mCollapsingTextHelper;
    private boolean mCollapsingTitleEnabled;
    private Drawable mContentScrim;
    private ColorDrawable mContentScrimDrawable;
    private COUIToolbar mCouiToolbar;
    private RectF mCurrentBounds;
    int mCurrentOffset;
    private boolean mDrawCollapsingTitle;
    private View mDummyView;
    final l6.a mElevationOverlayProvider;
    private Rect mExpandedBounds;
    private int mExpandedMarginBottom;
    private int mExpandedMarginEnd;
    private int mExpandedMarginStart;
    private int mExpandedMarginTop;
    private int mExtraMultilineHeight;
    private boolean mExtraMultilineHeightEnabled;
    private float mFadeModeExpansionFraction;
    private float mFadeModeExpansionFractionError;
    private boolean mForceApplySystemWindowInsetTop;
    private View mIconView;
    private ViewTreeObserver.OnGlobalLayoutListener mIconViewFirstLayoutListener;
    private boolean mIsAllowFadeInAnimation;
    private boolean mIsAllowFadeOutAnimation;
    private boolean mIsContentSwitching;
    private boolean mIsInsideSideNavigationBar;
    i1 mLastInsets;
    private COUIAppBarLayout.OnOffsetChangedListener mOnOffsetChangedListener;
    private ViewTreeObserver.OnPreDrawListener mPendingTitlePreDraw;
    private boolean mRefreshToolbar;
    private int mScrimAlpha;
    private long mScrimAnimationDuration;
    private ValueAnimator mScrimAnimator;
    private int mScrimVisibleHeightTrigger;
    private boolean mScrimsAreShown;
    Drawable mStatusBarScrim;
    private StaticLayout mTextLayout;
    private TextPaint mTextPaint;
    private ToolbarTextTransitionController mTextTransitionController;
    private int mTitleCollapseMode;
    private boolean mTitleExitOverlayPrepared;
    private TextView mTitleExitOverlayViewCollapsed;
    private TextView mTitleExitOverlayViewExpanded;
    private float mTitleExtraAlpha;
    private float mTitleExtraScale;
    private float mTitleExtraTranslationY;
    private TextView mTitleOverlayInView;
    private boolean mTitleSwitchExitOldDirect;
    private boolean mTitleSwitchExitOldExpanded;
    private final RectF mTitleSwitchExitOldRect;
    private final float[] mTitleTransformPivotScratch;
    private int mTitleTranslateOffset;
    private final Rect mTmpRect;
    private ViewGroup mToolbar;
    private View mToolbarDirectChild;
    private int mToolbarId;
    private int mToolbarNormalPaddingEnd;
    private int mToolbarNormalPaddingStart;
    private int mTopInsetApplied;
    private static final int DEF_STYLE_RES = R$style.Widget_Design_CollapsingToolbar;
    private static final PathInterpolator TITLE_PATH_INTERPOLATOR = new x3.b(0);

    /* JADX INFO: renamed from: com.google.android.material.appbar.COUICollapsingToolbarLayout$4, reason: invalid class name */
    public class AnonymousClass4 implements ViewTreeObserver.OnPreDrawListener {
        final /* synthetic */ View val$anchor;
        final /* synthetic */ CharSequence val$newTitle;

        public AnonymousClass4(View view, CharSequence charSequence) {
            this.val$anchor = view;
            this.val$newTitle = charSequence;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onPreDraw$0() {
            COUICollapsingToolbarLayout.this.resetContentSwitchState();
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = this.val$anchor.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            COUICollapsingToolbarLayout.this.mPendingTitlePreDraw = null;
            if (!COUICollapsingToolbarLayout.this.mIsContentSwitching) {
                return true;
            }
            View viewPrepareExitOverlayForTitleSwitch = COUICollapsingToolbarLayout.this.prepareExitOverlayForTitleSwitch();
            COUICollapsingToolbarLayout.this.setTitle(this.val$newTitle);
            TextView cOUITitleTextView = COUICollapsingToolbarLayout.this.mCouiToolbar != null ? COUICollapsingToolbarLayout.this.mCouiToolbar.getCOUITitleTextView() : null;
            boolean z10 = false;
            boolean z11 = COUICollapsingToolbarLayout.this.mCouiToolbar != null && COUICollapsingToolbarLayout.this.mCouiToolbar.getIsTitleCenterStyle();
            if (!COUICollapsingToolbarLayout.this.isExpanded() && cOUITitleTextView != null && z11) {
                z10 = true;
            }
            View viewPrepareEnterOverlayForTitleSwitch = COUICollapsingToolbarLayout.this.prepareEnterOverlayForTitleSwitch(this.val$newTitle, z10, cOUITitleTextView);
            if (viewPrepareEnterOverlayForTitleSwitch == null) {
                COUICollapsingToolbarLayout.this.resetContentSwitchState();
                return true;
            }
            COUICollapsingToolbarLayout.this.ensureTextTransitionController();
            COUICollapsingToolbarLayout.this.mTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, viewPrepareEnterOverlayForTitleSwitch, new e(0, this));
            return true;
        }
    }

    public class OffsetUpdateListener implements COUIAppBarLayout.OnOffsetChangedListener {
        public OffsetUpdateListener() {
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i7) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout.mCurrentOffset = i7;
            i1 i1Var = cOUICollapsingToolbarLayout.mLastInsets;
            int iD = i1Var != null ? i1Var.d() : 0;
            int childCount = COUICollapsingToolbarLayout.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = COUICollapsingToolbarLayout.this.getChildAt(i10);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper viewOffsetHelper = COUICollapsingToolbarLayout.getViewOffsetHelper(childAt);
                int i11 = layoutParams.collapseMode;
                if (i11 == 1) {
                    viewOffsetHelper.setTopAndBottomOffset(t2.d.f(-i7, 0, COUICollapsingToolbarLayout.this.getMaxOffsetForPinChild(childAt)));
                } else if (i11 == 2) {
                    viewOffsetHelper.setTopAndBottomOffset(Math.round((-i7) * layoutParams.parallaxMult));
                }
            }
            COUICollapsingToolbarLayout.this.updateScrimVisibility();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout2 = COUICollapsingToolbarLayout.this;
            if (cOUICollapsingToolbarLayout2.mStatusBarScrim != null && iD > 0) {
                WeakHashMap weakHashMap = o0.f6329a;
                cOUICollapsingToolbarLayout2.postInvalidateOnAnimation();
            }
            int height = COUICollapsingToolbarLayout.this.getHeight();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout3 = COUICollapsingToolbarLayout.this;
            WeakHashMap weakHashMap2 = o0.f6329a;
            int minimumHeight = (height - cOUICollapsingToolbarLayout3.getMinimumHeight()) - iD;
            float f2 = minimumHeight;
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setFadeModeStartFraction(Math.min(1.0f, (height - COUICollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f2));
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout4 = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout4.mCollapsingTextHelper.setCurrentOffsetY(cOUICollapsingToolbarLayout4.mCurrentOffset + minimumHeight);
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setExpansionFraction(Math.abs(i7) / f2);
            COUICollapsingToolbarLayout.this.ensureCouiToolbar();
            if (COUICollapsingToolbarLayout.this.mCouiToolbar == null || !COUICollapsingToolbarLayout.this.mCouiToolbar.getIsTitleCenterStyle()) {
                COUICollapsingToolbarLayout.this.updateTextLayoutIfNeed();
            } else {
                COUICollapsingToolbarLayout.this.fixCollapsingTitleAlpha();
                COUICollapsingToolbarLayout.this.mCollapsingTextHelper.recalculate();
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface TitleCollapseMode {
    }

    public COUICollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    private void addCouiIconView() {
        View view = this.mIconView;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            ((FrameLayout.LayoutParams) ((LayoutParams) layoutParams)).gravity = 8388691;
        }
        addView(this.mIconView, getChildCount());
        this.mIconView.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
    }

    private void animateScrim(int i7) {
        ensureToolbar();
        ValueAnimator valueAnimator = this.mScrimAnimator;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.mScrimAnimator = valueAnimator2;
            valueAnimator2.setInterpolator(i7 > this.mScrimAlpha ? c6.a.f2694c : c6.a.d);
            this.mScrimAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public void onAnimationUpdate(ValueAnimator valueAnimator3) {
                    COUICollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator3.getAnimatedValue()).intValue());
                }
            });
        } else if (valueAnimator.isRunning()) {
            this.mScrimAnimator.cancel();
        }
        this.mScrimAnimator.setDuration(this.mScrimAnimationDuration);
        this.mScrimAnimator.setIntValues(this.mScrimAlpha, i7);
        this.mScrimAnimator.start();
    }

    private void applyCollapsedTitleAppearance(TextView textView) {
        textView.setTypeface(getCollapsedTitleTypeface());
        ColorStateList colorStateList = this.mCollapsedTextColor;
        if (colorStateList != null) {
            textView.setTextColor(colorStateList);
        }
        textView.setGravity(getCollapsedTitleGravity());
        textView.setTextSize(0, this.mCollapsingTextHelper.getCollapsedTextSize());
    }

    private void applyExpandedTitleAppearance(TextView textView) {
        textView.setTypeface(getExpandedTitleTypeface());
        ColorStateList expandedTextColor = this.mCollapsingTextHelper.getExpandedTextColor();
        if (expandedTextColor != null) {
            textView.setTextColor(expandedTextColor);
        }
        textView.setGravity(getExpandedTitleGravity());
        textView.setTextSize(0, this.mCollapsingTextHelper.getExpandedTextSize());
    }

    private void attachTitleOverlayToSelfOverlay(TextView textView) {
        getOverlay().remove(textView);
        getOverlay().add(textView);
    }

    private void beginTitleContentSwitching() {
        this.mIsContentSwitching = true;
        this.mIsAllowFadeInAnimation = false;
        this.mIsAllowFadeOutAnimation = false;
        hideToolbarTitleTemporarily();
        invalidate();
    }

    private int calculateCollapsedBound() {
        View viewFindSubtitleContentView;
        int measuredHeight;
        ViewParent parent = getParent();
        if (!(parent instanceof COUICollapsableAppBarLayout)) {
            return 0;
        }
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) parent;
        if (cOUICollapsableAppBarLayout.isSubtitleHideEnable() || (viewFindSubtitleContentView = cOUICollapsableAppBarLayout.findSubtitleContentView()) == null || viewFindSubtitleContentView.getVisibility() == 8 || (measuredHeight = viewFindSubtitleContentView.getMeasuredHeight()) == 0) {
            return 0;
        }
        return ((this.mCollapsedBounds.height() - ((int) this.mCollapsingTextHelper.getCollapsedTextHeight())) / 2) - (measuredHeight + this.mCollapsedSubtitleMarginTopIfNotHidden);
    }

    private boolean calculateIsRtl(CharSequence charSequence) {
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z10 = getLayoutDirection() == 1;
        if (this.mCollapsingTextHelper.isRtlTextDirectionHeuristicsEnabled()) {
            return (z10 ? g0.h.d : g0.h.f5855c).b(charSequence, charSequence.length());
        }
        return z10;
    }

    private void cancelEditModeTransition() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.cancelTransition();
        }
        softCancelContentSwitchAnimation();
        h hVar = this.mAlphaSpringAnimation;
        if (hVar == null || !hVar.f10770h) {
            return;
        }
        hVar.c();
        this.mAlphaSpringAnimation = null;
    }

    private void captureTitleExitOldPosition() {
        this.mTitleSwitchExitOldRect.setEmpty();
        boolean z10 = false;
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        boolean zIsExpanded = isExpanded();
        COUIToolbar cOUIToolbar2 = this.mCouiToolbar;
        boolean z11 = cOUIToolbar2 != null && cOUIToolbar2.getIsTitleCenterStyle();
        if (!zIsExpanded && cOUITitleTextView != null && z11) {
            z10 = true;
        }
        if (!zIsExpanded) {
            this.mTitleSwitchExitOldDirect = z10;
            computeCollapsedTitleOverlayRectInto(this.mTitleSwitchExitOldRect);
        } else {
            if (this.mCurrentBounds.isEmpty()) {
                return;
            }
            fillCollapsedCanvasTitleOverlayRect(this.mTitleSwitchExitOldRect);
            if (this.mTitleSwitchExitOldRect.isEmpty()) {
                this.mTitleSwitchExitOldRect.set(this.mCurrentBounds);
            }
            this.mTitleSwitchExitOldExpanded = true;
        }
    }

    private void computeCollapsedTitleOverlayRectInto(RectF rectF) {
        rectF.setEmpty();
        if (isExpanded()) {
            return;
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        COUIToolbar cOUIToolbar2 = this.mCouiToolbar;
        boolean z10 = cOUIToolbar2 != null && cOUIToolbar2.getIsTitleCenterStyle();
        if (cOUITitleTextView != null && z10) {
            offsetTitleViewBoundsInto(rectF, cOUITitleTextView);
            return;
        }
        if (this.mDrawCollapsingTitle) {
            fillCollapsedCanvasTitleOverlayRect(rectF);
            return;
        }
        if (!this.mCurrentBounds.isEmpty()) {
            fillCollapsedCanvasTitleOverlayRect(rectF);
            if (rectF.isEmpty()) {
                rectF.set(this.mCurrentBounds);
                return;
            }
            return;
        }
        if (cOUITitleTextView != null) {
            offsetTitleViewBoundsInto(rectF, cOUITitleTextView);
        }
        if (!rectF.isEmpty() || this.mCollapsingTextHelper.textLayout == null) {
            return;
        }
        fillCollapsedCanvasTitleOverlayRect(rectF);
    }

    private void computeTitleTransformPivot(float[] fArr) {
        StaticLayout staticLayout;
        float fCenterY = this.mCurrentBounds.centerY();
        if (!this.mCurrentBounds.isEmpty() && (staticLayout = this.mTextLayout) != null && staticLayout.getLineCount() > 0) {
            fArr[0] = ((this.mTextLayout.getLineWidth(0) * this.mCollapsingTextHelper.scale) / 2.0f) + this.mCurrentBounds.left;
        } else if (this.mCurrentBounds.isEmpty()) {
            fArr[0] = getWidth() / 2.0f;
            fCenterY = getHeight() / 2.0f;
        } else {
            fArr[0] = this.mCurrentBounds.centerX();
        }
        fArr[1] = fCenterY;
    }

    private StaticLayout createCouiStaticLayout() {
        if (this.mTextPaint == null) {
            return null;
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        float f2 = cOUICollapsingTextHelper.scale;
        if (f2 != 1.0f && f2 != 0.0f) {
            CharSequence text = cOUICollapsingTextHelper.getText();
            try {
                return StaticLayoutBuilderCompat.obtain(text, this.mTextPaint, (int) (this.mCurrentBounds.width() / f2)).setEllipsize(TextUtils.TruncateAt.END).setIsRtl(calculateIsRtl(text)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setMaxLines(1).build();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException unused) {
            }
        }
        return null;
    }

    private TextView createOverlayTextView() {
        TextView textView = new TextView(getContext());
        textView.setSingleLine();
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setVisibility(8);
        textView.setImportantForAccessibility(2);
        textView.setIncludeFontPadding(false);
        return textView;
    }

    private void disableLiftOnScrollIfNeeded(COUIAppBarLayout cOUIAppBarLayout) {
        if (isTitleCollapseFadeMode()) {
            cOUIAppBarLayout.setLiftOnScroll(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureCouiToolbar() {
        if (this.mCouiToolbar != null) {
            return;
        }
        for (int i7 = 0; i7 < getChildCount(); i7++) {
            View childAt = getChildAt(i7);
            if (childAt instanceof COUIToolbar) {
                this.mCouiToolbar = (COUIToolbar) childAt;
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ensureTextTransitionController() {
        if (this.mTextTransitionController == null) {
            this.mTextTransitionController = new ToolbarTextTransitionController();
        }
    }

    private void ensureTitleOverlayExitViews() {
        if (this.mTitleExitOverlayViewExpanded == null) {
            this.mTitleExitOverlayViewExpanded = createOverlayTextView();
        }
        if (this.mTitleExitOverlayViewCollapsed == null) {
            this.mTitleExitOverlayViewCollapsed = createOverlayTextView();
        }
    }

    private void ensureTitleOverlayInView() {
        if (this.mTitleOverlayInView == null) {
            this.mTitleOverlayInView = createOverlayTextView();
        }
    }

    private void ensureToolbar() {
        if (this.mRefreshToolbar) {
            ViewGroup viewGroup = null;
            this.mToolbar = null;
            this.mToolbarDirectChild = null;
            int i7 = this.mToolbarId;
            if (i7 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i7);
                this.mToolbar = viewGroup2;
                if (viewGroup2 != null) {
                    this.mToolbarDirectChild = findDirectChild(viewGroup2);
                }
            }
            if (this.mToolbar == null) {
                int childCount = getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = getChildAt(i10);
                    if (isToolbar(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.mToolbar = viewGroup;
            }
            updateDummyView();
            this.mRefreshToolbar = false;
        }
    }

    private void fillCollapsedCanvasTitleOverlayRect(RectF rectF) {
        if (this.mCollapsingTextHelper.computeOverlayBoundsPreParentTransform(rectF)) {
            mapCollapsedCanvasOverlayRectThroughTitleTransform(rectF);
            return;
        }
        float currentDrawX = this.mCollapsingTextHelper.getCurrentDrawX();
        float currentDrawY = this.mCollapsingTextHelper.getCurrentDrawY();
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        StaticLayout staticLayout = cOUICollapsingTextHelper.textLayout;
        if (staticLayout != null) {
            int iMax = Math.max(staticLayout.getWidth(), 1);
            int iMax2 = Math.max(staticLayout.getHeight(), 1);
            float titleLayoutScale = this.mCollapsingTextHelper.getTitleLayoutScale();
            float fMax = iMax;
            float fMax2 = iMax2;
            if (!isTitleCollapseFadeMode() && titleLayoutScale > 0.0f && titleLayoutScale != 1.0f) {
                fMax = Math.max(fMax * titleLayoutScale, 1.0f);
                fMax2 = Math.max(fMax2 * titleLayoutScale, 1.0f);
            }
            rectF.set(currentDrawX, currentDrawY, fMax + currentDrawX, fMax2 + currentDrawY);
        } else {
            int iMax3 = Math.max(Math.round(cOUICollapsingTextHelper.getCollapsedTextWidth()), 1);
            Paint.FontMetrics fontMetrics = this.mCollapsingTextHelper.textPaint.getFontMetrics();
            rectF.set(currentDrawX, currentDrawY, iMax3 + currentDrawX, Math.max(Math.round(fontMetrics.descent - fontMetrics.ascent), 1) + currentDrawY);
        }
        mapCollapsedCanvasOverlayRectThroughTitleTransform(rectF);
    }

    private View findDirectChild(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    private void finishParallelTitleExitCleanup() {
        this.mTitleExitOverlayPrepared = false;
        this.mTitleSwitchExitOldRect.setEmpty();
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        resetAllTitleCrossFadeOverlaysForReuse();
    }

    private static int getHeightWithMargins(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private float getTitleDrawExtraTranslationY() {
        if (this.mTitleExtraScale == 1.0f && this.mTitleExtraAlpha == 1.0f && this.mTitleExtraTranslationY == 0.0f) {
            return 0.0f;
        }
        return this.mTitleExtraTranslationY;
    }

    private static CharSequence getToolbarTitle(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    public static ViewOffsetHelper getViewOffsetHelper(View view) {
        int i7 = R$id.view_offset_helper;
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(i7);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(i7, viewOffsetHelper2);
        return viewOffsetHelper2;
    }

    private boolean hasPersistentSubtitle() {
        View viewFindSubtitleContentView;
        ViewParent parent = getParent();
        if (!(parent instanceof COUICollapsableAppBarLayout)) {
            return false;
        }
        COUICollapsableAppBarLayout cOUICollapsableAppBarLayout = (COUICollapsableAppBarLayout) parent;
        return (cOUICollapsableAppBarLayout.isSubtitleHideEnable() || (viewFindSubtitleContentView = cOUICollapsableAppBarLayout.findSubtitleContentView()) == null || viewFindSubtitleContentView.getVisibility() == 8) ? false : true;
    }

    private void hideToolbarTitleTemporarily() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null || cOUIToolbar.getCOUITitleTextView() == null) {
            return;
        }
        this.mCouiToolbar.getCOUITitleTextView().setAlpha(0.0f);
    }

    private void initAlphaSpringAnimation(final TextView textView, final int i7, float f2, float f10) {
        h hVar = new h(new q0.h());
        this.mAlphaSpringAnimation = hVar;
        hVar.h(0.00390625f);
        i iVar = new i(f10);
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
        iVar.a(cOUICollapsableAppBarLayoutParams.getAlphaSpring().f11069a);
        iVar.b(cOUICollapsableAppBarLayoutParams.getAlphaSpring().f11070b);
        h hVar2 = this.mAlphaSpringAnimation;
        hVar2.f10778y = iVar;
        hVar2.j(f2);
        this.mAlphaSpringAnimation.b(new y3.f() { // from class: com.google.android.material.appbar.c
            @Override // y3.f
            public final void onAnimationUpdate(g gVar, float f11, float f12) {
                COUICollapsingToolbarLayout.lambda$initAlphaSpringAnimation$0(textView, i7, gVar, f11, f12);
            }
        });
        this.mAlphaSpringAnimation.a(new b(1, this));
    }

    private void initCoui(AttributeSet attributeSet) {
        resetTextHelperInterpolator();
        TextPaint textPaint = this.mCollapsingTextHelper.textPaint;
        this.mTextPaint = textPaint;
        if (textPaint != null) {
            try {
                this.mTextPaint.setElegantTextHeight(getContext().getResources().getBoolean(getContext().getResources().getIdentifier("coui_support_elegant_text_height", "bool", getContext().getPackageName())));
            } catch (Exception unused) {
            }
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.COUICollapsingToolbarLayout);
            try {
                setIconView(typedArrayObtainStyledAttributes.getResourceId(R$styleable.COUICollapsingToolbarLayout_iconView, 0));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private boolean isTitleCollapseFadeMode() {
        return this.mTitleCollapseMode == 1;
    }

    private static boolean isToolbar(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    private boolean isToolbarChild(View view) {
        View view2 = this.mToolbarDirectChild;
        if (view2 == null || view2 == this) {
            return view == this.mToolbar;
        }
        return view == view2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initAlphaSpringAnimation$0(TextView textView, int i7, g gVar, float f2, float f10) {
        textView.setAlpha(f2);
        float f11 = 1.0f - f2;
        textView.setTranslationY(i7 * f11);
        if (u3.f.c()) {
            return;
        }
        float fMax = Math.max(0.0f, f11 * TEXT_RENDER_EFFECT_MAX_VALUE);
        if (fMax <= 0.0f) {
            textView.setRenderEffect(null);
        } else {
            textView.setRenderEffect(RenderEffect.createBlurEffect(fMax, fMax, Shader.TileMode.CLAMP));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initAlphaSpringAnimation$1(g gVar, boolean z10, float f2, float f10) {
        this.mAlphaSpringAnimation = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$performEditModeTransition$2(boolean[] zArr, Runnable runnable) {
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        if (runnable != null) {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$performEditModeTransition$3(CharSequence charSequence) {
        switchTitleContentWithAnimation(charSequence, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startParallelTitleExitForEditMode$4(Runnable runnable) {
        finishParallelTitleExitCleanup();
        runnable.run();
    }

    private void mapCollapsedCanvasOverlayRectThroughTitleTransform(RectF rectF) {
        if (this.mTitleExtraScale == 1.0f && this.mTitleExtraTranslationY == 0.0f) {
            return;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f2 = fArr[0];
        float f10 = fArr[1];
        float f11 = this.mTitleExtraScale;
        float f12 = this.mTitleExtraTranslationY;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float fC = okio.a.c(f13, f2, f11, f2);
        float f17 = ((f14 - f10) * f11) + f10 + f12;
        float fC2 = okio.a.c(f15, f2, f11, f2);
        float f18 = ((f16 - f10) * f11) + f10 + f12;
        rectF.set(Math.min(Math.min(fC, fC2), Math.min(fC, fC2)), Math.min(Math.min(f17, f17), Math.min(f18, f18)), Math.max(Math.max(fC, fC2), Math.max(fC, fC2)), Math.max(Math.max(f17, f17), Math.max(f18, f18)));
    }

    private void offsetTitleViewBoundsInto(RectF rectF, TextView textView) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        textView.getLocationOnScreen(iArr2);
        float f2 = iArr2[0] - iArr[0];
        float f10 = iArr2[1] - iArr[1];
        rectF.set(f2, f10, Math.max(textView.getWidth(), 1) + f2, Math.max(textView.getHeight(), 1) + f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View prepareEnterOverlayForTitleSwitch(CharSequence charSequence, boolean z10, TextView textView) {
        if (z10) {
            if (textView != null) {
                textView.setAlpha(0.0f);
                textView.setText(charSequence);
            }
            return textView;
        }
        ensureTitleOverlayInView();
        TextView textView2 = this.mTitleOverlayInView;
        if (textView2 == null) {
            resetContentSwitchState();
            return null;
        }
        textView2.setText(charSequence);
        this.mTitleOverlayInView.setAlpha(1.0f);
        if (isExpanded()) {
            updateOverlayForExpandText(this.mTitleOverlayInView);
        } else {
            updateOverlayForCollapsedText(this.mTitleOverlayInView);
        }
        this.mTitleOverlayInView.setVisibility(0);
        attachTitleOverlayToSelfOverlay(this.mTitleOverlayInView);
        return this.mTitleOverlayInView;
    }

    private void prepareExitOverlayBeforeStructureSwitch() {
        this.mTitleExitOverlayPrepared = false;
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        CharSequence title = getTitle();
        if (TextUtils.isEmpty(title)) {
            return;
        }
        ensureTitleOverlayExitViews();
        TextView textViewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
        if (textViewResolveTitleExitOverlayForCurrentCapture == null) {
            return;
        }
        resetAllTitleCrossFadeOverlaysForReuse();
        if (this.mTitleSwitchExitOldRect.isEmpty()) {
            this.mTitleExitOverlayPrepared = false;
            return;
        }
        textViewResolveTitleExitOverlayForCurrentCapture.setText(title);
        if (this.mTitleSwitchExitOldDirect && cOUITitleTextView != null) {
            this.mCouiToolbar.copyTitleAppearance(textViewResolveTitleExitOverlayForCurrentCapture, cOUITitleTextView);
        } else if (this.mTitleSwitchExitOldExpanded) {
            applyExpandedTitleAppearance(textViewResolveTitleExitOverlayForCurrentCapture);
        } else {
            applyCollapsedTitleAppearance(textViewResolveTitleExitOverlayForCurrentCapture);
        }
        COUIToolbar.attachTitleOverlayForCrossFade(this, textViewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 4);
        this.mTitleExitOverlayPrepared = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View prepareExitOverlayForTitleSwitch() {
        TextView textViewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
        if (!this.mTitleExitOverlayPrepared || textViewResolveTitleExitOverlayForCurrentCapture == null || this.mTitleSwitchExitOldRect.isEmpty()) {
            return null;
        }
        COUIToolbar.attachTitleOverlayForCrossFade(this, textViewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 0);
        return textViewResolveTitleExitOverlayForCurrentCapture;
    }

    private boolean prepareTitleSwitchState(CharSequence charSequence, Runnable runnable) {
        ensureCouiToolbar();
        if (charSequence == null) {
            if (runnable == null) {
                return false;
            }
            runnable.run();
            return false;
        }
        beginTitleContentSwitching();
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    private void registerTitleCrossFadePreDraw(CharSequence charSequence) {
        View viewResolveTitlePreDrawAnchor = resolveTitlePreDrawAnchor();
        this.mPendingTitlePreDraw = new AnonymousClass4(viewResolveTitlePreDrawAnchor, charSequence);
        viewResolveTitlePreDrawAnchor.getViewTreeObserver().addOnPreDrawListener(this.mPendingTitlePreDraw);
    }

    private void removePendingTitlePreDraw() {
        if (this.mPendingTitlePreDraw != null) {
            ViewTreeObserver viewTreeObserver = resolveTitlePreDrawAnchor().getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.mPendingTitlePreDraw);
            }
            this.mPendingTitlePreDraw = null;
        }
    }

    private void resetAllTitleCrossFadeOverlaysForReuse() {
        TextView textView = this.mTitleOverlayInView;
        if (textView != null) {
            resetTitleCrossFadeOverlayForReuse(textView);
        }
        TextView textView2 = this.mTitleExitOverlayViewExpanded;
        if (textView2 != null) {
            resetTitleCrossFadeOverlayForReuse(textView2);
        }
        TextView textView3 = this.mTitleExitOverlayViewCollapsed;
        if (textView3 != null) {
            resetTitleCrossFadeOverlayForReuse(textView3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetContentSwitchState() {
        this.mIsContentSwitching = false;
        this.mTitleExitOverlayPrepared = false;
        this.mTitleSwitchExitOldRect.setEmpty();
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        this.mTitleSwitchExitOldDirect = false;
        this.mTitleSwitchExitOldExpanded = false;
        resetAllTitleCrossFadeOverlaysForReuse();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getCOUITitleTextView() != null) {
            TextView cOUITitleTextView = this.mCouiToolbar.getCOUITitleTextView();
            float f2 = 0.0f;
            cOUITitleTextView.setTranslationY(0.0f);
            if (!u3.f.c()) {
                cOUITitleTextView.setRenderEffect(null);
            }
            if (!isExpanded() && this.mCouiToolbar.getIsTitleCenterStyle()) {
                f2 = 1.0f;
            }
            cOUITitleTextView.setAlpha(f2);
        }
        this.mIsAllowFadeInAnimation = isExpanded();
        this.mIsAllowFadeOutAnimation = !isExpanded();
        invalidate();
    }

    private void resetTextHelperInterpolator() {
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        PathInterpolator pathInterpolator = TITLE_PATH_INTERPOLATOR;
        cOUICollapsingTextHelper.setTextSizeInterpolator(pathInterpolator);
        this.mCollapsingTextHelper.setPositionInterpolator(pathInterpolator);
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.Companion);
        this.mCollapsingTextHelper.setBlendInterpolator(new k(cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().f11070b, cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().f11069a));
    }

    private void resetTitleCrossFadeOverlayForReuse(TextView textView) {
        textView.clearAnimation();
        textView.animate().cancel();
        getOverlay().remove(textView);
        textView.setAlpha(1.0f);
        textView.setVisibility(8);
    }

    private void resetToolbarTextState(COUIToolbar cOUIToolbar) {
        TextView cOUITitleTextView = cOUIToolbar.getCOUITitleTextView();
        if (cOUITitleTextView == null) {
            return;
        }
        cOUITitleTextView.setAlpha(1.0f);
        cOUITitleTextView.setTranslationY(0.0f);
        if (u3.f.c()) {
            return;
        }
        cOUITitleTextView.setRenderEffect(null);
    }

    private TextView resolveTitleExitOverlayForCurrentCapture() {
        return this.mTitleSwitchExitOldExpanded ? this.mTitleExitOverlayViewExpanded : this.mTitleExitOverlayViewCollapsed;
    }

    private View resolveTitlePreDrawAnchor() {
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        return cOUIToolbar != null ? cOUIToolbar : this;
    }

    private void showCollapsedTitleAnimation() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null || !cOUIToolbar.getIsTitleCenterStyle() || this.mCouiToolbar.getCOUITitleTextView() == null) {
            return;
        }
        getCollapsingTextHelper().setFadeModeStartFraction(1.0f);
        float expansionFraction = getCollapsingTextHelper().getExpansionFraction();
        float f2 = this.mFadeModeExpansionFraction;
        if (expansionFraction <= f2) {
            startFadeAnimation(false, this.mCouiToolbar);
        } else if (expansionFraction > f2 + this.mFadeModeExpansionFractionError) {
            startFadeAnimation(true, this.mCouiToolbar);
        }
    }

    private void softCancelContentSwitchAnimation() {
        removePendingTitlePreDraw();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.cancelAll();
        }
        resetAllTitleCrossFadeOverlaysForReuse();
        this.mTitleExitOverlayPrepared = false;
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        this.mIsContentSwitching = false;
    }

    private void startFadeAnimation(boolean z10, COUIToolbar cOUIToolbar) {
        TextView cOUITitleTextView = cOUIToolbar.getCOUITitleTextView();
        int height = cOUIToolbar.getHeight() - cOUITitleTextView.getBottom();
        if (z10) {
            this.mIsAllowFadeOutAnimation = true;
            if (!this.mIsAllowFadeInAnimation) {
                return;
            }
        } else {
            this.mIsAllowFadeInAnimation = true;
            if (!this.mIsAllowFadeOutAnimation) {
                return;
            }
        }
        float f2 = z10 ? 0.0f : 1.0f;
        float f10 = z10 ? 1.0f : 0.0f;
        h hVar = this.mAlphaSpringAnimation;
        if (hVar != null && hVar.f10770h) {
            if (z10) {
                this.mIsAllowFadeInAnimation = false;
            } else {
                this.mIsAllowFadeOutAnimation = false;
            }
            hVar.k(f10);
            return;
        }
        cOUITitleTextView.setTranslationY(z10 ? height : 0.0f);
        if (this.mAlphaSpringAnimation == null) {
            initAlphaSpringAnimation(cOUITitleTextView, height, f2, f10);
        }
        if (z10) {
            this.mIsAllowFadeInAnimation = false;
        } else {
            this.mIsAllowFadeOutAnimation = false;
        }
        this.mAlphaSpringAnimation.p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startParallelTitleExitForEditMode(Runnable runnable) {
        if (!this.mTitleExitOverlayPrepared) {
            runnable.run();
            return;
        }
        beginTitleContentSwitching();
        View viewPrepareExitOverlayForTitleSwitch = prepareExitOverlayForTitleSwitch();
        if (viewPrepareExitOverlayForTitleSwitch == null) {
            runnable.run();
        } else {
            ensureTextTransitionController();
            this.mTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, null, new t(4, this, runnable));
        }
    }

    private int transform(Canvas canvas) {
        Canvas canvas2;
        if (!((this.mTitleExtraScale == 1.0f && this.mTitleExtraAlpha == 1.0f && this.mTitleExtraTranslationY == 0.0f) ? false : true)) {
            return -1;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f2 = fArr[0];
        float f10 = fArr[1];
        int iSave = canvas.save();
        float f11 = this.mTitleExtraAlpha;
        if (f11 != 1.0f) {
            canvas2 = canvas;
            canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(f11 * 255.0f));
        } else {
            canvas2 = canvas;
        }
        float f12 = this.mTitleExtraScale;
        if (f12 != 1.0f) {
            canvas2.scale(f12, f12, f2, f10);
        }
        float f13 = this.mTitleExtraTranslationY;
        if (f13 != 0.0f) {
            canvas2.translate(0.0f, f13);
        }
        return iSave;
    }

    private void translateTitleIfNeed() {
        if (this.mCollapsedBounds == null) {
            return;
        }
        int iCalculateCollapsedBound = calculateCollapsedBound();
        this.mTitleTranslateOffset = iCalculateCollapsedBound;
        if (iCalculateCollapsedBound != 0) {
            this.mCollapsedBounds.offset(0, iCalculateCollapsedBound);
            this.mCollapsingTextHelper.recalculate();
        }
    }

    private void updateCollapsedBounds(boolean z10) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.mToolbarDirectChild;
        if (view == null) {
            view = this.mToolbar;
        }
        int maxOffsetForPinChild = getMaxOffsetForPinChild(view);
        DescendantOffsetUtils.getDescendantRect(this, this.mDummyView, this.mTmpRect);
        ViewGroup viewGroup = this.mToolbar;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        Rect rect = this.mTmpRect;
        int i7 = rect.left + (z10 ? titleMarginEnd : titleMarginStart);
        int i10 = rect.top + maxOffsetForPinChild + titleMarginTop;
        int i11 = rect.right;
        if (!z10) {
            titleMarginStart = titleMarginEnd;
        }
        cOUICollapsingTextHelper.setCollapsedBounds(i7, i10, i11 - titleMarginStart, (rect.bottom + maxOffsetForPinChild) - titleMarginBottom);
    }

    private void updateContentDescriptionFromTitle() {
        setContentDescription(getTitle());
    }

    private void updateContentScrimBounds(Drawable drawable, int i7, int i10) {
        updateContentScrimBounds(drawable, this.mToolbar, i7, i10);
    }

    private void updateDummyView() {
        View view;
        if (!this.mCollapsingTitleEnabled && (view = this.mDummyView) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.mDummyView);
            }
        }
        if (!this.mCollapsingTitleEnabled || this.mToolbar == null) {
            return;
        }
        if (this.mDummyView == null) {
            this.mDummyView = new View(getContext());
        }
        if (this.mDummyView.getParent() == null) {
            this.mToolbar.addView(this.mDummyView, -1, -1);
        }
    }

    private void updateFadeModeExpansionFraction() {
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            boolean z10 = false;
            int i7 = 0;
            while (true) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) parent;
                if (i7 >= cOUIAppBarLayout.getChildCount()) {
                    break;
                }
                View childAt = cOUIAppBarLayout.getChildAt(i7);
                if ((childAt instanceof COUISearchBar) || (childAt instanceof COUISearchViewAnimate)) {
                    z10 = true;
                    break;
                }
                i7++;
            }
            this.mFadeModeExpansionFraction = z10 ? FADE_MODE_EXPANSION_FRACTION_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION;
            this.mFadeModeExpansionFractionError = z10 ? FADE_MODE_EXPANSION_FRACTION_ERROR_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR;
        }
    }

    private void updateOverlayForCollapsedText(TextView textView) {
        applyCollapsedTitleAppearance(textView);
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        computeCollapsedTitleOverlayRectInto(this.mCollapsedTitleOverlayRectScratch);
        if (!this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
            COUIToolbar.attachTitleOverlayForCrossFade(this, textView, this.mCollapsedTitleOverlayRectScratch, this.mDrawCollapsingTitle ? 4 : 0);
            return;
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        if (cOUITitleTextView != null) {
            offsetTitleViewBoundsInto(this.mCollapsedTitleOverlayRectScratch, cOUITitleTextView);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                return;
            }
            COUIToolbar.attachTitleOverlayForCrossFade(this, textView, this.mCollapsedTitleOverlayRectScratch, 0);
        }
    }

    private void updateOverlayForExpandText(TextView textView) {
        applyExpandedTitleAppearance(textView);
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        if (!this.mCurrentBounds.isEmpty()) {
            fillCollapsedCanvasTitleOverlayRect(this.mCollapsedTitleOverlayRectScratch);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                this.mCollapsedTitleOverlayRectScratch.set(this.mCurrentBounds);
            }
        }
        if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
            return;
        }
        COUIToolbar.attachTitleOverlayForCrossFade(this, textView, this.mCollapsedTitleOverlayRectScratch, 0);
    }

    private void updateTextBounds(int i7, int i10, int i11, int i12, boolean z10) {
        View view;
        if (!this.mCollapsingTitleEnabled || (view = this.mDummyView) == null) {
            return;
        }
        WeakHashMap weakHashMap = o0.f6329a;
        boolean z11 = view.isAttachedToWindow() && this.mDummyView.getVisibility() == 0;
        this.mDrawCollapsingTitle = z11;
        if (z11 || z10) {
            boolean z12 = getLayoutDirection() == 1;
            updateCollapsedBounds(z12);
            this.mCollapsingTextHelper.setExpandedBounds(z12 ? this.mExpandedMarginEnd : this.mExpandedMarginStart, this.mTmpRect.top + this.mExpandedMarginTop, (i11 - i7) - (z12 ? this.mExpandedMarginStart : this.mExpandedMarginEnd), (i12 - i10) - this.mExpandedMarginBottom);
            this.mCollapsingTextHelper.setCollapsedTextSize(hasPersistentSubtitle() ? this.mCollapsedTitleTextSizeWithSubtitle : this.mCollapsedTitleTextSizeDefault);
            this.mCollapsingTextHelper.recalculate(z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextLayoutIfNeed() {
        StaticLayout staticLayout;
        StaticLayout staticLayoutCreateCouiStaticLayout;
        if (isExpanded() || isCollapsed() || getMaxLines() > 1 || (staticLayout = this.mTextLayout) == null) {
            return;
        }
        CharSequence text = staticLayout.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if ((text.toString().contains(ELLIPSIS_TWO_DOTS) || text.toString().contains(ELLIPSIS_NORMAL)) && (staticLayoutCreateCouiStaticLayout = createCouiStaticLayout()) != null) {
            this.mCollapsingTextHelper.textLayout = staticLayoutCreateCouiStaticLayout;
            this.mTextLayout = staticLayoutCreateCouiStaticLayout;
        }
    }

    private void updateTitleFromToolbarIfNeeded() {
        if (this.mToolbar != null && this.mCollapsingTitleEnabled && TextUtils.isEmpty(this.mCollapsingTextHelper.getText())) {
            setTitle(getToolbarTitle(this.mToolbar));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getIsTitleCenterStyle()) {
            setScrimAlpha(DEFAULT_NORMAL_TEXT_COLOR_ALPHA);
            showCollapsedTitleAnimation();
        }
        super.draw(canvas);
        ensureToolbar();
        if (this.mToolbar == null && (drawable = this.mContentScrim) != null && this.mScrimAlpha > 0) {
            drawable.mutate().setAlpha(this.mScrimAlpha);
            this.mContentScrim.draw(canvas);
        }
        if (this.mCollapsingTitleEnabled && this.mDrawCollapsingTitle && !this.mIsContentSwitching) {
            int iTransform = transform(canvas);
            if (this.mToolbar == null || this.mContentScrim == null || this.mScrimAlpha <= 0 || !isTitleCollapseFadeMode() || this.mCollapsingTextHelper.getExpansionFraction() >= this.mCollapsingTextHelper.getFadeModeThresholdFraction()) {
                this.mCollapsingTextHelper.draw(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.mContentScrim.getBounds(), Region.Op.DIFFERENCE);
                this.mCollapsingTextHelper.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (iTransform != -1) {
                canvas.restoreToCount(iTransform);
            }
        }
        if (this.mStatusBarScrim == null || this.mScrimAlpha <= 0) {
            return;
        }
        i1 i1Var = this.mLastInsets;
        int iD = i1Var != null ? i1Var.d() : 0;
        if (iD > 0) {
            this.mStatusBarScrim.setBounds(0, -this.mCurrentOffset, getWidth(), iD - this.mCurrentOffset);
            this.mStatusBarScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mStatusBarScrim.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        boolean z10;
        if (this.mContentScrim == null || this.mScrimAlpha <= 0 || !isToolbarChild(view)) {
            z10 = false;
        } else {
            updateContentScrimBounds(this.mContentScrim, view, getWidth(), getHeight());
            this.mContentScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mContentScrim.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.mStatusBarScrim;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        COUICollapsingTextHelper cOUICollapsingTextHelper = this.mCollapsingTextHelper;
        if (cOUICollapsingTextHelper != null) {
            state |= cOUICollapsingTextHelper.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public void fixCollapsingTitleAlpha() {
        this.mCollapsingTextHelper.setFadeModeStartFraction(1.0f);
        TextPaint textPaint = this.mTextPaint;
        if (textPaint != null) {
            textPaint.setAlpha(DEFAULT_NORMAL_TEXT_COLOR_ALPHA);
        }
    }

    public int getCollapsedTitleGravity() {
        return this.mCollapsingTextHelper.getCollapsedTextGravity();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.mCollapsingTextHelper.getCollapsedTypeface();
    }

    public COUICollapsingTextHelper getCollapsingTextHelper() {
        return this.mCollapsingTextHelper;
    }

    public StaticLayout getCollapsingTextLayout() {
        return this.mTextLayout;
    }

    public TextPaint getCollapsingTextPaint() {
        return this.mTextPaint;
    }

    public Drawable getContentScrim() {
        return this.mContentScrim;
    }

    public int getExpandedTitleGravity() {
        return this.mCollapsingTextHelper.getExpandedTextGravity();
    }

    public int getExpandedTitleMarginBottom() {
        return this.mExpandedMarginBottom;
    }

    public int getExpandedTitleMarginEnd() {
        return this.mExpandedMarginEnd;
    }

    public int getExpandedTitleMarginStart() {
        return this.mExpandedMarginStart;
    }

    public int getExpandedTitleMarginTop() {
        return this.mExpandedMarginTop;
    }

    public Typeface getExpandedTitleTypeface() {
        return this.mCollapsingTextHelper.getExpandedTypeface();
    }

    public int getHyphenationFrequency() {
        return this.mCollapsingTextHelper.getHyphenationFrequency();
    }

    public View getIconView() {
        return this.mIconView;
    }

    public int getLineCount() {
        return this.mCollapsingTextHelper.getLineCount();
    }

    public float getLineSpacingAdd() {
        return this.mCollapsingTextHelper.getLineSpacingAdd();
    }

    public float getLineSpacingMultiplier() {
        return this.mCollapsingTextHelper.getLineSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.mCollapsingTextHelper.getMaxLines();
    }

    public final int getMaxOffsetForPinChild(View view) {
        return ((getHeight() - getViewOffsetHelper(view).getLayoutTop()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public int getScrimAlpha() {
        return this.mScrimAlpha;
    }

    public long getScrimAnimationDuration() {
        return this.mScrimAnimationDuration;
    }

    public int getScrimVisibleHeightTrigger() {
        int i7 = this.mScrimVisibleHeightTrigger;
        if (i7 >= 0) {
            return i7 + this.mTopInsetApplied + this.mExtraMultilineHeight;
        }
        i1 i1Var = this.mLastInsets;
        int iD = i1Var != null ? i1Var.d() : 0;
        WeakHashMap weakHashMap = o0.f6329a;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min((minimumHeight * 2) + iD, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.mStatusBarScrim;
    }

    public CharSequence getTitle() {
        if (this.mCollapsingTitleEnabled) {
            return this.mCollapsingTextHelper.getText();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.mTitleCollapseMode;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.mCollapsingTextHelper.getPositionInterpolator();
    }

    public boolean isCollapsed() {
        return this.mCollapsingTextHelper.getExpansionFraction() == 1.0f;
    }

    public boolean isExpanded() {
        return this.mCollapsingTextHelper.getExpansionFraction() == 0.0f;
    }

    public boolean isExtraMultilineHeightEnabled() {
        return this.mExtraMultilineHeightEnabled;
    }

    public boolean isForceApplySystemWindowInsetTop() {
        return this.mForceApplySystemWindowInsetTop;
    }

    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.mCollapsingTextHelper.isRtlTextDirectionHeuristicsEnabled();
    }

    public boolean isTitleEnabled() {
        return this.mCollapsingTitleEnabled;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) parent;
            disableLiftOnScrollIfNeeded(cOUIAppBarLayout);
            WeakHashMap weakHashMap = o0.f6329a;
            setFitsSystemWindows(cOUIAppBarLayout.getFitsSystemWindows());
            if (this.mOnOffsetChangedListener == null) {
                this.mOnOffsetChangedListener = new OffsetUpdateListener();
            }
            cOUIAppBarLayout.addOnOffsetChangedListener(this.mOnOffsetChangedListener);
            d0.c(this);
        }
        View view = this.mIconView;
        if (view != null) {
            bringChildToFront(view);
        }
        setTouchscreenBlocksFocus(false);
        getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mCollapsingTextHelper.maybeUpdateFontWeightAdjustment(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ViewParent parent = getParent();
        COUIAppBarLayout.OnOffsetChangedListener onOffsetChangedListener = this.mOnOffsetChangedListener;
        if (onOffsetChangedListener != null && (parent instanceof COUIAppBarLayout)) {
            ((COUIAppBarLayout) parent).removeOnOffsetChangedListener(onOffsetChangedListener);
        }
        super.onDetachedFromWindow();
        ToolbarTextTransitionController toolbarTextTransitionController = this.mTextTransitionController;
        if (toolbarTextTransitionController != null) {
            toolbarTextTransitionController.release();
            this.mTextTransitionController = null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        updateFadeModeExpansionFraction();
        updateTextLayoutIfNeed();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        StaticLayout staticLayout;
        super.onLayout(z10, i7, i10, i11, i12);
        i1 i1Var = this.mLastInsets;
        if (i1Var != null) {
            int iD = i1Var.d();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                WeakHashMap weakHashMap = o0.f6329a;
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            getViewOffsetHelper(getChildAt(i14)).onViewLayout();
        }
        updateTextBounds(i7, i10, i11, i12, true);
        updateTitleFromToolbarIfNeeded();
        updateScrimVisibility();
        int childCount3 = getChildCount();
        for (int i15 = 0; i15 < childCount3; i15++) {
            getViewOffsetHelper(getChildAt(i15)).applyOffsets();
        }
        this.mTextLayout = this.mCollapsingTextHelper.textLayout;
        if (this.mCurrentBounds.isEmpty()) {
            this.mCurrentBounds = this.mCollapsingTextHelper.currentBounds;
        }
        if (this.mCollapsedBounds.isEmpty()) {
            this.mCollapsedBounds = this.mCollapsingTextHelper.collapsedBounds;
        }
        if (this.mExpandedBounds.isEmpty()) {
            this.mExpandedBounds = this.mCollapsingTextHelper.expandedBounds;
        }
        translateTitleIfNeed();
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getIsTitleCenterStyle()) {
            this.mCollapsingTextHelper.setCollapsedBounds(this.mExpandedBounds);
            this.mCollapsingTextHelper.recalculate();
        }
        View view = this.mIconView;
        if (view == null || view.getVisibility() != 0 || (staticLayout = this.mTextLayout) == null) {
            return;
        }
        if (calculateIsRtl(staticLayout.getText())) {
            Rect rect = this.mCollapsedBounds;
            rect.left = this.mIconView.getMeasuredWidth() + rect.left;
            Rect rect2 = this.mExpandedBounds;
            rect2.left = this.mIconView.getMeasuredWidth() + rect2.left;
        } else {
            this.mCollapsedBounds.right -= this.mIconView.getMeasuredWidth();
            this.mExpandedBounds.right -= this.mIconView.getMeasuredWidth();
        }
        this.mCollapsingTextHelper.recalculate();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v37 */
    /* JADX WARN: Type inference failed for: r10v38 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, com.google.android.material.appbar.COUICollapsingToolbarLayout] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i7, int i10) {
        ?? r5;
        ?? IsSmallScreen;
        int i11;
        COUICollapsingToolbarLayout cOUICollapsingToolbarLayout;
        ensureToolbar();
        super.onMeasure(i7, i10);
        int mode = View.MeasureSpec.getMode(i10);
        i1 i1Var = this.mLastInsets;
        int dimensionPixelOffset = 0;
        ?? r10 = 0;
        dimensionPixelOffset = 0;
        int iD = i1Var != null ? i1Var.d() : 0;
        if ((mode == 0 || this.mForceApplySystemWindowInsetTop) && iD > 0) {
            this.mTopInsetApplied = iD;
            super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        if (!this.mExtraMultilineHeightEnabled || this.mCollapsingTextHelper.getMaxLines() <= 1) {
            r5 = this;
        } else {
            updateTitleFromToolbarIfNeeded();
            cOUICollapsingToolbarLayout = this;
            cOUICollapsingToolbarLayout.updateTextBounds(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int expandedLineCount = cOUICollapsingToolbarLayout.mCollapsingTextHelper.getExpandedLineCount();
            if (expandedLineCount > 1) {
                r5 = cOUICollapsingToolbarLayout;
                cOUICollapsingToolbarLayout.mExtraMultilineHeight = (expandedLineCount - 1) * Math.round(cOUICollapsingToolbarLayout.mCollapsingTextHelper.getExpandedTextFullHeight());
                super.onMeasure(i7, View.MeasureSpec.makeMeasureSpec(cOUICollapsingToolbarLayout.getMeasuredHeight() + cOUICollapsingToolbarLayout.mExtraMultilineHeight, 1073741824));
                r5 = cOUICollapsingToolbarLayout;
            }
        }
        r5 = cOUICollapsingToolbarLayout;
        ViewGroup viewGroup = r5.mToolbar;
        if (viewGroup != null) {
            View view = r5.mToolbarDirectChild;
            if (view == null || view == r5) {
                r5.setMinimumHeight(getHeightWithMargins(viewGroup));
            } else {
                r5.setMinimumHeight(getHeightWithMargins(view));
            }
        }
        if (r5.mIsInsideSideNavigationBar) {
            r5.setExpandedTitleMarginStart(r5.mToolbarNormalPaddingStart);
            r5.setExpandedTitleMarginEnd(r5.mToolbarNormalPaddingEnd);
            return;
        }
        try {
            IsSmallScreen = COUIResponsiveUtils.isSmallScreen(r5.getContext(), r5.getMeasuredWidth());
            try {
                if (IsSmallScreen != 0) {
                    int dimensionPixelOffset2 = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_start_compat", "dimen", r5.getContext().getPackageName()));
                    dimensionPixelOffset = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_end_compat", "dimen", r5.getContext().getPackageName()));
                    IsSmallScreen = dimensionPixelOffset2;
                } else {
                    if (!COUIResponsiveUtils.isMediumScreen(r5.getContext(), r5.getMeasuredWidth(), v5.f.h(r5.getContext()))) {
                        if (COUIResponsiveUtils.isLargeScreen(r5.getContext(), r5.getMeasuredWidth(), v5.f.h(r5.getContext()))) {
                            int dimensionPixelOffset3 = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_start_expanded", "dimen", r5.getContext().getPackageName()));
                            dimensionPixelOffset = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_end_expanded", "dimen", r5.getContext().getPackageName()));
                            IsSmallScreen = dimensionPixelOffset3;
                        } else {
                            i11 = 0;
                        }
                        r5.setExpandedTitleMarginStart(r10);
                        r5.setExpandedTitleMarginEnd(i11);
                    }
                    int dimensionPixelOffset4 = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_start_medium", "dimen", r5.getContext().getPackageName()));
                    dimensionPixelOffset = r5.getContext().getResources().getDimensionPixelOffset(r5.getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_end_medium", "dimen", r5.getContext().getPackageName()));
                    IsSmallScreen = dimensionPixelOffset4;
                }
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            IsSmallScreen = dimensionPixelOffset;
        }
        int i12 = dimensionPixelOffset;
        r10 = IsSmallScreen;
        i11 = i12;
        r5.setExpandedTitleMarginStart(r10);
        r5.setExpandedTitleMarginEnd(i11);
    }

    @Override // android.view.View
    public void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        Drawable drawable = this.mContentScrim;
        if (drawable != null) {
            updateContentScrimBounds(drawable, i7, i10);
        }
    }

    public i1 onWindowInsetChanged(i1 i1Var) {
        WeakHashMap weakHashMap = o0.f6329a;
        i1 i1Var2 = getFitsSystemWindows() ? i1Var : null;
        if (!Objects.equals(this.mLastInsets, i1Var2)) {
            this.mLastInsets = i1Var2;
            requestLayout();
        }
        return i1Var.f6318a.c();
    }

    public void performEditModeTransition(CharSequence charSequence, Runnable runnable) {
        final COUICollapsingToolbarLayout cOUICollapsingToolbarLayout;
        int i7 = 1;
        ensureCouiToolbar();
        cancelEditModeTransition();
        if (getWidth() <= 0 || getHeight() <= 0 || !this.mCollapsingTitleEnabled || !isCollapsed()) {
            cOUICollapsingToolbarLayout = this;
        } else {
            cOUICollapsingToolbarLayout = this;
            cOUICollapsingToolbarLayout.updateTextBounds(0, 0, getWidth(), getHeight(), true);
        }
        com.coui.appcompat.toolbar.c cVar = new com.coui.appcompat.toolbar.c(new boolean[]{false}, runnable, i7);
        cOUICollapsingToolbarLayout.captureTitleExitOldPosition();
        cOUICollapsingToolbarLayout.prepareExitOverlayBeforeStructureSwitch();
        if (charSequence == null) {
            charSequence = cOUICollapsingToolbarLayout.getTitle();
        }
        COUIToolbar cOUIToolbar = cOUICollapsingToolbarLayout.mCouiToolbar;
        if (cOUIToolbar == null) {
            cOUICollapsingToolbarLayout.switchTitleContentWithAnimation(charSequence, cVar);
        } else {
            cOUIToolbar.editModeGroupTransition(cVar, cOUICollapsingToolbarLayout.mTitleExitOverlayPrepared ? new COUIToolbar.EditModeTitleExitStarter() { // from class: com.google.android.material.appbar.d
                @Override // com.coui.appcompat.toolbar.COUIToolbar.EditModeTitleExitStarter
                public final void startTitleExit(Runnable runnable2) {
                    this.f4207a.startParallelTitleExitForEditMode(runnable2);
                }
            } : null, new t(5, cOUICollapsingToolbarLayout, charSequence));
        }
    }

    public void setCollapsedTitleGravity(int i7) {
        this.mCollapsingTextHelper.setCollapsedTextGravity(i7);
    }

    public void setCollapsedTitleTextAppearance(int i7) {
        this.mCollapsingTextHelper.setCollapsedTextAppearance(i7);
    }

    public void setCollapsedTitleTextColor(int i7) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.mCollapsingTextHelper.setCollapsedTypeface(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.mContentScrim = drawableMutate;
            if (drawableMutate != null) {
                updateContentScrimBounds(drawableMutate, getWidth(), getHeight());
                this.mContentScrim.setCallback(this);
                this.mContentScrim.setAlpha(this.mScrimAlpha);
            }
            WeakHashMap weakHashMap = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void setContentScrimColor(int i7) {
        setContentScrim(new ColorDrawable(i7));
    }

    public void setContentScrimResource(int i7) {
        setContentScrim(y.a.b(getContext(), i7));
    }

    @Deprecated
    public void setEditStyle(boolean z10) {
        setIsTitleCenterStyle(z10);
    }

    public void setExpandedTitleColor(int i7) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i7));
    }

    public void setExpandedTitleGravity(int i7) {
        this.mCollapsingTextHelper.setExpandedTextGravity(i7);
    }

    public void setExpandedTitleMargin(int i7, int i10, int i11, int i12) {
        this.mExpandedMarginStart = i7;
        this.mExpandedMarginTop = i10;
        this.mExpandedMarginEnd = i11;
        this.mExpandedMarginBottom = i12;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i7) {
        this.mExpandedMarginBottom = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i7) {
        this.mExpandedMarginEnd = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i7) {
        this.mExpandedMarginStart = i7;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i7) {
        this.mExpandedMarginTop = i7;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i7) {
        this.mCollapsingTextHelper.setExpandedTextAppearance(i7);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.mCollapsingTextHelper.setExpandedTextColor(colorStateList);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.mCollapsingTextHelper.setExpandedTypeface(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.mExtraMultilineHeightEnabled = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.mForceApplySystemWindowInsetTop = z10;
    }

    public void setHyphenationFrequency(int i7) {
        this.mCollapsingTextHelper.setHyphenationFrequency(i7);
    }

    public void setIconView(int i7) {
        setIconView(i7 == 0 ? null : LayoutInflater.from(getContext()).inflate(i7, (ViewGroup) this, false));
    }

    public void setIsInsideSideNavigationBar(boolean z10) {
        this.mIsInsideSideNavigationBar = z10;
        requestLayout();
    }

    public void setIsTitleCenterStyle(boolean z10) {
        setTitleCollapseMode(0);
        setContentScrim(this.mContentScrimDrawable);
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null) {
            resetToolbarTextState(cOUIToolbar);
            this.mCouiToolbar.setIsTitleCenterStyle(z10);
            if (this.mCouiToolbar.getCOUITitleTextView() != null) {
                this.mCouiToolbar.getCOUITitleTextView().setAlpha(isExpanded() ? 0.0f : 1.0f);
            }
            if (z10) {
                getCollapsingTextHelper().setCollapsedTextColor(ColorStateList.valueOf(0));
            } else if (this.mCollapsedTextColor != null) {
                getCollapsingTextHelper().setCollapsedTextColor(this.mCollapsedTextColor);
            } else {
                getCollapsingTextHelper().setFadeModeStartFraction(DEFAULT_SCALE_MODE_START_FRACTION);
            }
        }
        this.mIsAllowFadeInAnimation = isExpanded();
        this.mIsAllowFadeOutAnimation = !isExpanded();
    }

    public void setLineSpacingAdd(float f2) {
        this.mCollapsingTextHelper.setLineSpacingAdd(f2);
    }

    public void setLineSpacingMultiplier(float f2) {
        this.mCollapsingTextHelper.setLineSpacingMultiplier(f2);
    }

    public void setMaxLines(int i7) {
        this.mCollapsingTextHelper.setMaxLines(i7);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.mCollapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(z10);
    }

    public void setScrimAlpha(int i7) {
        ViewGroup viewGroup;
        if (i7 != this.mScrimAlpha) {
            if (this.mContentScrim != null && (viewGroup = this.mToolbar) != null) {
                WeakHashMap weakHashMap = o0.f6329a;
                viewGroup.postInvalidateOnAnimation();
            }
            this.mScrimAlpha = i7;
            WeakHashMap weakHashMap2 = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void setScrimAnimationDuration(long j) {
        this.mScrimAnimationDuration = j;
    }

    public void setScrimVisibleHeightTrigger(int i7) {
        if (this.mScrimVisibleHeightTrigger != i7) {
            this.mScrimVisibleHeightTrigger = i7;
            updateScrimVisibility();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap weakHashMap = o0.f6329a;
        setScrimsShown(z10, isLaidOut() && !isInEditMode());
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.mStatusBarScrim;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.mStatusBarScrim = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.mStatusBarScrim.setState(getDrawableState());
                }
                Drawable drawable3 = this.mStatusBarScrim;
                WeakHashMap weakHashMap = o0.f6329a;
                b0.b.b(drawable3, getLayoutDirection());
                this.mStatusBarScrim.setVisible(getVisibility() == 0, false);
                this.mStatusBarScrim.setCallback(this);
                this.mStatusBarScrim.setAlpha(this.mScrimAlpha);
            }
            WeakHashMap weakHashMap2 = o0.f6329a;
            postInvalidateOnAnimation();
        }
    }

    public void setStatusBarScrimColor(int i7) {
        setStatusBarScrim(new ColorDrawable(i7));
    }

    public void setStatusBarScrimResource(int i7) {
        setStatusBarScrim(y.a.b(getContext(), i7));
    }

    public void setTitle(CharSequence charSequence) {
        this.mCollapsingTextHelper.setText(charSequence);
        updateContentDescriptionFromTitle();
        View view = this.mIconView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
        }
    }

    public void setTitleCollapseMode(int i7) {
        this.mTitleCollapseMode = i7;
        boolean zIsTitleCollapseFadeMode = isTitleCollapseFadeMode();
        this.mCollapsingTextHelper.setFadeModeEnabled(zIsTitleCollapseFadeMode);
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            disableLiftOnScrollIfNeeded((COUIAppBarLayout) parent);
        }
        if (zIsTitleCollapseFadeMode && this.mContentScrim == null) {
            float dimension = getResources().getDimension(R$dimen.design_appbar_elevation);
            l6.a aVar = this.mElevationOverlayProvider;
            setContentScrimColor(aVar.a(dimension, aVar.d));
        }
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.mCollapsingTitleEnabled) {
            this.mCollapsingTitleEnabled = z10;
            updateContentDescriptionFromTitle();
            updateDummyView();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.mCollapsingTextHelper.setPositionInterpolator(timeInterpolator);
    }

    public void setTitleTransform(float f2, float f10, float f11) {
        boolean z10;
        boolean z11 = true;
        if (this.mTitleExtraScale != f2) {
            this.mTitleExtraScale = f2;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.mTitleExtraAlpha != f10) {
            this.mTitleExtraAlpha = f10;
            z10 = true;
        }
        if (this.mTitleExtraTranslationY != f11) {
            this.mTitleExtraTranslationY = f11;
        } else {
            z11 = z10;
        }
        if (z11) {
            invalidate();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i7) {
        super.setVisibility(i7);
        boolean z10 = i7 == 0;
        Drawable drawable = this.mStatusBarScrim;
        if (drawable != null && drawable.isVisible() != z10) {
            this.mStatusBarScrim.setVisible(z10, false);
        }
        Drawable drawable2 = this.mContentScrim;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.mContentScrim.setVisible(z10, false);
    }

    public void switchTitleContentWithAnimation(CharSequence charSequence, Runnable runnable) {
        if (prepareTitleSwitchState(charSequence, runnable)) {
            removePendingTitlePreDraw();
            registerTitleCrossFadePreDraw(charSequence);
        }
    }

    public void updateIconViewLocationIfNeed() {
        View view;
        StaticLayout staticLayout = this.mTextLayout;
        if (staticLayout == null || this.mTextPaint == null) {
            return;
        }
        CharSequence text = staticLayout.getText();
        if (TextUtils.isEmpty(text) || (view = this.mIconView) == null || view.getVisibility() != 0) {
            return;
        }
        boolean z10 = text.toString().contains(ELLIPSIS_TWO_DOTS) || text.toString().contains(ELLIPSIS_NORMAL);
        Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
        float f2 = this.mCollapsingTextHelper.scale;
        boolean zCalculateIsRtl = calculateIsRtl(text);
        int i7 = (int) ((fontMetricsInt.descent - fontMetricsInt.ascent) * f2);
        int expansionFraction = (int) ((this.mCollapsingTextHelper.getExpansionFraction() * this.mTitleTranslateOffset) + ((getMeasuredHeight() - this.mCurrentBounds.top) - i7));
        int measuredWidth = (getMeasuredWidth() - this.mIconView.getMeasuredWidth()) - getExpandedTitleMarginEnd();
        if (!z10) {
            measuredWidth = Math.min((int) ((zCalculateIsRtl ? getMeasuredWidth() - this.mCurrentBounds.right : this.mCurrentBounds.left) + ((int) (this.mTextLayout.getLineWidth(0) * f2))), measuredWidth);
        } else if (!isExpanded()) {
            measuredWidth = (int) (zCalculateIsRtl ? this.mCurrentBounds.width() + getExpandedTitleMarginStart() : this.mCurrentBounds.right);
        }
        ViewGroup.LayoutParams layoutParams = this.mIconView.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams.height = i7;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = expansionFraction;
            marginLayoutParams.setMarginStart(measuredWidth);
            this.mIconView.setLayoutParams(layoutParams);
        }
    }

    public final void updateScrimVisibility() {
        if (this.mContentScrim == null && this.mStatusBarScrim == null) {
            return;
        }
        setScrimsShown(getHeight() + this.mCurrentOffset < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.mContentScrim || drawable == this.mStatusBarScrim;
    }

    public COUICollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.collapsingToolbarLayoutStyle);
    }

    private void updateContentScrimBounds(Drawable drawable, View view, int i7, int i10) {
        if (isTitleCollapseFadeMode() && view != null && this.mCollapsingTitleEnabled) {
            i10 = view.getBottom();
        }
        drawable.setBounds(0, 0, i7, i10);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.mCollapsingTextHelper.setCollapsedTextColor(colorStateList);
        this.mCollapsedTextColor = colorStateList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i7) {
        int i10 = DEF_STYLE_RES;
        super(a7.a.a(context, attributeSet, i7, i10), attributeSet, i7);
        this.mTitleTransformPivotScratch = new float[2];
        this.mRefreshToolbar = true;
        this.mTmpRect = new Rect();
        this.mScrimVisibleHeightTrigger = -1;
        this.mTopInsetApplied = 0;
        this.mExtraMultilineHeight = 0;
        this.mCollapsedSubtitleMarginTopIfNotHidden = 0;
        this.mToolbarNormalPaddingStart = 0;
        this.mToolbarNormalPaddingEnd = 0;
        this.mFadeModeExpansionFraction = DEFAULT_FADE_MODE_EXPANSION_FRACTION;
        this.mFadeModeExpansionFractionError = DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR;
        this.mCollapsedBounds = new Rect();
        this.mExpandedBounds = new Rect();
        this.mCurrentBounds = new RectF();
        this.mTitleSwitchExitOldRect = new RectF();
        this.mCollapsedTitleOverlayRectScratch = new RectF();
        this.mTitleExitOverlayPrepared = false;
        this.mIsContentSwitching = false;
        this.mIsAllowFadeInAnimation = false;
        this.mIsAllowFadeOutAnimation = false;
        this.mIsInsideSideNavigationBar = false;
        this.mTitleExtraScale = 1.0f;
        this.mTitleExtraAlpha = 1.0f;
        this.mTitleExtraTranslationY = 0.0f;
        this.mContentScrimDrawable = new ColorDrawable(0);
        this.mIconViewFirstLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (COUICollapsingToolbarLayout.this.mIconView == null) {
                    return;
                }
                COUICollapsingToolbarLayout.this.mIconView.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                COUICollapsingToolbarLayout.this.updateIconViewLocationIfNeed();
            }
        };
        Context context2 = getContext();
        COUICollapsingTextHelper cOUICollapsingTextHelper = new COUICollapsingTextHelper(this);
        this.mCollapsingTextHelper = cOUICollapsingTextHelper;
        cOUICollapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(false);
        this.mElevationOverlayProvider = new l6.a(context2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, com.google.android.material.R$styleable.CollapsingToolbarLayout, i7, i10, new int[0]);
        cOUICollapsingTextHelper.setExpandedTextGravity(typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        cOUICollapsingTextHelper.setCollapsedTextGravity(typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.mExpandedMarginBottom = dimensionPixelSize;
        this.mExpandedMarginEnd = dimensionPixelSize;
        this.mExpandedMarginTop = dimensionPixelSize;
        this.mExpandedMarginStart = dimensionPixelSize;
        int i11 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginStart;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.mExpandedMarginStart = typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, 0);
        }
        int i12 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginEnd;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.mExpandedMarginEnd = typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, 0);
        }
        int i13 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginTop;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.mExpandedMarginTop = typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, 0);
        }
        int i14 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleMarginBottom;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.mExpandedMarginBottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, 0);
        }
        this.mCollapsingTitleEnabled = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(com.google.android.material.R$styleable.CollapsingToolbarLayout_title));
        cOUICollapsingTextHelper.setExpandedTextAppearance(R$style.TextAppearance_Design_CollapsingToolbar_Expanded);
        cOUICollapsingTextHelper.setCollapsedTextAppearance(androidx.appcompat.R$style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        int i15 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            cOUICollapsingTextHelper.setExpandedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(i15, 0));
        }
        int i16 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            cOUICollapsingTextHelper.setCollapsedTextAppearance(typedArrayObtainStyledAttributes.getResourceId(i16, 0));
        }
        this.mCollapsedTitleTextSizeDefault = cOUICollapsingTextHelper.getCollapsedTextSize();
        int i17 = com.google.android.material.R$styleable.CollapsingToolbarLayout_expandedTitleTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            cOUICollapsingTextHelper.setExpandedTextColor(z7.d.e(context2, typedArrayObtainStyledAttributes, i17));
        }
        int i18 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            cOUICollapsingTextHelper.setCollapsedTextColor(z7.d.e(context2, typedArrayObtainStyledAttributes, i18));
        }
        this.mScrimVisibleHeightTrigger = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        int i19 = com.google.android.material.R$styleable.CollapsingToolbarLayout_maxLines;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            cOUICollapsingTextHelper.setMaxLines(typedArrayObtainStyledAttributes.getInt(i19, 1));
        }
        this.mScrimAnimationDuration = typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimAnimationDuration, DEFAULT_SCRIM_ANIMATION_DURATION);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.R$styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.R$styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.mToolbarId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R$styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.mForceApplySystemWindowInsetTop = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.mExtraMultilineHeightEnabled = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayObtainStyledAttributes.recycle();
        initCoui(attributeSet);
        try {
            this.mCollapsedSubtitleMarginTopIfNotHidden = context2.getResources().getDimensionPixelOffset(context2.getResources().getIdentifier("coui_appbar_subtitle_collapsed_margin_top", "dimen", context2.getPackageName()));
        } catch (Exception unused) {
        }
        try {
            this.mCollapsedTitleTextSizeWithSubtitle = context2.getResources().getDimension(context2.getResources().getIdentifier("coui_appbar_title_collapsed_with_subtitle_text_size", "dimen", context2.getPackageName()));
        } catch (Exception unused2) {
            this.mCollapsedTitleTextSizeWithSubtitle = this.mCollapsedTitleTextSizeDefault;
        }
        try {
            this.mToolbarNormalPaddingStart = getContext().getResources().getDimensionPixelOffset(getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_start", "dimen", getContext().getPackageName()));
            this.mToolbarNormalPaddingEnd = getContext().getResources().getDimensionPixelOffset(getContext().getResources().getIdentifier("coui_appbar_title_expanded_margin_end", "dimen", getContext().getPackageName()));
        } catch (Exception unused3) {
        }
        this.mCollapsedTextColor = this.mCollapsingTextHelper.getCollapsedTextColor();
        setWillNotDraw(false);
        u uVar = new u() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.2
            @Override // i0.u
            public i1 onApplyWindowInsets(View view, i1 i1Var) {
                return COUICollapsingToolbarLayout.this.onWindowInsetChanged(i1Var);
            }
        };
        WeakHashMap weakHashMap = o0.f6329a;
        f0.u(this, uVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setIconView(View view) {
        View view2 = this.mIconView;
        if (view2 == view) {
            return;
        }
        if (view == null) {
            if (view2 != null) {
                removeView(view2);
            }
            this.mIconView = null;
        } else {
            this.mIconView = view;
            addCouiIconView();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public void setScrimsShown(boolean z10, boolean z11) {
        if (this.mScrimsAreShown != z10) {
            if (z11) {
                animateScrim(z10 ? DEFAULT_NORMAL_TEXT_COLOR_ALPHA : 0);
            } else {
                setScrimAlpha(z10 ? DEFAULT_NORMAL_TEXT_COLOR_ALPHA : 0);
            }
            this.mScrimsAreShown = z10;
        }
    }

    public static class LayoutParams extends FrameLayout.LayoutParams {
        public static final int COLLAPSE_MODE_OFF = 0;
        public static final int COLLAPSE_MODE_PARALLAX = 2;
        public static final int COLLAPSE_MODE_PIN = 1;
        private static final float DEFAULT_PARALLAX_MULTIPLIER = 0.5f;
        int collapseMode;
        float parallaxMult;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.google.android.material.R$styleable.CollapsingToolbarLayout_Layout);
            this.collapseMode = typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            setParallaxMultiplier(typedArrayObtainStyledAttributes.getFloat(com.google.android.material.R$styleable.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, DEFAULT_PARALLAX_MULTIPLIER));
            typedArrayObtainStyledAttributes.recycle();
        }

        public int getCollapseMode() {
            return this.collapseMode;
        }

        public float getParallaxMultiplier() {
            return this.parallaxMult;
        }

        public void setCollapseMode(int i7) {
            this.collapseMode = i7;
        }

        public void setParallaxMultiplier(float f2) {
            this.parallaxMult = f2;
        }

        public LayoutParams(int i7, int i10) {
            super(i7, i10);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }

        public LayoutParams(int i7, int i10, int i11) {
            super(i7, i10, i11);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }

        public LayoutParams(FrameLayout.LayoutParams layoutParams) {
            super(layoutParams);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }
    }
}
