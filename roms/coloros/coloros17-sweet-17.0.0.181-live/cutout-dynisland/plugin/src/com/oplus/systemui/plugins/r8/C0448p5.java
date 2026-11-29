package com.oplus.systemui.plugins.r8;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.provider.Settings;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.Interpolator;
import android.widget.Switch;
import androidx.appcompat.widget.SwitchCompat;
import com.oplus.systemui.plugins.R;
import com.oplus.view.OplusView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.p5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0448p5 extends SwitchCompat implements InterfaceC0571th {
    public int A0;
    public final int B0;
    public final boolean C0;
    public Paint D0;
    public final int E0;
    public final int F0;
    public final int G0;
    public int H0;
    public int I0;
    public final int J0;
    public final int K0;
    public int L0;
    public int M0;
    public int N0;
    public int O0;
    public int P0;
    public boolean Q0;
    public boolean R0;
    public ExecutorService S0;
    public final C0336l5 T0;
    public final RectF U;
    public final Km U0;
    public boolean V;
    public final Km V0;
    public boolean W;
    public final C0308k5 W0;
    public float X0;
    public float Y0;
    public boolean Z0;
    public boolean a0;
    public final int a1;
    public boolean b0;
    public com.coui.appcompat.animation.a b1;
    public final String c0;
    public boolean c1;
    public final String d0;
    public boolean d1;
    public final String e0;
    public boolean e1;
    public final AccessibilityManager f0;
    public boolean f1;
    public final AnimatorSet g0;
    public Bitmap g1;
    public final AnimatorSet h0;
    public final AnimatorSet i0;
    public final C0086c5 j0;
    public final B4 k0;
    public float l0;
    public float m0;
    public float n0;
    public Drawable o0;
    public final Drawable p0;
    public Drawable q0;
    public Drawable r0;
    public Drawable s0;
    public Drawable t0;
    public final RectF u0;
    public final RectF v0;
    public int w0;
    public final int x0;
    public float y0;
    public float z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v25 */
    public C0448p5(ContextThemeWrapper contextThemeWrapper) {
        ?? r3;
        super(contextThemeWrapper, null, R.attr.couiSwitchStyle);
        int i = 4;
        RectF rectF = new RectF();
        this.U = rectF;
        new Path();
        this.a0 = false;
        this.b0 = false;
        this.u0 = new RectF();
        this.v0 = new RectF();
        this.y0 = 1.0f;
        this.z0 = 1.0f;
        this.Q0 = false;
        this.Z0 = false;
        this.c1 = false;
        this.d1 = false;
        this.e1 = false;
        this.f1 = false;
        setSoundEffectsEnabled(false);
        setForceDarkAllowed(false);
        this.f0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(null, AbstractC0183fj.a, R.attr.couiSwitchStyle, 0);
        this.o0 = typedArrayObtainStyledAttributes.getDrawable(8);
        this.B0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        this.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, 0);
        this.E0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(13, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
        this.F0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        typedArrayObtainStyledAttributes.getColor(5, 0);
        this.H0 = typedArrayObtainStyledAttributes.getColor(10, 0);
        typedArrayObtainStyledAttributes.getColor(6, 0);
        this.I0 = typedArrayObtainStyledAttributes.getColor(14, 0);
        typedArrayObtainStyledAttributes.getColor(4, 0);
        this.J0 = typedArrayObtainStyledAttributes.getColor(12, 0);
        this.K0 = typedArrayObtainStyledAttributes.getColor(9, 0);
        this.O0 = typedArrayObtainStyledAttributes.getColor(2, fr.s(contextThemeWrapper, R.attr.couiColorPrimary) & 1308622847);
        boolean z = getContext().getResources().getBoolean(R.bool.coui_switch_theme_enable);
        this.C0 = z;
        if (z) {
            this.p0 = typedArrayObtainStyledAttributes.getDrawable(17);
            this.q0 = typedArrayObtainStyledAttributes.getDrawable(16);
            this.r0 = typedArrayObtainStyledAttributes.getDrawable(18);
            this.s0 = typedArrayObtainStyledAttributes.getDrawable(15);
            this.t0 = typedArrayObtainStyledAttributes.getDrawable(19);
            setSwitchMinWidth(getResources().getDimensionPixelSize(R.dimen.theme_style_bar_width));
        }
        setUseMaterialEffect(typedArrayObtainStyledAttributes.getInt(20, -1));
        typedArrayObtainStyledAttributes.recycle();
        this.a1 = ViewConfiguration.get(contextThemeWrapper).getScaledTouchSlop();
        this.D0 = new Paint(1);
        this.D0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        new Paint(1);
        this.G0 = contextThemeWrapper.getResources().getDimensionPixelSize(R.dimen.coui_switch_padding);
        this.c0 = getResources().getString(R.string.switch_on);
        this.d0 = getResources().getString(R.string.switch_off);
        this.e0 = getResources().getString(R.string.switch_loading);
        this.x0 = Math.max((getSwitchMinWidth() - (this.F0 * 2)) - this.E0, 0);
        this.L0 = fr.s(contextThemeWrapper, R.attr.couiColorPrimary);
        this.M0 = fr.s(contextThemeWrapper, R.attr.couiColorControls);
        this.N0 = isChecked() ? this.L0 : this.M0;
        this.P0 = fr.s(contextThemeWrapper, R.attr.couiColorPressBackground);
        setTrackTintMode(PorterDuff.Mode.SRC);
        Interpolator interpolatorB = AbstractC0127di.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.g0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleScale", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(interpolatorB);
        objectAnimatorOfFloat.setDuration(433L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "loadingScale", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(interpolatorB);
        objectAnimatorOfFloat2.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "loadingAlpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(interpolatorB);
        objectAnimatorOfFloat3.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setDuration(800L);
        objectAnimatorOfFloat4.setInterpolator(new C0475q4());
        this.g0.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
        Interpolator interpolatorB2 = AbstractC0127di.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.h0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setInterpolator(interpolatorB2);
        objectAnimatorOfFloat5.setDuration(100L);
        this.h0.play(objectAnimatorOfFloat5);
        this.i0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setDuration(800L);
        objectAnimatorOfFloat6.setInterpolator(new C0475q4());
        this.i0.play(objectAnimatorOfFloat6);
        l();
        B4 b4 = new B4("circleTranslation", i);
        this.k0 = b4;
        this.j0 = new C0086c5(this, b4);
        C0253i5 c0253i5 = new C0253i5();
        P3 p3 = C0476q5.b;
        C0476q5 c0476q5 = AbstractC0503r5.a;
        Intrinsics.checkNotNullParameter(p3, "<this>");
        C0493qm c0493qm = AbstractC0503r5.a.a;
        c0253i5.b(c0493qm.b);
        c0253i5.a(c0493qm.a);
        this.j0.h(0.1f);
        this.j0.z = c0253i5;
        Drawable background = getBackground();
        C0336l5 c0336l5 = new C0336l5(getContext());
        this.T0 = c0336l5;
        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.bar_radius);
        float dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(R.dimen.bar_radius);
        c0336l5.f = rectF;
        c0336l5.g = dimensionPixelOffset;
        c0336l5.h = dimensionPixelOffset2;
        if (background == null) {
            r3 = 0;
            background = new ColorDrawable(0);
        } else {
            r3 = 0;
        }
        C0336l5 c0336l6 = this.T0;
        Drawable[] drawableArr = new Drawable[2];
        drawableArr[r3] = background;
        drawableArr[1] = c0336l6;
        setDefaultFocusHighlightEnabled(r3);
        C0308k5 c0308k5 = new C0308k5(drawableArr);
        c0308k5.b = true;
        this.W0 = c0308k5;
        super.setBackground(c0308k5);
        Km km = new Km(null, this, "hover", fr.s(getContext(), R.attr.couiColorHover));
        this.U0 = km;
        km.b();
        km.g.z.b(0.3f);
        Km km2 = this.U0;
        km2.b();
        km2.g.z.a(0.0f);
        Km km3 = new Km(null, this, "press", fr.s(getContext(), R.attr.couiColorPress));
        this.V0 = km3;
        km3.b();
        km3.g.z.b(0.3f);
        Km km4 = this.V0;
        km4.b();
        km4.g.z.a(0.0f);
        if (Hc.o() != 1 || this.C0) {
            return;
        }
        setOutlineProvider(new C0364m5(this));
        setClipToOutline(true);
        if (!AbstractC0423o8.f(34, 2)) {
            setOutlineSpotShadowColor(0);
            setElevation(0 * 1.0f);
            return;
        }
        if (AbstractC0423o8.f(34, 2)) {
            setOutlineAmbientShadowColor(0);
            setOutlineSpotShadowColor(0);
            setElevation(0.0f);
            float f = 0;
            try {
                new OplusView(this).setOverrideLightSourceGeometry(-1.0f, f, f, f, -1);
            } catch (Exception e) {
                AbstractC0586u4.a("ShadowUtils", "setOverrideLightSourceGeometry error:" + e.getMessage());
            }
        }
    }

    private int getBarColor() {
        return this.N0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBarColor(int i) {
        this.N0 = i;
        invalidate();
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0571th
    public final void b(int i) {
        if (i == 4) {
            boolean z = com.coui.appcompat.a.a;
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.I0;
    }

    public final boolean h() {
        if (!isEnabled() || this.b0 || this.C0) {
            return false;
        }
        C0086c5 c0086c5 = this.j0;
        return c0086c5 == null || !c0086c5.i;
    }

    public final boolean i(MotionEvent motionEvent) {
        this.V0.a(0.0f, true);
        if (!this.f1) {
            this.d1 = false;
            return false;
        }
        this.e1 = true;
        this.c1 = true;
        k(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(false);
        this.d1 = false;
        this.f1 = false;
        return true;
    }

    public final boolean j() {
        if (!this.b0 || !isEnabled()) {
            o(!isChecked(), true);
            return true;
        }
        if (!this.a0) {
            AccessibilityManager accessibilityManager = this.f0;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                announceForAccessibility(this.e0);
            }
            this.a0 = true;
            if (this.C0) {
                this.i0.start();
            } else {
                this.g0.start();
            }
            invalidate();
        }
        return false;
    }

    public final boolean k(MotionEvent motionEvent) {
        if (this.b1 == null) {
            return false;
        }
        float x = motionEvent.getX();
        float width = getWidth();
        float fMax = Math.max(0.0f, Math.min(this.x0, width > 0.0f ? (x / width) * this.x0 : 0.0f));
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        motionEventObtainNoHistory.setLocation(fMax, 0.0f);
        try {
            this.b1.d(motionEventObtainNoHistory);
            return true;
        } finally {
            motionEventObtainNoHistory.recycle();
        }
    }

    public final void l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C0225h5(0.0f, 0.0f));
        int i = this.x0;
        arrayList.add(new C0225h5(i, 0.0f));
        Wg wg = new Wg(6, this);
        P3 p3 = C0476q5.b;
        C0476q5 c0476q5 = AbstractC0503r5.a;
        Intrinsics.checkNotNullParameter(p3, "<this>");
        C0476q5 c0476q6 = AbstractC0503r5.a;
        com.coui.appcompat.animation.a aVar = new com.coui.appcompat.animation.a(wg, arrayList);
        this.b1 = aVar;
        if (i > 0) {
            float f = this.w0;
            aVar.p = f;
            aVar.q = 0.0f;
            aVar.r = f;
            aVar.s = 0.0f;
        }
    }

    public final boolean m() {
        return getLayoutDirection() == 1;
    }

    public final void n() {
        Drawable drawableB = S7.b(getContext(), R.drawable.switch_custom_track_on);
        Drawable drawableB2 = S7.b(getContext(), R.drawable.switch_custom_track_off);
        Drawable drawableB3 = S7.b(getContext(), R.drawable.switch_custom_track_on_disable);
        Drawable drawableB4 = S7.b(getContext(), R.drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z = com.coui.appcompat.a.d() && !com.coui.appcompat.a.c();
        if (this.L0 != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawableB.mutate();
            gradientDrawable.setColor(this.L0);
            if (z) {
                gradientDrawable.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, android.R.attr.state_enabled}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{android.R.attr.state_checked, android.R.attr.state_enabled}, drawableB);
        }
        if (this.M0 != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawableB2.mutate();
            gradientDrawable2.setColor(this.M0);
            if (z) {
                gradientDrawable2.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_enabled}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, android.R.attr.state_enabled}, drawableB2);
        }
        if (this.O0 != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawableB3.mutate();
            gradientDrawable3.setColor(this.O0);
            if (z) {
                gradientDrawable3.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, android.R.attr.state_checked}, drawableB3);
        }
        if (this.P0 != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawableB4.mutate();
            gradientDrawable4.setColor(this.P0);
            if (z) {
                gradientDrawable4.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawableB4);
        }
        setTrackDrawable(stateListDrawable);
        setTrackTintMode(PorterDuff.Mode.SRC);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x016c  */
    /* JADX WARN: Code duplicated, block: B:25:0x004a  */
    public final void o(boolean z, boolean z2) {
        boolean zIsShutdown;
        int i;
        if (z == isChecked()) {
            return;
        }
        com.coui.appcompat.animation.a aVar = this.b1;
        if (aVar != null) {
            aVar.j.m();
            aVar.k.m();
        }
        super.setChecked(z);
        if (!this.C0) {
            z = isChecked();
            if (!this.R0 || !z2 || getHeight() <= 0 || getWidth() <= 0) {
                C0086c5 c0086c5 = this.j0;
                if (c0086c5 != null && c0086c5.i) {
                    c0086c5.m();
                }
                if (m()) {
                    setCircleTranslation(z ? 0 : this.x0);
                } else {
                    setCircleTranslation(z ? this.x0 : 0);
                }
                setInnerCircleAlpha(z ? 0.0f : 1.0f);
                setBarColor(z ? this.L0 : this.M0);
                setCircleScaleX(1.0f);
            } else if (this.j0 == null || this.k0 == null) {
                if (m()) {
                    setCircleTranslation(z ? 0 : this.x0);
                } else {
                    setCircleTranslation(z ? this.x0 : 0);
                }
                setInnerCircleAlpha(z ? 0.0f : 1.0f);
                setBarColor(z ? this.L0 : this.M0);
                setCircleScaleX(1.0f);
            } else {
                int i2 = this.w0;
                if (m()) {
                    if (z) {
                        i = 0;
                    } else {
                        i = this.x0;
                    }
                } else if (z) {
                    i = this.x0;
                } else {
                    i = 0;
                }
                C0086c5 c0086c6 = this.j0;
                if (c0086c6.i) {
                    c0086c6.k(i);
                } else {
                    c0086c6.j(i2);
                    C0253i5 c0253i5 = this.j0.z;
                    if (c0253i5 != null) {
                        P3 p3 = C0476q5.b;
                        C0476q5 c0476q5 = AbstractC0503r5.a;
                        Intrinsics.checkNotNullParameter(p3, "<this>");
                        C0493qm c0493qm = AbstractC0503r5.a.a;
                        c0253i5.b(c0493qm.b);
                        c0253i5.a(c0493qm.a);
                        c0253i5.i = i;
                    }
                    this.j0.p();
                }
            }
        }
        if (this.V && this.R0) {
            Context context = getContext();
            int i3 = z ? R.raw.coui_switch_sound_on : R.raw.coui_switch_sound_off;
            if (L3.d.b != null && Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0) {
                L3 l3 = L3.d;
                int i4 = l3.a.get(i3);
                if (L3.c) {
                    Log.d("COUIAsyncSoundUtil", "soundId = " + i4);
                }
                if (i4 != 0) {
                    l3.b.play(i4, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
            this.V = false;
        }
        if (this.W) {
            ExecutorService executorService = this.S0;
            if (executorService == null) {
                this.S0 = Executors.newSingleThreadExecutor();
            } else {
                if (executorService instanceof ThreadPoolExecutor) {
                    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
                    zIsShutdown = threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated();
                } else {
                    zIsShutdown = executorService.isShutdown();
                }
                if (zIsShutdown) {
                    this.S0 = Executors.newSingleThreadExecutor();
                }
            }
            try {
                this.S0.execute(new RunnableC0392n5(this, 0));
            } catch (RejectedExecutionException unused) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                this.S0 = executorServiceNewSingleThreadExecutor;
                try {
                    executorServiceNewSingleThreadExecutor.execute(new RunnableC0392n5(this, 1));
                } catch (RejectedExecutionException e) {
                    Log.e("COUISwitch", "Failed to execute haptic feedback due to executor shutdown.", e);
                }
            }
            setTactileFeedbackEnabled(false);
        }
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.coui.appcompat.a.a(this);
        this.R0 = true;
        Context context = getContext();
        int[] iArr = {R.raw.coui_switch_sound_on, R.raw.coui_switch_sound_off};
        boolean z = L3.c;
        if (z) {
            Log.d("COUIAsyncSoundUtil", "register, sound file num: 2");
        }
        if (L3.d == null) {
            if (z) {
                Log.d("COUIAsyncSoundUtil", "init util");
            }
            L3.d = new L3();
        }
        WeakReference weakReference = new WeakReference(context);
        if (C0667x1.f == null) {
            C0667x1.f = new C0667x1(5);
        }
        C0667x1 c0667x1 = C0667x1.f;
        com.oplus.systemui.livealert.classic.source.d dVar = new com.oplus.systemui.livealert.classic.source.d(9, weakReference, iArr);
        c0667x1.getClass();
        if (Looper.myLooper() != null && Looper.myLooper() != Looper.getMainLooper()) {
            throw new RuntimeException("Current thread is not origin thread!");
        }
        if (((Handler) c0667x1.d) == null) {
            HandlerThread handlerThread = (HandlerThread) c0667x1.c;
            if (handlerThread.getLooper() != null) {
                c0667x1.d = new Handler(handlerThread.getLooper());
            }
        }
        ((Handler) c0667x1.d).post(dVar);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean zIsShutdown = false;
        this.R0 = false;
        ExecutorService executorService = this.S0;
        if (executorService != null) {
            if (executorService instanceof ThreadPoolExecutor) {
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
                if (threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated()) {
                    zIsShutdown = true;
                }
            } else {
                zIsShutdown = executorService.isShutdown();
            }
            if (!zIsShutdown) {
                this.S0.shutdown();
                this.S0 = null;
            }
        }
        Bitmap bitmap = this.g1;
        if (bitmap != null) {
            bitmap.recycle();
            this.g1 = null;
        }
        com.coui.appcompat.a.e(this);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        if (this.C0) {
            canvas.save();
            if (this.a0) {
                drawable = isChecked() ? this.q0 : this.r0;
            } else {
                drawable = isChecked() ? this.s0 : this.t0;
            }
            drawable.setAlpha((int) ((isEnabled() ? 1.0f : 0.5f) * 255.0f));
            int i = this.G0;
            int switchMinWidth = getSwitchMinWidth();
            int i2 = this.G0;
            drawable.setBounds(i, i, switchMinWidth + i2, this.B0 + i2);
            if (this.a0) {
                drawable2 = isChecked() ? this.q0 : this.r0;
            } else {
                drawable2 = isChecked() ? this.s0 : this.t0;
            }
            drawable2.draw(canvas);
            canvas.restore();
            if (this.a0) {
                int width = (getWidth() - this.E0) / 2;
                int width2 = (getWidth() + this.E0) / 2;
                int height = (getHeight() - this.E0) / 2;
                int height2 = (getHeight() + this.E0) / 2;
                int width3 = getWidth() / 2;
                int height3 = getHeight() / 2;
                canvas.save();
                canvas.rotate(this.n0, width3, height3);
                this.p0.setBounds(width, height, width2, height2);
                this.p0.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        Drawable trackDrawable = getTrackDrawable();
        if (trackDrawable != null) {
            if (isEnabled()) {
                trackDrawable.setTint(Q6.g(this.V0.c, Q6.g(this.U0.c, this.N0)));
            } else {
                trackDrawable.setTint(isChecked() ? this.O0 : this.P0);
            }
        }
        int i3 = this.E0;
        float f = i3;
        float f2 = this.y0 * f;
        int i4 = this.F0 + this.w0;
        int i5 = this.G0;
        float f3 = i4 + i5;
        float f4 = ((this.B0 - i3) / 2.0f) + i5;
        RectF rectF = this.u0;
        rectF.set(f3, f4, f2 + f3, f + f4);
        float f5 = rectF.left;
        float f6 = this.A0;
        this.v0.set(f5 + f6, rectF.top + f6, rectF.right - f6, rectF.bottom - f6);
        super.onDraw(canvas);
        canvas.save();
        float f7 = this.z0;
        canvas.scale(f7, f7, rectF.centerX(), rectF.centerY());
        this.D0.setColor(isChecked() ? this.H0 : this.I0);
        if (!isEnabled()) {
            this.D0.setColor(isChecked() ? this.K0 : this.J0);
        }
        if (isEnabled()) {
            this.D0.setAlpha(255);
        }
        float f8 = this.E0 / 2.0f;
        canvas.drawRoundRect(rectF, f8, f8, this.D0);
        isEnabled();
        canvas.restore();
        if (this.a0) {
            canvas.save();
            float f9 = this.l0;
            canvas.scale(f9, f9, rectF.centerX(), rectF.centerY());
            canvas.rotate(this.n0, rectF.centerX(), rectF.centerY());
            Drawable drawable3 = this.o0;
            if (drawable3 != null) {
                drawable3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.o0.setAlpha((int) (this.m0 * 255.0f));
                this.o0.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.b0) {
            accessibilityNodeInfo.setText(isChecked() ? this.c0 : this.d0);
        } else {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setText(isChecked() ? this.c0 : this.d0);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int switchMinWidth = getSwitchMinWidth();
        int i3 = this.G0 * 2;
        setMeasuredDimension(switchMinWidth + i3, i3 + this.B0);
        if (this.Q0) {
            return;
        }
        this.Q0 = true;
        if (m()) {
            this.w0 = isChecked() ? 0 : this.x0;
        } else {
            this.w0 = isChecked() ? this.x0 : 0;
        }
        isChecked();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.U.set(0.0f, 0.0f, i, i2);
        if (Hc.o() == 1) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled()) {
            if (this.a0) {
                AbstractC0586u4.a("COUISwitch", "onTouchEvent: loading, return false");
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (!isClickable() && !isFocusable() && !this.Z0) {
                AbstractC0586u4.a("COUISwitch", "onTouchEvent: not clickable/focusable, return super");
                return super.onTouchEvent(motionEvent);
            }
            if (this.e1) {
                return super.onTouchEvent(motionEvent);
            }
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i = this.a1;
                if (actionMasked == 1) {
                    this.V = true;
                    this.W = true;
                    this.V0.a(0.0f, true);
                    if (this.b1 == null || !h() || !this.f1) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        this.d1 = false;
                        this.f1 = false;
                        return j();
                    }
                    if (!this.d1) {
                        float f = x - this.X0;
                        float f2 = y - this.Y0;
                        if (((float) Math.sqrt((f2 * f2) + (f * f))) <= i) {
                            getParent().requestDisallowInterceptTouchEvent(false);
                            this.d1 = false;
                            this.f1 = false;
                            return j();
                        }
                    }
                    this.e1 = true;
                    this.c1 = true;
                    k(motionEvent);
                    getParent().requestDisallowInterceptTouchEvent(false);
                    this.d1 = false;
                    this.f1 = false;
                    return true;
                }
                if (actionMasked != 2) {
                    return actionMasked != 3 ? super.onTouchEvent(motionEvent) : i(motionEvent);
                }
                if (this.b1 != null) {
                    float f3 = x - this.X0;
                    float f4 = y - this.Y0;
                    if (((float) Math.sqrt((f4 * f4) + (f3 * f3))) > i) {
                        if (h() && this.f1) {
                            this.d1 = true;
                            return k(motionEvent);
                        }
                        AbstractC0586u4.a("COUISwitch", "handleActionMove: over slop but !canDrag, return false");
                        return false;
                    }
                }
            } else {
                this.V0.a(10000.0f, true);
                if (this.e1) {
                    AbstractC0586u4.a("COUISwitch", "handleActionDown: attachAnim running, return false");
                    return false;
                }
                if (x < 0.0f || x > getWidth() || y < 0.0f || y > getHeight() || !isEnabled()) {
                    AbstractC0586u4.a("COUISwitch", "handleActionDown: out of bounds or !canClick, return false");
                    return false;
                }
                this.X0 = x;
                this.Y0 = y;
                if (!h()) {
                    isChecked();
                    this.f1 = false;
                    return true;
                }
                this.f1 = true;
                this.d1 = false;
                isChecked();
                if (this.b1 == null) {
                    l();
                }
                com.coui.appcompat.animation.a aVar = this.b1;
                float f5 = this.w0;
                aVar.p = f5;
                aVar.q = 0.0f;
                aVar.r = f5;
                aVar.s = 0.0f;
                if (k(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    return true;
                }
            }
        } else if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            return i(motionEvent);
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i);
        if (i == 0) {
            if (this.C0 && (animatorSet4 = this.i0) != null && animatorSet4.isPaused()) {
                this.i0.resume();
                return;
            } else {
                if (this.C0 || (animatorSet3 = this.g0) == null || !animatorSet3.isPaused()) {
                    return;
                }
                this.g0.resume();
                return;
            }
        }
        if (this.C0 && (animatorSet2 = this.i0) != null && animatorSet2.isRunning()) {
            this.i0.pause();
        } else {
            if (this.C0 || (animatorSet = this.g0) == null || !animatorSet.isRunning()) {
                return;
            }
            this.g0.pause();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        C0308k5 c0308k5 = this.W0;
        if (c0308k5 == null) {
            super.setBackground(drawable);
            return;
        }
        if (drawable != null) {
            if (drawable == c0308k5) {
                AbstractC0586u4.c("StateEffectDrawable", "Set view background failed! Should not set LayerDrawable itself as its child recusively!");
                return;
            } else {
                c0308k5.setDrawableByLayerId(c0308k5.getId(0), drawable);
                return;
            }
        }
        ColorDrawable colorDrawable = new ColorDrawable(0);
        if (colorDrawable == c0308k5) {
            AbstractC0586u4.c("StateEffectDrawable", "Set view background failed! Should not set LayerDrawable itself as its child recusively!");
        } else {
            c0308k5.setDrawableByLayerId(c0308k5.getId(0), colorDrawable);
        }
    }

    public final void setBarCheckedColor(int i) {
        this.L0 = i;
        if (isChecked()) {
            this.N0 = this.L0;
        }
        n();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i) {
        this.O0 = i;
        n();
        invalidate();
    }

    public final void setBarUnCheckedColor(int i) {
        this.M0 = i;
        if (!isChecked()) {
            this.N0 = this.M0;
        }
        n();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i) {
        this.P0 = i;
        n();
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        o(z, true);
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.s0 = drawable;
    }

    public void setCircleScale(float f) {
        this.z0 = f;
        invalidate();
    }

    public void setCircleScaleX(float f) {
        this.y0 = f;
        invalidate();
    }

    public void setCircleTranslation(int i) {
        this.w0 = i;
        invalidate();
    }

    public void setDelegateCall(boolean z) {
        this.Z0 = z;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (this.D0 == null) {
            this.D0 = new Paint(1);
        }
        if (!z) {
            this.D0.clearShadowLayer();
        } else {
            this.D0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z) {
        super.setHovered(z);
        if (isEnabled()) {
            this.U0.a(z ? 10000.0f : 0.0f, true);
        }
    }

    public void setInnerCircleAlpha(float f) {
        invalidate();
    }

    public void setInnerCircleColor(int i) {
    }

    public void setLoadingAlpha(float f) {
        this.m0 = f;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.o0 = drawable;
    }

    public void setLoadingRotation(float f) {
        this.n0 = f;
        invalidate();
    }

    public void setLoadingScale(float f) {
        this.l0 = f;
        invalidate();
    }

    public void setLoadingStyle(boolean z) {
        this.b0 = z;
    }

    public void setOnLoadingStateChangedListener(InterfaceC0420o5 interfaceC0420o5) {
    }

    public void setOuterCircleColor(int i) {
        this.H0 = i;
    }

    public void setOuterCircleStrokeWidth(int i) {
        this.A0 = i;
    }

    public final void setOuterCircleUncheckedColor(int i) {
        this.I0 = i;
        invalidate();
    }

    public void setShouldPlaySound(boolean z) {
        this.V = z;
    }

    public void setTactileFeedbackEnabled(boolean z) {
        this.W = z;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.q0 = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.r0 = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.t0 = drawable;
    }

    public void setUseMaterialEffect(int i) {
        invalidate();
    }
}
