package com.coui.appcompat.tintimageview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.n3;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import r.c;
import v.b;
import z2.a;

/* JADX INFO: loaded from: classes.dex */
public class COUITintImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f4782e = {R.attr.background, R.attr.src};
    public final a d;

    public COUITintImageView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i9) {
        a aVar = this.d;
        WeakReference weakReference = aVar.f13711a;
        Context context = (Context) weakReference.get();
        Drawable drawable = null;
        ColorStateList colorStateList = null;
        if (context != null) {
            Drawable drawableB = c.b(context, i9);
            if (drawableB != null) {
                drawableB = drawableB.mutate();
                if (((Context) weakReference.get()) != null) {
                    SparseArray sparseArray = aVar.f13712b;
                    colorStateList = sparseArray != null ? (ColorStateList) sparseArray.get(i9) : null;
                    if (colorStateList != null) {
                        if (aVar.f13712b == null) {
                            aVar.f13712b = new SparseArray();
                        }
                        aVar.f13712b.append(i9, colorStateList);
                    }
                }
                if (colorStateList != null) {
                    b.h(drawableB, colorStateList);
                }
            }
            drawable = drawableB;
        }
        setImageDrawable(drawable);
    }

    public COUITintImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITintImageView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        n3 n3VarF = n3.f(getContext(), attributeSet, f4782e, i9, 0);
        TypedArray typedArray = n3VarF.f820b;
        if (typedArray.length() > 0) {
            if (typedArray.hasValue(0)) {
                setBackgroundDrawable(n3VarF.b(0));
            }
            if (typedArray.hasValue(1)) {
                setImageDrawable(n3VarF.b(1));
            }
        }
        n3VarF.g();
        WeakHashMap weakHashMap = a.c;
        a aVar = (a) weakHashMap.get(context);
        if (aVar == null) {
            aVar = new a(context);
            weakHashMap.put(context, aVar);
        }
        this.d = aVar;
    }
}
