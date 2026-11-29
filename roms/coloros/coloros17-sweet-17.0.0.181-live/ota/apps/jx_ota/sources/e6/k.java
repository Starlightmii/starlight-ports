package e6;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import androidx.appcompat.widget.g3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends Drawable implements Animatable {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final g3 f8669p = new g3(Float.class, "growFraction", 10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f8670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f8671b;
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f8672e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f8673f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f8675h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8677j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f8676i = new Paint();
    public a c = new a();

    public k(Context context, d dVar) {
        this.f8670a = context;
        this.f8671b = dVar;
        setAlpha(255);
    }

    public final float b() {
        d dVar = this.f8671b;
        if (dVar.f8640e == 0 && dVar.f8641f == 0) {
            return 1.0f;
        }
        return this.f8675h;
    }

    public final boolean c() {
        ObjectAnimator objectAnimator = this.f8672e;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean d() {
        ObjectAnimator objectAnimator = this.d;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean e(boolean z10, boolean z11, boolean z12) {
        a aVar = this.c;
        ContentResolver contentResolver = this.f8670a.getContentResolver();
        aVar.getClass();
        return f(z10, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean f(boolean z10, boolean z11, boolean z12) {
        int i9 = 1;
        int i10 = 0;
        ObjectAnimator objectAnimator = this.d;
        g3 g3Var = f8669p;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, g3Var, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.d.setInterpolator(n5.a.f11831b);
            ObjectAnimator objectAnimator2 = this.d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.d = objectAnimator2;
            objectAnimator2.addListener(new j(this, i10));
        }
        if (this.f8672e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, g3Var, 1.0f, 0.0f);
            this.f8672e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f8672e.setInterpolator(n5.a.f11831b);
            ObjectAnimator objectAnimator3 = this.f8672e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f8672e = objectAnimator3;
            objectAnimator3.addListener(new j(this, i9));
        }
        if (!isVisible() && !z10) {
            return false;
        }
        ObjectAnimator objectAnimator4 = z10 ? this.d : this.f8672e;
        if (!z12) {
            if (objectAnimator4.isRunning()) {
                objectAnimator4.end();
            } else {
                boolean z13 = this.f8674g;
                this.f8674g = true;
                new ValueAnimator[]{objectAnimator4}[0].end();
                this.f8674g = z13;
            }
            return super.setVisible(z10, false);
        }
        if (z12 && objectAnimator4.isRunning()) {
            return false;
        }
        boolean z14 = !z10 || super.setVisible(z10, false);
        d dVar = this.f8671b;
        if (!z10 ? dVar.f8641f != 0 : dVar.f8640e != 0) {
            boolean z15 = this.f8674g;
            this.f8674g = true;
            new ValueAnimator[]{objectAnimator4}[0].end();
            this.f8674g = z15;
            return z14;
        }
        if (z11 || !objectAnimator4.isPaused()) {
            objectAnimator4.start();
        } else {
            objectAnimator4.resume();
        }
        return z14;
    }

    public final void g(c cVar) {
        ArrayList arrayList = this.f8673f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f8673f.remove(cVar);
        if (this.f8673f.isEmpty()) {
            this.f8673f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f8677j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return d() || c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i9) {
        this.f8677j = i9;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8676i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        return e(z10, z11, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        f(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        f(false, true, false);
    }
}
