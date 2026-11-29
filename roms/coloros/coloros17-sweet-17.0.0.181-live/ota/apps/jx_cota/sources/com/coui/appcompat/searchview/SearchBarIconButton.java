package com.coui.appcompat.searchview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatImageView;
import b4.u;
import b4.y;
import com.oplus.view.material.OplusMaterialCornerParams;
import com.support.appcompat.R$attr;
import f5.o;

/* JADX INFO: loaded from: classes.dex */
public class SearchBarIconButton extends AppCompatImageView {
    public final Paint d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final k5.d f3898e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ColorDrawable f3899f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f3900g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f3901h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f3902i;
    public l5.a j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3903k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public OplusMaterialCornerParams f3904l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f3905m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public l5.b f3906n;

    public SearchBarIconButton(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.d = paint;
        k5.d dVar = new k5.d();
        this.f3898e = dVar;
        Context context2 = getContext();
        int i7 = R$attr.couiColorBar;
        ColorDrawable colorDrawable = new ColorDrawable(x1.j.d(context2, i7));
        this.f3899f = colorDrawable;
        this.f3900g = new Path();
        this.f3901h = new RectF();
        this.f3903k = false;
        this.f3904l = null;
        dVar.e(context, k5.b.f6545b);
        setBlurEffectEnable(t2.d.k(getContext()));
        setStrokeEffectEnable(t2.d.m(getContext()));
        setBackgroundColorTransparent(t2.d.k(getContext()));
        setOutlineProvider(new o());
        setClipToOutline(!t2.d.k(getContext()));
        v5.f.m(this);
        u uVar = new u(getContext(), this);
        this.f3902i = uVar;
        uVar.p(true);
        uVar.r(true);
        uVar.q(true);
        uVar.n(getWidth(), getHeight());
        y yVar = new y();
        yVar.f2620c = 2000.0f;
        yVar.f2619b = 0.35f;
        yVar.f2618a = 64 | 32;
        uVar.i(yVar);
        int iE = x1.j.e(getContext(), i7, 0);
        colorDrawable.setColor(iE);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(iE);
        this.f3905m = paint.getAlpha();
    }

    private void setCornerRadius(float f2) {
        if (t2.d.k(getContext())) {
            if (this.f3904l == null) {
                this.f3904l = new OplusMaterialCornerParams(60.0f, 2.0f);
            }
            this.f3904l.setRadius(f2);
            u3.e.b(this, this.f3904l);
        }
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.f3898e.b(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f3898e.setCallback(this);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k5.d dVar = this.f3898e;
        dVar.setCallback(null);
        dVar.a();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        k5.d dVar = this.f3898e;
        boolean z10 = dVar.f6576e;
        Path path = this.f3900g;
        if (z10) {
            canvas.save();
            canvas.clipPath(path);
            dVar.draw(canvas);
            canvas.restore();
        }
        if (this.f3903k) {
            canvas.drawPath(path, this.d);
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i7, int i10, int i11, int i12) {
        super.onSizeChanged(i7, i10, i11, i12);
        u uVar = this.f3902i;
        if (uVar != null) {
            uVar.n(i7, i10);
        }
        this.f3898e.setBounds(0, 0, i7, i10);
        setCornerRadius(getMeasuredWidth() / 2.0f);
        RectF rectF = this.f3901h;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        Path path = this.f3900g;
        path.reset();
        path.addOval(rectF, Path.Direction.CW);
    }

    public final void setBackgroundColorTransparent(boolean z10) {
        if (this.j == null) {
            l5.a aVar = new l5.a(getContext(), 1);
            this.j = aVar;
            aVar.f6964p = this.f3900g;
        }
        l5.a aVar2 = this.j;
        Drawable[] drawableArr = {aVar2};
        if (!z10) {
            drawableArr = new Drawable[]{this.f3899f, aVar2};
        }
        l5.c cVar = new l5.c(drawableArr);
        if (u3.f.d()) {
            setBackground(cVar);
            return;
        }
        if (this.f3906n == null) {
            l5.b bVar = new l5.b(getContext());
            this.f3906n = bVar;
            bVar.f6974h = 1;
            bVar.setRadius(-1);
        }
        setBackground(this.f3906n);
    }

    public final void setBlurEffectEnable(boolean z10) {
        if (z10) {
            u3.e.c(this, u3.c.f9573b);
        } else {
            u3.e.c(this, u3.c.f9572a);
        }
        setSpotLightEnabled(isEnabled() && z10);
        setBackgroundColorTransparent(z10);
        setClipToOutline(!z10);
        setCornerRadius(getMeasuredHeight() / 2.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.f3898e.c(z10);
    }

    public void setNoMaterialInContent(boolean z10) {
        this.f3903k = z10;
        invalidate();
    }

    public void setSpotLightEnabled(boolean z10) {
        this.f3898e.c(z10);
    }

    public final void setStrokeEffectEnable(boolean z10) {
        if (z10) {
            u3.e.d(this, u3.j.f9614c);
        } else {
            u3.e.d(this, u3.j.f9612a);
        }
    }
}
