package com.coui.appcompat.textview;

import a2.l;
import a2.m;
import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.core.view.f0;
import androidx.core.view.h0;
import androidx.core.view.t0;
import com.coui.appcompat.animation.b;
import com.coui.appcompat.animation.c;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;
import com.support.textview.R$color;
import java.util.WeakHashMap;
import w2.a;

/* JADX INFO: loaded from: classes.dex */
public class COUIAutoCompleteTextView extends AppCompatAutoCompleteTextView {
    public final ColorStateList A;
    public final ColorStateList B;
    public final int C;
    public int D;
    public final int E;
    public boolean F;
    public boolean G;
    public ValueAnimator H;
    public ValueAnimator I;
    public ValueAnimator J;
    public boolean K;
    public boolean L;
    public final Paint M;
    public final Paint N;
    public int O;
    public int P;
    public final int Q;
    public final int R;
    public final int S;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l f4765e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b f4766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f4767g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4768h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f4769i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public GradientDrawable f4770j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4771p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4772r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final float f4773s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float f4774t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final float f4775u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float f4776v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f4777w;
    public final int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4778y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f4779z;

    public COUIAutoCompleteTextView(Context context) {
        this(context, null);
    }

    private int getBoundsTop() {
        int i9 = this.f4772r;
        if (i9 == 1) {
            return this.R;
        }
        if (i9 != 2) {
            return 0;
        }
        return (int) (this.f4765e.e() / 2.0f);
    }

    private Drawable getBoxBackground() {
        int i9 = this.f4772r;
        if (i9 == 1 || i9 == 2) {
            return this.f4770j;
        }
        return null;
    }

    private float[] getCornerRadiiAsArray() {
        float f3 = this.f4774t;
        float f10 = this.f4773s;
        float f11 = this.f4776v;
        float f12 = this.f4775u;
        return new float[]{f3, f3, f10, f10, f11, f11, f12, f12};
    }

