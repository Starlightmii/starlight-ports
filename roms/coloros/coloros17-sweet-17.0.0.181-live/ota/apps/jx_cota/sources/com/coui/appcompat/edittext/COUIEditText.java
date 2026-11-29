package com.coui.appcompat.edittext;

import android.R;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Layout;
import android.text.Selection;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$string;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import i0.o0;
import java.util.Locale;
import java.util.WeakHashMap;
import org.apache.commons.lang3.StringUtils;
import s4.i;
import s4.j;
import s4.k;
import s4.l;
import s4.m;
import s4.n;
import s4.o;
import s4.p;
import s4.q;
import s4.r;
import s4.s;
import x3.c;

/* JADX INFO: loaded from: classes.dex */
public class COUIEditText extends AppCompatEditText {

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ int f3240r0 = 0;
    public final int A;
    public int B;
    public final RectF C;
    public ColorStateList D;
    public final ColorStateList E;
    public int F;
    public int G;
    public int H;
    public int I;
    public boolean J;
    public boolean K;
    public ValueAnimator L;
    public ValueAnimator M;
    public ValueAnimator N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final Paint R;
    public final Paint S;
    public final Paint T;
    public final Paint U;
    public final TextPaint V;
    public int W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public float f3241a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final int f3242b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final int f3243c0;
    public final int d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f3244e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f3245e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x3.b f3246f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public int f3247f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x3.b f3248g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f3249g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3250h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public boolean f3251h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Drawable f3252i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f3253i0;
    public Drawable j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public int f3254j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3255k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public View.OnFocusChangeListener f3256k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3257l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public View.OnTouchListener f3258l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3259m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public boolean f3260m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final m f3261n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public boolean f3262n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f3263o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public final s f3264o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public com.google.android.material.textfield.a f3265p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public final k f3266p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3267q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public final k f3268q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f3269r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public GradientDrawable f3270s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f3271t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f3272u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f3273v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final float f3274w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final float f3275x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final float f3276y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f3277z;

