package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0083c2 extends ToggleButton {
    public final U0 b;
    public final W1 c;
    public C0499r1 d;

    public C0083c2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.buttonStyleToggle);
        AbstractC0689xn.a(getContext(), this);
        U0 u0 = new U0(this);
        this.b = u0;
        u0.d(attributeSet, R.attr.buttonStyleToggle);
        W1 w1 = new W1(this);
        this.c = w1;
        w1.f(attributeSet, R.attr.buttonStyleToggle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.buttonStyleToggle);
    }

    private C0499r1 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new C0499r1(this);
        }
        return this.d;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        U0 u0 = this.b;
        if (u0 != null) {
            u0.a();
        }
        W1 w1 = this.c;
        if (w1 != null) {
            w1.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        U0 u0 = this.b;
        if (u0 != null) {
            return u0.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U0 u0 = this.b;
        if (u0 != null) {
            return u0.c();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.ToggleButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        U0 u0 = this.b;
        if (u0 != null) {
            u0.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        U0 u0 = this.b;
        if (u0 != null) {
            u0.f(i);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        W1 w1 = this.c;
        if (w1 != null) {
            w1.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        W1 w1 = this.c;
        if (w1 != null) {
            w1.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        U0 u0 = this.b;
        if (u0 != null) {
            u0.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        U0 u0 = this.b;
        if (u0 != null) {
            u0.i(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        W1 w1 = this.c;
        w1.h(colorStateList);
        w1.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        W1 w1 = this.c;
        w1.i(mode);
        w1.b();
    }
}
