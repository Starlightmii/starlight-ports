package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0583u1 extends ImageView {
    public final U0 b;
    public final C0555t1 c;
    public boolean d;

    public C0583u1(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        U0 u0 = this.b;
        if (u0 != null) {
            u0.a();
        }
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            c0555t1.a();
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

    public ColorStateList getSupportImageTintList() {
        Gn gn;
        C0555t1 c0555t1 = this.c;
        if (c0555t1 == null || (gn = (Gn) c0555t1.d) == null) {
            return null;
        }
        return gn.a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        Gn gn;
        C0555t1 c0555t1 = this.c;
        if (c0555t1 == null || (gn = (Gn) c0555t1.d) == null) {
            return null;
        }
        return gn.b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.c.c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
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

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            c0555t1.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null && drawable != null && !this.d) {
            c0555t1.b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (c0555t1 != null) {
            c0555t1.a();
            if (this.d) {
                return;
            }
            ImageView imageView = (ImageView) c0555t1.c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(c0555t1.b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i) {
        super.setImageLevel(i);
        this.d = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i) {
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            ImageView imageView = (ImageView) c0555t1.c;
            if (i != 0) {
                Drawable drawableU = fr.u(imageView.getContext(), i);
                if (drawableU != null) {
                    Rect rect = AbstractC0173f9.a;
                }
                imageView.setImageDrawable(drawableU);
            } else {
                imageView.setImageDrawable(null);
            }
            c0555t1.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            c0555t1.a();
        }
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

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            if (((Gn) c0555t1.d) == null) {
                c0555t1.d = new Gn();
            }
            Gn gn = (Gn) c0555t1.d;
            gn.a = colorStateList;
            gn.d = true;
            c0555t1.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C0555t1 c0555t1 = this.c;
        if (c0555t1 != null) {
            if (((Gn) c0555t1.d) == null) {
                c0555t1.d = new Gn();
            }
            Gn gn = (Gn) c0555t1.d;
            gn.b = mode;
            gn.c = true;
            c0555t1.a();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0583u1(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Fn.a(context);
        this.d = false;
        AbstractC0689xn.a(getContext(), this);
        U0 u0 = new U0(this);
        this.b = u0;
        u0.d(attributeSet, i);
        C0555t1 c0555t1 = new C0555t1(this);
        this.c = c0555t1;
        c0555t1.d(attributeSet, i);
    }
}
