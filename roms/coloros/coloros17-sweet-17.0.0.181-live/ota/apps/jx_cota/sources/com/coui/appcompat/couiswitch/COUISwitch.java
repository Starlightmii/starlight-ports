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
import android.view.animation.Interpolator;
import android.widget.Switch;
import androidx.appcompat.app.g0;
import androidx.appcompat.app.t;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.f;
import com.coui.appcompat.progressbar.q;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$bool;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$drawable;
import com.support.appcompat.R$raw;
import com.support.appcompat.R$string;
import com.support.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import l5.c;
import l5.d;
import l5.h;
import n4.a;
import n4.b;
import u3.l;
import x3.i;
import x3.j;

/* JADX INFO: loaded from: classes.dex */
public class COUISwitch extends SwitchCompat implements l {
    public final int A0;
    public final boolean B0;
    public Paint C0;
    public final int D0;
    public final int E0;
    public final int F0;
    public int G0;
    public int H0;
    public final int I0;
    public final int J0;
    public int K0;
    public int L0;
    public int M0;
    public int N0;
    public int O0;
    public boolean P0;
    public boolean Q0;
    public ExecutorService R0;
    public final d S0;
    public final RectF T;
    public final h T0;
    public boolean U;
    public final h U0;
    public boolean V;
    public final c V0;
    public boolean W;
    public float W0;
    public float X0;
    public boolean Y0;
    public boolean Z0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public boolean f3125a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public final int f3126a1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final String f3127b0;
    public j b1;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final String f3128c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public boolean f3129c1;
    public final String d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public boolean f3130d1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final AccessibilityManager f3131e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public boolean f3132e1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final AnimatorSet f3133f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public final k5.d f3134f1;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final AnimatorSet f3135g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public Bitmap f3136g1;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final AnimatorSet f3137h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public int f3138h1;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final y3.h f3139i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public float f3140i1;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final f f3141j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public boolean f3142j1;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f3143k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public float f3144l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public float f3145m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public Drawable f3146n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final Drawable f3147o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public Drawable f3148p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public Drawable f3149q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public Drawable f3150r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public Drawable f3151s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public final RectF f3152t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public final RectF f3153u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public int f3154v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final int f3155w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public float f3156x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public float f3157y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f3158z0;

    public COUISwitch(Context context) {
        this(context, null);
    }

    private int getBarColor() {
        return this.M0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBarColor(int i7) {
        this.M0 = i7;
        invalidate();
    }

    public final boolean f() {
        if (!isEnabled() || this.B0) {
            return false;
        }
        y3.h hVar = this.f3139i0;
        return hVar == null || !hVar.f10770h;
    }

    public final boolean g(MotionEvent motionEvent) {
        if (this.b1 == null) {
            return false;
        }
        float x5 = motionEvent.getX();
        float width = getWidth();
        float fMax = Math.max(0.0f, Math.min(this.f3155w0, width > 0.0f ? (x5 / width) * this.f3155w0 : 0.0f));
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setLocation(fMax, 0.0f);
        try {
            this.b1.d(motionEventObtain);
            return true;
        } finally {
            motionEventObtain.recycle();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Switch.class.getName();
    }

    public final int getOuterCircleUncheckedColor() {
        return this.H0;
    }

    public final void h() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new i(0.0f, 0.0f));
        int i7 = this.f3155w0;
        arrayList.add(new i(i7, 0.0f));
        q qVar = new q(12, this);
        a aVar = b.f7236a;
        j jVar = new j(qVar, arrayList);
        this.b1 = jVar;
        if (i7 > 0) {
            float f2 = this.f3154v0;
            jVar.f10440p = f2;
            jVar.f10441q = 0.0f;
            jVar.f10442r = f2;
            jVar.f10443s = 0.0f;
        }
    }

    public final boolean i() {
        return getLayoutDirection() == 1;
    }

