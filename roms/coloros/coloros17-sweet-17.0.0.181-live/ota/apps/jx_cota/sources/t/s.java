package t;

import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p.f f9271a = new p.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p.f f9272b = new p.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.constraintlayout.widget.n f9273c = null;
    public androidx.constraintlayout.widget.n d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f9275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f9276g;

    public s(MotionLayout motionLayout) {
        this.f9276g = motionLayout;
    }

    public static void c(p.f fVar, p.f fVar2) {
        p.e jVar;
        ArrayList arrayList = fVar.f8064u0;
        HashMap map = new HashMap();
        map.put(fVar, fVar2);
        fVar2.f8064u0.clear();
        fVar2.g(fVar, map);
        int size = arrayList.size();
        int i7 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            p.e eVar = (p.e) obj;
            if (eVar instanceof p.a) {
                jVar = new p.a();
            } else if (eVar instanceof p.i) {
                jVar = new p.i();
            } else if (eVar instanceof p.h) {
                jVar = new p.h();
            } else if (eVar instanceof p.l) {
                jVar = new p.l();
            } else {
                jVar = eVar instanceof p.j ? new p.j() : new p.e();
            }
            fVar2.f8064u0.add(jVar);
            p.e eVar2 = jVar.V;
            if (eVar2 != null) {
                ((p.f) eVar2).f8064u0.remove(jVar);
                jVar.D();
            }
            jVar.V = fVar2;
            map.put(eVar, jVar);
        }
        int size2 = arrayList.size();
        while (i7 < size2) {
            Object obj2 = arrayList.get(i7);
            i7++;
            p.e eVar3 = (p.e) obj2;
            ((p.e) map.get(eVar3)).g(eVar3, map);
        }
    }

    public static p.e d(p.f fVar, View view) {
        if (fVar.f8034h0 == view) {
            return fVar;
        }
        ArrayList arrayList = fVar.f8064u0;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            p.e eVar = (p.e) arrayList.get(i7);
            if (eVar.f8034h0 == view) {
                return eVar;
            }
        }
        return null;
    }

    public final void a() {
        int i7;
        SparseArray sparseArray;
        int[] iArr;
        int i10;
        Interpolator interpolatorLoadInterpolator;
        MotionLayout motionLayout = this.f9276g;
        int childCount = motionLayout.getChildCount();
        motionLayout.f981k.clear();
        SparseArray sparseArray2 = new SparseArray();
        int[] iArr2 = new int[childCount];
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = motionLayout.getChildAt(i11);
            n nVar = new n(childAt);
            int id = childAt.getId();
            iArr2[i11] = id;
            sparseArray2.put(id, nVar);
            motionLayout.f981k.put(childAt, nVar);
        }
        int i12 = 0;
        while (i12 < childCount) {
            View childAt2 = motionLayout.getChildAt(i12);
            n nVar2 = (n) motionLayout.f981k.get(childAt2);
            if (nVar2 == null) {
                i7 = childCount;
                sparseArray = sparseArray2;
                iArr = iArr2;
                i10 = i12;
            } else {
                androidx.constraintlayout.widget.n nVar3 = this.f9273c;
                x xVar = nVar2.f9234f;
                if (nVar3 != null) {
                    p.e eVarD = d(this.f9271a, childAt2);
                    if (eVarD != null) {
                        Rect rectF = MotionLayout.f(motionLayout, eVarD);
                        androidx.constraintlayout.widget.n nVar4 = this.f9273c;
                        int width = motionLayout.getWidth();
                        iArr = iArr2;
                        int height = motionLayout.getHeight();
                        i10 = i12;
                        int i13 = nVar4.f1210c;
                        sparseArray = sparseArray2;
                        if (i13 != 0) {
                            n.g(rectF, nVar2.f9230a, i13, width, height);
                        }
                        xVar.f9290c = 0.0f;
                        xVar.d = 0.0f;
                        nVar2.f(xVar);
                        i7 = childCount;
                        xVar.d(rectF.left, rectF.top, rectF.width(), rectF.height());
                        androidx.constraintlayout.widget.i iVarH = nVar4.h(nVar2.f9232c);
                        xVar.a(iVarH);
                        androidx.constraintlayout.widget.k kVar = iVarH.d;
                        nVar2.f9239l = kVar.f1182g;
                        nVar2.f9236h.c(rectF, nVar4, i13, nVar2.f9232c);
                        nVar2.B = iVarH.f1133f.f1200i;
                        nVar2.D = kVar.j;
                        nVar2.E = kVar.f1184i;
                        Context context = nVar2.f9231b.getContext();
                        int i14 = kVar.f1186l;
                        String str = kVar.f1185k;
                        int i15 = kVar.f1187m;
                        if (i14 == -2) {
                            interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i15);
                        } else if (i14 == -1) {
                            interpolatorLoadInterpolator = new m(o.e.d(str), 0);
                        } else if (i14 == 0) {
                            interpolatorLoadInterpolator = new AccelerateDecelerateInterpolator();
                        } else if (i14 == 1) {
                            interpolatorLoadInterpolator = new AccelerateInterpolator();
                        } else if (i14 == 2) {
                            interpolatorLoadInterpolator = new DecelerateInterpolator();
                        } else if (i14 != 4) {
                            interpolatorLoadInterpolator = i14 != 5 ? null : new OvershootInterpolator();
                        } else {
                            interpolatorLoadInterpolator = new BounceInterpolator();
                        }
                        nVar2.F = interpolatorLoadInterpolator;
                    } else {
                        i7 = childCount;
                        sparseArray = sparseArray2;
                        iArr = iArr2;
                        i10 = i12;
                        if (motionLayout.f996u != 0) {
                            Log.e("MotionLayout", pa.d.i() + "no widget for  " + pa.d.k(childAt2) + " (" + childAt2.getClass().getName() + ")");
                        }
                    }
                } else {
                    i7 = childCount;
                    sparseArray = sparseArray2;
                    iArr = iArr2;
                    i10 = i12;
                }
                if (this.d != null) {
                    p.e eVarD2 = d(this.f9272b, childAt2);
                    if (eVarD2 != null) {
                        Rect rectF2 = MotionLayout.f(motionLayout, eVarD2);
                        androidx.constraintlayout.widget.n nVar5 = this.d;
                        int width2 = motionLayout.getWidth();
                        int height2 = motionLayout.getHeight();
                        int i16 = nVar5.f1210c;
                        if (i16 != 0) {
                            n.g(rectF2, nVar2.f9230a, i16, width2, height2);
                            rectF2 = nVar2.f9230a;
                        }
                        x xVar2 = nVar2.f9235g;
                        xVar2.f9290c = 1.0f;
                        xVar2.d = 1.0f;
                        nVar2.f(xVar2);
                        xVar2.d(rectF2.left, rectF2.top, rectF2.width(), rectF2.height());
                        xVar2.a(nVar5.h(nVar2.f9232c));
                        nVar2.f9237i.c(rectF2, nVar5, i16, nVar2.f9232c);
                    } else if (motionLayout.f996u != 0) {
                        Log.e("MotionLayout", pa.d.i() + "no widget for  " + pa.d.k(childAt2) + " (" + childAt2.getClass().getName() + ")");
                    }
                }
            }
            i12 = i10 + 1;
            iArr2 = iArr;
            sparseArray2 = sparseArray;
            childCount = i7;
        }
        SparseArray sparseArray3 = sparseArray2;
        int[] iArr3 = iArr2;
        int i17 = childCount;
        int i18 = 0;
        while (i18 < i17) {
            SparseArray sparseArray4 = sparseArray3;
            n nVar6 = (n) sparseArray4.get(iArr3[i18]);
            int i19 = nVar6.f9234f.f9296k;
            if (i19 != -1) {
                n nVar7 = (n) sparseArray4.get(i19);
                nVar6.f9234f.f(nVar7, nVar7.f9234f);
                nVar6.f9235g.f(nVar7, nVar7.f9235g);
            }
            i18++;
            sparseArray3 = sparseArray4;
        }
    }

    public final void b(int i7, int i10) {
        MotionLayout motionLayout = this.f9276g;
        int optimizationLevel = motionLayout.getOptimizationLevel();
        if (motionLayout.f972f == motionLayout.getStartState()) {
            p.f fVar = this.f9272b;
            androidx.constraintlayout.widget.n nVar = this.d;
            motionLayout.resolveSystem(fVar, optimizationLevel, (nVar == null || nVar.f1210c == 0) ? i7 : i10, (nVar == null || nVar.f1210c == 0) ? i10 : i7);
            androidx.constraintlayout.widget.n nVar2 = this.f9273c;
            if (nVar2 != null) {
                p.f fVar2 = this.f9271a;
                int i11 = nVar2.f1210c;
                int i12 = i11 == 0 ? i7 : i10;
                if (i11 == 0) {
                    i7 = i10;
                }
                motionLayout.resolveSystem(fVar2, optimizationLevel, i12, i7);
                return;
            }
            return;
        }
        androidx.constraintlayout.widget.n nVar3 = this.f9273c;
        if (nVar3 != null) {
            p.f fVar3 = this.f9271a;
            int i13 = nVar3.f1210c;
            motionLayout.resolveSystem(fVar3, optimizationLevel, i13 == 0 ? i7 : i10, i13 == 0 ? i10 : i7);
        }
        p.f fVar4 = this.f9272b;
        androidx.constraintlayout.widget.n nVar4 = this.d;
        int i14 = (nVar4 == null || nVar4.f1210c == 0) ? i7 : i10;
        if (nVar4 == null || nVar4.f1210c == 0) {
            i7 = i10;
        }
        motionLayout.resolveSystem(fVar4, optimizationLevel, i14, i7);
    }

    public final void e(androidx.constraintlayout.widget.n nVar, androidx.constraintlayout.widget.n nVar2) {
        this.f9273c = nVar;
        this.d = nVar2;
        this.f9271a = new p.f();
        this.f9272b = new p.f();
        p.f fVar = this.f9271a;
        MotionLayout motionLayout = this.f9276g;
        androidx.constraintlayout.widget.d dVar = ((ConstraintLayout) motionLayout).mLayoutWidget.f8068y0;
        fVar.f8068y0 = dVar;
        fVar.f8066w0.f8325f = dVar;
        p.f fVar2 = this.f9272b;
        androidx.constraintlayout.widget.d dVar2 = ((ConstraintLayout) motionLayout).mLayoutWidget.f8068y0;
        fVar2.f8068y0 = dVar2;
        fVar2.f8066w0.f8325f = dVar2;
        this.f9271a.f8064u0.clear();
        this.f9272b.f8064u0.clear();
        c(((ConstraintLayout) motionLayout).mLayoutWidget, this.f9271a);
        c(((ConstraintLayout) motionLayout).mLayoutWidget, this.f9272b);
        if (motionLayout.f989o > 0.5d) {
            if (nVar != null) {
                g(this.f9271a, nVar);
            }
            g(this.f9272b, nVar2);
        } else {
            g(this.f9272b, nVar2);
            if (nVar != null) {
                g(this.f9271a, nVar);
            }
        }
        this.f9271a.f8069z0 = motionLayout.isRtl();
        p.f fVar3 = this.f9271a;
        fVar3.f8065v0.I(fVar3);
        this.f9272b.f8069z0 = motionLayout.isRtl();
        p.f fVar4 = this.f9272b;
        fVar4.f8065v0.I(fVar4);
        ViewGroup.LayoutParams layoutParams = motionLayout.getLayoutParams();
        if (layoutParams != null) {
            int i7 = layoutParams.width;
            p.d dVar3 = p.d.f8018b;
            if (i7 == -2) {
                this.f9271a.N(dVar3);
                this.f9272b.N(dVar3);
            }
            if (layoutParams.height == -2) {
                this.f9271a.O(dVar3);
                this.f9272b.O(dVar3);
            }
        }
    }

    public final void f() {
        HashMap map;
        MotionLayout motionLayout = this.f9276g;
        int i7 = motionLayout.f976h;
        int i10 = motionLayout.f978i;
        int mode = View.MeasureSpec.getMode(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        motionLayout.W = mode;
        motionLayout.f965a0 = mode2;
        motionLayout.getOptimizationLevel();
        b(i7, i10);
        int i11 = 0;
        if (!(motionLayout.getParent() instanceof MotionLayout) || mode != 1073741824 || mode2 != 1073741824) {
            b(i7, i10);
            motionLayout.S = this.f9271a.r();
            motionLayout.T = this.f9271a.l();
            motionLayout.U = this.f9272b.r();
            int iL = this.f9272b.l();
            motionLayout.V = iL;
            motionLayout.R = (motionLayout.S == motionLayout.U && motionLayout.T == iL) ? false : true;
        }
        int i12 = motionLayout.S;
        int i13 = motionLayout.T;
        int i14 = motionLayout.W;
        if (i14 == Integer.MIN_VALUE || i14 == 0) {
            i12 = (int) ((motionLayout.f967b0 * (motionLayout.U - i12)) + i12);
        }
        int i15 = motionLayout.f965a0;
        if (i15 == Integer.MIN_VALUE || i15 == 0) {
            i13 = (int) ((motionLayout.f967b0 * (motionLayout.V - i13)) + i13);
        }
        p.f fVar = this.f9271a;
        motionLayout.resolveMeasuredDimension(i7, i10, i12, i13, fVar.I0 || this.f9272b.I0, fVar.J0 || this.f9272b.J0);
        int childCount = motionLayout.getChildCount();
        motionLayout.f980j0.a();
        motionLayout.f994s = true;
        SparseArray sparseArray = new SparseArray();
        int i16 = 0;
        while (true) {
            map = motionLayout.f981k;
            if (i16 >= childCount) {
                break;
            }
            View childAt = motionLayout.getChildAt(i16);
            sparseArray.put(childAt.getId(), (n) map.get(childAt));
            i16++;
        }
        int width = motionLayout.getWidth();
        int height = motionLayout.getHeight();
        z zVar = motionLayout.f964a.f9115c;
        int i17 = zVar != null ? zVar.f9319p : -1;
        if (i17 != -1) {
            for (int i18 = 0; i18 < childCount; i18++) {
                n nVar = (n) map.get(motionLayout.getChildAt(i18));
                if (nVar != null) {
                    nVar.A = i17;
                }
            }
        }
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        int[] iArr = new int[map.size()];
        int i19 = 0;
        for (int i20 = 0; i20 < childCount; i20++) {
            n nVar2 = (n) map.get(motionLayout.getChildAt(i20));
            int i21 = nVar2.f9234f.f9296k;
            if (i21 != -1) {
                sparseBooleanArray.put(i21, true);
                iArr[i19] = nVar2.f9234f.f9296k;
                i19++;
            }
        }
        if (motionLayout.K != null) {
            for (int i22 = 0; i22 < i19; i22++) {
                n nVar3 = (n) map.get(motionLayout.findViewById(iArr[i22]));
                if (nVar3 != null) {
                    motionLayout.f964a.f(nVar3);
                }
            }
            ArrayList arrayList = motionLayout.K;
            int size = arrayList.size();
            int i23 = 0;
            while (i23 < size) {
                Object obj = arrayList.get(i23);
                i23++;
                ((MotionHelper) obj).r(motionLayout, map);
            }
            for (int i24 = 0; i24 < i19; i24++) {
                n nVar4 = (n) map.get(motionLayout.findViewById(iArr[i24]));
                if (nVar4 != null) {
                    nVar4.h(motionLayout.getNanoTime(), width, height);
                }
            }
        } else {
            for (int i25 = 0; i25 < i19; i25++) {
                n nVar5 = (n) map.get(motionLayout.findViewById(iArr[i25]));
                if (nVar5 != null) {
                    motionLayout.f964a.f(nVar5);
                    nVar5.h(motionLayout.getNanoTime(), width, height);
                }
            }
        }
        for (int i26 = 0; i26 < childCount; i26++) {
            View childAt2 = motionLayout.getChildAt(i26);
            n nVar6 = (n) map.get(childAt2);
            if (!sparseBooleanArray.get(childAt2.getId()) && nVar6 != null) {
                motionLayout.f964a.f(nVar6);
                nVar6.h(motionLayout.getNanoTime(), width, height);
            }
        }
        z zVar2 = motionLayout.f964a.f9115c;
        float f2 = zVar2 != null ? zVar2.f9313i : 0.0f;
        if (f2 != 0.0f) {
            boolean z10 = ((double) f2) < 0.0d;
            float fAbs = Math.abs(f2);
            float fMax = -3.4028235E38f;
            float fMin = Float.MAX_VALUE;
            float fMax2 = -3.4028235E38f;
            float fMin2 = Float.MAX_VALUE;
            for (int i27 = 0; i27 < childCount; i27++) {
                n nVar7 = (n) map.get(motionLayout.getChildAt(i27));
                if (!Float.isNaN(nVar7.f9239l)) {
                    for (int i28 = 0; i28 < childCount; i28++) {
                        n nVar8 = (n) map.get(motionLayout.getChildAt(i28));
                        if (!Float.isNaN(nVar8.f9239l)) {
                            fMin = Math.min(fMin, nVar8.f9239l);
                            fMax = Math.max(fMax, nVar8.f9239l);
                        }
                    }
                    while (i11 < childCount) {
                        n nVar9 = (n) map.get(motionLayout.getChildAt(i11));
                        if (!Float.isNaN(nVar9.f9239l)) {
                            nVar9.f9241n = 1.0f / (1.0f - fAbs);
                            if (z10) {
                                nVar9.f9240m = fAbs - (((fMax - nVar9.f9239l) / (fMax - fMin)) * fAbs);
                            } else {
                                nVar9.f9240m = fAbs - (((nVar9.f9239l - fMin) * fAbs) / (fMax - fMin));
                            }
                        }
                        i11++;
                    }
                    return;
                }
                x xVar = nVar7.f9235g;
                float f10 = xVar.f9291e;
                float f11 = xVar.f9292f;
                float f12 = z10 ? f11 - f10 : f11 + f10;
                fMin2 = Math.min(fMin2, f12);
                fMax2 = Math.max(fMax2, f12);
            }
            while (i11 < childCount) {
                n nVar10 = (n) map.get(motionLayout.getChildAt(i11));
                x xVar2 = nVar10.f9235g;
                float f13 = xVar2.f9291e;
                float f14 = xVar2.f9292f;
                float f15 = z10 ? f14 - f13 : f14 + f13;
                nVar10.f9241n = 1.0f / (1.0f - fAbs);
                nVar10.f9240m = fAbs - (((f15 - fMin2) * fAbs) / (fMax2 - fMin2));
                i11++;
            }
        }
    }

    public final void g(p.f fVar, androidx.constraintlayout.widget.n nVar) {
        androidx.constraintlayout.widget.i iVar;
        androidx.constraintlayout.widget.i iVar2;
        SparseArray<p.e> sparseArray = new SparseArray<>();
        androidx.constraintlayout.widget.o oVar = new androidx.constraintlayout.widget.o();
        sparseArray.clear();
        sparseArray.put(0, fVar);
        MotionLayout motionLayout = this.f9276g;
        sparseArray.put(motionLayout.getId(), fVar);
        if (nVar != null && nVar.f1210c != 0) {
            p.f fVar2 = this.f9272b;
            int optimizationLevel = motionLayout.getOptimizationLevel();
            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(motionLayout.getHeight(), 1073741824);
            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(motionLayout.getWidth(), 1073741824);
            boolean z10 = MotionLayout.f963p0;
            motionLayout.resolveSystem(fVar2, optimizationLevel, iMakeMeasureSpec, iMakeMeasureSpec2);
        }
        ArrayList arrayList = fVar.f8064u0;
        int size = arrayList.size();
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            p.e eVar = (p.e) obj;
            eVar.f8037j0 = true;
            sparseArray.put(eVar.f8034h0.getId(), eVar);
        }
        ArrayList arrayList2 = fVar.f8064u0;
        int size2 = arrayList2.size();
        int i10 = 0;
        while (i10 < size2) {
            int i11 = i10 + 1;
            p.e eVar2 = (p.e) arrayList2.get(i10);
            View view = eVar2.f8034h0;
            int id = view.getId();
            HashMap map = nVar.f1212f;
            if (map.containsKey(Integer.valueOf(id)) && (iVar2 = (androidx.constraintlayout.widget.i) map.get(Integer.valueOf(id))) != null) {
                iVar2.a(oVar);
            }
            eVar2.P(nVar.h(view.getId()).f1132e.f1141c);
            eVar2.M(nVar.h(view.getId()).f1132e.d);
            if (view instanceof ConstraintHelper) {
                ConstraintHelper constraintHelper = (ConstraintHelper) view;
                int id2 = constraintHelper.getId();
                HashMap map2 = nVar.f1212f;
                if (map2.containsKey(Integer.valueOf(id2)) && (iVar = (androidx.constraintlayout.widget.i) map2.get(Integer.valueOf(id2))) != null && (eVar2 instanceof p.j)) {
                    constraintHelper.l(iVar, (p.j) eVar2, oVar, sparseArray);
                }
                if (view instanceof Barrier) {
                    ((Barrier) view).q();
                }
            }
            oVar.resolveLayoutDirection(motionLayout.getLayoutDirection());
            boolean z11 = MotionLayout.f963p0;
            motionLayout.applyConstraintsFromLayoutParams(false, view, eVar2, oVar, sparseArray);
            if (nVar.h(view.getId()).f1131c.f1190c == 1) {
                eVar2.f8036i0 = view.getVisibility();
            } else {
                eVar2.f8036i0 = nVar.h(view.getId()).f1131c.f1189b;
            }
            i10 = i11;
        }
        ArrayList arrayList3 = fVar.f8064u0;
        int size3 = arrayList3.size();
        int i12 = 0;
        while (i12 < size3) {
            Object obj2 = arrayList3.get(i12);
            i12++;
            p.e eVar3 = (p.e) obj2;
            if (eVar3 instanceof p.m) {
                ConstraintHelper constraintHelper2 = (ConstraintHelper) eVar3.f8034h0;
                p.j jVar = (p.j) eVar3;
                constraintHelper2.p(jVar, sparseArray);
                p.m mVar = (p.m) jVar;
                for (int i13 = 0; i13 < mVar.f8098v0; i13++) {
                    p.e eVar4 = mVar.f8097u0[i13];
                    if (eVar4 != null) {
                        eVar4.G = true;
                    }
                }
            }
        }
    }
}
