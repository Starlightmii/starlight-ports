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
import androidx.appcompat.app.l0;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.e0;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.i0;
import androidx.core.view.k0;
import androidx.core.view.n1;
import androidx.core.view.t0;
import androidx.core.view.w;
import com.coui.appcompat.grid.COUIResponsiveUtils;
import com.coui.appcompat.searchview.COUISearchBar;
import com.coui.appcompat.searchview.COUISearchViewAnimate;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.coui.appcompat.toolbar.ToolbarTextTransitionController;
import com.google.android.material.R$attr;
import com.google.android.material.R$id;
import com.google.android.material.R$style;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParams;
import com.google.android.material.appbar.olivelink.COUICollapsableAppBarLayoutParamsExtKt;
import com.google.android.material.internal.DescendantOffsetUtils;
import com.google.android.material.internal.ThemeEnforcement;
import com.support.appcompat.R$bool;
import com.support.toolbar.R$dimen;
import com.support.toolbar.R$styleable;
import g1.i;
import g1.j;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.WeakHashMap;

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
    private i mAlphaSpringAnimation;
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
    final x5.a mElevationOverlayProvider;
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
    n1 mLastInsets;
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
    private StaticLayout mTitleExitOverlayLayoutSnapshot;
    private boolean mTitleExitOverlayPrepared;
    private View mTitleExitOverlayViewCollapsed;
    private View mTitleExitOverlayViewExpanded;
    private float mTitleExtraAlpha;
    private float mTitleExtraScale;
    private float mTitleExtraTranslationY;
    private View mTitleOverlayInView;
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
    private static final PathInterpolator TITLE_PATH_INTERPOLATOR = new com.coui.appcompat.animation.b(0);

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
            COUICollapsingToolbarLayout.this.mTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, viewPrepareEnterOverlayForTitleSwitch, new d(this, 0));
            return true;
        }
    }

    public static final class CollapsingTitleDrawOverlay extends View {
        private boolean mAlignDrawToBoundsOrigin;
        private final boolean mForExitOverlay;
        private final COUICollapsingToolbarLayout mHost;
        private final RectF mOverlayBoundsScratch;

        public CollapsingTitleDrawOverlay(Context context, COUICollapsingToolbarLayout cOUICollapsingToolbarLayout, boolean z10) {
            super(context);
            this.mOverlayBoundsScratch = new RectF();
            this.mHost = cOUICollapsingToolbarLayout;
            this.mForExitOverlay = z10;
            setWillNotDraw(false);
            setVisibility(8);
            setImportantForAccessibility(2);
        }

        @Override // android.view.View
        public void onDraw(Canvas canvas) {
            StaticLayout staticLayout = this.mForExitOverlay ? this.mHost.mTitleExitOverlayLayoutSnapshot : this.mHost.getCollapsingTextHelper().textLayout;
            if (staticLayout == null) {
                return;
            }
            this.mOverlayBoundsScratch.set(getX(), getY(), getX() + getWidth(), getY() + getHeight());
            this.mHost.getCollapsingTextHelper().drawTextLayoutInOverlayBounds(canvas, this.mOverlayBoundsScratch, staticLayout, this.mAlignDrawToBoundsOrigin);
        }

        public void setAlignDrawToBoundsOrigin(boolean z10) {
            this.mAlignDrawToBoundsOrigin = z10;
        }
    }

    public class OffsetUpdateListener implements COUIAppBarLayout.OnOffsetChangedListener {
        public OffsetUpdateListener() {
        }

        @Override // com.google.android.material.appbar.COUIAppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.COUIAppBarLayout.BaseOnOffsetChangedListener
        public void onOffsetChanged(COUIAppBarLayout cOUIAppBarLayout, int i9) {
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout.mCurrentOffset = i9;
            n1 n1Var = cOUICollapsingToolbarLayout.mLastInsets;
            int iD = n1Var != null ? n1Var.d() : 0;
            int childCount = COUICollapsingToolbarLayout.this.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = COUICollapsingToolbarLayout.this.getChildAt(i10);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                ViewOffsetHelper viewOffsetHelper = COUICollapsingToolbarLayout.getViewOffsetHelper(childAt);
                int i11 = layoutParams.collapseMode;
                if (i11 == 1) {
                    viewOffsetHelper.setTopAndBottomOffset(o9.e.i(-i9, 0, COUICollapsingToolbarLayout.this.getMaxOffsetForPinChild(childAt)));
                } else if (i11 == 2) {
                    viewOffsetHelper.setTopAndBottomOffset(Math.round((-i9) * layoutParams.parallaxMult));
                }
            }
            COUICollapsingToolbarLayout.this.updateScrimVisibility();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout2 = COUICollapsingToolbarLayout.this;
            if (cOUICollapsingToolbarLayout2.mStatusBarScrim != null && iD > 0) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(cOUICollapsingToolbarLayout2);
            }
            int height = COUICollapsingToolbarLayout.this.getHeight();
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout3 = COUICollapsingToolbarLayout.this;
            WeakHashMap weakHashMap2 = t0.f1408a;
            int iD2 = (height - e0.d(cOUICollapsingToolbarLayout3)) - iD;
            float f3 = iD2;
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setFadeModeStartFraction(Math.min(COUICollapsingToolbarLayout.DEFAULT_FADE_MODE_START_FRACTION, (height - COUICollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f3));
            COUICollapsingToolbarLayout cOUICollapsingToolbarLayout4 = COUICollapsingToolbarLayout.this;
            cOUICollapsingToolbarLayout4.mCollapsingTextHelper.setCurrentOffsetY(cOUICollapsingToolbarLayout4.mCurrentOffset + iD2);
            COUICollapsingToolbarLayout.this.mCollapsingTextHelper.setExpansionFraction(Math.abs(i9) / f3);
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

    private void addIconView() {
        View view = this.mIconView;
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof CollapsingToolbarLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) ((CollapsingToolbarLayout.LayoutParams) layoutParams)).gravity = 8388691;
        }
        addView(this.mIconView, getChildCount());
        this.mIconView.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
    }

    private void animateScrim(int i9) {
        ensureToolbar();
        ValueAnimator valueAnimator = this.mScrimAnimator;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.mScrimAnimator = valueAnimator2;
            valueAnimator2.setInterpolator(i9 > this.mScrimAlpha ? n5.a.c : n5.a.d);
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
        this.mScrimAnimator.setIntValues(this.mScrimAlpha, i9);
        this.mScrimAnimator.start();
    }

    private void attachEnterCanvasTitleOverlay(View view) {
        this.mCollapsedTitleOverlayRectScratch.setEmpty();
        if (!isExpanded()) {
            computeCollapsedTitleOverlayRectInto(this.mCollapsedTitleOverlayRectScratch);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                COUIToolbar cOUIToolbar = this.mCouiToolbar;
                TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
                if (cOUITitleTextView != null) {
                    offsetTitleViewBoundsInto(this.mCollapsedTitleOverlayRectScratch, cOUITitleTextView);
                }
            }
        } else if (!this.mCurrentBounds.isEmpty()) {
            fillCollapsedCanvasTitleOverlayRect(this.mCollapsedTitleOverlayRectScratch);
            if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
                this.mCollapsedTitleOverlayRectScratch.set(this.mCurrentBounds);
            }
        }
        if (this.mCollapsedTitleOverlayRectScratch.isEmpty()) {
            return;
        }
        COUIToolbar.attachTitleOverlayForCrossFade(this, view, this.mCollapsedTitleOverlayRectScratch, 0);
        view.invalidate();
    }

    private void attachTitleOverlayToSelfOverlay(View view) {
        getOverlay().remove(view);
        getOverlay().add(view);
    }

    private void beginTitleContentSwitching() {
        this.mIsContentSwitching = true;
        this.mIsAllowFadeInAnimation = false;
        this.mIsAllowFadeOutAnimation = false;
        if (!this.mTitleExitOverlayPrepared || !this.mTitleSwitchExitOldDirect) {
            hideToolbarTitleTemporarily();
        }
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
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(this) == 1;
        if (this.mCollapsingTextHelper.isRtlTextDirectionHeuristicsEnabled()) {
            return (z10 ? z.g.d : z.g.c).b(charSequence.length(), charSequence);
        }
        return z10;
    }

    private void cancelEditModeTransition() {
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null) {
            cOUIToolbar.cancelTransition();
        }
        softCancelContentSwitchAnimation();
        i iVar = this.mAlphaSpringAnimation;
        if (iVar == null || !iVar.f9042i) {
            return;
        }
        iVar.c();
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
        float f3 = cOUICollapsingTextHelper.scale;
        if (f3 != DEFAULT_FADE_MODE_START_FRACTION && f3 != 0.0f) {
            CharSequence text = cOUICollapsingTextHelper.getText();
            try {
                return StaticLayoutBuilderCompat.obtain(text, this.mTextPaint, (int) (this.mCurrentBounds.width() / f3)).setEllipsize(TextUtils.TruncateAt.END).setIsRtl(calculateIsRtl(text)).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(false).setMaxLines(1).build();
            } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException unused) {
            }
        }
        return null;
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
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt = getChildAt(i9);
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
            this.mTitleExitOverlayViewExpanded = new CollapsingTitleDrawOverlay(getContext(), this, true);
        }
        if (this.mTitleExitOverlayViewCollapsed == null) {
            this.mTitleExitOverlayViewCollapsed = new CollapsingTitleDrawOverlay(getContext(), this, true);
        }
    }

    private void ensureTitleOverlayInView() {
        if (this.mTitleOverlayInView == null) {
            this.mTitleOverlayInView = new CollapsingTitleDrawOverlay(getContext(), this, false);
        }
    }

    private void ensureToolbar() {
        if (this.mRefreshToolbar) {
            ViewGroup viewGroup = null;
            this.mToolbar = null;
            this.mToolbarDirectChild = null;
            int i9 = this.mToolbarId;
            if (i9 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i9);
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
            if (!isTitleCollapseFadeMode() && titleLayoutScale > 0.0f && titleLayoutScale != DEFAULT_FADE_MODE_START_FRACTION) {
                fMax = Math.max(fMax * titleLayoutScale, DEFAULT_FADE_MODE_START_FRACTION);
                fMax2 = Math.max(fMax2 * titleLayoutScale, DEFAULT_FADE_MODE_START_FRACTION);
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
        if (this.mTitleExtraScale == DEFAULT_FADE_MODE_START_FRACTION && this.mTitleExtraAlpha == DEFAULT_FADE_MODE_START_FRACTION && this.mTitleExtraTranslationY == 0.0f) {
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
        int i9 = R$id.view_offset_helper;
        ViewOffsetHelper viewOffsetHelper = (ViewOffsetHelper) view.getTag(i9);
        if (viewOffsetHelper != null) {
            return viewOffsetHelper;
        }
        ViewOffsetHelper viewOffsetHelper2 = new ViewOffsetHelper(view);
        view.setTag(i9, viewOffsetHelper2);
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

    private void initAlphaSpringAnimation(final TextView textView, final int i9, float f3, float f10) {
        i iVar = new i(new androidx.dynamicanimation.animation.h());
        this.mAlphaSpringAnimation = iVar;
        iVar.h(0.00390625f);
        j jVar = new j(f10);
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.INSTANCE);
        jVar.a(cOUICollapsableAppBarLayoutParams.getAlphaSpring().f9080a);
        jVar.b(cOUICollapsableAppBarLayoutParams.getAlphaSpring().f9081b);
        i iVar2 = this.mAlphaSpringAnimation;
        iVar2.x = jVar;
        iVar2.j(f3);
        this.mAlphaSpringAnimation.b(new g1.g() { // from class: com.google.android.material.appbar.b
            @Override // g1.g
            public final void a(g1.h hVar, float f11, float f12) {
                COUICollapsingToolbarLayout.lambda$initAlphaSpringAnimation$0(textView, i9, hVar, f11, f12);
            }
        });
        this.mAlphaSpringAnimation.a(new g(this, 1));
    }

    private void initCoui(AttributeSet attributeSet) {
        resetTextHelperInterpolator();
        TextPaint textPaint = this.mCollapsingTextHelper.textPaint;
        this.mTextPaint = textPaint;
        if (textPaint != null) {
            this.mTextPaint.setElegantTextHeight(getContext().getResources().getBoolean(R$bool.coui_support_elegant_text_height));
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
            if (view != this.mToolbar) {
                return false;
            }
        } else if (view != view2) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initAlphaSpringAnimation$0(TextView textView, int i9, g1.h hVar, float f3, float f10) {
        textView.setAlpha(f3);
        float f11 = DEFAULT_FADE_MODE_START_FRACTION - f3;
        textView.setTranslationY(i9 * f11);
        if (com.coui.appcompat.g.e()) {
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
    public /* synthetic */ void lambda$initAlphaSpringAnimation$1(g1.h hVar, boolean z10, float f3, float f10) {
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
        if (this.mTitleExtraScale == DEFAULT_FADE_MODE_START_FRACTION && this.mTitleExtraTranslationY == 0.0f) {
            return;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f3 = fArr[0];
        float f10 = fArr[1];
        float f11 = this.mTitleExtraScale;
        float f12 = this.mTitleExtraTranslationY;
        float f13 = rectF.left;
        float f14 = rectF.top;
        float f15 = rectF.right;
        float f16 = rectF.bottom;
        float fA = androidx.view.e.a(f13, f3, f11, f3);
        float f17 = ((f14 - f10) * f11) + f10 + f12;
        float fA2 = androidx.view.e.a(f15, f3, f11, f3);
        float f18 = ((f16 - f10) * f11) + f10 + f12;
        rectF.set(Math.min(Math.min(fA, fA2), Math.min(fA, fA2)), Math.min(Math.min(f17, f17), Math.min(f18, f18)), Math.max(Math.max(fA, fA2), Math.max(fA, fA2)), Math.max(Math.max(f17, f17), Math.max(f18, f18)));
    }

    private void offsetTitleViewBoundsInto(RectF rectF, TextView textView) {
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        getLocationOnScreen(iArr);
        textView.getLocationOnScreen(iArr2);
        float f3 = iArr2[0] - iArr[0];
        float f10 = iArr2[1] - iArr[1];
        rectF.set(f3, f10, Math.max(textView.getWidth(), 1) + f3, Math.max(textView.getHeight(), 1) + f10);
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
        View view = this.mTitleOverlayInView;
        if (view == null) {
            resetContentSwitchState();
            return null;
        }
        view.setAlpha(DEFAULT_FADE_MODE_START_FRACTION);
        attachEnterCanvasTitleOverlay(this.mTitleOverlayInView);
        this.mTitleOverlayInView.setVisibility(0);
        attachTitleOverlayToSelfOverlay(this.mTitleOverlayInView);
        return this.mTitleOverlayInView;
    }

    private void prepareExitOverlayBeforeStructureSwitch() {
        this.mTitleExitOverlayPrepared = false;
        if (TextUtils.isEmpty(getTitle()) || this.mTitleSwitchExitOldRect.isEmpty()) {
            return;
        }
        if (this.mTitleSwitchExitOldDirect) {
            this.mTitleExitOverlayPrepared = true;
            return;
        }
        ensureTitleOverlayExitViews();
        View viewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
        if (viewResolveTitleExitOverlayForCurrentCapture == null) {
            return;
        }
        resetAllTitleCrossFadeOverlaysForReuse();
        COUIToolbar.attachTitleOverlayForCrossFade(this, viewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 4);
        this.mTitleExitOverlayLayoutSnapshot = this.mCollapsingTextHelper.textLayout;
        if (viewResolveTitleExitOverlayForCurrentCapture instanceof CollapsingTitleDrawOverlay) {
            ((CollapsingTitleDrawOverlay) viewResolveTitleExitOverlayForCurrentCapture).setAlignDrawToBoundsOrigin(false);
        }
        viewResolveTitleExitOverlayForCurrentCapture.invalidate();
        this.mTitleExitOverlayPrepared = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View prepareExitOverlayForTitleSwitch() {
        if (!this.mTitleExitOverlayPrepared || this.mTitleSwitchExitOldRect.isEmpty()) {
            return null;
        }
        if (!this.mTitleSwitchExitOldDirect) {
            View viewResolveTitleExitOverlayForCurrentCapture = resolveTitleExitOverlayForCurrentCapture();
            if (viewResolveTitleExitOverlayForCurrentCapture == null) {
                return null;
            }
            COUIToolbar.attachTitleOverlayForCrossFade(this, viewResolveTitleExitOverlayForCurrentCapture, this.mTitleSwitchExitOldRect, 0);
            viewResolveTitleExitOverlayForCurrentCapture.invalidate();
            return viewResolveTitleExitOverlayForCurrentCapture;
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        TextView cOUITitleTextView = cOUIToolbar != null ? cOUIToolbar.getCOUITitleTextView() : null;
        if (cOUITitleTextView == null) {
            return null;
        }
        cOUITitleTextView.setVisibility(0);
        cOUITitleTextView.setAlpha(DEFAULT_FADE_MODE_START_FRACTION);
        return cOUITitleTextView;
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
        View view = this.mTitleOverlayInView;
        if (view != null) {
            resetTitleCrossFadeOverlayForReuse(view);
        }
        View view2 = this.mTitleExitOverlayViewExpanded;
        if (view2 != null) {
            resetTitleCrossFadeOverlayForReuse(view2);
        }
        View view3 = this.mTitleExitOverlayViewCollapsed;
        if (view3 != null) {
            resetTitleCrossFadeOverlayForReuse(view3);
        }
        this.mTitleExitOverlayLayoutSnapshot = null;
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
            float f3 = 0.0f;
            cOUITitleTextView.setTranslationY(0.0f);
            if (!com.coui.appcompat.g.e()) {
                cOUITitleTextView.setRenderEffect(null);
            }
            if (!isExpanded() && this.mCouiToolbar.getIsTitleCenterStyle()) {
                f3 = DEFAULT_FADE_MODE_START_FRACTION;
            }
            cOUITitleTextView.setAlpha(f3);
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
        COUICollapsableAppBarLayoutParams cOUICollapsableAppBarLayoutParams = COUICollapsableAppBarLayoutParamsExtKt.get(COUICollapsableAppBarLayoutParams.INSTANCE);
        this.mCollapsingTextHelper.setBlendInterpolator(new com.coui.appcompat.animation.j(cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().f9081b, cOUICollapsableAppBarLayoutParams.getTitleAlphaSpring().f9080a));
    }

    private void resetTitleCrossFadeOverlayForReuse(View view) {
        view.clearAnimation();
        view.animate().cancel();
        getOverlay().remove(view);
        view.setAlpha(DEFAULT_FADE_MODE_START_FRACTION);
        view.setVisibility(8);
        if (view instanceof CollapsingTitleDrawOverlay) {
            ((CollapsingTitleDrawOverlay) view).setAlignDrawToBoundsOrigin(false);
        }
    }

    private void resetToolbarTextState(COUIToolbar cOUIToolbar) {
        TextView cOUITitleTextView = cOUIToolbar.getCOUITitleTextView();
        if (cOUITitleTextView == null) {
            return;
        }
        cOUITitleTextView.setAlpha(DEFAULT_FADE_MODE_START_FRACTION);
        cOUITitleTextView.setTranslationY(0.0f);
        if (com.coui.appcompat.g.e()) {
            return;
        }
        cOUITitleTextView.setRenderEffect(null);
    }

    private View resolveTitleExitOverlayForCurrentCapture() {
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
        getCollapsingTextHelper().setFadeModeStartFraction(DEFAULT_FADE_MODE_START_FRACTION);
        float expansionFraction = getCollapsingTextHelper().getExpansionFraction();
        float f3 = this.mFadeModeExpansionFraction;
        if (expansionFraction <= f3) {
            startFadeAnimation(false, this.mCouiToolbar);
        } else if (expansionFraction > f3 + this.mFadeModeExpansionFractionError) {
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
        float f3 = DEFAULT_FADE_MODE_START_FRACTION;
        float f10 = z10 ? 0.0f : 1.0f;
        if (!z10) {
            f3 = 0.0f;
        }
        i iVar = this.mAlphaSpringAnimation;
        if (iVar != null && iVar.f9042i) {
            if (z10) {
                this.mIsAllowFadeInAnimation = false;
            } else {
                this.mIsAllowFadeOutAnimation = false;
            }
            iVar.k(f3);
            return;
        }
        cOUITitleTextView.setTranslationY(z10 ? height : 0.0f);
        if (this.mAlphaSpringAnimation == null) {
            initAlphaSpringAnimation(cOUITitleTextView, height, f10, f3);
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
            this.mTextTransitionController.startCrossFade(viewPrepareExitOverlayForTitleSwitch, null, new l0(12, this, runnable));
        }
    }

    private int transform(Canvas canvas) {
        if (!((this.mTitleExtraScale == DEFAULT_FADE_MODE_START_FRACTION && this.mTitleExtraAlpha == DEFAULT_FADE_MODE_START_FRACTION && this.mTitleExtraTranslationY == 0.0f) ? false : true)) {
            return -1;
        }
        computeTitleTransformPivot(this.mTitleTransformPivotScratch);
        float[] fArr = this.mTitleTransformPivotScratch;
        float f3 = fArr[0];
        float f10 = fArr[1];
        int iSave = canvas.save();
        float f11 = this.mTitleExtraAlpha;
        if (f11 != DEFAULT_FADE_MODE_START_FRACTION) {
            canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), Math.round(f11 * 255.0f));
        }
        float f12 = this.mTitleExtraScale;
        if (f12 != DEFAULT_FADE_MODE_START_FRACTION) {
            canvas.scale(f12, f12, f3, f10);
        }
        float f13 = this.mTitleExtraTranslationY;
        if (f13 == 0.0f) {
            return iSave;
        }
        canvas.translate(0.0f, f13);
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
        int i9 = rect.left + (z10 ? titleMarginEnd : titleMarginStart);
        int i10 = rect.top + maxOffsetForPinChild + titleMarginTop;
        int i11 = rect.right;
        if (!z10) {
            titleMarginStart = titleMarginEnd;
        }
        cOUICollapsingTextHelper.setCollapsedBounds(i9, i10, i11 - titleMarginStart, (rect.bottom + maxOffsetForPinChild) - titleMarginBottom);
    }

    private void updateContentDescriptionFromTitle() {
        setContentDescription(getTitle());
    }

    private void updateContentScrimBounds(Drawable drawable, int i9, int i10) {
        updateContentScrimBounds(drawable, this.mToolbar, i9, i10);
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
            int i9 = 0;
            while (true) {
                COUIAppBarLayout cOUIAppBarLayout = (COUIAppBarLayout) parent;
                if (i9 >= cOUIAppBarLayout.getChildCount()) {
                    break;
                }
                View childAt = cOUIAppBarLayout.getChildAt(i9);
                if ((childAt instanceof COUISearchBar) || (childAt instanceof COUISearchViewAnimate)) {
                    z10 = true;
                    break;
                }
                i9++;
            }
            this.mFadeModeExpansionFraction = z10 ? FADE_MODE_EXPANSION_FRACTION_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION;
            this.mFadeModeExpansionFractionError = z10 ? FADE_MODE_EXPANSION_FRACTION_ERROR_WITH_SEARCH : DEFAULT_FADE_MODE_EXPANSION_FRACTION_ERROR;
        }
    }

    private void updateTextBounds(int i9, int i10, int i11, int i12, boolean z10) {
        View view;
        if (!this.mCollapsingTitleEnabled || (view = this.mDummyView) == null) {
            return;
        }
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z11 = h0.b(view) && this.mDummyView.getVisibility() == 0;
        this.mDrawCollapsingTitle = z11;
        if (z11 || z10) {
            boolean z12 = f0.d(this) == 1;
            updateCollapsedBounds(z12);
            this.mCollapsingTextHelper.setExpandedBounds(z12 ? this.mExpandedMarginEnd : this.mExpandedMarginStart, this.mTmpRect.top + this.mExpandedMarginTop, (i11 - i9) - (z12 ? this.mExpandedMarginStart : this.mExpandedMarginEnd), (i12 - i10) - this.mExpandedMarginBottom);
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
        ensureCouiToolbar();
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar != null && cOUIToolbar.getIsTitleCenterStyle()) {
            setScrimAlpha(DEFAULT_NORMAL_TEXT_COLOR_ALPHA);
            showCollapsedTitleAnimation();
        }
        super.draw(canvas);
        if (this.mStatusBarScrim == null || this.mScrimAlpha <= 0) {
            return;
        }
        n1 n1Var = this.mLastInsets;
        int iD = n1Var != null ? n1Var.d() : 0;
        if (iD > 0) {
            this.mStatusBarScrim.setBounds(0, -this.mCurrentOffset, getWidth(), iD - this.mCurrentOffset);
            this.mStatusBarScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mStatusBarScrim.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j2) {
        boolean z10;
        if (this.mContentScrim == null || this.mScrimAlpha <= 0 || !isToolbarChild(view)) {
            z10 = false;
        } else {
            updateContentScrimBounds(this.mContentScrim, view, getWidth(), getHeight());
            this.mContentScrim.mutate().setAlpha(this.mScrimAlpha);
            this.mContentScrim.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j2) || z10;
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
        this.mCollapsingTextHelper.setFadeModeStartFraction(DEFAULT_FADE_MODE_START_FRACTION);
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
        int i9 = this.mScrimVisibleHeightTrigger;
        if (i9 >= 0) {
            return i9 + this.mTopInsetApplied + this.mExtraMultilineHeight;
        }
        n1 n1Var = this.mLastInsets;
        int iD = n1Var != null ? n1Var.d() : 0;
        WeakHashMap weakHashMap = t0.f1408a;
        int iD2 = e0.d(this);
        return iD2 > 0 ? Math.min((iD2 * 2) + iD, getHeight()) : getHeight() / 3;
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
        return this.mCollapsingTextHelper.getExpansionFraction() == DEFAULT_FADE_MODE_START_FRACTION;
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
            WeakHashMap weakHashMap = t0.f1408a;
            setFitsSystemWindows(e0.b(cOUIAppBarLayout));
            if (this.mOnOffsetChangedListener == null) {
                this.mOnOffsetChangedListener = new OffsetUpdateListener();
            }
            cOUIAppBarLayout.addOnOffsetChangedListener(this.mOnOffsetChangedListener);
            i0.c(this);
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

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable;
        super.onDraw(canvas);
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
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        updateFadeModeExpansionFraction();
        updateTextLayoutIfNeed();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        StaticLayout staticLayout;
        super.onLayout(z10, i9, i10, i11, i12);
        n1 n1Var = this.mLastInsets;
        if (n1Var != null) {
            int iD = n1Var.d();
            int childCount = getChildCount();
            for (int i13 = 0; i13 < childCount; i13++) {
                View childAt = getChildAt(i13);
                WeakHashMap weakHashMap = t0.f1408a;
                if (!e0.b(childAt) && childAt.getTop() < iD) {
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i14 = 0; i14 < childCount2; i14++) {
            getViewOffsetHelper(getChildAt(i14)).onViewLayout();
        }
        updateTextBounds(i9, i10, i11, i12, true);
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
        if (view != null && view.getVisibility() == 0 && (staticLayout = this.mTextLayout) != null) {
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
        updateIconViewLocationIfNeed();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i9, int i10) {
        int dimensionPixelOffset;
        ensureToolbar();
        super.onMeasure(i9, i10);
        int mode = View.MeasureSpec.getMode(i10);
        n1 n1Var = this.mLastInsets;
        int dimensionPixelOffset2 = 0;
        int iD = n1Var != null ? n1Var.d() : 0;
        if ((mode == 0 || this.mForceApplySystemWindowInsetTop) && iD > 0) {
            this.mTopInsetApplied = iD;
            super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        if (this.mExtraMultilineHeightEnabled && this.mCollapsingTextHelper.getMaxLines() > 1) {
            updateTitleFromToolbarIfNeeded();
            updateTextBounds(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int expandedLineCount = this.mCollapsingTextHelper.getExpandedLineCount();
            if (expandedLineCount > 1) {
                this.mExtraMultilineHeight = (expandedLineCount - 1) * Math.round(this.mCollapsingTextHelper.getExpandedTextFullHeight());
                super.onMeasure(i9, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + this.mExtraMultilineHeight, 1073741824));
            }
        }
        ViewGroup viewGroup = this.mToolbar;
        if (viewGroup != null) {
            View view = this.mToolbarDirectChild;
            if (view == null || view == this) {
                setMinimumHeight(getHeightWithMargins(viewGroup));
            } else {
                setMinimumHeight(getHeightWithMargins(view));
            }
        }
        if (this.mIsInsideSideNavigationBar) {
            setExpandedTitleMarginStart(this.mToolbarNormalPaddingStart);
            setExpandedTitleMarginEnd(this.mToolbarNormalPaddingEnd);
            return;
        }
        if (COUIResponsiveUtils.isSmallScreen(getContext(), getMeasuredWidth())) {
            dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_start_compat);
            dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_end_compat);
        } else if (COUIResponsiveUtils.isMediumScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
            dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_start_medium);
            dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_end_medium);
        } else if (COUIResponsiveUtils.isLargeScreen(getContext(), getMeasuredWidth(), b3.d.f(getContext()))) {
            dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_start_expanded);
            dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_end_expanded);
        } else {
            dimensionPixelOffset = 0;
        }
        setExpandedTitleMarginStart(dimensionPixelOffset2);
        setExpandedTitleMarginEnd(dimensionPixelOffset);
    }

    @Override // android.view.View
    public void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        Drawable drawable = this.mContentScrim;
        if (drawable != null) {
            updateContentScrimBounds(drawable, i9, i10);
        }
    }

    public n1 onWindowInsetChanged(n1 n1Var) {
        WeakHashMap weakHashMap = t0.f1408a;
        n1 n1Var2 = e0.b(this) ? n1Var : null;
        if (!androidx.core.util.b.a(this.mLastInsets, n1Var2)) {
            this.mLastInsets = n1Var2;
            requestLayout();
        }
        return n1Var.f1401a.c();
    }

    public void performEditModeTransition(CharSequence charSequence, Runnable runnable) {
        ensureCouiToolbar();
        cancelEditModeTransition();
        com.coui.appcompat.toolbar.f fVar = new com.coui.appcompat.toolbar.f(new boolean[]{false}, runnable, 1);
        captureTitleExitOldPosition();
        prepareExitOverlayBeforeStructureSwitch();
        if (charSequence == null) {
            charSequence = getTitle();
        }
        COUIToolbar cOUIToolbar = this.mCouiToolbar;
        if (cOUIToolbar == null) {
            switchTitleContentWithAnimation(charSequence, fVar);
        } else {
            cOUIToolbar.editModeGroupTransition(fVar, this.mTitleExitOverlayPrepared ? new COUIToolbar.EditModeTitleExitStarter() { // from class: com.google.android.material.appbar.c
                @Override // com.coui.appcompat.toolbar.COUIToolbar.EditModeTitleExitStarter
                public final void startTitleExit(Runnable runnable2) {
                    this.f5286a.startParallelTitleExitForEditMode(runnable2);
                }
            } : null, new l0(13, this, charSequence));
        }
    }

    public void setCollapsedTitleGravity(int i9) {
        this.mCollapsingTextHelper.setCollapsedTextGravity(i9);
    }

    public void setCollapsedTitleTextAppearance(int i9) {
        this.mCollapsingTextHelper.setCollapsedTextAppearance(i9);
    }

    public void setCollapsedTitleTextColor(int i9) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i9));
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
            WeakHashMap weakHashMap = t0.f1408a;
            e0.k(this);
        }
    }

    public void setContentScrimColor(int i9) {
        setContentScrim(new ColorDrawable(i9));
    }

    public void setContentScrimResource(int i9) {
        setContentScrim(r.c.b(getContext(), i9));
    }

    @Deprecated
    public void setEditStyle(boolean z10) {
        setIsTitleCenterStyle(z10);
    }

    public void setExpandedTitleColor(int i9) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i9));
    }

    public void setExpandedTitleGravity(int i9) {
        this.mCollapsingTextHelper.setExpandedTextGravity(i9);
    }

    public void setExpandedTitleMargin(int i9, int i10, int i11, int i12) {
        this.mExpandedMarginStart = i9;
        this.mExpandedMarginTop = i10;
        this.mExpandedMarginEnd = i11;
        this.mExpandedMarginBottom = i12;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i9) {
        this.mExpandedMarginBottom = i9;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i9) {
        this.mExpandedMarginEnd = i9;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i9) {
        this.mExpandedMarginStart = i9;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i9) {
        this.mExpandedMarginTop = i9;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i9) {
        this.mCollapsingTextHelper.setExpandedTextAppearance(i9);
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

    public void setHyphenationFrequency(int i9) {
        this.mCollapsingTextHelper.setHyphenationFrequency(i9);
    }

    public void setIconView(int i9) {
        setIconView(i9 == 0 ? null : LayoutInflater.from(getContext()).inflate(i9, (ViewGroup) this, false));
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
                this.mCouiToolbar.getCOUITitleTextView().setAlpha(isExpanded() ? 0.0f : DEFAULT_FADE_MODE_START_FRACTION);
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

    public void setLineSpacingAdd(float f3) {
        this.mCollapsingTextHelper.setLineSpacingAdd(f3);
    }

    public void setLineSpacingMultiplier(float f3) {
        this.mCollapsingTextHelper.setLineSpacingMultiplier(f3);
    }

    public void setMaxLines(int i9) {
        this.mCollapsingTextHelper.setMaxLines(i9);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.mCollapsingTextHelper.setRtlTextDirectionHeuristicsEnabled(z10);
    }

    public void setScrimAlpha(int i9) {
        ViewGroup viewGroup;
        if (i9 != this.mScrimAlpha) {
            if (this.mContentScrim != null && (viewGroup = this.mToolbar) != null) {
                WeakHashMap weakHashMap = t0.f1408a;
                e0.k(viewGroup);
            }
            this.mScrimAlpha = i9;
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
    }

    public void setScrimAnimationDuration(long j2) {
        this.mScrimAnimationDuration = j2;
    }

    public void setScrimVisibleHeightTrigger(int i9) {
        if (this.mScrimVisibleHeightTrigger != i9) {
            this.mScrimVisibleHeightTrigger = i9;
            updateScrimVisibility();
        }
    }

    public void setScrimsShown(boolean z10) {
        WeakHashMap weakHashMap = t0.f1408a;
        setScrimsShown(z10, h0.c(this) && !isInEditMode());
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
                WeakHashMap weakHashMap = t0.f1408a;
                v.c.b(drawable3, f0.d(this));
                this.mStatusBarScrim.setVisible(getVisibility() == 0, false);
                this.mStatusBarScrim.setCallback(this);
                this.mStatusBarScrim.setAlpha(this.mScrimAlpha);
            }
            WeakHashMap weakHashMap2 = t0.f1408a;
            e0.k(this);
        }
    }

    public void setStatusBarScrimColor(int i9) {
        setStatusBarScrim(new ColorDrawable(i9));
    }

    public void setStatusBarScrimResource(int i9) {
        setStatusBarScrim(r.c.b(getContext(), i9));
    }

    public void setTitle(CharSequence charSequence) {
        this.mCollapsingTextHelper.setText(charSequence);
        updateContentDescriptionFromTitle();
        View view = this.mIconView;
        if (view != null) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this.mIconViewFirstLayoutListener);
        }
    }

    public void setTitleCollapseMode(int i9) {
        this.mTitleCollapseMode = i9;
        boolean zIsTitleCollapseFadeMode = isTitleCollapseFadeMode();
        this.mCollapsingTextHelper.setFadeModeEnabled(zIsTitleCollapseFadeMode);
        ViewParent parent = getParent();
        if (parent instanceof COUIAppBarLayout) {
            disableLiftOnScrollIfNeeded((COUIAppBarLayout) parent);
        }
        if (zIsTitleCollapseFadeMode && this.mContentScrim == null) {
            float dimension = getResources().getDimension(com.google.android.material.R$dimen.design_appbar_elevation);
            x5.a aVar = this.mElevationOverlayProvider;
            setContentScrimColor(aVar.b(dimension, aVar.d));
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

    public void setTitleTransform(float f3, float f10, float f11) {
        boolean z10;
        boolean z11 = true;
        if (this.mTitleExtraScale != f3) {
            this.mTitleExtraScale = f3;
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
    public void setVisibility(int i9) {
        super.setVisibility(i9);
        boolean z10 = i9 == 0;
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
        int measuredWidth;
        int i9;
        StaticLayout staticLayout = this.mTextLayout;
        if (staticLayout == null || this.mTextPaint == null) {
            return;
        }
        CharSequence text = staticLayout.getText();
        if (TextUtils.isEmpty(text) || (view = this.mIconView) == null || view.getVisibility() != 0) {
            return;
        }
        String string = text.toString();
        boolean z10 = string.contains(ELLIPSIS_TWO_DOTS) || string.contains(ELLIPSIS_NORMAL);
        Paint.FontMetricsInt fontMetricsInt = this.mTextPaint.getFontMetricsInt();
        float f3 = this.mCollapsingTextHelper.scale;
        boolean zCalculateIsRtl = calculateIsRtl(text);
        int i10 = (int) ((fontMetricsInt.descent - fontMetricsInt.ascent) * f3);
        int expansionFraction = (int) ((this.mCollapsingTextHelper.getExpansionFraction() * this.mTitleTranslateOffset) + ((getMeasuredHeight() - this.mCurrentBounds.top) - i10));
        int measuredWidth2 = (getMeasuredWidth() - this.mIconView.getMeasuredWidth()) - getExpandedTitleMarginEnd();
        if (!z10) {
            measuredWidth2 = Math.min((int) ((zCalculateIsRtl ? getMeasuredWidth() - this.mCurrentBounds.right : this.mCurrentBounds.left) + ((int) (this.mTextLayout.getLineWidth(0) * f3))), measuredWidth2);
        } else if (!isExpanded()) {
            measuredWidth2 = (int) (zCalculateIsRtl ? this.mCurrentBounds.width() + getExpandedTitleMarginStart() : this.mCurrentBounds.right);
        }
        int measuredWidth3 = this.mIconView.getMeasuredWidth();
        if (measuredWidth3 <= 0 || getMeasuredHeight() <= 0) {
            return;
        }
        int measuredHeight = ((getMeasuredHeight() - getPaddingBottom()) - expansionFraction) - i10;
        int i11 = i10 + measuredHeight;
        WeakHashMap weakHashMap = t0.f1408a;
        if (f0.d(this) == 1) {
            measuredWidth = (getMeasuredWidth() - getPaddingRight()) - measuredWidth2;
            i9 = measuredWidth - measuredWidth3;
        } else {
            int paddingLeft = getPaddingLeft() + measuredWidth2;
            measuredWidth = measuredWidth3 + paddingLeft;
            i9 = paddingLeft;
        }
        this.mIconView.layout(i9, measuredHeight, measuredWidth, i11);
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

    private void updateContentScrimBounds(Drawable drawable, View view, int i9, int i10) {
        if (isTitleCollapseFadeMode() && view != null && this.mCollapsingTitleEnabled) {
            i10 = view.getBottom();
        }
        drawable.setBounds(0, 0, i9, i10);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.mCollapsingTextHelper.setCollapsedTextColor(colorStateList);
        this.mCollapsedTextColor = colorStateList;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public COUICollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i9) {
        int i10 = DEF_STYLE_RES;
        super(m6.a.a(context, attributeSet, i9, i10), attributeSet, i9);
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
        this.mTitleExtraScale = DEFAULT_FADE_MODE_START_FRACTION;
        this.mTitleExtraAlpha = DEFAULT_FADE_MODE_START_FRACTION;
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
        this.mElevationOverlayProvider = new x5.a(context2);
        TypedArray typedArrayObtainStyledAttributes = ThemeEnforcement.obtainStyledAttributes(context2, attributeSet, com.google.android.material.R$styleable.CollapsingToolbarLayout, i9, i10, new int[0]);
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
            cOUICollapsingTextHelper.setExpandedTextColor(hg.c.p(context2, typedArrayObtainStyledAttributes, i17));
        }
        int i18 = com.google.android.material.R$styleable.CollapsingToolbarLayout_collapsedTitleTextColor;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            cOUICollapsingTextHelper.setCollapsedTextColor(hg.c.p(context2, typedArrayObtainStyledAttributes, i18));
        }
        this.mScrimVisibleHeightTrigger = typedArrayObtainStyledAttributes.getDimensionPixelSize(com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        int i19 = com.google.android.material.R$styleable.CollapsingToolbarLayout_maxLines;
        if (typedArrayObtainStyledAttributes.hasValue(i19)) {
            cOUICollapsingTextHelper.setMaxLines(typedArrayObtainStyledAttributes.getInt(i19, 1));
        }
        this.mScrimAnimationDuration = typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_scrimAnimationDuration, 600);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.R$styleable.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(com.google.android.material.R$styleable.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayObtainStyledAttributes.getInt(com.google.android.material.R$styleable.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.mToolbarId = typedArrayObtainStyledAttributes.getResourceId(com.google.android.material.R$styleable.CollapsingToolbarLayout_toolbarId, -1);
        this.mForceApplySystemWindowInsetTop = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.mExtraMultilineHeightEnabled = typedArrayObtainStyledAttributes.getBoolean(com.google.android.material.R$styleable.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayObtainStyledAttributes.recycle();
        initCoui(attributeSet);
        this.mCollapsedSubtitleMarginTopIfNotHidden = context2.getResources().getDimensionPixelOffset(R$dimen.coui_appbar_subtitle_collapsed_margin_top);
        this.mCollapsedTitleTextSizeWithSubtitle = context2.getResources().getDimension(R$dimen.coui_appbar_title_collapsed_with_subtitle_text_size);
        this.mToolbarNormalPaddingStart = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_start);
        this.mToolbarNormalPaddingEnd = getContext().getResources().getDimensionPixelOffset(R$dimen.coui_appbar_title_expanded_margin_end);
        this.mCollapsedTextColor = cOUICollapsingTextHelper.getCollapsedTextColor();
        setWillNotDraw(false);
        w wVar = new w() { // from class: com.google.android.material.appbar.COUICollapsingToolbarLayout.2
            @Override // androidx.core.view.w
            public n1 onApplyWindowInsets(View view, n1 n1Var) {
                return COUICollapsingToolbarLayout.this.onWindowInsetChanged(n1Var);
            }
        };
        WeakHashMap weakHashMap = t0.f1408a;
        k0.u(this, wVar);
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
            addIconView();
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

        public void setCollapseMode(int i9) {
            this.collapseMode = i9;
        }

        public void setParallaxMultiplier(float f3) {
            this.parallaxMult = f3;
        }

        public LayoutParams(int i9, int i10) {
            super(i9, i10);
            this.collapseMode = 0;
            this.parallaxMult = DEFAULT_PARALLAX_MULTIPLIER;
        }

        public LayoutParams(int i9, int i10, int i11) {
            super(i9, i10, i11);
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
