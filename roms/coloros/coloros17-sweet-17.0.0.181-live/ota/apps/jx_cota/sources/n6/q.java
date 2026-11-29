package n6;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.util.Property;
import android.view.View;
import com.google.android.material.R$color;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class q extends o {
    @Override // n6.o
    public final float e() {
        return this.f7308v.getElevation();
    }

    @Override // n6.o
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.f7309w.f7222b).j) {
            super.f(rect);
            return;
        }
        if (this.f7293f) {
            FloatingActionButton floatingActionButton = this.f7308v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i7 = this.f7297k;
            if (sizeDimension < i7) {
                int sizeDimension2 = (i7 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // n6.o
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i7) {
        Drawable layerDrawable;
        w6.m mVar = this.f7289a;
        mVar.getClass();
        p pVar = new p(mVar);
        this.f7290b = pVar;
        pVar.setTintList(colorStateList);
        if (mode != null) {
            this.f7290b.setTintMode(mode);
        }
        w6.h hVar = this.f7290b;
        FloatingActionButton floatingActionButton = this.f7308v;
        hVar.j(floatingActionButton.getContext());
        if (i7 > 0) {
            Context context = floatingActionButton.getContext();
            w6.m mVar2 = this.f7289a;
            mVar2.getClass();
            b bVar = new b(mVar2);
            int iA = y.b.a(context, R$color.design_fab_stroke_top_outer_color);
            int iA2 = y.b.a(context, R$color.design_fab_stroke_top_inner_color);
            int iA3 = y.b.a(context, R$color.design_fab_stroke_end_inner_color);
            int iA4 = y.b.a(context, R$color.design_fab_stroke_end_outer_color);
            bVar.f7253i = iA;
            bVar.j = iA2;
            bVar.f7254k = iA3;
            bVar.f7255l = iA4;
            float f2 = i7;
            if (bVar.f7252h != f2) {
                bVar.f7252h = f2;
                bVar.f7247b.setStrokeWidth(f2 * 1.3333f);
                bVar.f7257n = true;
                bVar.invalidateSelf();
            }
            if (colorStateList != null) {
                bVar.f7256m = colorStateList.getColorForState(bVar.getState(), bVar.f7256m);
            }
            bVar.f7259p = colorStateList;
            bVar.f7257n = true;
            bVar.invalidateSelf();
            this.d = bVar;
            b bVar2 = this.d;
            bVar2.getClass();
            w6.h hVar2 = this.f7290b;
            hVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{bVar2, hVar2});
        } else {
            this.d = null;
            layerDrawable = this.f7290b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(u6.a.b(colorStateList2), layerDrawable, null);
        this.f7291c = rippleDrawable;
        this.f7292e = rippleDrawable;
    }

    @Override // n6.o
    public final void h() {
    }

    @Override // n6.o
    public final void i() {
        r();
    }

    @Override // n6.o
    public final void j(int[] iArr) {
    }

    @Override // n6.o
    public final void k(float f2, float f10, float f11) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(o.D, s(f2, f11));
        stateListAnimator.addState(o.E, s(f2, f10));
        stateListAnimator.addState(o.F, s(f2, f10));
        stateListAnimator.addState(o.G, s(f2, f10));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float[] fArr = {f2};
        FloatingActionButton floatingActionButton = this.f7308v;
        arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, "elevation", fArr).setDuration(0L));
        arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(o.C);
        stateListAnimator.addState(o.H, animatorSet);
        stateListAnimator.addState(o.I, s(0.0f, 0.0f));
        floatingActionButton.setStateListAnimator(stateListAnimator);
        if (p()) {
            r();
        }
    }

    @Override // n6.o
    public final void n(ColorStateList colorStateList) {
        Drawable drawable = this.f7291c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(u6.a.b(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    @Override // n6.o
    public final boolean p() {
        if (((FloatingActionButton) this.f7309w.f7222b).j) {
            return true;
        }
        return this.f7293f && this.f7308v.getSizeDimension() < this.f7297k;
    }

    @Override // n6.o
    public final void q() {
    }

    public final AnimatorSet s(float f2, float f10) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f7308v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f2).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f10).setDuration(100L));
        animatorSet.setInterpolator(o.C);
        return animatorSet;
    }
}
