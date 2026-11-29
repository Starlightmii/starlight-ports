package n6;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class j implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f7274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f7275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f7276c;
    public final /* synthetic */ float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f7277e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f7278f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f7279g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Matrix f7280h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f7281i;

    public j(o oVar, float f2, float f10, float f11, float f12, float f13, float f14, float f15, Matrix matrix) {
        this.f7281i = oVar;
        this.f7274a = f2;
        this.f7275b = f10;
        this.f7276c = f11;
        this.d = f12;
        this.f7277e = f13;
        this.f7278f = f14;
        this.f7279g = f15;
        this.f7280h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        o oVar = this.f7281i;
        oVar.f7308v.setAlpha(c6.a.b(this.f7274a, this.f7275b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = oVar.f7308v;
        float f2 = this.f7276c;
        float f10 = this.d;
        floatingActionButton.setScaleX(c6.a.a(f2, f10, fFloatValue));
        oVar.f7308v.setScaleY(c6.a.a(this.f7277e, f10, fFloatValue));
        float f11 = this.f7278f;
        float f12 = this.f7279g;
        oVar.f7302p = c6.a.a(f11, f12, fFloatValue);
        float fA = c6.a.a(f11, f12, fFloatValue);
        Matrix matrix = this.f7280h;
        oVar.a(fA, matrix);
        oVar.f7308v.setImageMatrix(matrix);
    }
}
