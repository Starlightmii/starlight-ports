package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.appcompat.R$attr;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageButton extends ImageButton {
    private final c0 mBackgroundTintHelper;
    private boolean mHasLevel;
    private final i0 mImageHelper;

    public AppCompatImageButton(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            c0Var.a();
        }
        i0 i0Var = this.mImageHelper;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            return c0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            return c0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        j3 j3Var;
        i0 i0Var = this.mImageHelper;
        if (i0Var == null || (j3Var = i0Var.f760b) == null) {
            return null;
        }
        return j3Var.f771a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        j3 j3Var;
        i0 i0Var = this.mImageHelper;
        if (i0Var == null || (j3Var = i0Var.f760b) == null) {
            return null;
        }
        return j3Var.f772b;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return !(this.mImageHelper.f759a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            c0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            c0Var.f(i7);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        i0 i0Var = this.mImageHelper;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i0 i0Var = this.mImageHelper;
        if (i0Var != null && drawable != null && !this.mHasLevel) {
            i0Var.f761c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        i0 i0Var2 = this.mImageHelper;
        if (i0Var2 != null) {
            i0Var2.a();
            if (this.mHasLevel) {
                return;
            }
            i0 i0Var3 = this.mImageHelper;
            ImageView imageView = i0Var3.f759a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(i0Var3.f761c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i7) {
        super.setImageLevel(i7);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        this.mImageHelper.c(i7);
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        i0 i0Var = this.mImageHelper;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            c0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c0 c0Var = this.mBackgroundTintHelper;
        if (c0Var != null) {
            c0Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        i0 i0Var = this.mImageHelper;
        if (i0Var != null) {
            if (i0Var.f760b == null) {
                i0Var.f760b = new j3();
            }
            j3 j3Var = i0Var.f760b;
            j3Var.f771a = colorStateList;
            j3Var.d = true;
            i0Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        i0 i0Var = this.mImageHelper;
        if (i0Var != null) {
            if (i0Var.f760b == null) {
                i0Var.f760b = new j3();
            }
            j3 j3Var = i0Var.f760b;
            j3Var.f772b = mode;
            j3Var.f773c = true;
            i0Var.a();
        }
    }

    public AppCompatImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.imageButtonStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageButton(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        i3.a(context);
        this.mHasLevel = false;
        h3.a(getContext(), this);
        c0 c0Var = new c0(this);
        this.mBackgroundTintHelper = c0Var;
        c0Var.d(attributeSet, i7);
        i0 i0Var = new i0(this);
        this.mImageHelper = i0Var;
        i0Var.b(attributeSet, i7);
    }
}
