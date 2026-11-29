package f6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.material.R$styleable;
import hg.k;
import t.m;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f8847a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8848b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8849e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f8850f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f8851g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f8853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f8854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f8855k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f8856l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f8857m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f8858n;

    public e(Context context, int i9) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, R$styleable.TextAppearance);
        this.f8855k = typedArrayObtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
        this.f8854j = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColor);
        hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.c = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int i10 = R$styleable.TextAppearance_fontFamily;
        i10 = typedArrayObtainStyledAttributes.hasValue(i10) ? i10 : R$styleable.TextAppearance_android_fontFamily;
        this.f8856l = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.f8848b = typedArrayObtainStyledAttributes.getString(i10);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f8847a = hg.c.p(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f8849e = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f8850f = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f8851g = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i9, R$styleable.MaterialTextAppearance);
        int i11 = R$styleable.MaterialTextAppearance_android_letterSpacing;
        this.f8852h = typedArrayObtainStyledAttributes2.hasValue(i11);
        this.f8853i = typedArrayObtainStyledAttributes2.getFloat(i11, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f8858n;
        int i9 = this.c;
        if (typeface == null && (str = this.f8848b) != null) {
            this.f8858n = Typeface.create(str, i9);
        }
        if (this.f8858n == null) {
            int i10 = this.d;
            if (i10 == 1) {
                this.f8858n = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f8858n = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f8858n = Typeface.DEFAULT;
            } else {
                this.f8858n = Typeface.MONOSPACE;
            }
            this.f8858n = Typeface.create(this.f8858n, i9);
        }
    }

    public final Typeface b(Context context) {
        if (this.f8857m) {
            return this.f8858n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = m.a(this.f8856l, context);
                this.f8858n = typefaceA;
                if (typefaceA != null) {
                    this.f8858n = Typeface.create(typefaceA, this.c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e3) {
                Log.d("TextAppearance", "Error loading font " + this.f8848b, e3);
            }
        }
        a();
        this.f8857m = true;
        return this.f8858n;
    }

    public final void c(Context context, f fVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i9 = this.f8856l;
        if (i9 == 0) {
            this.f8857m = true;
        }
        if (this.f8857m) {
            fVar.onFontRetrieved(this.f8858n, true);
            return;
        }
        try {
            c cVar = new c(this, fVar);
            ThreadLocal threadLocal = m.f13107a;
            if (context.isRestricted()) {
                cVar.a(-4);
            } else {
                m.b(context, i9, new TypedValue(), 0, cVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f8857m = true;
            fVar.onFontRetrievalFailed(1);
        } catch (Exception e3) {
            Log.d("TextAppearance", "Error loading font " + this.f8848b, e3);
            this.f8857m = true;
            fVar.onFontRetrievalFailed(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i9 = this.f8856l;
        if (i9 != 0) {
            ThreadLocal threadLocal = m.f13107a;
            if (!context.isRestricted()) {
                typefaceB = m.b(context, i9, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, f fVar) {
        f(context, textPaint, fVar);
        ColorStateList colorStateList = this.f8854j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f8847a;
        textPaint.setShadowLayer(this.f8851g, this.f8849e, this.f8850f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, f fVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f8858n);
        c(context, new d(this, context, textPaint, fVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceF = k.F(context.getResources().getConfiguration(), typeface);
        if (typefaceF != null) {
            typeface = typefaceF;
        }
        textPaint.setTypeface(typeface);
        int i9 = (~typeface.getStyle()) & this.c;
        textPaint.setFakeBoldText((i9 & 1) != 0);
        textPaint.setTextSkewX((i9 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f8855k);
        if (this.f8852h) {
            textPaint.setLetterSpacing(this.f8853i);
        }
    }
}
