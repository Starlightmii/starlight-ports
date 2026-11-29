package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.R$styleable;

/* JADX INFO: loaded from: classes.dex */
public abstract class j3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f791a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f792b = {-16842910};
    public static final int[] c = {R.attr.state_focused};
    public static final int[] d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f793e = {R.attr.state_checked};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f794f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f795g = new int[1];

    public static void a(Context context, View view) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(R$styleable.AppCompatTheme);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(R$styleable.AppCompatTheme_windowActionBar)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(int i9, Context context) {
        ColorStateList colorStateListD = d(i9, context);
        if (colorStateListD != null && colorStateListD.isStateful()) {
            return colorStateListD.getColorForState(f792b, colorStateListD.getDefaultColor());
        }
        ThreadLocal threadLocal = f791a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f3 = typedValue.getFloat();
        int iC = c(i9, context);
        return u.a.f(iC, Math.round(Color.alpha(iC) * f3));
    }

    public static int c(int i9, Context context) {
        int[] iArr = f795g;
        iArr[0] = i9;
        n3 n3VarE = n3.e(context, null, iArr);
        try {
            return n3VarE.f820b.getColor(0, 0);
        } finally {
            n3VarE.g();
        }
    }

    public static ColorStateList d(int i9, Context context) {
        int[] iArr = f795g;
        iArr[0] = i9;
        n3 n3VarE = n3.e(context, null, iArr);
        try {
            return n3VarE.a(0);
        } finally {
            n3VarE.g();
        }
    }
}
