package k3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c extends Drawable implements f, Animatable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f6498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6499b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6500c;
    public boolean d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f6502f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Paint f6505i;
    public Rect j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6501e = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f6503g = -1;

    public c(b bVar) {
        this.f6498a = bVar;
    }

    public final void a() {
        s3.g.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.d);
        h hVar = (h) this.f6498a.f6497b;
        if (hVar.f6515a.f9980l.f9961c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f6499b) {
            return;
        }
        this.f6499b = true;
        if (hVar.j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        ArrayList arrayList = hVar.f6517c;
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !hVar.f6519f) {
            hVar.f6519f = true;
            hVar.j = false;
            hVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.d) {
            return;
        }
        if (this.f6504h) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.j == null) {
                this.j = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.j);
            this.f6504h = false;
        }
        h hVar = (h) this.f6498a.f6497b;
        e eVar = hVar.f6522i;
        Bitmap bitmap = eVar != null ? eVar.f6512g : hVar.f6524l;
        if (this.j == null) {
            this.j = new Rect();
        }
        Rect rect = this.j;
        if (this.f6505i == null) {
            this.f6505i = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f6505i);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f6498a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((h) this.f6498a.f6497b).f6528p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((h) this.f6498a.f6497b).f6527o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f6499b;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f6504h = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i7) {
        if (this.f6505i == null) {
            this.f6505i = new Paint(2);
        }
        this.f6505i.setAlpha(i7);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f6505i == null) {
            this.f6505i = new Paint(2);
        }
        this.f6505i.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        s3.g.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.d);
        this.f6501e = z10;
        if (!z10) {
            this.f6499b = false;
            h hVar = (h) this.f6498a.f6497b;
            ArrayList arrayList = hVar.f6517c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                hVar.f6519f = false;
            }
        } else if (this.f6500c) {
            a();
        }
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f6500c = true;
        this.f6502f = 0;
        if (this.f6501e) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f6500c = false;
        this.f6499b = false;
        h hVar = (h) this.f6498a.f6497b;
        ArrayList arrayList = hVar.f6517c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            hVar.f6519f = false;
        }
    }
}
