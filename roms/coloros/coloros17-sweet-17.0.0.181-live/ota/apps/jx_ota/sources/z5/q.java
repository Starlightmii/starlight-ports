package z5;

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
    @Override // z5.o
    public final float e() {
        return this.f13778v.getElevation();
    }

    @Override // z5.o
    public final void f(Rect rect) {
        if (((FloatingActionButton) this.f13779w.f4501b).f5575j) {
            super.f(rect);
            return;
        }
        if (this.f13762f) {
            FloatingActionButton floatingActionButton = this.f13778v;
            int sizeDimension = floatingActionButton.getSizeDimension();
            int i9 = this.f13767k;
            if (sizeDimension < i9) {
                int sizeDimension2 = (i9 - floatingActionButton.getSizeDimension()) / 2;
                rect.set(sizeDimension2, sizeDimension2, sizeDimension2, sizeDimension2);
                return;
            }
        }
        rect.set(0, 0, 0, 0);
    }

    @Override // z5.o
    public final void g(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i9) {
        Drawable layerDrawable;
        i6.m mVar = this.f13759a;
        mVar.getClass();
        p pVar = new p(mVar);
        this.f13760b = pVar;
        pVar.setTintList(colorStateList);
        if (mode != null) {
            this.f13760b.setTintMode(mode);
        }
        i6.h hVar = this.f13760b;
        FloatingActionButton floatingActionButton = this.f13778v;
        hVar.j(floatingActionButton.getContext());
        if (i9 > 0) {
            Context context = floatingActionButton.getContext();
            i6.m mVar2 = this.f13759a;
            mVar2.getClass();
            c cVar = new c(mVar2);
            int iA = r.d.a(context, R$color.design_fab_stroke_top_outer_color);
            int iA2 = r.d.a(context, R$color.design_fab_stroke_top_inner_color);
            int iA3 = r.d.a(context, R$color.design_fab_stroke_end_inner_color);
            int iA4 = r.d.a(context, R$color.design_fab_stroke_end_outer_color);
            cVar.f13728i = iA;
            cVar.f13729j = iA2;
            cVar.f13730k = iA3;
            cVar.f13731l = iA4;
            float f3 = i9;
            if (cVar.f13727h != f3) {
                cVar.f13727h = f3;
                cVar.f13723b.setStrokeWidth(f3 * 1.3333f);
                cVar.f13733n = true;
                cVar.invalidateSelf();
            }
            if (colorStateList != null) {
                cVar.f13732m = colorStateList.getColorForState(cVar.getState(), cVar.f13732m);
            }
            cVar.f13735p = colorStateList;
            cVar.f13733n = true;
            cVar.invalidateSelf();
            this.d = cVar;
            c cVar2 = this.d;
            cVar2.getClass();
            i6.h hVar2 = this.f13760b;
            hVar2.getClass();
            layerDrawable = new LayerDrawable(new Drawable[]{cVar2, hVar2});
        } else {
            this.d = null;
            layerDrawable = this.f13760b;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(g6.a.b(colorStateList2), layerDrawable, null);
        this.c = rippleDrawable;
        this.f13761e = rippleDrawable;
    }

    @Override // z5.o
    public final void h() {
    }

    @Override // z5.o
    public final void i() {
        r();
    }

    @Override // z5.o
    public final void j(int[] iArr) {
    }

    @Override // z5.o
    public final void k(float f3, float f10, float f11) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(o.D, s(f3, f11));
        stateListAnimator.addState(o.E, s(f3, f10));
        stateListAnimator.addState(o.F, s(f3, f10));
        stateListAnimator.addState(o.G, s(f3, f10));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        float[] fArr = {f3};
        FloatingActionButton floatingActionButton = this.f13778v;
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

    @Override // z5.o
    public final void n(ColorStateList colorStateList) {
        Drawable drawable = this.c;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(g6.a.b(colorStateList));
        } else {
            super.n(colorStateList);
        }
    }

    @Override // z5.o
    public final boolean p() {
        return ((FloatingActionButton) this.f13779w.f4501b).f5575j || (this.f13762f && this.f13778v.getSizeDimension() < this.f13767k);
    }

    @Override // z5.o
    public final void q() {
    }

    public final AnimatorSet s(float f3, float f10) {
        AnimatorSet animatorSet = new AnimatorSet();
        FloatingActionButton floatingActionButton = this.f13778v;
        animatorSet.play(ObjectAnimator.ofFloat(floatingActionButton, "elevation", f3).setDuration(0L)).with(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f10).setDuration(100L));
        animatorSet.setInterpolator(o.C);
        return animatorSet;
    }
}
