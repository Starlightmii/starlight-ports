package com.google.android.setupcompat.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import com.coui.appcompat.poplist.v;
import com.google.android.setupcompat.R$attr;
import com.google.android.setupcompat.R$styleable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class TemplateLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewGroup f5931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f5932b;
    public float c;
    public v d;

    public TemplateLayout(Context context) {
        super(context);
        this.f5932b = new HashMap();
        e(null, R$attr.sucLayoutTheme);
    }

    public ViewGroup a(int i9) {
        if (i9 == 0) {
            i9 = getContainerId();
        }
        return (ViewGroup) findViewById(i9);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i9, ViewGroup.LayoutParams layoutParams) {
        this.f5931a.addView(view, i9, layoutParams);
    }

    public View b(int i9) {
        return findViewById(i9);
    }

    public final s6.c c(Class cls) {
        return (s6.c) this.f5932b.get(cls);
    }

    public final View d(LayoutInflater layoutInflater, int i9, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("android:layout not specified for TemplateLayout");
        }
        if (i9 != 0) {
            layoutInflater = LayoutInflater.from(new b(layoutInflater.getContext(), i9));
        }
        return layoutInflater.inflate(i10, (ViewGroup) this, false);
    }

    public final void e(AttributeSet attributeSet, int i9) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.SucTemplateLayout, i9, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SucTemplateLayout_android_layout, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(R$styleable.SucTemplateLayout_sucContainer, 0);
        f(attributeSet, i9);
        super.addView(g(LayoutInflater.from(getContext()), resourceId), -1, generateDefaultLayoutParams());
        ViewGroup viewGroupA = a(resourceId2);
        this.f5931a = viewGroupA;
        if (viewGroupA == null) {
            throw new IllegalArgumentException("Container cannot be null in TemplateLayout");
        }
        h();
        typedArrayObtainStyledAttributes.recycle();
    }

    public void f(AttributeSet attributeSet, int i9) {
    }

    public View g(LayoutInflater layoutInflater, int i9) {
        return d(layoutInflater, 0, i9);
    }

    @Deprecated
    public int getContainerId() {
        return 0;
    }

    @Keep
    @TargetApi(11)
    public float getXFraction() {
        return this.c;
    }

    public void h() {
    }

    public final void i(Class cls, s6.c cVar) {
        this.f5932b.put(cls, cVar);
    }

    @Keep
    @TargetApi(11)
    public void setXFraction(float f3) {
        this.c = f3;
        int width = getWidth();
        if (width != 0) {
            setTranslationX(width * f3);
        } else if (this.d == null) {
            this.d = new v(this, 1);
            getViewTreeObserver().addOnPreDrawListener(this.d);
        }
    }

    public TemplateLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5932b = new HashMap();
        e(attributeSet, R$attr.sucLayoutTheme);
    }

    @TargetApi(11)
    public TemplateLayout(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f5932b = new HashMap();
        e(attributeSet, i9);
    }
}
