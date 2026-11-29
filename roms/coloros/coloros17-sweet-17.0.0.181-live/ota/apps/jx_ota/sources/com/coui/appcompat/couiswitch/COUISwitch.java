package com.coui.appcompat.couiswitch;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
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
import android.provider.Settings;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.PathInterpolator;
import android.widget.Switch;
import androidx.appcompat.app.a0;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.g;
import com.coui.appcompat.animation.i;
import com.coui.appcompat.k;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$raw;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import g1.j;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import nd.b;
import o9.e;
import s2.c;
import s2.d;
import s2.h;
import u1.a;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitch extends SwitchCompat implements k {
    public final RectF A0;
    public int B0;
    public final int C0;
    public float D0;
    public float E0;
    public int F0;
    public final int G0;
    public final boolean H0;
    public Paint I0;
    public final int J0;
    public final int K0;
    public final int L0;
    public int M0;
    public int N0;
    public final int O0;
    public final int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public boolean V0;
    public boolean W0;
    public ExecutorService X0;
    public final d Y0;
    public final h Z0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final h f3421a1;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public final c f3422b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final RectF f3423c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public float f3424c1;
    public boolean d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public float f3425d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public boolean f3426e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public boolean f3427e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f3428f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public boolean f3429f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3430g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public final int f3431g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final String f3432h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public i f3433h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final String f3434i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public boolean f3435i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final String f3436j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f3437j1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final AccessibilityManager f3438k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public boolean f3439k1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final AnimatorSet f3440l0;
    public boolean l1;
    public final AnimatorSet m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public Bitmap f3441m1;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final AnimatorSet f3442n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final g1.i f3443o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final g f3444p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public float f3445q0;
    public float r0;
    public float s0;
    public Drawable t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final Drawable f3446u0;
    public Drawable v0;
    public Drawable w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public Drawable f3447x0;
    public Drawable y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final RectF f3448z0;

    public COUISwitch(Context context) {
        this(context, null);
    }

    private int getBarColor() {
        return this.S0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBarColor(int i9) {
        this.S0 = i9;
        invalidate();
    }

    public final boolean f() {
        if (!isEnabled() || this.f3430g0 || this.H0) {
            return false;
        }
        g1.i iVar = this.f3443o0;
        return iVar == null || !iVar.f9042i;
    }

    public final boolean g(MotionEvent motionEvent) {
        this.f3421a1.a(0.0f, true);
        if (!this.l1) {
            this.f3437j1 = false;
            return false;
        }
        this.f3439k1 = true;
        this.f3435i1 = true;
        i(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(false);
        this.f3437j1 = false;
        this.l1 = false;
        return true;
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.N0;
    }

    public final boolean h() {
        if (this.f3430g0 && isEnabled()) {
            n();
            return false;
        }
        this.f3429f1 = true;
        try {
            m(!isChecked(), true);
            return true;
        } finally {
            this.f3429f1 = false;
        }
    }

    public final boolean i(MotionEvent motionEvent) {
        if (this.f3433h1 == null) {
            return false;
        }
        float x = motionEvent.getX();
        float width = getWidth();
        float fMax = Math.max(0.0f, Math.min(this.C0, width > 0.0f ? (x / width) * this.C0 : 0.0f));
        MotionEvent motionEventObtainNoHistory = MotionEvent.obtainNoHistory(motionEvent);
        motionEventObtainNoHistory.setLocation(fMax, 0.0f);
        try {
            this.f3433h1.d(motionEventObtainNoHistory);
            return true;
        } finally {
            motionEventObtainNoHistory.recycle();
        }
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new com.coui.appcompat.animation.h(0.0f, 0.0f));
        arrayList.add(new com.coui.appcompat.animation.h(this.C0, 0.0f));
        b bVar = new b(this);
        a aVar = u1.b.f13228a;
        i iVar = new i(bVar, arrayList, aVar.f13225b, aVar.c, aVar.d, aVar.f13226e, aVar.f13227f);
        this.f3433h1 = iVar;
        if (this.C0 > 0) {
            float f3 = this.B0;
            iVar.f3286s = f3;
            iVar.f3287t = 0.0f;
            iVar.f3288u = f3;
            iVar.f3289v = 0.0f;
        }
    }

    public final boolean k() {
        return getLayoutDirection() == 1;
    }

    public final void l() {
        Drawable drawableB = r.c.b(getContext(), R$drawable.switch_custom_track_on);
        Drawable drawableB2 = r.c.b(getContext(), R$drawable.switch_custom_track_off);
        Drawable drawableB3 = r.c.b(getContext(), R$drawable.switch_custom_track_on_disable);
        Drawable drawableB4 = r.c.b(getContext(), R$drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean z10 = com.coui.appcompat.g.f() && !com.coui.appcompat.g.e();
        if (this.Q0 != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawableB.mutate();
            gradientDrawable.setColor(this.Q0);
            if (z10) {
                gradientDrawable.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, drawableB);
        }
        if (this.R0 != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawableB2.mutate();
            gradientDrawable2.setColor(this.R0);
            if (z10) {
                gradientDrawable2.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, drawableB2);
        }
        if (this.T0 != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawableB3.mutate();
            gradientDrawable3.setColor(this.T0);
            if (z10) {
                gradientDrawable3.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, drawableB3);
        }
        if (this.U0 != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawableB4.mutate();
            gradientDrawable4.setColor(this.U0);
            if (z10) {
                gradientDrawable4.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawableB4);
        }
        setTrackDrawable(stateListDrawable);
        setTrackTintMode(PorterDuff.Mode.SRC);
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0161  */
    /* JADX WARN: Code duplicated, block: B:25:0x0049  */
    public final void m(boolean z10, boolean z11) {
        boolean zIsShutdown;
        int i9;
        if (z10 == isChecked()) {
            return;
        }
        i iVar = this.f3433h1;
        if (iVar != null) {
            iVar.f3277j.m();
            iVar.f3278k.m();
        }
        super.setChecked(z10);
        if (!this.H0) {
            z10 = isChecked();
            if (!this.W0 || !z11 || getHeight() <= 0 || getWidth() <= 0) {
                g1.i iVar2 = this.f3443o0;
                if (iVar2 != null && iVar2.f9042i) {
                    iVar2.m();
                }
                if (k()) {
                    setCircleTranslation(z10 ? 0 : this.C0);
                } else {
                    setCircleTranslation(z10 ? this.C0 : 0);
                }
                setInnerCircleAlpha(z10 ? 0.0f : 1.0f);
                setBarColor(z10 ? this.Q0 : this.R0);
                setCircleScaleX(1.0f);
            } else if (this.f3443o0 == null || this.f3444p0 == null) {
                if (k()) {
                    setCircleTranslation(z10 ? 0 : this.C0);
                } else {
                    setCircleTranslation(z10 ? this.C0 : 0);
                }
                setInnerCircleAlpha(z10 ? 0.0f : 1.0f);
                setBarColor(z10 ? this.Q0 : this.R0);
                setCircleScaleX(1.0f);
            } else {
                int i10 = this.B0;
                if (k()) {
                    if (z10) {
                        i9 = 0;
                    } else {
                        i9 = this.C0;
                    }
                } else if (z10) {
                    i9 = this.C0;
                } else {
                    i9 = 0;
                }
                g1.i iVar3 = this.f3443o0;
                if (iVar3.f9042i) {
                    iVar3.k(i9);
                } else {
                    iVar3.j(i10);
                    j jVar = this.f3443o0.x;
                    if (jVar != null) {
                        g3.b bVar = u1.b.f13228a.f13224a;
                        jVar.b(bVar.f9081b);
                        jVar.a(bVar.f9080a);
                        jVar.f9059i = i9;
                    }
                    this.f3443o0.p();
                }
            }
        }
        if (this.d0 && this.W0) {
            Context context = getContext();
            int i11 = z10 ? R$raw.coui_switch_sound_on : R$raw.coui_switch_sound_off;
            if (q2.a.d.f12624b != null && Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0) {
                q2.a aVar = q2.a.d;
                int i12 = aVar.f12623a.get(i11);
                if (q2.a.c) {
                    Log.d("COUIAsyncSoundUtil", "soundId = " + i12);
                }
                if (i12 != 0) {
                    aVar.f12624b.play(i12, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
            this.d0 = false;
        }
        if (this.f3426e0) {
            ExecutorService executorService = this.X0;
            if (executorService == null) {
                this.X0 = Executors.newSingleThreadExecutor();
            } else {
                if (executorService instanceof ThreadPoolExecutor) {
                    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
                    zIsShutdown = threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated();
                } else {
                    zIsShutdown = executorService.isShutdown();
                }
                if (zIsShutdown) {
                    this.X0 = Executors.newSingleThreadExecutor();
                }
            }
            try {
                this.X0.execute(new t1.b(this, 0));
            } catch (RejectedExecutionException unused) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                this.X0 = executorServiceNewSingleThreadExecutor;
                try {
                    executorServiceNewSingleThreadExecutor.execute(new t1.b(this, 1));
                } catch (RejectedExecutionException e3) {
                    Log.e("COUISwitch", "Failed to execute haptic feedback due to executor shutdown.", e3);
                }
            }
            setTactileFeedbackEnabled(false);
        }
        invalidate();
    }

    public final void n() {
        if (this.f3428f0) {
            return;
        }
        AccessibilityManager accessibilityManager = this.f3438k0;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            announceForAccessibility(this.f3436j0);
        }
        this.f3428f0 = true;
        if (this.H0) {
            this.f3442n0.start();
        } else {
            this.f3440l0.start();
        }
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.coui.appcompat.g.a(this);
        this.W0 = true;
        Context context = getContext();
        int[] iArr = {R$raw.coui_switch_sound_on, R$raw.coui_switch_sound_off};
        boolean z10 = q2.a.c;
        if (z10) {
            Log.d("COUIAsyncSoundUtil", "register, sound file num: 2");
        }
        if (q2.a.d == null) {
            if (z10) {
                Log.d("COUIAsyncSoundUtil", "init util");
            }
            q2.a.d = new q2.a();
        }
        a0.e(1).n(new p000if.c(7, new WeakReference(context), iArr));
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean zIsShutdown = false;
        this.W0 = false;
        ExecutorService executorService = this.X0;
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
                this.X0.shutdown();
                this.X0 = null;
            }
        }
        Bitmap bitmap = this.f3441m1;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3441m1 = null;
        }
        com.coui.appcompat.g.h(this);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Drawable drawable;
        Drawable drawable2;
        if (this.H0) {
            canvas.save();
            if (this.f3428f0) {
                drawable = isChecked() ? this.v0 : this.w0;
            } else {
                drawable = isChecked() ? this.f3447x0 : this.y0;
            }
            drawable.setAlpha((int) ((isEnabled() ? 1.0f : 0.5f) * 255.0f));
            int i9 = this.L0;
            int switchMinWidth = getSwitchMinWidth();
            int i10 = this.L0;
            drawable.setBounds(i9, i9, switchMinWidth + i10, this.G0 + i10);
            if (this.f3428f0) {
                drawable2 = isChecked() ? this.v0 : this.w0;
            } else {
                drawable2 = isChecked() ? this.f3447x0 : this.y0;
            }
            drawable2.draw(canvas);
            canvas.restore();
            if (this.f3428f0) {
                int width = (getWidth() - this.J0) / 2;
                int width2 = (getWidth() + this.J0) / 2;
                int height = (getHeight() - this.J0) / 2;
                int height2 = (getHeight() + this.J0) / 2;
                int width3 = getWidth() / 2;
                int height3 = getHeight() / 2;
                canvas.save();
                canvas.rotate(this.s0, width3, height3);
                this.f3446u0.setBounds(width, height, width2, height2);
                this.f3446u0.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        Drawable trackDrawable = getTrackDrawable();
        if (trackDrawable != null) {
            if (isEnabled()) {
                trackDrawable.setTint(u.a.c(this.f3421a1.c, u.a.c(this.Z0.c, this.S0)));
            } else {
                trackDrawable.setTint(isChecked() ? this.T0 : this.U0);
            }
        }
        int i11 = this.J0;
        float f3 = i11;
        float f10 = this.D0 * f3;
        int i12 = this.K0 + this.B0;
        int i13 = this.L0;
        float f11 = i12 + i13;
        float f12 = ((this.G0 - i11) / 2.0f) + i13;
        RectF rectF = this.f3448z0;
        rectF.set(f11, f12, f10 + f11, f3 + f12);
        float f13 = rectF.left;
        float f14 = this.F0;
        this.A0.set(f13 + f14, rectF.top + f14, rectF.right - f14, rectF.bottom - f14);
        super.onDraw(canvas);
        canvas.save();
        float f15 = this.E0;
        canvas.scale(f15, f15, rectF.centerX(), rectF.centerY());
        this.I0.setColor(isChecked() ? this.M0 : this.N0);
        if (!isEnabled()) {
            this.I0.setColor(isChecked() ? this.P0 : this.O0);
        }
        if (isEnabled()) {
            this.I0.setAlpha(255);
        }
        float f16 = this.J0 / 2.0f;
        canvas.drawRoundRect(rectF, f16, f16, this.I0);
        isEnabled();
        canvas.restore();
        if (this.f3428f0) {
            canvas.save();
            float f17 = this.f3445q0;
            canvas.scale(f17, f17, rectF.centerX(), rectF.centerY());
            canvas.rotate(this.s0, rectF.centerX(), rectF.centerY());
            Drawable drawable3 = this.t0;
            if (drawable3 != null) {
                drawable3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.t0.setAlpha((int) (this.r0 * 255.0f));
                this.t0.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.f3430g0) {
            accessibilityNodeInfo.setText(isChecked() ? this.f3432h0 : this.f3434i0);
        } else {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setText(isChecked() ? this.f3432h0 : this.f3434i0);
        }
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (i9 == 4) {
            boolean z11 = com.coui.appcompat.g.f3601a;
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
        int switchMinWidth = getSwitchMinWidth();
        int i11 = this.L0 * 2;
        setMeasuredDimension(switchMinWidth + i11, i11 + this.G0);
        if (this.V0) {
            return;
        }
        this.V0 = true;
        if (k()) {
            this.B0 = isChecked() ? 0 : this.C0;
        } else {
            this.B0 = isChecked() ? this.C0 : 0;
        }
        isChecked();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        this.f3423c0.set(0.0f, 0.0f, i9, i10);
        if (e.t() == 1) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
                return g(motionEvent);
            }
            return false;
        }
        if (this.f3428f0) {
            e2.a.a("COUISwitch", "onTouchEvent: loading, return false");
            return false;
        }
        float x = motionEvent.getX();
        float y6 = motionEvent.getY();
        if (!isClickable() && !isFocusable() && !this.f3427e1) {
            e2.a.a("COUISwitch", "onTouchEvent: not clickable/focusable, return super");
            return super.onTouchEvent(motionEvent);
        }
        if (this.f3439k1) {
            return super.onTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f3421a1.a(10000.0f, true);
            if (this.f3439k1) {
                e2.a.a("COUISwitch", "handleActionDown: attachAnim running, return false");
                return false;
            }
            if (x < 0.0f || x > getWidth() || y6 < 0.0f || y6 > getHeight() || !isEnabled()) {
                e2.a.a("COUISwitch", "handleActionDown: out of bounds or !canClick, return false");
                return false;
            }
            this.f3424c1 = x;
            this.f3425d1 = y6;
            if (f()) {
                this.l1 = true;
                this.f3437j1 = false;
                isChecked();
                if (this.f3433h1 == null) {
                    j();
                }
                i iVar = this.f3433h1;
                float f3 = this.B0;
                iVar.f3286s = f3;
                iVar.f3287t = 0.0f;
                iVar.f3288u = f3;
                iVar.f3289v = 0.0f;
                if (!i(motionEvent)) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
            } else {
                isChecked();
                this.l1 = false;
            }
            return true;
        }
        int i9 = this.f3431g1;
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return actionMasked != 3 ? super.onTouchEvent(motionEvent) : g(motionEvent);
            }
            if (this.f3433h1 == null) {
                return false;
            }
            float f10 = x - this.f3424c1;
            float f11 = y6 - this.f3425d1;
            if (((float) Math.sqrt((f11 * f11) + (f10 * f10))) <= i9) {
                return false;
            }
            if (f() && this.l1) {
                this.f3437j1 = true;
                return i(motionEvent);
            }
            e2.a.a("COUISwitch", "handleActionMove: over slop but !canDrag, return false");
            return false;
        }
        this.d0 = true;
        this.f3426e0 = true;
        this.f3421a1.a(0.0f, true);
        if (this.f3433h1 == null || !f() || !this.l1) {
            getParent().requestDisallowInterceptTouchEvent(false);
            this.f3437j1 = false;
            this.l1 = false;
            return h();
        }
        if (!this.f3437j1) {
            float f12 = x - this.f3424c1;
            float f13 = y6 - this.f3425d1;
            if (((float) Math.sqrt((f13 * f13) + (f12 * f12))) <= i9) {
                getParent().requestDisallowInterceptTouchEvent(false);
                this.f3437j1 = false;
                this.l1 = false;
                return h();
            }
        }
        this.f3439k1 = true;
        this.f3435i1 = true;
        i(motionEvent);
        getParent().requestDisallowInterceptTouchEvent(false);
        this.f3437j1 = false;
        this.l1 = false;
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i9) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i9);
        if (i9 == 0) {
            if (this.H0 && (animatorSet4 = this.f3442n0) != null && animatorSet4.isPaused()) {
                this.f3442n0.resume();
                return;
            } else {
                if (this.H0 || (animatorSet3 = this.f3440l0) == null || !animatorSet3.isPaused()) {
                    return;
                }
                this.f3440l0.resume();
                return;
            }
        }
        if (this.H0 && (animatorSet2 = this.f3442n0) != null && animatorSet2.isRunning()) {
            this.f3442n0.pause();
        } else {
            if (this.H0 || (animatorSet = this.f3440l0) == null || !animatorSet.isRunning()) {
                return;
            }
            this.f3440l0.pause();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.f3422b1;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.e(new ColorDrawable(0));
        } else {
            cVar.e(drawable);
        }
    }

    public final void setBarCheckedColor(int i9) {
        this.Q0 = i9;
        if (isChecked()) {
            this.S0 = this.Q0;
        }
        l();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i9) {
        this.T0 = i9;
        l();
        invalidate();
    }

    public final void setBarUnCheckedColor(int i9) {
        this.R0 = i9;
        if (!isChecked()) {
            this.S0 = this.R0;
        }
        l();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i9) {
        this.U0 = i9;
        l();
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        m(z10, true);
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.f3447x0 = drawable;
    }

    public void setCircleScale(float f3) {
        this.E0 = f3;
        invalidate();
    }

    public void setCircleScaleX(float f3) {
        this.D0 = f3;
        invalidate();
    }

    public void setCircleTranslation(int i9) {
        this.B0 = i9;
        invalidate();
    }

    public void setDelegateCall(boolean z10) {
        this.f3427e1 = z10;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (this.I0 == null) {
            this.I0 = new Paint(1);
        }
        if (!z10) {
            this.I0.clearShadowLayer();
        } else {
            this.I0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z10) {
        super.setHovered(z10);
        if (isEnabled()) {
            this.Z0.a(z10 ? 10000.0f : 0.0f, true);
        }
    }

    public void setInnerCircleAlpha(float f3) {
        invalidate();
    }

    public void setInnerCircleColor(int i9) {
    }

    public void setLoadingAlpha(float f3) {
        this.r0 = f3;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.t0 = drawable;
    }

    public void setLoadingRotation(float f3) {
        this.s0 = f3;
        invalidate();
    }

    public void setLoadingScale(float f3) {
        this.f3445q0 = f3;
        invalidate();
    }

    public void setLoadingStyle(boolean z10) {
        this.f3430g0 = z10;
    }

    public void setOnLoadingStateChangedListener(t1.c cVar) {
    }

    public void setOuterCircleColor(int i9) {
        this.M0 = i9;
    }

    public void setOuterCircleStrokeWidth(int i9) {
        this.F0 = i9;
    }

    public final void setOuterCircleUncheckedColor(int i9) {
        this.N0 = i9;
        invalidate();
    }

    public void setShouldPlaySound(boolean z10) {
        this.d0 = z10;
    }

    public void setTactileFeedbackEnabled(boolean z10) {
        this.f3426e0 = z10;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.v0 = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.w0 = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.y0 = drawable;
    }

    public void setUseMaterialEffect(int i9) {
        invalidate();
    }

    public COUISwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchStyle);
    }

    public COUISwitch(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        RectF rectF = new RectF();
        this.f3423c0 = rectF;
        new Path();
        this.f3428f0 = false;
        this.f3430g0 = false;
        this.f3448z0 = new RectF();
        this.A0 = new RectF();
        this.D0 = 1.0f;
        this.E0 = 1.0f;
        this.V0 = false;
        this.f3427e1 = false;
        this.f3435i1 = false;
        this.f3437j1 = false;
        this.f3439k1 = false;
        this.l1 = false;
        setSoundEffectsEnabled(false);
        setForceDarkAllowed(false);
        this.f3438k0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitch, i9, 0);
        this.t0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_loadingDrawable);
        this.G0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_barHeight, 0);
        this.F0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_outerCircleStrokeWidth, 0);
        this.J0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUISwitch_outerCircleWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_innerCircleWidth, 0);
        this.K0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_circlePadding, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleColor, 0);
        this.M0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleUncheckedDisabledColor, 0);
        this.N0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerUnCheckedCircleColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleCheckedDisabledColor, 0);
        this.O0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleUncheckedDisabledColor, 0);
        this.P0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleCheckedDisabledColor, 0);
        int i10 = R$styleable.COUISwitch_barUncheckedDisabledColor;
        int i11 = R$attr.couiColorPrimary;
        this.T0 = typedArrayObtainStyledAttributes.getColor(i10, a8.e.v(i11, context) & 1308622847);
        boolean z10 = getContext().getResources().getBoolean(R$bool.coui_switch_theme_enable);
        this.H0 = z10;
        if (z10) {
            this.f3446u0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingDrawable);
            this.v0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingCheckedBackground);
            this.w0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingUncheckedBackground);
            this.f3447x0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedCheckedDrawable);
            this.y0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedUncheckedDrawable);
            setSwitchMinWidth(getResources().getDimensionPixelSize(R$dimen.theme_style_bar_width));
        }
        setUseMaterialEffect(typedArrayObtainStyledAttributes.getInt(R$styleable.COUISwitch_useMaterialEffect, -1));
        typedArrayObtainStyledAttributes.recycle();
        this.f3431g1 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.I0 = new Paint(1);
        this.I0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        new Paint(1);
        this.L0 = context.getResources().getDimensionPixelSize(R$dimen.coui_switch_padding);
        this.f3432h0 = getResources().getString(R$string.switch_on);
        this.f3434i0 = getResources().getString(R$string.switch_off);
        this.f3436j0 = getResources().getString(R$string.switch_loading);
        this.C0 = Math.max((getSwitchMinWidth() - (this.K0 * 2)) - this.J0, 0);
        this.Q0 = a8.e.v(i11, context);
        this.R0 = a8.e.v(R$attr.couiColorControls, context);
        this.S0 = isChecked() ? this.Q0 : this.R0;
        this.U0 = a8.e.v(R$attr.couiColorPressBackground, context);
        setTrackTintMode(PorterDuff.Mode.SRC);
        PathInterpolator pathInterpolatorB = b0.a.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.f3440l0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, "circleScale", 1.0f, 0.0f);
        objectAnimatorOfFloat.setInterpolator(pathInterpolatorB);
        objectAnimatorOfFloat.setDuration(433L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, "loadingScale", 0.5f, 1.0f);
        objectAnimatorOfFloat2.setInterpolator(pathInterpolatorB);
        objectAnimatorOfFloat2.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this, "loadingAlpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setInterpolator(pathInterpolatorB);
        objectAnimatorOfFloat3.setDuration(550L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat4.setRepeatCount(-1);
        objectAnimatorOfFloat4.setDuration(800L);
        objectAnimatorOfFloat4.setInterpolator(new com.coui.appcompat.animation.c());
        this.f3440l0.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
        PathInterpolator pathInterpolatorB2 = b0.a.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.m0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setInterpolator(pathInterpolatorB2);
        objectAnimatorOfFloat5.setDuration(100L);
        this.m0.play(objectAnimatorOfFloat5);
        this.f3442n0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setDuration(800L);
        objectAnimatorOfFloat6.setInterpolator(new com.coui.appcompat.animation.c());
        this.f3442n0.play(objectAnimatorOfFloat6);
        j();
        g gVar = new g("circleTranslation", 9);
        this.f3444p0 = gVar;
        this.f3443o0 = new g1.i(this, gVar);
        j jVar = new j();
        g3.b bVar = u1.b.f13228a.f13224a;
        jVar.b(bVar.f9081b);
        jVar.a(bVar.f9080a);
        this.f3443o0.h(0.1f);
        this.f3443o0.x = jVar;
        Drawable background = getBackground();
        d dVar = new d(getContext());
        this.Y0 = dVar;
        Resources resources = getContext().getResources();
        int i12 = R$dimen.bar_radius;
        float dimensionPixelOffset = resources.getDimensionPixelOffset(i12);
        float dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(i12);
        dVar.f12948e = rectF;
        dVar.f12950g = dimensionPixelOffset;
        dVar.f12951h = dimensionPixelOffset2;
        Drawable[] drawableArr = {background == null ? new ColorDrawable(0) : background, this.Y0};
        setDefaultFocusHighlightEnabled(false);
        c cVar = new c(drawableArr);
        this.f3422b1 = cVar;
        super.setBackground(cVar);
        h hVar = new h(null, this, "hover", a8.e.v(R$attr.couiColorHover, getContext()));
        this.Z0 = hVar;
        hVar.e();
        this.Z0.d();
        h hVar2 = new h(null, this, "press", a8.e.v(R$attr.couiColorPress, getContext()));
        this.f3421a1 = hVar2;
        hVar2.e();
        this.f3421a1.d();
        if (e.t() != 1 || this.H0) {
            return;
        }
        setOutlineProvider(new t1.a(this));
        setClipToOutline(true);
        e9.a.f(this);
    }
}
