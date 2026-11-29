package h6;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import w6.l;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w6.h implements Drawable.Callback, TextDrawableHelper.TextDrawableDelegate {
    public static final int[] G0 = {R.attr.state_enabled};
    public static final ShapeDrawable H0 = new ShapeDrawable(new OvalShape());
    public float A;
    public ColorStateList A0;
    public float B;
    public WeakReference B0;
    public ColorStateList C;
    public TextUtils.TruncateAt C0;
    public float D;
    public boolean D0;
    public ColorStateList E;
    public int E0;
    public CharSequence F;
    public boolean F0;
    public boolean G;
    public Drawable H;
    public ColorStateList I;
    public float J;
    public boolean K;
    public boolean L;
    public Drawable M;
    public RippleDrawable N;
    public ColorStateList O;
    public float P;
    public SpannableStringBuilder Q;
    public boolean R;
    public boolean S;
    public Drawable T;
    public ColorStateList U;
    public c6.e V;
    public c6.e W;
    public float X;
    public float Y;
    public float Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f6242a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public float f6243b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public float f6244c0;
    public float d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f6245e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Context f6246f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Paint f6247g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Paint.FontMetrics f6248h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final RectF f6249i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public final PointF f6250j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public final Path f6251k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final TextDrawableHelper f6252l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public int f6253m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int f6254n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f6255o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f6256p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f6257q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f6258r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public boolean f6259s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public int f6260t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f6261u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public ColorFilter f6262v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public PorterDuffColorFilter f6263w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public ColorStateList f6264x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ColorStateList f6265y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public PorterDuff.Mode f6266y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f6267z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int[] f6268z0;

    public d(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7, Chip.f4362w);
        this.B = -1.0f;
        this.f6247g0 = new Paint(1);
        this.f6248h0 = new Paint.FontMetrics();
        this.f6249i0 = new RectF();
        this.f6250j0 = new PointF();
        this.f6251k0 = new Path();
        this.f6261u0 = 255;
        this.f6266y0 = PorterDuff.Mode.SRC_IN;
        this.B0 = new WeakReference(null);
        j(context);
        this.f6246f0 = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.f6252l0 = textDrawableHelper;
        this.F = "";
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = G0;
        setState(iArr);
        if (!Arrays.equals(this.f6268z0, iArr)) {
            this.f6268z0 = iArr;
            if (Z()) {
                C(getState(), iArr);
            }
        }
        this.D0 = true;
        H0.setTint(-1);
    }

    public static boolean A(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void a0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static boolean z(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public final void B() {
        c cVar = (c) this.B0.get();
        if (cVar != null) {
            Chip chip = (Chip) cVar;
            chip.c(chip.f4376p);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final boolean C(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z10;
        boolean z11;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.f6265y;
        int iB = b(colorStateList != null ? colorStateList.getColorForState(iArr, this.f6253m0) : 0);
        boolean state = true;
        if (this.f6253m0 != iB) {
            this.f6253m0 = iB;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.f6267z;
        int iB2 = b(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.f6254n0) : 0);
        if (this.f6254n0 != iB2) {
            this.f6254n0 = iB2;
            zOnStateChange = true;
        }
        int iC = a0.d.c(iB2, iB);
        if ((this.f6255o0 != iC) | (this.f10065a.f10050c == null)) {
            this.f6255o0 = iC;
            l(ColorStateList.valueOf(iC));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.C;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.f6256p0) : 0;
        if (this.f6256p0 != colorForState2) {
            this.f6256p0 = colorForState2;
            zOnStateChange = true;
        }
        if (this.A0 != null) {
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            for (int i7 : iArr) {
                if (i7 == 16842910) {
                    z13 = true;
                } else if (i7 == 16842908 || i7 == 16842919 || i7 == 16843623) {
                    z14 = true;
                }
            }
            if (z13 && z14) {
                z12 = true;
            }
            if (z12) {
                colorForState = this.A0.getColorForState(iArr, this.f6257q0);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.f6257q0 != colorForState) {
            this.f6257q0 = colorForState;
        }
        TextDrawableHelper textDrawableHelper = this.f6252l0;
        int colorForState3 = (textDrawableHelper.getTextAppearance() == null || textDrawableHelper.getTextAppearance().j == null) ? 0 : textDrawableHelper.getTextAppearance().j.getColorForState(iArr, this.f6258r0);
        if (this.f6258r0 != colorForState3) {
            this.f6258r0 = colorForState3;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z10 = false;
            break;
        }
        int length = state2.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                if (state2[i10] == 16842912) {
                    if (this.R) {
                        z10 = true;
                        break;
                    }
                } else {
                    i10++;
                }
            }
            z10 = false;
            break;
        }
        if (this.f6259s0 == z10 || this.T == null) {
            z11 = false;
        } else {
            float fW = w();
            this.f6259s0 = z10;
            if (fW != w()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.f6264x0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f6260t0) : 0;
        if (this.f6260t0 != colorForState4) {
            this.f6260t0 = colorForState4;
            ColorStateList colorStateList5 = this.f6264x0;
            PorterDuff.Mode mode = this.f6266y0;
            this.f6263w0 = (colorStateList5 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList5.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (A(this.H)) {
            state |= this.H.setState(iArr);
        }
        if (A(this.T)) {
            state |= this.T.setState(iArr);
        }
        if (A(this.M)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.M.setState(iArr3);
        }
        if (A(this.N)) {
            state |= this.N.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            B();
        }
        return state;
    }

    public final void D(boolean z10) {
        if (this.R != z10) {
            this.R = z10;
            float fW = w();
            if (!z10 && this.f6259s0) {
                this.f6259s0 = false;
            }
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void E(Drawable drawable) {
        if (this.T != drawable) {
            float fW = w();
            this.T = drawable;
            float fW2 = w();
            a0(this.T);
            u(this.T);
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void F(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (this.S && (drawable = this.T) != null && this.R) {
                b0.a.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void G(boolean z10) {
        if (this.S != z10) {
            boolean zX = X();
            this.S = z10;
            boolean zX2 = X();
            if (zX != zX2) {
                if (zX2) {
                    u(this.T);
                } else {
                    a0(this.T);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void H(float f2) {
        if (this.B != f2) {
            this.B = f2;
            l lVarF = this.f10065a.f10048a.f();
            lVarF.c(f2);
            setShapeAppearanceModel(lVarF.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void I(Drawable drawable) {
        ?? r5;
        Object obj = this.H;
        if (obj == null) {
            r5 = 0;
        } else if (obj instanceof b0.d) {
            r5 = obj;
            r5 = 0;
        }
        if (r5 != drawable) {
            float fW = w();
            this.H = drawable != null ? drawable.mutate() : null;
            float fW2 = w();
            a0(r5);
            if (Y()) {
                u(this.H);
            }
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void J(float f2) {
        if (this.J != f2) {
            float fW = w();
            this.J = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void K(ColorStateList colorStateList) {
        this.K = true;
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (Y()) {
                b0.a.h(this.H, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void L(boolean z10) {
        if (this.G != z10) {
            boolean zY = Y();
            this.G = z10;
            boolean zY2 = Y();
            if (zY != zY2) {
                if (zY2) {
                    u(this.H);
                } else {
                    a0(this.H);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void M(ColorStateList colorStateList) {
        if (this.C != colorStateList) {
            this.C = colorStateList;
            if (this.F0) {
                q(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void N(float f2) {
        if (this.D != f2) {
            this.D = f2;
            this.f6247g0.setStrokeWidth(f2);
            if (this.F0) {
                this.f10065a.j = f2;
                invalidateSelf();
            }
            invalidateSelf();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void O(Drawable drawable) {
        ?? r5;
        Object obj = this.M;
        if (obj == null) {
            r5 = 0;
        } else if (obj instanceof b0.d) {
            r5 = obj;
            r5 = 0;
        }
        if (r5 != drawable) {
            float fX = x();
            this.M = drawable != null ? drawable.mutate() : null;
            this.N = new RippleDrawable(u6.a.b(this.E), this.M, H0);
            float fX2 = x();
            a0(r5);
            if (Z()) {
                u(this.M);
            }
            invalidateSelf();
            if (fX != fX2) {
                B();
            }
        }
    }

    public final void P(float f2) {
        if (this.d0 != f2) {
            this.d0 = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void Q(float f2) {
        if (this.P != f2) {
            this.P = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void R(float f2) {
        if (this.f6244c0 != f2) {
            this.f6244c0 = f2;
            invalidateSelf();
            if (Z()) {
                B();
            }
        }
    }

    public final void S(ColorStateList colorStateList) {
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (Z()) {
                b0.a.h(this.M, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void T(boolean z10) {
        if (this.L != z10) {
            boolean Z = Z();
            this.L = z10;
            boolean Z2 = Z();
            if (Z != Z2) {
                if (Z2) {
                    u(this.M);
                } else {
                    a0(this.M);
                }
                invalidateSelf();
                B();
            }
        }
    }

    public final void U(float f2) {
        if (this.Z != f2) {
            float fW = w();
            this.Z = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void V(float f2) {
        if (this.Y != f2) {
            float fW = w();
            this.Y = f2;
            float fW2 = w();
            invalidateSelf();
            if (fW != fW2) {
                B();
            }
        }
    }

    public final void W(ColorStateList colorStateList) {
        if (this.E != colorStateList) {
            this.E = colorStateList;
            this.A0 = null;
            onStateChange(getState());
        }
    }

    public final boolean X() {
        return this.S && this.T != null && this.f6259s0;
    }

    public final boolean Y() {
        return this.G && this.H != null;
    }

    public final boolean Z() {
        return this.L && this.M != null;
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i7;
        Canvas canvas2;
        int iSaveLayerAlpha;
        int i10;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i7 = this.f6261u0) == 0) {
            return;
        }
        if (i7 < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i7);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        boolean z10 = this.F0;
        Paint paint = this.f6247g0;
        RectF rectF = this.f6249i0;
        if (!z10) {
            paint.setColor(this.f6253m0);
            paint.setStyle(Paint.Style.FILL);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (!this.F0) {
            paint.setColor(this.f6254n0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.f6262v0;
            if (colorFilter == null) {
                colorFilter = this.f6263w0;
            }
            paint.setColorFilter(colorFilter);
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (this.F0) {
            super.draw(canvas);
        }
        if (this.D > 0.0f && !this.F0) {
            paint.setColor(this.f6256p0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.F0) {
                ColorFilter colorFilter2 = this.f6262v0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.f6263w0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f2 = bounds.left;
            float f10 = this.D / 2.0f;
            rectF.set(f2 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.B - (this.D / 2.0f);
            canvas2.drawRoundRect(rectF, f11, f11, paint);
        }
        paint.setColor(this.f6257q0);
        paint.setStyle(Paint.Style.FILL);
        rectF.set(bounds);
        if (this.F0) {
            RectF rectF2 = new RectF(bounds);
            Path path = this.f6251k0;
            w6.g gVar = this.f10065a;
            this.f10080r.a(gVar.f10048a, gVar.f10055i, rectF2, this.f10079q, path);
            d(canvas2, paint, path, this.f10065a.f10048a, f());
        } else {
            canvas2.drawRoundRect(rectF, y(), y(), paint);
        }
        if (Y()) {
            v(bounds, rectF);
            float f12 = rectF.left;
            float f13 = rectF.top;
            canvas2.translate(f12, f13);
            this.H.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.H.draw(canvas2);
            canvas2.translate(-f12, -f13);
        }
        if (X()) {
            v(bounds, rectF);
            float f14 = rectF.left;
            float f15 = rectF.top;
            canvas2.translate(f14, f15);
            this.T.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.T.draw(canvas2);
            canvas2.translate(-f14, -f15);
        }
        if (this.D0 && this.F != null) {
            PointF pointF = this.f6250j0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.F;
            TextDrawableHelper textDrawableHelper = this.f6252l0;
            if (charSequence != null) {
                float fW = w() + this.X + this.f6242a0;
                if (b0.b.a(this) == 0) {
                    pointF.x = bounds.left + fW;
                } else {
                    pointF.x = bounds.right - fW;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = textDrawableHelper.getTextPaint();
                Paint.FontMetrics fontMetrics = this.f6248h0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF.setEmpty();
            if (this.F != null) {
                float fW2 = w() + this.X + this.f6242a0;
                float fX = x() + this.f6245e0 + this.f6243b0;
                if (b0.b.a(this) == 0) {
                    rectF.left = bounds.left + fW2;
                    rectF.right = bounds.right - fX;
                } else {
                    rectF.left = bounds.left + fX;
                    rectF.right = bounds.right - fW2;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
            if (textDrawableHelper.getTextAppearance() != null) {
                textDrawableHelper.getTextPaint().drawableState = getState();
                textDrawableHelper.updateTextPaintDrawState(this.f6246f0);
            }
            textDrawableHelper.getTextPaint().setTextAlign(align);
            boolean z11 = Math.round(textDrawableHelper.getTextWidth(this.F.toString())) > Math.round(rectF.width());
            if (z11) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF);
                i10 = iSave;
            } else {
                i10 = 0;
            }
            CharSequence charSequenceEllipsize = this.F;
            if (z11 && this.C0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textDrawableHelper.getTextPaint(), rectF.width(), this.C0);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textDrawableHelper.getTextPaint());
            canvas2 = canvas;
            if (z11) {
                canvas2.restoreToCount(i10);
            }
        }
        if (Z()) {
            rectF.setEmpty();
            if (Z()) {
                float f16 = this.f6245e0 + this.d0;
                if (b0.b.a(this) == 0) {
                    float f17 = bounds.right - f16;
                    rectF.right = f17;
                    rectF.left = f17 - this.P;
                } else {
                    float f18 = bounds.left + f16;
                    rectF.left = f18;
                    rectF.right = f18 + this.P;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f19 = this.P;
                float f20 = fExactCenterY - (f19 / 2.0f);
                rectF.top = f20;
                rectF.bottom = f20 + f19;
            }
            float f21 = rectF.left;
            float f22 = rectF.top;
            canvas2.translate(f21, f22);
            this.M.setBounds(0, 0, (int) rectF.width(), (int) rectF.height());
            this.N.setBounds(this.M.getBounds());
            this.N.jumpToCurrentState();
            this.N.draw(canvas2);
            canvas2.translate(-f21, -f22);
        }
        if (this.f6261u0 < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f6261u0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.f6262v0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.A;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(x() + this.f6252l0.getTextWidth(this.F.toString()) + w() + this.X + this.f6242a0 + this.f6243b0 + this.f6245e0), this.E0);
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.F0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.A, this.B);
        } else {
            outline.setRoundRect(bounds, this.B);
            outline2 = outline;
        }
        outline2.setAlpha(this.f6261u0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (z(this.f6265y) || z(this.f6267z) || z(this.C)) {
            return true;
        }
        t6.e textAppearance = this.f6252l0.getTextAppearance();
        if (textAppearance == null || (colorStateList = textAppearance.j) == null || !colorStateList.isStateful()) {
            return (this.S && this.T != null && this.R) || A(this.H) || A(this.T) || z(this.f6264x0);
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i7) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i7);
        if (Y()) {
            zOnLayoutDirectionChanged |= b0.b.b(this.H, i7);
        }
        if (X()) {
            zOnLayoutDirectionChanged |= b0.b.b(this.T, i7);
        }
        if (Z()) {
            zOnLayoutDirectionChanged |= b0.b.b(this.M, i7);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i7) {
        boolean zOnLevelChange = super.onLevelChange(i7);
        if (Y()) {
            zOnLevelChange |= this.H.setLevel(i7);
        }
        if (X()) {
            zOnLevelChange |= this.T.setLevel(i7);
        }
        if (Z()) {
            zOnLevelChange |= this.M.setLevel(i7);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // w6.h, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final boolean onStateChange(int[] iArr) {
        if (this.F0) {
            super.onStateChange(iArr);
        }
        return C(iArr, this.f6268z0);
    }

    @Override // w6.h, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final void onTextSizeChange() {
        B();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f6261u0 != i7) {
            this.f6261u0 = i7;
            invalidateSelf();
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f6262v0 != colorFilter) {
            this.f6262v0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.f6264x0 != colorStateList) {
            this.f6264x0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // w6.h, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.f6266y0 != mode) {
            this.f6266y0 = mode;
            ColorStateList colorStateList = this.f6264x0;
            this.f6263w0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (Y()) {
            visible |= this.H.setVisible(z10, z11);
        }
        if (X()) {
            visible |= this.T.setVisible(z10, z11);
        }
        if (Z()) {
            visible |= this.M.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    public final void u(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        b0.b.b(drawable, b0.b.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.M) {
            if (drawable.isStateful()) {
                drawable.setState(this.f6268z0);
            }
            b0.a.h(drawable, this.O);
            return;
        }
        Drawable drawable2 = this.H;
        if (drawable == drawable2 && this.K) {
            b0.a.h(drawable2, this.I);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Y() || X()) {
            float f2 = this.X + this.Y;
            Drawable drawable = this.f6259s0 ? this.T : this.H;
            float intrinsicWidth = this.J;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (b0.b.a(this) == 0) {
                float f10 = rect.left + f2;
                rectF.left = f10;
                rectF.right = f10 + intrinsicWidth;
            } else {
                float f11 = rect.right - f2;
                rectF.right = f11;
                rectF.left = f11 - intrinsicWidth;
            }
            Drawable drawable2 = this.f6259s0 ? this.T : this.H;
            float fCeil = this.J;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(ViewUtils.dpToPx(this.f6246f0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float w() {
        if (!Y() && !X()) {
            return 0.0f;
        }
        float f2 = this.Y;
        Drawable drawable = this.f6259s0 ? this.T : this.H;
        float intrinsicWidth = this.J;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f2 + this.Z;
    }

    public final float x() {
        if (Z()) {
            return this.f6244c0 + this.P + this.d0;
        }
        return 0.0f;
    }

    public final float y() {
        return this.F0 ? h() : this.B;
    }
}
