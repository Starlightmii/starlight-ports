package androidx.appcompat.widget;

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
import androidx.appcompat.R$attr;
import androidx.appcompat.R$styleable;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatCheckedTextView extends CheckedTextView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c0 f533b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a1 f534c;
    public h0 d;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    private h0 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new h0(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        a1 a1Var = this.f534c;
        if (a1Var != null) {
            a1Var.b();
        }
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            c0Var.a();
        }
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            d0Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            return c0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            return c0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            return d0Var.f679a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            return d0Var.f680b;
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f534c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f534c.e();
    }

    @Override // android.widget.TextView, android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        ra.i.k(inputConnectionOnCreateInputConnection, editorInfo, this);
        return inputConnectionOnCreateInputConnection;
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().c(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            c0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            c0Var.f(i7);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            if (d0Var.f682e) {
                d0Var.f682e = false;
            } else {
                d0Var.f682e = true;
                d0Var.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        a1 a1Var = this.f534c;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        a1 a1Var = this.f534c;
        if (a1Var != null) {
            a1Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(callback);
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().d(z10);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            c0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c0 c0Var = this.f533b;
        if (c0Var != null) {
            c0Var.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            d0Var.f679a = colorStateList;
            d0Var.f681c = true;
            d0Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f532a;
        if (d0Var != null) {
            d0Var.f680b = mode;
            d0Var.d = true;
            d0Var.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        a1 a1Var = this.f534c;
        a1Var.h(colorStateList);
        a1Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        a1 a1Var = this.f534c;
        a1Var.i(mode);
        a1Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i7) {
        super.setTextAppearance(context, i7);
        a1 a1Var = this.f534c;
        if (a1Var != null) {
            a1Var.g(context, i7);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i7) {
        int i10;
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i7);
        i3.a(context);
        h3.a(getContext(), this);
        a1 a1Var = new a1(this);
        this.f534c = a1Var;
        a1Var.f(attributeSet, i7);
        a1Var.b();
        c0 c0Var = new c0(this);
        this.f533b = c0Var;
        c0Var.d(attributeSet, i7);
        this.f532a = new d0(this);
        Context context2 = getContext();
        int[] iArr = R$styleable.CheckedTextView;
        l3 l3VarF = l3.f(context2, attributeSet, iArr, i7, 0);
        TypedArray typedArray = l3VarF.f796b;
        Context context3 = getContext();
        WeakHashMap weakHashMap = i0.o0.f6329a;
        i0.l0.d(this, context3, iArr, attributeSet, l3VarF.f796b, i7, 0);
        try {
            int i11 = R$styleable.CheckedTextView_checkMarkCompat;
            if (typedArray.hasValue(i11) && (resourceId2 = typedArray.getResourceId(i11, 0)) != 0) {
                try {
                    setCheckMarkDrawable(pa.e.n(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    i10 = R$styleable.CheckedTextView_android_checkMark;
                    if (typedArray.hasValue(i10)) {
                        setCheckMarkDrawable(pa.e.n(getContext(), resourceId));
                    }
                }
            } else {
                i10 = R$styleable.CheckedTextView_android_checkMark;
                if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
                    setCheckMarkDrawable(pa.e.n(getContext(), resourceId));
                }
            }
            int i12 = R$styleable.CheckedTextView_checkMarkTint;
            if (typedArray.hasValue(i12)) {
                setCheckMarkTintList(l3VarF.a(i12));
            }
            int i13 = R$styleable.CheckedTextView_checkMarkTintMode;
            if (typedArray.hasValue(i13)) {
                setCheckMarkTintMode(l1.b(typedArray.getInt(i13, -1), null));
            }
            l3VarF.g();
            getEmojiTextViewHelper().b(attributeSet, i7);
        } catch (Throwable th) {
            l3VarF.g();
            throw th;
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i7) {
        setCheckMarkDrawable(pa.e.n(getContext(), i7));
    }
}
