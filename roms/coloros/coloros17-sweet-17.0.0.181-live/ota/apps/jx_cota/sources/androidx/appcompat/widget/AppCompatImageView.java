package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c0 f538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f540c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            c0Var.a();
        }
        i0 i0Var = this.f539b;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            return c0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            return c0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        j3 j3Var;
        i0 i0Var = this.f539b;
        if (i0Var == null || (j3Var = i0Var.f760b) == null) {
            return null;
        }
        return j3Var.f771a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        j3 j3Var;
        i0 i0Var = this.f539b;
        if (i0Var == null || (j3Var = i0Var.f760b) == null) {
            return null;
        }
        return j3Var.f772b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f539b.f759a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            c0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i7) {
        super.setBackgroundResource(i7);
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            c0Var.f(i7);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        i0 i0Var = this.f539b;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        i0 i0Var = this.f539b;
        if (i0Var != null && drawable != null && !this.f540c) {
            i0Var.f761c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (i0Var != null) {
            i0Var.a();
            if (this.f540c) {
                return;
            }
            ImageView imageView = i0Var.f759a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(i0Var.f761c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i7) {
        super.setImageLevel(i7);
        this.f540c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i7) {
        i0 i0Var = this.f539b;
        if (i0Var != null) {
            i0Var.c(i7);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        i0 i0Var = this.f539b;
        if (i0Var != null) {
            i0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            c0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        c0 c0Var = this.f538a;
        if (c0Var != null) {
            c0Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        i0 i0Var = this.f539b;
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
        i0 i0Var = this.f539b;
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

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        i3.a(context);
        this.f540c = false;
        h3.a(getContext(), this);
        c0 c0Var = new c0(this);
        this.f538a = c0Var;
        c0Var.d(attributeSet, i7);
        i0 i0Var = new i0(this);
        this.f539b = i0Var;
        i0Var.b(attributeSet, i7);
    }
}
