package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;
import com.oplus.systemui.plugins.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class X0 extends CheckedTextView {
    public final Y0 b;
    public final U0 c;
    public final W1 d;
    public C0499r1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X0(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        super(context, attributeSet, R.attr.checkedTextViewStyle);
        Fn.a(context);
        AbstractC0689xn.a(getContext(), this);
        W1 w1 = new W1(this);
        this.d = w1;
        w1.f(attributeSet, R.attr.checkedTextViewStyle);
        w1.b();
        U0 u0 = new U0(this);
        this.c = u0;
        u0.d(attributeSet, R.attr.checkedTextViewStyle);
        this.b = new Y0(this);
        Context context2 = getContext();
        int[] iArr = AbstractC0239hj.l;
        C0222h2 c0222h2L = C0222h2.l(context2, attributeSet, iArr, R.attr.checkedTextViewStyle);
        TypedArray typedArray = (TypedArray) c0222h2L.b;
        Context context3 = getContext();
        WeakHashMap weakHashMap = Yp.a;
        Vp.d(this, context3, iArr, attributeSet, (TypedArray) c0222h2L.b, R.attr.checkedTextViewStyle, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    setCheckMarkDrawable(fr.u(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        setCheckMarkDrawable(fr.u(getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                setCheckMarkDrawable(fr.u(getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                setCheckMarkTintList(c0222h2L.f(2));
            }
            if (typedArray.hasValue(3)) {
                setCheckMarkTintMode(AbstractC0173f9.b(typedArray.getInt(3, -1), null));
            }
            c0222h2L.n();
            getEmojiTextViewHelper().b(attributeSet, R.attr.checkedTextViewStyle);
        } catch (Throwable th) {
            c0222h2L.n();
            throw th;
        }
    }

    private C0499r1 getEmojiTextViewHelper() {
        if (this.e == null) {
            this.e = new C0499r1(this);
        }
        return this.e;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        W1 w1 = this.d;
        if (w1 != null) {
            w1.b();
        }
        U0 u0 = this.c;
        if (u0 != null) {
            u0.a();
        }
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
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

    public ColorStateList getSupportCheckMarkTintList() {
        Y0 y0 = this.b;
        if (y0 != null) {
            return y0.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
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

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        AbstractC0324kl.D(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        Y0 y0 = this.b;
        if (y0 != null) {
            if (y0.e) {
                y0.e = false;
            } else {
                y0.e = true;
                y0.b();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.a = colorStateList;
            y0.c = true;
            y0.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        Y0 y0 = this.b;
        if (y0 != null) {
            y0.b = mode;
            y0.d = true;
            y0.b();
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

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        W1 w1 = this.d;
        if (w1 != null) {
            w1.g(context, i);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i) {
        setCheckMarkDrawable(fr.u(getContext(), i));
    }
}
