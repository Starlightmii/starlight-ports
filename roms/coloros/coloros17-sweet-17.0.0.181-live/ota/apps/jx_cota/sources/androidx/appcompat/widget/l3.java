package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class l3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f797c;

    public l3(Context context, TypedArray typedArray) {
        this.f795a = context;
        this.f796b = typedArray;
    }

    public static l3 e(Context context, AttributeSet attributeSet, int[] iArr) {
        return new l3(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static l3 f(Context context, AttributeSet attributeSet, int[] iArr, int i7, int i10) {
        return new l3(context, context.obtainStyledAttributes(attributeSet, iArr, i7, i10));
    }

    public final ColorStateList a(int i7) {
        int resourceId;
        ColorStateList colorStateListQ;
        TypedArray typedArray = this.f796b;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0 || (colorStateListQ = x1.d.q(this.f795a, resourceId)) == null) ? typedArray.getColorStateList(i7) : colorStateListQ;
    }

    public final Drawable b(int i7) {
        int resourceId;
        TypedArray typedArray = this.f796b;
        return (!typedArray.hasValue(i7) || (resourceId = typedArray.getResourceId(i7, 0)) == 0) ? typedArray.getDrawable(i7) : pa.e.n(this.f795a, resourceId);
    }

    public final Drawable c(int i7) {
        int resourceId;
        Drawable drawableD;
        if (!this.f796b.hasValue(i7) || (resourceId = this.f796b.getResourceId(i7, 0)) == 0) {
            return null;
        }
        f0 f0VarA = f0.a();
        Context context = this.f795a;
        synchronized (f0VarA) {
            drawableD = f0VarA.f737a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public final Typeface d(int i7, int i10, w0 w0Var) {
        int resourceId = this.f796b.getResourceId(i7, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.f797c == null) {
            this.f797c = new TypedValue();
        }
        TypedValue typedValue = this.f797c;
        ThreadLocal threadLocal = z.n.f10869a;
        Context context = this.f795a;
        if (context.isRestricted()) {
            return null;
        }
        return z.n.b(context, resourceId, typedValue, i10, w0Var, true, false);
    }

    public final void g() {
        this.f796b.recycle();
    }
}
