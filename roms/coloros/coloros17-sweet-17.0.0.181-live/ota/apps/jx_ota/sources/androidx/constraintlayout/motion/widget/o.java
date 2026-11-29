package androidx.constraintlayout.motion.widget;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintAttribute$AttributeType;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Comparable {
    public int c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1032a = 1.0f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1033b = 0;
    public float d = 0.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f1034e = 0.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f1035f = 0.0f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f1036g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1037h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1038i = 1.0f;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f1039j = Float.NaN;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f1040p = Float.NaN;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f1041r = 0.0f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f1042s = 0.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f1043t = 0.0f;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public float f1044u = Float.NaN;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f1045v = Float.NaN;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final LinkedHashMap f1046w = new LinkedHashMap();

    public static boolean b(float f3, float f10) {
        if (Float.isNaN(f3) || Float.isNaN(f10)) {
            return Float.isNaN(f3) != Float.isNaN(f10);
        }
        return Math.abs(f3 - f10) > 1.0E-6f;
    }

    public final void a(HashMap map, int i9) {
        for (String str : map.keySet()) {
            i0 i0Var = (i0) map.get(str);
            str.getClass();
            switch (str) {
                case "rotationX":
                    i0Var.b(Float.isNaN(this.f1035f) ? 0.0f : this.f1035f, i9);
                    break;
                case "rotationY":
                    i0Var.b(Float.isNaN(this.f1036g) ? 0.0f : this.f1036g, i9);
                    break;
                case "translationX":
                    i0Var.b(Float.isNaN(this.f1041r) ? 0.0f : this.f1041r, i9);
                    break;
                case "translationY":
                    i0Var.b(Float.isNaN(this.f1042s) ? 0.0f : this.f1042s, i9);
                    break;
                case "translationZ":
                    i0Var.b(Float.isNaN(this.f1043t) ? 0.0f : this.f1043t, i9);
                    break;
                case "progress":
                    i0Var.b(Float.isNaN(this.f1045v) ? 0.0f : this.f1045v, i9);
                    break;
                case "scaleX":
                    i0Var.b(Float.isNaN(this.f1037h) ? 1.0f : this.f1037h, i9);
                    break;
                case "scaleY":
                    i0Var.b(Float.isNaN(this.f1038i) ? 1.0f : this.f1038i, i9);
                    break;
                case "transformPivotX":
                    i0Var.b(Float.isNaN(this.f1039j) ? 0.0f : this.f1039j, i9);
                    break;
                case "transformPivotY":
                    i0Var.b(Float.isNaN(this.f1040p) ? 0.0f : this.f1040p, i9);
                    break;
                case "rotation":
                    i0Var.b(Float.isNaN(this.f1034e) ? 0.0f : this.f1034e, i9);
                    break;
                case "elevation":
                    i0Var.b(Float.isNaN(this.d) ? 0.0f : this.d, i9);
                    break;
                case "transitionPathRotate":
                    i0Var.b(Float.isNaN(this.f1044u) ? 0.0f : this.f1044u, i9);
                    break;
                case "alpha":
                    i0Var.b(Float.isNaN(this.f1032a) ? 1.0f : this.f1032a, i9);
                    break;
                default:
                    if (!str.startsWith("CUSTOM")) {
                        Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                        break;
                    } else {
                        String str2 = str.split(",")[1];
                        LinkedHashMap linkedHashMap = this.f1046w;
                        if (linkedHashMap.containsKey(str2)) {
                            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) linkedHashMap.get(str2);
                            if (i0Var instanceof f0) {
                                ((f0) i0Var).f1006f.append(i9, bVar);
                            } else {
                                Log.e("MotionPaths", str + " splineSet not a CustomSet frame = " + i9 + ", value" + bVar.b() + i0Var);
                            }
                        } else {
                            Log.e("MotionPaths", "UNKNOWN customName " + str2);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public final void c(n.f fVar, androidx.constraintlayout.widget.o oVar, int i9) {
        fVar.n();
        fVar.o();
        androidx.constraintlayout.widget.j jVarH = oVar.h(i9);
        androidx.constraintlayout.widget.m mVar = jVarH.f1252b;
        int i10 = mVar.c;
        this.f1033b = i10;
        int i11 = mVar.f1295b;
        this.c = i11;
        this.f1032a = (i11 == 0 || i10 != 0) ? mVar.d : 0.0f;
        androidx.constraintlayout.widget.n nVar = jVarH.f1253e;
        boolean z10 = nVar.f1307l;
        this.d = nVar.f1308m;
        this.f1034e = nVar.f1299b;
        this.f1035f = nVar.c;
        this.f1036g = nVar.d;
        this.f1037h = nVar.f1300e;
        this.f1038i = nVar.f1301f;
        this.f1039j = nVar.f1302g;
        this.f1040p = nVar.f1303h;
        this.f1041r = nVar.f1304i;
        this.f1042s = nVar.f1305j;
        this.f1043t = nVar.f1306k;
        androidx.constraintlayout.widget.l lVar = jVarH.c;
        l.e.c(lVar.c);
        this.f1044u = lVar.f1293g;
        this.f1045v = jVarH.f1252b.f1296e;
        for (String str : jVarH.f1254f.keySet()) {
            androidx.constraintlayout.widget.b bVar = (androidx.constraintlayout.widget.b) jVarH.f1254f.get(str);
            if (bVar.f1231b != ConstraintAttribute$AttributeType.STRING_TYPE) {
                this.f1046w.put(str, bVar);
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((o) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }
}
