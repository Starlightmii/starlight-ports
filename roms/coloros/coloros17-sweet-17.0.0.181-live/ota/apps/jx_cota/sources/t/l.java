package t;

import android.graphics.Rect;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Comparable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9215c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9213a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f9214b = 0;
    public float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9216e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f9217f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f9218g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9219h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f9220i = 1.0f;
    public float j = Float.NaN;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f9221k = Float.NaN;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9222l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9223m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9224n = 0.0f;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f9225o = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f9226p = Float.NaN;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashMap f9227q = new LinkedHashMap();

    public static boolean b(float f2, float f10) {
        if (Float.isNaN(f2) || Float.isNaN(f10)) {
            return Float.isNaN(f2) != Float.isNaN(f10);
        }
        return Math.abs(f2 - f10) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(HashMap map, int i7) {
        for (String str : map.keySet()) {
            s.k kVar = (s.k) map.get(str);
            str.getClass();
            byte b10 = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b10 = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b10 = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b10 = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b10 = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b10 = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b10 = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b10 = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b10 = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b10 = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b10 = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals("rotation")) {
                        b10 = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b10 = ConstantPoolEntry.CP_InterfaceMethodref;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b10 = ConstantPoolEntry.CP_NameAndType;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b10 = 13;
                    }
                    break;
            }
            switch (b10) {
                case 0:
                    kVar.b(Float.isNaN(this.f9217f) ? 0.0f : this.f9217f, i7);
                    break;
                case 1:
                    kVar.b(Float.isNaN(this.f9218g) ? 0.0f : this.f9218g, i7);
                    break;
                case 2:
                    kVar.b(Float.isNaN(this.f9222l) ? 0.0f : this.f9222l, i7);
                    break;
                case 3:
                    kVar.b(Float.isNaN(this.f9223m) ? 0.0f : this.f9223m, i7);
                    break;
                case 4:
                    kVar.b(Float.isNaN(this.f9224n) ? 0.0f : this.f9224n, i7);
                    break;
                case 5:
                    kVar.b(Float.isNaN(this.f9226p) ? 0.0f : this.f9226p, i7);
                    break;
                case 6:
                    kVar.b(Float.isNaN(this.f9219h) ? 1.0f : this.f9219h, i7);
                    break;
                case 7:
                    kVar.b(Float.isNaN(this.f9220i) ? 1.0f : this.f9220i, i7);
                    break;
                case 8:
                    kVar.b(Float.isNaN(this.j) ? 0.0f : this.j, i7);
                    break;
                case 9:
                    kVar.b(Float.isNaN(this.f9221k) ? 0.0f : this.f9221k, i7);
                    break;
                case 10:
                    kVar.b(Float.isNaN(this.f9216e) ? 0.0f : this.f9216e, i7);
                    break;
                case 11:
                    kVar.b(Float.isNaN(this.d) ? 0.0f : this.d, i7);
                    break;
                case 12:
                    kVar.b(Float.isNaN(this.f9225o) ? 0.0f : this.f9225o, i7);
                    break;
                case 13:
                    kVar.b(Float.isNaN(this.f9213a) ? 1.0f : this.f9213a, i7);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        LinkedHashMap linkedHashMap = this.f9227q;
                        if (linkedHashMap.containsKey(str2)) {
                            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) linkedHashMap.get(str2);
                            if (kVar instanceof s.h) {
                                ((s.h) kVar).f8731f.append(i7, aVar);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i7 + ", value" + aVar.a() + kVar);
                            }
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                    }
                    break;
            }
        }
    }

    public final void c(Rect rect, androidx.constraintlayout.widget.n nVar, int i7, int i10) {
        rect.width();
        rect.height();
        androidx.constraintlayout.widget.i iVarH = nVar.h(i10);
        androidx.constraintlayout.widget.l lVar = iVarH.f1131c;
        int i11 = lVar.f1190c;
        this.f9214b = i11;
        int i12 = lVar.f1189b;
        this.f9215c = i12;
        this.f9213a = (i12 == 0 || i11 != 0) ? lVar.d : 0.0f;
        androidx.constraintlayout.widget.m mVar = iVarH.f1133f;
        boolean z10 = mVar.f1203m;
        this.d = mVar.f1204n;
        this.f9216e = mVar.f1194b;
        this.f9217f = mVar.f1195c;
        this.f9218g = mVar.d;
        this.f9219h = mVar.f1196e;
        this.f9220i = mVar.f1197f;
        this.j = mVar.f1198g;
        this.f9221k = mVar.f1199h;
        this.f9222l = mVar.j;
        this.f9223m = mVar.f1201k;
        this.f9224n = mVar.f1202l;
        androidx.constraintlayout.widget.k kVar = iVarH.d;
        o.e.d(kVar.d);
        this.f9225o = kVar.f1183h;
        this.f9226p = iVarH.f1131c.f1191e;
        for (String str : iVarH.f1134g.keySet()) {
            androidx.constraintlayout.widget.a aVar = (androidx.constraintlayout.widget.a) iVarH.f1134g.get(str);
            int iC = n.f.c(aVar.f1094c);
            if (iC != 4 && iC != 5 && iC != 7) {
                this.f9227q.put(str, aVar);
            }
        }
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4) {
                        return;
                    }
                }
            }
            float f2 = this.f9216e + 90.0f;
            this.f9216e = f2;
            if (f2 > 180.0f) {
                this.f9216e = f2 - 360.0f;
                return;
            }
            return;
        }
        this.f9216e -= 90.0f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((l) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }
}
