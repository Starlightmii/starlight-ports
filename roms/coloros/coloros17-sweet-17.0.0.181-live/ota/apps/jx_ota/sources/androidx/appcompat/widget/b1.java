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
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3 f703b;
    public l3 c;
    public l3 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l3 f704e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public l3 f705f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public l3 f706g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public l3 f707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final g1 f708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f709j = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f710k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f712m;

    public b1(TextView textView) {
        this.f702a = textView;
        this.f708i = new g1(textView);
    }

    public static l3 c(Context context, d0 d0Var, int i9) {
        ColorStateList colorStateListF;
        synchronized (d0Var) {
            colorStateListF = d0Var.f726a.f(i9, context);
        }
        if (colorStateListF == null) {
            return null;
        }
        l3 l3Var = new l3();
        l3Var.f808b = true;
        l3Var.c = colorStateListF;
        return l3Var;
    }

    public final void a(Drawable drawable, l3 l3Var) {
        if (drawable == null || l3Var == null) {
            return;
        }
        d0.e(drawable, l3Var, this.f702a.getDrawableState());
    }

    public final void b() {
        l3 l3Var = this.f703b;
        TextView textView = this.f702a;
        if (l3Var != null || this.c != null || this.d != null || this.f704e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f703b);
            a(compoundDrawables[1], this.c);
            a(compoundDrawables[2], this.d);
            a(compoundDrawables[3], this.f704e);
        }
        if (this.f705f == null && this.f706g == null) {
            return;
        }
        Drawable[] drawableArrA = x0.a(textView);
        a(drawableArrA[0], this.f705f);
        a(drawableArrA[2], this.f706g);
    }

    public final ColorStateList d() {
        l3 l3Var = this.f707h;
        if (l3Var != null) {
            return (ColorStateList) l3Var.c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        l3 l3Var = this.f707h;
        if (l3Var != null) {
            return (PorterDuff.Mode) l3Var.d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00c3  */
    public final void f(AttributeSet attributeSet, int i9) {
        boolean z10;
        boolean z11;
        String string;
        String string2;
        int i10;
        int i11;
        ColorStateList colorStateList;
        int resourceId;
        int resourceId2;
        TextView textView = this.f702a;
        Context context = textView.getContext();
        d0 d0VarA = d0.a();
        int[] iArr = R$styleable.AppCompatTextHelper;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        Context context2 = textView.getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(textView, context2, iArr, attributeSet, n3VarF.f820b, i9, 0);
        int i12 = R$styleable.AppCompatTextHelper_android_textAppearance;
        TypedArray typedArray = n3VarF.f820b;
        int i13 = -1;
        int resourceId3 = typedArray.getResourceId(i12, -1);
        int i14 = R$styleable.AppCompatTextHelper_android_drawableLeft;
        if (typedArray.hasValue(i14)) {
            this.f703b = c(context, d0VarA, typedArray.getResourceId(i14, 0));
        }
        int i15 = R$styleable.AppCompatTextHelper_android_drawableTop;
        if (typedArray.hasValue(i15)) {
            this.c = c(context, d0VarA, typedArray.getResourceId(i15, 0));
        }
        int i16 = R$styleable.AppCompatTextHelper_android_drawableRight;
        if (typedArray.hasValue(i16)) {
            this.d = c(context, d0VarA, typedArray.getResourceId(i16, 0));
        }
        int i17 = R$styleable.AppCompatTextHelper_android_drawableBottom;
        if (typedArray.hasValue(i17)) {
            this.f704e = c(context, d0VarA, typedArray.getResourceId(i17, 0));
        }
        int i18 = R$styleable.AppCompatTextHelper_android_drawableStart;
        if (typedArray.hasValue(i18)) {
            this.f705f = c(context, d0VarA, typedArray.getResourceId(i18, 0));
        }
        int i19 = R$styleable.AppCompatTextHelper_android_drawableEnd;
        if (typedArray.hasValue(i19)) {
            this.f706g = c(context, d0VarA, typedArray.getResourceId(i19, 0));
        }
        n3VarF.g();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, R$styleable.TextAppearance);
            n3 n3Var = new n3(context, typedArrayObtainStyledAttributes);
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
            j(context, n3Var);
            int i21 = R$styleable.TextAppearance_textLocale;
            string2 = typedArrayObtainStyledAttributes.hasValue(i21) ? typedArrayObtainStyledAttributes.getString(i21) : null;
            int i22 = R$styleable.TextAppearance_fontVariationSettings;
            string = typedArrayObtainStyledAttributes.hasValue(i22) ? typedArrayObtainStyledAttributes.getString(i22) : null;
            n3Var.g();
        } else {
            z10 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.TextAppearance, i9, 0);
        n3 n3Var2 = new n3(context, typedArrayObtainStyledAttributes2);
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
        j(context, n3Var2);
        n3Var2.g();
        if (!z12 && z11) {
            textView.setAllCaps(z10);
        }
        Typeface typeface = this.f711l;
        if (typeface != null) {
            if (this.f710k == -1) {
                textView.setTypeface(typeface, this.f709j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            z0.d(textView, string);
        }
        if (string2 != null) {
            y0.b(textView, y0.a(string2));
        }
        int[] iArr2 = R$styleable.AppCompatTextView;
        g1 g1Var = this.f708i;
        Context context3 = g1Var.f774h;
        TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, iArr2, i9, 0);
        TextView textView2 = g1Var.f773g;
        androidx.core.view.q0.c(textView2, textView2.getContext(), iArr2, attributeSet, typedArrayObtainStyledAttributes3, i9, 0);
        int i27 = R$styleable.AppCompatTextView_autoSizeTextType;
        if (typedArrayObtainStyledAttributes3.hasValue(i27)) {
            g1Var.f769a = typedArrayObtainStyledAttributes3.getInt(i27, 0);
        }
        int i28 = R$styleable.AppCompatTextView_autoSizeStepGranularity;
        float dimension = typedArrayObtainStyledAttributes3.hasValue(i28) ? typedArrayObtainStyledAttributes3.getDimension(i28, -1.0f) : -1.0f;
        int i29 = R$styleable.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(i29) ? typedArrayObtainStyledAttributes3.getDimension(i29, -1.0f) : -1.0f;
        int i30 = R$styleable.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(i30) ? typedArrayObtainStyledAttributes3.getDimension(i30, -1.0f) : -1.0f;
        int i31 = R$styleable.AppCompatTextView_autoSizePresetSizes;
        if (typedArrayObtainStyledAttributes3.hasValue(i31) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(i31, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                int i32 = 0;
                while (i32 < length) {
                    iArr3[i32] = typedArrayObtainTypedArray.getDimensionPixelSize(i32, i13);
                    i32++;
                    i13 = -1;
                }
                int[] iArrA = g1.a(iArr3);
                g1Var.f771e = iArrA;
                int length2 = iArrA.length;
                boolean z13 = length2 > 0;
                g1Var.f772f = z13;
                if (z13) {
                    g1Var.f769a = 1;
                    g1Var.c = iArrA[0];
                    g1Var.d = iArrA[length2 - 1];
                    g1Var.f770b = -1.0f;
                }
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!g1Var.b()) {
            g1Var.f769a = 0;
        } else if (g1Var.f769a == 1) {
            if (!g1Var.f772f) {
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
                if (dimension2 <= 0.0f) {
                    throw new IllegalArgumentException("Minimum auto-size text size (" + dimension2 + "px) is less or equal to (0px)");
                }
                if (dimension3 <= dimension2) {
                    throw new IllegalArgumentException("Maximum auto-size text size (" + dimension3 + "px) is less or equal to minimum auto-size text size (" + dimension2 + "px)");
                }
                if (dimension <= 0.0f) {
                    throw new IllegalArgumentException("The auto-size step granularity (" + dimension + "px) is less or equal to (0px)");
                }
                g1Var.f769a = 1;
                g1Var.c = dimension2;
                g1Var.d = dimension3;
                g1Var.f770b = dimension;
                g1Var.f772f = false;
            }
            if (g1Var.b() && g1Var.f769a == 1 && (!g1Var.f772f || g1Var.f771e.length == 0)) {
                int iFloor = ((int) Math.floor((g1Var.d - g1Var.c) / g1Var.f770b)) + 1;
                int[] iArr4 = new int[iFloor];
                for (int i33 = 0; i33 < iFloor; i33++) {
                    iArr4[i33] = Math.round((i33 * g1Var.f770b) + g1Var.c);
                }
                g1Var.f771e = g1.a(iArr4);
            }
        }
        Method method = c4.f722a;
        if (g1Var.f769a != 0) {
            int[] iArr5 = g1Var.f771e;
            if (iArr5.length > 0) {
                if (z0.a(textView) != -1.0f) {
                    z0.b(textView, Math.round(g1Var.c), Math.round(g1Var.d), Math.round(g1Var.f770b), 0);
                } else {
                    z0.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, R$styleable.AppCompatTextView);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableB = resourceId4 != -1 ? d0VarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableB2 = resourceId5 != -1 ? d0VarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableB3 = resourceId6 != -1 ? d0VarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableB4 = resourceId7 != -1 ? d0VarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableB5 = resourceId8 != -1 ? d0VarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(R$styleable.AppCompatTextView_drawableEndCompat, -1);
        Drawable drawableB6 = resourceId9 != -1 ? d0VarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] drawableArrA = x0.a(textView);
            if (drawableB5 == null) {
                drawableB5 = drawableArrA[0];
            }
            if (drawableB2 == null) {
                drawableB2 = drawableArrA[1];
            }
            if (drawableB6 == null) {
                drawableB6 = drawableArrA[2];
            }
            if (drawableB4 == null) {
                drawableB4 = drawableArrA[3];
            }
            x0.b(textView, drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] drawableArrA2 = x0.a(textView);
            Drawable drawable = drawableArrA2[0];
            if (drawable == null && drawableArrA2[2] == null) {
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
                    drawableB2 = drawableArrA2[1];
                }
                Drawable drawable2 = drawableArrA2[2];
                if (drawableB4 == null) {
                    drawableB4 = drawableArrA2[3];
                }
                x0.b(textView, drawable, drawableB2, drawable2, drawableB4);
            }
        }
        int i34 = R$styleable.AppCompatTextView_drawableTint;
        if (typedArrayObtainStyledAttributes4.hasValue(i34)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(i34) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(i34, 0)) == 0 || (colorStateList = r.g.c(resourceId, context)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(i34);
            }
            androidx.core.widget.r.f(textView, colorStateList);
        }
        int i35 = R$styleable.AppCompatTextView_drawableTintMode;
        if (typedArrayObtainStyledAttributes4.hasValue(i35)) {
            i10 = -1;
            androidx.core.widget.r.g(textView, l1.b(typedArrayObtainStyledAttributes4.getInt(i35, -1), null));
        } else {
            i10 = -1;
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_firstBaselineToTopHeight, i10);
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_lastBaselineToBottomHeight, i10);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(R$styleable.AppCompatTextView_lineHeight, i10);
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize != i10) {
            v6.a.g(dimensionPixelSize);
            androidx.core.widget.s.c(textView, dimensionPixelSize);
        }
        if (dimensionPixelSize2 != i10) {
            v6.a.g(dimensionPixelSize2);
            Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
            int i36 = androidx.core.widget.p.a(textView) ? fontMetricsInt.bottom : fontMetricsInt.descent;
            if (dimensionPixelSize2 > Math.abs(i36)) {
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), dimensionPixelSize2 - i36);
            }
            i11 = -1;
        } else {
            i11 = i10;
        }
        if (dimensionPixelSize3 != i11) {
            v6.a.g(dimensionPixelSize3);
            int fontMetricsInt2 = textView.getPaint().getFontMetricsInt(null);
            if (dimensionPixelSize3 != fontMetricsInt2) {
                textView.setLineSpacing(dimensionPixelSize3 - fontMetricsInt2, 1.0f);
            }
        }
    }

    public final void g(int i9, Context context) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i9, R$styleable.TextAppearance);
        n3 n3Var = new n3(context, typedArrayObtainStyledAttributes);
        int i10 = R$styleable.TextAppearance_textAllCaps;
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(i10);
        TextView textView = this.f702a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(i10, false));
        }
        int i11 = R$styleable.TextAppearance_android_textSize;
        if (typedArrayObtainStyledAttributes.hasValue(i11) && typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        j(context, n3Var);
        int i12 = R$styleable.TextAppearance_fontVariationSettings;
        if (typedArrayObtainStyledAttributes.hasValue(i12) && (string = typedArrayObtainStyledAttributes.getString(i12)) != null) {
            z0.d(textView, string);
        }
        n3Var.g();
        Typeface typeface = this.f711l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f709j);
        }
    }

    public final void h(ColorStateList colorStateList) {
        if (this.f707h == null) {
            this.f707h = new l3();
        }
        l3 l3Var = this.f707h;
        l3Var.c = colorStateList;
        l3Var.f808b = colorStateList != null;
        this.f703b = l3Var;
        this.c = l3Var;
        this.d = l3Var;
        this.f704e = l3Var;
        this.f705f = l3Var;
        this.f706g = l3Var;
    }

    public final void i(PorterDuff.Mode mode) {
        if (this.f707h == null) {
            this.f707h = new l3();
        }
        l3 l3Var = this.f707h;
        l3Var.d = mode;
        l3Var.f807a = mode != null;
        this.f703b = l3Var;
        this.c = l3Var;
        this.d = l3Var;
        this.f704e = l3Var;
        this.f705f = l3Var;
        this.f706g = l3Var;
    }

    public final void j(Context context, n3 n3Var) {
        String string;
        int i9 = R$styleable.TextAppearance_android_textStyle;
        int i10 = this.f709j;
        TypedArray typedArray = n3Var.f820b;
        this.f709j = typedArray.getInt(i9, i10);
        int i11 = typedArray.getInt(R$styleable.TextAppearance_android_textFontWeight, -1);
        this.f710k = i11;
        if (i11 != -1) {
            this.f709j &= 2;
        }
        int i12 = R$styleable.TextAppearance_android_fontFamily;
        if (!typedArray.hasValue(i12) && !typedArray.hasValue(R$styleable.TextAppearance_fontFamily)) {
            int i13 = R$styleable.TextAppearance_android_typeface;
            if (typedArray.hasValue(i13)) {
                this.f712m = false;
                int i14 = typedArray.getInt(i13, 1);
                if (i14 == 1) {
                    this.f711l = Typeface.SANS_SERIF;
                    return;
                } else if (i14 == 2) {
                    this.f711l = Typeface.SERIF;
                    return;
                } else {
                    if (i14 != 3) {
                        return;
                    }
                    this.f711l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f711l = null;
        int i15 = R$styleable.TextAppearance_fontFamily;
        if (typedArray.hasValue(i15)) {
            i12 = i15;
        }
        int i16 = this.f710k;
        int i17 = this.f709j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceD = n3Var.d(i12, this.f709j, new w0(this, i16, i17, new WeakReference(this.f702a)));
                if (typefaceD != null) {
                    if (this.f710k != -1) {
                        this.f711l = a1.a(Typeface.create(typefaceD, 0), this.f710k, (this.f709j & 2) != 0);
                    } else {
                        this.f711l = typefaceD;
                    }
                }
                this.f712m = this.f711l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f711l != null || (string = typedArray.getString(i12)) == null) {
            return;
        }
        if (this.f710k != -1) {
            this.f711l = a1.a(Typeface.create(string, 0), this.f710k, (this.f709j & 2) != 0);
        } else {
            this.f711l = Typeface.create(string, this.f709j);
        }
    }
}
