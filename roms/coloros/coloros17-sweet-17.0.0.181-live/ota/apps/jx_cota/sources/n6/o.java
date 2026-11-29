package n6;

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
import com.google.android.material.R$attr;
import com.google.android.material.R$integer;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.StateListAnimator;
import java.util.ArrayList;
import w6.x;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static final v0.a C = c6.a.f2694c;
    public static final int[] D = {R.attr.state_pressed, R.attr.state_enabled};
    public static final int[] E = {R.attr.state_hovered, R.attr.state_focused, R.attr.state_enabled};
    public static final int[] F = {R.attr.state_focused, R.attr.state_enabled};
    public static final int[] G = {R.attr.state_hovered, R.attr.state_enabled};
    public static final int[] H = {R.attr.state_enabled};
    public static final int[] I = new int[0];
    public k B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public w6.m f7289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public w6.h f7290b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Drawable f7291c;
    public b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public LayerDrawable f7292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f7293f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f7295h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f7296i;
    public float j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f7297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Animator f7298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public c6.e f7299m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public c6.e f7300n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f7301o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f7303q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public ArrayList f7305s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public ArrayList f7306t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public ArrayList f7307u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final FloatingActionButton f7308v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final n1.c f7309w;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f7294g = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f7302p = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f7304r = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Rect f7310x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f7311y = new RectF();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final RectF f7312z = new RectF();
    public final Matrix A = new Matrix();

    public o(FloatingActionButton floatingActionButton, n1.c cVar) {
        this.f7308v = floatingActionButton;
        this.f7309w = cVar;
        StateListAnimator stateListAnimator = new StateListAnimator();
        q qVar = (q) this;
        stateListAnimator.addState(D, d(new m(qVar, 1)));
        stateListAnimator.addState(E, d(new m(qVar, 0)));
        stateListAnimator.addState(F, d(new m(qVar, 0)));
        stateListAnimator.addState(G, d(new m(qVar, 0)));
        stateListAnimator.addState(H, d(new m(qVar, 2)));
        stateListAnimator.addState(I, d(new l(qVar)));
        this.f7301o = floatingActionButton.getRotation();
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

    public final void a(float f2, Matrix matrix) {
        matrix.reset();
        Drawable drawable = this.f7308v.getDrawable();
        if (drawable == null || this.f7303q == 0) {
            return;
        }
        RectF rectF = this.f7311y;
        RectF rectF2 = this.f7312z;
        rectF.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        float f10 = this.f7303q;
        rectF2.set(0.0f, 0.0f, f10, f10);
        matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
        float f11 = this.f7303q / 2.0f;
        matrix.postScale(f2, f2, f11, f11);
    }

    public final AnimatorSet b(c6.e eVar, float f2, float f10, float f11) {
        ArrayList arrayList = new ArrayList();
        Property property = View.ALPHA;
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.f7308v;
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
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(floatingActionButton, new androidx.transition.b(), new i(this), new Matrix(matrix));
        eVar.f("iconScale").a(objectAnimatorOfObject);
        arrayList.add(objectAnimatorOfObject);
        AnimatorSet animatorSet = new AnimatorSet();
        b0.w(animatorSet, arrayList);
        return animatorSet;
    }

    public final AnimatorSet c(float f2, float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        FloatingActionButton floatingActionButton = this.f7308v;
        valueAnimatorOfFloat.addUpdateListener(new j(this, floatingActionButton.getAlpha(), f2, floatingActionButton.getScaleX(), f10, floatingActionButton.getScaleY(), this.f7302p, f11, new Matrix(this.A)));
        arrayList.add(valueAnimatorOfFloat);
        b0.w(animatorSet, arrayList);
        Context context = floatingActionButton.getContext();
        int i7 = R$attr.motionDurationLong1;
        int integer = floatingActionButton.getContext().getResources().getInteger(R$integer.material_motion_duration_long_1);
        TypedValue typedValueZ = b0.z(context, i7);
        if (typedValueZ != null && typedValueZ.type == 16) {
            integer = typedValueZ.data;
        }
        animatorSet.setDuration(integer);
        animatorSet.setInterpolator(com.bumptech.glide.d.s(floatingActionButton.getContext(), R$attr.motionEasingStandard, c6.a.f2693b));
        return animatorSet;
    }

    public abstract float e();

    public void f(Rect rect) {
        int sizeDimension = this.f7293f ? (this.f7297k - this.f7308v.getSizeDimension()) / 2 : 0;
        float fE = this.f7294g ? e() + this.j : 0.0f;
        int iMax = Math.max(sizeDimension, (int) Math.ceil(fE));
        int iMax2 = Math.max(sizeDimension, (int) Math.ceil(fE * 1.5f));
        rect.set(iMax, iMax2, iMax, iMax2);
    }

    public abstract void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7);

    public abstract void h();

    public abstract void i();

    public abstract void j(int[] iArr);

    public abstract void k(float f2, float f10, float f11);

    public final void l() {
        ArrayList arrayList = this.f7307u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                g gVar = (g) obj;
                r7.b bVar = gVar.f7266a;
                bVar.getClass();
                w6.h hVar = ((BottomAppBar) bVar.f8510a).f4240c;
                FloatingActionButton floatingActionButton = gVar.f7267b;
                hVar.m(floatingActionButton.getVisibility() == 0 ? floatingActionButton.getScaleY() : 0.0f);
            }
        }
    }

    public final void m() {
        ArrayList arrayList = this.f7307u;
        if (arrayList != null) {
            int size = arrayList.size();
            int i7 = 0;
            while (i7 < size) {
                Object obj = arrayList.get(i7);
                i7++;
                g gVar = (g) obj;
                r7.b bVar = gVar.f7266a;
                bVar.getClass();
                FloatingActionButton floatingActionButton = gVar.f7267b;
                float translationX = floatingActionButton.getTranslationX();
                BottomAppBar bottomAppBar = (BottomAppBar) bVar.f8510a;
                float f2 = bottomAppBar.getTopEdgeTreatment().f4278h;
                w6.h hVar = bottomAppBar.f4240c;
                if (f2 != translationX) {
                    bottomAppBar.getTopEdgeTreatment().f4278h = translationX;
                    hVar.invalidateSelf();
                }
                float scaleY = 0.0f;
                float fMax = Math.max(0.0f, -floatingActionButton.getTranslationY());
                if (bottomAppBar.getTopEdgeTreatment().f4277g != fMax) {
                    bottomAppBar.getTopEdgeTreatment().F(fMax);
                    hVar.invalidateSelf();
                }
                if (floatingActionButton.getVisibility() == 0) {
                    scaleY = floatingActionButton.getScaleY();
                }
                hVar.m(scaleY);
            }
        }
    }

    public void n(ColorStateList colorStateList) {
        Drawable drawable = this.f7291c;
        if (drawable != null) {
            b0.a.h(drawable, u6.a.b(colorStateList));
        }
    }

    public final void o(w6.m mVar) {
        this.f7289a = mVar;
        w6.h hVar = this.f7290b;
        if (hVar != null) {
            hVar.setShapeAppearanceModel(mVar);
        }
        Object obj = this.f7291c;
        if (obj instanceof x) {
            ((x) obj).setShapeAppearanceModel(mVar);
        }
        b bVar = this.d;
        if (bVar != null) {
            bVar.f7258o = mVar;
            bVar.invalidateSelf();
        }
    }

    public abstract boolean p();

    public abstract void q();

    public final void r() {
        Rect rect = this.f7310x;
        f(rect);
        x1.d.f(this.f7292e, "Didn't initialize content background");
        boolean zP = p();
        n1.c cVar = this.f7309w;
        if (zP) {
            super/*android.view.View*/.setBackgroundDrawable(new InsetDrawable((Drawable) this.f7292e, rect.left, rect.top, rect.right, rect.bottom));
        } else {
            LayerDrawable layerDrawable = this.f7292e;
            if (layerDrawable != null) {
                super/*android.view.View*/.setBackgroundDrawable(layerDrawable);
            } else {
                cVar.getClass();
            }
        }
        int i7 = rect.left;
        int i10 = rect.top;
        int i11 = rect.right;
        int i12 = rect.bottom;
        FloatingActionButton floatingActionButton = (FloatingActionButton) cVar.f7222b;
        floatingActionButton.f4539k.set(i7, i10, i11, i12);
        int i13 = floatingActionButton.f4537h;
        floatingActionButton.setPadding(i7 + i13, i10 + i13, i11 + i13, i12 + i13);
    }
}
