package com.coui.appcompat.toolbar;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.effect.R$color;
import com.coui.appcompat.effect.R$dimen;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.COUIAppBarLayout;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialUtil;
import com.support.appcompat.R$attr;
import j1.p;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarMaterialEffectDelegate implements com.coui.appcompat.k {
    private static final float BLUR_WINDOW_CAPSULE_WEIGHT = 1.0f;
    private static final int BLUR_WINDOW_CORNER_TYPE = 2;
    private static final float BLUR_WINDOW_LINE_ALPHA = 1.0f;
    private static final float BLUR_WINDOW_LINE_ANGLE = 1.0f;
    private static final float BLUR_WINDOW_LINE_WIDTH_DP = 3.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_IN_DARK = 0.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_IN_LIGHT = 1.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_OUT_DARK = 0.5f;
    private static final float BLUR_WINDOW_SHADOW_FADE_OUT_LIGHT = 1.0f;
    private static final float BLUR_WINDOW_SHADOW_FADE_SCALE = 1.0f;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_DARK = -13421773;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE = 654311423;
    private static final int BLUR_WINDOW_VIEW_BG_COLOR_LIGHT = -986896;
    private static final float BLUR_WINDOW_WEIGHT = 2.0f;
    private static final float COLOR_ALPHA_MAX_F = 255.0f;
    private static final int COLOR_ARGB_OPAQUE = 255;
    private static final int COLOR_CHANNEL_MAX = 255;
    private static final int COLOR_CHANNEL_MIN = 0;
    private static final float CORNER_RADIUS_CAPSULE_WEIGHT = 1.0f;
    private static final float CORNER_RADIUS_DIVISOR = 2.0f;
    private static final float CORNER_RADIUS_WEIGHT = 2.0f;
    private static final String LOG_TAG_BLUR_WINDOW = "BlurWindow";
    private static final float MASK_MIN_PROGRESS_TOUCH_ENTER = 0.0f;
    private static final int MATERIAL_EFFECT_FOLLOW_SYSTEM = 0;
    private static final int MATERIAL_EFFECT_FORCE_DISABLE = -1;
    private static final int MATERIAL_EFFECT_FORCE_ENABLE = 1;
    public static final int NO_CUSTOM_NON_BLUR_FALLBACK_COLOR = 0;
    private static final int PANEL_FALLBACK_OVERLAY_COLOR_DARK = 872415231;
    private static final int PANEL_FALLBACK_OVERLAY_COLOR_LIGHT = 436207616;
    private static final int SHADOW_CLIP_EXPAND = 120;
    private static final String TAG = "MaterialEffectDelegate";
    private View.OnAttachStateChangeListener mAttachStateListener;
    private final RectF mBackgroundBounds;
    private final Path mBackgroundPath;
    private final SmoothRoundCornerHelper mBackgroundSmoothRoundCornerHelper;
    private boolean mBlurAllowed;
    private boolean mBlurOn;
    private o2.a mBlurWindowShadowEdge;
    private ViewCategory mCategory;
    private boolean mCausticShadowAllowed;
    private boolean mCausticShadowOn;
    private OplusMaterialCornerParams mCornerParams;
    private com.coui.appcompat.a mCustomBlurParams;
    private int mCustomNonBlurFallbackColor;
    private boolean mEnabled;
    private View.OnTouchListener mExternalTouchListener;
    private boolean mIsDrawableMaterialEffect;
    private final RectF mItemRect = new RectF();
    private View.OnLayoutChangeListener mLayoutChangeListener;
    private boolean mLowAnim;
    private s2.a mMaskEffectDrawable;
    private int mMaterialType;
    private boolean mPressAnimOn;
    private r2.d mSpotLight;
    private boolean mSpotLightAllowed;
    private boolean mSpotLightOn;
    private s2.c mStateEffectBackground;
    private boolean mStrokeAllowed;
    private boolean mStrokeOn;
    private p mTouchAnimator;
    private int mUseMaterialEffectAttr;
    private View mView;

    public static final class BlendModeColorDrawable extends Drawable {
        private final Paint mPaint;

        public BlendModeColorDrawable(int i9, BlendMode blendMode) {
            Paint paint = new Paint(1);
            this.mPaint = paint;
            paint.setColor(i9);
            paint.setBlendMode(blendMode);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            canvas.drawRect(getBounds(), this.mPaint);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i9) {
            this.mPaint.setAlpha(i9);
            invalidateSelf();
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(ColorFilter colorFilter) {
            this.mPaint.setColorFilter(colorFilter);
            invalidateSelf();
        }
    }

    public static class SmoothRoundCornerHelper {
        private OplusPathAdapter mPathAdapter;
        private final int mSmoothStyleType;

        public SmoothRoundCornerHelper(Path path) {
            this.mPathAdapter = null;
            int iT = o9.e.t();
            this.mSmoothStyleType = iT;
            if (iT == 1) {
                this.mPathAdapter = new OplusPathAdapter(path, iT);
            }
        }

        public OplusPathAdapter getPathAdapter() {
            return this.mPathAdapter;
        }

        public int getSmoothStyleType() {
            return this.mSmoothStyleType;
        }
    }

    public enum ViewCategory {
        MENU_ITEM(false),
        MENU_OVERFLOW_BUTTON(true),
        TOOLBAR_BUTTON(true);

        final boolean mUseOverlay;

        ViewCategory(boolean z10) {
            this.mUseOverlay = z10;
        }
    }

    private ToolbarMaterialEffectDelegate() {
        Path path = new Path();
        this.mBackgroundPath = path;
        this.mBackgroundBounds = new RectF();
        this.mBackgroundSmoothRoundCornerHelper = new SmoothRoundCornerHelper(path);
        this.mEnabled = true;
        this.mBlurOn = true;
        this.mStrokeOn = true;
        this.mSpotLightOn = true;
        this.mCausticShadowOn = true;
        this.mPressAnimOn = true;
        this.mCustomNonBlurFallbackColor = 0;
        this.mMaterialType = 0;
        this.mIsDrawableMaterialEffect = false;
        this.mUseMaterialEffectAttr = 0;
    }

    private void applyBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(true);
        com.coui.appcompat.a aVar = this.mCustomBlurParams;
        if (aVar != null) {
            com.coui.appcompat.e.g(this.mView, aVar);
        } else {
            com.coui.appcompat.e.h(this.mView, ToolbarMaterialEffectResolver.getBlurEffectType(this.mMaterialType));
        }
    }

    private void applyBlurWindowBackground() {
        View view = this.mView;
        if (view != null) {
            Context context = view.getContext();
            boolean zF = a8.e.F(context);
            if (this.mBlurWindowShadowEdge == null) {
                this.mBlurWindowShadowEdge = new o2.a();
            }
            com.coui.appcompat.h hVarC = com.coui.appcompat.e.c(context, ToolbarMaterialEffectResolver.getCircleStrokeEffectTypeInWindow(this.mMaterialType));
            if (isCapsule()) {
                hVarC = com.coui.appcompat.e.c(context, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectTypeInWindow(this.mMaterialType));
            }
            o2.a aVar = this.mBlurWindowShadowEdge;
            aVar.d(true);
            aVar.m(true);
            aVar.e(isCapsule() ? IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_0 : IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_1);
            aVar.n(isCapsule() ? IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0 : IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_1);
            aVar.i(hVarC.f3623b);
            aVar.k(hVarC.a(context));
            aVar.j();
            aVar.f(hVarC.d, hVarC.f3624e);
            aVar.g(hVarC.f3625f);
            aVar.h(zF);
            aVar.b();
            aVar.o(isCapsule() ? 1.0f : 2.0f);
            BlendMode blendMode = BlendMode.SRC_OVER;
            aVar.l(blendMode);
            int i9 = zF ? BLUR_WINDOW_VIEW_BG_COLOR_DARK : BLUR_WINDOW_VIEW_BG_COLOR_LIGHT;
            if (this.mMaterialType == 1) {
                i9 = BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE;
            }
            this.mView.setBackground(new LayerDrawable(new Drawable[]{new BlendModeColorDrawable(i9, blendMode), this.mBlurWindowShadowEdge}));
            int width = this.mView.getWidth();
            int height = this.mView.getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            this.mBlurWindowShadowEdge.a(height / 2.0f);
        }
    }

    private void applyCausticShadowEffect() {
        if (this.mView == null) {
            return;
        }
        boolean z10 = com.coui.appcompat.e.f3513a;
        if (!com.coui.appcompat.j.a(40, 12)) {
            clearCausticShadowEffectAndApplyOuterShadow();
            return;
        }
        e9.a.Y(this.mView, 6, 0, 0, 0);
        View view = this.mView;
        hg.c.R(view, view.getResources().getColor(R$color.coui_caustic_color_1));
        View view2 = this.mView;
        int dimensionPixelSize = view2.getResources().getDimensionPixelSize(R$dimen.coui_caustic_layout_l_level2);
        int dimensionPixelSize2 = this.mView.getResources().getDimensionPixelSize(R$dimen.coui_caustic_layout_t_level2);
        int dimensionPixelSize3 = this.mView.getResources().getDimensionPixelSize(R$dimen.coui_caustic_layout_r_level2);
        int dimensionPixelSize4 = this.mView.getResources().getDimensionPixelSize(R$dimen.coui_caustic_layout_b_level2);
        if (com.coui.appcompat.j.a(40, 12)) {
            OplusMaterialUtil.setOutlineCausticShadowLayout(view2, dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize4);
        }
        View view3 = this.mView;
        com.coui.appcompat.e.f(view3, view3.getResources().getDimensionPixelSize(R$dimen.coui_caustic_layout_sdf_level2));
    }

    private void applyPanelBackground() {
        if (this.mView == null) {
            return;
        }
        if (resolvedUseLayerDrawable()) {
            applyBlurWindowBackground();
        } else {
            this.mBlurWindowShadowEdge = null;
            applyStateEffectBackground(false);
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
    }

    private void applyShadowClipExpandAlongAncestorChain(ViewParent viewParent, ViewGroup viewGroup) {
        while (viewParent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) viewParent;
            applyShadowClipExpandForAncestor(viewGroup2);
            if (viewGroup2 == viewGroup) {
                return;
            } else {
                viewParent = viewGroup2.getParent();
            }
        }
    }

    private void applyShadowClipExpandForAncestor(ViewGroup viewGroup) {
        b3.d.i(viewGroup, 120, 120, 120, 120);
        if (viewGroup.getClipToPadding()) {
            viewGroup.setClipToPadding(false);
        }
    }

    private void applyStateEffectBackground(boolean z10) {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setDefaultFocusHighlightEnabled(false);
        int width = this.mView.getWidth();
        int height = this.mView.getHeight();
        float fMin = Math.min(width, height) / 2.0f;
        this.mMaskEffectDrawable = new s2.a(this.mView.getContext(), 1);
        this.mItemRect.set(0.0f, 0.0f, width, height);
        s2.a aVar = this.mMaskEffectDrawable;
        aVar.f12934w = this.mItemRect;
        aVar.f12930s = fMin;
        aVar.f12931t = fMin;
        aVar.f12926i = false;
        aVar.f12932u = 0.0f;
        s2.e eVar = aVar.f12967a;
        eVar.getClass();
        eVar.f12955e |= 16;
        Drawable background = this.mView.getBackground();
        if (!(background instanceof ColorDrawable) || Color.alpha(((ColorDrawable) background).getColor()) == 0) {
            background = (z10 || !this.mEnabled) ? new ColorDrawable(0) : new ColorDrawable(resolveNonBlurFallbackColor());
        }
        s2.c cVar = new s2.c(new Drawable[]{background, this.mMaskEffectDrawable});
        this.mStateEffectBackground = cVar;
        this.mView.setBackground(cVar);
    }

    private void applyStroke() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (isCapsule()) {
            com.coui.appcompat.e.i(this.mView, ToolbarMaterialEffectResolver.getCapsuleStrokeEffectType(this.mMaterialType));
        } else {
            com.coui.appcompat.e.i(this.mView, ToolbarMaterialEffectResolver.getCircleStrokeEffectType(this.mMaterialType));
        }
    }

    private void applyStructural() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate.1
            @Override // android.view.ViewOutlineProvider
            public void getOutline(View view2, Outline outline) {
                if (ToolbarMaterialEffectDelegate.this.isCapsule() && ToolbarMaterialEffectDelegate.this.isSmoothOn() && !ToolbarMaterialEffectDelegate.this.mBackgroundPath.isEmpty()) {
                    outline.setPath(ToolbarMaterialEffectDelegate.this.mBackgroundPath);
                } else {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), view2.getHeight() / 2.0f);
                }
            }
        });
        this.mView.setClipToOutline(true);
    }

    private void attachSpotLightToView() {
        if (!wantSpotLightOn() || this.mView == null) {
            return;
        }
        initSpotLight();
        if (this.mSpotLight == null) {
            return;
        }
        syncSpotLightBounds();
        if (this.mCategory.mUseOverlay) {
            this.mView.getOverlay().add(this.mSpotLight);
        } else {
            this.mSpotLight.setCallback(this.mView);
        }
    }

    private static int blendSrcOver(int i9, int i10) {
        float fAlpha = Color.alpha(i9) / 255.0f;
        float f3 = 1.0f - fAlpha;
        return Color.argb(255, clamp255(Math.round((Color.red(i10) * f3) + (Color.red(i9) * fAlpha))), clamp255(Math.round((Color.green(i10) * f3) + (Color.green(i9) * fAlpha))), clamp255(Math.round((Color.blue(i10) * f3) + (Color.blue(i9) * fAlpha))));
    }

    private static int clamp255(int i9) {
        if (i9 < 0) {
            return 0;
        }
        if (i9 > 255) {
            return 255;
        }
        return i9;
    }

    private void clearBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(false);
        com.coui.appcompat.e.h(this.mView, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
    }

    private void clearCausticShadowEffectAndApplyOuterShadow() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        e9.a.Y(view, 5, 0, 0, 0);
        View view2 = this.mView;
        boolean z10 = com.coui.appcompat.e.f3513a;
        hg.c.R(view2, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSpotLight() {
        View view;
        if (this.mSpotLight != null) {
            if (this.mCategory.mUseOverlay && (view = this.mView) != null) {
                view.getOverlay().remove(this.mSpotLight);
            }
            this.mSpotLight.setCallback(null);
            this.mSpotLight.a();
            this.mSpotLight = null;
        }
    }

    private void clearStroke() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        com.coui.appcompat.e.i(view, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_2);
    }

    private static ToolbarMaterialEffectDelegate create(View view, ViewCategory viewCategory) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = new ToolbarMaterialEffectDelegate();
        toolbarMaterialEffectDelegate.mCategory = viewCategory;
        toolbarMaterialEffectDelegate.init(view);
        return toolbarMaterialEffectDelegate;
    }

    private void ensureCornerParams(float f3) {
        if (this.mCornerParams == null) {
            this.mCornerParams = new OplusMaterialCornerParams(f3, isCapsule() ? 1.0f : 2.0f);
        }
    }

    private void expandClipToToolbar() {
        ViewGroup viewGroupFindToolbarShadowClipUpperBound;
        View view = this.mView;
        if (view == null || (viewGroupFindToolbarShadowClipUpperBound = findToolbarShadowClipUpperBound(view)) == null) {
            return;
        }
        applyShadowClipExpandAlongAncestorChain(this.mView.getParent(), viewGroupFindToolbarShadowClipUpperBound);
    }

    private ViewGroup findToolbarShadowClipUpperBound(View view) {
        ViewParent parent = view.getParent();
        COUIToolbar cOUIToolbar = null;
        ViewGroup viewGroup = null;
        while (parent instanceof ViewGroup) {
            ViewGroup viewGroup2 = (ViewGroup) parent;
            if (cOUIToolbar == null) {
                if (viewGroup2 instanceof COUIToolbar) {
                    cOUIToolbar = (COUIToolbar) viewGroup2;
                }
                parent = viewGroup2.getParent();
            } else {
                if ((viewGroup2 instanceof COUIAppBarLayout) || (viewGroup2 instanceof AppBarLayout)) {
                    return viewGroup2;
                }
                if (viewGroup2 instanceof CoordinatorLayout) {
                    return viewGroup != null ? viewGroup : cOUIToolbar;
                }
                viewGroup = viewGroup2;
                parent = viewGroup2.getParent();
            }
        }
        return cOUIToolbar;
    }

    public static ToolbarMaterialEffectDelegate forMenuItem(View view) {
        return create(view, ViewCategory.MENU_ITEM);
    }

    public static ToolbarMaterialEffectDelegate forMenuOverflowButton(View view) {
        return create(view, ViewCategory.MENU_OVERFLOW_BUTTON);
    }

    public static ToolbarMaterialEffectDelegate forToolbarButton(View view) {
        return create(view, ViewCategory.TOOLBAR_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleTouch(View view, MotionEvent motionEvent) {
        if (!this.mEnabled) {
            View.OnTouchListener onTouchListener = this.mExternalTouchListener;
            return onTouchListener != null && onTouchListener.onTouch(view, motionEvent);
        }
        r2.d dVar = this.mSpotLight;
        if (dVar != null) {
            dVar.b(motionEvent);
        }
        if (this.mTouchAnimator != null) {
            if (motionEvent.getAction() == 0 && view.getParent() != null) {
                view.getParent().requestDisallowInterceptTouchEvent(true);
            }
            this.mTouchAnimator.k(motionEvent);
        }
        View.OnTouchListener onTouchListener2 = this.mExternalTouchListener;
        if (onTouchListener2 != null) {
            return onTouchListener2.onTouch(view, motionEvent);
        }
        return false;
    }

    private void init(View view) {
        this.mView = view;
        view.setForceDarkAllowed(false);
        this.mLowAnim = com.coui.appcompat.g.e();
        applyStructural();
        initPressAnimation();
        clearCausticShadowEffectAndApplyOuterShadow();
        b3.d.j(this.mView);
        setupListeners();
    }

    private void initPressAnimation() {
        if (this.mView == null || this.mTouchAnimator != null) {
            return;
        }
        p pVar = new p(this.mView.getContext(), this.mView);
        this.mTouchAnimator = pVar;
        pVar.p(true);
        pVar.s(true);
        pVar.q(true);
    }

    private void initSpotLight() {
        if (this.mView == null || this.mSpotLight != null) {
            return;
        }
        r2.d dVar = new r2.d();
        this.mSpotLight = dVar;
        dVar.e(this.mView.getContext(), COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_SMALL_2);
        syncSpotLightBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isCapsule() {
        View view = this.mView;
        if (view == null) {
            return false;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        return width > 0 && height > 0 && width != height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isSmoothOn() {
        return this.mBackgroundSmoothRoundCornerHelper.getSmoothStyleType() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupListeners$0(View view, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17 = i11 - i9;
        int i18 = i12 - i10;
        if (i17 == i15 - i13 && i18 == i16 - i14) {
            return;
        }
        onViewSizeChanged(i17, i18);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAttachedSync() {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        com.coui.appcompat.g.a(this);
        syncBlurAndBackground();
        if (wantSpotLightOn()) {
            attachSpotLightToView();
        }
        expandClipToToolbar();
    }

    private void onViewSizeChanged(int i9, int i10) {
        o2.a aVar;
        if (this.mEnabled) {
            if (isCapsule()) {
                updateSmoothRoundPath();
            }
            p pVar = this.mTouchAnimator;
            if (pVar != null) {
                pVar.m(i9, i10);
            }
            r2.d dVar = this.mSpotLight;
            if (dVar != null) {
                dVar.setBounds(0, 0, i9, i10);
            }
            float fMin = Math.min(i9, i10) / 2.0f;
            syncMaterialCornerParamsFromViewBounds();
            if (wantStrokeOn() && i9 > 0 && i10 > 0) {
                applyStroke();
            }
            if (this.mMaskEffectDrawable != null) {
                this.mItemRect.set(0.0f, 0.0f, i9, i10);
                s2.a aVar2 = this.mMaskEffectDrawable;
                aVar2.f12934w = this.mItemRect;
                aVar2.f12930s = fMin;
                aVar2.f12931t = fMin;
            }
            if (!this.mIsDrawableMaterialEffect || !resolvedUseLayerDrawable() || (aVar = this.mBlurWindowShadowEdge) == null || i9 <= 0 || i10 <= 0) {
                return;
            }
            aVar.a(i10 / 2.0f);
        }
    }

    private void reapplyAll() {
        View view;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
        if (wantSpotLightOn() && (view = this.mView) != null && view.isAttachedToWindow()) {
            attachSpotLightToView();
        }
        if (this.mPressAnimOn && this.mTouchAnimator == null) {
            initPressAnimation();
        }
        b3.d.j(this.mView);
        expandClipToToolbar();
    }

    private void removeAllEffects() {
        clearBlurEffect();
        clearStroke();
        clearSpotLight();
        this.mTouchAnimator = null;
        View view = this.mView;
        if (view != null) {
            e9.a.f(view);
            View view2 = this.mView;
            boolean z10 = com.coui.appcompat.e.f3513a;
            hg.c.R(view2, 0);
        }
    }

    private int resolveNonBlurFallbackColor() {
        int i9 = this.mCustomNonBlurFallbackColor;
        if (i9 != 0) {
            return i9;
        }
        Context context = this.mView.getContext();
        if (!this.mIsDrawableMaterialEffect) {
            return ToolbarMaterialEffectResolver.getToolbarBackgroundColor(context, this.mMaterialType);
        }
        if (this.mUseMaterialEffectAttr == -1) {
            if (this.mMaterialType == 1) {
                return BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE;
            }
            return a8.e.F(context) ? a8.e.v(R$attr.couiColorFillSolid, context) : a8.e.v(R$attr.couiColorBar, context);
        }
        if (this.mMaterialType == 1) {
            return BLUR_WINDOW_VIEW_BG_COLOR_IMMERSIVE;
        }
        return blendSrcOver(a8.e.F(context) ? PANEL_FALLBACK_OVERLAY_COLOR_DARK : PANEL_FALLBACK_OVERLAY_COLOR_LIGHT, a8.e.v(R$attr.couiColorSurfaceWithCard, context));
    }

    private boolean resolvedUseLayerDrawable() {
        int i9 = this.mUseMaterialEffectAttr;
        if (i9 == -1) {
            return false;
        }
        if (i9 != 1) {
            return this.mBlurAllowed;
        }
        return true;
    }

    private void setupListeners() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.toolbar.k
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f4801a.handleTouch(view2, motionEvent);
            }
        });
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.toolbar.l
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                this.f4802a.lambda$setupListeners$0(view2, i9, i10, i11, i12, i13, i14, i15, i16);
            }
        };
        this.mLayoutChangeListener = onLayoutChangeListener;
        this.mView.addOnLayoutChangeListener(onLayoutChangeListener);
        View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate.2
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view2) {
                ToolbarMaterialEffectDelegate.this.onAttachedSync();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view2) {
                boolean z10 = com.coui.appcompat.g.f3601a;
                com.coui.appcompat.g.h(ToolbarMaterialEffectDelegate.this);
                ToolbarMaterialEffectDelegate.this.clearSpotLight();
            }
        };
        this.mAttachStateListener = onAttachStateChangeListener;
        this.mView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        if (this.mView.isAttachedToWindow()) {
            onAttachedSync();
        }
        int width = this.mView.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        onViewSizeChanged(width, height);
    }

    private void syncBlurAndBackground() {
        View view;
        if (!this.mEnabled || (view = this.mView) == null) {
            return;
        }
        if (this.mIsDrawableMaterialEffect) {
            com.coui.appcompat.e.h(view, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            com.coui.appcompat.e.i(this.mView, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT_BASE_2);
            applyPanelBackground();
        } else if (wantBlurOn()) {
            applyBlurEffect();
        } else {
            clearBlurEffect();
        }
    }

    private void syncMaterialCornerParamsFromViewBounds() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        float fMin = Math.min(width, height) / 2.0f;
        if (wantBlurOn() || wantStrokeOn()) {
            ensureCornerParams(fMin);
            this.mCornerParams.setRadius(fMin);
            this.mCornerParams.setWeight(isCapsule() ? 1.0f : 2.0f);
            com.coui.appcompat.e.e(this.mView, this.mCornerParams);
        }
    }

    private void syncSpotLightBounds() {
        View view;
        if (this.mSpotLight == null || (view = this.mView) == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.mSpotLight.setBounds(0, 0, width, height);
    }

    private void updateSmoothRoundPath() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        int width = view.getWidth();
        int height = this.mView.getHeight();
        float f3 = height;
        float f10 = f3 / 2.0f;
        this.mBackgroundBounds.set(0.0f, 0.0f, width, f3);
        this.mBackgroundPath.reset();
        if (width <= 0 || height <= 0) {
            return;
        }
        if (isCapsule() && isSmoothOn() && this.mBackgroundSmoothRoundCornerHelper.getPathAdapter() != null) {
            this.mBackgroundSmoothRoundCornerHelper.getPathAdapter().addSmoothRoundRect(this.mBackgroundBounds, f10, f10, Path.Direction.CCW);
        } else {
            this.mBackgroundPath.addRoundRect(this.mBackgroundBounds, f10, f10, Path.Direction.CCW);
        }
        this.mView.invalidateOutline();
    }

    private boolean wantBlurOn() {
        return !this.mIsDrawableMaterialEffect && this.mBlurOn && this.mBlurAllowed;
    }

    private boolean wantCausticShadowOn() {
        return this.mCausticShadowOn && this.mCausticShadowAllowed;
    }

    private boolean wantSpotLightOn() {
        return this.mSpotLightOn && this.mSpotLightAllowed;
    }

    private boolean wantStrokeOn() {
        return !this.mIsDrawableMaterialEffect && this.mStrokeOn && this.mStrokeAllowed;
    }

    public void detach() {
        View view = this.mView;
        if (view != null) {
            view.setOnTouchListener(null);
            View.OnLayoutChangeListener onLayoutChangeListener = this.mLayoutChangeListener;
            if (onLayoutChangeListener != null) {
                this.mView.removeOnLayoutChangeListener(onLayoutChangeListener);
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener = this.mAttachStateListener;
            if (onAttachStateChangeListener != null) {
                this.mView.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            }
            com.coui.appcompat.g.h(this);
        }
        removeAllEffects();
        this.mView = null;
        this.mLayoutChangeListener = null;
        this.mAttachStateListener = null;
        this.mExternalTouchListener = null;
    }

    public void drawSpotLight(Canvas canvas) {
        r2.d dVar;
        if (this.mCategory.mUseOverlay || (dVar = this.mSpotLight) == null || !this.mEnabled || this.mView == null) {
            return;
        }
        dVar.draw(canvas);
    }

    public ViewCategory getCategory() {
        return this.mCategory;
    }

    public s2.a getMaskEffectDrawable() {
        return this.mMaskEffectDrawable;
    }

    public s2.c getStateEffectBackground() {
        return this.mStateEffectBackground;
    }

    @Override // com.coui.appcompat.k
    public CharSequence onDump() {
        View view = this.mView;
        if (view != null) {
            return view.toString();
        }
        return null;
    }

    @Override // com.coui.appcompat.k
    public void onMaterialStateChange(int i9, boolean z10) {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        if (i9 == 2) {
            boolean zWantBlurOn = wantBlurOn();
            boolean z11 = this.mIsDrawableMaterialEffect && resolvedUseLayerDrawable();
            this.mBlurAllowed = z10;
            if (this.mIsDrawableMaterialEffect) {
                if (z11 != resolvedUseLayerDrawable()) {
                    applyPanelBackground();
                }
            } else if (zWantBlurOn != wantBlurOn()) {
                if (wantBlurOn()) {
                    applyBlurEffect();
                } else {
                    clearBlurEffect();
                }
            }
            syncMaterialCornerParamsFromViewBounds();
            return;
        }
        if (i9 == 1) {
            boolean zWantStrokeOn = wantStrokeOn();
            this.mStrokeAllowed = z10;
            if (zWantStrokeOn != wantStrokeOn()) {
                if (wantStrokeOn()) {
                    applyStroke();
                } else {
                    clearStroke();
                }
            }
            syncMaterialCornerParamsFromViewBounds();
            return;
        }
        if (i9 == 4) {
            boolean zWantSpotLightOn = wantSpotLightOn();
            this.mSpotLightAllowed = z10;
            if (zWantSpotLightOn != wantSpotLightOn()) {
                if (wantSpotLightOn()) {
                    attachSpotLightToView();
                    return;
                } else {
                    clearSpotLight();
                    return;
                }
            }
            return;
        }
        if (i9 == 8) {
            boolean zWantCausticShadowOn = wantCausticShadowOn();
            this.mCausticShadowAllowed = z10;
            if (zWantCausticShadowOn != wantCausticShadowOn()) {
                if (wantCausticShadowOn()) {
                    applyCausticShadowEffect();
                } else {
                    clearCausticShadowEffectAndApplyOuterShadow();
                }
            }
        }
    }

    public void refreshRipple(Context context) {
        s2.c cVar = this.mStateEffectBackground;
        if (cVar != null) {
            cVar.a(context);
        }
        syncBlurAndBackground();
    }

    public void setBlurOn(boolean z10) {
        if (this.mBlurOn == z10) {
            return;
        }
        boolean zWantBlurOn = wantBlurOn();
        this.mBlurOn = z10;
        if (zWantBlurOn != wantBlurOn()) {
            if (wantBlurOn()) {
                applyBlurEffect();
            } else {
                clearBlurEffect();
            }
        }
    }

    public void setCausticShadowOn(boolean z10) {
        if (this.mCausticShadowOn == z10) {
            return;
        }
        boolean zWantCausticShadowOn = wantCausticShadowOn();
        this.mCausticShadowOn = z10;
        if (zWantCausticShadowOn != wantCausticShadowOn()) {
            if (wantCausticShadowOn()) {
                applyCausticShadowEffect();
            } else {
                clearCausticShadowEffectAndApplyOuterShadow();
            }
        }
    }

    public void setCustomBlurParams(com.coui.appcompat.a aVar) {
        this.mCustomBlurParams = aVar;
        if (wantBlurOn()) {
            applyBlurEffect();
        }
    }

    public void setCustomNonBlurFallbackColor(int i9) {
        if (this.mCustomNonBlurFallbackColor == i9) {
            return;
        }
        this.mCustomNonBlurFallbackColor = i9;
        syncBlurAndBackground();
    }

    public void setEnabled(boolean z10) {
        if (this.mEnabled == z10) {
            return;
        }
        this.mEnabled = z10;
        if (z10) {
            reapplyAll();
        } else {
            removeAllEffects();
        }
    }

    public void setIsDrawableMaterialEffect(boolean z10) {
        if (this.mIsDrawableMaterialEffect == z10) {
            return;
        }
        this.mIsDrawableMaterialEffect = z10;
        if (this.mView == null) {
            return;
        }
        if (z10) {
            syncBlurAndBackground();
            return;
        }
        this.mBlurWindowShadowEdge = null;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
        if (wantCausticShadowOn()) {
            applyCausticShadowEffect();
        } else {
            clearCausticShadowEffectAndApplyOuterShadow();
        }
    }

    public void setItemOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mExternalTouchListener = onTouchListener;
    }

    public void setMaterialEffectType(int i9) {
        if (this.mMaterialType == i9) {
            return;
        }
        this.mMaterialType = i9;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
    }

    public void setPressAnimationOn(boolean z10) {
        if (this.mPressAnimOn == z10) {
            return;
        }
        this.mPressAnimOn = z10;
        if (!z10) {
            this.mTouchAnimator = null;
        } else if (this.mTouchAnimator == null) {
            initPressAnimation();
        }
    }

    public void setSpotLightOn(boolean z10) {
        if (this.mSpotLightOn == z10) {
            return;
        }
        boolean zWantSpotLightOn = wantSpotLightOn();
        this.mSpotLightOn = z10;
        if (zWantSpotLightOn != wantSpotLightOn()) {
            if (wantSpotLightOn()) {
                attachSpotLightToView();
            } else {
                clearSpotLight();
            }
        }
    }

    public void setStrokeOn(boolean z10) {
        if (this.mStrokeOn == z10) {
            return;
        }
        boolean zWantStrokeOn = wantStrokeOn();
        this.mStrokeOn = z10;
        if (zWantStrokeOn != wantStrokeOn()) {
            if (wantStrokeOn()) {
                applyStroke();
            } else {
                clearStroke();
            }
        }
    }

    public void setUseMaterialEffectAttr(int i9) {
        if (this.mUseMaterialEffectAttr == i9) {
            return;
        }
        this.mUseMaterialEffectAttr = i9;
        if (this.mView == null || !this.mIsDrawableMaterialEffect) {
            return;
        }
        applyPanelBackground();
    }
}
