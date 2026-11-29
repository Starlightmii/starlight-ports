package s4;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.animation.Interpolator;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public float A;
    public int[] B;
    public boolean C;
    public x3.c D;
    public x3.c E;
    public float F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f8905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f8906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f8907c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextPaint f8908e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextPaint f8909f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8910g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8911h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f8915m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f8916n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f8917o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f8918p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f8919q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f8920r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f8921s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f8922t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f8923u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f8924v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f8926x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Bitmap f8927y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f8928z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8912i = 16;
    public int j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8913k = 30.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f8914l = 30.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f8925w = new ArrayList();
    public int G = 1;

    public i(EditText editText) {
        this.f8905a = editText;
        TextPaint textPaint = new TextPaint(129);
        this.f8908e = textPaint;
        this.f8909f = new TextPaint(textPaint);
        this.f8907c = new Rect();
        this.f8906b = new Rect();
        this.d = new RectF();
    }

    public static float d(float f2, float f10, float f11, Interpolator interpolator) {
        if (interpolator != null) {
            f11 = interpolator.getInterpolation(f11);
        }
        return okio.a.c(f10, f2, f11, f2);
    }

    public final float a() {
        CharSequence charSequence = this.f8924v;
        TextPaint textPaint = this.f8908e;
        float fMeasureText = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        if (this.G > 1 && this.f8924v != null) {
            ArrayList arrayList = this.f8925w;
            if (!arrayList.isEmpty()) {
                return Math.max(textPaint.measureText(((CharSequence) arrayList.get(0)).toString()), fMeasureText);
            }
        }
        return fMeasureText;
    }

    public final void b(float f2) {
        float f10;
        boolean z10;
        if (this.f8923u == null) {
            return;
        }
        float fWidth = this.f8907c.width();
        float fWidth2 = this.f8906b.width();
        if (Math.abs(f2 - this.f8914l) < 0.001f) {
            f10 = this.f8914l;
            this.f8928z = 1.0f;
        } else {
            float f11 = this.f8913k;
            if (Math.abs(f2 - f11) < 0.001f) {
                this.f8928z = 1.0f;
            } else {
                this.f8928z = f2 / this.f8913k;
            }
            float f12 = this.f8914l / this.f8913k;
            fWidth = fWidth2 * f12 > fWidth ? Math.min(fWidth / f12, fWidth2) : fWidth2;
            f10 = f11;
        }
        if (fWidth > 0.0f) {
            z10 = this.A != f10 || this.C;
            this.A = f10;
            this.C = false;
        } else {
            z10 = false;
        }
        if (this.f8924v == null || z10) {
            TextPaint textPaint = this.f8908e;
            textPaint.setTextSize(this.A);
            textPaint.setLinearText(this.f8928z != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.f8923u, textPaint, fWidth - this.F, TextUtils.TruncateAt.END);
            if (!TextUtils.equals(charSequenceEllipsize, this.f8924v)) {
                this.f8924v = charSequenceEllipsize;
            }
        }
        this.f8926x = this.f8905a.getLayoutDirection() == 1;
    }

    public final float c() {
        TextPaint textPaint = this.f8909f;
        textPaint.setTextSize(this.f8914l);
        return Locale.getDefault().getLanguage().equals("my") ? (-textPaint.ascent()) * 1.3f : -textPaint.ascent();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void e() {
        boolean z10;
        Rect rect = this.f8907c;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z10 = false;
        } else {
            Rect rect2 = this.f8906b;
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f8910g = z10;
    }

    public final void f() {
        int i7;
        EditText editText = this.f8905a;
        if (editText.getHeight() <= 0 || editText.getWidth() <= 0) {
            return;
        }
        float f2 = this.A;
        b(this.f8914l);
        float fA = a();
        int absoluteGravity = Gravity.getAbsoluteGravity(this.j, this.f8926x ? 1 : 0);
        int i10 = this.G;
        TextPaint textPaint = this.f8908e;
        Rect rect = this.f8907c;
        if (i10 <= 1) {
            int i11 = absoluteGravity & 112;
            if (i11 != 48) {
                if (i11 != 80) {
                    this.f8918p = rect.centerY() + (((textPaint.descent() - textPaint.ascent()) / 2.0f) - textPaint.descent());
                } else {
                    this.f8918p = rect.bottom;
                }
            } else if (Locale.getDefault().getLanguage().equals("my")) {
                this.f8918p = rect.top - (textPaint.ascent() * 1.3f);
            } else {
                this.f8918p = rect.top - textPaint.ascent();
            }
        } else if (Locale.getDefault().getLanguage().equals("my")) {
            this.f8918p = rect.top - (textPaint.ascent() * 1.3f);
        } else {
            this.f8918p = rect.top - textPaint.ascent();
        }
        int i12 = absoluteGravity & 8388615;
        if (i12 == 1) {
            this.f8920r = rect.centerX() - (fA / 2.0f);
        } else if (i12 != 5) {
            this.f8920r = rect.left;
        } else {
            this.f8920r = rect.right - fA;
        }
        b(this.f8913k);
        float fA2 = a();
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f8912i, this.f8926x ? 1 : 0);
        int i13 = this.G;
        Rect rect2 = this.f8906b;
        if (i13 > 1 || (i7 = absoluteGravity2 & 112) == 48) {
            this.f8917o = rect2.top - textPaint.ascent();
        } else if (i7 != 80) {
            this.f8917o = rect2.centerY() + (((textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) / 2.0f) - textPaint.getFontMetrics().bottom);
        } else {
            this.f8917o = rect2.bottom;
        }
        int i14 = absoluteGravity2 & 8388615;
        if (i14 == 1) {
            this.f8919q = rect2.centerX() - (fA2 / 2.0f);
        } else if (i14 != 5) {
            this.f8919q = rect2.left;
        } else {
            this.f8919q = rect2.right - fA2;
        }
        Bitmap bitmap = this.f8927y;
        if (bitmap != null) {
            bitmap.recycle();
            this.f8927y = null;
        }
        j(f2);
        float f10 = this.f8911h;
        RectF rectF = this.d;
        rectF.left = d(rect2.left, rect.left, f10, this.D);
        rectF.top = d(this.f8917o, this.f8918p, f10, this.D);
        rectF.right = d(rect2.right, rect.right, f10, this.D);
        rectF.bottom = d(rect2.bottom, rect.bottom, f10, this.D);
        this.f8921s = d(this.f8919q, this.f8920r, f10, this.D);
        this.f8922t = d(this.f8917o, this.f8918p, f10, this.D);
        j(d(this.f8913k, this.f8914l, f10, this.E));
        ColorStateList colorStateList = this.f8916n;
        ColorStateList colorStateList2 = this.f8915m;
        int colorForState = 0;
        if (colorStateList != colorStateList2) {
            int[] iArr = this.B;
            int colorForState2 = iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor();
            ColorStateList colorStateList3 = this.f8916n;
            if (colorStateList3 != null) {
                int[] iArr2 = this.B;
                colorForState = iArr2 != null ? colorStateList3.getColorForState(iArr2, 0) : colorStateList3.getDefaultColor();
            }
            float f11 = 1.0f - f10;
            textPaint.setColor(Color.argb((int) ((Color.alpha(colorForState) * f10) + (Color.alpha(colorForState2) * f11)), (int) ((Color.red(colorForState) * f10) + (Color.red(colorForState2) * f11)), (int) ((Color.green(colorForState) * f10) + (Color.green(colorForState2) * f11)), (int) ((Color.blue(colorForState) * f10) + (Color.blue(colorForState2) * f11))));
        } else {
            if (colorStateList != null) {
                int[] iArr3 = this.B;
                colorForState = iArr3 != null ? colorStateList.getColorForState(iArr3, 0) : colorStateList.getDefaultColor();
            }
            textPaint.setColor(colorForState);
        }
        editText.postInvalidate();
    }

    public final void g(int i7, int i10, int i11, int i12) {
        Rect rect = this.f8907c;
        if (rect.left == i7 && rect.top == i10 && rect.right == i11 && rect.bottom == i12) {
            return;
        }
        rect.set(i7, i10, i11, i12);
        this.C = true;
        e();
        Log.d("COUICollapseTextHelper", "setCollapsedBounds: " + rect);
    }

    public final void h(int i7, int i10, int i11, int i12) {
        Rect rect = this.f8906b;
        if (rect.left == i7 && rect.top == i10 && rect.right == i11 && rect.bottom == i12) {
            return;
        }
        rect.set(i7, i10, i11, i12);
        this.C = true;
        e();
        Log.d("COUICollapseTextHelper", "setExpandedBounds: " + rect);
    }

    public final void i(float f2) {
        if (f2 < 0.0f) {
            f2 = 0.0f;
        } else if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        if (f2 != this.f8911h) {
            this.f8911h = f2;
            RectF rectF = this.d;
            Rect rect = this.f8906b;
            float f10 = rect.left;
            Rect rect2 = this.f8907c;
            rectF.left = d(f10, rect2.left, f2, this.D);
            rectF.top = d(this.f8917o, this.f8918p, f2, this.D);
            rectF.right = d(rect.right, rect2.right, f2, this.D);
            rectF.bottom = d(rect.bottom, rect2.bottom, f2, this.D);
            this.f8921s = d(this.f8919q, this.f8920r, f2, this.D);
            this.f8922t = d(this.f8917o, this.f8918p, f2, this.D);
            j(d(this.f8913k, this.f8914l, f2, this.E));
            ColorStateList colorStateList = this.f8916n;
            ColorStateList colorStateList2 = this.f8915m;
            TextPaint textPaint = this.f8908e;
            int colorForState = 0;
            if (colorStateList != colorStateList2) {
                int[] iArr = this.B;
                int colorForState2 = iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor();
                ColorStateList colorStateList3 = this.f8916n;
                if (colorStateList3 != null) {
                    int[] iArr2 = this.B;
                    colorForState = iArr2 != null ? colorStateList3.getColorForState(iArr2, 0) : colorStateList3.getDefaultColor();
                }
                float f11 = 1.0f - f2;
                textPaint.setColor(Color.argb((int) ((Color.alpha(colorForState) * f2) + (Color.alpha(colorForState2) * f11)), (int) ((Color.red(colorForState) * f2) + (Color.red(colorForState2) * f11)), (int) ((Color.green(colorForState) * f2) + (Color.green(colorForState2) * f11)), (int) ((Color.blue(colorForState) * f2) + (Color.blue(colorForState2) * f11))));
            } else {
                if (colorStateList != null) {
                    int[] iArr3 = this.B;
                    colorForState = iArr3 != null ? colorStateList.getColorForState(iArr3, 0) : colorStateList.getDefaultColor();
                }
                textPaint.setColor(colorForState);
            }
            this.f8905a.postInvalidate();
        }
    }

    public final void j(float f2) {
        b(f2);
        this.f8905a.postInvalidate();
    }

    public final void k(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f8923u)) {
            this.f8923u = charSequence;
            this.f8924v = null;
            this.f8925w.clear();
            Bitmap bitmap = this.f8927y;
            if (bitmap != null) {
                bitmap.recycle();
                this.f8927y = null;
            }
            f();
        }
    }
}
