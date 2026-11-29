package com.coui.appcompat.seekbar.core;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.systemui.livealert.classic.source.d;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.A6;
import com.oplus.systemui.plugins.r8.AbstractC0325km;
import com.oplus.systemui.plugins.r8.AbstractC0423o8;
import com.oplus.systemui.plugins.r8.AbstractC0586u4;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.B0;
import com.oplus.systemui.plugins.r8.B2;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0241hl;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.C0265ii;
import com.oplus.systemui.plugins.r8.C0381mm;
import com.oplus.systemui.plugins.r8.C0390n3;
import com.oplus.systemui.plugins.r8.C0409nm;
import com.oplus.systemui.plugins.r8.C0437om;
import com.oplus.systemui.plugins.r8.C0465pm;
import com.oplus.systemui.plugins.r8.C0520rm;
import com.oplus.systemui.plugins.r8.Cb;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.E8;
import com.oplus.systemui.plugins.r8.InterfaceC0121dc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0571th;
import com.oplus.systemui.plugins.r8.Ja;
import com.oplus.systemui.plugins.r8.K8;
import com.oplus.systemui.plugins.r8.Ka;
import com.oplus.systemui.plugins.r8.Kp;
import com.oplus.systemui.plugins.r8.Lp;
import com.oplus.systemui.plugins.r8.Oa;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Q3;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.r8.R4;
import com.oplus.systemui.plugins.r8.R7;
import com.oplus.systemui.plugins.r8.S4;
import com.oplus.systemui.plugins.r8.U4;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Xi;
import com.oplus.systemui.plugins.r8.Y3;
import com.oplus.systemui.plugins.shared.template.section.media.m1;
import defpackage.c;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends b implements InterfaceC0571th {
    public C0265ii M;
    public Ja N;
    public A6 O;
    public Lp P;
    public final C0465pm Q;
    public final InterfaceC0206ge R;
    public float S;
    public C0086c5 T;
    public boolean U;
    public boolean V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        C0465pm c0465pmA = C0465pm.a(500.0d, 30.0d);
        Intrinsics.checkNotNullExpressionValue(c0465pmA, "fromOrigamiTensionAndFriction(...)");
        this.Q = c0465pmA;
        final com.coui.appcompat.seekbar.a view = (com.coui.appcompat.seekbar.a) this;
        this.R = kotlin.a.b(new Function0<C0437om>() { // from class: com.coui.appcompat.seekbar.core.COUISeekBarAdvanced$mFastMoveSpring$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final C0437om invoke() {
                Q3 q3 = new Q3(new B0(Choreographer.getInstance()));
                C0437om c0437om = new C0437om(q3);
                HashMap map = (HashMap) q3.b;
                String str = c0437om.b;
                if (map.containsKey(str)) {
                    throw new IllegalArgumentException("spring is already registered");
                }
                map.put(str, c0437om);
                a aVar = view;
                C0465pm c0465pm = aVar.Q;
                if (c0465pm == null) {
                    throw new IllegalArgumentException("springConfig is required");
                }
                c0437om.a = c0465pm;
                c0437om.h.add(new S4(aVar));
                return c0437om;
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Xi.b, R.attr.couiIntentSeekBarStyle, i);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        try {
            view.getState().R = typedArrayObtainStyledAttributes.getBoolean(8, true);
            view.getState().S = typedArrayObtainStyledAttributes.getBoolean(0, false);
            view.getState().Q = typedArrayObtainStyledAttributes.getBoolean(13, true);
            view.getState().O = typedArrayObtainStyledAttributes.getBoolean(28, false);
            typedArrayObtainStyledAttributes.recycle();
            Intrinsics.checkNotNullParameter(context, "context");
            C0265ii c0265ii = new C0265ii();
            c0265ii.e = 15.0f;
            view.M = c0265ii;
            c0265ii.g = new C0248i0(3, view);
            c0265ii.h = new Vg(7, view);
            Ja ja = new Ja();
            view.N = ja;
            C0241hl state = view.getMState();
            Intrinsics.checkNotNullParameter(state, "state");
            ja.b = state;
            Ja ja2 = view.N;
            if (ja2 != null) {
                Intrinsics.checkNotNullParameter(view, "view");
                ja2.c = view;
            }
            Ja ja3 = view.N;
            if (ja3 != null && ja3.a == null) {
                Pa pa = new Pa(0.0f);
                C0253i5 c0253i5 = new C0253i5();
                c0253i5.a(0.0f);
                c0253i5.b(0.15f);
                C0086c5 c0086c5 = new C0086c5(pa);
                c0086c5.z = c0253i5;
                ja3.a = c0086c5;
                c0086c5.b(new Q4(3, ja3));
            }
            view.O = new A6();
            Intrinsics.checkNotNullParameter(view.getMState(), "state");
            if (view.O != null) {
                Intrinsics.checkNotNullParameter(view, "view");
            }
            A6 a6 = view.O;
            if (a6 != null && a6.a == null) {
                Pa pa2 = new Pa(0.0f);
                C0253i5 c0253i6 = new C0253i5();
                c0253i6.a(0.0f);
                c0253i6.b(0.3f);
                C0086c5 c0086c6 = new C0086c5(pa2);
                c0086c6.z = c0253i6;
                a6.a = c0086c6;
                c0086c6.b(new Q4(2, a6));
            }
            A6 a7 = view.O;
            if (a7 != null) {
                a7.c = new Wg(5, view);
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(context, "context");
            Lp lp = new Lp();
            lp.a = true;
            lp.b = true;
            lp.c = true;
            lp.g = context;
            lp.h = -1;
            lp.k = 100;
            lp.c = VibrateUtils.isLinearMotorVersion(context);
            view.P = lp;
            Intrinsics.checkNotNullParameter(view, "view");
            lp.f = view;
            Lp lp2 = view.P;
            if (lp2 != null) {
                lp2.a = view.getMState().R;
            }
            Lp lp3 = view.P;
            if (lp3 != null) {
                lp3.b = view.getMState().S;
            }
            Lp lp4 = view.P;
            if (lp4 != null) {
                int i2 = view.getMState().c;
                int i3 = view.getMState().b;
                lp4.j = i2;
                lp4.k = i3;
            }
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    private final float getDeformationFlingScale() {
        if (getMState().n > 1.0f) {
            return ((getMState().n - 1.0f) / 5) + 1.0f;
        }
        return getMState().n < 0.0f ? getMState().n / 5 : getMState().n;
    }

    private final C0437om getMFastMoveSpring() {
        Object value = this.R.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C0437om) value;
    }

    private final void setDeformationScale(float f) {
        if (f > 1.0f) {
            f = ((f - 1.0f) * 5) + 1.0f;
        } else if (f < 0.0f) {
            f *= 5;
        }
        getMState().n = AbstractC0594uc.d(f, -1.0f, 2.0f);
        getMState().o = getMState().n;
    }

    private final void setFlingScale(float f) {
        if (getMState().M) {
            getMDeformationRenderer();
            setDeformationScale(f);
            getMDeformationRenderer();
        } else {
            getMState().n = AbstractC0594uc.d(f, 0.0f, 1.0f);
            getMState().o = getMState().n;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003f  */
    @Override // com.coui.appcompat.seekbar.core.b
    public final void A(MotionEvent event) {
        VelocityTracker velocityTracker;
        float mPixPerProgress;
        C0086c5 c0086c5;
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = false;
        if (getMState().T != 2) {
            float mPixPerProgress2 = -1.0f;
            if (this.U) {
                Intrinsics.checkNotNullParameter(event, "event");
                float x = event.getX();
                float seekBarLength = getSeekBarLength();
                if (seekBarLength <= 0.0f || getMPixPerProgress() <= 0.0f) {
                    mPixPerProgress = -1.0f;
                } else {
                    C0241hl state = getState();
                    int i = state.b - state.c;
                    if (i <= 0) {
                        mPixPerProgress = -1.0f;
                    } else {
                        mPixPerProgress = getMPixPerProgress() * ((AbstractC0594uc.d(p(x, seekBarLength), -1.0f, 2.0f) * i) + state.c);
                    }
                }
                if (mPixPerProgress == -1.0f || (c0086c5 = this.T) == null) {
                    return;
                }
                c0086c5.k(mPixPerProgress);
                return;
            }
            if (this.V) {
                this.V = false;
                C0241hl state2 = getState();
                int i2 = state2.b - state2.c;
                if (i2 > 0 && getMPixPerProgress() > 0.0f) {
                    float mPixPerProgress3 = getMPixPerProgress() * ((state2.o * i2) + state2.c);
                    Intrinsics.checkNotNullParameter(event, "event");
                    float x2 = event.getX();
                    float seekBarLength2 = getSeekBarLength();
                    if (seekBarLength2 > 0.0f && getMPixPerProgress() > 0.0f) {
                        C0241hl state3 = getState();
                        int i3 = state3.b - state3.c;
                        if (i3 > 0) {
                            mPixPerProgress2 = getMPixPerProgress() * ((AbstractC0594uc.d(p(x2, seekBarLength2), 0.0f, 1.0f) * i3) + state3.c);
                        }
                    }
                    if (mPixPerProgress2 >= 0.0f && Math.abs(mPixPerProgress2 - mPixPerProgress3) > getMPixPerProgress()) {
                        if (this.T == null) {
                            Pa pa = new Pa(0.0f);
                            C0253i5 c0253i5 = new C0253i5();
                            c0253i5.a(0.0f);
                            c0253i5.b(0.15f);
                            C0086c5 c0086c6 = new C0086c5(pa);
                            c0086c6.z = c0253i5;
                            this.T = c0086c6;
                            c0086c6.b(new Q4(0, this));
                            C0086c5 c0086c7 = this.T;
                            if (c0086c7 != null) {
                                c0086c7.a(new D4(1, this));
                            }
                        }
                        C0086c5 c0086c8 = this.T;
                        if (c0086c8 == null) {
                            return;
                        }
                        if (c0086c8.i) {
                            c0086c8.c();
                        }
                        this.U = true;
                        c0086c8.j(mPixPerProgress3);
                        c0086c8.k(mPixPerProgress2);
                        return;
                    }
                }
            }
        }
        super.A(event);
        E();
        Ja ja = this.N;
        if (ja != null) {
            float f = getMState().n;
            C0086c5 c0086c9 = ja.a;
            if (c0086c9 != null) {
                c0086c9.k(f * 1000);
            }
        }
        C0265ii c0265ii = this.M;
        if (c0265ii == null || (velocityTracker = c0265ii.d) == null) {
            return;
        }
        velocityTracker.computeCurrentVelocity(100);
        float xVelocity = velocityTracker.getXVelocity();
        C0437om mFastMoveSpring = getMFastMoveSpring();
        if (mFastMoveSpring.c.a == mFastMoveSpring.f) {
            int i4 = getMState().b - getMState().c;
            float f2 = getMState().a;
            float f3 = i4;
            if (f2 <= 0.95f * f3 && f2 >= f3 * 0.05f) {
                z = true;
            }
            if (xVelocity >= 95.0f && z) {
                mFastMoveSpring.b(1.0d);
            } else if (xVelocity > -95.0f || !z) {
                mFastMoveSpring.b(0.0d);
            } else {
                mFastMoveSpring.b(-1.0d);
            }
        }
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void B(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.B(event);
        E();
        Ja ja = this.N;
        if (ja != null) {
            float f = getMState().n;
            C0086c5 c0086c5 = ja.a;
            if (c0086c5 != null) {
                c0086c5.k(f * 1000);
            }
        }
    }

    public final void E() {
        VelocityTracker velocityTracker;
        C0265ii c0265ii = this.M;
        if (c0265ii == null || (velocityTracker = c0265ii.d) == null) {
            return;
        }
        velocityTracker.computeCurrentVelocity(1000, 8000.0f);
        float xVelocity = velocityTracker.getXVelocity();
        if (!getMState().O) {
            if (getMState().H) {
                if (getMState().n < 1.0f || getMState().N || xVelocity >= 0.0f) {
                    return;
                }
                K();
                return;
            }
            if (getMState().n < 1.0f || getMState().N || xVelocity <= 0.0f) {
                return;
            }
            K();
            return;
        }
        if (getMState().H) {
            if (getMState().n <= 0.0f && !getMState().N && xVelocity > 0.0f) {
                K();
                return;
            } else {
                if (getMState().n < 1.0f || getMState().N || xVelocity >= 0.0f) {
                    return;
                }
                K();
                return;
            }
        }
        if (getMState().n <= 0.0f && !getMState().N && xVelocity < 0.0f) {
            K();
        } else {
            if (getMState().n < 1.0f || getMState().N || xVelocity <= 0.0f) {
                return;
            }
            K();
        }
    }

    public final void F(float f, float f2) {
        U4 mOnSeekBarChangeListener;
        float seekBarLength = getSeekBarLength();
        if (seekBarLength <= 0.0f) {
            return;
        }
        float f3 = getMState().n;
        float f4 = getMState().H ? (seekBarLength - f) / seekBarLength : f / seekBarLength;
        float fM = m();
        boolean z = fM > 0.0f && f4 < fM;
        if (z) {
            f4 = fM;
        }
        setFlingScale(f4);
        Math.abs(f2);
        float f5 = getMState().n;
        if (getMState().O) {
            if (f5 >= 1.0f && !getMState().N && f3 < 1.0f) {
                K();
            } else if (f5 <= 0.0f && !getMState().N && f3 > 0.0f) {
                K();
            }
        } else if (f5 >= 1.0f && !getMState().N && f3 < 1.0f) {
            K();
        }
        int i = i(AbstractC0594uc.z((getMState().b - getMState().c) * getMState().n) + getMState().c);
        int mInternalProgress = getMInternalProgress();
        int i2 = getMState().a;
        setMInternalProgress(i);
        C0241hl mState = getMState();
        C0241hl c0241hl = this.g;
        mState.a = AbstractC0594uc.e(i, c0241hl.d, c0241hl.b);
        y(getMState().a);
        if (mInternalProgress != getMInternalProgress()) {
            setMLastX(f + getStart());
            if (i2 != getMState().a && (mOnSeekBarChangeListener = getMOnSeekBarChangeListener()) != null) {
                ((m1) mOnSeekBarChangeListener).a(this, getMState().a);
            }
        }
        invalidate();
        if (z) {
            L();
        }
    }

    public final void G() {
        Context context;
        int i;
        int i2;
        int i3;
        Lp lp = this.P;
        if (lp == null || !getMState().R) {
            return;
        }
        lp.i = getMState().I;
        int i4 = getMState().c;
        int i5 = getMState().b;
        lp.j = i4;
        lp.k = i5;
        int i6 = getMState().a;
        if (lp.a && lp.h != i6) {
            lp.h = i6;
            if (lp.c && lp.b && (context = lp.g) != null) {
                if (lp.d == null) {
                    LinearmotorVibrator linearMotorVibrator = VibrateUtils.getLinearMotorVibrator(context);
                    lp.d = linearMotorVibrator;
                    lp.c = linearMotorVibrator != null;
                }
                LinearmotorVibrator linearmotorVibrator = lp.d;
                if (linearmotorVibrator == null) {
                    linearmotorVibrator = null;
                }
                LinearmotorVibrator linearmotorVibrator2 = linearmotorVibrator;
                if (linearmotorVibrator2 != null && (i3 = (i = lp.k) - (i2 = lp.j)) > 0) {
                    int i7 = i6 - i2;
                    try {
                        if (i6 == i || i6 == i2) {
                            VibrateUtils.setLinearMotorVibratorStrength(linearmotorVibrator2, VibrateUtils.TYPE_STEPABLE_EDGE, i7, i3, VibrateUtils.STRENGTH_MIN_EDGE, 1200);
                            return;
                        }
                        if (lp.i) {
                            if (lp.e == null) {
                                lp.e = Executors.newSingleThreadExecutor();
                            }
                            ExecutorService executorService = lp.e;
                            if (executorService != null) {
                                executorService.execute(new Kp(lp, linearmotorVibrator2, i7, i3));
                                return;
                            }
                            return;
                        }
                        return;
                    } catch (Exception unused) {
                    }
                }
            }
            com.coui.appcompat.seekbar.a aVar = lp.f;
            if (aVar == null) {
                return;
            }
            try {
                if (i6 != lp.k && i6 != lp.j) {
                    if (lp.i) {
                        if (lp.e == null) {
                            lp.e = Executors.newSingleThreadExecutor();
                        }
                        ExecutorService executorService2 = lp.e;
                        if (executorService2 != null) {
                            executorService2.execute(new d(13, lp, aVar));
                            return;
                        }
                        return;
                    }
                    return;
                }
                aVar.performHapticFeedback(306, 0);
            } catch (Exception unused2) {
            }
        }
    }

    public void H() {
        InterfaceC0121dc mAnimationHandler;
        if (!getMState().K || getMAnimationHandler() == null) {
            return;
        }
        C0241hl mState = getMState();
        if (mState.t == mState.s || (mAnimationHandler = getMAnimationHandler()) == null) {
            return;
        }
        ((R7) mAnimationHandler).m(false);
    }

    public final float I() {
        float seekBarLength = getSeekBarLength();
        C0241hl state = getState();
        if (seekBarLength <= 0.0f) {
            return getWidth();
        }
        return state.H ? (getWidth() - getEnd()) - state.E : getProgressStart() + seekBarLength;
    }

    public final float J() {
        float seekBarLength = getSeekBarLength();
        C0241hl state = getState();
        if (seekBarLength <= 0.0f) {
            return 0.0f;
        }
        return state.H ? ((getWidth() - getEnd()) - state.E) - seekBarLength : getProgressStart();
    }

    public final void K() {
        getMState().N = true;
        invalidate();
    }

    public final void L() {
        C0265ii c0265ii = this.M;
        if (c0265ii != null) {
            K8 k8 = c0265ii.a;
            Ka ka = c0265ii.b;
            if (k8 == null || ka == null) {
                return;
            }
            ka.i();
            AbstractC0586u4.d("PhysicsAnimationHandler", "stopPhysicsMove: stopped");
        }
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0571th
    public final String a() {
        return getClass().getSimpleName().concat("(spotlight=false)");
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0571th
    public final void b(int i) {
    }

    @Override // com.coui.appcompat.seekbar.core.b, android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        isEnabled();
        return super.dispatchTouchEvent(event);
    }

    public final A6 getMClickAnimHandler() {
        return this.O;
    }

    public final float getMFastMoveScaleOffsetX() {
        return this.S;
    }

    public final Ja getMFlexibleFollowHandHandler() {
        return this.N;
    }

    public final Cb getMGlitterRenderer() {
        return null;
    }

    public final C0265ii getMPhysicsHandler() {
        return this.M;
    }

    public final AbstractC0325km getMSpotLightRenderer() {
        return null;
    }

    public final Lp getMVibrationHandler() {
        return this.P;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004a  */
    @Override // com.coui.appcompat.seekbar.core.b
    public final void j(MotionEvent event) {
        float xVelocity;
        float deformationFlingScale;
        C0086c5 c0086c5;
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(event, "event");
        H();
        getMFastMoveSpring().b(0.0d);
        if (getMState().I) {
            getMState().I = false;
            setMStartDragging(false);
            C0265ii c0265ii = this.M;
            if (c0265ii == null || !getMState().Q || (velocityTracker = c0265ii.d) == null) {
                xVelocity = 0.0f;
            } else {
                velocityTracker.computeCurrentVelocity(1000, 8000.0f);
                xVelocity = velocityTracker.getXVelocity();
                if (Math.abs(xVelocity) < 100.0f) {
                    xVelocity = 0.0f;
                }
            }
            if (!getMState().Q || c0265ii == null || Math.abs(xVelocity) < 100.0f) {
                float f = getMState().n;
                if (0.0f <= f && f <= 1.0f) {
                    x(true, true);
                }
                C0265ii c0265ii2 = this.M;
                if (c0265ii2 != null && getMState().M && (getMState().n > 1.0f || getMState().n < 0.0f)) {
                    float seekBarLength = getSeekBarLength();
                    int i = getMState().b - getMState().c;
                    float f2 = i > 0 ? seekBarLength / i : 0.0f;
                    float deformationFlingScale2 = getDeformationFlingScale();
                    float f3 = getMState().H ? (getMState().b - (deformationFlingScale2 * i)) * f2 : deformationFlingScale2 * i * f2;
                    A6 a6 = this.O;
                    if (a6 != null) {
                        a6.a();
                    }
                    K8 k8 = c0265ii2.a;
                    Ka ka = c0265ii2.b;
                    Oa oa = c0265ii2.c;
                    if (k8 == null || ka == null || oa == null) {
                        AbstractC0586u4.d("PhysicsAnimationHandler", "startFling: animator not initialized");
                    } else {
                        oa.a = f3;
                        oa.b = true;
                        ka.h();
                        AbstractC0586u4.d("PhysicsAnimationHandler", "startFling: startValue=" + f3 + ", velocity=0");
                    }
                }
            } else {
                C0265ii c0265ii3 = this.M;
                if (c0265ii3 != null) {
                    A6 a7 = this.O;
                    if (a7 != null) {
                        a7.a();
                    }
                    Ja ja = this.N;
                    if (ja != null && (c0086c5 = ja.a) != null && c0086c5.i) {
                        c0086c5.c();
                    }
                    float seekBarLength2 = getSeekBarLength();
                    int i2 = getMState().b - getMState().c;
                    float f4 = i2 > 0 ? seekBarLength2 / i2 : 0.0f;
                    if (getMState().H) {
                        deformationFlingScale = getMState().M ? (getMState().b - (getDeformationFlingScale() * i2)) * f4 : ((getMState().b - getMState().a) + getMState().c) * f4;
                    } else {
                        deformationFlingScale = getMState().M ? getDeformationFlingScale() * i2 * f4 : (getMState().a - getMState().c) * f4;
                    }
                    K8 k9 = c0265ii3.a;
                    Ka ka2 = c0265ii3.b;
                    Oa oa2 = c0265ii3.c;
                    if (k9 == null || ka2 == null || oa2 == null) {
                        AbstractC0586u4.d("PhysicsAnimationHandler", "startFling: animator not initialized");
                    } else {
                        oa2.a = deformationFlingScale;
                        oa2.b = true;
                        c cVar = ka2.h.e;
                        float f5 = AbstractC0423o8.Y0;
                        cVar.b = xVelocity / f5;
                        cVar.c = 0.0f / f5;
                        ka2.h();
                        AbstractC0586u4.d("PhysicsAnimationHandler", "startFling: startValue=" + deformationFlingScale + ", velocity=" + xVelocity);
                    }
                }
            }
            setPressed(false);
        }
        C0265ii c0265ii4 = this.M;
        if (c0265ii4 != null) {
            VelocityTracker velocityTracker2 = c0265ii4.d;
            if (velocityTracker2 != null) {
                velocityTracker2.recycle();
            }
            c0265ii4.d = null;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.b, android.widget.ProgressBar, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.coui.appcompat.a.a(this);
    }

    @Override // com.coui.appcompat.seekbar.core.b, android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        ExecutorService executorService;
        C0086c5 c0086c5;
        com.coui.appcompat.a.e(this);
        L();
        C0437om mFastMoveSpring = getMFastMoveSpring();
        C0381mm c0381mm = mFastMoveSpring.c;
        double d = c0381mm.a;
        mFastMoveSpring.f = d;
        mFastMoveSpring.e.a = d;
        c0381mm.b = 0.0d;
        C0086c5 c0086c6 = this.T;
        if (c0086c6 != null && c0086c6.i) {
            c0086c6.c();
        }
        this.U = false;
        A6 a6 = this.O;
        if (a6 != null) {
            a6.a();
        }
        Ja ja = this.N;
        if (ja != null && (c0086c5 = ja.a) != null && c0086c5.i) {
            c0086c5.c();
        }
        getMDeformationRenderer();
        Lp lp = this.P;
        if (lp != null && (executorService = lp.e) != null) {
            executorService.shutdown();
            lp.e = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.coui.appcompat.seekbar.core.b, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        B2 b2;
        C0520rm c0520rm;
        super.onLayout(z, i, i2, i3, i4);
        C0265ii c0265ii = this.M;
        if (c0265ii != null) {
            int seekBarLength = (int) getSeekBarLength();
            c0265ii.f = seekBarLength;
            Ka ka = c0265ii.b;
            if (ka != null && seekBarLength > 0) {
                float f = seekBarLength;
                RectF rectF = new RectF(0.0f, 0.0f, f, f);
                if (!rectF.isEmpty()) {
                    RectF rectF2 = ka.k;
                    rectF2.set(rectF);
                    C0390n3 c0390n3 = ka.h;
                    if (c0390n3 != null) {
                        c0390n3.a(rectF2);
                        ka.h.c(ka);
                    }
                }
                AbstractC0586u4.d("PhysicsAnimationHandler", "updateBehavior: setActiveFrame=" + c0265ii.f);
            }
            if (!getMState().Q || seekBarLength <= 0) {
                return;
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            if (c0265ii.a != null) {
                return;
            }
            c0265ii.a = new K8(context);
            Oa oa = new Oa();
            int i5 = 0;
            oa.b = false;
            oa.c = 0.0f;
            c0265ii.c = oa;
            AbstractC0586u4.d("PhysicsAnimationHandler", "initPhysicsAnimator: setActiveFrame=" + c0265ii.f);
            Ka ka2 = new Ka((float) c0265ii.f);
            Oa oa2 = new Oa[]{c0265ii.c}[0];
            if (ka2.e == null) {
                ka2.e = new HashMap(1);
            }
            if (ka2.d == null) {
                ka2.d = oa2;
                ka2.l();
            }
            HashMap map = ka2.e;
            oa2.getClass();
            map.put("floatValue", oa2);
            float f2 = ka2.a;
            if (f2 >= 1.0f) {
                f2 = 1.0f;
            }
            ka2.a = f2;
            if (ka2.h != null && ka2.e()) {
                C0390n3 c0390n4 = ka2.h;
                if (c0390n4.m == 50.0f) {
                    c0390n4.m = 2.8f;
                }
            }
            C0520rm c0520rm2 = ka2.i;
            if (c0520rm2 != null) {
                c0520rm2.d = 2.8f;
                c0520rm2.e = 1.0f;
                C0409nm c0409nm = ka2.j;
                if (c0409nm != null) {
                    c0409nm.f = 2.8f;
                    c0409nm.g = 1.0f;
                }
            }
            ka2.l();
            c0265ii.b = ka2;
            ka2.t = c0265ii.e;
            K8 k8 = c0265ii.a;
            if (k8 != null) {
                ka2.f = k8;
                ka2.l();
                C0390n3 c0390n5 = (C0390n3) ka2.f.h;
                if (ka2.e() && (c0520rm = ka2.i) != null) {
                    c0520rm.a = c0390n5;
                    c0390n5.l = true;
                }
                while (true) {
                    b2 = (B2) k8.c;
                    if (i5 >= b2.d) {
                        break;
                    }
                    i5++;
                }
                b2.add(ka2);
            }
            K8 k9 = c0265ii.a;
            if (k9 != null) {
                Ka ka3 = c0265ii.b;
                if (((HashMap) k9.d) == null) {
                    k9.d = new HashMap(1);
                }
                ((HashMap) k9.d).put(ka3, c0265ii);
            }
            K8 k10 = c0265ii.a;
            if (k10 != null) {
                Ka ka4 = c0265ii.b;
                if (((HashMap) k10.e) == null) {
                    k10.e = new HashMap(1);
                }
                ((HashMap) k10.e).put(ka4, c0265ii);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:126:0x028d  */
    /* JADX WARN: Code duplicated, block: B:128:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:85:0x016f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0175  */
    /* JADX WARN: Code duplicated, block: B:90:0x0184  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v17, types: [com.oplus.systemui.plugins.r8.R4, com.oplus.systemui.plugins.r8.Y3, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.coui.appcompat.seekbar.core.b, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        C0086c5 c0086c5;
        A6 a6;
        Ja ja;
        Lp lp;
        float x;
        float x2;
        float seekBarLength;
        final Ref.IntRef intRef;
        float f;
        A6 a7;
        U4 mOnSeekBarChangeListener;
        ExecutorService executorService;
        C0086c5 c0086c6;
        float x3;
        float fJ;
        float seekBarLength2;
        C0241hl state;
        int i;
        int i2;
        U4 mOnSeekBarChangeListener2;
        C0265ii c0265ii;
        VelocityTracker velocityTracker;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!isEnabled()) {
            return super.onTouchEvent(event);
        }
        if (getMState().Q && event.getAction() == 2 && (c0265ii = this.M) != null && (velocityTracker = c0265ii.d) != null) {
            velocityTracker.addMovement(event);
        }
        int action = event.getAction();
        if (action == 0) {
            this.V = getMState().T != 2;
            C0086c5 c0086c7 = this.T;
            if (c0086c7 != null && c0086c7.i) {
                c0086c7.c();
            }
            this.U = false;
        } else if (action == 1) {
            if (this.U) {
                Intrinsics.checkNotNullParameter(event, "event");
                x3 = event.getX();
                if (getSeekBarLength() <= 0.0f) {
                    fJ = J();
                    float fI = I();
                    if (x3 >= fJ || x3 > fI) {
                        x3 = AbstractC0594uc.d(x3, J(), I());
                    }
                } else if (x3 >= 0.0f || x3 > getWidth()) {
                    x3 = AbstractC0594uc.d(x3, J(), I());
                }
                seekBarLength2 = getSeekBarLength();
                if (seekBarLength2 > 0.0f) {
                    getProgressStart();
                    state = getState();
                    i = state.b - state.c;
                    if (i > 0) {
                        i2 = state.a;
                        t(p(x3, seekBarLength2));
                        int i3 = i(AbstractC0594uc.z((state.n * i) + state.c));
                        setMInternalProgress(i3);
                        C0241hl c0241hl = this.g;
                        state.a = AbstractC0594uc.e(i3, c0241hl.d, c0241hl.b);
                        state.o = AbstractC0594uc.d(state.n, m(), 1.0f);
                        y(state.a);
                        if (i2 != state.a && (mOnSeekBarChangeListener2 = getMOnSeekBarChangeListener()) != null) {
                            ((m1) mOnSeekBarChangeListener2).a(this, state.a);
                        }
                        setMLastX(x3);
                    }
                }
            }
            c0086c5 = this.T;
            if (c0086c5 != null && c0086c5.i) {
                c0086c5.c();
            }
            this.U = false;
            this.V = false;
            a6 = this.O;
            if (a6 != null) {
                a6.a();
            }
            ja = this.N;
            if (ja != null && (c0086c6 = ja.a) != null && c0086c6.i) {
                c0086c6.c();
            }
            lp = this.P;
            if (lp != null) {
                executorService = lp.e;
                if (executorService instanceof ThreadPoolExecutor) {
                    ((ThreadPoolExecutor) executorService).getQueue().clear();
                }
            }
            if (!getMStartDragging()) {
                r();
                j(event);
                getMState().I = false;
                if (isEnabled() && getMState().T != 2) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    x = event.getX();
                    float y = event.getY();
                    if (x >= 0.0f && x <= getWidth() && y >= getPaddingTop() && y <= getHeight() - getPaddingBottom() && event.getAction() == 1) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(event, "event");
                        x2 = event.getX();
                        seekBarLength = getSeekBarLength();
                        if (seekBarLength > 0.0f) {
                            getProgressStart();
                            float fD = AbstractC0594uc.d(p(x2, seekBarLength), m(), 1.0f);
                            int i4 = getMState().b - getMState().c;
                            intRef = new Ref.IntRef();
                            float f2 = i4;
                            int iZ = AbstractC0594uc.z((fD * f2) + getMState().c);
                            intRef.element = iZ;
                            int iE = AbstractC0594uc.e(iZ, this.g.d, getMState().b);
                            intRef.element = iE;
                            f = (iE - getMState().c) / f2;
                            float f3 = getMState().n;
                            a7 = this.O;
                            if (a7 != null || a7.a == null || getMPixPerProgress() <= 0.0f) {
                                getMState().n = f;
                                getMState().o = f;
                                C0241hl mState = getMState();
                                int i5 = intRef.element;
                                mState.a = i5;
                                y(i5);
                                mOnSeekBarChangeListener = getMOnSeekBarChangeListener();
                                if (mOnSeekBarChangeListener != null) {
                                    ((m1) mOnSeekBarChangeListener).a(this, intRef.element);
                                }
                            } else {
                                float f4 = (f3 * f2) + getMState().c;
                                ?? listener = new Y3() { // from class: com.oplus.systemui.plugins.r8.R4
                                    @Override // com.oplus.systemui.plugins.r8.Y3
                                    public final void a(AbstractC0029a4 abstractC0029a4, boolean z, float f5, float f6) {
                                        U4 mOnSeekBarChangeListener3;
                                        com.coui.appcompat.seekbar.core.a this$0 = this.a;
                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                        Ref.IntRef targetProgress = intRef;
                                        Intrinsics.checkNotNullParameter(targetProgress, "$targetProgress");
                                        if (!z && (mOnSeekBarChangeListener3 = this$0.getMOnSeekBarChangeListener()) != null) {
                                            ((com.oplus.systemui.plugins.shared.template.section.media.m1) mOnSeekBarChangeListener3).a(this$0, targetProgress.element);
                                        }
                                        this$0.x(true, true);
                                        this$0.invalidate();
                                    }
                                };
                                a7.a();
                                Intrinsics.checkNotNullParameter(listener, "listener");
                                C0086c5 c0086c8 = a7.a;
                                if (c0086c8 != 0) {
                                    R4 r4 = a7.b;
                                    if (r4 != null) {
                                        c0086c8.f(r4);
                                    }
                                    c0086c8.a(listener);
                                    a7.b = listener;
                                }
                                w(true, true);
                                float mPixPerProgress = getMPixPerProgress() * f4;
                                float mPixPerProgress2 = getMPixPerProgress() * intRef.element;
                                C0086c5 c0086c9 = a7.a;
                                if (c0086c9 != null) {
                                    c0086c9.d = mPixPerProgress;
                                    c0086c9.e = true;
                                }
                                if (c0086c9 != null) {
                                    c0086c9.k(mPixPerProgress2);
                                }
                            }
                        }
                    }
                }
                invalidate();
                return true;
            }
        } else if (action == 2) {
            if (getMState().I) {
                G();
            }
            if (!getMStartDragging() && Math.abs(event.getX() - getMTouchDownX()) > getMTouchSlop()) {
                A6 a8 = this.O;
                if (a8 != null) {
                    a8.a();
                }
                L();
                Ja ja2 = this.N;
                if (ja2 != null) {
                    float fA = getMState().b - getMState().c > 0 ? getMState().a(getProgress()) : getMState().n;
                    C0086c5 c0086c10 = ja2.a;
                    if (c0086c10 != null) {
                        c0086c10.d = fA * 1000;
                        c0086c10.e = true;
                    }
                }
            }
        } else if (action == 3) {
            if (this.U) {
                Intrinsics.checkNotNullParameter(event, "event");
                x3 = event.getX();
                if (getSeekBarLength() <= 0.0f) {
                    fJ = J();
                    float fI2 = I();
                    if (x3 >= fJ) {
                        x3 = AbstractC0594uc.d(x3, J(), I());
                    } else {
                        x3 = AbstractC0594uc.d(x3, J(), I());
                    }
                } else if (x3 >= 0.0f) {
                    x3 = AbstractC0594uc.d(x3, J(), I());
                } else {
                    x3 = AbstractC0594uc.d(x3, J(), I());
                }
                seekBarLength2 = getSeekBarLength();
                if (seekBarLength2 > 0.0f) {
                    getProgressStart();
                    state = getState();
                    i = state.b - state.c;
                    if (i > 0) {
                        i2 = state.a;
                        t(p(x3, seekBarLength2));
                        int i6 = i(AbstractC0594uc.z((state.n * i) + state.c));
                        setMInternalProgress(i6);
                        C0241hl c0241hl2 = this.g;
                        state.a = AbstractC0594uc.e(i6, c0241hl2.d, c0241hl2.b);
                        state.o = AbstractC0594uc.d(state.n, m(), 1.0f);
                        y(state.a);
                        if (i2 != state.a) {
                            ((m1) mOnSeekBarChangeListener2).a(this, state.a);
                        }
                        setMLastX(x3);
                    }
                }
            }
            c0086c5 = this.T;
            if (c0086c5 != null) {
                c0086c5.c();
            }
            this.U = false;
            this.V = false;
            a6 = this.O;
            if (a6 != null) {
                a6.a();
            }
            ja = this.N;
            if (ja != null) {
                c0086c6.c();
            }
            lp = this.P;
            if (lp != null) {
                executorService = lp.e;
                if (executorService instanceof ThreadPoolExecutor) {
                    ((ThreadPoolExecutor) executorService).getQueue().clear();
                }
            }
            if (!getMStartDragging()) {
                r();
                j(event);
                getMState().I = false;
                if (isEnabled()) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    x = event.getX();
                    float y2 = event.getY();
                    if (x >= 0.0f) {
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(event, "event");
                        x2 = event.getX();
                        seekBarLength = getSeekBarLength();
                        if (seekBarLength > 0.0f) {
                            getProgressStart();
                            float fD2 = AbstractC0594uc.d(p(x2, seekBarLength), m(), 1.0f);
                            int i7 = getMState().b - getMState().c;
                            intRef = new Ref.IntRef();
                            float f5 = i7;
                            int iZ2 = AbstractC0594uc.z((fD2 * f5) + getMState().c);
                            intRef.element = iZ2;
                            int iE2 = AbstractC0594uc.e(iZ2, this.g.d, getMState().b);
                            intRef.element = iE2;
                            f = (iE2 - getMState().c) / f5;
                            float f6 = getMState().n;
                            a7 = this.O;
                            if (a7 != null) {
                                getMState().n = f;
                                getMState().o = f;
                                C0241hl mState2 = getMState();
                                int i8 = intRef.element;
                                mState2.a = i8;
                                y(i8);
                                mOnSeekBarChangeListener = getMOnSeekBarChangeListener();
                                if (mOnSeekBarChangeListener != null) {
                                    ((m1) mOnSeekBarChangeListener).a(this, intRef.element);
                                }
                            } else {
                                getMState().n = f;
                                getMState().o = f;
                                C0241hl mState3 = getMState();
                                int i9 = intRef.element;
                                mState3.a = i9;
                                y(i9);
                                mOnSeekBarChangeListener = getMOnSeekBarChangeListener();
                                if (mOnSeekBarChangeListener != null) {
                                    ((m1) mOnSeekBarChangeListener).a(this, intRef.element);
                                }
                            }
                        }
                    }
                }
                invalidate();
                return true;
            }
        }
        return super.onTouchEvent(event);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0033  */
    @Override // com.coui.appcompat.seekbar.core.b
    public final void q() {
        float seekBarLength = getSeekBarLength();
        if (seekBarLength > 0.0f) {
            C0241hl c0241hl = this.g;
            int i = c0241hl.b - c0241hl.c;
            if (i > 0) {
                this.h = seekBarLength / i;
                float fA = c0241hl.a(c0241hl.a);
                if (Math.abs(this.g.n - fA) > 0.001f) {
                    C0241hl c0241hl2 = this.g;
                    c0241hl2.n = fA;
                    c0241hl2.o = fA;
                }
            } else {
                this.h = 0.0f;
            }
        } else {
            this.h = 0.0f;
        }
        if (this.O != null) {
            getMPixPerProgress();
        }
    }

    public void setDeformedParams(E8 e8) {
        getMDeformationRenderer();
    }

    public void setEnableAdaptiveVibrator(boolean z) {
        getMState().S = z;
        Lp lp = this.P;
        if (lp != null) {
            lp.b = z;
        }
    }

    public void setEnableVibrator(boolean z) {
        getMState().R = z;
        Lp lp = this.P;
        if (lp != null) {
            lp.a = z;
        }
    }

    public void setFlingLinearDamping(float f) {
        C0265ii c0265ii;
        Ka ka;
        if (!getMState().Q || (c0265ii = this.M) == null || c0265ii == null) {
            return;
        }
        c0265ii.e = f;
        if (c0265ii.a == null || (ka = c0265ii.b) == null) {
            return;
        }
        ka.t = f;
    }

    public final void setMClickAnimHandler(A6 a6) {
        this.O = a6;
    }

    public final void setMFastMoveScaleOffsetX(float f) {
        this.S = f;
    }

    public final void setMFlexibleFollowHandHandler(Ja ja) {
        this.N = ja;
    }

    public final void setMGlitterRenderer(Cb cb) {
    }

    public final void setMPhysicsHandler(C0265ii c0265ii) {
        this.M = c0265ii;
    }

    public final void setMSpotLightRenderer(AbstractC0325km abstractC0325km) {
    }

    public final void setMVibrationHandler(Lp lp) {
        this.P = lp;
    }

    public void setMaxHeightDeformed(float f) {
        getMDeformationRenderer();
    }

    public void setMaxMovingDistance(int i) {
        getMDeformationRenderer();
    }

    public void setMaxWidthDeformed(float f) {
        getMDeformationRenderer();
    }

    public void setPhysicalEnabled(boolean z) {
        getMState().Q = z;
    }

    public void setStartFromMiddle(boolean z) {
        getMState().O = z;
        invalidate();
    }

    public void setSupportDeformation(boolean z) {
        getMState().M = z;
    }
}
