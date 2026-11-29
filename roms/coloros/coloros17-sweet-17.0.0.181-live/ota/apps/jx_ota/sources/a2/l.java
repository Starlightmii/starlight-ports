package a2;

import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.Gravity;
import android.view.animation.Interpolator;
import android.widget.EditText;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class l {
    public float A;
    public int[] B;
    public boolean C;
    public com.coui.appcompat.animation.c D;
    public com.coui.appcompat.animation.c E;
    public float F;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f77a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Rect f78b;
    public final Rect c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextPaint f79e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final TextPaint f80f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f81g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f82h;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public ColorStateList f87m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public ColorStateList f88n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f89o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f90p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f91q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f92r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f93s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f94t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CharSequence f95u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public CharSequence f96v;
    public boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public Bitmap f98y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f99z;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f83i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f84j = 16;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f85k = 30.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f86l = 30.0f;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f97w = new ArrayList();
    public int G = 1;

    public l(EditText editText) {
        this.f77a = editText;
        TextPaint textPaint = new TextPaint(129);
        this.f79e = textPaint;
        this.f80f = new TextPaint(textPaint);
        this.c = new Rect();
        this.f78b = new Rect();
        this.d = new RectF();
    }

    public static float g(float f3, float f10, float f11, Interpolator interpolator) {
        if (interpolator != null) {
            f11 = interpolator.getInterpolation(f11);
        }
        return androidx.view.e.a(f10, f3, f11, f3);
    }

    public final float a() {
        CharSequence charSequence = this.f96v;
        TextPaint textPaint = this.f79e;
        float fMeasureText = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        if (this.G <= 1 || this.f96v == null) {
            return fMeasureText;
        }
        ArrayList arrayList = this.f97w;
        return !arrayList.isEmpty() ? Math.max(textPaint.measureText(((CharSequence) arrayList.get(0)).toString()), fMeasureText) : fMeasureText;
    }

    public final void b(float f3) {
        float f10;
        boolean z10;
        if (this.f95u == null) {
            return;
        }
        float fWidth = this.c.width();
        float fWidth2 = this.f78b.width();
        if (Math.abs(f3 - this.f86l) < 0.001f) {
            f10 = this.f86l;
            this.f99z = 1.0f;
        } else {
            float f11 = this.f85k;
            if (Math.abs(f3 - f11) < 0.001f) {
                this.f99z = 1.0f;
            } else {
                this.f99z = f3 / this.f85k;
            }
            float f12 = this.f86l / this.f85k;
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
        if (this.f96v == null || z10) {
            TextPaint textPaint = this.f79e;
            textPaint.setTextSize(this.A);
            textPaint.setLinearText(this.f99z != 1.0f);
            CharSequence charSequenceEllipsize = TextUtils.ellipsize(this.f95u, textPaint, fWidth - this.F, TextUtils.TruncateAt.END);
            if (!TextUtils.equals(charSequenceEllipsize, this.f96v)) {
                this.f96v = charSequenceEllipsize;
            }
        }
        this.x = this.f77a.getLayoutDirection() == 1;
    }

    public final void c(Canvas canvas) {
        int iSave = canvas.save();
        CharSequence charSequence = this.f96v;
        TextPaint textPaint = this.f79e;
        float lineSpacingExtra = 0.0f;
        if (charSequence == null || !this.f81g) {
            canvas.drawText(" ", 0.0f, 0.0f, textPaint);
        } else {
            float f3 = this.f93s;
            float f10 = this.f94t;
            textPaint.ascent();
            textPaint.descent();
            float f11 = this.f99z;
            float lineSpacingMultiplier = 1.0f;
            if (f11 != 1.0f) {
                canvas.scale(f11, f11, f3, f10);
            }
            EditText editText = this.f77a;
            if (editText != null) {
                lineSpacingExtra = editText.getLineSpacingExtra();
                lineSpacingMultiplier = editText.getLineSpacingMultiplier();
            }
            CharSequence charSequence2 = this.G > 1 ? this.f95u : this.f96v;
            int length = charSequence2.length();
            RectF rectF = this.d;
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence2, 0, length, textPaint, (int) rectF.width()).setAlignment(Layout.Alignment.ALIGN_NORMAL).setIncludePad(true).setEllipsize(TextUtils.TruncateAt.END).setTextDirection(editText.getLayoutDirection() == 1 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR).setMaxLines(this.G).setLineSpacing(lineSpacingExtra, lineSpacingMultiplier).build();
            if (staticLayoutBuild != null) {
                canvas.save();
                canvas.translate(this.x ? rectF.left - this.F : rectF.left + this.F, f10 - staticLayoutBuild.getLineBaseline(0));
                staticLayoutBuild.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restoreToCount(iSave);
    }

    public final void d(RectF rectF) {
        float fMeasureText;
        float f3;
        float f10;
        boolean z10 = this.f77a.getLayoutDirection() == 1;
        TextPaint textPaint = this.f80f;
        float fMeasureText2 = 0.0f;
        Rect rect = this.c;
        if (z10) {
            float f11 = rect.right;
            if (this.f95u == null) {
                fMeasureText = 0.0f;
            } else {
                textPaint.setTextSize(this.f86l);
                CharSequence charSequence = this.f95u;
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            }
            f3 = f11 - fMeasureText;
        } else {
            f3 = rect.left;
        }
        rectF.left = f3;
        rectF.top = rect.top;
        if (z10) {
            f10 = rect.right;
        } else {
            if (this.f95u != null) {
                textPaint.setTextSize(this.f86l);
                CharSequence charSequence2 = this.f95u;
                fMeasureText2 = textPaint.measureText(charSequence2, 0, charSequence2.length());
            }
            f10 = fMeasureText2 + f3;
        }
        rectF.right = f10;
        rectF.bottom = e() + rect.top;
    }

    public final float e() {
        TextPaint textPaint = this.f80f;
        textPaint.setTextSize(this.f86l);
        return Locale.getDefault().getLanguage().equals("my") ? (-textPaint.ascent()) * 1.3f : -textPaint.ascent();
    }

    public final float f() {
        TextPaint textPaint = this.f80f;
        textPaint.setTextSize(this.f86l);
        float fDescent = textPaint.descent() - textPaint.ascent();
        return Locale.getDefault().getLanguage().equals("my") ? fDescent * 1.3f : fDescent;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001e  */
    public final void h() {
        boolean z10;
        Rect rect = this.c;
        if (rect.width() <= 0 || rect.height() <= 0) {
            z10 = false;
        } else {
            Rect rect2 = this.f78b;
            if (rect2.width() <= 0 || rect2.height() <= 0) {
                z10 = false;
            } else {
                z10 = true;
            }
        }
        this.f81g = z10;
    }

    public final void i() {
        int i9;
        EditText editText = this.f77a;
        if (editText.getHeight() <= 0 || editText.getWidth() <= 0) {
            return;
        }
        float f3 = this.A;
        b(this.f86l);
        float fA = a();
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f84j, this.x ? 1 : 0);
        int i10 = this.G;
        TextPaint textPaint = this.f79e;
        Rect rect = this.c;
        if (i10 <= 1) {
            int i11 = absoluteGravity & 112;
            if (i11 != 48) {
                if (i11 != 80) {
                    this.f90p = rect.centerY() + (((textPaint.descent() - textPaint.ascent()) / 2.0f) - textPaint.descent());
                } else {
                    this.f90p = rect.bottom;
                }
            } else if (Locale.getDefault().getLanguage().equals("my")) {
                this.f90p = rect.top - (textPaint.ascent() * 1.3f);
            } else {
                this.f90p = rect.top - textPaint.ascent();
            }
        } else if (Locale.getDefault().getLanguage().equals("my")) {
            this.f90p = rect.top - (textPaint.ascent() * 1.3f);
        } else {
            this.f90p = rect.top - textPaint.ascent();
        }
        int i12 = absoluteGravity & 8388615;
        if (i12 == 1) {
            this.f92r = rect.centerX() - (fA / 2.0f);
        } else if (i12 != 5) {
            this.f92r = rect.left;
        } else {
            this.f92r = rect.right - fA;
        }
        b(this.f85k);
        float fA2 = a();
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f83i, this.x ? 1 : 0);
        int i13 = this.G;
        Rect rect2 = this.f78b;
        if (i13 > 1 || (i9 = absoluteGravity2 & 112) == 48) {
            this.f89o = rect2.top - textPaint.ascent();
        } else if (i9 != 80) {
            this.f89o = rect2.centerY() + (((textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) / 2.0f) - textPaint.getFontMetrics().bottom);
        } else {
            this.f89o = rect2.bottom;
        }
        int i14 = absoluteGravity2 & 8388615;
        if (i14 == 1) {
            this.f91q = rect2.centerX() - (fA2 / 2.0f);
        } else if (i14 != 5) {
            this.f91q = rect2.left;
        } else {
            this.f91q = rect2.right - fA2;
        }
        Bitmap bitmap = this.f98y;
        if (bitmap != null) {
            bitmap.recycle();
            this.f98y = null;
        }
        p(f3);
        float f10 = this.f82h;
        RectF rectF = this.d;
        rectF.left = g(rect2.left, rect.left, f10, this.D);
        rectF.top = g(this.f89o, this.f90p, f10, this.D);
        rectF.right = g(rect2.right, rect.right, f10, this.D);
        rectF.bottom = g(rect2.bottom, rect.bottom, f10, this.D);
        this.f93s = g(this.f91q, this.f92r, f10, this.D);
        this.f94t = g(this.f89o, this.f90p, f10, this.D);
        p(g(this.f85k, this.f86l, f10, this.E));
        ColorStateList colorStateList = this.f88n;
        ColorStateList colorStateList2 = this.f87m;
        int colorForState = 0;
        if (colorStateList != colorStateList2) {
            int[] iArr = this.B;
            int colorForState2 = iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor();
            ColorStateList colorStateList3 = this.f88n;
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

    public final void j(int i9, int i10, int i11, int i12) {
        Rect rect = this.c;
        if (rect.left == i9 && rect.top == i10 && rect.right == i11 && rect.bottom == i12) {
            return;
        }
        rect.set(i9, i10, i11, i12);
        this.C = true;
        h();
        Log.d("COUICollapseTextHelper", "setCollapsedBounds: " + rect);
    }

    public final void k(ColorStateList colorStateList) {
        if (this.f88n != colorStateList) {
            this.f88n = colorStateList;
            i();
        }
    }

    public final void l(int i9) {
        if (this.f84j != i9) {
            this.f84j = i9;
            i();
        }
    }

    public final void m(int i9, int i10, int i11, int i12) {
        Rect rect = this.f78b;
        if (rect.left == i9 && rect.top == i10 && rect.right == i11 && rect.bottom == i12) {
            return;
        }
        rect.set(i9, i10, i11, i12);
        this.C = true;
        h();
        Log.d("COUICollapseTextHelper", "setExpandedBounds: " + rect);
    }

    public final void n(ColorStateList colorStateList) {
        if (this.f87m != colorStateList) {
            this.f87m = colorStateList;
            i();
        }
    }

    public final void o(float f3) {
        if (f3 < 0.0f) {
            f3 = 0.0f;
        } else if (f3 > 1.0f) {
            f3 = 1.0f;
        }
        if (f3 != this.f82h) {
            this.f82h = f3;
            RectF rectF = this.d;
            Rect rect = this.f78b;
            float f10 = rect.left;
            Rect rect2 = this.c;
            rectF.left = g(f10, rect2.left, f3, this.D);
            rectF.top = g(this.f89o, this.f90p, f3, this.D);
            rectF.right = g(rect.right, rect2.right, f3, this.D);
            rectF.bottom = g(rect.bottom, rect2.bottom, f3, this.D);
            this.f93s = g(this.f91q, this.f92r, f3, this.D);
            this.f94t = g(this.f89o, this.f90p, f3, this.D);
            p(g(this.f85k, this.f86l, f3, this.E));
            ColorStateList colorStateList = this.f88n;
            ColorStateList colorStateList2 = this.f87m;
            TextPaint textPaint = this.f79e;
            int colorForState = 0;
            if (colorStateList != colorStateList2) {
                int[] iArr = this.B;
                int colorForState2 = iArr != null ? colorStateList2.getColorForState(iArr, 0) : colorStateList2.getDefaultColor();
                ColorStateList colorStateList3 = this.f88n;
                if (colorStateList3 != null) {
                    int[] iArr2 = this.B;
                    colorForState = iArr2 != null ? colorStateList3.getColorForState(iArr2, 0) : colorStateList3.getDefaultColor();
                }
                float f11 = 1.0f - f3;
                textPaint.setColor(Color.argb((int) ((Color.alpha(colorForState) * f3) + (Color.alpha(colorForState2) * f11)), (int) ((Color.red(colorForState) * f3) + (Color.red(colorForState2) * f11)), (int) ((Color.green(colorForState) * f3) + (Color.green(colorForState2) * f11)), (int) ((Color.blue(colorForState) * f3) + (Color.blue(colorForState2) * f11))));
            } else {
                if (colorStateList != null) {
                    int[] iArr3 = this.B;
                    colorForState = iArr3 != null ? colorStateList.getColorForState(iArr3, 0) : colorStateList.getDefaultColor();
                }
                textPaint.setColor(colorForState);
            }
            this.f77a.postInvalidate();
        }
    }

    public final void p(float f3) {
        b(f3);
        this.f77a.postInvalidate();
    }

    public final boolean q(int[] iArr) {
        ColorStateList colorStateList;
        this.B = iArr;
        ColorStateList colorStateList2 = this.f88n;
        if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = this.f87m) == null || !colorStateList.isStateful())) {
            return false;
        }
        i();
        return true;
    }

    public final void r(CharSequence charSequence) {
        if (charSequence == null || !charSequence.equals(this.f95u)) {
            this.f95u = charSequence;
            this.f96v = null;
            this.f97w.clear();
            Bitmap bitmap = this.f98y;
            if (bitmap != null) {
                bitmap.recycle();
                this.f98y = null;
            }
            i();
        }
    }
}
