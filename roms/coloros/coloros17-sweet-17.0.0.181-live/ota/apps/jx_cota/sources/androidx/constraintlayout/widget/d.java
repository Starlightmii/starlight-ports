package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import org.apache.commons.compress.archivers.cpio.CpioConstants;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConstraintLayout f1100a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1101b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1102c;
    public int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1103e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f1104f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1105g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ConstraintLayout f1106h;

    public d(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2) {
        this.f1106h = constraintLayout;
        this.f1100a = constraintLayout2;
    }

    public static boolean a(int i7, int i10, int i11) {
        if (i7 == i10) {
            return true;
        }
        int mode = View.MeasureSpec.getMode(i7);
        View.MeasureSpec.getSize(i7);
        int mode2 = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode2 == 1073741824) {
            return (mode == Integer.MIN_VALUE || mode == 0) && i11 == size;
        }
        return false;
    }

    public final void b(p.e eVar, q.b bVar) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        int iMax;
        int iMax2;
        boolean z10;
        int baseline;
        int i7;
        if (eVar == null) {
            return;
        }
        if (eVar.f8036i0 == 8 && !eVar.F) {
            bVar.f8314e = 0;
            bVar.f8315f = 0;
            bVar.f8316g = 0;
            return;
        }
        if (eVar.V == null) {
            return;
        }
        p.d dVar = bVar.f8311a;
        p.d dVar2 = bVar.f8312b;
        int i10 = bVar.f8313c;
        int i11 = bVar.d;
        int i12 = this.f1101b + this.f1102c;
        int i13 = this.d;
        View view = eVar.f8034h0;
        int iOrdinal = dVar.ordinal();
        p.c cVar = eVar.L;
        p.c cVar2 = eVar.J;
        if (iOrdinal == 0) {
            iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i10, 1073741824);
        } else if (iOrdinal == 1) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1104f, i13, -2);
        } else if (iOrdinal == 2) {
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(this.f1104f, i13, -2);
            boolean z11 = eVar.f8052r == 1;
            int i14 = bVar.j;
            if (i14 == 1 || i14 == 2) {
                boolean z12 = view.getMeasuredHeight() == eVar.l();
                if (bVar.j == 2 || !z11 || ((z11 && z12) || (view instanceof Placeholder) || eVar.B())) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(eVar.r(), 1073741824);
                }
            }
        } else if (iOrdinal != 3) {
            iMakeMeasureSpec = 0;
        } else {
            int i15 = this.f1104f;
            int i16 = cVar2 != null ? cVar2.f8014g : 0;
            if (cVar != null) {
                i16 += cVar.f8014g;
            }
            iMakeMeasureSpec = ViewGroup.getChildMeasureSpec(i15, i13 + i16, -1);
        }
        int iOrdinal2 = dVar2.ordinal();
        if (iOrdinal2 == 0) {
            iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i11, 1073741824);
        } else if (iOrdinal2 == 1) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1105g, i12, -2);
        } else if (iOrdinal2 == 2) {
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(this.f1105g, i12, -2);
            boolean z13 = eVar.f8054s == 1;
            int i17 = bVar.j;
            if (i17 == 1 || i17 == 2) {
                boolean z14 = view.getMeasuredWidth() == eVar.r();
                if (bVar.j == 2 || !z13 || ((z13 && z14) || (view instanceof Placeholder) || eVar.C())) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(eVar.l(), 1073741824);
                }
            }
        } else if (iOrdinal2 != 3) {
            iMakeMeasureSpec2 = 0;
        } else {
            int i18 = this.f1105g;
            int i19 = cVar2 != null ? eVar.K.f8014g : 0;
            if (cVar != null) {
                i19 += eVar.M.f8014g;
            }
            iMakeMeasureSpec2 = ViewGroup.getChildMeasureSpec(i18, i12 + i19, -1);
        }
        p.f fVar = (p.f) eVar.V;
        ConstraintLayout constraintLayout = this.f1106h;
        if (fVar != null && p.k.c(constraintLayout.mOptimizationLevel, CpioConstants.C_IRUSR) && view.getMeasuredWidth() == eVar.r() && view.getMeasuredWidth() < fVar.r() && view.getMeasuredHeight() == eVar.l() && view.getMeasuredHeight() < fVar.l() && view.getBaseline() == eVar.f8026c0 && !eVar.A() && a(eVar.H, iMakeMeasureSpec, eVar.r()) && a(eVar.I, iMakeMeasureSpec2, eVar.l())) {
            bVar.f8314e = eVar.r();
            bVar.f8315f = eVar.l();
            bVar.f8316g = eVar.f8026c0;
            return;
        }
        p.d dVar3 = p.d.f8019c;
        boolean z15 = dVar == dVar3;
        boolean z16 = dVar2 == dVar3;
        p.d dVar4 = p.d.d;
        p.d dVar5 = p.d.f8017a;
        boolean z17 = dVar2 == dVar4 || dVar2 == dVar5;
        boolean z18 = dVar == dVar4 || dVar == dVar5;
        boolean z19 = z15 && eVar.Y > 0.0f;
        boolean z20 = z16 && eVar.Y > 0.0f;
        if (view == null) {
            return;
        }
        c cVar3 = (c) view.getLayoutParams();
        int i20 = bVar.j;
        if (i20 != 1 && i20 != 2 && z15 && eVar.f8052r == 0 && z16 && eVar.f8054s == 0) {
            baseline = 0;
            z10 = false;
            i7 = -1;
            iMax = 0;
            iMax2 = 0;
        } else {
            if ((view instanceof VirtualLayout) && (eVar instanceof p.m)) {
                ((VirtualLayout) view).r((p.m) eVar, iMakeMeasureSpec, iMakeMeasureSpec2);
            } else {
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            }
            eVar.H = iMakeMeasureSpec;
            eVar.I = iMakeMeasureSpec2;
            eVar.f8031g = false;
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            int baseline2 = view.getBaseline();
            int i21 = eVar.f8058u;
            iMax = i21 > 0 ? Math.max(i21, measuredWidth) : measuredWidth;
            int i22 = eVar.f8059v;
            if (i22 > 0) {
                iMax = Math.min(i22, iMax);
            }
            int i23 = eVar.f8061x;
            iMax2 = i23 > 0 ? Math.max(i23, measuredHeight) : measuredHeight;
            int i24 = eVar.f8062y;
            if (i24 > 0) {
                iMax2 = Math.min(i24, iMax2);
            }
            boolean z21 = z18;
            if (!p.k.c(constraintLayout.mOptimizationLevel, 1)) {
                if (z19 && z17) {
                    iMax = (int) ((iMax2 * eVar.Y) + 0.5f);
                } else if (z20 && z21) {
                    iMax2 = (int) ((iMax / eVar.Y) + 0.5f);
                }
            }
            if (measuredWidth == iMax && measuredHeight == iMax2) {
                baseline = baseline2;
                z10 = false;
            } else {
                if (measuredWidth != iMax) {
                    iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
                }
                if (measuredHeight != iMax2) {
                    iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMax2, 1073741824);
                }
                view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
                eVar.H = iMakeMeasureSpec;
                eVar.I = iMakeMeasureSpec2;
                z10 = false;
                eVar.f8031g = false;
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                baseline = view.getBaseline();
                iMax = measuredWidth2;
                iMax2 = measuredHeight2;
            }
            i7 = -1;
        }
        boolean z22 = baseline != i7 ? true : z10;
        if (iMax != bVar.f8313c || iMax2 != bVar.d) {
            z10 = true;
        }
        bVar.f8318i = z10;
        boolean z23 = cVar3.needsBaseline ? true : z22;
        if (z23 && baseline != -1 && eVar.f8026c0 != baseline) {
            bVar.f8318i = true;
        }
        bVar.f8314e = iMax;
        bVar.f8315f = iMax2;
        bVar.f8317h = z23;
        bVar.f8316g = baseline;
    }
}
