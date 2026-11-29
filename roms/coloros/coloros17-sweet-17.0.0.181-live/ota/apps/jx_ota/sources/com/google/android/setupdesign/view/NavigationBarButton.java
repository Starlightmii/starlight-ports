package com.google.android.setupdesign.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.Button;
import z6.g;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AppCompatCustomView"})
public class NavigationBarButton extends Button {
    public NavigationBarButton(Context context) {
        super(context);
        a();
    }

    private Drawable[] getAllCompoundDrawables() {
        Drawable[] compoundDrawables = getCompoundDrawables();
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        return new Drawable[]{compoundDrawables[0], compoundDrawables[1], compoundDrawables[2], compoundDrawables[3], compoundDrawablesRelative[0], compoundDrawablesRelative[2]};
    }

    public final void a() {
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        for (int i9 = 0; i9 < compoundDrawablesRelative.length; i9++) {
            Drawable drawable = compoundDrawablesRelative[i9];
            if (drawable != null) {
                compoundDrawablesRelative[i9] = g.a(drawable);
            }
        }
        setCompoundDrawablesRelativeWithIntrinsicBounds(compoundDrawablesRelative[0], compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
    }

    public final void b() {
        ColorStateList textColors = getTextColors();
        if (textColors != null) {
            for (Drawable drawable : getAllCompoundDrawables()) {
                if (drawable instanceof g) {
                    g gVar = (g) drawable;
                    gVar.f13787a = textColors;
                    gVar.setColorFilter(textColors.getColorForState(gVar.getState(), 0), PorterDuff.Mode.SRC_IN);
                    gVar.invalidateSelf();
                }
            }
            invalidate();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable = g.a(drawable);
        }
        if (drawable2 != null) {
            drawable2 = g.a(drawable2);
        }
        if (drawable3 != null) {
            drawable3 = g.a(drawable3);
        }
        if (drawable4 != null) {
            drawable4 = g.a(drawable4);
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        b();
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            drawable = g.a(drawable);
        }
        if (drawable2 != null) {
            drawable2 = g.a(drawable2);
        }
        if (drawable3 != null) {
            drawable3 = g.a(drawable3);
        }
        if (drawable4 != null) {
            drawable4 = g.a(drawable4);
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        b();
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colorStateList) {
        super.setTextColor(colorStateList);
        b();
    }

    public NavigationBarButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
