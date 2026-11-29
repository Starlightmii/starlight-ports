package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: loaded from: classes.dex */
public final class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TypedArray f820b;
    public TypedValue c;

    public n3(Context context, TypedArray typedArray) {
        this.f819a = context;
        this.f820b = typedArray;
    }

    public static n3 e(Context context, AttributeSet attributeSet, int[] iArr) {
        return new n3(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static n3 f(Context context, AttributeSet attributeSet, int[] iArr, int i9, int i10) {
        return new n3(context, context.obtainStyledAttributes(attributeSet, iArr, i9, i10));
    }

    public final ColorStateList a(int i9) {
        int resourceId;
        ColorStateList colorStateListC;
        TypedArray typedArray = this.f820b;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0 || (colorStateListC = r.g.c(resourceId, this.f819a)) == null) ? typedArray.getColorStateList(i9) : colorStateListC;
    }

    public final Drawable b(int i9) {
        int resourceId;
        TypedArray typedArray = this.f820b;
        return (!typedArray.hasValue(i9) || (resourceId = typedArray.getResourceId(i9, 0)) == 0) ? typedArray.getDrawable(i9) : hg.c.s(this.f819a, resourceId);
    }

    public final Drawable c(int i9) {
        int resourceId;
        Drawable drawableD;
        if (!this.f820b.hasValue(i9) || (resourceId = this.f820b.getResourceId(i9, 0)) == 0) {
            return null;
        }
        d0 d0VarA = d0.a();
        Context context = this.f819a;
        synchronized (d0VarA) {
            drawableD = d0VarA.f726a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public final Typeface d(int i9, int i10, w0 w0Var) {
        int resourceId = this.f820b.getResourceId(i9, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.c == null) {
            this.c = new TypedValue();
        }
        TypedValue typedValue = this.c;
        ThreadLocal threadLocal = t.m.f13107a;
        Context context = this.f819a;
        if (context.isRestricted()) {
            return null;
        }
        return t.m.b(context, resourceId, typedValue, i10, w0Var, true, false);
    }

    public final void g() {
        this.f820b.recycle();
    }
}
