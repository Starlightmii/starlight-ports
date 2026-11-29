package com.coui.appcompat.anim.ability;

import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.widget.ListView;
import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;
import com.coui.appcompat.poplist.RoundFrameLayout;
import com.coui.appcompat.poplist.h1;
import com.coui.appcompat.poplist.i1;

/* JADX INFO: loaded from: classes.dex */
public final class t extends s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3246g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3247h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3248i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f3249j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f3250k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f3251l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f3252m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f3253n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f3254o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f3255p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3256q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f3257r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public h1 f3258s;

    @Override // j1.d
    public final void d(j1.m mVar) {
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_X, this.f3246g);
        mVar.c(COUIIComposeMotionUnit$Property.SCALE_Y, this.f3247h);
        mVar.c(COUIIComposeMotionUnit$Property.ALPHA, this.f3248i);
        mVar.c(COUIIComposeMotionUnit$Property.TRANSLATE_Y, this.f3249j);
    }

    @Override // h1.a, j1.d
    public final void f(boolean z10) {
        androidx.dynamicanimation.animation.h hVar;
        this.f9367b = false;
        if (!z10 && (hVar = this.d) != null) {
            hVar.f1519a = 0.0f;
        }
        if (z10) {
            return;
        }
        this.f3246g = 1.0f;
        this.f3247h = 1.0f;
        this.f3248i = 1.0f;
        this.f3249j = 0.0f;
        this.f3250k = 1.0f;
        this.f3252m = 1.0f;
        this.f3251l = 1.0f;
        this.f3253n = 1.0f;
        this.f3254o = 1.0f;
        this.f3255p = 1.0f;
        this.f3256q = 0.0f;
        this.f3257r = 0.0f;
    }

    @Override // com.coui.appcompat.anim.ability.s
    public final void k(float f3) {
        View view;
        this.f3246g = b3.d.e(this.f3250k, this.f3251l, f3);
        this.f3247h = b3.d.e(this.f3252m, this.f3253n, f3);
        this.f3248i = b3.d.e(this.f3254o, this.f3255p, f3);
        this.f3249j = b3.d.e(this.f3256q, this.f3257r, f3);
        h1 h1Var = this.f3258s;
        if (h1Var != null) {
            i1 i1Var = h1Var.f4010a;
            if (i1Var.f3951q != null) {
                if (f3 < i1Var.D && (view = i1Var.f3952r.f4121q) != null) {
                    int i9 = i1Var.f4018v;
                    Rect rect = i1Var.f4017u;
                    view.getGlobalVisibleRect(rect);
                    RoundFrameLayout roundFrameLayout = i1Var.f3950p;
                    if (roundFrameLayout != null) {
                        rect.offset(-((int) roundFrameLayout.getTranslationX()), -((int) i1Var.f3950p.getTranslationY()));
                    }
                    int i10 = (rect.top - i1Var.f3952r.f4116l.top) - i1Var.f4016t;
                    i1Var.f4018v = i10;
                    if (i9 != i10) {
                        if (i1.E) {
                            StringBuilder sbR = androidx.view.e.r(i9, "onSubMenuProgressUpdate: dynamic anchor recalc, old=", ", new=");
                            sbR.append(i1Var.f4018v);
                            sbR.append(", dynamicAnchorTop=");
                            sbR.append(rect.top);
                            sbR.append(", subMenuTop=");
                            sbR.append(i1Var.f3952r.f4116l.top);
                            Log.d("PopupMenuAnimCtrl-S", sbR.toString());
                        }
                        t tVar = i1Var.f3939e;
                        if (tVar != null) {
                            tVar.f3256q = i1Var.f4018v;
                            tVar.f3257r = 0;
                        }
                    }
                }
                i1Var.D = f3;
                if (i1Var.f3951q.getVisibility() != 0) {
                    i1Var.f3951q.setVisibility(0);
                }
                int iE = (int) b3.d.e(i1Var.f4019w, 0, f3);
                int iE2 = (int) b3.d.e(i1Var.x, i1Var.f4020y, f3);
                RoundFrameLayout roundFrameLayout2 = i1Var.f3951q;
                roundFrameLayout2.f3883j = f3;
                Rect rect2 = roundFrameLayout2.f3877b;
                rect2.set(0, iE, i1Var.f3952r.f4116l.width(), iE2 + iE);
                if (roundFrameLayout2.getBackground() != null) {
                    roundFrameLayout2.getBackground().setBounds(rect2);
                }
                roundFrameLayout2.invalidateOutline();
                View childAt = i1Var.f3951q.getChildAt(0);
                if (childAt instanceof ListView) {
                    int i11 = 1;
                    while (true) {
                        ListView listView = (ListView) childAt;
                        if (i11 > listView.getChildCount()) {
                            break;
                        }
                        View childAt2 = listView.getChildAt(i11);
                        if (childAt2 != null && childAt2.getAlpha() != 1.0f) {
                            childAt2.setAlpha(1.0f);
                        }
                        i11++;
                    }
                }
            }
        }
        g1.i iVar = this.f3245f;
        g1.d dVar = this.f9366a;
        if (dVar != null) {
            dVar.d(iVar);
        }
    }
}