    private int getModePaddingTop() {
        int i9 = this.f4772r;
        l lVar = this.f4765e;
        if (i9 == 1) {
            return this.R + ((int) lVar.f()) + this.S;
        }
        if (i9 != 2) {
            return 0;
        }
        return this.Q + ((int) (lVar.e() / 2.0f));
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f4769i)) {
            return;
        }
        this.f4769i = charSequence;
        this.f4765e.r(charSequence);
        if (this.F) {
            return;
        }
        e();
    }

    public final void a(float f3) {
        l lVar = this.f4765e;
        if (lVar.f82h == f3) {
            return;
        }
        if (this.H == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.H = valueAnimator;
            valueAnimator.setInterpolator(this.f4766f);
            this.H.setDuration(200L);
            this.H.addUpdateListener(new a(this, 2));
        }
        this.H.setFloatValues(lVar.f82h, f3);
        this.H.start();
    }

    public final void b() {
        int i9;
        if (this.f4770j == null) {
            return;
        }
        int i10 = this.f4772r;
        if (i10 == 1) {
            this.f4777w = 0;
        } else if (i10 == 2 && this.D == 0) {
            this.D = this.B.getColorForState(getDrawableState(), this.B.getDefaultColor());
        }
        int i11 = this.f4777w;
        if (i11 > -1 && (i9 = this.f4778y) != 0) {
            this.f4770j.setStroke(i11, i9);
        }
        this.f4770j.setCornerRadii(getCornerRadiiAsArray());
        invalidate();
    }

    public final boolean c() {
        return this.f4768h && !TextUtils.isEmpty(this.f4769i) && (this.f4770j instanceof m);
    }

    public final void d() {
        int i9 = this.f4772r;
        if (i9 == 0) {
            this.f4770j = null;
        } else if (i9 == 2 && this.f4768h && !(this.f4770j instanceof m)) {
            this.f4770j = new m();
        } else if (this.f4770j == null) {
            this.f4770j = new GradientDrawable();
        }
        h();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        if (this.f4768h) {
            int iSave = canvas.save();
            canvas.translate(getScrollX(), getScrollY());
            this.f4765e.c(canvas);
            if (this.f4770j != null && this.f4772r == 2) {
                if (getScrollX() != 0) {
                    h();
                }
                this.f4770j.draw(canvas);
            }
            if (this.f4772r == 1) {
                float height = getHeight() - ((int) ((((double) this.x) / 2.0d) + 0.5d));
                canvas.drawLine(0.0f, height, getWidth(), height, this.N);
                this.M.setAlpha(this.O);
                canvas.drawLine(0.0f, height, this.P, height, this.M);
            }
            canvas.restoreToCount(iSave);
        }
        super.draw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        b bVar = this.f4767g;
        if (!this.f4768h) {
            super.drawableStateChanged();
            return;
        }
        if (this.K) {
            return;
        }
        this.K = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        WeakHashMap weakHashMap = t0.f1408a;
        f(h0.c(this) && isEnabled(), false);
        if (this.f4772r == 1) {
            if (!isEnabled()) {
                this.P = 0;
            } else if (hasFocus()) {
                if (!this.L) {
                    if (this.I == null) {
                        ValueAnimator valueAnimator = new ValueAnimator();
                        this.I = valueAnimator;
                        valueAnimator.setInterpolator(bVar);
                        this.I.setDuration(250L);
                        this.I.addUpdateListener(new a(this, 0));
                    }
                    this.O = 255;
                    this.I.setIntValues(0, getWidth());
                    this.I.start();
                    this.L = true;
                }
            } else if (this.L) {
                if (this.J == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.J = valueAnimator2;
                    valueAnimator2.setInterpolator(bVar);
                    this.J.setDuration(250L);
                    this.J.addUpdateListener(new a(this, 1));
                }
                this.J.setIntValues(255, 0);
                this.J.start();
                this.L = false;
            }
        }
        h();
        i();
        l lVar = this.f4765e;
        if (lVar != null ? lVar.q(drawableState) : false) {
            invalidate();
        }
        this.K = false;
    }

    public final void e() {
        if (c()) {
            RectF rectF = this.f4779z;
            this.f4765e.d(rectF);
            float f3 = rectF.left;
            float f10 = this.f4771p;
            rectF.left = f3 - f10;
            rectF.top -= f10;
            rectF.right += f10;
            rectF.bottom += f10;
            m mVar = (m) this.f4770j;
            mVar.getClass();
            mVar.a(rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    public final void f(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        boolean zIsEnabled = isEnabled();
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        ColorStateList colorStateList2 = this.A;
        l lVar = this.f4765e;
        if (colorStateList2 != null) {
            lVar.k(colorStateList2);
            lVar.n(this.A);
        }
        if (!zIsEnabled) {
            lVar.k(ColorStateList.valueOf(this.E));
            lVar.n(ColorStateList.valueOf(this.E));
        } else if (hasFocus() && (colorStateList = this.B) != null) {
            lVar.k(colorStateList);
        }
        if (!zIsEmpty || (isEnabled() && hasFocus())) {
            if (z11 || this.F) {
                ValueAnimator valueAnimator = this.H;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.H.cancel();
                }
                if (z10 && this.G) {
                    a(1.0f);
                } else {
                    lVar.o(1.0f);
                }
                this.F = false;
                if (c()) {
                    e();
                    return;
                }
                return;
            }
            return;
        }
        if (z11 || !this.F) {
            if (this.f4770j != null) {
                Log.d("AutoCompleteTextView", "mBoxBackground: " + this.f4770j.getBounds());
            }
            ValueAnimator valueAnimator2 = this.H;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.H.cancel();
            }
            if (z10 && this.G) {
                a(0.0f);
            } else {
                lVar.o(0.0f);
            }
            if (c() && !((m) this.f4770j).f101b.isEmpty() && c()) {
                ((m) this.f4770j).a(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.F = true;
        }
    }

    public final void g() {
        int modePaddingTop = getModePaddingTop();
        int paddingRight = getLayoutDirection() == 1 ? getPaddingRight() : getPaddingLeft();
        int paddingLeft = getLayoutDirection() == 1 ? getPaddingLeft() : getPaddingRight();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = t0.f1408a;
        f0.k(this, paddingRight, modePaddingTop, paddingLeft, paddingBottom);
    }

    public int getBoxStrokeColor() {
        return this.D;
    }

    @Override // android.widget.TextView
    public CharSequence getHint() {
        if (this.f4768h) {
            return this.f4769i;
        }
        return null;
    }

    public final void h() {
        if (this.f4772r == 0 || this.f4770j == null || getRight() == 0) {
            return;
        }
        this.f4770j.setBounds(0, getBoundsTop(), getWidth(), getHeight());
        b();
    }

    public final void i() {
        int i9;
        if (this.f4770j == null || (i9 = this.f4772r) == 0 || i9 != 2) {
            return;
        }
        if (!isEnabled()) {
            this.f4778y = this.E;
        } else if (hasFocus()) {
            this.f4778y = this.D;
        } else {
            this.f4778y = this.C;
        }
        b();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z10, int i9, int i10, int i11, int i12) {
        int paddingTop;
        super.onLayout(z10, i9, i10, i11, i12);
        if (this.f4768h) {
            if (this.f4770j != null) {
                h();
            }
            g();
            int compoundPaddingLeft = getCompoundPaddingLeft();
            int width = getWidth() - getCompoundPaddingRight();
            int i13 = this.f4772r;
            l lVar = this.f4765e;
            if (i13 != 1) {
                paddingTop = i13 != 2 ? getPaddingTop() : getBoxBackground().getBounds().top - ((int) (lVar.e() / 2.0f));
            } else {
                paddingTop = getBoxBackground().getBounds().top;
            }
            lVar.m(compoundPaddingLeft, getCompoundPaddingTop(), width, getHeight() - getCompoundPaddingBottom());
            lVar.j(compoundPaddingLeft, paddingTop, width, getHeight() - getCompoundPaddingBottom());
            lVar.i();
            if (!c() || this.F) {
                return;
            }
            e();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i9, int i10) {
        super.onMeasure(i9, i10);
    }

    public void setBoxBackgroundMode(int i9) {
        if (i9 == this.f4772r) {
            return;
        }
        this.f4772r = i9;
        d();
    }

    public void setBoxStrokeColor(int i9) {
        if (this.D != i9) {
            this.D = i9;
            i();
        }
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.f4768h) {
            this.f4768h = z10;
            if (!z10) {
                if (!TextUtils.isEmpty(this.f4769i) && TextUtils.isEmpty(getHint())) {
                    setHint(this.f4769i);
                }
                setHintInternal(null);
                return;
            }
            CharSequence hint = getHint();
            if (TextUtils.isEmpty(hint)) {
                return;
            }
            if (TextUtils.isEmpty(this.f4769i)) {
                setTopHint(hint);
            }
            setHint((CharSequence) null);
        }
    }

    public void setTopHint(CharSequence charSequence) {
        if (this.f4768h) {
            setHintInternal(charSequence);
        }
    }

    public void setmHintAnimationEnabled(boolean z10) {
        this.G = z10;
    }

    public COUIAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.autoCompleteTextViewStyle);
    }

    public COUIAutoCompleteTextView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        l lVar = new l(this);
        this.f4765e = lVar;
        this.f4777w = 3;
        this.f4779z = new RectF();
        lVar.E = new c();
        lVar.i();
        lVar.D = new c();
        lVar.i();
        lVar.l(8388659);
        this.f4766f = new b(2);
        this.f4767g = new b(1);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.COUIEditText, i9, R$style.Widget_COUI_EditText_HintAnim_Line);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintEnabled, false);
        this.f4768h = z10;
        if (!z10) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        setBackgroundDrawable(null);
        setTopHint(typedArrayObtainStyledAttributes.getText(R$styleable.COUIEditText_android_hint));
        this.G = typedArrayObtainStyledAttributes.getBoolean(R$styleable.COUIEditText_couiHintAnimationEnabled, true);
        this.Q = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_rectModePaddingTop, 0);
        float dimension = typedArrayObtainStyledAttributes.getDimension(R$styleable.COUIEditText_cornerRadius, 0.0f);
        this.f4773s = dimension;
        this.f4774t = dimension;
        this.f4775u = dimension;
        this.f4776v = dimension;
        int i10 = R$styleable.COUIEditText_couiStrokeColor;
        this.D = typedArrayObtainStyledAttributes.getColor(i10, -16711936);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R$styleable.COUIEditText_couiStrokeWidth, 0);
        this.f4777w = dimensionPixelOffset;
        this.x = dimensionPixelOffset;
        this.f4771p = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_label_cutout_padding);
        this.R = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_top);
        this.S = context.getResources().getDimensionPixelOffset(R$dimen.coui_textinput_line_padding_middle);
        context.getResources().getDimensionPixelOffset(com.support.textview.R$dimen.coui_textview_rect_padding_middle);
        int i11 = typedArrayObtainStyledAttributes.getInt(R$styleable.COUIEditText_couiBackgroundMode, 0);
        setBoxBackgroundMode(i11);
        int i12 = R$styleable.COUIEditText_android_textColorHint;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(i12);
            this.B = colorStateList;
            this.A = colorStateList;
        }
        this.C = context.getResources().getColor(R$color.coui_textview_stroke_color_default);
        this.E = context.getResources().getColor(com.support.appcompat.R$color.coui_textinput_stroke_color_disabled);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R$styleable.COUIEditText_collapsedTextSize, 0);
        lVar.f88n = typedArrayObtainStyledAttributes.getColorStateList(i10);
        lVar.f86l = dimensionPixelSize;
        lVar.i();
        this.B = lVar.f88n;
        f(false, false);
        if (i11 == 2) {
            Typeface.create("sans-serif-medium", 0);
            v2.a.a(lVar.f79e);
            v2.a.a(lVar.f80f);
            lVar.i();
        }
        typedArrayObtainStyledAttributes.recycle();
        Paint paint = new Paint();
        this.N = paint;
        paint.setColor(this.C);
        this.N.setStrokeWidth(this.f4777w);
        Paint paint2 = new Paint();
        this.M = paint2;
        paint2.setColor(this.D);
        this.M.setStrokeWidth(this.f4777w);
        d();
        float textSize = getTextSize();
        if (lVar.f85k != textSize) {
            lVar.f85k = textSize;
            lVar.i();
        }
        int gravity = getGravity();
        lVar.l((gravity & (-113)) | 48);
        if (lVar.f83i != gravity) {
            lVar.f83i = gravity;
            lVar.i();
        }
        if (this.A == null) {
            this.A = getHintTextColors();
        }
        if (this.f4768h) {
            setHint((CharSequence) null);
            if (TextUtils.isEmpty(this.f4769i)) {
                setTopHint(getHint());
                setHint((CharSequence) null);
            }
        }
        f(false, true);
        g();
    }
}
