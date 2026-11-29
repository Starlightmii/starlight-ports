package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j3 f760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f761c = 0;

    public i0(ImageView imageView) {
        this.f759a = imageView;
    }

    public final void a() {
        j3 j3Var;
        ImageView imageView = this.f759a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = l1.f787a;
        }
        if (drawable == null || (j3Var = this.f760b) == null) {
            return;
        }
        f0.e(drawable, j3Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i7) {
        int resourceId;
        ImageView imageView = this.f759a;
        Context context = imageView.getContext();
        int[] iArr = R$styleable.AppCompatImageView;
        l3 l3VarF = l3.f(context, attributeSet, iArr, i7, 0);
        ImageView imageView2 = this.f759a;
        Context context2 = imageView2.getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(imageView2, context2, iArr, attributeSet, l3VarF.f796b, i7, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = l3VarF.f796b;
            if (drawable == null && (resourceId = typedArray.getResourceId(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = pa.e.n(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = l1.f787a;
            }
            int i10 = R$styleable.AppCompatImageView_tint;
            if (typedArray.hasValue(i10)) {
                androidx.core.widget.g.c(imageView, l3VarF.a(i10));
            }
            int i11 = R$styleable.AppCompatImageView_tintMode;
            if (typedArray.hasValue(i11)) {
                androidx.core.widget.g.d(imageView, l1.b(typedArray.getInt(i11, -1), null));
            }
        } finally {
            l3VarF.g();
        }
    }

    public final void c(int i7) {
        ImageView imageView = this.f759a;
        if (i7 != 0) {
            Drawable drawableN = pa.e.n(imageView.getContext(), i7);
            if (drawableN != null) {
                Rect rect = l1.f787a;
            }
            imageView.setImageDrawable(drawableN);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
