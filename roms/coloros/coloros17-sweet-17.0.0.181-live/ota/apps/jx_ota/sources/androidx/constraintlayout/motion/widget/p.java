package androidx.constraintlayout.motion.widget;

import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f1048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1049b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public s4.a[] f1053h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public l.b f1054i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f1058m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public double[] f1059n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public double[] f1060o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String[] f1061p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int[] f1062q;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public HashMap f1067v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public HashMap f1068w;
    public HashMap x;
    public int c = -1;
    public final z d = new z();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f1050e = new z();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final o f1051f = new o();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final o f1052g = new o();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1055j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f1056k = 0.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f1057l = 1.0f;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final float[] f1063r = new float[4];

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f1064s = new ArrayList();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f1065t = new float[1];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f1066u = new ArrayList();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f1069y = -1;

    public p(View view) {
        this.f1048a = view;
        this.f1049b = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof androidx.constraintlayout.widget.e) {
            ((androidx.constraintlayout.widget.e) layoutParams).getConstraintTag();
        }
    }

    public final float a(float f3, float[] fArr) {
        float f10 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f11 = this.f1057l;
            if (f11 != 1.0d) {
                float f12 = this.f1056k;
                if (f3 < f12) {
                    f3 = 0.0f;
                }
                if (f3 > f12 && f3 < 1.0d) {
                    f3 = (f3 - f12) * f11;
                }
            }
        }
        l.e eVar = this.d.f1118a;
        float f13 = Float.NaN;
        for (z zVar : this.f1064s) {
            l.e eVar2 = zVar.f1118a;
            if (eVar2 != null) {
                float f14 = zVar.c;
                if (f14 < f3) {
                    eVar = eVar2;
                    f10 = f14;
                } else if (Float.isNaN(f13)) {
                    f13 = zVar.c;
                }
            }
        }
        if (eVar == null) {
            return f3;
        }
        float f15 = (Float.isNaN(f13) ? 1.0f : f13) - f10;
        double d = (f3 - f10) / f15;
        float fA = f10 + (((float) eVar.a(d)) * f15);
        if (fArr != null) {
            fArr[0] = (float) eVar.b(d);
        }
        return fA;
    }

    public final void b(float f3, float f10, float f11, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f1065t;
        float fA = a(f3, fArr2);
        s4.a[] aVarArr = this.f1053h;
        int i9 = 0;
        if (aVarArr == null) {
            z zVar = this.f1050e;
            float f12 = zVar.f1120e;
            z zVar2 = this.d;
            float f13 = f12 - zVar2.f1120e;
            float f14 = zVar.f1121f - zVar2.f1121f;
            float f15 = zVar.f1122g - zVar2.f1122g;
            float f16 = (zVar.f1123h - zVar2.f1123h) + f14;
            fArr[0] = ((f15 + f13) * f10) + ((1.0f - f10) * f13);
            fArr[1] = (f16 * f11) + ((1.0f - f11) * f14);
            return;
        }
        double d = fA;
        aVarArr[0].y(d, this.f1060o);
        this.f1053h[0].v(d, this.f1059n);
        float f17 = fArr2[0];
        while (true) {
            dArr = this.f1060o;
            if (i9 >= dArr.length) {
                break;
            }
            dArr[i9] = dArr[i9] * ((double) f17);
            i9++;
        }
        l.b bVar = this.f1054i;
        if (bVar == null) {
            int[] iArr = this.f1058m;
            double[] dArr2 = this.f1059n;
            this.d.getClass();
            z.d(f10, f11, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f1059n;
        if (dArr3.length > 0) {
            bVar.v(d, dArr3);
            this.f1054i.y(d, this.f1060o);
            int[] iArr2 = this.f1058m;
            double[] dArr4 = this.f1060o;
            double[] dArr5 = this.f1059n;
            this.d.getClass();
            z.d(f10, f11, fArr, iArr2, dArr4, dArr5);
        }
    }

    public final boolean c(float f3, long j2, View view, w wVar) {
        l0 l0Var;
        boolean zB;
        boolean z10;
        float f10;
        boolean z11;
        float fA = a(f3, null);
        HashMap map = this.f1068w;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((i0) it.next()).c(view, fA);
            }
        }
        HashMap map2 = this.f1067v;
        if (map2 != null) {
            l0Var = null;
            zB = false;
            for (n0 n0Var : map2.values()) {
                if (n0Var instanceof l0) {
                    l0Var = (l0) n0Var;
                } else {
                    zB |= n0Var.b(fA, j2, view, wVar);
                }
            }
        } else {
            l0Var = null;
            zB = false;
        }
        s4.a[] aVarArr = this.f1053h;
        z zVar = this.d;
        if (aVarArr != null) {
            double d = fA;
            aVarArr[0].v(d, this.f1059n);
            this.f1053h[0].y(d, this.f1060o);
            l.b bVar = this.f1054i;
            if (bVar != null) {
                double[] dArr = this.f1059n;
                if (dArr.length > 0) {
                    bVar.v(d, dArr);
                    this.f1054i.y(d, this.f1060o);
                }
            }
            int[] iArr = this.f1058m;
            double[] dArr2 = this.f1059n;
            double[] dArr3 = this.f1060o;
            float f11 = zVar.f1120e;
            float f12 = zVar.f1121f;
            float f13 = zVar.f1122g;
            float f14 = zVar.f1123h;
            if (iArr.length != 0) {
                f10 = f13;
                if (zVar.f1127r.length <= iArr[iArr.length - 1]) {
                    int i9 = iArr[iArr.length - 1] + 1;
                    zVar.f1127r = new double[i9];
                    zVar.f1128s = new double[i9];
                }
            } else {
                f10 = f13;
            }
            Arrays.fill(zVar.f1127r, Double.NaN);
            for (int i10 = 0; i10 < iArr.length; i10++) {
                double[] dArr4 = zVar.f1127r;
                int i11 = iArr[i10];
                dArr4[i11] = dArr2[i10];
                zVar.f1128s[i11] = dArr3[i10];
            }
            int i12 = 0;
            float f15 = Float.NaN;
            float f16 = 0.0f;
            float f17 = 0.0f;
            float f18 = 0.0f;
            float f19 = 0.0f;
            while (true) {
                double[] dArr5 = zVar.f1127r;
                if (i12 >= dArr5.length) {
                    break;
                }
                if (Double.isNaN(dArr5[i12])) {
                    z11 = zB;
                } else {
                    z11 = zB;
                    float f20 = (float) (Double.isNaN(zVar.f1127r[i12]) ? 0.0d : zVar.f1127r[i12] + 0.0d);
                    float f21 = (float) zVar.f1128s[i12];
                    if (i12 == 1) {
                        f11 = f20;
                        f16 = f21;
                    } else if (i12 == 2) {
                        f12 = f20;
                        f18 = f21;
                    } else if (i12 == 3) {
                        f10 = f20;
                        f17 = f21;
                    } else if (i12 == 4) {
                        f14 = f20;
                        f19 = f21;
                    } else if (i12 == 5) {
                        f15 = f20;
                    }
                }
                i12++;
                zB = z11;
            }
            boolean z12 = zB;
            if (!Float.isNaN(f15)) {
                view.setRotation((float) (Math.toDegrees(Math.atan2((f19 / 2.0f) + f18, (f17 / 2.0f) + f16)) + ((double) f15) + ((double) (Float.isNaN(Float.NaN) ? 0.0f : Float.NaN))));
            } else if (!Float.isNaN(Float.NaN)) {
                view.setRotation(Float.NaN);
            }
            float f22 = f11 + 0.5f;
            int i13 = (int) f22;
            float f23 = f12 + 0.5f;
            int i14 = (int) f23;
            int i15 = (int) (f22 + f10);
            int i16 = (int) (f23 + f14);
            int i17 = i15 - i13;
            int i18 = i16 - i14;
            if (i17 != view.getMeasuredWidth() || i18 != view.getMeasuredHeight()) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i17, 1073741824), View.MeasureSpec.makeMeasureSpec(i18, 1073741824));
            }
            view.layout(i13, i14, i15, i16);
            HashMap map3 = this.f1068w;
            if (map3 != null) {
                for (i0 i0Var : map3.values()) {
                    if (i0Var instanceof g0) {
                        double[] dArr6 = this.f1060o;
                        view.setRotation(((g0) i0Var).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                    }
                }
            }
            if (l0Var != null) {
                double[] dArr7 = this.f1060o;
                view.setRotation(l0Var.a(fA, j2, view, wVar) + ((float) Math.toDegrees(Math.atan2(dArr7[1], dArr7[0]))));
                z10 = z12 | l0Var.d;
            } else {
                z10 = z12;
            }
            int i19 = 1;
            while (true) {
                s4.a[] aVarArr2 = this.f1053h;
                if (i19 >= aVarArr2.length) {
                    break;
                }
                s4.a aVar = aVarArr2[i19];
                float[] fArr = this.f1063r;
                aVar.w(d, fArr);
                ((androidx.constraintlayout.widget.b) zVar.f1126p.get(this.f1061p[i19 - 1])).g(view, fArr);
                i19++;
            }
            o oVar = this.f1051f;
            if (oVar.f1033b == 0) {
                if (fA <= 0.0f) {
                    view.setVisibility(oVar.c);
                } else {
                    o oVar2 = this.f1052g;
                    if (fA >= 1.0f) {
                        view.setVisibility(oVar2.c);
                    } else if (oVar2.c != oVar.c) {
                        view.setVisibility(0);
                    }
                }
            }
        } else {
            boolean z13 = zB;
            float f24 = zVar.f1120e;
            z zVar2 = this.f1050e;
            float fA2 = androidx.view.e.a(zVar2.f1120e, f24, fA, f24);
            float f25 = zVar.f1121f;
            float fA3 = androidx.view.e.a(zVar2.f1121f, f25, fA, f25);
            float f26 = zVar.f1122g;
            float f27 = zVar2.f1122g;
            float fA4 = androidx.view.e.a(f27, f26, fA, f26);
            float f28 = zVar.f1123h;
            float f29 = zVar2.f1123h;
            float f30 = fA2 + 0.5f;
            int i20 = (int) f30;
            float f31 = fA3 + 0.5f;
            int i21 = (int) f31;
            int i22 = (int) (f30 + fA4);
            int iA = (int) (f31 + androidx.view.e.a(f29, f28, fA, f28));
            int i23 = i22 - i20;
            int i24 = iA - i21;
            if (f27 != f26 || f29 != f28) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i23, 1073741824), View.MeasureSpec.makeMeasureSpec(i24, 1073741824));
            }
            view.layout(i20, i21, i22, iA);
            z10 = z13;
        }
        HashMap map4 = this.x;
        if (map4 != null) {
            for (j jVar : map4.values()) {
                if (jVar instanceof h) {
                    double[] dArr8 = this.f1060o;
                    view.setRotation(((h) jVar).a(fA) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    jVar.c(view, fA);
                }
            }
        }
        return z10;
    }

    public final void d(z zVar) {
        float x = (int) this.f1048a.getX();
        float y6 = (int) this.f1048a.getY();
        float width = this.f1048a.getWidth();
        float height = this.f1048a.getHeight();
        zVar.f1120e = x;
        zVar.f1121f = y6;
        zVar.f1122g = width;
        zVar.f1123h = height;
    }

    /* JADX WARN: Code duplicated, block: B:278:0x052a  */
    /* JADX WARN: Code duplicated, block: B:432:0x09df A[PHI: r4 r5 r6 r7
      0x09df: PHI (r4v23 java.lang.String) = (r4v21 java.lang.String), (r4v24 java.lang.String) binds: [B:431:0x09dd, B:427:0x09ba] A[DONT_GENERATE, DONT_INLINE]
      0x09df: PHI (r5v52 java.lang.String) = (r5v50 java.lang.String), (r5v53 java.lang.String) binds: [B:431:0x09dd, B:427:0x09ba] A[DONT_GENERATE, DONT_INLINE]
      0x09df: PHI (r6v51 java.lang.Object) = (r6v49 java.lang.Object), (r6v52 java.lang.Object) binds: [B:431:0x09dd, B:427:0x09ba] A[DONT_GENERATE, DONT_INLINE]
      0x09df: PHI (r7v17 java.lang.String) = (r7v15 java.lang.String), (r7v18 java.lang.String) binds: [B:431:0x09dd, B:427:0x09ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:449:0x0a89 A[PHI: r4 r5 r6 r7 r8 r9 r10
      0x0a89: PHI (r4v17 java.lang.String) = (r4v16 java.lang.String), (r4v18 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r5v46 java.lang.String) = (r5v45 java.lang.String), (r5v47 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r6v45 java.lang.Object) = (r6v44 java.lang.Object), (r6v46 java.lang.Object) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r7v11 java.lang.String) = (r7v10 java.lang.String), (r7v12 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r8v31 java.lang.String) = (r8v30 java.lang.String), (r8v32 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r9v23 java.lang.String) = (r9v22 java.lang.String), (r9v24 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]
      0x0a89: PHI (r10v32 java.lang.String) = (r10v31 java.lang.String), (r10v33 java.lang.String) binds: [B:448:0x0a87, B:444:0x0a65] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:487:0x0bc0  */
    /* JADX WARN: Code duplicated, block: B:593:0x0ba7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x01a2 A[PHI: r12
      0x01a2: PHI (r12v69 java.lang.Object) = 
      (r12v43 java.lang.Object)
      (r12v44 java.lang.Object)
      (r12v45 java.lang.Object)
      (r12v46 java.lang.Object)
      (r12v47 java.lang.Object)
      (r12v48 java.lang.Object)
      (r12v49 java.lang.Object)
      (r12v50 java.lang.Object)
      (r12v51 java.lang.Object)
      (r12v52 java.lang.Object)
      (r12v53 java.lang.Object)
      (r12v54 java.lang.Object)
      (r12v55 java.lang.Object)
      (r12v57 java.lang.Object)
      (r12v60 java.lang.Object)
      (r12v66 java.lang.Object)
      (r12v70 java.lang.Object)
     binds: [B:143:0x026a, B:139:0x025f, B:135:0x0254, B:131:0x0249, B:127:0x023e, B:123:0x0231, B:119:0x0226, B:115:0x021b, B:111:0x020d, B:107:0x01fd, B:103:0x01ed, B:99:0x01dd, B:95:0x01cf, B:613:?, B:612:?, B:611:?, B:79:0x01a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to find 'out' block for switch in B:260:0x04ba. Please report as an issue. */
    public final void e(long j2) {
        HashSet hashSet;
        String str;
        HashMap map;
        Object obj;
        String str2;
        String str3;
        ArrayList arrayList;
        String str4;
        int i9;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        Object obj2;
        String str11;
        String str12;
        e eVar;
        j eVar2;
        j eVar3;
        int i10;
        int i11;
        HashSet hashSet2;
        Iterator it;
        ArrayList arrayList2;
        String str13;
        byte b4;
        byte b6;
        n0 j0Var;
        k0 k0Var;
        n0 n0Var;
        HashSet hashSet3;
        String str14;
        Object obj3;
        byte b10;
        byte b11;
        i0 e0Var;
        i0 e0Var2;
        f0 f0Var;
        String str15 = "translationY";
        String str16 = "translationX";
        String str17 = "scaleY";
        String str18 = "scaleX";
        String str19 = "rotationY";
        String str20 = "rotationX";
        String str21 = "progress";
        String str22 = "transitionPathRotate";
        String str23 = "rotation";
        String str24 = "alpha";
        new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet<String> hashSet6 = new HashSet();
        HashMap map2 = new HashMap();
        int i12 = this.f1069y;
        z zVar = this.d;
        HashMap map3 = map2;
        if (i12 != -1) {
            zVar.f1125j = i12;
        }
        o oVar = this.f1051f;
        float f3 = oVar.f1032a;
        z zVar2 = zVar;
        o oVar2 = this.f1052g;
        if (o.b(f3, oVar2.f1032a)) {
            hashSet5.add("alpha");
        }
        if (o.b(oVar.d, oVar2.d)) {
            hashSet5.add("elevation");
        }
        int i13 = oVar.c;
        int i14 = oVar2.c;
        Object obj4 = "elevation";
        if (i13 != i14 && oVar.f1033b == 0 && (i13 == 0 || i14 == 0)) {
            hashSet5.add("alpha");
        }
        if (o.b(oVar.f1034e, oVar2.f1034e)) {
            hashSet5.add("rotation");
        }
        if (!Float.isNaN(oVar.f1044u) || !Float.isNaN(oVar2.f1044u)) {
            hashSet5.add("transitionPathRotate");
        }
        if (!Float.isNaN(oVar.f1045v) || !Float.isNaN(oVar2.f1045v)) {
            hashSet5.add("progress");
        }
        if (o.b(oVar.f1035f, oVar2.f1035f)) {
            hashSet5.add("rotationX");
        }
        if (o.b(oVar.f1036g, oVar2.f1036g)) {
            hashSet5.add("rotationY");
        }
        if (o.b(oVar.f1039j, oVar2.f1039j)) {
            hashSet5.add("transformPivotX");
        }
        if (o.b(oVar.f1040p, oVar2.f1040p)) {
            hashSet5.add("transformPivotY");
        }
        if (o.b(oVar.f1037h, oVar2.f1037h)) {
            hashSet5.add("scaleX");
        }
        if (o.b(oVar.f1038i, oVar2.f1038i)) {
            hashSet5.add("scaleY");
        }
        if (o.b(oVar.f1041r, oVar2.f1041r)) {
            hashSet5.add("translationX");
        }
        if (o.b(oVar.f1042s, oVar2.f1042s)) {
            hashSet5.add("translationY");
        }
        if (o.b(oVar.f1043t, oVar2.f1043t)) {
            hashSet5.add("translationZ");
        }
        ArrayList arrayList3 = this.f1066u;
        if (arrayList3 != null) {
            Iterator it2 = arrayList3.iterator();
            if (it2.hasNext()) {
                throw androidx.view.e.e(it2);
            }
        }
        String str25 = "CUSTOM,";
        if (hashSet5.isEmpty()) {
            hashSet = hashSet5;
            str = "CUSTOM,";
            map = map3;
            obj = obj4;
            str2 = "rotationX";
        } else {
            this.f1068w = new HashMap();
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                Iterator it4 = it3;
                String str26 = (String) it3.next();
                if (!str26.startsWith(str25)) {
                    hashSet3 = hashSet5;
                    str14 = str25;
                    switch (str26.hashCode()) {
                        case -1249320806:
                            obj3 = obj4;
                            if (str26.equals(str20)) {
                                b10 = 0;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1249320805:
                            obj3 = obj4;
                            if (str26.equals("rotationY")) {
                                b10 = 1;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1225497657:
                            obj3 = obj4;
                            if (str26.equals("translationX")) {
                                b10 = 2;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1225497656:
                            obj3 = obj4;
                            if (str26.equals("translationY")) {
                                b10 = 3;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1225497655:
                            obj3 = obj4;
                            if (str26.equals("translationZ")) {
                                b10 = 4;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -1001078227:
                            obj3 = obj4;
                            if (str26.equals("progress")) {
                                b10 = 5;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -908189618:
                            obj3 = obj4;
                            if (str26.equals("scaleX")) {
                                b10 = 6;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -908189617:
                            obj3 = obj4;
                            if (str26.equals("scaleY")) {
                                b10 = 7;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -797520672:
                            obj3 = obj4;
                            if (str26.equals("waveVariesBy")) {
                                b10 = 8;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -760884510:
                            obj3 = obj4;
                            if (str26.equals("transformPivotX")) {
                                b10 = 9;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -760884509:
                            obj3 = obj4;
                            if (str26.equals("transformPivotY")) {
                                b10 = 10;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -40300674:
                            obj3 = obj4;
                            if (str26.equals("rotation")) {
                                b10 = 11;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case -4379043:
                            obj3 = obj4;
                            if (str26.equals(obj3)) {
                                b10 = 12;
                            } else {
                                b10 = -1;
                            }
                            break;
                        case 37232917:
                            if (str26.equals("transitionPathRotate")) {
                                b11 = 13;
                                b10 = b11;
                                obj3 = obj4;
                            } else {
                                obj3 = obj4;
                                b10 = -1;
                            }
                            break;
                        case 92909918:
                            if (str26.equals("alpha")) {
                                b11 = 14;
                                b10 = b11;
                                obj3 = obj4;
                            } else {
                                obj3 = obj4;
                                b10 = -1;
                            }
                            break;
                        case 156108012:
                            if (str26.equals("waveOffset")) {
                                b11 = 15;
                                b10 = b11;
                                obj3 = obj4;
                            } else {
                                obj3 = obj4;
                                b10 = -1;
                            }
                            break;
                        default:
                            obj3 = obj4;
                            b10 = -1;
                            break;
                    }
                    switch (b10) {
                        case 0:
                            e0Var = new e0(5);
                            e0Var2 = e0Var;
                            break;
                        case 1:
                            e0Var = new e0(6);
                            e0Var2 = e0Var;
                            break;
                        case 2:
                            e0Var = new e0(9);
                            e0Var2 = e0Var;
                            break;
                        case 3:
                            e0Var = new e0(10);
                            e0Var2 = e0Var;
                            break;
                        case 4:
                            e0Var = new e0(11);
                            e0Var2 = e0Var;
                            break;
                        case 5:
                            h0 h0Var = new h0();
                            h0Var.f1014f = false;
                            e0Var = h0Var;
                            e0Var2 = e0Var;
                            break;
                        case 6:
                            e0Var = new e0(7);
                            e0Var2 = e0Var;
                            break;
                        case 7:
                            e0Var = new e0(8);
                            e0Var2 = e0Var;
                            break;
                        case 8:
                            e0Var = new e0(0);
                            e0Var2 = e0Var;
                            break;
                        case 9:
                            e0Var = new e0(2);
                            e0Var2 = e0Var;
                            break;
                        case 10:
                            e0Var = new e0(3);
                            e0Var2 = e0Var;
                            break;
                        case 11:
                            e0Var = new e0(4);
                            e0Var2 = e0Var;
                            break;
                        case 12:
                            e0Var = new e0(1);
                            e0Var2 = e0Var;
                            break;
                        case 13:
                            e0Var = new g0();
                            e0Var2 = e0Var;
                            break;
                        case 14:
                            str20 = str20;
                            e0Var2 = new e0(0);
                            break;
                        case 15:
                            str20 = str20;
                            e0Var2 = new e0(0);
                            break;
                        default:
                            str20 = str20;
                            e0Var2 = null;
                            break;
                    }
                } else {
                    hashSet3 = hashSet5;
                    SparseArray sparseArray = new SparseArray();
                    String str27 = str26.split(",")[1];
                    Iterator it5 = arrayList3.iterator();
                    if (it5.hasNext()) {
                        throw androidx.view.e.e(it5);
                    }
                    str14 = str25;
                    f0Var = new f0();
                    String str28 = str26.split(",")[1];
                    f0Var.f1006f = sparseArray;
                    obj3 = obj4;
                    str20 = str20;
                }
                if (e0Var2 == null) {
                    e0Var2 = f0Var;
                } else {
                    e0Var2 = f0Var;
                    e0Var2.f1017e = str26;
                    this.f1068w.put(str26, e0Var2);
                }
                str20 = str20;
                it3 = it4;
                str25 = str14;
                obj4 = obj3;
                hashSet5 = hashSet3;
            }
            hashSet = hashSet5;
            str = str25;
            obj = obj4;
            str2 = str20;
            if (arrayList3 != null) {
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    if (it6.next() != null) {
                        throw new ClassCastException();
                    }
                }
            }
            oVar.a(this.f1068w, 0);
            oVar2.a(this.f1068w, 100);
            Iterator it7 = this.f1068w.keySet().iterator();
            while (it7.hasNext()) {
                String str29 = (String) it7.next();
                HashMap map4 = map3;
                ((i0) this.f1068w.get(str29)).d(map4.containsKey(str29) ? ((Integer) map4.get(str29)).intValue() : 0);
                it7 = it7;
                map3 = map4;
            }
            map = map3;
        }
        if (hashSet4.isEmpty()) {
            str3 = "rotationY";
            arrayList = arrayList3;
        } else {
            if (this.f1067v == null) {
                this.f1067v = new HashMap();
            }
            Iterator it8 = hashSet4.iterator();
            while (it8.hasNext()) {
                String str30 = (String) it8.next();
                if (!this.f1067v.containsKey(str30)) {
                    String str31 = str;
                    if (str30.startsWith(str31)) {
                        it = it8;
                        SparseArray sparseArray2 = new SparseArray();
                        String str32 = str30.split(",")[1];
                        Iterator it9 = arrayList3.iterator();
                        if (it9.hasNext()) {
                            throw androidx.view.e.e(it9);
                        }
                        str = str31;
                        k0 k0Var2 = new k0();
                        arrayList2 = arrayList3;
                        k0Var2.f1024h = new SparseArray();
                        String str33 = str30.split(",")[1];
                        k0Var2.f1023g = sparseArray2;
                        k0Var = k0Var2;
                    } else {
                        it = it8;
                        arrayList2 = arrayList3;
                        str = str31;
                        switch (str30.hashCode()) {
                            case -1249320806:
                                str13 = str2;
                                b4 = str30.equals(str13) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                if (str30.equals(str19)) {
                                    str13 = str2;
                                    b4 = 1;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -1225497657:
                                if (str30.equals("translationX")) {
                                    str13 = str2;
                                    b4 = 2;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -1225497656:
                                if (str30.equals("translationY")) {
                                    str13 = str2;
                                    b4 = 3;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -1225497655:
                                if (str30.equals("translationZ")) {
                                    str13 = str2;
                                    b4 = 4;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -1001078227:
                                if (str30.equals("progress")) {
                                    str13 = str2;
                                    b4 = 5;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -908189618:
                                if (str30.equals("scaleX")) {
                                    str13 = str2;
                                    b4 = 6;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -908189617:
                                if (str30.equals("scaleY")) {
                                    str13 = str2;
                                    b4 = 7;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -40300674:
                                if (str30.equals("rotation")) {
                                    str13 = str2;
                                    b4 = 8;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case -4379043:
                                if (str30.equals(obj)) {
                                    str13 = str2;
                                    b4 = 9;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case 37232917:
                                if (str30.equals("transitionPathRotate")) {
                                    b6 = 10;
                                    b4 = b6;
                                    str13 = str2;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            case 92909918:
                                if (str30.equals("alpha")) {
                                    b6 = 11;
                                    b4 = b6;
                                    str13 = str2;
                                } else {
                                    str13 = str2;
                                }
                                break;
                            default:
                                str13 = str2;
                                break;
                        }
                        switch (b4) {
                            case 0:
                                j0Var = new j0(3);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 1:
                                j0Var = new j0(4);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 2:
                                j0Var = new j0(7);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 3:
                                j0Var = new j0(8);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 4:
                                j0Var = new j0(9);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 5:
                                m0 m0Var = new m0();
                                m0Var.f1027g = false;
                                j0Var = m0Var;
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 6:
                                j0Var = new j0(5);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 7:
                                j0Var = new j0(6);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 8:
                                j0Var = new j0(2);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 9:
                                j0Var = new j0(1);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 10:
                                j0Var = new l0();
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            case 11:
                                j0Var = new j0(0);
                                str19 = str19;
                                str2 = str13;
                                j0Var.f1030e = j2;
                                n0Var = j0Var;
                                break;
                            default:
                                str2 = str13;
                                k0Var = null;
                                break;
                        }
                        if (n0Var != null) {
                            n0Var.f1029b = str30;
                            this.f1067v.put(str30, n0Var);
                        }
                        str19 = str19;
                        it8 = it;
                        arrayList3 = arrayList2;
                    }
                    n0Var = k0Var;
                    if (n0Var != null) {
                        n0Var.f1029b = str30;
                        this.f1067v.put(str30, n0Var);
                    }
                    str19 = str19;
                    it8 = it;
                    arrayList3 = arrayList2;
                }
            }
            str3 = str19;
            arrayList = arrayList3;
            if (arrayList != null) {
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    if (it10.next() != null) {
                        throw new ClassCastException();
                    }
                }
            }
            for (String str34 : this.f1067v.keySet()) {
                HashMap map5 = map;
                ((n0) this.f1067v.get(str34)).c(map5.containsKey(str34) ? ((Integer) map5.get(str34)).intValue() : 0);
                map = map5;
            }
        }
        ArrayList arrayList4 = this.f1064s;
        int size = arrayList4.size();
        int i15 = size + 2;
        z[] zVarArr = new z[i15];
        zVarArr[0] = zVar2;
        z zVar3 = this.f1050e;
        zVarArr[size + 1] = zVar3;
        if (arrayList4.size() > 0) {
            str4 = str3;
            if (this.c == -1) {
                this.c = 0;
            }
        } else {
            str4 = str3;
        }
        Iterator it11 = arrayList4.iterator();
        int i16 = 1;
        while (it11.hasNext()) {
            zVarArr[i16] = (z) it11.next();
            i16++;
        }
        HashSet hashSet7 = new HashSet();
        Iterator it12 = zVar3.f1126p.keySet().iterator();
        while (it12.hasNext()) {
            String str35 = (String) it12.next();
            Iterator it13 = it12;
            z zVar4 = zVar2;
            if (zVar4.f1126p.containsKey(str35)) {
                zVar2 = zVar4;
                hashSet2 = hashSet;
                if (!hashSet2.contains(str + str35)) {
                    hashSet7.add(str35);
                }
            } else {
                zVar2 = zVar4;
                hashSet2 = hashSet;
            }
            it12 = it13;
            hashSet = hashSet2;
        }
        String[] strArr = (String[]) hashSet7.toArray(new String[0]);
        this.f1061p = strArr;
        this.f1062q = new int[strArr.length];
        int i17 = 0;
        while (true) {
            String[] strArr2 = this.f1061p;
            if (i17 < strArr2.length) {
                String str36 = strArr2[i17];
                this.f1062q[i17] = 0;
                for (int i18 = 0; i18 < i15; i18++) {
                    if (zVarArr[i18].f1126p.containsKey(str36)) {
                        int[] iArr = this.f1062q;
                        iArr[i17] = ((androidx.constraintlayout.widget.b) zVarArr[i18].f1126p.get(str36)).d() + iArr[i17];
                        i17++;
                    }
                }
                i17++;
            } else {
                boolean z10 = zVarArr[0].f1125j != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i19 = 1;
                while (i19 < i15) {
                    String str37 = str16;
                    z zVar5 = zVarArr[i19];
                    String str38 = str15;
                    z zVar6 = zVarArr[i19 - 1];
                    zVar5.getClass();
                    zArr[0] = zArr[0] | z.b(zVar5.d, zVar6.d);
                    zArr[1] = z.b(zVar5.f1120e, zVar6.f1120e) | z10 | zArr[1];
                    zArr[2] = z.b(zVar5.f1121f, zVar6.f1121f) | z10 | zArr[2];
                    zArr[3] = z.b(zVar5.f1122g, zVar6.f1122g) | zArr[3];
                    zArr[4] = z.b(zVar5.f1123h, zVar6.f1123h) | zArr[4];
                    i19++;
                    str16 = str37;
                    str17 = str17;
                    str15 = str38;
                    str21 = str21;
                    str18 = str18;
                }
                String str39 = str15;
                String str40 = str16;
                String str41 = str17;
                String str42 = str18;
                String str43 = str21;
                int i20 = 0;
                for (int i21 = 1; i21 < length; i21++) {
                    if (zArr[i21]) {
                        i20++;
                    }
                }
                this.f1058m = new int[i20];
                this.f1059n = new double[i20];
                this.f1060o = new double[i20];
                int i22 = 0;
                int i23 = 1;
                while (i23 < length) {
                    if (zArr[i23]) {
                        i11 = 1;
                        this.f1058m[i22] = i23;
                        i22++;
                    } else {
                        i11 = 1;
                    }
                    i23 += i11;
                }
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i15, this.f1058m.length);
                double[] dArr2 = new double[i15];
                int i24 = 0;
                while (i24 < i15) {
                    z zVar7 = zVarArr[i24];
                    double[] dArr3 = dArr[i24];
                    int[] iArr2 = this.f1058m;
                    String str44 = str23;
                    Object obj5 = obj;
                    String str45 = str22;
                    String str46 = str24;
                    int i25 = 6;
                    float[] fArr = {zVar7.d, zVar7.f1120e, zVar7.f1121f, zVar7.f1122g, zVar7.f1123h, zVar7.f1124i};
                    int i26 = 0;
                    int i27 = 0;
                    while (i26 < iArr2.length) {
                        int i28 = iArr2[i26];
                        if (i28 < i25) {
                            dArr3[i27] = fArr[i28];
                            i27++;
                        }
                        i26++;
                        i25 = 6;
                    }
                    dArr2[i24] = zVarArr[i24].c;
                    i24++;
                    str23 = str44;
                    obj = obj5;
                    str22 = str45;
                    str24 = str46;
                }
                String str47 = str22;
                String str48 = str23;
                String str49 = str24;
                Object obj6 = obj;
                int i29 = 0;
                while (true) {
                    int[] iArr3 = this.f1058m;
                    if (i29 < iArr3.length) {
                        if (iArr3[i29] < 6) {
                            String strP = androidx.view.e.p(new StringBuilder(), z.f1117t[this.f1058m[i29]], " [");
                            for (int i30 = 0; i30 < i15; i30++) {
                                StringBuilder sbS = androidx.view.e.s(strP);
                                sbS.append(dArr[i30][i29]);
                                strP = sbS.toString();
                            }
                        }
                        i29++;
                    } else {
                        this.f1053h = new s4.a[this.f1061p.length + 1];
                        int i31 = 0;
                        while (true) {
                            String[] strArr3 = this.f1061p;
                            if (i31 >= strArr3.length) {
                                int i32 = i15;
                                this.f1053h[0] = s4.a.n(this.c, dArr2, dArr);
                                byte b12 = -1;
                                if (zVarArr[0].f1125j != -1) {
                                    int[] iArr4 = new int[i32];
                                    double[] dArr4 = new double[i32];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i32, 2);
                                    for (int i33 = 0; i33 < i32; i33++) {
                                        z zVar8 = zVarArr[i33];
                                        iArr4[i33] = zVar8.f1125j;
                                        dArr4[i33] = zVar8.c;
                                        double[] dArr6 = dArr5[i33];
                                        dArr6[0] = zVar8.f1120e;
                                        dArr6[1] = zVar8.f1121f;
                                    }
                                    this.f1054i = new l.b(iArr4, dArr4, dArr5);
                                }
                                this.x = new HashMap();
                                if (arrayList != null) {
                                    for (String str50 : hashSet6) {
                                        if (str50.startsWith("CUSTOM")) {
                                            f fVar = new f();
                                            fVar.d = new float[1];
                                            eVar2 = fVar;
                                            str4 = str4;
                                            str40 = str40;
                                            str5 = str41;
                                            str6 = str2;
                                            str7 = str39;
                                            str8 = str43;
                                            str9 = str42;
                                            str10 = str48;
                                            obj2 = obj6;
                                            str11 = str47;
                                            str12 = str49;
                                        } else {
                                            switch (str50.hashCode()) {
                                                case -1249320806:
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    b12 = str50.equals(str6) ? (byte) 0 : b12;
                                                    break;
                                                case -1249320805:
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str4)) {
                                                        str6 = str2;
                                                        b12 = 1;
                                                    } else {
                                                        str6 = str2;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str40)) {
                                                        str4 = str4;
                                                        str6 = str2;
                                                        b12 = 2;
                                                    } else {
                                                        str4 = str4;
                                                        str6 = str2;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str5 = str41;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str7)) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        b12 = 3;
                                                    } else {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str5 = str41;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals("translationZ")) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        b12 = 4;
                                                    } else {
                                                        b12 = b12;
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str5 = str41;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str8)) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        b12 = 5;
                                                    } else {
                                                        b12 = b12;
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str5 = str41;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str9)) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        b12 = 6;
                                                    } else {
                                                        b12 = b12;
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                    }
                                                    break;
                                                case -908189617:
                                                    str5 = str41;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str5)) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                        b12 = 7;
                                                    } else {
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                    }
                                                    break;
                                                case -797520672:
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals("waveVariesBy")) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str5 = str41;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                        b12 = 8;
                                                    } else {
                                                        str5 = str41;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                    }
                                                    break;
                                                case -40300674:
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    if (str50.equals(str10)) {
                                                        str4 = str4;
                                                        str40 = str40;
                                                        str5 = str41;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                        b12 = 9;
                                                    } else {
                                                        str5 = str41;
                                                        str6 = str2;
                                                        str7 = str39;
                                                        str8 = str43;
                                                        str9 = str42;
                                                    }
                                                    break;
                                                case -4379043:
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    b12 = !str50.equals(obj2) ? b12 : (byte) 10;
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    break;
                                                case 37232917:
                                                    str11 = str47;
                                                    str12 = str49;
                                                    b12 = !str50.equals(str11) ? b12 : (byte) 11;
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    break;
                                                case 92909918:
                                                    str12 = str49;
                                                    b12 = !str50.equals(str12) ? b12 : (byte) 12;
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    break;
                                                case 156108012:
                                                    if (str50.equals("waveOffset")) {
                                                        b12 = 13;
                                                    }
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                default:
                                                    b12 = b12;
                                                    str4 = str4;
                                                    str40 = str40;
                                                    str5 = str41;
                                                    str6 = str2;
                                                    str7 = str39;
                                                    str8 = str43;
                                                    str9 = str42;
                                                    str10 = str48;
                                                    obj2 = obj6;
                                                    str11 = str47;
                                                    str12 = str49;
                                                    break;
                                            }
                                            switch (b12) {
                                                case 0:
                                                    eVar3 = new e(3);
                                                    break;
                                                case 1:
                                                    eVar2 = new e(4);
                                                    break;
                                                case 2:
                                                    eVar2 = new e(7);
                                                    break;
                                                case 3:
                                                    eVar2 = new e(8);
                                                    break;
                                                case 4:
                                                    eVar2 = new e(9);
                                                    break;
                                                case 5:
                                                    i iVar = new i();
                                                    iVar.d = false;
                                                    eVar2 = iVar;
                                                    break;
                                                case 6:
                                                    eVar2 = new e(5);
                                                    break;
                                                case 7:
                                                    eVar2 = new e(6);
                                                    break;
                                                case 8:
                                                    eVar2 = new e(0);
                                                    break;
                                                case 9:
                                                    eVar2 = new e(2);
                                                    break;
                                                case 10:
                                                    eVar2 = new e(1);
                                                    break;
                                                case 11:
                                                    eVar2 = new h();
                                                    break;
                                                case 12:
                                                    eVar = new e(0);
                                                    eVar2 = eVar;
                                                    break;
                                                case 13:
                                                    eVar = new e(0);
                                                    eVar2 = eVar;
                                                    break;
                                                default:
                                                    eVar2 = null;
                                                    break;
                                            }
                                            if (eVar3 == null) {
                                                eVar3.f1019b = str50;
                                                this.x.put(str50, eVar3);
                                            }
                                            str49 = str12;
                                            str47 = str11;
                                            obj6 = obj2;
                                            str48 = str10;
                                            str41 = str5;
                                            str42 = str9;
                                            str43 = str8;
                                            str39 = str7;
                                            str40 = str40;
                                            str4 = str4;
                                            str2 = str6;
                                            b12 = -1;
                                        }
                                        eVar3 = eVar2;
                                        if (eVar3 == null) {
                                            eVar3.f1019b = str50;
                                            this.x.put(str50, eVar3);
                                        }
                                        str49 = str12;
                                        str47 = str11;
                                        obj6 = obj2;
                                        str48 = str10;
                                        str41 = str5;
                                        str42 = str9;
                                        str43 = str8;
                                        str39 = str7;
                                        str40 = str40;
                                        str4 = str4;
                                        str2 = str6;
                                        b12 = -1;
                                    }
                                    Iterator it14 = arrayList.iterator();
                                    while (it14.hasNext()) {
                                        if (it14.next() != null) {
                                            throw new ClassCastException();
                                        }
                                    }
                                    for (j jVar : this.x.values()) {
                                        ArrayList arrayList5 = jVar.c;
                                        int size2 = arrayList5.size();
                                        if (size2 != 0) {
                                            Collections.sort(arrayList5, new d(0));
                                            double[] dArr7 = new double[size2];
                                            Class cls = Double.TYPE;
                                            double[][] dArr8 = (double[][]) Array.newInstance((Class<?>) cls, size2, 2);
                                            g gVar = new g();
                                            ta.d dVar = new ta.d(5);
                                            dVar.f13188b = new float[0];
                                            dVar.c = new double[0];
                                            gVar.f1008a = dVar;
                                            new HashMap();
                                            gVar.f1009b = new float[size2];
                                            gVar.f1010e = new double[size2];
                                            gVar.c = new float[size2];
                                            gVar.d = new float[size2];
                                            float[] fArr2 = new float[size2];
                                            jVar.f1018a = gVar;
                                            Iterator it15 = arrayList5.iterator();
                                            if (it15.hasNext()) {
                                                throw androidx.view.e.e(it15);
                                            }
                                            g gVar2 = jVar.f1018a;
                                            double[] dArr9 = (double[]) gVar2.f1010e;
                                            double[][] dArr10 = (double[][]) Array.newInstance((Class<?>) cls, dArr9.length, 2);
                                            float[] fArr3 = (float[]) gVar2.f1009b;
                                            gVar2.f1011f = new double[fArr3.length + 1];
                                            gVar2.f1012g = new double[fArr3.length + 1];
                                            double d = dArr9[0];
                                            float[] fArr4 = (float[]) gVar2.c;
                                            ta.d dVar2 = (ta.d) gVar2.f1008a;
                                            if (d > 0.0d) {
                                                dVar2.b(0.0d, fArr4[0]);
                                            }
                                            int length2 = dArr9.length - 1;
                                            if (dArr9[length2] < 1.0d) {
                                                dVar2.b(1.0d, fArr4[length2]);
                                            }
                                            for (int i34 = 0; i34 < dArr10.length; i34++) {
                                                dArr10[i34][0] = ((float[]) gVar2.d)[i34];
                                                for (int i35 = 0; i35 < fArr3.length; i35++) {
                                                    dArr10[i35][1] = fArr3[i35];
                                                }
                                                dVar2.b(dArr9[i34], fArr4[i34]);
                                            }
                                            int i36 = 0;
                                            double d10 = 0.0d;
                                            while (true) {
                                                float[] fArr5 = (float[]) dVar2.f13188b;
                                                if (i36 < fArr5.length) {
                                                    d10 += (double) fArr5[i36];
                                                    i36++;
                                                } else {
                                                    int i37 = 1;
                                                    double d11 = 0.0d;
                                                    while (true) {
                                                        float[] fArr6 = (float[]) dVar2.f13188b;
                                                        if (i37 < fArr6.length) {
                                                            int i38 = i37 - 1;
                                                            float f10 = (fArr6[i38] + fArr6[i37]) / 2.0f;
                                                            double[] dArr11 = (double[]) dVar2.c;
                                                            d11 = ((dArr11[i37] - dArr11[i38]) * ((double) f10)) + d11;
                                                            i37++;
                                                        } else {
                                                            int i39 = 0;
                                                            while (true) {
                                                                float[] fArr7 = (float[]) dVar2.f13188b;
                                                                if (i39 < fArr7.length) {
                                                                    fArr7[i39] = (float) (((double) fArr7[i39]) * (d10 / d11));
                                                                    i39++;
                                                                } else {
                                                                    int i40 = 1;
                                                                    ((double[]) dVar2.d)[0] = 0.0d;
                                                                    int i41 = 1;
                                                                    while (true) {
                                                                        float[] fArr8 = (float[]) dVar2.f13188b;
                                                                        if (i41 < fArr8.length) {
                                                                            int i42 = i41 - 1;
                                                                            float f11 = (fArr8[i42] + fArr8[i41]) / 2.0f;
                                                                            double[] dArr12 = (double[]) dVar2.c;
                                                                            double d12 = dArr12[i41] - dArr12[i42];
                                                                            double[] dArr13 = (double[]) dVar2.d;
                                                                            dArr13[i41] = (d12 * ((double) f11)) + dArr13[i42];
                                                                            i41++;
                                                                            i40 = 1;
                                                                        } else {
                                                                            if (dArr9.length > i40) {
                                                                                i9 = 0;
                                                                                gVar2.f1013h = s4.a.n(0, dArr9, dArr10);
                                                                            } else {
                                                                                i9 = 0;
                                                                                gVar2.f1013h = null;
                                                                            }
                                                                            s4.a.n(i9, dArr7, dArr8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            String str51 = strArr3[i31];
                            int i43 = 0;
                            int i44 = 0;
                            double[] dArr14 = null;
                            double[][] dArr15 = null;
                            while (i43 < i15) {
                                if (zVarArr[i43].f1126p.containsKey(str51)) {
                                    if (dArr15 == null) {
                                        dArr14 = new double[i15];
                                        dArr15 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i15, ((androidx.constraintlayout.widget.b) zVarArr[i43].f1126p.get(str51)).d());
                                    }
                                    z zVar9 = zVarArr[i43];
                                    dArr14[i44] = zVar9.c;
                                    double[] dArr16 = dArr15[i44];
                                    androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) zVar9.f1126p.get(str51);
                                    if (bVar.d() == 1) {
                                        dArr16[0] = bVar.b();
                                    } else {
                                        int iD = bVar.d();
                                        float[] fArr9 = new float[iD];
                                        bVar.c(fArr9);
                                        int i45 = 0;
                                        int i46 = 0;
                                        while (i45 < iD) {
                                            dArr16[i46] = fArr9[i45];
                                            i45++;
                                            i46++;
                                            dArr14 = dArr14;
                                            dArr15 = dArr15;
                                        }
                                    }
                                    i10 = 1;
                                    i44++;
                                    dArr14 = dArr14;
                                    dArr15 = dArr15;
                                } else {
                                    i15 = i15;
                                    i10 = 1;
                                }
                                i43 += i10;
                                i15 = i15;
                            }
                            i31++;
                            this.f1053h[i31] = s4.a.n(this.c, Arrays.copyOf(dArr14, i44), (double[][]) Arrays.copyOf(dArr15, i44));
                            i15 = i15;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(" start: x: ");
        z zVar = this.d;
        sb2.append(zVar.f1120e);
        sb2.append(" y: ");
        sb2.append(zVar.f1121f);
        sb2.append(" end: x: ");
        z zVar2 = this.f1050e;
        sb2.append(zVar2.f1120e);
        sb2.append(" y: ");
        sb2.append(zVar2.f1121f);
        return sb2.toString();
    }
}
