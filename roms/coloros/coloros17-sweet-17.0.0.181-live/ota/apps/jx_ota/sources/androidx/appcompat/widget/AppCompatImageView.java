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
    public final a0 f606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g0 f607b;
    public boolean c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            a0Var.a();
        }
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            g0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            return a0Var.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            return a0Var.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        l3 l3Var;
        g0 g0Var = this.f607b;
        if (g0Var == null || (l3Var = g0Var.f768b) == null) {
            return null;
        }
        return (ColorStateList) l3Var.c;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        l3 l3Var;
        g0 g0Var = this.f607b;
        if (g0Var == null || (l3Var = g0Var.f768b) == null) {
            return null;
        }
        return (PorterDuff.Mode) l3Var.d;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(this.f607b.f767a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            a0Var.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i9) {
        super.setBackgroundResource(i9);
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            a0Var.f(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            g0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        g0 g0Var = this.f607b;
        if (g0Var != null && drawable != null && !this.c) {
            g0Var.c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (g0Var != null) {
            g0Var.a();
            if (this.c) {
                return;
            }
            ImageView imageView = g0Var.f767a;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(g0Var.c);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i9) {
        super.setImageLevel(i9);
        this.c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i9) {
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            g0Var.c(i9);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            g0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            a0Var.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        a0 a0Var = this.f606a;
        if (a0Var != null) {
            a0Var.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            if (g0Var.f768b == null) {
                g0Var.f768b = new l3();
            }
            l3 l3Var = g0Var.f768b;
            l3Var.c = colorStateList;
            l3Var.f808b = true;
            g0Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        g0 g0Var = this.f607b;
        if (g0Var != null) {
            if (g0Var.f768b == null) {
                g0Var.f768b = new l3();
            }
            l3 l3Var = g0Var.f768b;
            l3Var.d = mode;
            l3Var.f807a = true;
            g0Var.a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        k3.a(context);
        this.c = false;
        j3.a(getContext(), this);
        a0 a0Var = new a0(this);
        this.f606a = a0Var;
        a0Var.d(attributeSet, i9);
        g0 g0Var = new g0(this);
        this.f607b = g0Var;
        g0Var.b(attributeSet, i9);
    }
}
