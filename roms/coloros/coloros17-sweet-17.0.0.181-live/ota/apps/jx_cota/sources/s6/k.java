package s6;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import androidx.appcompat.widget.f3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f3 f9010k = new f3(Float.class, "growFraction", 14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f9011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f9012b;
    public ObjectAnimator d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f9014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f9015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9016g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9017h;
    public int j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f9018i = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f9013c = new a();

    public k(Context context, d dVar) {
        this.f9011a = context;
        this.f9012b = dVar;
        setAlpha(255);
    }

    public final float b() {
        d dVar = this.f9012b;
        if (dVar.f8981e == 0 && dVar.f8982f == 0) {
            return 1.0f;
        }
        return this.f9017h;
    }

    public final boolean c() {
        ObjectAnimator objectAnimator = this.f9014e;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean d() {
        ObjectAnimator objectAnimator = this.d;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean e(boolean z10, boolean z11, boolean z12) {
        a aVar = this.f9013c;
        ContentResolver contentResolver = this.f9011a.getContentResolver();
        aVar.getClass();
        return f(z10, z11, z12 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean f(boolean z10, boolean z11, boolean z12) {
        int i7 = 1;
        int i10 = 0;
        ObjectAnimator objectAnimator = this.d;
        f3 f3Var = f9010k;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f3Var, 0.0f, 1.0f);
            this.d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.d.setInterpolator(c6.a.f2693b);
            ObjectAnimator objectAnimator2 = this.d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.d = objectAnimator2;
            objectAnimator2.addListener(new j(this, i10));
        }
        if (this.f9014e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f3Var, 1.0f, 0.0f);
            this.f9014e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f9014e.setInterpolator(c6.a.f2693b);
            ObjectAnimator objectAnimator3 = this.f9014e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f9014e = objectAnimator3;
            objectAnimator3.addListener(new j(this, i7));
        }
        if (isVisible() || z10) {
            ObjectAnimator objectAnimator4 = z10 ? this.d : this.f9014e;
            if (!z12) {
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z13 = this.f9016g;
                    this.f9016g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f9016g = z13;
                }
                return super.setVisible(z10, false);
            }
            if (!z12 || !objectAnimator4.isRunning()) {
                boolean z14 = !z10 || super.setVisible(z10, false);
                d dVar = this.f9012b;
                if (!z10 ? dVar.f8982f != 0 : dVar.f8981e != 0) {
                    boolean z15 = this.f9016g;
                    this.f9016g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f9016g = z15;
                    return z14;
                }
                if (z11 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z14;
                }
                objectAnimator4.resume();
                return z14;
            }
        }
        return false;
    }

    public final void g(c cVar) {
        ArrayList arrayList = this.f9015f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f9015f.remove(cVar);
        if (this.f9015f.isEmpty()) {
            this.f9015f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.j;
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
    public final void setAlpha(int i7) {
        this.j = i7;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9018i.setColorFilter(colorFilter);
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
