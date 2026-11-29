package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckBox extends CheckBox {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f531c;
    public h0 d;

    public AppCompatCheckBox(Context context) {
        this(context, null);
    }

    private h0 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new h0(this);
        }
        return this.d;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            c0Var.a();
        }
        a1 a1Var = this.f531c;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            return c0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            return c0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportButtonTintList() {
        d0 d0Var = this.f529a;
        if (d0Var != null) {
            return d0Var.f679a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        d0 d0Var = this.f529a;
        if (d0Var != null) {
            return d0Var.f680b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f531c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f531c.e();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            c0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            c0Var.f(i7);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        d0 d0Var = this.f529a;
        if (d0Var != null) {
            if (d0Var.f682e) {
                d0Var.f682e = false;
            } else {
                d0Var.f682e = true;
                d0Var.a();
            }
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        a1 a1Var = this.f531c;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        a1 a1Var = this.f531c;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            c0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c0 c0Var = this.f530b;
        if (c0Var != null) {
            c0Var.i(mode);
        }
    }

    public void setSupportButtonTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f529a;
        if (d0Var != null) {
            d0Var.f679a = colorStateList;
            d0Var.f681c = true;
            d0Var.a();
        }
    }

    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f529a;
        if (d0Var != null) {
            d0Var.f680b = mode;
            d0Var.d = true;
            d0Var.a();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        a1 a1Var = this.f531c;
        a1Var.h(colorStateList);
        a1Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        a1 a1Var = this.f531c;
        a1Var.i(mode);
        a1Var.b();
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkboxStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        i3.a(context);
        h3.a(getContext(), this);
        d0 d0Var = new d0(this);
        this.f529a = d0Var;
        d0Var.c(attributeSet, i7);
        c0 c0Var = new c0(this);
        this.f530b = c0Var;
        c0Var.d(attributeSet, i7);
        a1 a1Var = new a1(this);
        this.f531c = a1Var;
        a1Var.f(attributeSet, i7);
        getEmojiTextViewHelper().b(attributeSet, i7);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i7) {
        setButtonDrawable(pa.e.n(getContext(), i7));
    }
}
