package z5;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import com.coui.appcompat.poplist.v;
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.StateListAnimator;
import i6.w;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final g0.a C = n5.a.c;
    public static final int[] D = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] E = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] F = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_enabled};
    public static final int[] I = new int[0];
    public v B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i6.m f13759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public i6.h f13760b;
    public Drawable c;
    public c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f13761e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13762f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f13764h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f13765i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f13766j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f13767k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f13768l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public n5.e f13769m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public n5.e f13770n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f13771o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f13773q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f13775s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f13776t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f13777u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f13778v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final com.coui.appcompat.progressbar.o f13779w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f13763g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f13772p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f13774r = 0;
    public final Rect x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f13780y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f13781z = new RectF();
    public final Matrix A = new Matrix();

    public o(FloatingActionButton floatingActionButton, com.coui.appcompat.progressbar.o oVar) {
        this.f13778v = floatingActionButton;
        this.f13779w = oVar;
        StateListAnimator stateListAnimator = new StateListAnimator();
        q qVar = (q) this;
        stateListAnimator.addState(D, d(new m(qVar, 1)));
        stateListAnimator.addState(E, d(new m(qVar, 0)));
        stateListAnimator.addState(F, d(new m(qVar, 0)));
        stateListAnimator.addState(G, d(new m(qVar, 0)));
        stateListAnimator.addState(H, d(new m(qVar, 2)));
        stateListAnimator.addState(I, d(new l(qVar)));
        this.f13771o = floatingActionButton.getRotation();
    }

    public static ValueAnimator d(n nVar) {
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setInterpolator(C);
        valueAnimator.setDuration(100L);
        valueAnimator.addListener(nVar);
        valueAnimator.addUpdateListener(nVar);
        valueAnimator.setFloatValues(0.0f, 1.0f);
        return valueAnimator;
    }

    public final void a(float f3, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f13778v.getDrawable();
        if (drawable == null || this.f13773q == 0) {
            return;
        }
        RectF rectF = this.f13780y;
        RectF rectF2 = this.f13781z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f10 = this.f13773q;
        rectF2.set(0.0f, 0.0f, f10, f10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f11 = this.f13773q / 2.0f;
        matrix.postScale(f3, f3, f11, f11);
    }

    public final AnimatorSet b(n5.e eVar, float f3, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f3};
        FloatingActionButton floatingActionButton = this.f13778v;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) property, fArr);
        eVar.f("opacity").a(objectAnimatorOfFloat);
        arrayList.add(objectAnimatorOfFloat);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_X, f10);
        eVar.f("scale").a(objectAnimatorOfFloat2);
        arrayList.add(objectAnimatorOfFloat2);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.SCALE_Y, f10);
        eVar.f("scale").a(objectAnimatorOfFloat3);
        arrayList.add(objectAnimatorOfFloat3);
        Matrix matrix = this.A;
        a(f11, matrix);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new androidx.transition.b(), new j(this), new Matrix(matrix));
        eVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        a.a.G(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f3, float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f13778v;
        valueAnimatorOfFloat.addUpdateListener(new k(this, floatingActionButton.getAlpha(), f3, floatingActionButton.getScaleX(), f10, floatingActionButton.getScaleY(), this.f13772p, f11, new Matrix(this.A)));
        arrayList.add(valueAnimatorOfFloat);
        a.a.G(animatorSet, arrayList);
        Context context = floatingActionButton.getContext();
        int i9 = R$attr.motionDurationLong1;
        int integer = floatingActionButton.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1);
        TypedValue typedValueU = e9.a.U(i9, context);
        if (typedValueU != null && typedValueU.type == 16) {
            integer = typedValueU.data;
        }
        animatorSet.setDuration(integer);
        animatorSet.setInterpolator(u4.d.a0(floatingActionButton.getContext(), R$attr.motionEasingStandard, n5.a.f11831b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        int sizeDimension = this.f13762f ? (this.f13767k - this.f13778v.getSizeDimension()) / 2 : 0;
        float fE = this.f13763g ? e() + this.f13766j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fE));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fE * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i9);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f3, float f10, float f11);

    public final void l() {
        ArrayList<h> arrayList = this.f13777u;
        if (arrayList != null) {
            for (h hVar : arrayList) {
                androidx.core.view.h hVar2 = hVar.f13742a;
                hVar2.getClass();
                i6.h hVar3 = ((BottomAppBar) hVar2.f1387a).c;
                FloatingActionButton floatingActionButton = hVar.f13743b;
                hVar3.n(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void m() {
        ArrayList<h> arrayList = this.f13777u;
        if (arrayList != null) {
            for (h hVar : arrayList) {
                androidx.core.view.h hVar2 = hVar.f13742a;
                hVar2.getClass();
                FloatingActionButton floatingActionButton = hVar.f13743b;
                float translationX = floatingActionButton.getTranslationX();
                BottomAppBar bottomAppBar = (BottomAppBar) hVar2.f1387a;
                float f3 = bottomAppBar.getTopEdgeTreatment().f5356i;
                i6.h hVar3 = bottomAppBar.c;
                if (f3 != translationX) {
                    bottomAppBar.getTopEdgeTreatment().f5356i = translationX;
                    hVar3.invalidateSelf();
                }
                float scaleY = 0.0f;
                float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                if (bottomAppBar.getTopEdgeTreatment().f5355h != fMax) {
                    bottomAppBar.getTopEdgeTreatment().s(fMax);
                    hVar3.invalidateSelf();
                }
                if (floatingActionButton.getVisibility() == 0) {
                    scaleY = floatingActionButton.getScaleY();
                }
                hVar3.n(scaleY);
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable != null) {
            v.b.h(drawable, g6.a.b(colorStateList));
        }
    }

    public final void o(i6.m mVar) {
        this.f13759a = mVar;
        i6.h hVar = this.f13760b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        Object obj = this.c;
        if (obj instanceof w) {
            ((w) obj).setShapeAppearanceModel(mVar);
        }
        c cVar = this.d;
        if (cVar != null) {
            cVar.f13734o = mVar;
            cVar.invalidateSelf();
        }
    }

    public abstract boolean p();

    public abstract void q();

    public final void r() {
        Rect rect = this.x;
        f(rect);
        v6.a.h(this.f13761e, "Didn't initialize content background");
        boolean zP = p();
        com.coui.appcompat.progressbar.o oVar = this.f13779w;
        if (zP) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f13761e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f13761e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                oVar.getClass();
            }
        }
        int i9 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) oVar.f4501b;
        floatingActionButton.f5576p.set(i9, i10, i11, i12);
        int i13 = floatingActionButton.f5573h;
        floatingActionButton.setPadding(i9 + i13, i10 + i13, i11 + i13, i12 + i13);
    }
}
