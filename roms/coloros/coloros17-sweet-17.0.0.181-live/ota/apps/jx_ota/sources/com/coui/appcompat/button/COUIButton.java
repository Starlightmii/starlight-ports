package com.coui.appcompat.button;

import android.R;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.f0;
import androidx.core.view.t0;
import com.coui.appcompat.COUIMaterialBlurEffect$BlurEffectType;
import com.coui.appcompat.COUIMaterialStrokeEffect$StrokeEffectType;
import com.coui.appcompat.e;
import com.coui.appcompat.effect.COUIMaterialThemeBlurEffect$ThemeBlurEffectType;
import com.coui.appcompat.g;
import com.coui.appcompat.h;
import com.coui.appcompat.j;
import com.coui.appcompat.k;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$EdgeStyle;
import com.coui.appcompat.shadowedge.IShadowEdgeEffect$ShadowStyle;
import com.coui.appcompat.spotlight.COUISpotLightEffect$SpotLightType;
import com.oplus.graphics.OplusOutlineAdapter;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.oplus.view.material.OplusMaterialUtil;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$styleable;
import j1.n;
import java.util.WeakHashMap;
import kotlin.NoWhenBranchMatchedException;
import n1.d;
import s2.a;
import s2.b;
import s2.c;

/* JADX INFO: loaded from: classes.dex */
public class COUIButton extends AppCompatButton implements k {

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final /* synthetic */ int f3342f0 = 0;
    public int A;
    public final Paint B;
    public final d C;
    public int D;
    public int E;
    public int F;
    public float G;
    public float H;
    public final float I;
    public int J;
    public final int K;
    public int L;
    public int M;
    public int N;
    public final Rect O;
    public final RectF P;
    public boolean Q;
    public final boolean R;
    public String S;
    public String T;
    public final int U;
    public boolean V;
    public OplusOutlineAdapter W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Rect f3343a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public OplusMaterialCornerParams f3344b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f3345c0;
    public final n d;
    public final int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Path f3346e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final boolean f3347e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3348f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f3349g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a f3350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s2.d f3351i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final b f3352j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final r2.d f3353p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final o2.a f3354r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f3355s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3356t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3357u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3358v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3359w;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3360y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f3361z;

    public enum ButtonType {
        PRIMARY(1),
        SECONDARY(2),
        TRANSPARENT(3),
        AI_PAYMENT(4),
        AI_PAYMENT_SECONDARY(5),
        UNKNOWN(-1);

        private final int mValue;

        ButtonType(int i9) {
            this.mValue = i9;
        }

        public static ButtonType fromInt(int i9) {
            for (ButtonType buttonType : values()) {
                if (buttonType.mValue == i9) {
                    return buttonType;
                }
            }
            return UNKNOWN;
        }

        public int getValue() {
            return this.mValue;
        }
    }

    public enum MaterialEffectState {
        FORCE_ENABLE(1),
        FORCE_DISABLE(0),
        FOLLOW_SYSTEM(-1);

        private final int value;

        MaterialEffectState(int i9) {
            this.value = i9;
        }

        public int getValue() {
            return this.value;
        }
    }

    public COUIButton(Context context) {
        this(context, null);
    }

