package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;
import com.oplus.systemui.plugins.R;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.y1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0695y1 extends RadioButton {
    public final Y0 b;
    public final U0 c;
    public final W1 d;
    public C0499r1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0695y1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, R.attr.radioButtonStyle);
        Fn.a(context);
        AbstractC0689xn.a(getContext(), this);
        Y0 y0 = new Y0(this);
        this.b = y0;
        y0.c(attributeSet, R.attr.radioButtonStyle);
        U0 u0 = new U0(this);
        this.c = u0;
        u0.d(attributeSet, R.attr.radioButtonStyle);
        W1 w1 = new W1(this);
        this.d = w1;
        w1.f(attributeSet, R.attr.radioButtonStyle);
        getEmojiTextViewHelper().b(attributeSet, R.attr.radioButtonStyle);
    }

    private C0499r1 getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new C0499r1(this);
        }
        return this.e;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        U0 u0 = this.c;
        if (u0 != null) {
            u0.a();
        }
        W1 w1 = this.d;
        if (w1 != null) {
            w1.b();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        int compoundPaddingLeft = super.getCompoundPaddingLeft();
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.getClass();
        }
        return compoundPaddingLeft;
    }

    public ColorStateList getSupportBackgroundTintList() {
        U0 u0 = this.c;
        if (u0 != null) {
            return u0.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        U0 u0 = this.c;
        if (u0 != null) {
            return u0.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        Y0 y0 = this.b;
        if (y0 != null) {
            return y0.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        Y0 y0 = this.b;
        if (y0 != null) {
            return y0.b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.d.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.d.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        U0 u0 = this.c;
        if (u0 != null) {
            u0.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i) {
        super.setBackgroundResource(i);
        U0 u0 = this.c;
        if (u0 != null) {
            u0.f(i);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        Y0 y0 = this.b;
        if (y0 != null) {
            if (y0.e) {
                y0.e = false;
            } else {
                y0.e = true;
                y0.a();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        W1 w1 = this.d;
        if (w1 != null) {
            w1.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        W1 w1 = this.d;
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
        U0 u0 = this.c;
        if (u0 != null) {
            u0.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        U0 u0 = this.c;
        if (u0 != null) {
            u0.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.a = colorStateList;
            y0.c = true;
            y0.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.b = mode;
            y0.d = true;
            y0.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        W1 w1 = this.d;
        w1.h(colorStateList);
        w1.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        W1 w1 = this.d;
        w1.i(mode);
        w1.b();
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i) {
        setButtonDrawable(fr.u(getContext(), i));
    }
}
