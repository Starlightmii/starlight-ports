package com.coui.appcompat.seekbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.coui.appcompat.seekbar.core.b;
import com.coui.appcompat.seekbar.effect.ConicLightEffectRenderer$ConicLightMode;
import com.coui.appcompat.seekbar.effect.LoadingEffectRenderer$LoadingMode;
import com.oplus.graphics.OplusCanvas;
import com.oplus.graphics.OplusPathAdapter;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0183fj;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0447p4;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import com.oplus.systemui.plugins.r8.AbstractC0614v4;
import com.oplus.systemui.plugins.r8.C0086c5;
import com.oplus.systemui.plugins.r8.C0108d;
import com.oplus.systemui.plugins.r8.C0241hl;
import com.oplus.systemui.plugins.r8.C0248i0;
import com.oplus.systemui.plugins.r8.C0253i5;
import com.oplus.systemui.plugins.r8.C0334l3;
import com.oplus.systemui.plugins.r8.C0366m7;
import com.oplus.systemui.plugins.r8.C0419o4;
import com.oplus.systemui.plugins.r8.C0493qm;
import com.oplus.systemui.plugins.r8.C0559t5;
import com.oplus.systemui.plugins.r8.C0587u5;
import com.oplus.systemui.plugins.r8.C0615v5;
import com.oplus.systemui.plugins.r8.C0730z8;
import com.oplus.systemui.plugins.r8.Cn;
import com.oplus.systemui.plugins.r8.D4;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.G0;
import com.oplus.systemui.plugins.r8.G4;
import com.oplus.systemui.plugins.r8.InterfaceC0121dc;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.InterfaceC0224h4;
import com.oplus.systemui.plugins.r8.InterfaceC0363m4;
import com.oplus.systemui.plugins.r8.InterfaceC0371mc;
import com.oplus.systemui.plugins.r8.InterfaceC0391n4;
import com.oplus.systemui.plugins.r8.InterfaceC0455pc;
import com.oplus.systemui.plugins.r8.InterfaceC0566tc;
import com.oplus.systemui.plugins.r8.Le;
import com.oplus.systemui.plugins.r8.Ne;
import com.oplus.systemui.plugins.r8.Oe;
import com.oplus.systemui.plugins.r8.P3;
import com.oplus.systemui.plugins.r8.Pa;
import com.oplus.systemui.plugins.r8.Pe;
import com.oplus.systemui.plugins.r8.Q4;
import com.oplus.systemui.plugins.r8.R7;
import com.oplus.systemui.plugins.r8.Sc;
import com.oplus.systemui.plugins.r8.U4;
import com.oplus.systemui.plugins.r8.Vg;
import com.oplus.systemui.plugins.r8.W4;
import com.oplus.systemui.plugins.r8.Wg;
import com.oplus.systemui.plugins.r8.Xi;
import com.oplus.systemui.plugins.r8.Xn;
import com.oplus.systemui.plugins.r8.fr;
import com.oplus.systemui.plugins.shared.template.component.media.view.DirectionAwareSeekBar;
import com.oplus.systemui.plugins.shared.template.section.media.l1;
import com.oplus.systemui.plugins.shared.template.section.media.m1;
import com.oplus.systemui.plugins.shared.template.section.media.s1;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import com.oplus.view.material.OplusMaterialBaseParams;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialUtil;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends com.coui.appcompat.seekbar.core.a {
    public final Path W;
    public final int a0;
    public final int b0;
    public boolean c0;
    public PlaybackState d0;
    public COUIIntentSeekBar$VisualState e0;
    public boolean f0;
    public final Pe g0;
    public final R7 h0;
    public final InterfaceC0206ge i0;
    public final Vg j0;
    public IntentSeekBarSize k0;
    public boolean l0;
    public final Integer m0;
    public Integer n0;
    public final Integer o0;
    public boolean p0;
    public int q0;
    public int r0;
    public final C0366m7 s0;
    public Wg t0;
    public final C0334l3 u0;
    public final Xn v0;
    public final Le w0;
    public InterfaceC0363m4 x0;
    public final int[] y0;
    public int z0;

    /* JADX WARN: Illegal instructions before constructor call */
    public a(Context context, AttributeSet attributeSet) {
        boolean z;
        int i;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        ColorStateList colorStateList3;
        if (context != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(AbstractC0183fj.d);
            z = typedArrayObtainStyledAttributes.getBoolean(2, false);
            typedArrayObtainStyledAttributes.recycle();
        } else {
            z = false;
        }
        int i2 = z ? R.style.COUIIntentSeekBar_Dark : R.style.COUIIntentSeekBar;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, i2);
        this.W = new Path();
        this.a0 = R.attr.couiColorLabelQuaternary;
        this.b0 = R.attr.couiColorLabelPrimary;
        this.c0 = true;
        PlaybackState playbackState = PlaybackState.b;
        this.d0 = playbackState;
        this.e0 = COUIIntentSeekBar$VisualState.b;
        final DirectionAwareSeekBar directionAwareSeekBar = (DirectionAwareSeekBar) this;
        this.i0 = kotlin.a.b(new Function0<Cn>() { // from class: com.coui.appcompat.seekbar.COUIIntentSeekBar$mThumbStateHandler$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Cn invoke() {
                return new Cn(directionAwareSeekBar.getState(), directionAwareSeekBar.j0);
            }
        });
        this.j0 = new Vg(6, directionAwareSeekBar);
        IntentSeekBarSize intentSeekBarSize = IntentSeekBarSize.c;
        this.k0 = intentSeekBarSize;
        this.l0 = true;
        this.q0 = -1;
        this.r0 = -493674;
        this.w0 = new Le(new C0248i0(2, directionAwareSeekBar));
        this.y0 = new int[3];
        this.z0 = Integer.MIN_VALUE;
        setInvalidatePixelThreshold(1.0f);
        this.h0 = new R7(6);
        C0366m7 c0366m7 = new C0366m7(this);
        this.s0 = c0366m7;
        G0 g0 = this.f;
        if (g0 != null) {
            ArrayList arrayList = g0.a;
            if (!arrayList.contains(c0366m7)) {
                arrayList.add(c0366m7);
            }
            invalidate();
        }
        this.g0 = new Pe(this);
        this.u0 = new C0334l3(this);
        Xn xn = new Xn(context, this);
        this.v0 = xn;
        G0 g1 = this.f;
        if (g1 != null) {
            ArrayList arrayList2 = g1.a;
            if (!arrayList2.contains(xn)) {
                arrayList2.add(xn);
            }
            invalidate();
        }
        xn.c = new Function1<Float, Unit>() { // from class: com.coui.appcompat.seekbar.COUIIntentSeekBar$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Float f) {
                float fFloatValue = f.floatValue();
                a aVar = directionAwareSeekBar;
                InterfaceC0363m4 interfaceC0363m4 = aVar.x0;
                if (interfaceC0363m4 != null) {
                    Intrinsics.checkNotNullParameter(aVar, "<unused var>");
                    s1 s1Var = ((l1) interfaceC0363m4).a;
                    s1Var.D.setTranslationX(fFloatValue);
                    s1Var.E.setTranslationX(fFloatValue);
                }
                return Unit.a;
            }
        };
        int[] iArr = Xi.a;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, R.attr.couiIntentSeekBarStyle, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
        int[] iArr2 = Xi.b;
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, iArr2, R.attr.couiIntentSeekBarStyle, i2);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes3, "obtainStyledAttributes(...)");
        try {
            C0730z8 c0730z8 = IntentSeekBarSize.b;
            int i3 = typedArrayObtainStyledAttributes2.getInt(6, 0);
            c0730z8.getClass();
            if (i3 == 1) {
                intentSeekBarSize = IntentSeekBarSize.d;
            } else if (i3 == 2) {
                intentSeekBarSize = IntentSeekBarSize.e;
            }
            this.k0 = intentSeekBarSize;
            O();
            this.l0 = typedArrayObtainStyledAttributes2.getBoolean(2, true);
            TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes4, "obtainStyledAttributes(...)");
            TypedArray typedArrayObtainStyledAttributes5 = context.obtainStyledAttributes(attributeSet, iArr2, 0, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes5, "obtainStyledAttributes(...)");
            boolean zHasValue = typedArrayObtainStyledAttributes5.hasValue(2);
            boolean zHasValue2 = typedArrayObtainStyledAttributes5.hasValue(14);
            boolean zHasValue3 = typedArrayObtainStyledAttributes4.hasValue(9);
            typedArrayObtainStyledAttributes4.recycle();
            typedArrayObtainStyledAttributes5.recycle();
            if (zHasValue && (colorStateList3 = typedArrayObtainStyledAttributes3.getColorStateList(2)) != null) {
                this.m0 = Integer.valueOf(b.h(this, colorStateList3, context.getColor(R.color.coui_seekbar_background_selector)));
                this.l0 = false;
            }
            if (zHasValue2 && (colorStateList2 = typedArrayObtainStyledAttributes3.getColorStateList(14)) != null) {
                this.n0 = Integer.valueOf(b.h(this, colorStateList2, context.getColor(R.color.coui_seekbar_progress_selector)));
                this.l0 = false;
            }
            if (zHasValue3 && (colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(9)) != null) {
                this.o0 = Integer.valueOf(b.h(this, colorStateList, context.getColor(R.color.coui_seekbar_progress_color_normal)));
                this.l0 = false;
            }
            getState().K = typedArrayObtainStyledAttributes2.getBoolean(5, false);
            getState().L = typedArrayObtainStyledAttributes2.getBoolean(4, true);
            this.p0 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            this.r0 = typedArrayObtainStyledAttributes2.getColor(1, -493674);
            int i4 = typedArrayObtainStyledAttributes2.getInt(7, -1);
            this.q0 = (i4 == -1 || i4 == 0 || i4 == 1) ? i4 : -1;
            int i5 = typedArrayObtainStyledAttributes2.getInt(3, 0);
            PlaybackState[] playbackStateArrValues = PlaybackState.values();
            PlaybackState playbackState2 = (PlaybackState) F2.R(playbackStateArrValues, AbstractC0594uc.e(i5, 0, playbackStateArrValues.length - 1));
            if (playbackState2 != null) {
                playbackState = playbackState2;
            }
            this.d0 = playbackState;
            this.e0 = U();
            boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(8, false);
            getResources().getDimensionPixelSize(R.dimen.coui_seekbar_intent_thumb_out_shade_radius);
            getState().T = z2 ? 0 : 2;
            typedArrayObtainStyledAttributes2.recycle();
            N();
            this.c0 = false;
            try {
                getState().B = typedArrayObtainStyledAttributes3.getFloat(15, 4.0f);
                getState().E = typedArrayObtainStyledAttributes3.getDimension(18, getResources().getDimension(R.dimen.coui_seekbar_progress_padding_horizontal));
                typedArrayObtainStyledAttributes3.recycle();
                l();
                getState().P = false;
                getState().M = false;
                W();
                IntentSeekBarSize sizeType = this.k0;
                Intrinsics.checkNotNullParameter(sizeType, "sizeType");
                c0366m7.d = sizeType;
                int i6 = this.r0;
                if (c0366m7.e != i6) {
                    c0366m7.e = i6;
                    Wg wg = c0366m7.b;
                    if (wg != null) {
                        wg.l(i6);
                    }
                }
                T();
                InterfaceC0455pc mProgressRenderer = getMProgressRenderer();
                Sc sc = mProgressRenderer instanceof Sc ? (Sc) mProgressRenderer : null;
                if (sc == null || sc.f == (i = this.r0)) {
                    return;
                }
                sc.f = i;
                sc.i.setColor(i);
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes3.recycle();
                throw th;
            }
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes2.recycle();
            throw th2;
        }
    }

    private final Cn getMThumbStateHandler() {
        return (Cn) this.i0.getValue();
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void C() {
        if (this.g != null) {
            int color = getContext().getColor(R.color.coui_seekbar_progress_selector);
            C0241hl c0241hl = this.g;
            c0241hl.j = b.h(this, c0241hl.g, getContext().getColor(R.color.coui_seekbar_background_selector));
            C0241hl c0241hl2 = this.g;
            c0241hl2.i = b.h(this, c0241hl2.f, color);
            C0241hl c0241hl3 = this.g;
            c0241hl3.k = b.h(this, c0241hl3.h, getContext().getColor(R.color.coui_seekbar_thumb_selector));
            InterfaceC0455pc interfaceC0455pc = this.b;
            if (interfaceC0455pc != null) {
                interfaceC0455pc.b(this.g.i);
            }
            InterfaceC0566tc interfaceC0566tc = this.c;
            if (interfaceC0566tc != null) {
                int i = this.g.k;
                C0108d c0108d = (C0108d) interfaceC0566tc;
                c0108d.b = i;
                ((Paint) c0108d.c).setColor(i);
            }
        }
        if (this.h0 != null) {
            this.c0 = true;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.a
    public final void H() {
        C0086c5 mHeightSpringAnim = getMHeightSpringAnim();
        if (mHeightSpringAnim != null && mHeightSpringAnim.i && getEnlargeFraction() < 1.0f) {
            getMThumbStateHandler().f = true;
        } else {
            getMThumbStateHandler().f = false;
            Q();
        }
    }

    public final void M(COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState) {
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode;
        if (S()) {
            int iOrdinal = cOUIIntentSeekBar$VisualState.ordinal();
            if (iOrdinal != 1) {
                conicLightEffectRenderer$ConicLightMode = iOrdinal != 2 ? ConicLightEffectRenderer$ConicLightMode.b : ConicLightEffectRenderer$ConicLightMode.d;
            } else {
                conicLightEffectRenderer$ConicLightMode = ConicLightEffectRenderer$ConicLightMode.c;
            }
            C0366m7 c0366m7 = this.s0;
            if (c0366m7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
                c0366m7 = null;
            }
            c0366m7.j(conicLightEffectRenderer$ConicLightMode);
        }
    }

    public final void N() {
        int color;
        int iIntValue;
        int iS;
        int i;
        boolean z = this.l0;
        int[] iArr = this.y0;
        if (z) {
            int i2 = this.a0;
            if (i2 == 0 || (i = this.b0) == 0) {
                R(iArr);
                iIntValue = iArr[0];
                iS = iArr[1];
                color = iArr[2];
            } else {
                iIntValue = fr.s(getContext(), i2);
                iS = fr.s(getContext(), i);
                color = fr.s(getContext(), i2);
                if (iIntValue == 0 || iS == 0 || color == 0) {
                    R(iArr);
                    iIntValue = iArr[0];
                    iS = iArr[1];
                    color = iArr[2];
                }
            }
        } else {
            iArr[0] = getContext().getColor(R.color.coui_seekbar_intent_background_color_fixed);
            iArr[1] = getContext().getColor(R.color.coui_seekbar_intent_progress_color_fixed);
            color = getContext().getColor(R.color.coui_seekbar_intent_secondary_progress_color_fixed);
            iArr[2] = color;
            iIntValue = iArr[0];
            iS = iArr[1];
        }
        C0241hl state = getState();
        Integer num = this.m0;
        if (num != null) {
            iIntValue = num.intValue();
        }
        state.j = iIntValue;
        C0241hl state2 = getState();
        Integer num2 = this.n0;
        state2.i = num2 != null ? num2.intValue() : iS;
        C0241hl state3 = getState();
        Integer num3 = this.o0;
        state3.l = num3 != null ? num3.intValue() : color;
        InterfaceC0455pc mProgressRenderer = getMProgressRenderer();
        if (mProgressRenderer != null) {
            mProgressRenderer.b(iS);
        }
        R7 r7 = this.h0;
        if (r7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSecondaryProgressRenderer");
            r7 = null;
        }
        r7.b(color);
        int color2 = this.l0 ? getContext().getColor(R.color.coui_seekbar_intent_thumb_color) : getContext().getColor(R.color.coui_seekbar_intent_thumb_color_fixed);
        getState().k = color2;
        InterfaceC0566tc mThumbRenderer = getMThumbRenderer();
        if (mThumbRenderer != null) {
            C0108d c0108d = (C0108d) mThumbRenderer;
            c0108d.b = color2;
            ((Paint) c0108d.c).setColor(color2);
        }
    }

    public final void O() {
        Pair pair;
        Pair pair2;
        int iOrdinal = this.k0.ordinal();
        if (iOrdinal == 0) {
            pair = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_height_default), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_default));
        } else if (iOrdinal == 1) {
            pair = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_height_small), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_small));
        } else {
            if (iOrdinal != 2) {
                throw new NoWhenBranchMatchedException();
            }
            pair = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_height_large), Integer.valueOf(R.dimen.coui_seekbar_intent_max_background_height_large));
        }
        int iIntValue = ((Number) pair.a()).intValue();
        int iIntValue2 = ((Number) pair.b()).intValue();
        float dimension = getResources().getDimension(iIntValue);
        float dimension2 = getResources().getDimension(iIntValue2);
        getState().r = dimension;
        getState().y = dimension;
        getState().getClass();
        getState().z = dimension;
        setMMaxBackgroundHeight(dimension2);
        int iOrdinal2 = this.k0.ordinal();
        if (iOrdinal2 == 0) {
            pair2 = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_default), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_default));
        } else if (iOrdinal2 == 1) {
            pair2 = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_small), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_small));
        } else {
            if (iOrdinal2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            pair2 = new Pair(Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_radius_large), Integer.valueOf(R.dimen.coui_seekbar_intent_thumb_max_radius_large));
        }
        int iIntValue3 = ((Number) pair2.a()).intValue();
        int iIntValue4 = ((Number) pair2.b()).intValue();
        getState().s = getResources().getDimension(iIntValue3);
        getState().u = getResources().getDimension(iIntValue4);
        getState().v = getState().s;
        getState().t = getState().s;
    }

    public final void P() {
        Pe pe;
        Pe pe2;
        int i = 0;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualStateU = U();
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState = this.e0;
        if (cOUIIntentSeekBar$VisualState != cOUIIntentSeekBar$VisualStateU) {
            this.e0 = cOUIIntentSeekBar$VisualStateU;
            M(cOUIIntentSeekBar$VisualStateU);
            int iOrdinal = cOUIIntentSeekBar$VisualState.ordinal();
            Pe pe3 = this.g0;
            if (iOrdinal == 3) {
                if (pe3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                    pe = null;
                } else {
                    pe = pe3;
                }
                pe.j(cOUIIntentSeekBar$VisualStateU == COUIIntentSeekBar$VisualState.d);
            } else if (iOrdinal == 4) {
                if (pe3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                    pe2 = null;
                } else {
                    pe2 = pe3;
                }
                pe2.i();
            }
            int iOrdinal2 = cOUIIntentSeekBar$VisualStateU.ordinal();
            if (iOrdinal2 == 3) {
                if (pe3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                    pe3 = null;
                }
                pe3.getClass();
                pe3.c = LoadingEffectRenderer$LoadingMode.c;
                pe3.f();
                C0086c5 c0086c5 = pe3.d;
                if (c0086c5 == null) {
                    return;
                }
                if (!c0086c5.i || pe3.h) {
                    c0086c5.c();
                    c0086c5.j(0.0f);
                    c0086c5.k(10000.0f);
                    return;
                }
                return;
            }
            if (iOrdinal2 != 4) {
                return;
            }
            if (pe3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                pe3 = null;
            }
            pe3.getClass();
            pe3.c = LoadingEffectRenderer$LoadingMode.d;
            C0086c5 c0086c6 = pe3.i;
            if (c0086c6 != null) {
                Intrinsics.checkNotNull(c0086c6);
                if (c0086c6.i) {
                    return;
                }
                C0086c5 c0086c7 = pe3.i;
                Intrinsics.checkNotNull(c0086c7);
                c0086c7.j(0.0f);
                C0086c5 c0086c8 = pe3.i;
                Intrinsics.checkNotNull(c0086c8);
                c0086c8.k(10000.0f);
                return;
            }
            Pa pa = new Pa(0.0f);
            C0253i5 c0253i5 = new C0253i5();
            P3 p3 = C0419o4.c;
            C0419o4 c0419o4 = AbstractC0447p4.a;
            Intrinsics.checkNotNullParameter(p3, "<this>");
            C0493qm c0493qm = AbstractC0447p4.a.b;
            c0253i5.b(c0493qm.b);
            c0253i5.a(c0493qm.a);
            C0086c5 c0086c9 = new C0086c5(pa);
            c0086c9.z = c0253i5;
            pe3.i = c0086c9;
            c0086c9.b(new Ne(pe3, i));
            C0086c5 c0086c10 = pe3.i;
            if (c0086c10 != null) {
                c0086c10.a(new Oe(pe3, i));
            }
            C0086c5 c0086c11 = pe3.i;
            if (c0086c11 != null) {
                c0086c11.d = 0.0f;
                c0086c11.e = true;
            }
            if (c0086c11 != null) {
                c0086c11.k(10000.0f);
            }
        }
    }

    public final void Q() {
        if (!getState().K) {
            super.H();
        } else if (this.d0 == PlaybackState.e) {
            super.H();
        } else {
            getMThumbStateHandler().a(getState().t, 0.0f, false);
        }
    }

    public final void R(int[] iArr) {
        iArr[0] = getContext().getColor(R.color.coui_seekbar_background_color_normal);
        iArr[1] = getContext().getColor(R.color.coui_seekbar_progress_color_normal);
        iArr[2] = getContext().getColor(R.color.coui_seekbar_secondary_progress_color);
    }

    public final boolean S() {
        int i = this.q0;
        if (i != 0) {
            if (i != 1) {
                return (!this.p0 || this.l0 || com.coui.appcompat.a.c() || !com.coui.appcompat.a.d() || !com.coui.appcompat.a.l || com.coui.appcompat.a.o || com.coui.appcompat.a.p) ? false : true;
            }
            return true;
        }
        return false;
    }

    public final void T() {
        int i = this.q0;
        C0366m7 c0366m7 = this.s0;
        if (i == 0 || (i != 1 && (!this.p0 || com.coui.appcompat.a.c() || !com.coui.appcompat.a.d() || !com.coui.appcompat.a.l || com.coui.appcompat.a.o || com.coui.appcompat.a.p))) {
            if (c0366m7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
                c0366m7 = null;
            }
            c0366m7.i();
            return;
        }
        if (this.t0 == null) {
            this.t0 = new Wg(7);
            if (c0366m7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
                c0366m7 = null;
            }
            Wg wg = this.t0;
            c0366m7.b = wg;
            if (wg != null) {
                wg.l(c0366m7.e);
            }
        }
    }

    public final COUIIntentSeekBar$VisualState U() {
        PlaybackState playbackState;
        if ((getState().I || getMStartDragging()) && ((playbackState = this.d0) == PlaybackState.d || playbackState == PlaybackState.f)) {
            return COUIIntentSeekBar$VisualState.d;
        }
        Le le = this.w0;
        if (le.d || le.c) {
            return COUIIntentSeekBar$VisualState.b;
        }
        if (this.f0 && this.d0 == PlaybackState.d && S()) {
            return COUIIntentSeekBar$VisualState.d;
        }
        int iOrdinal = this.d0.ordinal();
        if (iOrdinal == 0) {
            return COUIIntentSeekBar$VisualState.b;
        }
        if (iOrdinal == 1) {
            return COUIIntentSeekBar$VisualState.e;
        }
        if (iOrdinal == 2) {
            return COUIIntentSeekBar$VisualState.c;
        }
        if (iOrdinal == 3) {
            return COUIIntentSeekBar$VisualState.b;
        }
        if (iOrdinal == 4) {
            return COUIIntentSeekBar$VisualState.f;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final boolean V() {
        C0086c5 c0086c5;
        return this.d0 == PlaybackState.e || getMStartDragging() || getState().I || getEnlargeFraction() > 0.0f || ((c0086c5 = getMThumbStateHandler().c) != null && c0086c5.i);
    }

    public final void W() {
        C0334l3 c0334l3 = this.u0;
        if (c0334l3 == null) {
            return;
        }
        boolean z = (this.l0 || (this.m0 != null || this.n0 != null || this.o0 != null) || com.coui.appcompat.a.c() || !com.coui.appcompat.a.d()) ? false : true;
        if (z == c0334l3.b) {
            return;
        }
        a aVar = c0334l3.a;
        if (z) {
            RenderEffect renderEffectCreateBlurEffect = RenderEffect.createBlurEffect(30.0f, 30.0f, Shader.TileMode.MIRROR);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateBlurEffect, "createBlurEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(Color.parseColor("#66333333"), BlendMode.LIGHTEN), renderEffectCreateBlurEffect);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateColorFilterEffect, "createColorFilterEffect(...)");
            RenderEffect renderEffectCreateColorFilterEffect2 = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(Color.parseColor("#4DFFFFFF"), BlendMode.SOFT_LIGHT), renderEffectCreateColorFilterEffect);
            Intrinsics.checkNotNullExpressionValue(renderEffectCreateColorFilterEffect2, "createColorFilterEffect(...)");
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(renderEffectCreateColorFilterEffect2, aVar);
        } else {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, aVar);
        }
        c0334l3.b = z;
    }

    @Override // com.coui.appcompat.seekbar.core.a, com.coui.appcompat.seekbar.core.b, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Xn xn = this.v0;
        if (xn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTouchMotionEffectRenderer");
            xn = null;
        }
        xn.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        xn.isEnabled();
        xn.d.g(event);
        return super.dispatchTouchEvent(event);
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void f(Canvas canvas) {
        Pe pe;
        InterfaceC0566tc mThumbRenderer;
        InterfaceC0371mc mOrientationHandler;
        InterfaceC0455pc mProgressRenderer;
        Pe pe2;
        Pe pe3;
        InterfaceC0371mc mOrientationHandler2;
        InterfaceC0455pc mProgressRenderer2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        C0241hl state = getState();
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState = this.e0;
        COUIIntentSeekBar$VisualState cOUIIntentSeekBar$VisualState2 = COUIIntentSeekBar$VisualState.e;
        Pe pe4 = this.g0;
        if (cOUIIntentSeekBar$VisualState == cOUIIntentSeekBar$VisualState2) {
            g(canvas);
            if (pe4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                pe4 = null;
            }
            pe4.d(canvas, state);
            return;
        }
        float backgroundRadiusForDraw = getBackgroundRadiusForDraw();
        Path path = this.W;
        path.reset();
        path.addRoundRect(getMBackgroundRect(), backgroundRadiusForDraw, backgroundRadiusForDraw, Path.Direction.CW);
        if (this.e0 == COUIIntentSeekBar$VisualState.f) {
            canvas.save();
            canvas.clipPath(path);
            if (pe4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                pe2 = null;
            } else {
                pe2 = pe4;
            }
            pe2.c(canvas, state);
            if (state.J && getMProgressRenderer() != null && (mProgressRenderer2 = getMProgressRenderer()) != null) {
                mProgressRenderer2.a(canvas, state);
            }
            canvas.restore();
            if (pe4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                pe3 = null;
            } else {
                pe3 = pe4;
            }
            if (pe3.h) {
                if (pe4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                    pe4 = null;
                }
                pe4.d(canvas, state);
            }
            if (!state.K || !V() || getMOrientationHandler() == null || getMThumbRenderer() == null) {
                return;
            }
            if ((!state.J || state.a <= state.c) && (mOrientationHandler2 = getMOrientationHandler()) != null) {
                ((C0730z8) mOrientationHandler2).e(getMTempRect(), state);
            }
            InterfaceC0566tc mThumbRenderer2 = getMThumbRenderer();
            if (mThumbRenderer2 != null) {
                ((C0108d) mThumbRenderer2).b(canvas, state);
                return;
            }
            return;
        }
        canvas.save();
        canvas.clipPath(path);
        if (state.J) {
            R7 r7 = this.h0;
            if (r7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSecondaryProgressRenderer");
                r7 = null;
            }
            r7.a(canvas, state);
        }
        if (state.J && getMProgressRenderer() != null && (mProgressRenderer = getMProgressRenderer()) != null) {
            mProgressRenderer.a(canvas, state);
        }
        canvas.restore();
        if (pe4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
            pe = null;
        } else {
            pe = pe4;
        }
        if (pe.h) {
            if (pe4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
                pe4 = null;
            }
            pe4.d(canvas, state);
        }
        if (state.K && getMOrientationHandler() != null && ((!state.J || state.a <= state.c) && (mOrientationHandler = getMOrientationHandler()) != null)) {
            ((C0730z8) mOrientationHandler).e(getMTempRect(), state);
        }
        boolean z = state.K;
        if (z) {
            state.K = V();
        }
        if (state.K && getMThumbRenderer() != null && (mThumbRenderer = getMThumbRenderer()) != null) {
            ((C0108d) mThumbRenderer).b(canvas, state);
        }
        state.K = z;
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void g(Canvas canvas) {
        C0334l3 c0334l3;
        String message;
        String message2;
        String message3;
        String message4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getMOrientationHandler() == null) {
            return;
        }
        if (getMOrientationHandler() != null) {
            RectF rect = getMBackgroundRect();
            C0241hl state = getMState();
            Intrinsics.checkNotNullParameter(rect, "rect");
            Intrinsics.checkNotNullParameter(this, "seekBar");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(this, "seekBar");
            int seekBarCenterY = getSeekBarCenterY();
            Intrinsics.checkNotNullParameter(state, "state");
            float start = (getStart() + state.E) - 0.0f;
            float width = ((getWidth() - getEnd()) - state.E) + 0.0f;
            boolean z = state.M;
            float f = seekBarCenterY;
            float f2 = (state.z / 2) - 0.0f;
            float f3 = f - f2;
            float f4 = f2 + f;
            if (z) {
                if (state.H) {
                    start = (start - 0.0f) + 0.0f;
                    width = (width - 0.0f) + 0.0f;
                } else {
                    start = (start - 0.0f) + 0.0f;
                    width = (width + 0.0f) - 0.0f;
                }
            }
            rect.set(start, f3, width, f4);
        }
        C0334l3 c0334l4 = this.u0;
        if (c0334l4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBlurBlendRenderer");
            c0334l3 = null;
        } else {
            c0334l3 = c0334l4;
        }
        if (!c0334l3.b) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            W4 w4 = this.o;
            if (w4 == null) {
                return;
            }
            float backgroundRadiusForDraw = getBackgroundRadiusForDraw();
            int i = w4.a;
            if (i == 0) {
                this.i.setColor(this.g.j);
                if (this.g.C == 0.0f) {
                    canvas.drawRoundRect(this.j, backgroundRadiusForDraw, backgroundRadiusForDraw, this.i);
                    return;
                }
                if (canvas != this.m || this.l == null) {
                    this.l = new OplusCanvas(canvas);
                    this.m = canvas;
                }
                OplusCanvas oplusCanvas = this.l;
                Intrinsics.checkNotNull(oplusCanvas);
                RectF rectF = this.j;
                oplusCanvas.drawSmoothRoundRect(rectF.left, rectF.top, rectF.right, rectF.bottom, backgroundRadiusForDraw, backgroundRadiusForDraw, this.i, this.g.C);
                return;
            }
            if (i != 1) {
                this.i.setColor(this.g.j);
                canvas.drawRoundRect(this.j, backgroundRadiusForDraw, backgroundRadiusForDraw, this.i);
                return;
            }
            Path path = this.n;
            path.reset();
            canvas.save();
            OplusPathAdapter oplusPathAdapter = w4.b;
            if (oplusPathAdapter != null) {
                oplusPathAdapter.addSmoothRoundRect(this.j, backgroundRadiusForDraw, backgroundRadiusForDraw, Path.Direction.CCW);
            }
            canvas.clipPath(path);
            canvas.drawColor(this.g.j);
            canvas.restore();
            return;
        }
        if (c0334l4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBlurBlendRenderer");
            c0334l4 = null;
        }
        RectF backgroundRect = getMBackgroundRect();
        float backgroundRadiusForDraw2 = getBackgroundRadiusForDraw();
        c0334l4.getClass();
        Intrinsics.checkNotNullParameter(backgroundRect, "backgroundRect");
        int i2 = (int) backgroundRect.left;
        int i3 = (int) backgroundRect.top;
        int i4 = (int) backgroundRect.right;
        int i5 = (int) backgroundRect.bottom;
        Rect rect2 = c0334l4.c;
        boolean z2 = (rect2.left == i2 && rect2.top == i3 && rect2.right == i4 && rect2.bottom == i5) ? false : true;
        boolean z3 = c0334l4.d == backgroundRadiusForDraw2;
        if (z2 || !z3) {
            a view = c0334l4.a;
            if (z2) {
                rect2.set(i2, i3, i4, i5);
                OplusMaterialBaseParams oplusMaterialBaseParams = new OplusMaterialBaseParams(0, rect2);
                boolean z4 = AbstractC0614v4.a;
                Intrinsics.checkNotNullParameter(view, "view");
                boolean zL = AbstractC0324kl.l(40, 2);
                boolean z5 = AbstractC0614v4.a;
                if (zL) {
                    try {
                        OplusMaterialUtil.setBaseParams(view, oplusMaterialBaseParams);
                    } catch (NoClassDefFoundError e) {
                        if (z5 && (message4 = e.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message4);
                        }
                    } catch (NoSuchMethodError e2) {
                        if (z5 && (message3 = e2.getMessage()) != null) {
                            Log.e("COUIMaterialEffect", message3);
                        }
                    }
                } else if (z5) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                }
            }
            if (z3) {
                return;
            }
            c0334l4.d = backgroundRadiusForDraw2;
            OplusMaterialCornerParams oplusMaterialCornerParams = new OplusMaterialCornerParams(backgroundRadiusForDraw2, 1.0f);
            boolean z6 = AbstractC0614v4.a;
            Intrinsics.checkNotNullParameter(view, "view");
            boolean zL2 = AbstractC0324kl.l(40, 2);
            boolean z7 = AbstractC0614v4.a;
            if (!zL2) {
                if (z7) {
                    Log.w("COUIMaterialEffect", "Material version check failed!");
                    return;
                }
                return;
            }
            try {
                OplusMaterialUtil.setCornerParams(view, oplusMaterialCornerParams);
            } catch (NoClassDefFoundError e3) {
                if (!z7 || (message2 = e3.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message2);
            } catch (NoSuchMethodError e4) {
                if (!z7 || (message = e4.getMessage()) == null) {
                    return;
                }
                Log.e("COUIMaterialEffect", message);
            }
        }
    }

    public final int getConicLightColor() {
        return this.r0;
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public float getDefaultBackgroundEnlargeScale() {
        return 6.0f;
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public float getMinEnlargeHeight() {
        return getContext().getResources().getDisplayMetrics().density * 2.0f;
    }

    public final PlaybackState getPlaybackState() {
        return this.d0;
    }

    @Override // android.widget.ProgressBar
    public int getSecondaryProgress() {
        return getState().e;
    }

    public final IntentSeekBarSize getSize() {
        return this.k0;
    }

    public final int getUseMaterialEffect() {
        return this.q0;
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void n(float f) {
        C0241hl c0241hl = this.g;
        float f2 = c0241hl.y;
        c0241hl.z = com.heytap.log.a.a(this.w, f2, f, f2);
        invalidate();
        if (getState().B <= 0.0f) {
            getState().B = 4.0f;
        }
        if (getState().r <= 0.0f) {
            getState().r = getContext().getResources().getDimension(R.dimen.coui_seekbar_progress_height);
        }
        getState().getClass();
        float f3 = getState().q;
        getState().getClass();
        Cn mThumbStateHandler = getMThumbStateHandler();
        if (mThumbStateHandler.f && f < mThumbStateHandler.g) {
            mThumbStateHandler.f = false;
            ((DirectionAwareSeekBar) mThumbStateHandler.b.c).Q();
        }
        mThumbStateHandler.g = f;
    }

    @Override // com.coui.appcompat.seekbar.core.a, com.coui.appcompat.seekbar.core.b, android.widget.ProgressBar, android.view.View
    public void onDetachedFromWindow() {
        this.f0 = false;
        C0366m7 c0366m7 = this.s0;
        if (c0366m7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
            c0366m7 = null;
        }
        c0366m7.d();
        c0366m7.E = null;
        c0366m7.F = null;
        c0366m7.f = false;
        Pe pe = this.g0;
        if (pe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingRenderer");
            pe = null;
        }
        pe.j(true);
        pe.i();
        pe.c = LoadingEffectRenderer$LoadingMode.b;
        pe.d = null;
        pe.i = null;
        pe.u = null;
        pe.z = 0.0f;
        pe.o = false;
        Le le = this.w0;
        C0086c5 c0086c5 = le.e;
        if (c0086c5 != null) {
            c0086c5.c();
        }
        if (le.d) {
            le.d = false;
        }
        le.c = false;
        C0086c5 c0086c6 = getMThumbStateHandler().c;
        if (c0086c6 != null && c0086c6.i) {
            c0086c6.c();
        }
        C0334l3 c0334l3 = this.u0;
        if (c0334l3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBlurBlendRenderer");
            c0334l3 = null;
        }
        if (c0334l3.b) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, c0334l3.a);
            c0334l3.b = false;
        }
        c0334l3.d = -1.0f;
        c0334l3.c.setEmpty();
        Xn xn = this.v0;
        if (xn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTouchMotionEffectRenderer");
            xn = null;
        }
        C0587u5 c0587u5 = xn.d;
        ArrayList arrayList = c0587u5.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            InterfaceC0224h4 interfaceC0224h4 = (InterfaceC0224h4) obj;
            if (interfaceC0224h4 != null) {
                interfaceC0224h4.cancel();
            }
        }
        ArrayList arrayList2 = c0587u5.a;
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            InterfaceC0224h4 interfaceC0224h5 = (InterfaceC0224h4) obj2;
            if (interfaceC0224h5 != null) {
                interfaceC0224h5.reset();
            }
        }
        C0615v5 c0615v5 = c0587u5.g;
        c0615v5.b();
        c0615v5.b = 0.0f;
        c0615v5.c = 0.0f;
        c0615v5.d = -1;
        c0587u5.d();
        C0559t5 c0559t5 = c0587u5.f;
        c0559t5.a = 0.0f;
        c0559t5.b = 1.0f;
        c0559t5.c = 1.0f;
        ArrayList arrayList3 = c0587u5.b;
        int size3 = arrayList3.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList3.get(i3);
            i3++;
            G4 g4 = (G4) obj3;
            if (g4 != null) {
                g4.a(c0559t5);
            }
        }
        if (C0587u5.o) {
            Log.d("TouchMotionAnimator", "reset: animator state reset. with anim = false");
        }
        a aVar = xn.a;
        aVar.setTranslationX(0.0f);
        aVar.setTranslationY(0.0f);
        aVar.setScaleX(1.0f);
        aVar.setScaleY(1.0f);
        InterfaceC0455pc mProgressRenderer = getMProgressRenderer();
        Sc sc = mProgressRenderer instanceof Sc ? (Sc) mProgressRenderer : null;
        if (sc != null) {
            C0086c5 c0086c7 = sc.r;
            if (c0086c7 != null) {
                c0086c7.c();
            }
            sc.r = null;
            sc.v = null;
            sc.x = false;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onMeasure(int i, int i2) {
        float mMaxBackgroundHeight;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        if (getState().K) {
            mMaxBackgroundHeight = Math.max(getMMaxBackgroundHeight(), getState().u * 2.0f);
        } else {
            mMaxBackgroundHeight = getMMaxBackgroundHeight();
        }
        int iMax = (int) (Math.max(mMaxBackgroundHeight, getContext().getResources().getDisplayMetrics().density * 24.0f) + getPaddingTop() + getPaddingBottom());
        if (1073741824 != mode || size < iMax) {
            size = iMax;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // com.coui.appcompat.seekbar.core.b, android.widget.AbsSeekBar, android.widget.ProgressBar, android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Xn xn = this.v0;
        if (xn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTouchMotionEffectRenderer");
            xn = null;
        }
        xn.isEnabled();
        xn.d.i(i, i2);
    }

    @Override // com.coui.appcompat.seekbar.core.a, com.coui.appcompat.seekbar.core.b, android.widget.AbsSeekBar, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        Le le = this.w0;
        if (action == 0) {
            C0086c5 c0086c5 = le.e;
            if (c0086c5 != null) {
                c0086c5.c();
            }
            if (le.d) {
                le.d = false;
            }
            le.c = false;
            if (le.b && this.d0 == PlaybackState.c) {
                le.c = true;
                P();
            }
        }
        boolean z2 = getState().I || getMStartDragging();
        boolean zOnTouchEvent = super.onTouchEvent(event);
        boolean z3 = getState().I || getMStartDragging();
        if (le.b && le.c && z2 && !z3) {
            le.c = false;
            le.d = true;
            z = true;
        } else {
            z = false;
        }
        if (le.c && !z2 && (event.getAction() == 1 || event.getAction() == 3)) {
            le.c = false;
            P();
        }
        if (z2 != z3) {
            P();
        }
        if (z) {
            C0248i0 c0248i0 = le.a;
            DirectionAwareSeekBar directionAwareSeekBar = (DirectionAwareSeekBar) c0248i0.c;
            directionAwareSeekBar.L();
            C0086c5 c0086c6 = le.e;
            if (c0086c6 != null) {
                c0086c6.c();
            }
            le.d = true;
            int i = directionAwareSeekBar.getState().a;
            int min = directionAwareSeekBar.getMin();
            if (i <= min) {
                le.d = false;
                DirectionAwareSeekBar directionAwareSeekBar2 = (DirectionAwareSeekBar) c0248i0.c;
                directionAwareSeekBar2.P();
                directionAwareSeekBar2.invalidate();
                return zOnTouchEvent;
            }
            if (le.e == null) {
                C0086c5 c0086c7 = new C0086c5(new Pa(0.0f));
                c0086c7.b(new Q4(5, le));
                c0086c7.a(new D4(4, le));
                le.e = c0086c7;
            }
            C0086c5 c0086c8 = le.e;
            if (c0086c8 != null) {
                float f = min;
                C0253i5 c0253i5 = new C0253i5(f);
                c0253i5.a(0.0f);
                c0253i5.b(0.3f);
                c0086c8.z = c0253i5;
                c0086c8.j(i);
                c0086c8.k(f);
            }
        }
        return zOnTouchEvent;
    }

    public final void setConicLightColor(int i) {
        if (this.r0 == i) {
            return;
        }
        this.r0 = i;
        C0366m7 c0366m7 = this.s0;
        if (c0366m7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
            c0366m7 = null;
        }
        if (c0366m7.e != i) {
            c0366m7.e = i;
            Wg wg = c0366m7.b;
            if (wg != null) {
                wg.l(i);
            }
        }
        InterfaceC0455pc mProgressRenderer = getMProgressRenderer();
        Sc sc = mProgressRenderer instanceof Sc ? (Sc) mProgressRenderer : null;
        if (sc != null && sc.f != i) {
            sc.f = i;
            sc.i.setColor(i);
        }
        invalidate();
    }

    public final void setConicLightEnabled(boolean z) {
        if (this.p0 == z) {
            return;
        }
        this.p0 = z;
        T();
        M(U());
        invalidate();
    }

    public final void setFollowSystemTheme(boolean z) {
        if (this.l0 == z) {
            return;
        }
        this.l0 = z;
        N();
        this.c0 = false;
        W();
        if (z && this.q0 != 1) {
            C0366m7 c0366m7 = this.s0;
            if (c0366m7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
                c0366m7 = null;
            }
            c0366m7.i();
        }
        M(U());
        invalidate();
    }

    public final void setFollowThumb(boolean z) {
        int i = z ? 0 : 2;
        if (getState().T != i) {
            setMoveType(i);
            invalidate();
        }
    }

    public final void setHoldToSpeedUpConeLightActive(boolean z) {
        if (this.f0 == z) {
            return;
        }
        this.f0 = z;
        P();
        invalidate();
    }

    public final void setLoadingDragReturnEnabled(boolean z) {
        this.w0.b = z;
    }

    public final void setOnDragHorizontalOffsetChangeListener(InterfaceC0363m4 interfaceC0363m4) {
        this.x0 = interfaceC0363m4;
    }

    public final void setOnLoadingDragReturnCompleteListener(InterfaceC0391n4 interfaceC0391n4) {
    }

    public final void setPlaybackState(PlaybackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        PlaybackState playbackState = this.d0;
        if (playbackState != state) {
            this.d0 = state;
            if (state != PlaybackState.d && this.f0) {
                this.f0 = false;
            }
            if (getState().K) {
                PlaybackState playbackState2 = PlaybackState.e;
                boolean z = playbackState == playbackState2;
                boolean z2 = state == playbackState2;
                if (!z && z2) {
                    getMThumbStateHandler().a((getMStartDragging() || getState().I || getEnlargeFraction() > 0.0f) ? getState().t : 0.0f, getState().s, true);
                } else if (z && !z2 && !getMStartDragging() && !getState().I) {
                    getMThumbStateHandler().f = false;
                    getMThumbStateHandler().a(getState().t, 0.0f, false);
                }
            }
            P();
            invalidate();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public void setProgressColor(ColorStateList colorStateList) {
    }

    @Override // android.widget.ProgressBar
    public void setSecondaryProgress(int i) {
        if (i < 0) {
            return;
        }
        int iE = AbstractC0594uc.e(i, getMin(), getMax());
        C0241hl state = getState();
        if (state.e == iE) {
            return;
        }
        state.e = iE;
        C0241hl state2 = getState();
        int i2 = state2.b;
        int i3 = state2.c;
        int i4 = i2 - i3;
        float f = i4 > 0 ? (state2.e - i3) / i4 : 0.0f;
        state2.p = f;
        state2.p = AbstractC0594uc.d(f, 0.0f, 1.0f);
        if (u(iE, this.z0, false)) {
            return;
        }
        this.z0 = iE;
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public void setSeekBarBackgroundColor(ColorStateList colorStateList) {
    }

    public final void setShowSecondaryProgress(boolean z) {
        if (getState().L == z) {
            return;
        }
        getState().L = z;
        invalidate();
    }

    public final void setShowThumb(boolean z) {
        if (getState().K == z) {
            return;
        }
        getState().K = z;
        invalidate();
    }

    public final void setSize(IntentSeekBarSize sizeType) {
        Intrinsics.checkNotNullParameter(sizeType, "size");
        if (this.k0 == sizeType) {
            return;
        }
        this.k0 = sizeType;
        C0366m7 c0366m7 = this.s0;
        if (c0366m7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
            c0366m7 = null;
        }
        c0366m7.getClass();
        Intrinsics.checkNotNullParameter(sizeType, "sizeType");
        c0366m7.d = sizeType;
        O();
        requestLayout();
        invalidate();
    }

    public final void setUseMaterialEffect(int i) {
        ConicLightEffectRenderer$ConicLightMode conicLightEffectRenderer$ConicLightMode;
        if (i != -1 && i != 0 && i != 1) {
            i = -1;
        }
        if (this.q0 == i) {
            return;
        }
        this.q0 = i;
        T();
        if (S()) {
            int iOrdinal = this.e0.ordinal();
            if (iOrdinal != 1) {
                conicLightEffectRenderer$ConicLightMode = iOrdinal != 2 ? ConicLightEffectRenderer$ConicLightMode.b : ConicLightEffectRenderer$ConicLightMode.d;
            } else {
                conicLightEffectRenderer$ConicLightMode = ConicLightEffectRenderer$ConicLightMode.c;
            }
            C0366m7 c0366m7 = this.s0;
            if (c0366m7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConicLightRenderer");
                c0366m7 = null;
            }
            c0366m7.j(conicLightEffectRenderer$ConicLightMode);
        }
        invalidate();
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void t(float f) {
        float fM = m();
        C0241hl c0241hl = this.g;
        if (!c0241hl.M) {
            c0241hl.n = AbstractC0594uc.d(f, fM, 1.0f);
            C0241hl c0241hl2 = this.g;
            c0241hl2.o = c0241hl2.n;
        } else {
            if (fM <= 0.0f) {
                fM = -1.0f;
            }
            c0241hl.n = AbstractC0594uc.d(f, fM, 2.0f);
            C0241hl c0241hl3 = this.g;
            c0241hl3.o = c0241hl3.n;
        }
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void x(boolean z, boolean z2) {
        U4 u4;
        boolean z3 = true;
        boolean z4 = getState().I || getMStartDragging();
        if (z2) {
            this.g.I = false;
            this.t = false;
        }
        if (z && (u4 = this.u) != null) {
            ((m1) u4).b(this);
        }
        if (!getState().I && !getMStartDragging()) {
            z3 = false;
        }
        if (z4 != z3) {
            P();
        }
    }

    @Override // com.coui.appcompat.seekbar.core.b
    public final void z() {
        C0253i5 c0253i5;
        C0086c5 c0086c5 = getMThumbStateHandler().c;
        if (c0086c5 != null && c0086c5.i) {
            c0086c5.c();
        }
        getMThumbStateHandler().f = false;
        this.H = false;
        removeCallbacks(this.I);
        l();
        C0086c5 c0086c6 = this.v;
        if (c0086c6 != null && (c0253i5 = c0086c6.z) != null) {
            c0253i5.a(0.0f);
        }
        float enlargeFraction = getEnlargeFraction();
        C0086c5 c0086c7 = this.v;
        if (c0086c7 != null) {
            c0086c7.d = enlargeFraction * 100.0f;
            c0086c7.e = true;
        }
        if (c0086c7 != null) {
            c0086c7.k(100.0f);
        }
        InterfaceC0121dc interfaceC0121dc = this.e;
        if (interfaceC0121dc != null) {
            ((R7) interfaceC0121dc).m(true);
        }
    }
}
