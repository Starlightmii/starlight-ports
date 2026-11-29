package z5;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: loaded from: classes.dex */
public final class k implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f13748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f13749b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f13750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f13751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ float f13752g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Matrix f13753h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ o f13754i;

    public k(o oVar, float f3, float f10, float f11, float f12, float f13, float f14, float f15, Matrix matrix) {
        this.f13754i = oVar;
        this.f13748a = f3;
        this.f13749b = f10;
        this.c = f11;
        this.d = f12;
        this.f13750e = f13;
        this.f13751f = f14;
        this.f13752g = f15;
        this.f13753h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        o oVar = this.f13754i;
        oVar.f13778v.setAlpha(n5.a.b(this.f13748a, this.f13749b, 0.0f, 0.2f, fFloatValue));
        FloatingActionButton floatingActionButton = oVar.f13778v;
        float f3 = this.c;
        float f10 = this.d;
        floatingActionButton.setScaleX(n5.a.a(f3, f10, fFloatValue));
        oVar.f13778v.setScaleY(n5.a.a(this.f13750e, f10, fFloatValue));
        float f11 = this.f13751f;
        float f12 = this.f13752g;
        oVar.f13772p = n5.a.a(f11, f12, fFloatValue);
        float fA = n5.a.a(f11, f12, fFloatValue);
        Matrix matrix = this.f13753h;
        oVar.a(fA, matrix);
        oVar.f13778v.setImageMatrix(matrix);
    }
}
