package com.google.android.material.transformation;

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
import c6.a;
import c6.d;
import c6.e;
import c6.f;
import c6.g;
import c7.c;
import com.google.android.material.R$id;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import i0.f0;
import i0.o0;
import java.util.ArrayList;
import java.util.WeakHashMap;
import l.l;
import q8.b;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class FabTransformationBehavior extends ExpandableTransformationBehavior {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f4937c;
    public final RectF d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4938e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f4939f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4941h;

    public FabTransformationBehavior() {
        this.f4937c = new Rect();
        this.d = new RectF();
        this.f4938e = new RectF();
        this.f4939f = new int[2];
    }

    public static Pair c(float f2, float f10, boolean z10, b bVar) {
        f fVarF;
        f fVarF2;
        if (f2 == 0.0f || f10 == 0.0f) {
            fVarF = ((e) bVar.f8473b).f("translationXLinear");
            fVarF2 = ((e) bVar.f8473b).f("translationYLinear");
        } else if ((!z10 || f10 >= 0.0f) && (z10 || f10 <= 0.0f)) {
            fVarF = ((e) bVar.f8473b).f("translationXCurveDownwards");
            fVarF2 = ((e) bVar.f8473b).f("translationYCurveDownwards");
        } else {
            fVarF = ((e) bVar.f8473b).f("translationXCurveUpwards");
            fVarF2 = ((e) bVar.f8473b).f("translationYCurveUpwards");
        }
        return new Pair(fVarF, fVarF2);
    }

    public static float f(b bVar, f fVar, float f2) {
        long j = fVar.f2701a;
        f fVarF = ((e) bVar.f8473b).f("expansion");
        return a.a(f2, 0.0f, fVar.b().getInterpolation((((fVarF.f2701a + fVarF.f2702b) + 17) - j) / fVar.f2702b));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0367  */
    /* JADX WARN: Code duplicated, block: B:30:0x0152  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public final AnimatorSet b(View view, View view2, boolean z10, boolean z11) {
        ObjectAnimator objectAnimatorOfFloat;
        int i7;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        ArrayList arrayList;
        AnimatorSet animatorSet;
        int i10;
        ObjectAnimator objectAnimatorOfFloat4;
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2;
        b bVarH = h(view2.getContext(), z10);
        if (z10) {
            this.f4940g = view.getTranslationX();
            this.f4941h = view.getTranslationY();
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        WeakHashMap weakHashMap = o0.f6329a;
        float fI = f0.i(view2) - f0.i(view);
        if (z10) {
            if (!z11) {
                view2.setTranslationZ(-fI);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Z, -fI);
        }
        ((e) bVarH.f8473b).f("elevation").a(objectAnimatorOfFloat);
        arrayList2.add(objectAnimatorOfFloat);
        RectF rectF = this.d;
        float fD = d(view, view2, (g) bVarH.f8474c);
        float fE = e(view, view2, (g) bVarH.f8474c);
        Pair pairC = c(fD, fE, z10, bVarH);
        f fVar = (f) pairC.first;
        f fVar2 = (f) pairC.second;
        RectF rectF2 = this.f4938e;
        Rect rect = this.f4937c;
        if (z10) {
            i7 = 0;
            if (!z11) {
                view2.setTranslationX(-fD);
                view2.setTranslationY(-fE);
            }
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, 0.0f);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, 0.0f);
            float f2 = f(bVarH, fVar, -fD);
            float f10 = f(bVarH, fVar2, -fE);
            view2.getWindowVisibleDisplayFrame(rect);
            rectF.set(rect);
            g(view2, rectF2);
            rectF2.offset(f2, f10);
            rectF2.intersect(rectF);
            rectF.set(rectF2);
            objectAnimatorOfFloat3 = objectAnimatorOfFloat6;
            objectAnimatorOfFloat2 = objectAnimatorOfFloat5;
        } else {
            i7 = 0;
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_X, -fD);
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view2, (Property<View, Float>) View.TRANSLATION_Y, -fE);
        }
        fVar.a(objectAnimatorOfFloat2);
        fVar2.a(objectAnimatorOfFloat3);
        arrayList2.add(objectAnimatorOfFloat2);
        arrayList2.add(objectAnimatorOfFloat3);
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fD2 = d(view, view2, (g) bVarH.f8474c);
        float fE2 = e(view, view2, (g) bVarH.f8474c);
        Pair pairC2 = c(fD2, fE2, z10, bVarH);
        f fVar3 = (f) pairC2.first;
        f fVar4 = (f) pairC2.second;
        Property property = View.TRANSLATION_X;
        if (!z10) {
            fD2 = this.f4940g;
        }
        float f11 = fE2;
        float[] fArr = new float[1];
        fArr[i7] = fD2;
        ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, fArr);
        Property property2 = View.TRANSLATION_Y;
        if (!z10) {
            f11 = this.f4941h;
        }
        float[] fArr2 = new float[1];
        fArr2[i7] = f11;
        ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(view, (Property<View, Float>) property2, fArr2);
        fVar3.a(objectAnimatorOfFloat7);
        fVar4.a(objectAnimatorOfFloat8);
        arrayList2.add(objectAnimatorOfFloat7);
        arrayList2.add(objectAnimatorOfFloat8);
        boolean z12 = view2 instanceof i6.e;
        if (z12 && (view instanceof ImageView)) {
            i6.e eVar = (i6.e) view2;
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable == null) {
                arrayList = arrayList3;
            } else {
                drawable.mutate();
                if (z10) {
                    if (!z11) {
                        drawable.setAlpha(255);
                    }
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f2698a, i7);
                } else {
                    objectAnimatorOfInt2 = ObjectAnimator.ofInt(drawable, d.f2698a, 255);
                }
                objectAnimatorOfInt2.addUpdateListener(new c(i7, view2));
                ((e) bVarH.f8473b).f("iconFade").a(objectAnimatorOfInt2);
                arrayList2.add(objectAnimatorOfInt2);
                c7.d dVar = new c7.d(eVar, drawable);
                arrayList = arrayList3;
                arrayList.add(dVar);
            }
        } else {
            arrayList = arrayList3;
        }
        if (z12) {
            i6.e eVar2 = (i6.e) view2;
            g gVar = (g) bVarH.f8474c;
            g(view, rectF);
            rectF.offset(this.f4940g, this.f4941h);
            g(view2, rectF2);
            rectF2.offset(-d(view, view2, gVar), 0.0f);
            float fCenterX = rectF.centerX() - rectF2.left;
            g gVar2 = (g) bVarH.f8474c;
            g(view, rectF);
            rectF.offset(this.f4940g, this.f4941h);
            g(view2, rectF2);
            rectF2.offset(0.0f, -e(view, view2, gVar2));
            float fCenterY = rectF.centerY() - rectF2.top;
            FloatingActionButton floatingActionButton = (FloatingActionButton) view;
            if (floatingActionButton.isLaidOut()) {
                rect.set(0, 0, floatingActionButton.getWidth(), floatingActionButton.getHeight());
                floatingActionButton.i(rect);
            }
            float fWidth2 = rect.width() / 2.0f;
            f fVarF = ((e) bVarH.f8473b).f("expansion");
            if (z10) {
                if (!z11) {
                    eVar2.setRevealInfo(new i6.d(fCenterX, fCenterY, fWidth2));
                }
                if (z11) {
                    fWidth2 = eVar2.getRevealInfo().f6388c;
                }
                AnimatorSet animatorSetC = androidx.appcompat.app.b.c(eVar2, fCenterX, fCenterY, b0.o(fCenterX, fCenterY, fWidth, fHeight));
                animatorSetC.addListener(new c7.e(eVar2, 0));
                long j = fVarF.f2701a;
                int i11 = (int) fCenterX;
                int i12 = (int) fCenterY;
                if (j > 0) {
                    Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal(view2, i11, i12, fWidth2, fWidth2);
                    animatorCreateCircularReveal.setStartDelay(0L);
                    animatorCreateCircularReveal.setDuration(j);
                    arrayList2.add(animatorCreateCircularReveal);
                }
                animatorSet = animatorSetC;
            } else {
                float f12 = eVar2.getRevealInfo().f6388c;
                AnimatorSet animatorSetC2 = androidx.appcompat.app.b.c(eVar2, fCenterX, fCenterY, fWidth2);
                long j3 = fVarF.f2701a;
                int i13 = (int) fCenterX;
                int i14 = (int) fCenterY;
                long jMax = 0;
                if (j3 > 0) {
                    Animator animatorCreateCircularReveal2 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, f12, f12);
                    animatorCreateCircularReveal2.setStartDelay(0L);
                    animatorCreateCircularReveal2.setDuration(j3);
                    arrayList2.add(animatorCreateCircularReveal2);
                }
                l lVar = ((e) bVarH.f8473b).f2699a;
                int i15 = lVar.f6872c;
                int i16 = 0;
                while (i16 < i15) {
                    l lVar2 = lVar;
                    f fVar5 = (f) lVar.l(i16);
                    jMax = Math.max(jMax, fVar5.f2701a + fVar5.f2702b);
                    i16++;
                    i15 = i15;
                    lVar = lVar2;
                }
                long j4 = jMax;
                long j6 = fVarF.f2701a + fVarF.f2702b;
                if (j6 < j4) {
                    Animator animatorCreateCircularReveal3 = ViewAnimationUtils.createCircularReveal(view2, i13, i14, fWidth2, fWidth2);
                    animatorCreateCircularReveal3.setStartDelay(j6);
                    animatorCreateCircularReveal3.setDuration(j4 - j6);
                    arrayList2.add(animatorCreateCircularReveal3);
                }
                animatorSet = animatorSetC2;
            }
            fVarF.a(animatorSet);
            arrayList2.add(animatorSet);
            arrayList.add(new c7.e(eVar2, 1));
        }
        if (z12) {
            i6.e eVar3 = (i6.e) view2;
            WeakHashMap weakHashMap2 = o0.f6329a;
            ColorStateList colorStateListG = f0.g(view);
            int colorForState = colorStateListG != null ? colorStateListG.getColorForState(view.getDrawableState(), colorStateListG.getDefaultColor()) : 0;
            int i17 = 16777215 & colorForState;
            if (z10) {
                if (!z11) {
                    eVar3.setCircularRevealScrimColor(colorForState);
                }
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, i6.c.f6385a, i17);
            } else {
                objectAnimatorOfInt = ObjectAnimator.ofInt(eVar3, i6.c.f6385a, colorForState);
            }
            objectAnimatorOfInt.setEvaluator(c6.b.f2696a);
            ((e) bVarH.f8473b).f("color").a(objectAnimatorOfInt);
            arrayList2.add(objectAnimatorOfInt);
        }
        boolean z13 = view2 instanceof ViewGroup;
        if (z13) {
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
            } else if (z13) {
                viewGroup = (ViewGroup) view2;
            }
            if (viewGroup == null) {
                i10 = 0;
            } else {
                if (z10) {
                    if (!z11) {
                        c6.c.f2697a.set(viewGroup, Float.valueOf(0.0f));
                    }
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, c6.c.f2697a, 1.0f);
                } else {
                    i10 = 0;
                    objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewGroup, c6.c.f2697a, 0.0f);
                }
                ((e) bVarH.f8473b).f("contentFade").a(objectAnimatorOfFloat4);
                arrayList2.add(objectAnimatorOfFloat4);
            }
        } else {
            i10 = 0;
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        b0.w(animatorSet2, arrayList2);
        animatorSet2.addListener(new c7.b(z10, view2, view));
        int size = arrayList.size();
        for (int i18 = i10; i18 < size; i18++) {
            animatorSet2.addListener((Animator.AnimatorListener) arrayList.get(i18));
        }
        return animatorSet2;
    }

    public final float d(View view, View view2, g gVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f4938e;
        g(view, rectF);
        rectF.offset(this.f4940g, this.f4941h);
        g(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerX() - rectF.centerX()) + 0.0f;
    }

    public final float e(View view, View view2, g gVar) {
        RectF rectF = this.d;
        RectF rectF2 = this.f4938e;
        g(view, rectF);
        rectF.offset(this.f4940g, this.f4941h);
        g(view2, rectF2);
        gVar.getClass();
        return (rectF2.centerY() - rectF.centerY()) + 0.0f;
    }

    public final void g(View view, RectF rectF) {
        rectF.set(0.0f, 0.0f, view.getWidth(), view.getHeight());
        int[] iArr = this.f4939f;
        view.getLocationInWindow(iArr);
        rectF.offsetTo(iArr[0], iArr[1]);
        rectF.offset((int) (-view.getTranslationX()), (int) (-view.getTranslationY()));
    }

    public abstract b h(Context context, boolean z10);

    @Override // com.google.android.material.transformation.ExpandableBehavior, v.b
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

    @Override // v.b
    public final void onAttachedToLayoutParams(v.e eVar) {
        if (eVar.f9696h == 0) {
            eVar.f9696h = 80;
        }
    }

    public FabTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4937c = new Rect();
        this.d = new RectF();
        this.f4938e = new RectF();
        this.f4939f = new int[2];
    }
}
