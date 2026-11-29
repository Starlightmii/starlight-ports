package t6;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.Log;
import android.util.TypedValue;
import com.google.android.material.R$styleable;
import z.n;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f9397a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9399c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9400e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f9401f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f9402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f9404i;
    public ColorStateList j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9405k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f9406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f9407m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Typeface f9408n;

    public e(Context context, int i7) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.TextAppearance);
        this.f9405k = typedArrayObtainStyledAttributes.getDimension(R$styleable.TextAppearance_android_textSize, 0.0f);
        this.j = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColor);
        z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorHint);
        z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_textColorLink);
        this.f9399c = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_textStyle, 0);
        this.d = typedArrayObtainStyledAttributes.getInt(R$styleable.TextAppearance_android_typeface, 1);
        int i10 = R$styleable.TextAppearance_fontFamily;
        i10 = typedArrayObtainStyledAttributes.hasValue(i10) ? i10 : R$styleable.TextAppearance_android_fontFamily;
        this.f9406l = typedArrayObtainStyledAttributes.getResourceId(i10, 0);
        this.f9398b = typedArrayObtainStyledAttributes.getString(i10);
        typedArrayObtainStyledAttributes.getBoolean(R$styleable.TextAppearance_textAllCaps, false);
        this.f9397a = z7.d.e(context, typedArrayObtainStyledAttributes, R$styleable.TextAppearance_android_shadowColor);
        this.f9400e = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDx, 0.0f);
        this.f9401f = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowDy, 0.0f);
        this.f9402g = typedArrayObtainStyledAttributes.getFloat(R$styleable.TextAppearance_android_shadowRadius, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i7, R$styleable.MaterialTextAppearance);
        int i11 = R$styleable.MaterialTextAppearance_android_letterSpacing;
        this.f9403h = typedArrayObtainStyledAttributes2.hasValue(i11);
        this.f9404i = typedArrayObtainStyledAttributes2.getFloat(i11, 0.0f);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f9408n;
        int i7 = this.f9399c;
        if (typeface == null && (str = this.f9398b) != null) {
            this.f9408n = Typeface.create(str, i7);
        }
        if (this.f9408n == null) {
            int i10 = this.d;
            if (i10 == 1) {
                this.f9408n = Typeface.SANS_SERIF;
            } else if (i10 == 2) {
                this.f9408n = Typeface.SERIF;
            } else if (i10 != 3) {
                this.f9408n = Typeface.DEFAULT;
            } else {
                this.f9408n = Typeface.MONOSPACE;
            }
            this.f9408n = Typeface.create(this.f9408n, i7);
        }
    }

    public final Typeface b(Context context) {
        if (this.f9407m) {
            return this.f9408n;
        }
        if (!context.isRestricted()) {
            try {
                Typeface typefaceA = n.a(context, this.f9406l);
                this.f9408n = typefaceA;
                if (typefaceA != null) {
                    this.f9408n = Typeface.create(typefaceA, this.f9399c);
                }
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            } catch (Exception e10) {
                Log.d("TextAppearance", "Error loading font " + this.f9398b, e10);
            }
        }
        a();
        this.f9407m = true;
        return this.f9408n;
    }

    public final void c(Context context, f fVar) {
        if (d(context)) {
            b(context);
        } else {
            a();
        }
        int i7 = this.f9406l;
        if (i7 == 0) {
            this.f9407m = true;
        }
        if (this.f9407m) {
            fVar.onFontRetrieved(this.f9408n, true);
            return;
        }
        try {
            c cVar = new c(this, fVar);
            ThreadLocal threadLocal = n.f10869a;
            if (context.isRestricted()) {
                cVar.a(-4);
            } else {
                n.b(context, i7, new TypedValue(), 0, cVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f9407m = true;
            fVar.onFontRetrievalFailed(1);
        } catch (Exception e10) {
            Log.d("TextAppearance", "Error loading font " + this.f9398b, e10);
            this.f9407m = true;
            fVar.onFontRetrievalFailed(-3);
        }
    }

    public final boolean d(Context context) {
        Typeface typefaceB = null;
        int i7 = this.f9406l;
        if (i7 != 0) {
            ThreadLocal threadLocal = n.f10869a;
            if (!context.isRestricted()) {
                typefaceB = n.b(context, i7, new TypedValue(), 0, null, false, true);
            }
        }
        return typefaceB != null;
    }

    public final void e(Context context, TextPaint textPaint, f fVar) {
        f(context, textPaint, fVar);
        ColorStateList colorStateList = this.j;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f9397a;
        textPaint.setShadowLayer(this.f9402g, this.f9400e, this.f9401f, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void f(Context context, TextPaint textPaint, f fVar) {
        if (d(context)) {
            g(context, textPaint, b(context));
            return;
        }
        a();
        g(context, textPaint, this.f9408n);
        c(context, new d(this, context, textPaint, fVar));
    }

    public final void g(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceE = androidx.appcompat.app.b.e(context.getResources().getConfiguration(), typeface);
        if (typefaceE != null) {
            typeface = typefaceE;
        }
        textPaint.setTypeface(typeface);
        int i7 = (~typeface.getStyle()) & this.f9399c;
        textPaint.setFakeBoldText((i7 & 1) != 0);
        textPaint.setTextSkewX((i7 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f9405k);
        if (this.f9403h) {
            textPaint.setLetterSpacing(this.f9404i);
        }
    }
}
