package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.appcompat.R$styleable;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j3 f645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j3 f646c;
    public j3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j3 f647e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j3 f648f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j3 f649g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j3 f650h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g1 f651i;
    public int j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f652k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f654m;

    public a1(TextView textView) {
        this.f644a = textView;
        this.f651i = new g1(textView);
    }

    public static j3 c(Context context, f0 f0Var, int i7) {
        ColorStateList colorStateListF;
        synchronized (f0Var) {
            colorStateListF = f0Var.f737a.f(context, i7);
        }
        if (colorStateListF == null) {
            return null;
        }
        j3 j3Var = new j3();
        j3Var.d = true;
        j3Var.f771a = colorStateListF;
        return j3Var;
    }

    public final void a(Drawable drawable, j3 j3Var) {
        if (drawable == null || j3Var == null) {
            return;
        }
        f0.e(drawable, j3Var, this.f644a.getDrawableState());
    }

    public final void b() {
        j3 j3Var = this.f645b;
        TextView textView = this.f644a;
        if (j3Var != null || this.f646c != null || this.d != null || this.f647e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f645b);
            a(compoundDrawables[1], this.f646c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.f647e);
        }
        if (this.f648f == null && this.f649g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f648f);
        a(compoundDrawablesRelative[2], this.f649g);
    }

    public final ColorStateList d() {
        j3 j3Var = this.f650h;
        if (j3Var != null) {
            return j3Var.f771a;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        j3 j3Var = this.f650h;
        if (j3Var != null) {
            return j3Var.f772b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:249:0x0454  */
    /* JADX WARN: Code duplicated, block: B:251:0x045c  */
    /* JADX WARN: Code duplicated, block: B:253:0x046d  */
    /* JADX WARN: Code duplicated, block: B:254:0x0470  */
    /* JADX WARN: Code duplicated, block: B:257:0x0478  */
    /* JADX WARN: Code duplicated, block: B:260:0x048c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:261:0x048e  */
    /* JADX WARN: Code duplicated, block: B:263:0x049d  */
    /* JADX WARN: Code duplicated, block: B:265:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:269:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:270:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x00c6  */
    public final void f(AttributeSet attributeSet, int i7) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        float f2;
        float dimensionPixelSize;
        int i10;
        int i11;
        int fontMetricsInt;
        Paint.FontMetricsInt fontMetricsInt2;
        int i12;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        TextView textView = this.f644a;
        Context context = textView.getContext();
        f0 f0VarA = f0.a();
        int[] iArr = R$styleable.AppCompatTextHelper;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        Context context2 = textView.getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(textView, context2, iArr, attributeSet, l3VarF.f796b, i7, 0);
        int i13 = R$styleable.AppCompatTextHelper_android_textAppearance;
        TypedArray typedArray = l3VarF.f796b;
        int resourceId3 = typedArray.getResourceId(i13, -1);
        int i14 = R$styleable.AppCompatTextHelper_android_drawableLeft;
        if (typedArray.hasValue(i14)) {
            this.f645b = c(context, f0VarA, typedArray.getResourceId(i14, 0));
        }
        int i15 = R$styleable.AppCompatTextHelper_android_drawableTop;
        if (typedArray.hasValue(i15)) {
            this.f646c = c(context, f0VarA, typedArray.getResourceId(i15, 0));
        }
        int i16 = R$styleable.AppCompatTextHelper_android_drawableRight;
        if (typedArray.hasValue(i16)) {
            this.d = c(context, f0VarA, typedArray.getResourceId(i16, 0));
        }
        int i17 = R$styleable.AppCompatTextHelper_android_drawableBottom;
        if (typedArray.hasValue(i17)) {
            this.f647e = c(context, f0VarA, typedArray.getResourceId(i17, 0));
        }
        int i18 = R$styleable.AppCompatTextHelper_android_drawableStart;
        if (typedArray.hasValue(i18)) {
            this.f648f = c(context, f0VarA, typedArray.getResourceId(i18, 0));
        }
        int i19 = R$styleable.AppCompatTextHelper_android_drawableEnd;
        if (typedArray.hasValue(i19)) {
            this.f649g = c(context, f0VarA, typedArray.getResourceId(i19, 0));
        }
        l3VarF.g();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, R$styleable.TextAppearance);
            l3 l3Var = new l3(context, typedArrayObtainStyledAttributes);
            if (z12) {
                z10 = false;
                z11 = false;
            } else {
                int i20 = R$styleable.TextAppearance_textAllCaps;
                if (typedArrayObtainStyledAttributes.hasValue(i20)) {
                    z10 = typedArrayObtainStyledAttributes.getBoolean(i20, false);
                    z11 = true;
                } else {
                    z10 = false;
                    z11 = false;
                }
            }
            j(context, l3Var);
            int i21 = R$styleable.TextAppearance_textLocale;
            string2 = typedArrayObtainStyledAttributes.hasValue(i21) ? typedArrayObtainStyledAttributes.getString(i21) : null;
            int i22 = R$styleable.TextAppearance_fontVariationSettings;
            string = typedArrayObtainStyledAttributes.hasValue(i22) ? typedArrayObtainStyledAttributes.getString(i22) : null;
            l3Var.g();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.TextAppearance, i7, 0);
        l3 l3Var2 = new l3(context, typedArrayObtainStyledAttributes2);
        if (!z12) {
            int i23 = R$styleable.TextAppearance_textAllCaps;
            if (typedArrayObtainStyledAttributes2.hasValue(i23)) {
                z10 = typedArrayObtainStyledAttributes2.getBoolean(i23, false);
                z11 = true;
            }
        }
        int i24 = R$styleable.TextAppearance_textLocale;
        if (typedArrayObtainStyledAttributes2.hasValue(i24)) {
            string2 = typedArrayObtainStyledAttributes2.getString(i24);
        }
        int i25 = R$styleable.TextAppearance_fontVariationSettings;
        if (typedArrayObtainStyledAttributes2.hasValue(i25)) {
            string = typedArrayObtainStyledAttributes2.getString(i25);
        }
        int i26 = R$styleable.TextAppearance_android_textSize;
        if (typedArrayObtainStyledAttributes2.hasValue(i26) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(i26, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, l3Var2);
        l3Var2.g();
        if (!z12 && z11) {
            textView.setAllCaps(z10);
        }
        Typeface typeface = this.f653l;
        if (typeface != null) {
            if (this.f652k == -1) {
                textView.setTypeface(typeface, this.j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            y0.d(textView, string);
        }
        if (string2 != null) {
            x0.b(textView, x0.a(string2));
        }
        int[] iArr2 = R$styleable.AppCompatTextView;
        g1 g1Var = this.f651i;
        Context context3 = g1Var.f746h;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr2, i7, 0);
        TextView textView2 = g1Var.f745g;
        i0.l0.d(textView2, textView2.getContext(), iArr2, attributeSet, typedArrayObtainStyledAttributes3, i7, 0);
        int i27 = R$styleable.AppCompatTextView_autoSizeTextType;
        if (typedArrayObtainStyledAttributes3.hasValue(i27)) {
            g1Var.f740a = typedArrayObtainStyledAttributes3.getInt(i27, 0);
        }
        int i28 = R$styleable.AppCompatTextView_autoSizeStepGranularity;
        float dimension = typedArrayObtainStyledAttributes3.hasValue(i28) ? typedArrayObtainStyledAttributes3.getDimension(i28, -1.0f) : -1.0f;
        int i29 = R$styleable.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(i29) ? typedArrayObtainStyledAttributes3.getDimension(i29, -1.0f) : -1.0f;
        int i30 = R$styleable.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(i30) ? typedArrayObtainStyledAttributes3.getDimension(i30, -1.0f) : -1.0f;
        int i31 = R$styleable.AppCompatTextView_autoSizePresetSizes;
        if (!typedArrayObtainStyledAttributes3.hasValue(i31) || (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(i31, 0)) <= 0) {
            f2 = 0.0f;
        } else {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                f2 = 0.0f;
                for (int i32 = 0; i32 < length; i32++) {
                    iArr3[i32] = typedArrayObtainTypedArray.getDimensionPixelSize(i32, -1);
                }
                int[] iArrA = g1.a(iArr3);
                g1Var.f743e = iArrA;
                int length2 = iArrA.length;
                boolean z13 = length2 > 0;
                g1Var.f744f = z13;
                if (z13) {
                    g1Var.f740a = 1;
                    g1Var.f742c = iArrA[0];
                    g1Var.d = iArrA[length2 - 1];
                    g1Var.f741b = -1.0f;
                }
            } else {
                f2 = 0.0f;
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!g1Var.b()) {
            g1Var.f740a = 0;
        } else if (g1Var.f740a == 1) {
            if (!g1Var.f744f) {
                DisplayMetrics displayMetrics = context3.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                if (dimension2 <= f2) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= f2) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                g1Var.f740a = 1;
                g1Var.f742c = dimension2;
                g1Var.d = dimension3;
                g1Var.f741b = dimension;
                g1Var.f744f = false;
            }
            if (g1Var.b() && g1Var.f740a == 1 && (!g1Var.f744f || g1Var.f743e.length == 0)) {
                int iFloor = ((int) Math.floor((g1Var.d - g1Var.f742c) / g1Var.f741b)) + 1;
                int[] iArr4 = new int[iFloor];
                for (int i33 = 0; i33 < iFloor; i33++) {
                    iArr4[i33] = Math.round((i33 * g1Var.f741b) + g1Var.f742c);
                }
                g1Var.f743e = g1.a(iArr4);
            }
        }
        if (g1Var.f740a != 0) {
            int[] iArr5 = g1Var.f743e;
            if (iArr5.length > 0) {
                if (y0.a(textView) != -1.0f) {
                    y0.b(textView, Math.round(g1Var.f742c), Math.round(g1Var.d), Math.round(g1Var.f741b), 0);
                } else {
                    y0.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableB = resourceId4 != -1 ? f0VarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableB2 = resourceId5 != -1 ? f0VarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableB3 = resourceId6 != -1 ? f0VarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableB4 = resourceId7 != -1 ? f0VarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableB5 = resourceId8 != -1 ? f0VarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        Drawable drawableB6 = resourceId9 != -1 ? f0VarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        int i34 = R$styleable.AppCompatTextView_drawableTint;
        if (typedArrayObtainStyledAttributes4.hasValue(i34)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(i34) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(i34, 0)) == 0 || (colorStateList = x1.d.q(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(i34);
            }
            androidx.core.widget.n.f(textView, colorStateList);
        }
        int i35 = R$styleable.AppCompatTextView_drawableTintMode;
        if (typedArrayObtainStyledAttributes4.hasValue(i35)) {
            androidx.core.widget.n.g(textView, l1.b(typedArrayObtainStyledAttributes4.getInt(i35, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int i36 = R$styleable.AppCompatTextView_lineHeight;
        if (typedArrayObtainStyledAttributes4.hasValue(i36)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(i36);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(i36, -1);
            } else {
                int i37 = typedValuePeekValue.data;
                i10 = i37 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i37);
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != -1) {
                x1.d.d(dimensionPixelSize2);
                androidx.core.widget.o.d(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != -1) {
                x1.d.d(dimensionPixelSize3);
                fontMetricsInt2 = textView.getPaint().getFontMetricsInt();
                if (textView.getIncludeFontPadding()) {
                    i12 = fontMetricsInt2.bottom;
                } else {
                    i12 = fontMetricsInt2.descent;
                }
                if (dimensionPixelSize3 > Math.abs(i12)) {
                    textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i12);
                }
            }
            if (dimensionPixelSize != -1.0f) {
                if (i10 == -1) {
                    androidx.core.widget.p.a(textView, i10, dimensionPixelSize);
                    return;
                }
                i11 = (int) dimensionPixelSize;
                x1.d.d(i11);
                fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
                if (i11 != fontMetricsInt) {
                    textView.setLineSpacing(i11 - fontMetricsInt, 1.0f);
                }
            }
        }
        dimensionPixelSize = -1.0f;
        i10 = -1;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            x1.d.d(dimensionPixelSize2);
            androidx.core.widget.o.d(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            x1.d.d(dimensionPixelSize3);
            fontMetricsInt2 = textView.getPaint().getFontMetricsInt();
            if (textView.getIncludeFontPadding()) {
                i12 = fontMetricsInt2.bottom;
            } else {
                i12 = fontMetricsInt2.descent;
            }
            if (dimensionPixelSize3 > Math.abs(i12)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize3 - i12);
            }
        }
        if (dimensionPixelSize != -1.0f) {
            if (i10 == -1) {
                androidx.core.widget.p.a(textView, i10, dimensionPixelSize);
                return;
            }
            i11 = (int) dimensionPixelSize;
            x1.d.d(i11);
            fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
            if (i11 != fontMetricsInt) {
                textView.setLineSpacing(i11 - fontMetricsInt, 1.0f);
            }
        }
    }

    public final void g(Context context, int i7) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i7, R$styleable.TextAppearance);
        l3 l3Var = new l3(context, typedArrayObtainStyledAttributes);
        int i10 = R$styleable.TextAppearance_textAllCaps;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        TextView textView = this.f644a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(i10, false));
        }
        int i11 = R$styleable.TextAppearance_android_textSize;
        if (typedArrayObtainStyledAttributes.hasValue(i11) && typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, l3Var);
        int i12 = R$styleable.TextAppearance_fontVariationSettings;
        if (typedArrayObtainStyledAttributes.hasValue(i12) && (string = typedArrayObtainStyledAttributes.getString(i12)) != null) {
            y0.d(textView, string);
        }
        l3Var.g();
        Typeface typeface = this.f653l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.j);
        }
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f650h == null) {
            this.f650h = new j3();
        }
        j3 j3Var = this.f650h;
        j3Var.f771a = colorStateList;
        j3Var.d = colorStateList != null;
        this.f645b = j3Var;
        this.f646c = j3Var;
        this.d = j3Var;
        this.f647e = j3Var;
        this.f648f = j3Var;
        this.f649g = j3Var;
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f650h == null) {
            this.f650h = new j3();
        }
        j3 j3Var = this.f650h;
        j3Var.f772b = mode;
        j3Var.f773c = mode != null;
        this.f645b = j3Var;
        this.f646c = j3Var;
        this.d = j3Var;
        this.f647e = j3Var;
        this.f648f = j3Var;
        this.f649g = j3Var;
    }

    public final void j(Context context, l3 l3Var) {
        String string;
        int i7 = R$styleable.TextAppearance_android_textStyle;
        int i10 = this.j;
        TypedArray typedArray = l3Var.f796b;
        this.j = typedArray.getInt(i7, i10);
        int i11 = typedArray.getInt(R$styleable.TextAppearance_android_textFontWeight, -1);
        this.f652k = i11;
        if (i11 != -1) {
            this.j &= 2;
        }
        int i12 = R$styleable.TextAppearance_android_fontFamily;
        if (!typedArray.hasValue(i12) && !typedArray.hasValue(R$styleable.TextAppearance_fontFamily)) {
            int i13 = R$styleable.TextAppearance_android_typeface;
            if (typedArray.hasValue(i13)) {
                this.f654m = false;
                int i14 = typedArray.getInt(i13, 1);
                if (i14 == 1) {
                    this.f653l = Typeface.SANS_SERIF;
                    return;
                } else if (i14 == 2) {
                    this.f653l = Typeface.SERIF;
                    return;
                } else {
                    if (i14 != 3) {
                        return;
                    }
                    this.f653l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f653l = null;
        int i15 = R$styleable.TextAppearance_fontFamily;
        if (typedArray.hasValue(i15)) {
            i12 = i15;
        }
        int i16 = this.f652k;
        int i17 = this.j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceD = l3Var.d(i12, this.j, new w0(this, i16, i17, new WeakReference(this.f644a)));
                if (typefaceD != null) {
                    if (this.f652k != -1) {
                        this.f653l = z0.a(Typeface.create(typefaceD, 0), this.f652k, (this.j & 2) != 0);
                    } else {
                        this.f653l = typefaceD;
                    }
                }
                this.f654m = this.f653l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f653l != null || (string = typedArray.getString(i12)) == null) {
            return;
        }
        if (this.f652k != -1) {
            this.f653l = z0.a(Typeface.create(string, 0), this.f652k, (this.j & 2) != 0);
        } else {
            this.f653l = Typeface.create(string, this.j);
        }
    }
}
