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
public final class g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImageView f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l3 f768b;
    public int c = 0;

    public g0(ImageView imageView) {
        this.f767a = imageView;
    }

    public final void a() {
        l3 l3Var;
        ImageView imageView = this.f767a;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            Rect rect = l1.f806a;
        }
        if (drawable == null || (l3Var = this.f768b) == null) {
            return;
        }
        d0.e(drawable, l3Var, imageView.getDrawableState());
    }

    public final void b(AttributeSet attributeSet, int i9) {
        int resourceId;
        ImageView imageView = this.f767a;
        Context context = imageView.getContext();
        int[] iArr = R$styleable.AppCompatImageView;
        n3 n3VarF = n3.f(context, attributeSet, iArr, i9, 0);
        ImageView imageView2 = this.f767a;
        Context context2 = imageView2.getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(imageView2, context2, iArr, attributeSet, n3VarF.f820b, i9, 0);
        try {
            Drawable drawable = imageView.getDrawable();
            TypedArray typedArray = n3VarF.f820b;
            if (drawable == null && (resourceId = typedArray.getResourceId(R$styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = hg.c.s(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                Rect rect = l1.f806a;
            }
            int i10 = R$styleable.AppCompatImageView_tint;
            if (typedArray.hasValue(i10)) {
                androidx.core.widget.g.c(imageView, n3VarF.a(i10));
            }
            int i11 = R$styleable.AppCompatImageView_tintMode;
            if (typedArray.hasValue(i11)) {
                androidx.core.widget.g.d(imageView, l1.b(typedArray.getInt(i11, -1), null));
            }
        } finally {
            n3VarF.g();
        }
    }

    public final void c(int i9) {
        ImageView imageView = this.f767a;
        if (i9 != 0) {
            Drawable drawableS = hg.c.s(imageView.getContext(), i9);
            if (drawableS != null) {
                Rect rect = l1.f806a;
            }
            imageView.setImageDrawable(drawableS);
        } else {
            imageView.setImageDrawable(null);
        }
        a();
    }
}
