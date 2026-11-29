package t5;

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
import i6.l;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class d extends i6.h implements Drawable.Callback, TextDrawableHelper.TextDrawableDelegate {
    public static final int[] M0 = {R.attr.state_enabled};
    public static final ShapeDrawable N0 = new ShapeDrawable(new OvalShape());
    public int A0;
    public ColorFilter B0;
    public PorterDuffColorFilter C0;
    public ColorStateList D0;
    public ColorStateList E;
    public PorterDuff.Mode E0;
    public ColorStateList F;
    public int[] F0;
    public float G;
    public ColorStateList G0;
    public float H;
    public WeakReference H0;
    public ColorStateList I;
    public TextUtils.TruncateAt I0;
    public float J;
    public boolean J0;
    public ColorStateList K;
    public int K0;
    public CharSequence L;
    public boolean L0;
    public boolean M;
    public Drawable N;
    public ColorStateList O;
    public float P;
    public boolean Q;
    public boolean R;
    public Drawable S;
    public RippleDrawable T;
    public ColorStateList U;
    public float V;
    public SpannableStringBuilder W;
    public boolean X;
    public boolean Y;
    public Drawable Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public ColorStateList f13129a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public n5.e f13130b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public n5.e f13131c0;
    public float d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f13132e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public float f13133f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public float f13134g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public float f13135h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public float f13136i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f13137j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public float f13138k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public final Context f13139l0;
    public final Paint m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public final Paint.FontMetrics f13140n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final RectF f13141o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final PointF f13142p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final Path f13143q0;
    public final TextDrawableHelper r0;
    public int s0;
    public int t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public int f13144u0;
    public int v0;
    public int w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public int f13145x0;
    public boolean y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public int f13146z0;

    public d(Context context, AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        this.H = -1.0f;
        this.m0 = new Paint(1);
        this.f13140n0 = new Paint.FontMetrics();
        this.f13141o0 = new RectF();
        this.f13142p0 = new PointF();
        this.f13143q0 = new Path();
        this.A0 = 255;
        this.E0 = PorterDuff.Mode.SRC_IN;
        this.H0 = new WeakReference(null);
        j(context);
        this.f13139l0 = context;
        TextDrawableHelper textDrawableHelper = new TextDrawableHelper(this);
        this.r0 = textDrawableHelper;
        this.L = "";
        textDrawableHelper.getTextPaint().density = context.getResources().getDisplayMetrics().density;
        int[] iArr = M0;
        setState(iArr);
        if (!Arrays.equals(this.F0, iArr)) {
            this.F0 = iArr;
            if (a0()) {
                D(getState(), iArr);
            }
        }
        this.J0 = true;
        N0.setTint(-1);
    }

    public static boolean A(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    public static boolean B(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    public static void b0(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public final void C() {
        c cVar = (c) this.H0.get();
        if (cVar != null) {
            Chip chip = (Chip) cVar;
            chip.c(chip.f5455v);
            chip.requestLayout();
            chip.invalidateOutline();
        }
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00a3  */
    public final boolean D(int[] iArr, int[] iArr2) {
        int colorForState;
        boolean z10;
        boolean z11;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList = this.E;
        int iB = b(colorStateList != null ? colorStateList.getColorForState(iArr, this.s0) : 0);
        boolean state = true;
        if (this.s0 != iB) {
            this.s0 = iB;
            zOnStateChange = true;
        }
        ColorStateList colorStateList2 = this.F;
        int iB2 = b(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.t0) : 0);
        if (this.t0 != iB2) {
            this.t0 = iB2;
            zOnStateChange = true;
        }
        int iC = u.a.c(iB2, iB);
        if ((this.f13144u0 != iC) | (this.f9808a.c == null)) {
            this.f13144u0 = iC;
            m(ColorStateList.valueOf(iC));
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.I;
        int colorForState2 = colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.v0) : 0;
        if (this.v0 != colorForState2) {
            this.v0 = colorForState2;
            zOnStateChange = true;
        }
        if (this.G0 != null) {
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            for (int i9 : iArr) {
                if (i9 == 16842910) {
                    z13 = true;
                } else if (i9 == 16842908 || i9 == 16842919 || i9 == 16843623) {
                    z14 = true;
                }
            }
            if (z13 && z14) {
                z12 = true;
            }
            if (z12) {
                colorForState = this.G0.getColorForState(iArr, this.w0);
            } else {
                colorForState = 0;
            }
        } else {
            colorForState = 0;
        }
        if (this.w0 != colorForState) {
            this.w0 = colorForState;
        }
        TextDrawableHelper textDrawableHelper = this.r0;
        int colorForState3 = (textDrawableHelper.getTextAppearance() == null || textDrawableHelper.getTextAppearance().f8854j == null) ? 0 : textDrawableHelper.getTextAppearance().f8854j.getColorForState(iArr, this.f13145x0);
        if (this.f13145x0 != colorForState3) {
            this.f13145x0 = colorForState3;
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
                    if (this.X) {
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
        if (this.y0 == z10 || this.Z == null) {
            z11 = false;
        } else {
            float fX = x();
            this.y0 = z10;
            if (fX != x()) {
                zOnStateChange = true;
                z11 = true;
            } else {
                z11 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList4 = this.D0;
        int colorForState4 = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.f13146z0) : 0;
        if (this.f13146z0 != colorForState4) {
            this.f13146z0 = colorForState4;
            ColorStateList colorStateList5 = this.D0;
            PorterDuff.Mode mode = this.E0;
            this.C0 = (colorStateList5 == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList5.getColorForState(getState(), 0), mode);
        } else {
            state = zOnStateChange;
        }
        if (B(this.N)) {
            state |= this.N.setState(iArr);
        }
        if (B(this.Z)) {
            state |= this.Z.setState(iArr);
        }
        if (B(this.S)) {
            int[] iArr3 = new int[iArr.length + iArr2.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            System.arraycopy(iArr2, 0, iArr3, iArr.length, iArr2.length);
            state |= this.S.setState(iArr3);
        }
        if (B(this.T)) {
            state |= this.T.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z11) {
            C();
        }
        return state;
    }

    public final void E(boolean z10) {
        if (this.X != z10) {
            this.X = z10;
            float fX = x();
            if (!z10 && this.y0) {
                this.y0 = false;
            }
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void F(Drawable drawable) {
        if (this.Z != drawable) {
            float fX = x();
            this.Z = drawable;
            float fX2 = x();
            b0(this.Z);
            v(this.Z);
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void G(ColorStateList colorStateList) {
        Drawable drawable;
        if (this.f13129a0 != colorStateList) {
            this.f13129a0 = colorStateList;
            if (this.Y && (drawable = this.Z) != null && this.X) {
                v.b.h(drawable, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void H(boolean z10) {
        if (this.Y != z10) {
            boolean zY = Y();
            this.Y = z10;
            boolean zY2 = Y();
            if (zY != zY2) {
                if (zY2) {
                    v(this.Z);
                } else {
                    b0(this.Z);
                }
                invalidateSelf();
                C();
            }
        }
    }

    public final void I(float f3) {
        if (this.H != f3) {
            this.H = f3;
            l lVarF = this.f9808a.f9792a.f();
            lVarF.c(f3);
            setShapeAppearanceModel(lVarF.a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final void J(Drawable drawable) {
        ?? r0;
        Object obj = this.N;
        if (obj == null) {
            r0 = 0;
        } else if (obj instanceof v.h) {
            r0 = obj;
            r0 = 0;
        }
        if (r0 != drawable) {
            float fX = x();
            this.N = drawable != null ? drawable.mutate() : null;
            float fX2 = x();
            b0(r0);
            if (Z()) {
                v(this.N);
            }
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void K(float f3) {
        if (this.P != f3) {
            float fX = x();
            this.P = f3;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void L(ColorStateList colorStateList) {
        this.Q = true;
        if (this.O != colorStateList) {
            this.O = colorStateList;
            if (Z()) {
                v.b.h(this.N, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void M(boolean z10) {
        if (this.M != z10) {
            boolean Z = Z();
            this.M = z10;
            boolean Z2 = Z();
            if (Z != Z2) {
                if (Z2) {
                    v(this.N);
                } else {
                    b0(this.N);
                }
                invalidateSelf();
                C();
            }
        }
    }

    public final void N(ColorStateList colorStateList) {
        if (this.I != colorStateList) {
            this.I = colorStateList;
            if (this.L0) {
                r(colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void O(float f3) {
        if (this.J != f3) {
            this.J = f3;
            this.m0.setStrokeWidth(f3);
            if (this.L0) {
                this.f9808a.f9799j = f3;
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
    public final void P(Drawable drawable) {
        ?? r0;
        Object obj = this.S;
        if (obj == null) {
            r0 = 0;
        } else if (obj instanceof v.h) {
            r0 = obj;
            r0 = 0;
        }
        if (r0 != drawable) {
            float fY = y();
            this.S = drawable != null ? drawable.mutate() : null;
            this.T = new RippleDrawable(g6.a.b(this.K), this.S, N0);
            float fY2 = y();
            b0(r0);
            if (a0()) {
                v(this.S);
            }
            invalidateSelf();
            if (fY != fY2) {
                C();
            }
        }
    }

    public final void Q(float f3) {
        if (this.f13137j0 != f3) {
            this.f13137j0 = f3;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void R(float f3) {
        if (this.V != f3) {
            this.V = f3;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void S(float f3) {
        if (this.f13136i0 != f3) {
            this.f13136i0 = f3;
            invalidateSelf();
            if (a0()) {
                C();
            }
        }
    }

    public final void T(ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            if (a0()) {
                v.b.h(this.S, colorStateList);
            }
            onStateChange(getState());
        }
    }

    public final void U(boolean z10) {
        if (this.R != z10) {
            boolean zA0 = a0();
            this.R = z10;
            boolean zA1 = a0();
            if (zA0 != zA1) {
                if (zA1) {
                    v(this.S);
                } else {
                    b0(this.S);
                }
                invalidateSelf();
                C();
            }
        }
    }

    public final void V(float f3) {
        if (this.f13133f0 != f3) {
            float fX = x();
            this.f13133f0 = f3;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void W(float f3) {
        if (this.f13132e0 != f3) {
            float fX = x();
            this.f13132e0 = f3;
            float fX2 = x();
            invalidateSelf();
            if (fX != fX2) {
                C();
            }
        }
    }

    public final void X(ColorStateList colorStateList) {
        if (this.K != colorStateList) {
            this.K = colorStateList;
            this.G0 = null;
            onStateChange(getState());
        }
    }

    public final boolean Y() {
        return this.Y && this.Z != null && this.y0;
    }

    public final boolean Z() {
        return this.M && this.N != null;
    }

    public final boolean a0() {
        return this.R && this.S != null;
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i9;
        RectF rectF;
        int i10;
        int i11;
        int i12;
        RectF rectF2;
        int iSave;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i9 = this.A0) == 0) {
            return;
        }
        int iSaveLayerAlpha = i9 < 255 ? canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, i9) : 0;
        boolean z10 = this.L0;
        Paint paint = this.m0;
        RectF rectF3 = this.f13141o0;
        if (!z10) {
            paint.setColor(this.s0);
            paint.setStyle(Paint.Style.FILL);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, z(), z(), paint);
        }
        if (!this.L0) {
            paint.setColor(this.t0);
            paint.setStyle(Paint.Style.FILL);
            ColorFilter colorFilter = this.B0;
            if (colorFilter == null) {
                colorFilter = this.C0;
            }
            paint.setColorFilter(colorFilter);
            rectF3.set(bounds);
            canvas.drawRoundRect(rectF3, z(), z(), paint);
        }
        if (this.L0) {
            super.draw(canvas);
        }
        if (this.J > 0.0f && !this.L0) {
            paint.setColor(this.v0);
            paint.setStyle(Paint.Style.STROKE);
            if (!this.L0) {
                ColorFilter colorFilter2 = this.B0;
                if (colorFilter2 == null) {
                    colorFilter2 = this.C0;
                }
                paint.setColorFilter(colorFilter2);
            }
            float f3 = bounds.left;
            float f10 = this.J / 2.0f;
            rectF3.set(f3 + f10, bounds.top + f10, bounds.right - f10, bounds.bottom - f10);
            float f11 = this.H - (this.J / 2.0f);
            canvas.drawRoundRect(rectF3, f11, f11, paint);
        }
        paint.setColor(this.w0);
        paint.setStyle(Paint.Style.FILL);
        rectF3.set(bounds);
        if (this.L0) {
            RectF rectF4 = new RectF(bounds);
            Path path = this.f13143q0;
            i6.g gVar = this.f9808a;
            this.x.a(gVar.f9792a, gVar.f9798i, rectF4, this.f9822w, path);
            d(canvas, paint, path, this.f9808a.f9792a, f());
        } else {
            canvas.drawRoundRect(rectF3, z(), z(), paint);
        }
        if (Z()) {
            w(bounds, rectF3);
            float f12 = rectF3.left;
            float f13 = rectF3.top;
            canvas.translate(f12, f13);
            this.N.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.N.draw(canvas);
            canvas.translate(-f12, -f13);
        }
        if (Y()) {
            w(bounds, rectF3);
            float f14 = rectF3.left;
            float f15 = rectF3.top;
            canvas.translate(f14, f15);
            this.Z.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
            this.Z.draw(canvas);
            canvas.translate(-f14, -f15);
        }
        if (!this.J0 || this.L == null) {
            rectF = rectF3;
            i10 = iSaveLayerAlpha;
            i11 = 0;
            i12 = 255;
        } else {
            PointF pointF = this.f13142p0;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            CharSequence charSequence = this.L;
            TextDrawableHelper textDrawableHelper = this.r0;
            if (charSequence != null) {
                float fX = x() + this.d0 + this.f13134g0;
                if (v.c.a(this) == 0) {
                    pointF.x = bounds.left + fX;
                } else {
                    pointF.x = bounds.right - fX;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                TextPaint textPaint = textDrawableHelper.getTextPaint();
                Paint.FontMetrics fontMetrics = this.f13140n0;
                textPaint.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / 2.0f);
            }
            rectF3.setEmpty();
            if (this.L != null) {
                float fX2 = x() + this.d0 + this.f13134g0;
                float fY = y() + this.f13138k0 + this.f13135h0;
                if (v.c.a(this) == 0) {
                    rectF3.left = bounds.left + fX2;
                    rectF3.right = bounds.right - fY;
                } else {
                    rectF3.left = bounds.left + fY;
                    rectF3.right = bounds.right - fX2;
                }
                rectF3.top = bounds.top;
                rectF3.bottom = bounds.bottom;
            }
            if (textDrawableHelper.getTextAppearance() != null) {
                textDrawableHelper.getTextPaint().drawableState = getState();
                textDrawableHelper.updateTextPaintDrawState(this.f13139l0);
            }
            textDrawableHelper.getTextPaint().setTextAlign(align);
            boolean z11 = Math.round(textDrawableHelper.getTextWidth(this.L.toString())) > Math.round(rectF3.width());
            if (z11) {
                iSave = canvas.save();
                canvas.clipRect(rectF3);
            } else {
                iSave = 0;
            }
            CharSequence charSequenceEllipsize = this.L;
            if (z11 && this.I0 != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textDrawableHelper.getTextPaint(), rectF3.width(), this.I0);
            }
            CharSequence charSequence2 = charSequenceEllipsize;
            rectF = rectF3;
            i10 = iSaveLayerAlpha;
            i11 = 0;
            i12 = 255;
            canvas.drawText(charSequence2, 0, charSequence2.length(), pointF.x, pointF.y, textDrawableHelper.getTextPaint());
            if (z11) {
                canvas.restoreToCount(iSave);
            }
        }
        if (a0()) {
            rectF.setEmpty();
            if (a0()) {
                float f16 = this.f13138k0 + this.f13137j0;
                if (v.c.a(this) == 0) {
                    float f17 = bounds.right - f16;
                    rectF2 = rectF;
                    rectF2.right = f17;
                    rectF2.left = f17 - this.V;
                } else {
                    rectF2 = rectF;
                    float f18 = bounds.left + f16;
                    rectF2.left = f18;
                    rectF2.right = f18 + this.V;
                }
                float fExactCenterY = bounds.exactCenterY();
                float f19 = this.V;
                float f20 = fExactCenterY - (f19 / 2.0f);
                rectF2.top = f20;
                rectF2.bottom = f20 + f19;
            } else {
                rectF2 = rectF;
            }
            float f21 = rectF2.left;
            float f22 = rectF2.top;
            canvas.translate(f21, f22);
            this.S.setBounds(i11, i11, (int) rectF2.width(), (int) rectF2.height());
            this.T.setBounds(this.S.getBounds());
            this.T.jumpToCurrentState();
            this.T.draw(canvas);
            canvas.translate(-f21, -f22);
        }
        if (this.A0 < i12) {
            canvas.restoreToCount(i10);
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.A0;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.B0;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.G;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(y() + this.r0.getTextWidth(this.L.toString()) + x() + this.d0 + this.f13134g0 + this.f13135h0 + this.f13138k0), this.K0);
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        if (this.L0) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline.setRoundRect(0, 0, getIntrinsicWidth(), (int) this.G, this.H);
        } else {
            outline.setRoundRect(bounds, this.H);
        }
        outline.setAlpha(this.A0 / 255.0f);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        f6.e textAppearance;
        ColorStateList colorStateList;
        return A(this.E) || A(this.F) || A(this.I) || !((textAppearance = this.r0.getTextAppearance()) == null || (colorStateList = textAppearance.f8854j) == null || !colorStateList.isStateful()) || ((this.Y && this.Z != null && this.X) || B(this.N) || B(this.Z) || A(this.D0));
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i9) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i9);
        if (Z()) {
            zOnLayoutDirectionChanged |= v.c.b(this.N, i9);
        }
        if (Y()) {
            zOnLayoutDirectionChanged |= v.c.b(this.Z, i9);
        }
        if (a0()) {
            zOnLayoutDirectionChanged |= v.c.b(this.S, i9);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i9) {
        boolean zOnLevelChange = super.onLevelChange(i9);
        if (Z()) {
            zOnLevelChange |= this.N.setLevel(i9);
        }
        if (Y()) {
            zOnLevelChange |= this.Z.setLevel(i9);
        }
        if (a0()) {
            zOnLevelChange |= this.S.setLevel(i9);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        if (this.L0) {
            super.onStateChange(iArr);
        }
        return D(iArr, this.F0);
    }

    @Override // i6.h, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public final void onTextSizeChange() {
        C();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j2) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j2);
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        if (this.A0 != i9) {
            this.A0 = i9;
            invalidateSelf();
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.B0 != colorFilter) {
            this.B0 = colorFilter;
            invalidateSelf();
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // i6.h, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.E0 != mode) {
            this.E0 = mode;
            ColorStateList colorStateList = this.D0;
            this.C0 = (colorStateList == null || mode == null) ? null : new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        boolean visible = super.setVisible(z10, z11);
        if (Z()) {
            visible |= this.N.setVisible(z10, z11);
        }
        if (Y()) {
            visible |= this.Z.setVisible(z10, z11);
        }
        if (a0()) {
            visible |= this.S.setVisible(z10, z11);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }

    public final void v(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        v.c.b(drawable, v.c.a(this));
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.S) {
            if (drawable.isStateful()) {
                drawable.setState(this.F0);
            }
            v.b.h(drawable, this.U);
            return;
        }
        Drawable drawable2 = this.N;
        if (drawable == drawable2 && this.Q) {
            v.b.h(drawable2, this.O);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    public final void w(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (Z() || Y()) {
            float f3 = this.d0 + this.f13132e0;
            Drawable drawable = this.y0 ? this.Z : this.N;
            float intrinsicWidth = this.P;
            if (intrinsicWidth <= 0.0f && drawable != null) {
                intrinsicWidth = drawable.getIntrinsicWidth();
            }
            if (v.c.a(this) == 0) {
                float f10 = rect.left + f3;
                rectF.left = f10;
                rectF.right = f10 + intrinsicWidth;
            } else {
                float f11 = rect.right - f3;
                rectF.right = f11;
                rectF.left = f11 - intrinsicWidth;
            }
            Drawable drawable2 = this.y0 ? this.Z : this.N;
            float fCeil = this.P;
            if (fCeil <= 0.0f && drawable2 != null) {
                fCeil = (float) Math.ceil(ViewUtils.dpToPx(this.f13139l0, 24));
                if (drawable2.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable2.getIntrinsicHeight();
                }
            }
            float fExactCenterY = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.top = fExactCenterY;
            rectF.bottom = fExactCenterY + fCeil;
        }
    }

    public final float x() {
        if (!Z() && !Y()) {
            return 0.0f;
        }
        float f3 = this.f13132e0;
        Drawable drawable = this.y0 ? this.Z : this.N;
        float intrinsicWidth = this.P;
        if (intrinsicWidth <= 0.0f && drawable != null) {
            intrinsicWidth = drawable.getIntrinsicWidth();
        }
        return intrinsicWidth + f3 + this.f13133f0;
    }

    public final float y() {
        if (a0()) {
            return this.f13136i0 + this.V + this.f13137j0;
        }
        return 0.0f;
    }

    public final float z() {
        return this.L0 ? h() : this.H;
    }
}