    public static class COUISavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<COUISavedState> CREATOR = new b();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f3278a;

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i7) {
            super.writeToParcel(parcel, i7);
            parcel.writeString(this.f3278a);
        }
    }

    public COUIEditText(Context context) {
        this(context, null);
    }

    private int getBoundsTop() {
        int i7 = this.f3272u;
        if (i7 == 1) {
            return this.f3243c0;
        }
        if (i7 == 2 || i7 == 3) {
            return (int) (this.f3244e.c() / 2.0f);
        }
        return 0;
    }

    private Drawable getBoxBackground() {
        int i7 = this.f3272u;
        if (i7 == 1 || i7 == 2) {
            return this.f3270s;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f2 = this.f3274w;
        float f10 = this.f3273v;
        float f11 = this.f3276y;
        float f12 = this.f3275x;
        return new float[]{f2, f2, f10, f10, f11, f11, f12, f12};
    }

    private int getModePaddingTop() {
        int i7 = this.f3272u;
        i iVar = this.f3244e;
        if (i7 != 1) {
            if (i7 == 2 || i7 == 3) {
                return this.f3242b0 + ((int) (iVar.c() / 2.0f));
            }
            return 0;
        }
        int i10 = this.f3243c0;
        TextPaint textPaint = iVar.f8909f;
        textPaint.setTextSize(iVar.f8914l);
        float fDescent = textPaint.descent() - textPaint.ascent();
        if (Locale.getDefault().getLanguage().equals("my")) {
            fDescent *= 1.3f;
        }
        return i10 + ((int) fDescent) + this.d0;
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f3269r)) {
            return;
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals("my");
        i iVar = this.f3244e;
        if (zEquals) {
            this.f3269r = charSequence;
            super.setHint(charSequence);
            iVar.k(null);
            return;
        }
        this.f3269r = charSequence;
        iVar.k(charSequence);
        if (!this.J) {
            f();
        }
        s sVar = this.f3264o0;
        if (sVar != null) {
            sVar.f8945b.k(iVar.f8923u);
        }
        setContentDescription(charSequence);
    }

    public final void a(float f2) {
        i iVar = this.f3244e;
        if (iVar.f8911h == f2) {
            return;
        }
        if (this.L == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.L = valueAnimator;
            valueAnimator.setInterpolator(this.f3246f);
            this.L.setDuration(200L);
            this.L.addUpdateListener(new l(this, 2));
        }
        this.L.setFloatValues(iVar.f8911h, f2);
        this.L.start();
    }

    public final void b() {
        int i7;
        if (this.f3270s == null) {
            return;
        }
        if (this.f3272u == 2 && this.G == 0) {
            this.G = this.E.getColorForState(getDrawableState(), this.E.getDefaultColor());
        }
        int i10 = this.f3277z;
        if (i10 > -1 && (i7 = this.B) != 0) {
            this.f3270s.setStroke(i10, i7);
        }
        this.f3270s.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    public final boolean c() {
        return this.f3267q && !TextUtils.isEmpty(this.f3269r) && (this.f3270s instanceof j);
    }

    public final boolean d() {
        if (this.f3257l) {
            String string = getText().toString();
            if (!(string == null ? false : TextUtils.isEmpty(string)) && hasFocus()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        m mVar;
        if (d() && (mVar = this.f3261n) != null && mVar.d(motionEvent)) {
            return true;
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Canvas canvas2 = canvas;
        if (getMaxLines() < 2 && this.f3251h0) {
            if (isFocused()) {
                if (this.f3249g0) {
                    setText(this.f3253i0);
                    setSelection(this.f3254j0 >= getSelectionEnd() ? getSelectionEnd() : this.f3254j0);
                }
                this.f3249g0 = false;
            } else if (this.V.measureText(String.valueOf(getText())) > getWidth() && !this.f3249g0) {
                this.f3253i0 = String.valueOf(getText());
                this.f3249g0 = true;
                setText(TextUtils.ellipsize(getText(), this.V, getWidth(), TextUtils.TruncateAt.END));
                if (this.P) {
                    setErrorState(true);
                }
            }
        }
        if (getHintTextColors() != this.D) {
            h(false, false);
        }
        int iSave = canvas2.save();
        canvas2.translate(getScrollX(), getScrollY());
        float lineSpacingExtra = 0.0f;
        if (this.f3267q || getText().length() == 0) {
            i iVar = this.f3244e;
            iVar.getClass();
            int iSave2 = canvas2.save();
            CharSequence charSequence = iVar.f8924v;
            TextPaint textPaint = iVar.f8908e;
            if (charSequence == null || !iVar.f8910g) {
                canvas2.drawText(StringUtils.SPACE, 0.0f, 0.0f, textPaint);
            } else {
                float f2 = iVar.f8921s;
                float f10 = iVar.f8922t;
                textPaint.ascent();
                textPaint.descent();
                float f11 = iVar.f8928z;
                float lineSpacingMultiplier = 1.0f;
                if (f11 != 1.0f) {
                    canvas2.scale(f11, f11, f2, f10);
                }
                EditText editText = iVar.f8905a;
                if (editText != null) {
                    lineSpacingExtra = editText.getLineSpacingExtra();
                    lineSpacingMultiplier = editText.getLineSpacingMultiplier();
                }
                CharSequence charSequence2 = iVar.G > 1 ? iVar.f8923u : iVar.f8924v;
                int length = charSequence2.length();
                RectF rectF = iVar.d;
                StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence2, 0, length, textPaint, (int) rectF.width()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setEllipsize(TextUtils.TruncateAt.END).setTextDirection(editText.getLayoutDirection() == 1 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR).setMaxLines(iVar.G).setLineSpacing(lineSpacingExtra, lineSpacingMultiplier).build();
                if (staticLayoutBuild != null) {
                    canvas2.save();
                    canvas2.translate(iVar.f8926x ? rectF.left - iVar.F : rectF.left + iVar.F, f10 - staticLayoutBuild.getLineBaseline(0));
                    staticLayoutBuild.draw(canvas2);
                    canvas2.restore();
                }
            }
            canvas2.restoreToCount(iSave2);
        } else {
            canvas2.drawText(StringUtils.SPACE, 0.0f, 0.0f, this.U);
        }
        GradientDrawable gradientDrawable = this.f3270s;
        s sVar = this.f3264o0;
        if (gradientDrawable != null && this.f3272u == 2) {
            if (getScrollX() != 0) {
                j();
            }
            if (sVar.f8953l) {
                GradientDrawable gradientDrawable2 = this.f3270s;
                int i7 = this.B;
                sVar.f8949g.setBounds(gradientDrawable2.getBounds());
                if (gradientDrawable2 instanceof j) {
                    j jVar = sVar.f8949g;
                    RectF rectF2 = ((j) gradientDrawable2).f8930b;
                    jVar.getClass();
                    jVar.a(rectF2.left, rectF2.top, rectF2.right, rectF2.bottom);
                }
                sVar.f8949g.setStroke(sVar.f8948f, s.a(i7, sVar.f8947e, sVar.f8957p));
                sVar.f8949g.draw(canvas2);
            } else {
                this.f3270s.draw(canvas2);
            }
        }
        if (this.f3272u == 1) {
            int height = getHeight();
            this.R.setAlpha(this.W);
            if (isEnabled()) {
                if (sVar.f8953l) {
                    int width = getWidth();
                    int width2 = (int) (this.f3241a0 * getWidth());
                    Paint paint = this.S;
                    Paint paint2 = this.R;
                    sVar.f8951i.setColor(s.a(paint.getColor(), sVar.f8947e, sVar.f8957p));
                    float f12 = height;
                    canvas.drawRect(0.0f, height - sVar.f8948f, width, f12, sVar.f8951i);
                    sVar.f8951i.setColor(s.a(paint2.getColor(), sVar.f8947e, sVar.f8957p));
                    canvas2 = canvas;
                    canvas2.drawRect(0.0f, height - sVar.f8948f, width2, f12, sVar.f8951i);
                } else {
                    if (!this.f3262n0) {
                        canvas.drawRect(0.0f, height - this.f3277z, getWidth(), height, this.S);
                    }
                    if (hasFocus()) {
                        canvas2 = canvas;
                        canvas2.drawRect(0.0f, height - this.A, this.f3241a0 * getWidth(), height, this.R);
                    }
                }
            } else if (!this.f3262n0) {
                canvas2.drawRect(0.0f, height - this.f3277z, getWidth(), height, this.T);
            }
            canvas2 = canvas;
        }
        canvas2.restoreToCount(iSave);
        super.draw(canvas);
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0105  */
    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        x3.b bVar = this.f3248g;
        boolean z10 = true;
        if (this.O) {
            return;
        }
        this.O = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        if (this.f3267q) {
            WeakHashMap weakHashMap = o0.f6329a;
            h(isLaidOut() && isEnabled(), false);
        } else {
            h(false, false);
        }
        if (this.f3272u == 1) {
            if (!isEnabled()) {
                this.f3241a0 = 0.0f;
            } else if (hasFocus()) {
                if (!this.Q) {
                    if (this.M == null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        this.M = valueAnimator;
                        valueAnimator.setInterpolator(bVar);
                        this.M.setDuration(250L);
                        this.M.addUpdateListener(new l(this, 0));
                    }
                    this.W = 255;
                    this.M.setFloatValues(0.0f, 1.0f);
                    ValueAnimator valueAnimator2 = this.N;
                    if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                        this.N.cancel();
                    }
                    this.M.start();
                    this.Q = true;
                }
            } else if (this.Q) {
                if (this.N == null) {
                    ValueAnimator valueAnimator3 = new ValueAnimator();
                    this.N = valueAnimator3;
                    valueAnimator3.setInterpolator(bVar);
                    this.N.setDuration(250L);
                    this.N.addUpdateListener(new l(this, 1));
                }
                this.N.setIntValues(255, 0);
                this.N.start();
                this.Q = false;
            }
        }
        if (this.f3267q) {
            j();
            k();
            i iVar = this.f3244e;
            if (iVar != null) {
                iVar.B = drawableState;
                ColorStateList colorStateList3 = iVar.f8916n;
                if ((colorStateList3 == null || !colorStateList3.isStateful()) && ((colorStateList = iVar.f8915m) == null || !colorStateList.isStateful())) {
                    z10 = false;
                } else {
                    iVar.f();
                }
                i iVar2 = this.f3264o0.f8945b;
                iVar2.B = drawableState;
                ColorStateList colorStateList4 = iVar2.f8916n;
                if ((colorStateList4 != null && colorStateList4.isStateful()) || ((colorStateList2 = iVar2.f8915m) != null && colorStateList2.isStateful())) {
                    iVar2.f();
                }
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (z10) {
            invalidate();
        }
        this.O = false;
    }

    public final void e() {
        int i7 = this.f3272u;
        if (i7 == 0) {
            this.f3270s = null;
        } else if (i7 == 2 && this.f3267q && !(this.f3270s instanceof j)) {
            this.f3270s = new j();
        } else if (this.f3270s == null) {
            this.f3270s = new GradientDrawable();
        }
        j();
    }

    public final void f() {
        float fMeasureText;
        float f2;
        float f10;
        if (c()) {
            i iVar = this.f3244e;
            boolean z10 = iVar.f8905a.getLayoutDirection() == 1;
            float fMeasureText2 = 0.0f;
            TextPaint textPaint = iVar.f8909f;
            Rect rect = iVar.f8907c;
            if (z10) {
                float f11 = rect.right;
                if (iVar.f8923u == null) {
                    fMeasureText = 0.0f;
                } else {
                    textPaint.setTextSize(iVar.f8914l);
                    CharSequence charSequence = iVar.f8923u;
                    fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
                }
                f2 = f11 - fMeasureText;
            } else {
                f2 = rect.left;
            }
            RectF rectF = this.C;
            rectF.left = f2;
            rectF.top = rect.top;
            if (z10) {
                f10 = rect.right;
            } else {
                if (iVar.f8923u != null) {
                    textPaint.setTextSize(iVar.f8914l);
                    CharSequence charSequence2 = iVar.f8923u;
                    fMeasureText2 = textPaint.measureText(charSequence2, 0, charSequence2.length());
                }
                f10 = fMeasureText2 + f2;
            }
            rectF.right = f10;
            float fC = iVar.c() + rect.top;
            float f12 = rectF.left;
            float f13 = this.f3271t;
            rectF.left = f12 - f13;
            rectF.top -= f13;
            rectF.right += f13;
            rectF.bottom = fC + f13;
            j jVar = (j) this.f3270s;
            jVar.getClass();
            jVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void g(boolean z10) {
        boolean zIsEmpty = TextUtils.isEmpty(getText().toString());
        k kVar = this.f3266p0;
        if (zIsEmpty) {
            if ((getGravity() & 7) == 1) {
                setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
            }
            if (this.f3259m) {
                setCompoundDrawablesRelative(null, null, null, null);
            } else {
                post(kVar);
            }
            this.f3259m = false;
            return;
        }
        if (!z10) {
            if (this.f3259m) {
                if ((getGravity() & 7) == 1) {
                    setPaddingRelative(0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
                }
                post(kVar);
                this.f3259m = false;
                return;
            }
            return;
        }
        if (this.f3252i == null || this.f3259m) {
            return;
        }
        if ((getGravity() & 7) == 1) {
            setPaddingRelative(getCompoundDrawablePadding() + this.f3245e0, getPaddingTop(), getPaddingEnd(), getPaddingBottom());
        }
        if (this.f3257l && this.f3260m0) {
            post(this.f3268q0);
        }
        this.f3259m = true;
    }

    public Rect getBackgroundRect() {
        int i7 = this.f3272u;
        if ((i7 == 1 || i7 == 2 || i7 == 3) && getBoxBackground() != null) {
            getBoxBackground().getBounds();
        }
        return null;
    }

    public int getBoxStrokeColor() {
        return this.G;
    }

    public String getCouiEditTexttNoEllipsisText() {
        return this.f3249g0 ? this.f3253i0 : String.valueOf(getText());
    }

    public int getDeleteButtonLeft() {
        Drawable drawable = this.f3252i;
        return ((getRight() - getLeft()) - getPaddingRight()) - (drawable != null ? drawable.getIntrinsicWidth() : 0);
    }

    public int getDeleteIconWidth() {
        return this.f3245e0;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.f3267q) {
            return this.f3269r;
        }
        return null;
    }

    public int getLabelMarginTop() {
        if (this.f3267q) {
            return (int) (this.f3244e.c() / 2.0f);
        }
        return 0;
    }

    public p getTextDeleteListener() {
        return null;
    }

    public final void h(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        ColorStateList colorStateList2 = this.D;
        i iVar = this.f3244e;
        if (colorStateList2 != null) {
            this.D = getHintTextColors();
            if (iVar != null) {
                ColorStateList colorStateList3 = this.E;
                if (iVar.f8916n != colorStateList3) {
                    iVar.f8916n = colorStateList3;
                    iVar.f();
                }
                ColorStateList colorStateList4 = this.D;
                if (iVar.f8915m != colorStateList4) {
                    iVar.f8915m = colorStateList4;
                    iVar.f();
                }
            }
        }
        if (iVar != null) {
            if (!zIsEnabled) {
                ColorStateList colorStateListValueOf = ColorStateList.valueOf(this.H);
                if (iVar.f8916n != colorStateListValueOf) {
                    iVar.f8916n = colorStateListValueOf;
                    iVar.f();
                }
                ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(this.H);
                if (iVar.f8915m != colorStateListValueOf2) {
                    iVar.f8915m = colorStateListValueOf2;
                    iVar.f();
                }
            } else if (hasFocus() && (colorStateList = this.E) != null && iVar.f8916n != colorStateList) {
                iVar.f8916n = colorStateList;
                iVar.f();
            }
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z11 || this.J) {
                ValueAnimator valueAnimator = this.L;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.L.cancel();
                }
                if (z10 && this.K) {
                    a(1.0f);
                } else {
                    iVar.i(1.0f);
                }
                this.J = false;
                if (c()) {
                    f();
                }
            }
        } else if ((z11 || !this.J) && this.f3267q) {
            if (this.f3270s != null) {
                Log.d("COUIEditText", "mBoxBackground: " + this.f3270s.getBounds());
            }
            ValueAnimator valueAnimator2 = this.L;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.L.cancel();
            }
            if (z10 && this.K) {
                a(0.0f);
            } else {
                iVar.i(0.0f);
            }
            if (c() && !((j) this.f3270s).f8930b.isEmpty() && c()) {
                ((j) this.f3270s).a(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.J = true;
        }
        s sVar = this.f3264o0;
        if (sVar == null || iVar == null) {
            return;
        }
        ColorStateList colorStateList5 = iVar.f8916n;
        sVar.f8950h = iVar.f8915m;
        i iVar2 = sVar.f8945b;
        if (iVar2.f8916n != colorStateList5) {
            iVar2.f8916n = colorStateList5;
            iVar2.f();
        }
        ColorStateList colorStateList6 = sVar.f8950h;
        if (iVar2.f8915m != colorStateList6) {
            iVar2.f8915m = colorStateList6;
            iVar2.f();
        }
    }

    public final void i() {
        int modePaddingTop = getModePaddingTop();
        int paddingRight = getLayoutDirection() == 1 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = getLayoutDirection() == 1 ? getPaddingLeft() : getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = o0.f6329a;
        setPaddingRelative(paddingRight, modePaddingTop, paddingLeft, paddingBottom);
    }

    public final void j() {
        if (this.f3272u == 0 || this.f3270s == null || getRight() == 0) {
            return;
        }
        this.f3270s.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        b();
    }

    public final void k() {
        int i7;
        if (this.f3270s == null || (i7 = this.f3272u) == 0 || i7 != 2) {
            return;
        }
        if (!isEnabled()) {
            this.B = this.H;
        } else if (hasFocus()) {
            this.B = this.G;
        } else {
            this.B = this.F;
        }
        b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        float f2;
        float f10;
        super.onDraw(canvas);
        s sVar = this.f3264o0;
        if (sVar.f8955n && sVar.f8953l) {
            int iSave = canvas.save();
            if (sVar.b()) {
                canvas.translate(-sVar.f8958q, 0.0f);
            } else {
                canvas.translate(sVar.f8958q, 0.0f);
            }
            COUIEditText cOUIEditText = sVar.f8944a;
            int compoundPaddingStart = cOUIEditText.getCompoundPaddingStart();
            int compoundPaddingEnd = cOUIEditText.getCompoundPaddingEnd();
            int width = cOUIEditText.getWidth();
            int i7 = width - compoundPaddingEnd;
            int i10 = i7 - compoundPaddingStart;
            float x5 = cOUIEditText.getX() + i7 + cOUIEditText.getScrollX();
            float f11 = i10;
            float scrollX = (sVar.f8960s - cOUIEditText.getScrollX()) - f11;
            Rect rect = s.f8943u;
            cOUIEditText.getLineBounds(0, rect);
            int iSave2 = canvas.save();
            if (sVar.b()) {
                canvas.translate(compoundPaddingEnd, rect.top);
            } else {
                canvas.translate(compoundPaddingStart, rect.top);
            }
            int iSave3 = canvas.save();
            if (cOUIEditText.getBottom() - cOUIEditText.getTop() == sVar.f8961t && sVar.f8960s > f11) {
                if (sVar.b()) {
                    canvas.clipRect(cOUIEditText.getScrollX() + i10, 0.0f, cOUIEditText.getScrollX(), sVar.f8961t);
                } else {
                    canvas.translate(-scrollX, 0.0f);
                    canvas.clipRect(cOUIEditText.getScrollX(), 0.0f, x5, sVar.f8961t);
                }
            }
            Layout layout = cOUIEditText.getLayout();
            layout.getPaint().setColor(sVar.f8946c.getDefaultColor());
            layout.draw(canvas);
            canvas.restoreToCount(iSave3);
            canvas.restoreToCount(iSave2);
            switch (cOUIEditText.getTextAlignment()) {
                case 1:
                    int gravity = cOUIEditText.getGravity() & 8388615;
                    if (gravity == 1) {
                        alignment = Layout.Alignment.ALIGN_CENTER;
                    } else if (gravity == 3) {
                        alignment = !sVar.b() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
                    } else if (gravity == 5) {
                        alignment = !sVar.b() ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
                    } else if (gravity != 8388611 && gravity == 8388613) {
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    } else {
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                    }
                    break;
                case 2:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                case 3:
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break;
                case 4:
                    alignment = Layout.Alignment.ALIGN_CENTER;
                    break;
                case 5:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
                case 6:
                    alignment = Layout.Alignment.ALIGN_OPPOSITE;
                    break;
                default:
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                    break;
            }
            sVar.j.setColor(Color.argb((int) (sVar.f8959r * 255.0f), Color.red(sVar.f8947e), Color.green(sVar.f8947e), Color.blue(sVar.f8947e)));
            Layout.Alignment alignment3 = Layout.Alignment.ALIGN_NORMAL;
            if ((alignment != alignment3 || sVar.b()) && (!(alignment == (alignment2 = Layout.Alignment.ALIGN_OPPOSITE) && sVar.b()) && (!(alignment == alignment3 && sVar.b()) && (alignment != alignment2 || sVar.b())))) {
                float f12 = ((compoundPaddingStart + width) - compoundPaddingEnd) / 2.0f;
                float f13 = sVar.f8960s;
                f2 = f12 - (f13 / 2.0f);
                f10 = f2 + f13;
            } else {
                f2 = compoundPaddingStart;
                f10 = f2;
            }
            canvas.drawRect(f2, rect.top, f10, rect.bottom, sVar.j);
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z10, int i7, Rect rect) {
        super.onFocusChanged(z10, i7, rect);
        if (this.f3257l) {
            g(z10);
        }
        View.OnFocusChangeListener onFocusChangeListener = this.f3256k0;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(this, z10);
        }
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        if (!this.f3257l || i7 != 67) {
            return super.onKeyDown(i7, keyEvent);
        }
        super.onKeyDown(i7, keyEvent);
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i7, int i10, int i11, int i12) {
        super.onLayout(z10, i7, i10, i11, i12);
        if (this.f3270s != null) {
            j();
        }
        if (this.f3267q) {
            i();
        }
        int compoundPaddingLeft = getCompoundPaddingLeft();
        int width = getWidth() - getCompoundPaddingRight();
        int i13 = this.f3272u;
        int labelMarginTop = 0;
        if (i13 != 1) {
            if (i13 != 2 && i13 != 3) {
                labelMarginTop = getPaddingTop();
            } else if (getBoxBackground() != null) {
                labelMarginTop = getBoxBackground().getBounds().top - getLabelMarginTop();
            }
        } else if (getBoxBackground() != null) {
            labelMarginTop = getBoxBackground().getBounds().top;
        }
        int compoundPaddingTop = getCompoundPaddingTop();
        int height = getHeight() - getCompoundPaddingBottom();
        i iVar = this.f3244e;
        iVar.h(compoundPaddingLeft, compoundPaddingTop, width, height);
        iVar.g(compoundPaddingLeft, labelMarginTop, width, getHeight() - getCompoundPaddingBottom());
        iVar.f();
        if (c() && !this.J) {
            f();
        }
        s sVar = this.f3264o0;
        sVar.getClass();
        Rect rect = iVar.f8906b;
        int i14 = rect.left;
        int i15 = rect.top;
        int i16 = rect.right;
        int i17 = rect.bottom;
        i iVar2 = sVar.f8945b;
        iVar2.h(i14, i15, i16, i17);
        Rect rect2 = iVar.f8907c;
        iVar2.g(rect2.left, rect2.top, rect2.right, rect2.bottom);
        iVar2.f();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i7, int i10) {
        super.onMeasure(i7, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        String str;
        if (getMaxLines() < 2 && this.f3251h0 && (parcelable instanceof COUISavedState) && (str = ((COUISavedState) parcelable).f3278a) != null) {
            setText(str);
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (getMaxLines() >= 2 || !this.f3251h0 || isFocused()) {
            return parcelableOnSaveInstanceState;
        }
        COUISavedState cOUISavedState = new COUISavedState(parcelableOnSaveInstanceState);
        cOUISavedState.f3278a = getCouiEditTexttNoEllipsisText();
        return cOUISavedState;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f3260m0 && this.f3257l && !TextUtils.isEmpty(getText()) && hasFocus()) {
            Rect rect = new Rect();
            int compoundPaddingLeft = getLayoutDirection() == 1 ? (getCompoundPaddingLeft() - this.f3245e0) - getCompoundDrawablePadding() : (getWidth() - getCompoundPaddingRight()) + getCompoundDrawablePadding();
            int i7 = this.f3245e0 + compoundPaddingLeft;
            int compoundPaddingTop = getCompoundPaddingTop() + ((((getHeight() - getCompoundPaddingTop()) - getCompoundPaddingBottom()) - this.f3245e0) / 2);
            rect.set(compoundPaddingLeft, compoundPaddingTop, i7, this.f3245e0 + compoundPaddingTop);
            boolean zContains = rect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
            if (this.f3259m && zContains) {
                int action = motionEvent.getAction();
                if (action == 0) {
                    this.f3255k = true;
                    return true;
                }
                if (action != 1) {
                    if (action == 2 && this.f3255k) {
                        return true;
                    }
                } else if (this.f3255k) {
                    Editable text = getText();
                    text.delete(0, text.length());
                    this.f3255k = false;
                    return true;
                }
            }
        }
        View.OnTouchListener onTouchListener = this.f3258l0;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        this.f3254j0 = getSelectionEnd();
        return zOnTouchEvent;
    }

    public void setBoxBackgroundMode(int i7) {
        if (i7 == this.f3272u) {
            return;
        }
        this.f3272u = i7;
        e();
    }

    public void setBoxStrokeColor(int i7) {
        if (this.G != i7) {
            this.G = i7;
            this.R.setColor(i7);
            k();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        if (drawable3 != null) {
            drawable3.getBounds().width();
        }
    }

    public void setCouiEditTexttNoEllipsisText(String str) {
        this.f3253i0 = str;
        setText(str);
    }

    public void setCustomEditTextOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f3258l0 = onTouchListener;
    }

    public void setDefaultStrokeColor(int i7) {
        if (this.F != i7) {
            this.F = i7;
            this.S.setColor(i7);
            k();
        }
    }

    public void setDisabledStrokeColor(int i7) {
        if (this.H != i7) {
            this.H = i7;
            this.T.setColor(i7);
            k();
        }
    }

    public void setEditFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.f3256k0 = onFocusChangeListener;
    }

    public void setEditTextColor(int i7) {
        setTextColor(i7);
        this.f3264o0.f8946c = getTextColors();
    }

    public void setEditTextDeleteIconNormal(Drawable drawable) {
        if (drawable != null) {
            this.f3252i = drawable;
            this.f3245e0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f3252i.getIntrinsicHeight();
            this.f3247f0 = intrinsicHeight;
            this.f3252i.setBounds(0, 0, this.f3245e0, intrinsicHeight);
            invalidate();
        }
    }

    public void setEditTextDeleteIconPressed(Drawable drawable) {
        if (drawable != null) {
            this.j = drawable;
            drawable.setBounds(0, 0, this.f3245e0, this.f3247f0);
            invalidate();
        }
    }

    public void setEditTextErrorColor(int i7) {
        if (i7 != this.I) {
            this.I = i7;
            this.f3264o0.f8947e = i7;
            invalidate();
        }
    }

    public void setErrorState(boolean z10) {
        this.P = z10;
        this.f3264o0.c(z10, true, true);
    }

    public void setFastDeletable(boolean z10) {
        if (this.f3257l != z10) {
            this.f3257l = z10;
            if (z10 && this.f3265p == null) {
                com.google.android.material.textfield.a aVar = new com.google.android.material.textfield.a(6, this);
                this.f3265p = aVar;
                addTextChangedListener(aVar);
            }
        }
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f3267q) {
            this.f3267q = z10;
            if (!z10) {
                if (!TextUtils.isEmpty(this.f3269r) && TextUtils.isEmpty(getHint())) {
                    setHint(this.f3269r);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (TextUtils.isEmpty(hint)) {
                return;
            }
            if (TextUtils.isEmpty(this.f3269r)) {
                setTopHint(hint);
            }
            setHint((CharSequence) null);
        }
    }

    public void setInputConnectionListener(n nVar) {
    }

    public void setIsEllipsisEnabled(boolean z10) {
        this.f3251h0 = z10;
    }

    public void setJustShowFocusLine(boolean z10) {
        this.f3262n0 = z10;
    }

    public void setOnTextDeletedListener(p pVar) {
    }

    public void setShowDeleteIcon(boolean z10) {
        this.f3260m0 = z10;
    }

    @Override // android.widget.EditText, android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        super.setText(charSequence, bufferType);
        Selection.setSelection(getText(), length());
    }

    public void setTextDeletedListener(o oVar) {
    }

    public void setTopHint(CharSequence charSequence) {
        setHintInternal(charSequence);
    }

    public void setmHintAnimationEnabled(boolean z10) {
        this.K = z10;
    }

    public COUIEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.editTextStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @SuppressLint({"WrongConstant"})
    public COUIEditText(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        int i10 = 2;
        i iVar = new i(this);
        this.f3244e = iVar;
        int i11 = 0;
        this.f3255k = false;
        this.f3257l = false;
        this.f3259m = false;
        this.f3263o = null;
        this.f3265p = null;
        int i12 = 1;
        this.f3277z = 1;
        this.A = 3;
        this.C = new RectF();
        this.f3249g0 = false;
        this.f3251h0 = false;
        this.f3253i0 = "";
        this.f3254j0 = 0;
        this.f3260m0 = true;
        this.f3262n0 = false;
        this.f3266p0 = new k(this, 0);
        this.f3268q0 = new k(this, 1);
        if (attributeSet != null) {
            this.f3250h = attributeSet.getStyleAttribute();
        }
        if (this.f3250h == 0) {
            this.f3250h = i7;
        }
        int[] iArr = R$styleable.COUIEditText;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i7, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_quickDelete, false);
        this.I = typedArrayObtainStyledAttributes.getColor(R$styleable.COUIEditText_couiEditTextErrorColor, x1.j.d(context, R$attr.couiColorErrorTextBg));
        this.f3252i = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconNormal);
        this.j = typedArrayObtainStyledAttributes.getDrawable(R$styleable.COUIEditText_couiEditTextDeleteIconPressed);
        this.f3251h0 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiEditTextIsEllipsis, true);
        int i13 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiEditTextHintLines, 1);
        iVar.G = Math.min(3, Math.max(1, i13));
        typedArrayObtainStyledAttributes.recycle();
        setFastDeletable(z10);
        Drawable drawable = this.f3252i;
        if (drawable != null) {
            this.f3245e0 = drawable.getIntrinsicWidth();
            int intrinsicHeight = this.f3252i.getIntrinsicHeight();
            this.f3247f0 = intrinsicHeight;
            this.f3252i.setBounds(0, 0, this.f3245e0, intrinsicHeight);
        }
        Drawable drawable2 = this.j;
        if (drawable2 != null) {
            drawable2.setBounds(0, 0, this.f3245e0, this.f3247f0);
        }
        float dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.coui_edit_text_hint_start_padding);
        if (dimensionPixelSize > 0.0f) {
            iVar.F = dimensionPixelSize;
        }
        m mVar = new m(this, this);
        this.f3261n = mVar;
        o0.j(this, mVar);
        setImportantForAccessibility(1);
        this.f3263o = context.getString(R$string.coui_slide_delete);
        mVar.g(-1, 1);
        s sVar = new s(this, i13);
        this.f3264o0 = sVar;
        iVar.E = new c();
        iVar.f();
        iVar.D = new c();
        iVar.f();
        if (iVar.j != 8388659) {
            iVar.j = 8388659;
            iVar.f();
        }
        this.f3246f = new x3.b(2);
        this.f3248g = new x3.b(1);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i7, R$style.Widget_COUI_EditText_HintAnim_Line);
        this.f3267q = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        setTopHint(typedArrayObtainStyledAttributes2.getText(R$styleable.COUIEditText_android_hint));
        if (this.f3267q) {
            this.K = typedArrayObtainStyledAttributes2.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        }
        this.f3242b0 = typedArrayObtainStyledAttributes2.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = typedArrayObtainStyledAttributes2.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.f3273v = dimension;
        this.f3274w = dimension;
        this.f3275x = dimension;
        this.f3276y = dimension;
        this.G = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiStrokeColor, x1.j.e(context, R$attr.couiColorPrimary, 0));
        this.f3277z = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.A = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_couiFocusStrokeWidth, this.A);
        context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding);
        if (this.f3267q) {
            this.f3271t = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
            this.f3243c0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
            this.d0 = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        }
        int i14 = typedArrayObtainStyledAttributes2.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i14);
        if (this.f3272u != 0) {
            setBackgroundDrawable(null);
        }
        int i15 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes2.hasValue(i15)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes2.getColorStateList(i15);
            this.D = colorStateList;
            this.E = colorStateList;
        }
        this.F = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiDefaultStrokeColor, 0);
        this.H = typedArrayObtainStyledAttributes2.getColor(R$styleable.COUIEditText_couiDisabledStrokeColor, 0);
        String string = typedArrayObtainStyledAttributes2.getString(R$styleable.COUIEditText_couiEditTextNoEllipsisText);
        this.f3253i0 = string;
        setText(string);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes2.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0);
        ColorStateList colorStateList2 = typedArrayObtainStyledAttributes2.getColorStateList(R$styleable.COUIEditText_collapsedTextColor);
        iVar.f8916n = colorStateList2;
        float f2 = dimensionPixelSize2;
        iVar.f8914l = f2;
        iVar.f();
        this.E = iVar.f8916n;
        h(false, false);
        i iVar2 = sVar.f8945b;
        iVar2.f8916n = colorStateList2;
        iVar2.f8914l = f2;
        iVar2.f();
        if (i14 == 2) {
            Typeface.create("sans-serif-medium", 0);
            q5.a.a(iVar.f8908e);
            q5.a.a(iVar.f8909f);
            iVar.f();
        }
        typedArrayObtainStyledAttributes2.recycle();
        this.U = new Paint();
        TextPaint textPaint = new TextPaint();
        this.V = textPaint;
        textPaint.setTextSize(getTextSize());
        Paint paint = new Paint();
        this.S = paint;
        paint.setColor(this.F);
        Paint paint2 = new Paint();
        this.T = paint2;
        paint2.setColor(this.H);
        Paint paint3 = new Paint();
        this.R = paint3;
        paint3.setColor(this.G);
        e();
        float textSize = getTextSize();
        if (iVar.f8913k != textSize) {
            iVar.f8913k = textSize;
            iVar.f();
        }
        int gravity = getGravity();
        int i16 = (gravity & (-113)) | 48;
        if (iVar.j != i16) {
            iVar.j = i16;
            iVar.f();
        }
        if (iVar.f8912i != gravity) {
            iVar.f8912i = gravity;
            iVar.f();
        }
        if (this.D == null) {
            this.D = getHintTextColors();
        }
        boolean zEquals = Locale.getDefault().getLanguage().equals("my");
        if (!zEquals) {
            setHint(this.f3267q ? null : "");
        }
        if (TextUtils.isEmpty(this.f3269r) && !zEquals) {
            setTopHint(getHint());
            setHint(this.f3267q ? null : "");
        }
        h(false, true);
        if (this.f3267q) {
            i();
        }
        int i17 = this.I;
        int i18 = this.A;
        int i19 = this.f3272u;
        float[] cornerRadiiAsArray = getCornerRadiiAsArray();
        sVar.f8946c = getTextColors();
        sVar.d = getHighlightColor();
        sVar.f8947e = i17;
        sVar.f8948f = i18;
        if (i19 == 2) {
            Typeface.create("sans-serif-medium", 0);
            q5.a.a(iVar2.f8908e);
            q5.a.a(iVar2.f8909f);
            iVar2.f();
        }
        float f10 = iVar.f8913k;
        if (iVar2.f8913k != f10) {
            iVar2.f8913k = f10;
            iVar2.f();
        }
        int i20 = iVar.j;
        if (iVar2.j != i20) {
            iVar2.j = i20;
            iVar2.f();
        }
        int i21 = iVar.f8912i;
        if (iVar2.f8912i != i21) {
            iVar2.f8912i = i21;
            iVar2.f();
        }
        j jVar = new j();
        sVar.f8949g = jVar;
        jVar.setCornerRadii(cornerRadiiAsArray);
        sVar.f8951i = new Paint();
        sVar.j = new Paint();
        float dimension2 = getResources().getDimension(R$dimen.coui_edit_text_shake_amplitude);
        x3.b bVar = new x3.b(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(bVar);
        valueAnimatorOfFloat.setDuration(217L);
        valueAnimatorOfFloat.addUpdateListener(new q(sVar, i11));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, dimension2);
        valueAnimatorOfFloat2.setInterpolator(new r());
        valueAnimatorOfFloat2.setDuration(450L);
        valueAnimatorOfFloat2.addUpdateListener(new q(sVar, i12));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 0.3f);
        valueAnimatorOfFloat3.setInterpolator(bVar);
        valueAnimatorOfFloat3.setDuration(133L);
        valueAnimatorOfFloat3.setStartDelay(80L);
        valueAnimatorOfFloat3.addUpdateListener(new q(sVar, i10));
        AnimatorSet animatorSet = new AnimatorSet();
        sVar.f8952k = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2, valueAnimatorOfFloat3);
        sVar.f8952k.addListener(new i5.c(i12, sVar));
        addTextChangedListener(new com.google.android.material.textfield.a(7, sVar));
        iVar2.k(iVar.f8923u);
        ColorStateList colorStateList3 = iVar.f8916n;
        sVar.f8950h = iVar.f8915m;
        if (iVar2.f8916n != colorStateList3) {
            iVar2.f8916n = colorStateList3;
            iVar2.f();
        }
        ColorStateList colorStateList4 = sVar.f8950h;
        if (iVar2.f8915m != colorStateList4) {
            iVar2.f8915m = colorStateList4;
            iVar2.f();
        }
    }
}