    public final void j() {
        Drawable drawableB = y.a.b(getContext(), R$drawable.switch_custom_track_on);
        Drawable drawableB2 = y.a.b(getContext(), R$drawable.switch_custom_track_off);
        Drawable drawableB3 = y.a.b(getContext(), R$drawable.switch_custom_track_on_disable);
        Drawable drawableB4 = y.a.b(getContext(), R$drawable.switch_custom_track_off_disable);
        StateListDrawable stateListDrawable = new StateListDrawable();
        boolean zD = u3.f.d();
        if (this.K0 != 0) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawableB.mutate();
            gradientDrawable.setColor(this.K0);
            if (zD) {
                gradientDrawable.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, gradientDrawable);
        } else {
            stateListDrawable.addState(new int[]{R.attr.state_checked, R.attr.state_enabled}, drawableB);
        }
        if (this.L0 != 0) {
            GradientDrawable gradientDrawable2 = (GradientDrawable) drawableB2.mutate();
            gradientDrawable2.setColor(this.L0);
            if (zD) {
                gradientDrawable2.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, gradientDrawable2);
        } else {
            stateListDrawable.addState(new int[]{-16842912, R.attr.state_enabled}, drawableB2);
        }
        if (this.N0 != 0) {
            GradientDrawable gradientDrawable3 = (GradientDrawable) drawableB3.mutate();
            gradientDrawable3.setColor(this.N0);
            if (zD) {
                gradientDrawable3.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, gradientDrawable3);
        } else {
            stateListDrawable.addState(new int[]{-16842910, R.attr.state_checked}, drawableB3);
        }
        if (this.O0 != 0) {
            GradientDrawable gradientDrawable4 = (GradientDrawable) drawableB4.mutate();
            gradientDrawable4.setColor(this.O0);
            if (zD) {
                gradientDrawable4.setCornerRadius(0.0f);
            }
            stateListDrawable.addState(new int[]{-16842910, -16842912}, gradientDrawable4);
        } else {
            stateListDrawable.addState(new int[]{-16842910, -16842912}, drawableB4);
        }
        setTrackDrawable(stateListDrawable);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0145  */
    /* JADX WARN: Code duplicated, block: B:22:0x003b  */
    public final void k(boolean z10, boolean z11) {
        boolean zIsShutdown;
        int i7;
        if (z10 == isChecked()) {
            return;
        }
        super.setChecked(z10);
        if (!this.B0) {
            z10 = isChecked();
            if (!this.Q0 || !z11 || getHeight() <= 0 || getWidth() <= 0) {
                if (i()) {
                    setCircleTranslation(z10 ? 0 : this.f3155w0);
                } else {
                    setCircleTranslation(z10 ? this.f3155w0 : 0);
                }
                setInnerCircleAlpha(z10 ? 0.0f : 1.0f);
                setBarColor(z10 ? this.K0 : this.L0);
            } else if (this.f3139i0 == null || this.f3141j0 == null) {
                if (i()) {
                    setCircleTranslation(z10 ? 0 : this.f3155w0);
                } else {
                    setCircleTranslation(z10 ? this.f3155w0 : 0);
                }
                setInnerCircleAlpha(z10 ? 0.0f : 1.0f);
                setBarColor(z10 ? this.K0 : this.L0);
                setCircleScaleX(1.0f);
            } else {
                int i10 = this.f3154v0;
                if (i()) {
                    if (z10) {
                        i7 = 0;
                    } else {
                        i7 = this.f3155w0;
                    }
                } else if (z10) {
                    i7 = this.f3155w0;
                } else {
                    i7 = 0;
                }
                y3.h hVar = this.f3139i0;
                if (hVar.f10770h) {
                    hVar.k(i7);
                } else {
                    hVar.j(i10);
                    y3.i iVar = this.f3139i0.f10778y;
                    if (iVar != null) {
                        z5.a aVar = b.f7236a.f7235a;
                        iVar.b(aVar.f11070b);
                        iVar.a(aVar.f11069a);
                        iVar.f10787i = i7;
                    }
                    this.f3139i0.p();
                }
            }
        }
        if (this.U && this.Q0) {
            Context context = getContext();
            int i11 = z10 ? R$raw.coui_switch_sound_on : R$raw.coui_switch_sound_off;
            if (j5.a.d.f6459b != null && Settings.System.getInt(context.getContentResolver(), "sound_effects_enabled", 0) != 0) {
                j5.a aVar2 = j5.a.d;
                int i12 = aVar2.f6458a.get(i11);
                if (j5.a.f6457c) {
                    Log.d("COUIAsyncSoundUtil", "soundId = " + i12);
                }
                if (i12 != 0) {
                    aVar2.f6459b.play(i12, 1.0f, 1.0f, 0, 0, 1.0f);
                }
            }
            this.U = false;
        }
        if (this.V) {
            ExecutorService executorService = this.R0;
            if (executorService == null) {
                this.R0 = Executors.newSingleThreadExecutor();
            } else {
                if (executorService instanceof ThreadPoolExecutor) {
                    ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) executorService;
                    zIsShutdown = threadPoolExecutor.isShutdown() || threadPoolExecutor.isTerminated();
                } else {
                    zIsShutdown = executorService.isShutdown();
                }
                if (zIsShutdown) {
                    this.R0 = Executors.newSingleThreadExecutor();
                }
            }
            try {
                this.R0.execute(new m4.b(this, 0));
            } catch (RejectedExecutionException unused) {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                this.R0 = executorServiceNewSingleThreadExecutor;
                try {
                    executorServiceNewSingleThreadExecutor.execute(new m4.b(this, 1));
                } catch (RejectedExecutionException e10) {
                    Log.e("COUISwitch", "Failed to execute haptic feedback due to executor shutdown.", e10);
                }
            }
            setTactileFeedbackEnabled(false);
        }
        invalidate();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        k5.d dVar;
        super.onAttachedToWindow();
        u3.f.a(this);
        this.Q0 = true;
        Context context = getContext();
        int[] iArr = {R$raw.coui_switch_sound_on, R$raw.coui_switch_sound_off};
        boolean z10 = j5.a.f6457c;
        if (z10) {
            Log.d("COUIAsyncSoundUtil", "register, sound file num: 2");
        }
        if (j5.a.d == null) {
            if (z10) {
                Log.d("COUIAsyncSoundUtil", "init util");
            }
            j5.a.d = new j5.a();
        }
        g0.d(1).o(new t(12, new WeakReference(context), iArr));
        if (!this.f3142j1 || (dVar = this.f3134f1) == null) {
            return;
        }
        dVar.setCallback(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        k5.d dVar;
        super.onDetachedFromWindow();
        boolean zIsShutdown = false;
        this.Q0 = false;
        ExecutorService executorService = this.R0;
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
                this.R0.shutdown();
                this.R0 = null;
            }
        }
        if (this.f3142j1 && (dVar = this.f3134f1) != null) {
            dVar.setCallback(null);
            this.f3134f1.a();
        }
        Bitmap bitmap = this.f3136g1;
        if (bitmap != null) {
            bitmap.recycle();
            this.f3136g1 = null;
            this.f3138h1 = -1;
        }
        u3.f.f(this);
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        k5.d dVar;
        Drawable drawable;
        Drawable drawable2;
        if (this.B0) {
            canvas.save();
            if (this.W) {
                drawable = isChecked() ? this.f3148p0 : this.f3149q0;
            } else {
                drawable = isChecked() ? this.f3150r0 : this.f3151s0;
            }
            drawable.setAlpha((int) ((isEnabled() ? 1.0f : 0.5f) * 255.0f));
            int i7 = this.F0;
            int switchMinWidth = getSwitchMinWidth();
            int i10 = this.F0;
            drawable.setBounds(i7, i7, switchMinWidth + i10, this.A0 + i10);
            if (this.W) {
                drawable2 = isChecked() ? this.f3148p0 : this.f3149q0;
            } else {
                drawable2 = isChecked() ? this.f3150r0 : this.f3151s0;
            }
            drawable2.draw(canvas);
            canvas.restore();
            if (this.W) {
                int width = (getWidth() - this.D0) / 2;
                int width2 = (getWidth() + this.D0) / 2;
                int height = (getHeight() - this.D0) / 2;
                int height2 = (getHeight() + this.D0) / 2;
                int width3 = getWidth() / 2;
                int height3 = getHeight() / 2;
                canvas.save();
                canvas.rotate(this.f3145m0, width3, height3);
                this.f3147o0.setBounds(width, height, width2, height2);
                this.f3147o0.draw(canvas);
                canvas.restore();
                return;
            }
            return;
        }
        Drawable trackDrawable = getTrackDrawable();
        if (trackDrawable != null) {
            if (isEnabled()) {
                int iC = a0.d.c(this.T0.f6995c, this.M0);
                if (!this.f3142j1) {
                    iC = a0.d.c(this.U0.f6995c, iC);
                }
                trackDrawable.setTint(iC);
            } else {
                trackDrawable.setTint(isChecked() ? this.N0 : this.O0);
            }
        }
        int i11 = this.D0;
        float f2 = i11;
        float f10 = this.f3156x0 * f2;
        int i12 = this.E0 + this.f3154v0;
        int i13 = this.F0;
        float f11 = i12 + i13;
        float f12 = ((this.A0 - i11) / 2.0f) + i13;
        RectF rectF = this.f3152t0;
        rectF.set(f11, f12, f10 + f11, f2 + f12);
        float f13 = rectF.left;
        float f14 = this.f3158z0;
        this.f3153u0.set(f13 + f14, rectF.top + f14, rectF.right - f14, rectF.bottom - f14);
        super.onDraw(canvas);
        if (this.f3142j1 && (dVar = this.f3134f1) != null) {
            dVar.draw(canvas);
        }
        canvas.save();
        float f15 = this.f3157y0;
        canvas.scale(f15, f15, rectF.centerX(), rectF.centerY());
        this.C0.setColor(isChecked() ? this.G0 : this.H0);
        if (!isEnabled()) {
            this.C0.setColor(isChecked() ? this.J0 : this.I0);
        }
        if (isEnabled()) {
            this.C0.setAlpha((!this.f3142j1 || this.f3134f1 == null) ? 255 : (int) ((1.0f - this.f3140i1) * 255.0f));
        }
        float f16 = this.D0 / 2.0f;
        canvas.drawRoundRect(rectF, f16, f16, this.C0);
        if (isEnabled() && this.f3142j1) {
            int i14 = this.D0;
            if (i14 > 0) {
                int i15 = i14 + 48;
                Bitmap bitmap = this.f3136g1;
                if (bitmap == null || this.f3138h1 != i14) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        this.f3136g1 = null;
                    }
                    this.f3138h1 = this.D0;
                    this.f3136g1 = Bitmap.createBitmap(i15, i15, Bitmap.Config.ARGB_8888);
                    Canvas canvas2 = new Canvas(this.f3136g1);
                    Paint paint = new Paint(1);
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeWidth(40.0f);
                    paint.setColor(0);
                    paint.setShadowLayer(20.0f, -2.0f, -2.0f, -1);
                    float f17 = this.D0 + 24;
                    canvas2.drawOval(new RectF(24.0f, 24.0f, f17, f17), paint);
                }
            }
            if (this.f3136g1 != null) {
                Path path = new Path();
                path.addOval(rectF, Path.Direction.CCW);
                canvas.clipPath(path);
                canvas.drawBitmap(this.f3136g1, rectF.centerX() - (this.f3136g1.getWidth() / 2.0f), rectF.centerY() - (this.f3136g1.getHeight() / 2.0f), (Paint) null);
            }
        }
        canvas.restore();
        if (this.W) {
            canvas.save();
            float f18 = this.f3143k0;
            canvas.scale(f18, f18, rectF.centerX(), rectF.centerY());
            canvas.rotate(this.f3145m0, rectF.centerX(), rectF.centerY());
            Drawable drawable3 = this.f3146n0;
            if (drawable3 != null) {
                drawable3.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
                this.f3146n0.setAlpha((int) (this.f3144l0 * 255.0f));
                this.f3146n0.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (!this.f3125a0) {
            accessibilityNodeInfo.setText(isChecked() ? this.f3127b0 : this.f3128c0);
        } else {
            accessibilityNodeInfo.setCheckable(false);
            accessibilityNodeInfo.setText(isChecked() ? this.f3127b0 : this.f3128c0);
        }
    }

    @Override // u3.l
    public final void onMaterialStateChange(int i7, boolean z10) {
        if (i7 == 4) {
            this.f3142j1 = u3.f.f9600o;
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
        int switchMinWidth = getSwitchMinWidth();
        int i11 = this.F0 * 2;
        setMeasuredDimension(switchMinWidth + i11, i11 + this.A0);
        if (this.P0) {
            return;
        }
        this.P0 = true;
        if (i()) {
            this.f3154v0 = isChecked() ? 0 : this.f3155w0;
        } else {
            this.f3154v0 = isChecked() ? this.f3155w0 : 0;
        }
        isChecked();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        k5.d dVar;
        super.onSizeChanged(i7, i10, i11, i12);
        this.T.set(0.0f, 0.0f, i7, i10);
        if (this.f3142j1 && (dVar = this.f3134f1) != null) {
            dVar.setBounds(0, 0, i7, i10);
        }
        if (ra.i.b() == 1) {
            invalidateOutline();
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        k5.d dVar;
        if (this.W) {
            w4.a.a("COUISwitch", "onTouchEvent: loading, return false");
            return false;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (!isClickable() && !isFocusable() && !this.Z0) {
            w4.a.a("COUISwitch", "onTouchEvent: not clickable/focusable, return super");
            return super.onTouchEvent(motionEvent);
        }
        if (this.f3142j1 && (dVar = this.f3134f1) != null) {
            dVar.b(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            int i7 = this.f3126a1;
            if (actionMasked == 1) {
                this.U = true;
                this.V = true;
                if (!this.f3142j1) {
                    this.U0.a(0.0f, true);
                }
                if (this.b1 == null || !f()) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                    this.f3130d1 = false;
                    k(!isChecked(), true);
                    if (!this.f3125a0 || !isEnabled()) {
                        return true;
                    }
                    if (!this.W) {
                        AccessibilityManager accessibilityManager = this.f3131e0;
                        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                            announceForAccessibility(this.d0);
                        }
                        this.W = true;
                        if (this.B0) {
                            this.f3137h0.start();
                        } else {
                            this.f3133f0.start();
                        }
                        invalidate();
                    }
                    return false;
                }
                if (!this.f3130d1) {
                    float f2 = x5 - this.W0;
                    float f10 = y5 - this.X0;
                    if (((float) Math.sqrt((f10 * f10) + (f2 * f2))) <= i7) {
                        getParent().requestDisallowInterceptTouchEvent(false);
                        this.f3130d1 = false;
                        k(!isChecked(), true);
                        if (!this.f3125a0 || !isEnabled()) {
                            return true;
                        }
                        if (!this.W) {
                            AccessibilityManager accessibilityManager2 = this.f3131e0;
                            if (accessibilityManager2 != null && accessibilityManager2.isEnabled()) {
                                announceForAccessibility(this.d0);
                            }
                            this.W = true;
                            if (this.B0) {
                                this.f3137h0.start();
                            } else {
                                this.f3133f0.start();
                            }
                            invalidate();
                        }
                        return false;
                    }
                }
                this.f3132e1 = true;
                this.f3129c1 = true;
                g(motionEvent);
                getParent().requestDisallowInterceptTouchEvent(false);
                this.f3130d1 = false;
                return true;
            }
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
                if (!this.f3142j1) {
                    this.U0.a(0.0f, true);
                }
                if (!g(motionEvent)) {
                    this.f3130d1 = false;
                    return false;
                }
                super.setChecked(this.Y0);
                getParent().requestDisallowInterceptTouchEvent(false);
                this.f3130d1 = false;
                return true;
            }
            if (this.b1 != null) {
                float f11 = x5 - this.W0;
                float f12 = y5 - this.X0;
                if (((float) Math.sqrt((f12 * f12) + (f11 * f11))) > i7) {
                    if (f()) {
                        this.f3130d1 = true;
                        return g(motionEvent);
                    }
                    w4.a.a("COUISwitch", "handleActionMove: over slop but !canDrag, return false");
                    return false;
                }
            }
        } else {
            if (!this.f3142j1) {
                this.U0.a(10000.0f, true);
            }
            if (this.f3132e1) {
                w4.a.a("COUISwitch", "handleActionDown: attachAnim running, return false");
                return false;
            }
            if (x5 < 0.0f || x5 > getWidth() || y5 < 0.0f || y5 > getHeight() || !isEnabled()) {
                w4.a.a("COUISwitch", "handleActionDown: out of bounds or !canClick, return false");
                return false;
            }
            this.W0 = x5;
            this.X0 = y5;
            if (!f()) {
                return true;
            }
            this.f3130d1 = false;
            this.Y0 = isChecked();
            if (this.b1 == null) {
                h();
            }
            j jVar = this.b1;
            float f13 = this.f3154v0;
            jVar.f10440p = f13;
            jVar.f10441q = 0.0f;
            jVar.f10442r = f13;
            jVar.f10443s = 0.0f;
            if (g(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View view, int i7) {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        AnimatorSet animatorSet3;
        AnimatorSet animatorSet4;
        super.onVisibilityChanged(view, i7);
        if (i7 == 0) {
            if (this.B0 && (animatorSet4 = this.f3137h0) != null && animatorSet4.isPaused()) {
                this.f3137h0.resume();
                return;
            } else {
                if (this.B0 || (animatorSet3 = this.f3133f0) == null || !animatorSet3.isPaused()) {
                    return;
                }
                this.f3133f0.resume();
                return;
            }
        }
        if (this.B0 && (animatorSet2 = this.f3137h0) != null && animatorSet2.isRunning()) {
            this.f3137h0.pause();
        } else {
            if (this.B0 || (animatorSet = this.f3133f0) == null || !animatorSet.isRunning()) {
                return;
            }
            this.f3133f0.pause();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.V0;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.f(new ColorDrawable(0));
        } else {
            cVar.f(drawable);
        }
    }

    public final void setBarCheckedColor(int i7) {
        this.K0 = i7;
        if (isChecked()) {
            this.M0 = this.K0;
        }
        j();
        invalidate();
    }

    public final void setBarCheckedDisabledColor(int i7) {
        this.N0 = i7;
        j();
        invalidate();
    }

    public final void setBarUnCheckedColor(int i7) {
        this.L0 = i7;
        if (!isChecked()) {
            this.M0 = this.L0;
        }
        j();
        invalidate();
    }

    public final void setBarUncheckedDisabledColor(int i7) {
        this.O0 = i7;
        j();
        invalidate();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        k(z10, true);
    }

    public void setCheckedDrawable(Drawable drawable) {
        this.f3150r0 = drawable;
    }

    public void setCircleScale(float f2) {
        this.f3157y0 = f2;
        invalidate();
    }

    public void setCircleScaleX(float f2) {
        this.f3156x0 = f2;
        invalidate();
    }

    public void setCircleTranslation(int i7) {
        this.f3154v0 = i7;
        invalidate();
    }

    public void setDelegateCall(boolean z10) {
        this.Z0 = z10;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        if (this.C0 == null) {
            this.C0 = new Paint(1);
        }
        if (!z10) {
            this.C0.clearShadowLayer();
        } else {
            this.C0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        }
    }

    @Override // android.view.View
    public void setHovered(boolean z10) {
        super.setHovered(z10);
        if (isEnabled()) {
            this.T0.a(z10 ? 10000.0f : 0.0f, true);
        }
    }

    public void setInnerCircleAlpha(float f2) {
        invalidate();
    }

    public void setInnerCircleColor(int i7) {
    }

    public void setLoadingAlpha(float f2) {
        this.f3144l0 = f2;
        invalidate();
    }

    public void setLoadingDrawable(Drawable drawable) {
        this.f3146n0 = drawable;
    }

    public void setLoadingRotation(float f2) {
        this.f3145m0 = f2;
        invalidate();
    }

    public void setLoadingScale(float f2) {
        this.f3143k0 = f2;
        invalidate();
    }

    public void setLoadingStyle(boolean z10) {
        this.f3125a0 = z10;
    }

    public void setOnLoadingStateChangedListener(m4.c cVar) {
    }

    public void setOuterCircleColor(int i7) {
        this.G0 = i7;
    }

    public void setOuterCircleStrokeWidth(int i7) {
        this.f3158z0 = i7;
    }

    public final void setOuterCircleUncheckedColor(int i7) {
        this.H0 = i7;
        invalidate();
    }

    public void setShouldPlaySound(boolean z10) {
        this.U = z10;
    }

    public void setTactileFeedbackEnabled(boolean z10) {
        this.V = z10;
    }

    public void setThemedLoadingCheckedBackground(Drawable drawable) {
        this.f3148p0 = drawable;
    }

    public void setThemedLoadingUncheckedBackground(Drawable drawable) {
        this.f3149q0 = drawable;
    }

    public void setUncheckedDrawable(Drawable drawable) {
        this.f3151s0 = drawable;
    }

    public COUISwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.couiSwitchStyle);
    }

    public COUISwitch(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        RectF rectF = new RectF();
        this.T = rectF;
        this.W = false;
        this.f3125a0 = false;
        this.f3152t0 = new RectF();
        this.f3153u0 = new RectF();
        this.f3156x0 = 1.0f;
        this.f3157y0 = 1.0f;
        this.P0 = false;
        this.Z0 = false;
        this.f3129c1 = false;
        this.f3130d1 = false;
        this.f3132e1 = false;
        this.f3138h1 = -1;
        this.f3140i1 = 0.0f;
        this.f3142j1 = true;
        setSoundEffectsEnabled(false);
        setForceDarkAllowed(false);
        this.f3131e0 = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            attributeSet.getStyleAttribute();
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUISwitch, i7, 0);
        this.f3146n0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_loadingDrawable);
        this.A0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_barHeight, 0);
        this.f3158z0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_outerCircleStrokeWidth, 0);
        this.D0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUISwitch_outerCircleWidth, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_innerCircleWidth, 0);
        this.E0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUISwitch_circlePadding, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleColor, 0);
        this.G0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleUncheckedDisabledColor, 0);
        this.H0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerUnCheckedCircleColor, 0);
        typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_innerCircleCheckedDisabledColor, 0);
        this.I0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleUncheckedDisabledColor, 0);
        this.J0 = typedArrayObtainStyledAttributes.getColor(R$styleable.COUISwitch_outerCircleCheckedDisabledColor, 0);
        int i10 = R$styleable.COUISwitch_barUncheckedDisabledColor;
        int i11 = R$attr.couiColorPrimary;
        this.N0 = typedArrayObtainStyledAttributes.getColor(i10, x1.j.d(context, i11) & 1308622847);
        boolean z10 = getContext().getResources().getBoolean(R$bool.coui_switch_theme_enable);
        this.B0 = z10;
        if (z10) {
            this.f3147o0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingDrawable);
            this.f3148p0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingCheckedBackground);
            this.f3149q0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedLoadingUncheckedBackground);
            this.f3150r0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedCheckedDrawable);
            this.f3151s0 = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUISwitch_themedUncheckedDrawable);
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f3126a1 = ViewConfiguration.get(context).getScaledTouchSlop();
        this.C0 = new Paint(1);
        this.C0.setShadowLayer(8.0f, 0.0f, 4.0f, Color.argb(25, 0, 0, 0));
        new Paint(1);
        this.F0 = context.getResources().getDimensionPixelSize(R$dimen.coui_switch_padding);
        this.f3127b0 = getResources().getString(R$string.switch_on);
        this.f3128c0 = getResources().getString(R$string.switch_off);
        this.d0 = getResources().getString(R$string.switch_loading);
        this.f3155w0 = Math.max((getSwitchMinWidth() - (this.E0 * 2)) - this.D0, 0);
        this.K0 = x1.j.d(context, i11);
        this.L0 = x1.j.d(context, R$attr.couiColorControls);
        this.M0 = isChecked() ? this.K0 : this.L0;
        this.O0 = x1.j.d(context, R$attr.couiColorPressBackground);
        setTrackTintMode(PorterDuff.Mode.SRC);
        Interpolator interpolatorB = k0.a.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.f3133f0 = new AnimatorSet();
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
        objectAnimatorOfFloat4.setInterpolator(new x3.c());
        this.f3133f0.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat4);
        Interpolator interpolatorB2 = k0.a.b(0.3f, 0.0f, 0.1f, 1.0f);
        this.f3135g0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this, "loadingAlpha", 1.0f, 0.0f);
        objectAnimatorOfFloat5.setInterpolator(interpolatorB2);
        objectAnimatorOfFloat5.setDuration(100L);
        this.f3135g0.play(objectAnimatorOfFloat5);
        this.f3137h0 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this, "loadingRotation", 0.0f, 360.0f);
        objectAnimatorOfFloat6.setRepeatCount(-1);
        objectAnimatorOfFloat6.setDuration(800L);
        objectAnimatorOfFloat6.setInterpolator(new x3.c());
        this.f3137h0.play(objectAnimatorOfFloat6);
        h();
        f fVar = new f(6);
        this.f3141j0 = fVar;
        this.f3139i0 = new y3.h(this, fVar);
        y3.i iVar = new y3.i();
        z5.a aVar = b.f7236a.f7235a;
        iVar.b(aVar.f11070b);
        iVar.a(aVar.f11069a);
        this.f3139i0.h(0.1f);
        this.f3139i0.f10778y = iVar;
        Drawable background = getBackground();
        d dVar = new d(getContext());
        this.S0 = dVar;
        Resources resources = getContext().getResources();
        int i12 = R$dimen.bar_radius;
        float dimensionPixelOffset = resources.getDimensionPixelOffset(i12);
        float dimensionPixelOffset2 = getContext().getResources().getDimensionPixelOffset(i12);
        dVar.f6981e = rectF;
        dVar.f6983g = dimensionPixelOffset;
        dVar.f6984h = dimensionPixelOffset2;
        Drawable[] drawableArr = {background == null ? new ColorDrawable(0) : background, this.S0};
        setDefaultFocusHighlightEnabled(false);
        c cVar = new c(drawableArr);
        this.V0 = cVar;
        super.setBackground(cVar);
        h hVar = new h(null, this, "hover", x1.j.d(getContext(), R$attr.couiColorHover));
        this.T0 = hVar;
        hVar.e();
        this.T0.d();
        h hVar2 = new h(null, this, "press", x1.j.d(getContext(), R$attr.couiColorPress));
        this.U0 = hVar2;
        hVar2.e();
        this.U0.d();
        if (ra.i.b() == 1 && !this.B0) {
            setOutlineProvider(new m4.a(this));
            setClipToOutline(true);
            v5.f.a(this);
        }
        if (!this.f3142j1) {
            w4.a.c("COUISwitch", "mIsSupportMaterialEffect is false, return");
            return;
        }
        k5.d dVar2 = new k5.d();
        this.f3134f1 = dVar2;
        k5.c cVar2 = dVar2.f6575c;
        if (cVar2 != null) {
            k5.f fVar2 = cVar2.f6561b;
            fVar2.f6582e = 100.0f;
            fVar2.f6597u = true;
        }
        dVar2.invalidateSelf();
        this.f3134f1.e(getContext(), k5.b.f6547e);
        k5.d dVar3 = this.f3134f1;
        a9.a aVar2 = new a9.a(4, this);
        dVar3.getClass();
        k5.c cVar3 = dVar3.f6575c;
        if (cVar3 != null) {
            cVar3.f6564f = aVar2;
        }
    }
}
