package com.coui.appcompat.toolbar;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import b4.u;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarMaterialEffectDelegate implements u3.l {
    private static final float CORNER_RADIUS_DIVISOR = 2.0f;
    private static final float CORNER_RADIUS_WEIGHT = 2.0f;
    private static final ViewOutlineProvider PILL_OUTLINE_PROVIDER = new ViewOutlineProvider() { // from class: com.coui.appcompat.toolbar.ToolbarMaterialEffectDelegate.1
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), view.getHeight() / 2.0f);
        }
    };
    private static final int SHADOW_CLIP_EXPAND = 60;
    private static final String TAG = "MaterialEffectDelegate";
    private View.OnAttachStateChangeListener mAttachStateListener;
    private boolean mBlurAllowed;
    private ViewCategory mCategory;
    private OplusMaterialCornerParams mCornerParams;
    private View.OnLayoutChangeListener mLayoutChangeListener;
    private boolean mLowAnim;
    private l5.a mMaskEffectDrawable;
    private k5.d mSpotLight;
    private boolean mSpotLightAllowed;
    private l5.c mStateEffectBackground;
    private boolean mStrokeAllowed;
    private u mTouchAnimator;
    private View mView;
    private final RectF mItemRect = new RectF();
    private boolean mEnabled = true;
    private boolean mBlurOn = true;
    private boolean mStrokeOn = true;
    private boolean mSpotLightOn = true;
    private boolean mPressAnimOn = true;
    private boolean mSpotLightHdrOn = false;

    public enum ViewCategory {
        MENU_ITEM(false),
        TOOLBAR_BUTTON(true);

        final boolean mUseOverlay;

        ViewCategory(boolean z10) {
            this.mUseOverlay = z10;
        }
    }

    private ToolbarMaterialEffectDelegate() {
    }

    private void applyBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(true);
        u3.e.c(this.mView, u3.c.f9573b);
    }

    private void applyOuterShadow() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        v5.f.k(view, view.getResources().getDimensionPixelSize(R$dimen.coui_shadow_elevation_action_item_view), Color.argb(this.mView.getResources().getInteger(R$integer.coui_shadow_color_alpha_action_item_view), 0, 0, 0), this.mView.getResources().getDimensionPixelSize(R$dimen.coui_shadow_light_y_action_item_view), this.mView.getResources().getDimensionPixelSize(R$dimen.coui_shadow_light_z_action_item_view), this.mView.getResources().getDimensionPixelSize(R$dimen.coui_shadow_light_r_action_item_view), this.mView.getResources().getDimensionPixelSize(R$dimen.coui_shadow_blur_r_action_item_view));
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
        this.mMaskEffectDrawable = new l5.a(this.mView.getContext(), 1);
        this.mItemRect.set(0.0f, 0.0f, width, height);
        l5.a aVar = this.mMaskEffectDrawable;
        aVar.f6965q = this.mItemRect;
        aVar.f6961m = fMin;
        aVar.f6962n = fMin;
        aVar.f6958i = false;
        aVar.f6963o = 0.0f;
        l5.e eVar = aVar.f7001a;
        eVar.getClass();
        eVar.f6989e |= 16;
        Drawable background = this.mView.getBackground();
        if (!(background instanceof ColorDrawable) || Color.alpha(((ColorDrawable) background).getColor()) == 0) {
            background = (z10 || !this.mEnabled) ? new ColorDrawable(0) : new ColorDrawable(x1.j.d(this.mView.getContext(), R$attr.couiColorBar));
        }
        l5.c cVar = new l5.c(new Drawable[]{background, this.mMaskEffectDrawable});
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
        u3.e.d(this.mView, u3.j.f9614c);
    }

    private void applyStructural() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setOutlineProvider(PILL_OUTLINE_PROVIDER);
        this.mView.setClipToOutline(true);
    }

    private void clearBlurEffect() {
        if (this.mView == null) {
            return;
        }
        applyStateEffectBackground(false);
        u3.e.c(this.mView, u3.c.f9572a);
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
        u3.e.d(view, u3.j.f9612a);
    }

    private static ToolbarMaterialEffectDelegate create(View view, ViewCategory viewCategory) {
        ToolbarMaterialEffectDelegate toolbarMaterialEffectDelegate = new ToolbarMaterialEffectDelegate();
        toolbarMaterialEffectDelegate.mCategory = viewCategory;
        toolbarMaterialEffectDelegate.init(view);
        return toolbarMaterialEffectDelegate;
    }

    private void ensureCornerParams(float f2) {
        if (this.mCornerParams == null) {
            this.mCornerParams = new OplusMaterialCornerParams(f2, 2.0f);
        }
    }

    private void expandClipToToolbar() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        for (ViewParent parent = view.getParent(); (parent instanceof ViewGroup) && !(parent instanceof CoordinatorLayout); parent = parent.getParent()) {
            v5.f.l((View) parent, 60, 60, 60, 60);
        }
    }

    public static ToolbarMaterialEffectDelegate forMenuItem(View view) {
        return create(view, ViewCategory.MENU_ITEM);
    }

    public static ToolbarMaterialEffectDelegate forToolbarButton(View view) {
        return create(view, ViewCategory.TOOLBAR_BUTTON);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleTouch(View view, MotionEvent motionEvent) {
        if (this.mEnabled) {
            k5.d dVar = this.mSpotLight;
            if (dVar != null) {
                dVar.b(motionEvent);
            }
            if (this.mTouchAnimator != null) {
                if (motionEvent.getAction() == 0 && view.getParent() != null) {
                    view.getParent().requestDisallowInterceptTouchEvent(true);
                }
                this.mTouchAnimator.m(motionEvent);
            }
        }
        return false;
    }

    private void init(View view) {
        this.mView = view;
        this.mLowAnim = u3.f.c();
        applyStructural();
        initPressAnimation();
        applyOuterShadow();
        reflectSetShadowClipping(this.mView, true);
        setupListeners();
    }

    private void initPressAnimation() {
        if (this.mView == null || this.mTouchAnimator != null) {
            return;
        }
        u uVar = new u(this.mView.getContext(), this.mView);
        this.mTouchAnimator = uVar;
        uVar.p(true);
        uVar.r(true);
        uVar.q(true);
    }

    private void initSpotLight() {
        if (this.mView == null || this.mSpotLight != null) {
            return;
        }
        k5.d dVar = new k5.d();
        this.mSpotLight = dVar;
        dVar.e(this.mView.getContext(), k5.b.f6546c);
        syncSpotLightBounds();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupListeners$0(View view, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17 = i11 - i7;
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
        u3.f.a(this);
        syncBlurAndBackground();
        if (wantSpotLightOn()) {
            initSpotLight();
            if (this.mSpotLight != null) {
                syncSpotLightBounds();
                if (this.mCategory.mUseOverlay) {
                    this.mView.getOverlay().add(this.mSpotLight);
                } else {
                    this.mSpotLight.setCallback(this.mView);
                }
            }
        }
        expandClipToToolbar();
    }

    private void onViewSizeChanged(int i7, int i10) {
        if (this.mEnabled) {
            u uVar = this.mTouchAnimator;
            if (uVar != null) {
                uVar.n(i7, i10);
            }
            k5.d dVar = this.mSpotLight;
            if (dVar != null) {
                dVar.setBounds(0, 0, i7, i10);
            }
            float fMin = Math.min(i7, i10) / 2.0f;
            if (wantBlurOn() || wantStrokeOn()) {
                ensureCornerParams(fMin);
                this.mCornerParams.setRadius(fMin);
                u3.e.b(this.mView, this.mCornerParams);
            }
            if (wantStrokeOn() && i7 > 0 && i10 > 0) {
                applyStroke();
            }
            if (this.mMaskEffectDrawable != null) {
                this.mItemRect.set(0.0f, 0.0f, i7, i10);
                l5.a aVar = this.mMaskEffectDrawable;
                aVar.f6965q = this.mItemRect;
                aVar.f6961m = fMin;
                aVar.f6962n = fMin;
            }
        }
    }

    private void reapplyAll() {
        View view;
        syncBlurAndBackground();
        if (wantStrokeOn()) {
            applyStroke();
        }
        if (wantSpotLightOn()) {
            initSpotLight();
            if (this.mSpotLight != null && (view = this.mView) != null && view.isAttachedToWindow()) {
                syncSpotLightBounds();
                if (this.mCategory.mUseOverlay) {
                    this.mView.getOverlay().add(this.mSpotLight);
                } else {
                    this.mSpotLight.setCallback(this.mView);
                }
            }
        }
        if (this.mPressAnimOn && this.mTouchAnimator == null) {
            initPressAnimation();
        }
        applyOuterShadow();
        reflectSetShadowClipping(this.mView, true);
        expandClipToToolbar();
    }

    private boolean reflectSetShadowClipping(View view, boolean z10) {
        try {
            Method declaredMethod = Class.forName("com.oplus.view.OplusView").getDeclaredMethod("setShadowClippingEnabled", View.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, view, Boolean.valueOf(z10));
            return (objInvoke instanceof Boolean) && ((Boolean) objInvoke).booleanValue();
        } catch (Exception unused) {
        }
    }

    private void removeAllEffects() {
        clearBlurEffect();
        clearStroke();
        clearSpotLight();
        this.mTouchAnimator = null;
        View view = this.mView;
        if (view != null) {
            v5.f.a(view);
        }
    }

    private void setupListeners() {
        View view = this.mView;
        if (view == null) {
            return;
        }
        view.setOnTouchListener(new View.OnTouchListener() { // from class: com.coui.appcompat.toolbar.j
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f4066a.handleTouch(view2, motionEvent);
            }
        });
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.coui.appcompat.toolbar.k
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view2, int i7, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
                this.f4067a.lambda$setupListeners$0(view2, i7, i10, i11, i12, i13, i14, i15, i16);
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
                boolean z10 = u3.f.f9588a;
                u3.f.f(ToolbarMaterialEffectDelegate.this);
                ToolbarMaterialEffectDelegate.this.clearSpotLight();
            }
        };
        this.mAttachStateListener = onAttachStateChangeListener;
        this.mView.addOnAttachStateChangeListener(onAttachStateChangeListener);
        if (this.mView.isAttachedToWindow()) {
            onAttachedSync();
        }
    }

    private void syncBlurAndBackground() {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        if (wantBlurOn()) {
            applyBlurEffect();
        } else {
            clearBlurEffect();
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

    private boolean wantBlurOn() {
        return this.mBlurOn && this.mBlurAllowed;
    }

    private boolean wantSpotLightOn() {
        return this.mSpotLightOn && this.mSpotLightAllowed;
    }

    private boolean wantStrokeOn() {
        return this.mStrokeOn && this.mStrokeAllowed;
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
            u3.f.f(this);
        }
        removeAllEffects();
        this.mView = null;
        this.mLayoutChangeListener = null;
        this.mAttachStateListener = null;
    }

    public void drawSpotLight(Canvas canvas) {
        k5.d dVar;
        if (this.mCategory.mUseOverlay || (dVar = this.mSpotLight) == null || !this.mEnabled || this.mView == null) {
            return;
        }
        dVar.draw(canvas);
    }

    public ViewCategory getCategory() {
        return this.mCategory;
    }

    public l5.a getMaskEffectDrawable() {
        return this.mMaskEffectDrawable;
    }

    public l5.c getStateEffectBackground() {
        return this.mStateEffectBackground;
    }

    @Override // u3.l
    public CharSequence onDump() {
        View view = this.mView;
        if (view != null) {
            return view.toString();
        }
        return null;
    }

    @Override // u3.l
    public void onMaterialStateChange(int i7, boolean z10) {
        if (!this.mEnabled || this.mView == null) {
            return;
        }
        if (i7 != 2) {
            if (i7 == 1) {
                boolean zWantStrokeOn = wantStrokeOn();
                this.mStrokeAllowed = z10;
                if (zWantStrokeOn != wantStrokeOn()) {
                    if (wantStrokeOn()) {
                        applyStroke();
                        return;
                    } else {
                        clearStroke();
                        return;
                    }
                }
                return;
            }
            return;
        }
        boolean zWantBlurOn = wantBlurOn();
        boolean zWantSpotLightOn = wantSpotLightOn();
        this.mBlurAllowed = z10;
        this.mSpotLightAllowed = z10;
        if (zWantBlurOn != wantBlurOn()) {
            if (wantBlurOn()) {
                applyBlurEffect();
            } else {
                clearBlurEffect();
            }
        }
        if (zWantSpotLightOn != wantSpotLightOn()) {
            if (wantSpotLightOn()) {
                initSpotLight();
            } else {
                clearSpotLight();
            }
        }
    }

    public void refreshRipple(Context context) {
        l5.c cVar = this.mStateEffectBackground;
        if (cVar != null) {
            cVar.a(context);
        }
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
                initSpotLight();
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
}
