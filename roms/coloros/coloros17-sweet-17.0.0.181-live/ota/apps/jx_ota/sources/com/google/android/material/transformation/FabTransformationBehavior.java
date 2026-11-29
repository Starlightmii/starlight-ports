package com.google.android.material.transformation;

import a8.d;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.h0;
import androidx.core.view.k0;
import androidx.core.view.t0;
import androidx.core.view.x0;
import com.google.android.material.R$id;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import hg.c;
import java.util.ArrayList;
import java.util.WeakHashMap;
import k.j;
import n5.a;
import n5.b;
import n5.e;
import n5.f;
import n5.g;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {
    public final Rect c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f5920e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f5921f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f5922g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f5923h;

    public FabTransformationBehavior() {
        this.c = new Rect();
        this.d = new RectF();
        this.f5920e = new RectF();
        this.f5921f = new int[2];
    }

    public static Pair c(float f3, float f10, boolean z10, d dVar) {
        f fVarF;
        f fVarF2;
        if (f3 == 0.0f || f10 == 0.0f) {
            fVarF = ((e) dVar.f167b).f("translationXLinear");
            fVarF2 = ((e) dVar.f167b).f("translationYLinear");
        } else if ((!z10 || f10 >= 0.0f) && (z10 || f10 <= 0.0f)) {
            fVarF = ((e) dVar.f167b).f("translationXCurveDownwards");
            fVarF2 = ((e) dVar.f167b).f("translationYCurveDownwards");
        } else {
            fVarF = ((e) dVar.f167b).f("translationXCurveUpwards");
            fVarF2 = ((e) dVar.f167b).f("translationYCurveUpwards");
        }
        return new Pair(fVarF, fVarF2);
    }

    public static float f(d dVar, f fVar, float f3) {
        long j2 = fVar.f11838a;
        f fVarF = ((e) dVar.f167b).f("expansion");
        return a.a(f3, 0.0f, fVar.b().getInterpolation((((fVarF.f11838a + fVarF.f11839b) + 17) - j2) / fVar.f11839b));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0165  */
    /* JADX WARN: Code duplicated, block: B:81:0x034c  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet b(View view, View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        boolean z12;
        d dVar;
        AnimatorSet animatorSet;
        boolean z13;
        ObjectAnimator objectAnimatorOfInt;
        d dVar2;
        int i9;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt2;
        d dVarH = h(view2.getContext(), z10);
        if (z10) {
            this.f5922g = view.getTranslationX();
            this.f5923h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap weakHashMap = t0.f1408a;
        float fI = k0.i(view2) - k0.i(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        ((e) dVarH.f167b).f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.d;
        float fD = d(view, view2, (g) dVarH.c);
        float fE = e(view, view2, (g) dVarH.c);
        Pair pairC = c(fD, fE, z10, dVarH);
        f fVar = (f) pairC.first;
        f fVar2 = (f) pairC.second;
        RectF rectF2 = this.f5920e;
        Rect rect = this.c;
        if (z10) {
            if (!z11) {
                view2.setTranslationX(-fD);
                view2.setTranslationY(-fE);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float f3 = f(dVarH, fVar, -fD);
            float f10 = f(dVarH, fVar2, -fE);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            g(view2, rectF2);
            rectF2.offset(f3, f10);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fD);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fE);
        }
        fVar.a(objectAnimatorOfFloat2);
        fVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fD2 = d(view, view2, (g) dVarH.c);
        float fE2 = e(view, view2, (g) dVarH.c);
        Pair pairC2 = c(fD2, fE2, z10, dVarH);
        f fVar3 = (f) pairC2.first;
        f fVar4 = (f) pairC2.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fD2 = this.f5922g;
        }
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fD2);
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, z10 ? fE2 : this.f5923h);
        fVar3.a(objectAnimatorOfFloat7);
        fVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z14 = view2 instanceof u5.e;
        if (z14 && (view instanceof ImageView)) {
            u5.e eVar = (u5.e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, n5.d.f11835a, 0);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, n5.d.f11835a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new a2.d(view2, 7));
                ((e) dVarH.f167b).f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                x0 x0Var = new x0(1, eVar, drawable);
                arrayList = arrayList3;
                arrayList.add(x0Var);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z14) {
            u5.e eVar2 = (u5.e) view2;
            g gVar = (g) dVarH.c;
            g(view, rectF);
            rectF.offset(this.f5922g, this.f5923h);
            g(view2, rectF2);
            rectF2.offset(-d(view, view2, gVar), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            g gVar2 = (g) dVarH.c;
            g(view, rectF);
            rectF.offset(this.f5922g, this.f5923h);
            g(view2, rectF2);
            rectF2.offset(0.0f, -e(view, view2, gVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (h0.c(floatingActionButton)) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.i(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            f fVarF = ((e) dVarH.f167b).f("expansion");
            if (z10) {
                if (!z11) {
                    eVar2.setRevealInfo(new u5.d(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = eVar2.getRevealInfo().c;
                }
                AnimatorSet animatorSetR = u4.d.r(eVar2, fCenterX, fCenterY, c.l(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetR.addListener(new o6.c(eVar2, 0));
                long j2 = fVarF.f11838a;
                int i10 = (int) fCenterX;
                int i11 = (int) fCenterY;
                if (j2 > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i10, i11, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j2);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                animatorSet = animatorSetR;
                z12 = z14;
                dVar = dVarH;
            } else {
                float f11 = eVar2.getRevealInfo().c;
                AnimatorSet animatorSetR2 = u4.d.r(eVar2, fCenterX, fCenterY, fWidth2);
                long j3 = fVarF.f11838a;
                int i12 = (int) fCenterX;
                int i13 = (int) fCenterY;
                long jMax = 0;
                if (j3 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i12, i13, f11, f11);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j3);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                j jVar = ((e) dVarH.f167b).f11836a;
                int i14 = 0;
                for (int i15 = jVar.c; i14 < i15; i15 = i15) {
                    j jVar2 = jVar;
                    f fVar5 = (f) jVar.j(i14);
                    jMax = Math.max(jMax, fVar5.f11838a + fVar5.f11839b);
                    i14++;
                    dVarH = dVarH;
                    jVar = jVar2;
                    z14 = z14;
                }
                z12 = z14;
                dVar = dVarH;
                long j4 = fVarF.f11838a + fVarF.f11839b;
                if (j4 < jMax) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i12, i13, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j4);
                    animatorCreateCircularReveal3.setDuration(jMax - j4);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSet = animatorSetR2;
            }
            fVarF.a(animatorSet);
            arrayList2.add(animatorSet);
            arrayList.add(new o6.c(eVar2, 1));
        } else {
            z12 = z14;
            dVar = dVarH;
        }
        if (z12) {
            u5.e eVar3 = (u5.e) view2;
            WeakHashMap weakHashMap2 = t0.f1408a;
            ColorStateList colorStateListG = k0.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i16 = 16777215 & colorForState;
            z13 = z10;
            if (z13) {
                if (!z11) {
                    eVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, u5.c.f13277a, i16);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, u5.c.f13277a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(b.f11833a);
            dVar2 = dVar;
            ((e) dVar2.f167b).f("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        } else {
            z13 = z10;
            dVar2 = dVar;
        }
        boolean z15 = view2 instanceof ViewGroup;
        if (z15) {
            View viewFindViewById = view2.findViewById(R$id.mtrl_child_content_container);
            ViewGroup viewGroup = null;
            if (viewFindViewById != null) {
                if (viewFindViewById instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewFindViewById;
                }
            } else if ((view2 instanceof TransformationChildLayout) || (view2 instanceof TransformationChildCard)) {
                View childAt = ((ViewGroup) view2).getChildAt(0);
                if (childAt instanceof ViewGroup) {
                    viewGroup = (ViewGroup) childAt;
                }
            } else if (z15) {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i9 = 0;
            } else {
                if (z13) {
                    if (!z11) {
                        n5.c.f11834a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i9 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, n5.c.f11834a, 1.0f);
                } else {
                    i9 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, n5.c.f11834a, 0.0f);
                }
                ((e) dVar2.f167b).f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i9 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        a.a.G(animatorSet2, arrayList2);
        animatorSet2.addListener(new o6.b(z13, view2, view));
        int size = arrayList.size();
        for (int i17 = i9; i17 < size; i17++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i17));
        }
        return animatorSet2;
    }

    public final float d(View view, View view2, g gVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f5920e;
        g(view, rectF);
        rectF.offset(this.f5922g, this.f5923h);
        g(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float e(View view, View view2, g gVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f5920e;
        g(view, rectF);
        rectF.offset(this.f5922g, this.f5923h);
        g(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void g(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f5921f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract d h(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, p.b
    public final boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        if (view.getVisibility() == 8) {
            throw new IllegalStateException("This behavior cannot be attached to a GONE view. Set the view to INVISIBLE instead.");
        }
        if (!(view2 instanceof FloatingActionButton)) {
            return false;
        }
        int expandedComponentIdHint = ((FloatingActionButton) view2).getExpandedComponentIdHint();
        return expandedComponentIdHint == 0 || expandedComponentIdHint == view.getId();
    }

    @Override // p.b
    public final void onAttachedToLayoutParams(p.e eVar) {
        if (eVar.f12479h == 0) {
            eVar.f12479h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = new Rect();
        this.d = new RectF();
        this.f5920e = new RectF();
        this.f5921f = new int[2];
    }
}
