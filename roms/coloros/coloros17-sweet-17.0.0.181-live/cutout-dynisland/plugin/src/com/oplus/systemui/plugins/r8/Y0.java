package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class Y0 {
    public ColorStateList a = null;
    public PorterDuff.Mode b = null;
    public boolean c = false;
    public boolean d = false;
    public boolean e;
    public final TextView f;

    public /* synthetic */ Y0(TextView textView) {
        this.f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable drawableA = AbstractC0060b7.a(compoundButton);
        if (drawableA != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.c) {
                    AbstractC0090c9.h(drawableMutate, this.a);
                }
                if (this.d) {
                    AbstractC0090c9.i(drawableMutate, this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        X0 x0 = (X0) this.f;
        Drawable checkMarkDrawable = x0.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.c || this.d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.c) {
                    AbstractC0090c9.h(drawableMutate, this.a);
                }
                if (this.d) {
                    AbstractC0090c9.i(drawableMutate, this.b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(x0.getDrawableState());
                }
                x0.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f;
        Context context = compoundButton.getContext();
        int[] iArr = AbstractC0239hj.m;
        C0222h2 c0222h2L = C0222h2.l(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        Context context2 = compoundButton.getContext();
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(compoundButton, context2, iArr, attributeSet, (TypedArray) c0222h2L.b, i, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(fr.u(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(fr.u(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(fr.u(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                AbstractC0032a7.c(compoundButton, c0222h2L.f(2));
            }
            if (typedArray.hasValue(3)) {
                AbstractC0032a7.d(compoundButton, AbstractC0173f9.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            c0222h2L.n();
        }
    }
}
