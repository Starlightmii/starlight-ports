package androidx.constraintlayout.motion.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.solver.widgets.ConstraintWidget$DimensionBehaviour;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n.g f1107a = new n.g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public n.g f1108b = new n.g();
    public androidx.constraintlayout.widget.o c = null;
    public androidx.constraintlayout.widget.o d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1109e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1110f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f1111g;

    public v(MotionLayout motionLayout) {
        this.f1111g = motionLayout;
    }

    public static void b(n.g gVar, n.g gVar2) {
        n.f lVar;
        ArrayList<n.f> arrayList = gVar.f11720g0;
        HashMap map = new HashMap();
        map.put(gVar, gVar2);
        gVar2.f11720g0.clear();
        gVar2.f(gVar, map);
        for (n.f fVar : arrayList) {
            if (fVar instanceof n.a) {
                lVar = new n.a();
            } else if (fVar instanceof n.k) {
                lVar = new n.k();
            } else if (fVar instanceof n.i) {
                lVar = new n.i();
            } else {
                lVar = fVar instanceof n.l ? new n.l() : new n.f();
            }
            gVar2.f11720g0.add(lVar);
            n.f fVar2 = lVar.K;
            if (fVar2 != null) {
                ((n.g) fVar2).f11720g0.remove(lVar);
                lVar.K = null;
            }
            lVar.K = gVar2;
            map.put(fVar, lVar);
        }
        for (n.f fVar3 : arrayList) {
            ((n.f) map.get(fVar3)).f(fVar3, map);
        }
    }

    public static n.f c(n.g gVar, View view) {
        if (gVar.W == view) {
            return gVar;
        }
        ArrayList arrayList = gVar.f11720g0;
        int size = arrayList.size();
        for (int i9 = 0; i9 < size; i9++) {
            n.f fVar = (n.f) arrayList.get(i9);
            if (fVar.W == view) {
                return fVar;
            }
        }
        return null;
    }

    public final void a() {
        int i9;
        MotionLayout motionLayout = this.f1111g;
        int childCount = motionLayout.getChildCount();
        motionLayout.f954j.clear();
        int i10 = 0;
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = motionLayout.getChildAt(i11);
            motionLayout.f954j.put(childAt, new p(childAt));
        }
        while (i10 < childCount) {
            View childAt2 = motionLayout.getChildAt(i10);
            p pVar = (p) motionLayout.f954j.get(childAt2);
            if (pVar == null) {
                i9 = childCount;
            } else {
                if (this.c != null) {
                    n.f fVarC = c(this.f1107a, childAt2);
                    if (fVarC != null) {
                        androidx.constraintlayout.widget.o oVar = this.c;
                        z zVar = pVar.d;
                        zVar.c = 0.0f;
                        zVar.d = 0.0f;
                        pVar.d(zVar);
                        float fN = fVarC.n();
                        float fO = fVarC.o();
                        float fM = fVarC.m();
                        i9 = childCount;
                        float fJ = fVarC.j();
                        zVar.f1120e = fN;
                        zVar.f1121f = fO;
                        zVar.f1122g = fM;
                        zVar.f1123h = fJ;
                        androidx.constraintlayout.widget.j jVarH = oVar.h(pVar.f1049b);
                        zVar.a(jVarH);
                        pVar.f1055j = jVarH.c.f1292f;
                        pVar.f1051f.c(fVarC, oVar, pVar.f1049b);
                    } else {
                        i9 = childCount;
                        if (motionLayout.f968z != 0) {
                            Log.e("MotionLayout", s4.a.q() + "no widget for  " + s4.a.s(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i9 = childCount;
                }
                if (this.d != null) {
                    n.f fVarC2 = c(this.f1108b, childAt2);
                    if (fVarC2 != null) {
                        androidx.constraintlayout.widget.o oVar2 = this.d;
                        z zVar2 = pVar.f1050e;
                        zVar2.c = 1.0f;
                        zVar2.d = 1.0f;
                        pVar.d(zVar2);
                        float fN2 = fVarC2.n();
                        float fO2 = fVarC2.o();
                        float fM2 = fVarC2.m();
                        float fJ2 = fVarC2.j();
                        zVar2.f1120e = fN2;
                        zVar2.f1121f = fO2;
                        zVar2.f1122g = fM2;
                        zVar2.f1123h = fJ2;
                        zVar2.a(oVar2.h(pVar.f1049b));
                        pVar.f1052g.c(fVarC2, oVar2, pVar.f1049b);
                    } else if (motionLayout.f968z != 0) {
                        Log.e("MotionLayout", s4.a.q() + "no widget for  " + s4.a.s(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i10++;
            childCount = i9;
        }
    }

    public final void d(androidx.constraintlayout.widget.o oVar, androidx.constraintlayout.widget.o oVar2) {
        this.c = oVar;
        this.d = oVar2;
        this.f1107a = new n.g();
        this.f1108b = new n.g();
        n.g gVar = this.f1107a;
        MotionLayout motionLayout = this.f1111g;
        androidx.constraintlayout.widget.f fVar = ((ConstraintLayout) motionLayout).mLayoutWidget.f11723j0;
        gVar.f11723j0 = fVar;
        gVar.f11722i0.f1153f = fVar;
        n.g gVar2 = this.f1108b;
        androidx.constraintlayout.widget.f fVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget.f11723j0;
        gVar2.f11723j0 = fVar2;
        gVar2.f11722i0.f1153f = fVar2;
        this.f1107a.f11720g0.clear();
        this.f1108b.f11720g0.clear();
        b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f1107a);
        b(((ConstraintLayout) motionLayout).mLayoutWidget, this.f1108b);
        if (motionLayout.f963t > 0.5d) {
            if (oVar != null) {
                f(this.f1107a, oVar);
            }
            f(this.f1108b, oVar2);
        } else {
            f(this.f1108b, oVar2);
            if (oVar != null) {
                f(this.f1107a, oVar);
            }
        }
        this.f1107a.f11724k0 = motionLayout.isRtl();
        this.f1107a.G();
        this.f1108b.f11724k0 = motionLayout.isRtl();
        this.f1108b.G();
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width == -2) {
                n.g gVar3 = this.f1107a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                gVar3.x(constraintWidget$DimensionBehaviour);
                this.f1108b.x(constraintWidget$DimensionBehaviour);
            }
            if (layoutParams.height == -2) {
                n.g gVar4 = this.f1107a;
                ConstraintWidget$DimensionBehaviour constraintWidget$DimensionBehaviour2 = ConstraintWidget$DimensionBehaviour.WRAP_CONTENT;
                gVar4.y(constraintWidget$DimensionBehaviour2);
                this.f1108b.y(constraintWidget$DimensionBehaviour2);
            }
        }
    }

    public final void e() {
        MotionLayout motionLayout = this.f1111g;
        int i9 = motionLayout.f948g;
        int i10 = motionLayout.f950h;
        int mode = View.MeasureSpec.getMode(i9);
        int mode2 = View.MeasureSpec.getMode(i10);
        motionLayout.d0 = mode;
        motionLayout.f945e0 = mode2;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f944e == motionLayout.getStartState()) {
            motionLayout.resolveSystem(this.f1108b, optimizationLevel, i9, i10);
            if (this.c != null) {
                motionLayout.resolveSystem(this.f1107a, optimizationLevel, i9, i10);
            }
        } else {
            if (this.c != null) {
                motionLayout.resolveSystem(this.f1107a, optimizationLevel, i9, i10);
            }
            motionLayout.resolveSystem(this.f1108b, optimizationLevel, i9, i10);
        }
        int i11 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            motionLayout.d0 = mode;
            motionLayout.f945e0 = mode2;
            if (motionLayout.f944e == motionLayout.getStartState()) {
                motionLayout.resolveSystem(this.f1108b, optimizationLevel, i9, i10);
                if (this.c != null) {
                    motionLayout.resolveSystem(this.f1107a, optimizationLevel, i9, i10);
                }
            } else {
                if (this.c != null) {
                    motionLayout.resolveSystem(this.f1107a, optimizationLevel, i9, i10);
                }
                motionLayout.resolveSystem(this.f1108b, optimizationLevel, i9, i10);
            }
            motionLayout.W = this.f1107a.m();
            motionLayout.f940a0 = this.f1107a.j();
            motionLayout.f942b0 = this.f1108b.m();
            int iJ = this.f1108b.j();
            motionLayout.f943c0 = iJ;
            motionLayout.V = (motionLayout.W == motionLayout.f942b0 && motionLayout.f940a0 == iJ) ? false : true;
        }
        int i12 = motionLayout.W;
        int i13 = motionLayout.f940a0;
        int i14 = motionLayout.d0;
        if (i14 == Integer.MIN_VALUE || i14 == 0) {
            i12 = (int) ((motionLayout.f947f0 * (motionLayout.f942b0 - i12)) + i12);
        }
        int i15 = i12;
        int i16 = motionLayout.f945e0;
        int i17 = (i16 == Integer.MIN_VALUE || i16 == 0) ? (int) ((motionLayout.f947f0 * (motionLayout.f943c0 - i13)) + i13) : i13;
        n.g gVar = this.f1107a;
        motionLayout.resolveMeasuredDimension(i9, i10, i15, i17, gVar.t0 || this.f1108b.t0, gVar.f11730u0 || this.f1108b.f11730u0);
        int childCount = motionLayout.getChildCount();
        motionLayout.f956k0.a();
        motionLayout.x = true;
        motionLayout.getWidth();
        motionLayout.getHeight();
        c0 c0Var = motionLayout.f939a.c;
        int i18 = c0Var != null ? c0Var.f986p : -1;
        HashMap map = motionLayout.f954j;
        if (i18 != -1) {
            for (int i19 = 0; i19 < childCount; i19++) {
                p pVar = (p) map.get(motionLayout.getChildAt(i19));
                if (pVar != null) {
                    pVar.f1069y = i18;
                }
            }
        }
        for (int i20 = 0; i20 < childCount; i20++) {
            p pVar2 = (p) map.get(motionLayout.getChildAt(i20));
            if (pVar2 != null) {
                motionLayout.f939a.e(pVar2);
                pVar2.e(motionLayout.getNanoTime());
            }
        }
        c0 c0Var2 = motionLayout.f939a.c;
        float f3 = c0Var2 != null ? c0Var2.f979i : 0.0f;
        if (f3 != 0.0f) {
            boolean z10 = ((double) f3) < 0.0d;
            float fAbs = Math.abs(f3);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i21 = 0; i21 < childCount; i21++) {
                p pVar3 = (p) map.get(motionLayout.getChildAt(i21));
                if (!Float.isNaN(pVar3.f1055j)) {
                    for (int i22 = 0; i22 < childCount; i22++) {
                        p pVar4 = (p) map.get(motionLayout.getChildAt(i22));
                        if (!Float.isNaN(pVar4.f1055j)) {
                            fMin = Math.min(fMin, pVar4.f1055j);
                            fMax = Math.max(fMax, pVar4.f1055j);
                        }
                    }
                    while (i11 < childCount) {
                        p pVar5 = (p) map.get(motionLayout.getChildAt(i11));
                        if (!Float.isNaN(pVar5.f1055j)) {
                            pVar5.f1057l = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                pVar5.f1056k = fAbs - (((fMax - pVar5.f1055j) / (fMax - fMin)) * fAbs);
                            } else {
                                pVar5.f1056k = fAbs - (((pVar5.f1055j - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i11++;
                    }
                    return;
                }
                z zVar = pVar3.f1050e;
                float f10 = zVar.f1120e;
                float f11 = zVar.f1121f;
                float f12 = z10 ? f11 - f10 : f11 + f10;
                fMin2 = Math.min(fMin2, f12);
                fMax2 = Math.max(fMax2, f12);
            }
            while (i11 < childCount) {
                p pVar6 = (p) map.get(motionLayout.getChildAt(i11));
                z zVar2 = pVar6.f1050e;
                float f13 = zVar2.f1120e;
                float f14 = zVar2.f1121f;
                float f15 = z10 ? f14 - f13 : f14 + f13;
                pVar6.f1057l = 1.0f / (1.0f - fAbs);
                pVar6.f1056k = fAbs - (((f15 - fMin2) * fAbs) / (fMax2 - fMin2));
                i11++;
            }
        }
    }

    public final void f(n.g gVar, androidx.constraintlayout.widget.o oVar) {
        SparseArray<n.f> sparseArray = new SparseArray<>();
        androidx.constraintlayout.widget.p pVar = new androidx.constraintlayout.widget.p();
        sparseArray.clear();
        sparseArray.put(0, gVar);
        MotionLayout motionLayout = this.f1111g;
        sparseArray.put(motionLayout.getId(), gVar);
        for (n.f fVar : gVar.f11720g0) {
            sparseArray.put(fVar.W.getId(), fVar);
        }
        for (n.f fVar2 : gVar.f11720g0) {
            View view = fVar2.W;
            int id2 = view.getId();
            HashMap map = oVar.c;
            if (map.containsKey(Integer.valueOf(id2))) {
                ((androidx.constraintlayout.widget.j) map.get(Integer.valueOf(id2))).a(pVar);
            }
            fVar2.z(oVar.h(view.getId()).d.c);
            fVar2.w(oVar.h(view.getId()).d.d);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id3 = constraintHelper.getId();
                HashMap map2 = oVar.c;
                if (map2.containsKey(Integer.valueOf(id3))) {
                    androidx.constraintlayout.widget.j jVar = (androidx.constraintlayout.widget.j) map2.get(Integer.valueOf(id3));
                    if (fVar2 instanceof n.l) {
                        constraintHelper.h(jVar, (n.l) fVar2, pVar, sparseArray);
                    }
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).l();
                }
            }
            pVar.resolveLayoutDirection(motionLayout.getLayoutDirection());
            int i9 = MotionLayout.f938p0;
            this.f1111g.applyConstraintsFromLayoutParams(false, view, fVar2, pVar, sparseArray);
            if (oVar.h(view.getId()).f1252b.c == 1) {
                fVar2.X = view.getVisibility();
            } else {
                fVar2.X = oVar.h(view.getId()).f1252b.f1295b;
            }
        }
        for (n.f fVar3 : gVar.f11720g0) {
            if (fVar3 instanceof n.i) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) fVar3.W;
                n.l lVar = (n.l) fVar3;
                constraintHelper2.getClass();
                lVar.f11765h0 = 0;
                Arrays.fill(lVar.f11764g0, (Object) null);
                for (int i10 = 0; i10 < constraintHelper2.f1220b; i10++) {
                    lVar.C(sparseArray.get(constraintHelper2.f1219a[i10]));
                }
                n.i iVar = (n.i) lVar;
                for (int i11 = 0; i11 < iVar.f11765h0; i11++) {
                    n.f fVar4 = iVar.f11764g0[i11];
                }
            }
        }
    }
}
