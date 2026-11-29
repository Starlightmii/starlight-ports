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
    public final b0 f602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0 f603b;
    public final b1 c;
    public f0 d;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    private f0 getEmojiTextViewHelper() {
        if (this.d == null) {
            this.d = new f0(this);
        }
        return this.d;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        b1 b1Var = this.c;
        if (b1Var != null) {
            b1Var.b();
        }
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            a0Var.a();
        }
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            b0Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return super.getCustomSelectionActionModeCallback();
    }

    public ColorStateList getSupportBackgroundTintList() {
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            return a0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            return a0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportCheckMarkTintList() {
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            return (ColorStateList) b0Var.f698a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            return (PorterDuff.Mode) b0Var.f699b;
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
        re.c.M(inputConnectionOnCreateInputConnection, editorInfo, this);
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
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            a0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            a0Var.f(i9);
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            if (b0Var.f700e) {
                b0Var.f700e = false;
            } else {
                b0Var.f700e = true;
                b0Var.b();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        b1 b1Var = this.c;
        if (b1Var != null) {
            b1Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        b1 b1Var = this.c;
        if (b1Var != null) {
            b1Var.b();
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
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            a0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a0 a0Var = this.f603b;
        if (a0Var != null) {
            a0Var.i(mode);
        }
    }

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            b0Var.f698a = colorStateList;
            b0Var.c = true;
            b0Var.b();
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        b0 b0Var = this.f602a;
        if (b0Var != null) {
            b0Var.f699b = mode;
            b0Var.d = true;
            b0Var.b();
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        b1 b1Var = this.c;
        b1Var.h(colorStateList);
        b1Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        b1 b1Var = this.c;
        b1Var.i(mode);
        b1Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i9) {
        super.setTextAppearance(context, i9);
        b1 b1Var = this.c;
        if (b1Var != null) {
            b1Var.g(i9, context);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.checkedTextViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i9) {
        int i10;
        int resourceId;
        int resourceId2;
        super(context, attributeSet, i9);
        k3.a(context);
        j3.a(getContext(), this);
        b1 b1Var = new b1(this);
        this.c = b1Var;
        b1Var.f(attributeSet, i9);
        b1Var.b();
        a0 a0Var = new a0(this);
        this.f603b = a0Var;
        a0Var.d(attributeSet, i9);
        this.f602a = new b0(this);
        Context context2 = getContext();
        int[] iArr = R$styleable.CheckedTextView;
        n3 n3VarF = n3.f(context2, attributeSet, iArr, i9, 0);
        TypedArray typedArray = n3VarF.f820b;
        Context context3 = getContext();
        WeakHashMap weakHashMap = androidx.core.view.t0.f1408a;
        androidx.core.view.q0.c(this, context3, iArr, attributeSet, n3VarF.f820b, i9, 0);
        try {
            int i11 = R$styleable.CheckedTextView_checkMarkCompat;
            if (typedArray.hasValue(i11) && (resourceId2 = typedArray.getResourceId(i11, 0)) != 0) {
                try {
                    setCheckMarkDrawable(hg.c.s(getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    i10 = R$styleable.CheckedTextView_android_checkMark;
                    if (typedArray.hasValue(i10)) {
                        setCheckMarkDrawable(hg.c.s(getContext(), resourceId));
                    }
                }
            } else {
                i10 = R$styleable.CheckedTextView_android_checkMark;
                if (typedArray.hasValue(i10) && (resourceId = typedArray.getResourceId(i10, 0)) != 0) {
                    setCheckMarkDrawable(hg.c.s(getContext(), resourceId));
                }
            }
            int i12 = R$styleable.CheckedTextView_checkMarkTint;
            if (typedArray.hasValue(i12)) {
                setCheckMarkTintList(n3VarF.a(i12));
            }
            int i13 = R$styleable.CheckedTextView_checkMarkTintMode;
            if (typedArray.hasValue(i13)) {
                setCheckMarkTintMode(l1.b(typedArray.getInt(i13, -1), null));
            }
            n3VarF.g();
            getEmojiTextViewHelper().b(attributeSet, i9);
        } catch (Throwable th) {
            n3VarF.g();
            throw th;
        }
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i9) {
        setCheckMarkDrawable(hg.c.s(getContext(), i9));
    }
}
