package com.oplus.systemui.plugins.r8;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.MultiAutoCompleteTextView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0611v1 extends MultiAutoCompleteTextView {
    public static final int[] e = {R.attr.popupBackground};
    public final U0 b;
    public final W1 c;
    public final C0667x1 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0611v1(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, com.oplus.systemui.plugins.R.attr.autoCompleteTextViewStyle);
        Fn.a(context);
        AbstractC0689xn.a(getContext(), this);
        C0222h2 c0222h2L = C0222h2.l(getContext(), attributeSet, e, com.oplus.systemui.plugins.R.attr.autoCompleteTextViewStyle);
        if (((TypedArray) c0222h2L.b).hasValue(0)) {
            setDropDownBackgroundDrawable(c0222h2L.g(0));
        }
        c0222h2L.n();
        U0 u0 = new U0(this);
        this.b = u0;
        u0.d(attributeSet, com.oplus.systemui.plugins.R.attr.autoCompleteTextViewStyle);
        W1 w1 = new W1(this);
        this.c = w1;
        w1.f(attributeSet, com.oplus.systemui.plugins.R.attr.autoCompleteTextViewStyle);
        w1.b();
        C0667x1 c0667x1 = new C0667x1(this, 3);
        this.d = c0667x1;
        c0667x1.r(attributeSet, com.oplus.systemui.plugins.R.attr.autoCompleteTextViewStyle);
        KeyListener keyListener = getKeyListener();
        if (keyListener instanceof NumberKeyListener) {
            return;
        }
        boolean zIsFocusable = isFocusable();
        boolean zIsClickable = isClickable();
        boolean zIsLongClickable = isLongClickable();
        int inputType = getInputType();
        KeyListener keyListenerJ = c0667x1.j(keyListener);
        if (keyListenerJ == keyListener) {
            return;
        }
        super.setKeyListener(keyListenerJ);
        setRawInputType(inputType);
        setFocusable(zIsFocusable);
        setClickable(zIsClickable);
        setLongClickable(zIsLongClickable);
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0324kl.D(inputConnectionOnCreateInputConnection, editorInfo, this);
        return this.d.t(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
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

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i) {
        setDropDownBackgroundDrawable(fr.u(getContext(), i));
    }

    public void setEmojiCompatEnabled(boolean z) {
        this.d.A(z);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.d.j(keyListener));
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        W1 w1 = this.c;
        if (w1 != null) {
            w1.g(context, i);
        }
    }
}
