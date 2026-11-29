package com.coui.appcompat.tintimageview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.l3;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import t5.a;

/* JADX INFO: loaded from: classes.dex */
public class COUITintImageView extends AppCompatImageView {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f4041e = {R.attr.background, R.attr.src};
    public final a d;

    public COUITintImageView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i7) {
        a aVar = this.d;
        WeakReference weakReference = aVar.f9387a;
        Context context = (Context) weakReference.get();
        Drawable drawable = null;
        ColorStateList colorStateList = null;
        if (context != null) {
            Drawable drawableB = y.a.b(context, i7);
            if (drawableB != null) {
                drawableB = drawableB.mutate();
                if (((Context) weakReference.get()) != null) {
                    SparseArray sparseArray = aVar.f9388b;
                    colorStateList = sparseArray != null ? (ColorStateList) sparseArray.get(i7) : null;
                    if (colorStateList != null) {
                        if (aVar.f9388b == null) {
                            aVar.f9388b = new SparseArray();
                        }
                        aVar.f9388b.append(i7, colorStateList);
                    }
                }
                if (colorStateList != null) {
                    b0.a.h(drawableB, colorStateList);
                }
            }
            drawable = drawableB;
        }
        setImageDrawable(drawable);
    }

    public COUITintImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public COUITintImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        l3 l3VarF = l3.f(getContext(), attributeSet, f4041e, i7, 0);
        TypedArray typedArray = l3VarF.f796b;
        if (typedArray.length() > 0) {
            if (typedArray.hasValue(0)) {
                setBackgroundDrawable(l3VarF.b(0));
            }
            if (typedArray.hasValue(1)) {
                setImageDrawable(l3VarF.b(1));
            }
        }
        l3VarF.g();
        WeakHashMap weakHashMap = a.f9386c;
        a aVar = (a) weakHashMap.get(context);
        if (aVar == null) {
            aVar = new a(context);
            weakHashMap.put(context, aVar);
        }
        this.d = aVar;
    }
}