    public static void a(COUIButton cOUIButton, CharSequence charSequence, TextView.BufferType bufferType) {
        cOUIButton.getClass();
        String string = charSequence.toString();
        cOUIButton.getPaddingStart();
        cOUIButton.getPaddingRight();
        int paddingStart = (cOUIButton.M - cOUIButton.getPaddingStart()) - cOUIButton.getPaddingRight();
        cOUIButton.getPaddingBottom();
        cOUIButton.getPaddingTop();
        Context context = cOUIButton.getContext();
        String str = cOUIButton.T;
        int currentTextColor = cOUIButton.getCurrentTextColor();
        TextPaint paint = cOUIButton.getPaint();
        WeakHashMap weakHashMap = t0.f1408a;
        boolean z10 = f0.d(cOUIButton) == 1;
        n1.c cVar = new n1.c();
        cVar.f11767a = string;
        cVar.f11768b = str;
        cVar.f11772h = z10;
        TextPaint textPaint = new TextPaint(paint);
        cVar.c = textPaint;
        float f3 = context.getResources().getConfiguration().fontScale;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_text_size);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_sub_text_size);
        int iC = (int) v2.a.c(dimensionPixelSize, f3, 2);
        int iC2 = (int) v2.a.c(dimensionPixelSize2, f3, 2);
        textPaint.setTextSize(iC);
        textPaint.setColor(currentTextColor);
        TextPaint textPaint2 = new TextPaint(textPaint);
        cVar.d = textPaint2;
        textPaint2.setTextSize(iC2);
        cVar.d.setColor(currentTextColor);
        cVar.f11770f = (int) cVar.d.measureText(cVar.f11768b);
        cVar.f11769e = (int) textPaint.measureText(cVar.f11767a);
        cVar.f11771g = context.getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_top_margin);
        if (cVar.f11770f > paddingStart) {
            String strA = n1.c.a(cVar.f11768b, paddingStart, cVar.d);
            cVar.f11768b = strA;
            cVar.f11770f = (int) cVar.d.measureText(strA);
        }
        if (cVar.f11769e > paddingStart) {
            String strA2 = n1.c.a(cVar.f11767a, paddingStart, textPaint);
            cVar.f11767a = strA2;
            cVar.f11769e = (int) textPaint.measureText(strA2);
        }
        SpannableString spannableString = new SpannableString("  ");
        spannableString.setSpan(cVar, spannableString.length() - 1, spannableString.length(), 33);
        super.setText(spannableString, bufferType);
    }

    private int getAnimatorColor() {
        if (!isEnabled()) {
            return this.F;
        }
        a aVar = this.f3350h;
        return u.a.c(u.a.c(aVar.f12922e.c, u.a.c(aVar.d.c, aVar.c.c)), this.D);
    }

    private ButtonType getButtonTypeFromStyle() {
        return ButtonType.fromInt(this.L);
    }

    private OplusMaterialCornerParams getCornerParams() {
        OplusMaterialCornerParams oplusMaterialCornerParams = this.f3344b0;
        if (oplusMaterialCornerParams != null) {
            return oplusMaterialCornerParams;
        }
        boolean z10 = e.f3513a;
        if (!j.e()) {
            return null;
        }
        OplusMaterialCornerParams oplusMaterialCornerParams2 = new OplusMaterialCornerParams(0.0f, 0.0f);
        this.f3344b0 = oplusMaterialCornerParams2;
        return oplusMaterialCornerParams2;
    }

    private void setSpotLightEffectAttrs(boolean z10) {
        if (!m() || this.f3353p == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        r2.d dVar = this.f3353p;
        if (dVar != null) {
            dVar.setBounds(0, 0, width, height);
        }
        if (getButtonTypeFromStyle() == ButtonType.SECONDARY) {
            this.f3353p.e(getContext(), COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_MEDIUM_2);
        } else if (getButtonTypeFromStyle() == ButtonType.TRANSPARENT) {
            this.f3353p.e(getContext(), COUISpotLightEffect$SpotLightType.TYPE_TRANSPARENT_MEDIUM_1);
        } else {
            this.f3353p.e(getContext(), COUISpotLightEffect$SpotLightType.TYPE_OPAQUE_MEDIUM_1);
        }
    }

    public final void b(TypedArray typedArray) {
        int iV;
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT) {
            if (p()) {
                iV = getContext().getColor(R$color.coui_transparence);
            } else {
                iV = a8.e.v(R$attr.couiColorAiPaymentPrimaryDisabled, getContext());
            }
            this.F = iV;
            return;
        }
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT_SECONDARY) {
            this.F = a8.e.v(R$attr.couiColorAiPaymentSecondaryDisabled, getContext());
            return;
        }
        if (typedArray == null) {
            return;
        }
        Context context = getContext();
        int i9 = R$attr.couiColorDisable;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i9});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        int i10 = R$styleable.COUIButton_disabledColor;
        int resourceId2 = typedArray.getResourceId(i10, 0);
        if (resourceId == 0 || resourceId != resourceId2) {
            this.F = typedArray.getColor(i10, 0);
        } else {
            this.F = a8.e.v(i9, getContext());
        }
    }

    public final void c() {
        b2.a aVar;
        a aVar2 = this.f3350h;
        if (aVar2 != null) {
            aVar2.f12924g = !k();
        }
        boolean z10 = e.f3513a;
        if (!j.e() || this.K == 0) {
            return;
        }
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        if (this.f3358v) {
            e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            boolean zK = k();
            if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT) {
                int i9 = i(getContext());
                this.E = i9;
                if (this.f3360y) {
                    this.D = i9;
                }
                b(null);
            } else {
                boolean zF = a8.e.F(getContext());
                if (zK) {
                    if (buttonTypeFromStyle == ButtonType.PRIMARY) {
                        int iW = a8.e.w(getContext(), R$attr.couiColorContainerTheme, 0);
                        setDrawableColor(Color.argb(255, Color.red(iW), Color.green(iW), Color.blue(iW)));
                    } else {
                        if (buttonTypeFromStyle == ButtonType.SECONDARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT_SECONDARY) {
                            setDrawableColor(Color.argb(zF ? 51 : 166, Color.red(-1), Color.green(-1), Color.blue(-1)));
                        } else if (buttonTypeFromStyle == ButtonType.TRANSPARENT) {
                            setDrawableColor(Color.argb(zF ? 25 : 51, Color.red(-1), Color.green(-1), Color.blue(-1)));
                        }
                    }
                } else if (buttonTypeFromStyle == ButtonType.PRIMARY) {
                    setDrawableColor(a8.e.w(getContext(), R$attr.couiColorContainerTheme, 0));
                } else if (buttonTypeFromStyle == ButtonType.SECONDARY) {
                    setDrawableColor(j(getContext()));
                } else if (buttonTypeFromStyle == ButtonType.AI_PAYMENT_SECONDARY) {
                    int i10 = i(getContext());
                    this.E = i10;
                    if (this.f3360y) {
                        this.D = i10;
                    }
                } else if (buttonTypeFromStyle == ButtonType.TRANSPARENT) {
                    setDrawableColor(getContext().getResources().getColor(R$color.coui_button_translate_color));
                }
                if (buttonTypeFromStyle == ButtonType.AI_PAYMENT_SECONDARY) {
                    b(null);
                }
            }
        } else {
            if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
                e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
                return;
            }
            if (!k()) {
                e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_NO_EFFECT);
            } else if (buttonTypeFromStyle == ButtonType.PRIMARY) {
                COUIMaterialThemeBlurEffect$ThemeBlurEffectType type = isEnabled() ? COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_CONTENT_PRIMARY_BUTTON : COUIMaterialThemeBlurEffect$ThemeBlurEffectType.TYPE_CONTENT_DISABLED_PRIMARY_BUTTON;
                b2.a aVar3 = b2.c.f2585a;
                kotlin.jvm.internal.j.g(type, "type");
                Context context = getContext();
                kotlin.jvm.internal.j.f(context, "getContext(...)");
                int i11 = b2.b.$EnumSwitchMapping$0[type.ordinal()];
                if (i11 == 1) {
                    aVar = a8.e.F(context) ? b2.c.f2588f : b2.c.f2586b;
                } else if (i11 == 2) {
                    aVar = a8.e.F(context) ? b2.c.f2590h : b2.c.d;
                } else if (i11 == 3) {
                    aVar = a8.e.F(context) ? b2.c.f2589g : b2.c.c;
                } else if (i11 == 4) {
                    aVar = a8.e.F(context) ? b2.c.f2591i : b2.c.f2587e;
                } else {
                    if (i11 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    aVar = b2.c.f2585a;
                }
                e.g(this, aVar);
            } else if (buttonTypeFromStyle == ButtonType.SECONDARY) {
                e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_CONTENT_SECONDARY_BUTTON);
            } else if (buttonTypeFromStyle == ButtonType.TRANSPARENT) {
                e.h(this, COUIMaterialBlurEffect$BlurEffectType.TYPE_CONTENT_TRANSPARENT_BUTTON);
            }
        }
        invalidate();
    }

    public final void d() {
        int i9;
        int color;
        int iArgb;
        int i10;
        if (this.f3355s != MaterialEffectState.FORCE_ENABLE.getValue() ? !(this.f3355s != MaterialEffectState.FORCE_DISABLE.getValue() && this.x && getButtonTypeFromStyle() != ButtonType.UNKNOWN && (((i9 = this.f3345c0) == 7 || i9 == 6) && g.f3614p)) : !(g.f3614p && ((i10 = this.f3345c0) == 7 || i10 == 6))) {
            int i11 = this.f3345c0;
            if (i11 == 6 || i11 == 7 || i11 == -1) {
                e9.a.f(this);
            } else {
                e9.a.Y(this, i11, 0, 0, 0);
            }
            boolean z10 = e.f3513a;
            hg.c.R(this, 0);
            return;
        }
        e9.a.Y(this, this.f3345c0, 0, 0, 0);
        if (getButtonTypeFromStyle() == ButtonType.PRIMARY || getButtonTypeFromStyle() == ButtonType.AI_PAYMENT) {
            int iV = a8.e.v(R$attr.couiColorContainerTheme, getContext());
            boolean z11 = e.f3513a;
            float fRed = Color.red(iV);
            float fGreen = Color.green(iV);
            float fBlue = Color.blue(iV);
            float f3 = (0.114f * fBlue) + (0.587f * fGreen) + (0.299f * fRed);
            if (f3 == 0.0f) {
                color = Color.parseColor("#828282");
            } else {
                color = f3 == 255.0f ? Color.parseColor("#0B0B0B") : Color.rgb((int) Math.max(0.0f, Math.min((fRed * 80.0f) / f3, 255.0f)), (int) Math.max(0.0f, Math.min((fGreen * 80.0f) / f3, 255.0f)), (int) Math.max(0.0f, Math.min((fBlue * 80.0f) / f3, 255.0f)));
            }
            iArgb = Color.argb(153, Color.red(color), Color.green(color), Color.blue(color));
        } else {
            iArgb = getResources().getColor(com.coui.appcompat.effect.R$color.coui_caustic_color_1);
        }
        boolean z12 = e.f3513a;
        hg.c.R(this, iArgb);
        int dimensionPixelOffset = getResources().getDimensionPixelOffset(com.coui.appcompat.effect.R$dimen.coui_caustic_layout_l_level3);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(com.coui.appcompat.effect.R$dimen.coui_caustic_layout_t_level3);
        int dimensionPixelOffset3 = getResources().getDimensionPixelOffset(com.coui.appcompat.effect.R$dimen.coui_caustic_layout_r_level3);
        int dimensionPixelOffset4 = getResources().getDimensionPixelOffset(com.coui.appcompat.effect.R$dimen.coui_caustic_layout_b_level3);
        if (j.a(40, 12)) {
            OplusMaterialUtil.setOutlineCausticShadowLayout(this, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3, dimensionPixelOffset4);
        }
        e.f(this, getResources().getDimensionPixelOffset(com.coui.appcompat.effect.R$dimen.coui_caustic_layout_sdf_level3));
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (isEnabled() && motionEvent.getActionMasked() == 9) {
            this.f3350h.f12967a.k(R.attr.state_hovered, true);
        }
        if (motionEvent.getActionMasked() == 10) {
            this.f3350h.f12967a.k(R.attr.state_hovered, false);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        n nVar;
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (zDispatchTouchEvent && (nVar = this.d) != null) {
            nVar.k(motionEvent);
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        r();
        super.draw(canvas);
        if (!m() || this.f3353p == null) {
            return;
        }
        canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        canvas.clipPath(this.f3346e);
        this.f3353p.draw(canvas);
        canvas.translate(-getScrollX(), -getScrollY());
        canvas.restore();
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a aVar = this.f3350h;
        if (aVar != null) {
            aVar.setState(getDrawableState());
        }
        s2.d dVar = this.f3351i;
        if (dVar != null) {
            dVar.setState(getDrawableState());
        }
    }

    public final void e() {
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
            return;
        }
        setSpotLightEffectAttrs(buttonTypeFromStyle == ButtonType.PRIMARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT);
    }

    public final void f() {
        COUIMaterialStrokeEffect$StrokeEffectType cOUIMaterialStrokeEffect$StrokeEffectType;
        h hVarC;
        o2.a aVar = this.f3354r;
        boolean z10 = e.f3513a;
        if (!j.e() || this.K == 0) {
            return;
        }
        s(getWidth(), getHeight());
        ButtonType buttonTypeFromStyle = getButtonTypeFromStyle();
        boolean z11 = this.f3358v;
        if (z11) {
            if (z11 && n()) {
                boolean zIsEnabled = isEnabled();
                if (buttonTypeFromStyle == ButtonType.PRIMARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT) {
                    hVarC = !zIsEnabled ? e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_4) : e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_4);
                } else if (buttonTypeFromStyle == ButtonType.SECONDARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT_SECONDARY) {
                    hVarC = !zIsEnabled ? e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_5) : e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_5);
                } else if (buttonTypeFromStyle == ButtonType.TRANSPARENT) {
                    hVarC = !zIsEnabled ? e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_6) : e.c(getContext(), COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_6);
                } else {
                    hVarC = null;
                }
                boolean zF = a8.e.F(getContext());
                if (hVarC != null && aVar != null) {
                    aVar.c(true);
                    aVar.d(true);
                    aVar.m(true);
                    aVar.e(IShadowEdgeEffect$EdgeStyle.EDGE_STYLE_0);
                    aVar.n(IShadowEdgeEffect$ShadowStyle.SHADOW_STYLE_0);
                    aVar.i(hVarC.f3623b);
                    aVar.j();
                    aVar.k(hVarC.a(getContext()));
                    aVar.f(hVarC.d, hVarC.f3624e);
                    aVar.g(hVarC.f3625f);
                    aVar.h(zF);
                    aVar.b();
                    aVar.o(2.0f);
                }
            } else if (aVar != null) {
                aVar.d(false);
                aVar.m(false);
                aVar.c(false);
            }
            g();
        } else {
            if (buttonTypeFromStyle == ButtonType.UNKNOWN) {
                g();
                return;
            }
            if (n()) {
                if (buttonTypeFromStyle == ButtonType.PRIMARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT) {
                    cOUIMaterialStrokeEffect$StrokeEffectType = isEnabled() ? COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_1 : COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_1;
                } else if (buttonTypeFromStyle == ButtonType.SECONDARY || buttonTypeFromStyle == ButtonType.AI_PAYMENT_SECONDARY) {
                    cOUIMaterialStrokeEffect$StrokeEffectType = isEnabled() ? COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_2 : COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_2;
                } else {
                    cOUIMaterialStrokeEffect$StrokeEffectType = isEnabled() ? COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_3 : COUIMaterialStrokeEffect$StrokeEffectType.TYPE_CONTENT_CAPSULE_DISABLED_3;
                }
                e.i(this, cOUIMaterialStrokeEffect$StrokeEffectType);
            } else {
                g();
            }
        }
        invalidate();
    }

    public final void g() {
        boolean z10 = e.f3513a;
        if (!j.e() || this.f3358v) {
            return;
        }
        e.i(this, COUIMaterialStrokeEffect$StrokeEffectType.TYPE_NO_EFFECT);
    }

    public String getDescText() {
        return this.T;
    }

    public int getDrawableColor() {
        return this.D;
    }

    public float getDrawableRadius() {
        float f3 = this.G;
        Rect rect = this.O;
        if (f3 < 0.0f && q()) {
            return rect.height() / 2.0f;
        }
        float f10 = this.G;
        return f10 < 0.0f ? (rect.height() / 2.0f) - this.I : f10;
    }

    public int getMeasureMaxHeight() {
        return this.N;
    }

    public int getMeasureMaxWidth() {
        return this.M;
    }

    public int getRoundType() {
        return this.A;
    }

    @Override // android.view.View
    public int getSolidColor() {
        return (this.f3360y && this.f3361z == 1) ? getAnimatorColor() : super.getSolidColor();
    }

    public float getStrokeWidth() {
        return this.H;
    }

    @Override // android.widget.TextView
    public CharSequence getText() {
        return l() ? this.S : super.getText();
    }

    public final float h(RectF rectF) {
        if (this.G < 0.0f && q()) {
            return rectF.height() / 2.0f;
        }
        float f3 = this.G;
        return f3 < 0.0f ? (rectF.height() / 2.0f) - this.I : f3;
    }

    public final int i(Context context) {
        int iOrdinal = getButtonTypeFromStyle().ordinal();
        if (iOrdinal == 0) {
            return a8.e.v(R$attr.couiColorContainerTheme, context);
        }
        if (iOrdinal == 1) {
            return j(context);
        }
        if (iOrdinal == 2) {
            return a8.e.v(R$color.coui_button_translate_color_lightOS, context);
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                return 0;
            }
            return a8.e.v(R$attr.couiColorAiPaymentSecondary, context);
        }
        if (p()) {
            return 0;
        }
        return a8.e.v(R$attr.couiColorAiPaymentPrimary, context);
    }

    @Override // android.widget.TextView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    public final int j(Context context) {
        int iV = a8.e.v(R$attr.couiColorContainer8, context);
        boolean z10 = e.f3513a;
        if (j.e() || !this.f3358v) {
            return u.a.c(iV, this.f3347e0 ? this.d0 : a8.e.v(R$attr.couiColorBackgroundElevated, context));
        }
        return iV;
    }

    public final boolean k() {
        if (this.f3355s == MaterialEffectState.FORCE_ENABLE.getValue()) {
            return true;
        }
        if (this.f3355s == MaterialEffectState.FORCE_DISABLE.getValue()) {
            return false;
        }
        return this.f3356t && getButtonTypeFromStyle() != ButtonType.UNKNOWN;
    }

    public final boolean l() {
        return (!this.R || TextUtils.isEmpty(this.S) || TextUtils.isEmpty(this.T)) ? false : true;
    }

    public final boolean m() {
        if (this.f3355s == MaterialEffectState.FORCE_ENABLE.getValue()) {
            boolean z10 = g.f3601a;
            return g.f3614p;
        }
        if (this.f3355s == MaterialEffectState.FORCE_DISABLE.getValue() || !this.f3359w || getButtonTypeFromStyle() == ButtonType.UNKNOWN) {
            return false;
        }
        boolean z11 = g.f3601a;
        return g.f3614p;
    }

    public final boolean n() {
        if (this.f3355s == MaterialEffectState.FORCE_ENABLE.getValue()) {
            return true;
        }
        if (this.f3355s == MaterialEffectState.FORCE_DISABLE.getValue()) {
            return false;
        }
        return this.f3357u && getButtonTypeFromStyle() != ButtonType.UNKNOWN;
    }

    public final void o(MaterialEffectState materialEffectState, ButtonType buttonType) {
        this.L = buttonType.getValue();
        if (b3.d.b(b3.d.f2616a) && g.f() && g.b(getContext())) {
            this.f3355s = materialEffectState.getValue();
            c();
            f();
            e();
            d();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        g.a(this);
        o2.a aVar = this.f3354r;
        if (aVar != null) {
            aVar.setCallback(this);
        }
        if (!m() || this.f3353p == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        r2.d dVar = this.f3353p;
        if (dVar != null) {
            dVar.setBounds(0, 0, width, height);
        }
        this.f3353p.setCallback(this);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        c();
        f();
        e();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g.h(this);
        n nVar = this.d;
        if (nVar != null) {
            nVar.o(false);
        }
        o2.a aVar = this.f3354r;
        if (aVar != null) {
            aVar.setCallback(null);
        }
        r2.d dVar = this.f3353p;
        if (dVar != null) {
            dVar.setCallback(null);
            this.f3353p.a();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int[] iArr;
        float fHeight;
        float fWidth;
        float fHeight2;
        if ((!k() || this.f3358v) && this.f3360y) {
            int iSave = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            Paint paint = this.B;
            paint.setStyle(Paint.Style.FILL);
            paint.setAntiAlias(true);
            Path path = this.f3346e;
            canvas.clipPath(path);
            int i9 = 0;
            boolean z10 = getButtonTypeFromStyle() == ButtonType.AI_PAYMENT;
            RectF rectF = this.P;
            if (z10 && p()) {
                Context context = getContext();
                boolean zIsEnabled = isEnabled();
                boolean zF = a8.e.F(context);
                d dVar = this.C;
                int[] iArr2 = dVar.f11774b;
                int[] iArr3 = n1.e.f11779a;
                int[] iArr4 = n1.e.d;
                if (iArr2 == null || dVar.f11777g != zF) {
                    int[] iArr5 = zF ? iArr4 : iArr3;
                    dVar.f11774b = iArr5;
                    dVar.c = new int[iArr5.length];
                    while (true) {
                        int[] iArr6 = dVar.f11774b;
                        if (i9 >= iArr6.length) {
                            break;
                        }
                        int[] iArr7 = dVar.c;
                        int i10 = iArr6[i9];
                        iArr7[i9] = Color.argb((int) (Color.alpha(i10) * 0.3f), Color.red(i10), Color.green(i10), Color.blue(i10));
                        i9++;
                        iArr3 = iArr3;
                    }
                    iArr = iArr3;
                    dVar.f11773a = null;
                } else {
                    iArr = iArr3;
                }
                int[] iArr8 = zIsEnabled ? dVar.f11774b : dVar.c;
                int iWidth = (int) rectF.width();
                int iHeight = (int) rectF.height();
                if (dVar.f11773a == null || dVar.f11775e != iWidth || dVar.f11776f != iHeight || dVar.f11777g != zF || dVar.d != iArr8 || dVar.f11778h == null) {
                    int[] iArr9 = zF ? iArr4 : iArr;
                    float[] fArr = zF ? n1.e.c : n1.e.f11780b;
                    Matrix matrix = dVar.f11778h;
                    float fWidth2 = rectF.width() * 0.5f;
                    if (zF) {
                        fHeight = rectF.top;
                        fWidth = rectF.width() * 0.80444443f;
                        fHeight2 = rectF.height() * 1.0f;
                    } else {
                        fHeight = rectF.top + (rectF.height() * (-0.11321429f));
                        fWidth = rectF.width() * 1.0951731f;
                        fHeight2 = rectF.height() * 1.3613929f;
                    }
                    RadialGradient radialGradient = new RadialGradient(fWidth2, fHeight, fHeight2, iArr9, fArr, Shader.TileMode.CLAMP);
                    float f3 = fWidth / fHeight2;
                    if (f3 != 1.0f) {
                        if (matrix == null) {
                            matrix = new Matrix();
                        }
                        matrix.reset();
                        matrix.setScale(f3, 1.0f, fWidth2, fHeight);
                        radialGradient.setLocalMatrix(matrix);
                    }
                    dVar.f11773a = radialGradient;
                    dVar.f11775e = iWidth;
                    dVar.f11776f = iHeight;
                    dVar.f11777g = zF;
                    dVar.d = iArr8;
                    dVar.f11778h = new Matrix();
                }
                paint.setShader(dVar.f11773a);
                canvas.drawRect(rectF, paint);
                paint.setShader(null);
            } else {
                iSave = iSave;
                if (this.f3361z == 1) {
                    paint.setColor(isEnabled() ? this.D : this.F);
                    canvas.drawRect(rectF, paint);
                } else {
                    paint.setColor(0);
                    canvas.drawRect(rectF, paint);
                }
            }
            if (this.f3361z != 1 && getButtonTypeFromStyle() != ButtonType.AI_PAYMENT) {
                paint.setColor(isEnabled() ? this.J : this.F);
                paint.setStrokeWidth(this.H * 2.0f);
                paint.setStyle(Paint.Style.STROKE);
                canvas.drawPath(path, paint);
            }
            canvas.restoreToCount(iSave);
        }
        int iSave2 = canvas.save();
        canvas.translate(getScrollX(), getScrollY());
        this.f3350h.draw(canvas);
        this.f3351i.draw(canvas);
        canvas.restoreToCount(iSave2);
        super.onDraw(canvas);
        if (this.f3358v && n() && this.f3354r != null) {
            canvas.translate(getScrollX(), getScrollY());
            this.f3354r.draw(canvas);
            canvas.translate(-getScrollX(), -getScrollY());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i9, Rect rect) {
        super.onFocusChanged(z10, i9, rect);
        if (z10) {
            this.f3351i.f12967a.k(R.attr.state_focused, true);
            this.f3350h.f12967a.k(R.attr.state_focused, true);
        } else {
            this.f3351i.f12967a.k(R.attr.state_focused, false);
            this.f3350h.f12967a.k(R.attr.state_focused, false);
        }
        ViewParent parent = getParent();
        if (this.f3361z == 1 && (parent instanceof ViewGroup) && !((ViewGroup) parent).getClipChildren()) {
            e2.a.f("COUIButton", "Button parent view should set clip children false to make drawing focused stroke effect works.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        super.onLayout(z10, i9, i10, i11, i12);
        int width = getWidth();
        Rect rect = this.O;
        rect.right = width;
        rect.bottom = getHeight();
        this.P.set(rect);
    }

    @Override // com.coui.appcompat.k
    public final void onMaterialStateChange(int i9, boolean z10) {
        if (i9 == 1) {
            this.f3357u = z10;
            f();
            return;
        }
        if (i9 == 2) {
            this.f3356t = z10;
            c();
        } else if (i9 == 4) {
            this.f3359w = z10;
            e();
        } else if (i9 == 8) {
            this.x = z10;
            d();
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0032  */
    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        int iMakeMeasureSpec;
        this.M = View.MeasureSpec.getSize(i9);
        this.N = View.MeasureSpec.getSize(i10);
        View.MeasureSpec.getMode(i10);
        int mode = View.MeasureSpec.getMode(i9);
        if (!this.V || mode == 0 || getLayoutParams() == null) {
            iMakeMeasureSpec = 0;
        } else {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            int i11 = this.M;
            int i12 = this.U;
            if (i11 > i12) {
                layoutParams.width = i12;
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i12, 1073741824);
            } else {
                iMakeMeasureSpec = 0;
            }
        }
        if (iMakeMeasureSpec != 0) {
            i9 = iMakeMeasureSpec;
        }
        super.onMeasure(i9, i10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i9, int i10, int i11, int i12) {
        super.onSizeChanged(i9, i10, i11, i12);
        if (l()) {
            setText(this.S);
        }
        n nVar = this.d;
        if (nVar != null) {
            nVar.m(i9, i10);
        }
        s(i9, i10);
        r2.d dVar = this.f3353p;
        if (dVar != null) {
            dVar.setBounds(0, 0, i9, i10);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        r2.d dVar;
        if (m() && (dVar = this.f3353p) != null) {
            dVar.b(motionEvent);
        }
        if (isEnabled() && this.f3360y) {
            int action = motionEvent.getAction();
            if (action == 0) {
                if (this.Q) {
                    performHapticFeedback(302);
                }
                this.f3350h.f();
                this.f3349g.d(true);
            } else if (action == 1 || action == 3) {
                if (this.Q) {
                    performHapticFeedback(302);
                }
                this.f3350h.e();
                this.f3349g.d(false);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final boolean p() {
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT && n()) {
            boolean z10 = e.f3513a;
            if (j.e() && g.f3614p) {
                return true;
            }
        }
        return false;
    }

    public final boolean q() {
        return o9.e.t() == 1 && this.A == 0;
    }

    public final void r() {
        int i9 = this.A;
        RectF rectF = this.P;
        Path path = this.f3346e;
        if (i9 == 1) {
            path.reset();
            path.addRoundRect(rectF, h(rectF), h(rectF), Path.Direction.CCW);
        } else {
            if (!q()) {
                u4.d.H(path, rectF, getDrawableRadius());
                return;
            }
            if (s4.a.t() <= 37) {
                u4.d.J(path, rectF, getDrawableRadius(), 0.0f);
            } else if (this.G > 0.0f) {
                u4.d.J(path, rectF, o9.e.s(getContext(), this.G), 3.0f);
            } else {
                u4.d.J(path, rectF, getDrawableRadius(), 1.0f);
            }
        }
    }

    public final void s(int i9, int i10) {
        OplusMaterialCornerParams cornerParams;
        o2.a aVar = this.f3354r;
        this.O.set(0, 0, i9, i10);
        float f3 = this.G;
        float f10 = 2.0f;
        if ((f3 >= 0.0f && f3 != i10 / 2.0f) || i9 != i10) {
            f10 = (!this.f3360y || f3 < 0.0f || f3 == ((float) i10) / 2.0f) ? 1.0f : 3.0f;
        }
        if (this.f3358v && n() && aVar != null) {
            aVar.a(getDrawableRadius());
            aVar.o(f10);
            aVar.setBounds(0, 0, i9, i10);
        }
        if (this.f3358v) {
            return;
        }
        boolean z10 = e.f3513a;
        if (!j.e() || (cornerParams = getCornerParams()) == null) {
            return;
        }
        cornerParams.setRadius(getDrawableRadius());
        cornerParams.setWeight(f10);
        e.e(this, cornerParams);
    }

    public void setAnimEnable(boolean z10) {
        this.f3360y = z10;
    }

    public void setAnimType(int i9) {
        this.f3361z = i9;
        if (i9 == 1 || i9 == 0) {
            a aVar = this.f3350h;
            aVar.f12967a.f12956f = true;
            aVar.f12929r = 0;
            this.f3351i.f12967a.f12956f = true;
            this.f3352j.f12937a.f12956f = false;
        } else if (i9 == 2) {
            a aVar2 = this.f3350h;
            aVar2.f12967a.f12956f = true;
            aVar2.f12929r = 1;
            s2.d dVar = this.f3351i;
            dVar.f12967a.f12956f = false;
            dVar.d.a(0.0f, false);
            this.f3352j.f12937a.f12956f = false;
        }
        r();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        c cVar = this.f3349g;
        if (cVar == null) {
            super.setBackground(drawable);
        } else if (drawable == null) {
            cVar.e(new ColorDrawable(0));
        } else {
            cVar.e(drawable);
        }
    }

    public void setButtonType(ButtonType buttonType) {
        this.L = buttonType.getValue();
        int i9 = i(getContext());
        this.E = i9;
        if (this.f3360y) {
            this.D = i9;
        }
        b(null);
        c();
        f();
        e();
        d();
    }

    public void setCausticShadow(int i9) {
        this.f3345c0 = i9;
        d();
    }

    public void setDescText(String str) {
        this.T = str;
        if (l()) {
            setText(getText());
        }
    }

    public void setDisabledColor(int i9) {
        this.F = i9;
    }

    public void setDrawableColor(int i9) {
        this.D = i9;
    }

    public void setDrawableRadius(int i9) {
        this.G = i9;
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        boolean z11 = false;
        boolean z12 = z10 != isEnabled();
        if (z12 && l()) {
            setText(this.S);
        }
        n nVar = this.d;
        if (nVar != null && z12) {
            if (z10) {
                if (n.f10320z) {
                    Log.d("TouchMotionAnimator", "enable");
                }
                nVar.f10330u = false;
                nVar.p(z10);
                nVar.s(z10);
                if (z10 && this.f3348f) {
                    z11 = true;
                }
                nVar.q(z11);
            } else {
                if (n.f10320z) {
                    Log.d("TouchMotionAnimator", "disable");
                }
                nVar.f10330u = true;
                nVar.o(true);
            }
        }
        r2.d dVar = this.f3353p;
        if (dVar != null) {
            dVar.f12736e = z10;
            if (!z10) {
                dVar.a();
            }
        }
        super.setEnabled(z10);
        c();
        f();
    }

    public void setIsDrawableMaterialEffect(boolean z10) {
        if (this.f3358v == z10) {
            return;
        }
        this.f3358v = z10;
        c();
        f();
        if (getButtonTypeFromStyle() == ButtonType.AI_PAYMENT || getButtonTypeFromStyle() == ButtonType.AI_PAYMENT_SECONDARY) {
            return;
        }
        int i9 = i(getContext());
        this.E = i9;
        if (this.f3360y && i9 != 0) {
            this.D = i9;
        }
        b(null);
    }

    public void setIsNeedVibrate(boolean z10) {
        this.Q = z10;
    }

    public void setLimitHeight(boolean z10) {
    }

    public void setMaxBrightness(int i9) {
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i9) {
        int dimensionPixelSize;
        if (l() && i9 < (dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_large_height_min))) {
            i9 = dimensionPixelSize;
        }
        super.setMinHeight(i9);
    }

    public void setNeedLimitMaxWidth(boolean z10) {
        this.V = z10;
    }

    public void setOnSizeChangeListener(o1.a aVar) {
    }

    public void setOnTextChangeListener(o1.b bVar) {
    }

    public void setRoundType(int i9) {
        if (i9 != 0 && i9 != 1) {
            throw new IllegalArgumentException(androidx.view.e.f(i9, "Invalid roundType"));
        }
        if (this.A != i9) {
            this.A = i9;
            invalidate();
        }
    }

    public void setScaleEnable(boolean z10) {
        this.f3348f = z10;
        n nVar = this.d;
        if (nVar != null) {
            nVar.q(isEnabled() && z10);
        }
    }

    public void setStrokeColor(int i9) {
        this.J = i9;
    }

    public void setStrokeWidth(float f3) {
        this.H = f3;
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        if (!this.R || TextUtils.isEmpty(charSequence) || TextUtils.isEmpty(this.T)) {
            super.setText(charSequence, bufferType);
        } else {
            post(new androidx.emoji2.text.k(this, 15, charSequence, bufferType));
        }
        this.S = charSequence == null ? null : charSequence.toString();
    }

    public void setUseMaterialEffectAttr(MaterialEffectState materialEffectState) {
        o(materialEffectState, ButtonType.UNKNOWN);
    }

    public COUIButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R$attr.buttonStyle);
    }

    public COUIButton(Context context, AttributeSet attributeSet, int i9) {
        boolean z10;
        super(context, attributeSet, i9);
        Path path = new Path();
        this.f3346e = path;
        this.f3348f = true;
        this.f3355s = MaterialEffectState.FOLLOW_SYSTEM.getValue();
        this.f3356t = false;
        this.f3357u = false;
        this.f3358v = false;
        this.f3359w = false;
        this.x = false;
        this.B = new Paint(1);
        this.C = new d();
        this.G = 21.0f;
        this.L = 0;
        this.O = new Rect();
        this.P = new RectF();
        this.V = false;
        this.f3343a0 = new Rect();
        this.f3345c0 = -1;
        if (attributeSet != null && attributeSet.getStyleAttribute() != 0) {
            this.K = attributeSet.getStyleAttribute();
        } else {
            this.K = i9;
        }
        setForceDarkAllowed(false);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIButton, i9, 0);
        this.f3360y = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_animEnable, false);
        this.f3361z = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_animType, 1);
        this.A = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_couiRoundType, 0);
        this.Q = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_needVibrate, true);
        this.f3348f = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_scaleEnable, this.f3348f);
        this.L = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_buttonType, 0);
        if (b3.d.b(b3.d.f2616a) && g.f() && g.b(getContext())) {
            this.f3355s = typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_useMaterialEffect, -1);
        }
        this.f3358v = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_drawableMaterialEffect, false);
        int i10 = R$styleable.COUIButton_secondaryElevatedColor;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        this.f3347e0 = zHasValue;
        if (zHasValue) {
            this.d0 = typedArrayObtainStyledAttributes.getColor(i10, 0);
        }
        this.E = i(context);
        if (this.f3360y) {
            typedArrayObtainStyledAttributes.getFloat(R$styleable.COUIButton_brightness, 0.8f);
            this.G = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_drawableRadius, -1.0f);
            b(typedArrayObtainStyledAttributes);
            int i11 = this.E;
            this.D = i11 == 0 ? typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_drawableColor, 0) : i11;
            this.J = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIButton_strokeColor, 0);
            typedArrayObtainStyledAttributes.getInteger(R$styleable.COUIButton_pressColor, 0);
            z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_closeLimitTextSize, false);
            if (this.f3361z == 1) {
                setBackgroundDrawable(null);
            }
        } else {
            z10 = false;
        }
        this.H = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIButton_strokeWidth, context.getResources().getDimension(R$dimen.coui_bordless_btn_stroke_width));
        this.U = getResources().getDimensionPixelSize(R$dimen.coui_single_larger_btn_width);
        boolean z11 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIButton_isDescType, false);
        this.R = z11;
        if (z11 && !TextUtils.isEmpty(getText())) {
            this.T = typedArrayObtainStyledAttributes.getString(R$styleable.COUIButton_descText);
            this.S = getText().toString();
            if (l()) {
                boolean z12 = this.R;
                String str = this.T;
                if (z12 && !TextUtils.isEmpty(getText()) && !TextUtils.isEmpty(str)) {
                    this.R = true;
                    this.T = str;
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_horizontal);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_padding_vertical);
                    setPaddingRelative(dimensionPixelSize, dimensionPixelSize2, dimensionPixelSize, dimensionPixelSize2);
                    setGravity(17);
                    float f3 = getResources().getConfiguration().fontScale;
                    float dimensionPixelSize3 = getResources().getDimensionPixelSize(R$dimen.coui_btn_desc_height_min);
                    int i12 = (int) (f3 < 1.15f ? dimensionPixelSize3 * 1.0f : dimensionPixelSize3 * 1.15f);
                    setMinHeight(i12);
                    setMinimumHeight(i12);
                    setMinWidth(0);
                    setMinimumWidth(0);
                    requestLayout();
                    setText(getText());
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        this.I = getResources().getDimension(R$dimen.coui_button_radius_offset);
        if (!z10) {
            v2.a.b(this, 4);
        }
        context.getResources().getDimension(R$dimen.default_focus_stroke_radius);
        Drawable background = getBackground();
        a aVar = new a(context, 0);
        this.f3350h = aVar;
        aVar.f12933v = path;
        aVar.setCallback(this);
        s2.d dVar = new s2.d(context);
        this.f3351i = dVar;
        dVar.f12949f = path;
        dVar.setCallback(this);
        b bVar = new b(context);
        this.f3352j = bVar;
        bVar.f12942h = 1;
        bVar.setRadius(-1);
        this.f3352j.f12944j = path;
        c cVar = new c(new Drawable[]{background == null ? new ColorDrawable(0) : background, this.f3352j});
        this.f3349g = cVar;
        super.setBackground(cVar);
        c cVar2 = this.f3349g;
        cVar2.f12946b = false;
        f2.d dVar2 = cVar2.c;
        if (dVar2 != null) {
            dVar2.d = null;
        }
        setAnimType(this.f3361z);
        if (!g.e() && this.f3353p == null) {
            r2.d dVar3 = new r2.d();
            this.f3353p = dVar3;
            dVar3.setCallback(this);
            r2.d dVar4 = this.f3353p;
            boolean zIsEnabled = isEnabled();
            dVar4.f12736e = zIsEnabled;
            if (!zIsEnabled) {
                dVar4.a();
            }
        }
        if (!g.e() && this.f3354r == null) {
            this.f3354r = new o2.a();
        }
        if (q()) {
            setOutlineProvider(new c2.a(this, 7));
            setClipToOutline(false);
            e9.a.f(this);
        }
        n nVar = new n(context);
        this.d = nVar;
        nVar.p(isEnabled());
        nVar.s(isEnabled());
        nVar.q(isEnabled() && this.f3348f);
        nVar.a(new f2.b(this, 2));
    }
}
