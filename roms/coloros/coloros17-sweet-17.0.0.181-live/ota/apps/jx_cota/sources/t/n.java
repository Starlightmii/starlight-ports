package t;

import android.graphics.Rect;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.constraintlayout.utils.widget.MotionLabel;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import org.apache.commons.compress.harmony.unpack200.bytecode.ConstantPoolEntry;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f9231b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9232c;
    public pa.e[] j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public o.b f9238k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int[] f9242o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public double[] f9243p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public double[] f9244q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String[] f9245r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int[] f9246s;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public HashMap f9251x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public HashMap f9252y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public HashMap f9253z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f9230a = new Rect();
    public boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9233e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f9234f = new x();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final x f9235g = new x();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final l f9236h = new l();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final l f9237i = new l();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f9239l = Float.NaN;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f9240m = 0.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f9241n = 1.0f;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final float[] f9247t = new float[4];

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final ArrayList f9248u = new ArrayList();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final float[] f9249v = new float[1];

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f9250w = new ArrayList();
    public int A = -1;
    public int B = -1;
    public View C = null;
    public int D = -1;
    public float E = Float.NaN;
    public Interpolator F = null;
    public boolean G = false;

    public n(View view) {
        this.f9231b = view;
        this.f9232c = view.getId();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof androidx.constraintlayout.widget.c) {
            ((androidx.constraintlayout.widget.c) layoutParams).getConstraintTag();
        }
    }

    public static void g(Rect rect, Rect rect2, int i7, int i10, int i11) {
        if (i7 == 1) {
            int i12 = rect.left + rect.right;
            rect2.left = ((rect.top + rect.bottom) - rect.width()) / 2;
            rect2.top = i11 - ((rect.height() + i12) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 == 2) {
            int i13 = rect.left + rect.right;
            rect2.left = i10 - ((rect.width() + (rect.top + rect.bottom)) / 2);
            rect2.top = (i13 - rect.height()) / 2;
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 == 3) {
            int i14 = rect.left + rect.right;
            rect2.left = ((rect.height() / 2) + rect.top) - (i14 / 2);
            rect2.top = i11 - ((rect.height() + i14) / 2);
            rect2.right = rect.width() + rect2.left;
            rect2.bottom = rect.height() + rect2.top;
            return;
        }
        if (i7 != 4) {
            return;
        }
        int i15 = rect.left + rect.right;
        rect2.left = i10 - ((rect.width() + (rect.bottom + rect.top)) / 2);
        rect2.top = (i15 - rect.height()) / 2;
        rect2.right = rect.width() + rect2.left;
        rect2.bottom = rect.height() + rect2.top;
    }

    public final void a(c cVar) {
        this.f9250w.add(cVar);
    }

    public final float b(float[] fArr, float f2) {
        float f10 = 0.0f;
        if (fArr != null) {
            fArr[0] = 1.0f;
        } else {
            float f11 = this.f9241n;
            if (f11 != 1.0d) {
                float f12 = this.f9240m;
                if (f2 < f12) {
                    f2 = 0.0f;
                }
                if (f2 > f12 && f2 < 1.0d) {
                    f2 = Math.min((f2 - f12) * f11, 1.0f);
                }
            }
        }
        o.e eVar = this.f9234f.f9288a;
        ArrayList arrayList = this.f9248u;
        int size = arrayList.size();
        float f13 = Float.NaN;
        int i7 = 0;
        while (i7 < size) {
            Object obj = arrayList.get(i7);
            i7++;
            x xVar = (x) obj;
            o.e eVar2 = xVar.f9288a;
            if (eVar2 != null) {
                float f14 = xVar.f9290c;
                if (f14 < f2) {
                    eVar = eVar2;
                    f10 = f14;
                } else if (Float.isNaN(f13)) {
                    f13 = xVar.f9290c;
                }
            }
        }
        if (eVar == null) {
            return f2;
        }
        float f15 = (Float.isNaN(f13) ? 1.0f : f13) - f10;
        double d = (f2 - f10) / f15;
        float fA = (((float) eVar.a(d)) * f15) + f10;
        if (fArr != null) {
            fArr[0] = (float) eVar.b(d);
        }
        return fA;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r0v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v8 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r10v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r11v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r11v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r12v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v0 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v2 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v3 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v3 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v4 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r13v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r13v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r1v6 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r1v6 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r4v5 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r4v5 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to calculate best type for var: r6v1 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r6v1 ??, new type: float
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 7 more
     */
    /* JADX WARN: Failed to set immutable type for var: r26v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r26v0 ??, new type: float[]
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.applyWithWiderIgnSame(TypeUpdate.java:73)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setImmutableType(TypeInferenceVisitor.java:111)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$1(TypeInferenceVisitor.java:102)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:102)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
    	... 6 more
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: float
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public final void c(double r24, float[] r26, float[] r27) {
        /*
            Method dump skipped, instruction units count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t.n.c(double, float[], float[]):void");
    }

    public final void d(float f2, float f10, float f11, float[] fArr) {
        double[] dArr;
        float[] fArr2 = this.f9249v;
        float fB = b(fArr2, f2);
        pa.e[] eVarArr = this.j;
        int i7 = 0;
        if (eVarArr == null) {
            x xVar = this.f9235g;
            float f12 = xVar.f9291e;
            x xVar2 = this.f9234f;
            float f13 = f12 - xVar2.f9291e;
            float f14 = xVar.f9292f - xVar2.f9292f;
            float f15 = xVar.f9293g - xVar2.f9293g;
            float f16 = (xVar.f9294h - xVar2.f9294h) + f14;
            fArr[0] = ((f15 + f13) * f10) + ((1.0f - f10) * f13);
            fArr[1] = (f16 * f11) + ((1.0f - f11) * f14);
            return;
        }
        double d = fB;
        eVarArr[0].u(this.f9244q, d);
        this.j[0].r(this.f9243p, d);
        float f17 = fArr2[0];
        while (true) {
            dArr = this.f9244q;
            if (i7 >= dArr.length) {
                break;
            }
            dArr[i7] = dArr[i7] * ((double) f17);
            i7++;
        }
        o.b bVar = this.f9238k;
        if (bVar == null) {
            int[] iArr = this.f9242o;
            double[] dArr2 = this.f9243p;
            this.f9234f.getClass();
            x.e(f10, f11, fArr, iArr, dArr, dArr2);
            return;
        }
        double[] dArr3 = this.f9243p;
        if (dArr3.length > 0) {
            bVar.r(dArr3, d);
            this.f9238k.u(this.f9244q, d);
            int[] iArr2 = this.f9242o;
            double[] dArr4 = this.f9244q;
            double[] dArr5 = this.f9243p;
            this.f9234f.getClass();
            x.e(f10, f11, fArr, iArr2, dArr4, dArr5);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(float f2, long j, View view, o.e eVar) {
        boolean zB;
        boolean z10;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        s.n nVar = null;
        float fB = b(null, f2);
        int i7 = this.D;
        if (i7 != -1) {
            float f16 = 1.0f / i7;
            float fFloor = ((float) Math.floor(fB / f16)) * f16;
            float f17 = (fB % f16) / f16;
            if (!Float.isNaN(this.E)) {
                f17 = (f17 + this.E) % 1.0f;
            }
            Interpolator interpolator = this.F;
            fB = ((interpolator != null ? interpolator.getInterpolation(f17) : ((double) f17) > 0.5d ? 1.0f : 0.0f) * f16) + fFloor;
        }
        HashMap map = this.f9252y;
        if (map != null) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((s.k) it.next()).c(view, fB);
            }
        }
        HashMap map2 = this.f9251x;
        if (map2 != null) {
            s.n nVar2 = null;
            zB = false;
            for (s.p pVar : map2.values()) {
                if (pVar instanceof s.n) {
                    nVar2 = (s.n) pVar;
                } else {
                    zB |= pVar.b(fB, j, view, eVar);
                }
            }
            nVar = nVar2;
        } else {
            zB = false;
        }
        pa.e[] eVarArr = this.j;
        x xVar = this.f9234f;
        if (eVarArr != null) {
            double d = fB;
            eVarArr[0].r(this.f9243p, d);
            this.j[0].u(this.f9244q, d);
            o.b bVar = this.f9238k;
            if (bVar != null) {
                double[] dArr = this.f9243p;
                f10 = 1.0f;
                if (dArr.length > 0) {
                    bVar.r(dArr, d);
                    this.f9238k.u(this.f9244q, d);
                }
            } else {
                f10 = 1.0f;
            }
            if (this.G) {
                zB = zB;
                d = d;
                f11 = 2.0f;
            } else {
                int[] iArr = this.f9242o;
                double[] dArr2 = this.f9243p;
                f11 = 2.0f;
                double[] dArr3 = this.f9244q;
                boolean z11 = this.d;
                float f18 = xVar.f9291e;
                float f19 = xVar.f9292f;
                float f20 = xVar.f9293g;
                int i10 = 1;
                float f21 = xVar.f9294h;
                if (iArr.length != 0) {
                    f12 = f19;
                    if (xVar.f9301p.length <= iArr[iArr.length - 1]) {
                        int i11 = iArr[iArr.length - 1] + 1;
                        xVar.f9301p = new double[i11];
                        xVar.f9302q = new double[i11];
                    }
                } else {
                    f12 = f19;
                }
                Arrays.fill(xVar.f9301p, Double.NaN);
                for (int i12 = 0; i12 < iArr.length; i12++) {
                    double[] dArr4 = xVar.f9301p;
                    int i13 = iArr[i12];
                    dArr4[i13] = dArr2[i12];
                    xVar.f9302q[i13] = dArr3[i12];
                }
                float f22 = Float.NaN;
                int i14 = 0;
                float f23 = f12;
                float f24 = f20;
                float f25 = 0.0f;
                float f26 = 0.0f;
                float f27 = 0.0f;
                float f28 = 0.0f;
                while (true) {
                    double[] dArr5 = xVar.f9301p;
                    f13 = f21;
                    if (i14 >= dArr5.length) {
                        break;
                    }
                    if (Double.isNaN(dArr5[i14])) {
                        f15 = f18;
                    } else {
                        f15 = f18;
                        float f29 = (float) (Double.isNaN(xVar.f9301p[i14]) ? 0.0d : xVar.f9301p[i14] + 0.0d);
                        float f30 = (float) xVar.f9302q[i14];
                        if (i14 == i10) {
                            f26 = f30;
                            f21 = f13;
                            f18 = f29;
                        } else if (i14 == 2) {
                            f25 = f30;
                            f18 = f15;
                            f21 = f13;
                            f23 = f29;
                        } else if (i14 == 3) {
                            f27 = f30;
                            f18 = f15;
                            f21 = f13;
                            f24 = f29;
                        } else if (i14 == 4) {
                            f28 = f30;
                            f18 = f15;
                            f21 = f29;
                        } else if (i14 == 5) {
                            f18 = f15;
                            f21 = f13;
                            f22 = f29;
                        }
                        i14++;
                        i10 = 1;
                    }
                    f18 = f15;
                    f21 = f13;
                    i14++;
                    i10 = 1;
                }
                float f31 = f18;
                n nVar3 = xVar.f9298m;
                if (nVar3 != null) {
                    float[] fArr = new float[2];
                    float[] fArr2 = new float[2];
                    nVar3.c(d, fArr, fArr2);
                    float f32 = fArr[0];
                    float f33 = fArr[1];
                    float f34 = fArr2[0];
                    float f35 = fArr2[1];
                    double d2 = f32;
                    double d9 = f31;
                    double d10 = f23;
                    float fSin = (float) (((Math.sin(d10) * d9) + d2) - ((double) (f24 / 2.0f)));
                    float fCos = (float) ((((double) f33) - (Math.cos(d10) * d9)) - ((double) (f13 / 2.0f)));
                    double d11 = f26;
                    double dSin = Math.sin(d10) * d11;
                    double dCos = Math.cos(d10) * d9;
                    double d12 = f25;
                    float f36 = (float) ((dCos * d12) + dSin + ((double) f34));
                    float fSin2 = (float) ((Math.sin(d10) * d9 * d12) + (((double) f35) - (Math.cos(d10) * d11)));
                    if (dArr3.length >= 2) {
                        dArr3[0] = f36;
                        dArr3[1] = fSin2;
                    }
                    if (!Float.isNaN(f22)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2(fSin2, f36)) + ((double) f22)));
                    }
                    f14 = fSin;
                    f23 = fCos;
                } else {
                    if (!Float.isNaN(f22)) {
                        view.setRotation((float) (Math.toDegrees(Math.atan2((f28 / 2.0f) + f25, (f27 / 2.0f) + f26)) + ((double) f22) + ((double) 0.0f)));
                    }
                    f14 = f31;
                }
                if (view instanceof b) {
                    ((MotionLabel) ((b) view)).c(f14, f23, f14 + f24, f23 + f13);
                } else {
                    float f37 = f14 + 0.5f;
                    int i15 = (int) f37;
                    float f38 = f23 + 0.5f;
                    int i16 = (int) f38;
                    int i17 = (int) (f37 + f24);
                    int i18 = (int) (f38 + f13);
                    int i19 = i17 - i15;
                    int i20 = i18 - i16;
                    if (i19 != view.getMeasuredWidth() || i20 != view.getMeasuredHeight() || z11) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(i19, 1073741824), View.MeasureSpec.makeMeasureSpec(i20, 1073741824));
                    }
                    view.layout(i15, i16, i17, i18);
                }
                this.d = false;
            }
            if (this.B != -1) {
                if (this.C == null) {
                    this.C = ((View) view.getParent()).findViewById(this.B);
                }
                View view2 = this.C;
                if (view2 != null) {
                    float bottom = (this.C.getBottom() + view2.getTop()) / f11;
                    float right = (this.C.getRight() + this.C.getLeft()) / f11;
                    if (view.getRight() - view.getLeft() > 0 && view.getBottom() - view.getTop() > 0) {
                        float left = right - view.getLeft();
                        float top = bottom - view.getTop();
                        view.setPivotX(left);
                        view.setPivotY(top);
                    }
                }
            }
            HashMap map3 = this.f9252y;
            if (map3 != null) {
                for (s.k kVar : map3.values()) {
                    if (kVar instanceof s.i) {
                        double[] dArr6 = this.f9244q;
                        if (dArr6.length > 1) {
                            view.setRotation(((s.i) kVar).a(fB) + ((float) Math.toDegrees(Math.atan2(dArr6[1], dArr6[0]))));
                        }
                    }
                }
            }
            if (nVar != 0) {
                double[] dArr7 = this.f9244q;
                double d13 = dArr7[0];
                double d14 = dArr7[1];
                s.n nVar4 = nVar;
                view.setRotation(nVar4.a(fB, j, view, eVar) + ((float) Math.toDegrees(Math.atan2(d14, d13))));
                z10 = zB | nVar4.d;
            } else {
                z10 = zB;
            }
            int i21 = 1;
            while (true) {
                pa.e[] eVarArr2 = this.j;
                if (i21 >= eVarArr2.length) {
                    break;
                }
                pa.e eVar2 = eVarArr2[i21];
                float[] fArr3 = this.f9247t;
                eVar2.q(d, fArr3);
                x1.b0.B((androidx.constraintlayout.widget.a) xVar.f9299n.get(this.f9245r[i21 - 1]), view, fArr3);
                i21++;
            }
            l lVar = this.f9236h;
            if (lVar.f9214b == 0) {
                if (fB <= 0.0f) {
                    view.setVisibility(lVar.f9215c);
                } else {
                    l lVar2 = this.f9237i;
                    if (fB >= f10) {
                        view.setVisibility(lVar2.f9215c);
                    } else if (lVar2.f9215c != lVar.f9215c) {
                        view.setVisibility(0);
                    }
                }
            }
        } else {
            boolean z12 = zB;
            float f39 = xVar.f9291e;
            x xVar2 = this.f9235g;
            float fC = okio.a.c(xVar2.f9291e, f39, fB, f39);
            float f40 = xVar.f9292f;
            float fC2 = okio.a.c(xVar2.f9292f, f40, fB, f40);
            float f41 = xVar.f9293g;
            float f42 = xVar2.f9293g;
            float fC3 = okio.a.c(f42, f41, fB, f41);
            float f43 = xVar.f9294h;
            float f44 = xVar2.f9294h;
            float f45 = fC + 0.5f;
            int i22 = (int) f45;
            float f46 = fC2 + 0.5f;
            int i23 = (int) f46;
            int i24 = (int) (f45 + fC3);
            int iC = (int) (f46 + okio.a.c(f44, f43, fB, f43));
            int i25 = i24 - i22;
            int i26 = iC - i23;
            if (f42 != f41 || f44 != f43 || this.d) {
                view.measure(View.MeasureSpec.makeMeasureSpec(i25, 1073741824), View.MeasureSpec.makeMeasureSpec(i26, 1073741824));
                this.d = false;
            }
            view.layout(i22, i23, i24, iC);
            z10 = z12;
        }
        HashMap map4 = this.f9253z;
        if (map4 != null) {
            for (s.f fVar : map4.values()) {
                if (fVar instanceof s.d) {
                    double[] dArr8 = this.f9244q;
                    view.setRotation(((s.d) fVar).a(fB) + ((float) Math.toDegrees(Math.atan2(dArr8[1], dArr8[0]))));
                } else {
                    fVar.c(view, fB);
                }
            }
        }
        return z10;
    }

    public final void f(x xVar) {
        xVar.d((int) this.f9231b.getX(), (int) this.f9231b.getY(), this.f9231b.getWidth(), this.f9231b.getHeight());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:237:0x06d7 A[PHI: r3
      0x06d7: PHI (r3v25 java.lang.String) = (r3v22 java.lang.String), (r3v23 java.lang.String), (r3v24 java.lang.String), (r3v27 java.lang.String) binds: [B:236:0x06d5, B:232:0x06b4, B:227:0x0691, B:223:0x0683] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:341:0x0a36  */
    /* JADX WARN: Code duplicated, block: B:410:0x0b90  */
    /* JADX WARN: Code duplicated, block: B:574:0x106d A[PHI: r4
      0x106d: PHI (r4v43 java.lang.String) = (r4v40 java.lang.String), (r4v41 java.lang.String), (r4v42 java.lang.String), (r4v44 java.lang.String) binds: [B:573:0x106b, B:569:0x1052, B:565:0x1037, B:561:0x102a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:586:0x10c8 A[PHI: r4 r9 r15
      0x10c8: PHI (r4v37 java.lang.String) = (r4v36 java.lang.String), (r4v38 java.lang.String) binds: [B:585:0x10c6, B:581:0x10ac] A[DONT_GENERATE, DONT_INLINE]
      0x10c8: PHI (r9v11 java.lang.String) = (r9v10 java.lang.String), (r9v12 java.lang.String) binds: [B:585:0x10c6, B:581:0x10ac] A[DONT_GENERATE, DONT_INLINE]
      0x10c8: PHI (r15v9 java.lang.String) = (r15v8 java.lang.String), (r15v10 java.lang.String) binds: [B:585:0x10c6, B:581:0x10ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:623:0x11de  */
    /* JADX WARN: Code duplicated, block: B:689:0x11cd A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:392:0x0b00. Please report as an issue. */
    public final void h(long j, int i7, int i10) {
        x xVar;
        ArrayList arrayList;
        x xVar2;
        HashSet hashSet;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        x[] xVarArr;
        String str9;
        Object obj;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        byte b10;
        byte b11;
        s.b bVar;
        s.f bVar2;
        s.f bVar3;
        int i11;
        androidx.constraintlayout.widget.a aVar;
        x xVar3;
        HashSet hashSet2;
        HashMap map;
        String str15;
        Iterator it;
        Object obj2;
        String str16;
        String str17;
        byte b12;
        byte b13;
        s.p lVar;
        s.m mVar;
        s.p pVar;
        androidx.constraintlayout.widget.a aVar2;
        Integer num;
        Iterator it2;
        HashSet hashSet3;
        x xVar4;
        ArrayList arrayList2;
        x xVar5;
        Object obj3;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        byte b14;
        byte b15;
        byte b16;
        s.k gVar;
        androidx.constraintlayout.widget.a aVar3;
        String str24;
        String str25;
        String str26;
        HashMap map2;
        x xVar6;
        float fMin;
        float fC;
        String str27 = "translationY";
        String str28 = "translationX";
        String str29 = "scaleY";
        String str30 = "scaleX";
        String str31 = "rotationY";
        String str32 = "progress";
        String str33 = "rotation";
        String str34 = "elevation";
        new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet<String> hashSet6 = new HashSet();
        HashMap map3 = new HashMap();
        int i12 = 1;
        int i13 = this.A;
        x xVar7 = this.f9234f;
        HashMap map4 = map3;
        if (i13 != -1) {
            xVar7.j = i13;
        }
        l lVar2 = this.f9236h;
        float f2 = lVar2.f9213a;
        x xVar8 = xVar7;
        l lVar3 = this.f9237i;
        if (l.b(f2, lVar3.f9213a)) {
            hashSet5.add("alpha");
        }
        if (l.b(lVar2.d, lVar3.d)) {
            hashSet5.add("elevation");
        }
        int i14 = lVar2.f9215c;
        int i15 = lVar3.f9215c;
        if (i14 != i15 && lVar2.f9214b == 0 && (i14 == 0 || i15 == 0)) {
            hashSet5.add("alpha");
        }
        if (l.b(lVar2.f9216e, lVar3.f9216e)) {
            hashSet5.add("rotation");
        }
        if (!Float.isNaN(lVar2.f9225o) || !Float.isNaN(lVar3.f9225o)) {
            hashSet5.add("transitionPathRotate");
        }
        if (!Float.isNaN(lVar2.f9226p) || !Float.isNaN(lVar3.f9226p)) {
            hashSet5.add("progress");
        }
        if (l.b(lVar2.f9217f, lVar3.f9217f)) {
            hashSet5.add("rotationX");
        }
        if (l.b(lVar2.f9218g, lVar3.f9218g)) {
            hashSet5.add("rotationY");
        }
        if (l.b(lVar2.j, lVar3.j)) {
            hashSet5.add("transformPivotX");
        }
        if (l.b(lVar2.f9221k, lVar3.f9221k)) {
            hashSet5.add("transformPivotY");
        }
        if (l.b(lVar2.f9219h, lVar3.f9219h)) {
            hashSet5.add("scaleX");
        }
        if (l.b(lVar2.f9220i, lVar3.f9220i)) {
            hashSet5.add("scaleY");
        }
        if (l.b(lVar2.f9222l, lVar3.f9222l)) {
            hashSet5.add("translationX");
        }
        if (l.b(lVar2.f9223m, lVar3.f9223m)) {
            hashSet5.add("translationY");
        }
        if (l.b(lVar2.f9224n, lVar3.f9224n)) {
            hashSet5.add("translationZ");
        }
        ArrayList arrayList3 = this.f9250w;
        x xVar9 = this.f9235g;
        ArrayList arrayList4 = this.f9248u;
        Object obj4 = "rotationX";
        if (arrayList3 != null) {
            int size = arrayList3.size();
            int i16 = 0;
            while (i16 < size) {
                Object obj5 = arrayList3.get(i16);
                int i17 = i16 + 1;
                c cVar = (c) obj5;
                int i18 = size;
                if (cVar instanceof i) {
                    i iVar = (i) cVar;
                    x xVar10 = new x();
                    xVar10.f9289b = 0;
                    xVar10.f9295i = Float.NaN;
                    xVar10.j = -1;
                    xVar10.f9296k = -1;
                    xVar10.f9297l = Float.NaN;
                    xVar10.f9298m = null;
                    xVar10.f9299n = new LinkedHashMap();
                    xVar10.f9300o = 0;
                    xVar10.f9301p = new double[18];
                    xVar10.f9302q = new double[18];
                    xVar6 = xVar8;
                    if (xVar6.f9296k != -1) {
                        float f10 = iVar.f9154a / 100.0f;
                        xVar10.f9290c = f10;
                        xVar10.f9289b = iVar.f9208h;
                        xVar10.f9300o = iVar.f9212m;
                        float f11 = Float.isNaN(iVar.f9209i) ? f10 : iVar.f9209i;
                        str25 = str30;
                        float f12 = Float.isNaN(iVar.j) ? f10 : iVar.j;
                        str24 = str29;
                        float f13 = xVar9.f9293g;
                        float f14 = xVar6.f9293g;
                        float f15 = f13 - f14;
                        float f16 = xVar9.f9294h;
                        float f17 = xVar6.f9294h;
                        xVar10.d = xVar10.f9290c;
                        xVar10.f9293g = (int) ((f15 * f11) + f14);
                        xVar10.f9294h = (int) (((f16 - f17) * f12) + f17);
                        int i19 = iVar.f9212m;
                        str26 = str33;
                        if (i19 == i12) {
                            float f18 = Float.isNaN(iVar.f9210k) ? f10 : iVar.f9210k;
                            float f19 = xVar9.f9291e;
                            float f20 = xVar6.f9291e;
                            xVar10.f9291e = okio.a.c(f19, f20, f18, f20);
                            if (!Float.isNaN(iVar.f9211l)) {
                                f10 = iVar.f9211l;
                            }
                            float f21 = xVar9.f9292f;
                            float f22 = xVar6.f9292f;
                            xVar10.f9292f = okio.a.c(f21, f22, f10, f22);
                        } else if (i19 != 2) {
                            float f23 = Float.isNaN(iVar.f9210k) ? f10 : iVar.f9210k;
                            float f24 = xVar9.f9291e;
                            float f25 = xVar6.f9291e;
                            xVar10.f9291e = okio.a.c(f24, f25, f23, f25);
                            if (!Float.isNaN(iVar.f9211l)) {
                                f10 = iVar.f9211l;
                            }
                            float f26 = xVar9.f9292f;
                            float f27 = xVar6.f9292f;
                            xVar10.f9292f = okio.a.c(f26, f27, f10, f27);
                        } else {
                            if (Float.isNaN(iVar.f9210k)) {
                                float f28 = xVar9.f9291e;
                                float f29 = xVar6.f9291e;
                                fMin = okio.a.c(f28, f29, f10, f29);
                            } else {
                                fMin = iVar.f9210k * Math.min(f12, f11);
                            }
                            xVar10.f9291e = fMin;
                            if (Float.isNaN(iVar.f9211l)) {
                                float f30 = xVar9.f9292f;
                                float f31 = xVar6.f9292f;
                                fC = okio.a.c(f30, f31, f10, f31);
                            } else {
                                fC = iVar.f9211l;
                            }
                            xVar10.f9292f = fC;
                        }
                        xVar10.f9296k = xVar6.f9296k;
                        xVar10.f9288a = o.e.d(iVar.f9206f);
                        xVar10.j = iVar.f9207g;
                    } else {
                        str24 = str29;
                        str25 = str30;
                        str26 = str33;
                        int i20 = iVar.f9212m;
                        if (i20 == 1) {
                            float f32 = iVar.f9154a / 100.0f;
                            xVar10.f9290c = f32;
                            xVar10.f9289b = iVar.f9208h;
                            float f33 = Float.isNaN(iVar.f9209i) ? f32 : iVar.f9209i;
                            float f34 = Float.isNaN(iVar.j) ? f32 : iVar.j;
                            float f35 = xVar9.f9293g - xVar6.f9293g;
                            float f36 = xVar9.f9294h - xVar6.f9294h;
                            xVar10.d = xVar10.f9290c;
                            if (!Float.isNaN(iVar.f9210k)) {
                                f32 = iVar.f9210k;
                            }
                            float f37 = xVar6.f9291e;
                            float f38 = xVar6.f9293g;
                            float f39 = (f38 / 2.0f) + f37;
                            float f40 = xVar6.f9292f;
                            float f41 = xVar6.f9294h;
                            float f42 = ((xVar9.f9293g / 2.0f) + xVar9.f9291e) - f39;
                            float f43 = ((xVar9.f9294h / 2.0f) + xVar9.f9292f) - ((f41 / 2.0f) + f40);
                            float f44 = f42 * f32;
                            float f45 = f33 * f35;
                            float f46 = f45 / 2.0f;
                            xVar10.f9291e = (int) ((f37 + f44) - f46);
                            float f47 = f32 * f43;
                            float f48 = f34 * f36;
                            float f49 = f48 / 2.0f;
                            xVar10.f9292f = (int) ((f40 + f47) - f49);
                            xVar10.f9293g = (int) (f38 + f45);
                            xVar10.f9294h = (int) (f41 + f48);
                            float f50 = Float.isNaN(iVar.f9211l) ? 0.0f : iVar.f9211l;
                            float f51 = (-f43) * f50;
                            float f52 = f42 * f50;
                            xVar10.f9300o = 1;
                            float f53 = (int) ((xVar6.f9291e + f44) - f46);
                            float f54 = (int) ((xVar6.f9292f + f47) - f49);
                            xVar10.f9291e = f53 + f51;
                            xVar10.f9292f = f54 + f52;
                            xVar10.f9296k = xVar10.f9296k;
                            xVar10.f9288a = o.e.d(iVar.f9206f);
                            xVar10.j = iVar.f9207g;
                        } else if (i20 != 2) {
                            float f55 = iVar.f9154a / 100.0f;
                            xVar10.f9290c = f55;
                            xVar10.f9289b = iVar.f9208h;
                            float f56 = Float.isNaN(iVar.f9209i) ? f55 : iVar.f9209i;
                            float f57 = Float.isNaN(iVar.j) ? f55 : iVar.j;
                            float f58 = xVar9.f9293g;
                            float f59 = xVar6.f9293g;
                            float f60 = f58 - f59;
                            float f61 = xVar9.f9294h;
                            float f62 = xVar6.f9294h;
                            float f63 = f61 - f62;
                            xVar10.d = xVar10.f9290c;
                            float f64 = xVar6.f9291e;
                            float f65 = (f59 / 2.0f) + f64;
                            float f66 = xVar6.f9292f;
                            float f67 = ((f58 / 2.0f) + xVar9.f9291e) - f65;
                            float f68 = ((f61 / 2.0f) + xVar9.f9292f) - ((f62 / 2.0f) + f66);
                            float f69 = f60 * f56;
                            float f70 = f69 / 2.0f;
                            xVar10.f9291e = (int) (((f67 * f55) + f64) - f70);
                            float f71 = f63 * f57;
                            float f72 = f71 / 2.0f;
                            xVar10.f9292f = (int) (((f68 * f55) + f66) - f72);
                            xVar10.f9293g = (int) (f59 + f69);
                            xVar10.f9294h = (int) (f62 + f71);
                            float f73 = Float.isNaN(iVar.f9210k) ? f55 : iVar.f9210k;
                            float f74 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                            float f75 = f73;
                            float f76 = Float.isNaN(iVar.f9211l) ? f55 : iVar.f9211l;
                            float f77 = Float.isNaN(Float.NaN) ? 0.0f : Float.NaN;
                            float f78 = f76;
                            xVar10.f9300o = 0;
                            xVar10.f9291e = (int) (((f77 * f68) + ((f75 * f67) + xVar6.f9291e)) - f70);
                            xVar10.f9292f = (int) (((f68 * f78) + ((f67 * f74) + xVar6.f9292f)) - f72);
                            xVar10.f9288a = o.e.d(iVar.f9206f);
                            xVar10.j = iVar.f9207g;
                        } else {
                            float f79 = iVar.f9154a / 100.0f;
                            xVar10.f9290c = f79;
                            xVar10.f9289b = iVar.f9208h;
                            float f80 = Float.isNaN(iVar.f9209i) ? f79 : iVar.f9209i;
                            float f81 = Float.isNaN(iVar.j) ? f79 : iVar.j;
                            float f82 = xVar9.f9293g;
                            float f83 = xVar6.f9293g;
                            float f84 = f82 - f83;
                            float f85 = xVar9.f9294h;
                            float f86 = xVar6.f9294h;
                            float f87 = f85 - f86;
                            xVar10.d = xVar10.f9290c;
                            float f88 = xVar6.f9291e;
                            float f89 = (f83 / 2.0f) + f88;
                            float f90 = xVar6.f9292f;
                            float f91 = (f82 / 2.0f) + xVar9.f9291e;
                            float f92 = ((f85 / 2.0f) + xVar9.f9292f) - ((f86 / 2.0f) + f90);
                            float f93 = f84 * f80;
                            xVar10.f9291e = (int) ((((f91 - f89) * f79) + f88) - (f93 / 2.0f));
                            float f94 = f87 * f81;
                            xVar10.f9292f = (int) (((f92 * f79) + f90) - (f94 / 2.0f));
                            xVar10.f9293g = (int) (f83 + f93);
                            xVar10.f9294h = (int) (f86 + f94);
                            xVar10.f9300o = 2;
                            if (!Float.isNaN(iVar.f9210k)) {
                                xVar10.f9291e = (int) (iVar.f9210k * ((int) (i7 - xVar10.f9293g)));
                            }
                            if (!Float.isNaN(iVar.f9211l)) {
                                xVar10.f9292f = (int) (iVar.f9211l * ((int) (i10 - xVar10.f9294h)));
                            }
                            xVar10.f9296k = xVar10.f9296k;
                            xVar10.f9288a = o.e.d(iVar.f9206f);
                            xVar10.j = iVar.f9207g;
                        }
                    }
                    int iBinarySearch = Collections.binarySearch(arrayList4, xVar10);
                    if (iBinarySearch == 0) {
                        Log.e("MotionController", " KeyPath position \"" + xVar10.d + "\" outside of range");
                    }
                    arrayList4.add((-iBinarySearch) - 1, xVar10);
                    int i21 = iVar.f9205e;
                    if (i21 != -1) {
                        this.f9233e = i21;
                    }
                    map2 = map4;
                } else {
                    str24 = str29;
                    str25 = str30;
                    str26 = str33;
                    map2 = map4;
                    xVar6 = xVar8;
                    cVar.e(map2);
                    cVar.c(hashSet5);
                }
                xVar8 = xVar6;
                map4 = map2;
                size = i18;
                i16 = i17;
                str28 = str28;
                str27 = str27;
                str32 = str32;
                str30 = str25;
                str29 = str24;
                str33 = str26;
                i12 = 1;
            }
        }
        String str35 = str27;
        String str36 = str28;
        String str37 = str29;
        String str38 = str30;
        String str39 = str32;
        String str40 = str33;
        HashMap map5 = map4;
        x xVar11 = xVar8;
        String str41 = "CUSTOM,";
        String str42 = ",";
        if (hashSet5.isEmpty()) {
            xVar = xVar11;
            arrayList = arrayList4;
            xVar2 = xVar9;
            hashSet = hashSet5;
            str = str35;
            str2 = str39;
            str3 = str38;
            str4 = str37;
            str5 = str40;
        } else {
            this.f9252y = new HashMap();
            Iterator it3 = hashSet5.iterator();
            while (it3.hasNext()) {
                String str43 = (String) it3.next();
                if (!str43.startsWith("CUSTOM,")) {
                    it2 = it3;
                    hashSet3 = hashSet5;
                    switch (str43.hashCode()) {
                        case -1249320806:
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            b14 = str43.equals(obj3) ? (byte) 0 : (byte) -1;
                            break;
                        case -1249320805:
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            String str44 = str31;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            if (str43.equals(str44)) {
                                str31 = str44;
                                obj3 = obj4;
                                b14 = 1;
                            } else {
                                str31 = str44;
                                obj3 = obj4;
                            }
                            break;
                        case -1225497657:
                            xVar4 = xVar11;
                            xVar5 = xVar9;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            if (str43.equals(str18)) {
                                arrayList2 = arrayList4;
                                obj3 = obj4;
                                b14 = 2;
                            } else {
                                arrayList2 = arrayList4;
                                obj3 = obj4;
                            }
                            break;
                        case -1225497656:
                            xVar4 = xVar11;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            arrayList2 = arrayList4;
                            if (str43.equals(str19)) {
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                b14 = 3;
                            } else {
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                            }
                            break;
                        case -1225497655:
                            xVar4 = xVar11;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            if (str43.equals("translationZ")) {
                                str19 = str35;
                                b14 = 4;
                            } else {
                                str19 = str35;
                            }
                            break;
                        case -1001078227:
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            if (str43.equals(str20)) {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                b14 = 5;
                            } else {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                            }
                            break;
                        case -908189618:
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            if (str43.equals(str21)) {
                                str20 = str39;
                                b14 = 6;
                            } else {
                                str20 = str39;
                            }
                            break;
                        case -908189617:
                            str22 = str37;
                            str23 = str40;
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            if (str43.equals(str22)) {
                                str21 = str38;
                                b14 = 7;
                            } else {
                                str21 = str38;
                            }
                            break;
                        case -797520672:
                            str23 = str40;
                            if (str43.equals("waveVariesBy")) {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = 8;
                            } else {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                            }
                            break;
                        case -760884510:
                            str23 = str40;
                            if (str43.equals("transformPivotX")) {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = 9;
                            } else {
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                            }
                            break;
                        case -760884509:
                            str23 = str40;
                            if (str43.equals("transformPivotY")) {
                                b15 = 10;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                b14 = b15;
                                str22 = str37;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            break;
                        case -40300674:
                            str23 = str40;
                            if (str43.equals(str23)) {
                                b15 = ConstantPoolEntry.CP_InterfaceMethodref;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                b14 = b15;
                                str22 = str37;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            break;
                        case -4379043:
                            if (str43.equals("elevation")) {
                                b16 = ConstantPoolEntry.CP_NameAndType;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = b16;
                                str23 = str40;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            break;
                        case 37232917:
                            if (str43.equals("transitionPathRotate")) {
                                b16 = 13;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = b16;
                                str23 = str40;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            break;
                        case 92909918:
                            if (str43.equals("alpha")) {
                                b16 = 14;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = b16;
                                str23 = str40;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            break;
                        case 156108012:
                            if (str43.equals("waveOffset")) {
                                b16 = 15;
                                xVar4 = xVar11;
                                arrayList2 = arrayList4;
                                xVar5 = xVar9;
                                obj3 = obj4;
                                str18 = str36;
                                str19 = str35;
                                str20 = str39;
                                str21 = str38;
                                str22 = str37;
                                b14 = b16;
                                str23 = str40;
                            }
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            break;
                        default:
                            xVar4 = xVar11;
                            arrayList2 = arrayList4;
                            xVar5 = xVar9;
                            obj3 = obj4;
                            str18 = str36;
                            str19 = str35;
                            str20 = str39;
                            str21 = str38;
                            str22 = str37;
                            str23 = str40;
                            break;
                    }
                    switch (b14) {
                        case 0:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(5);
                            break;
                        case 1:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(6);
                            break;
                        case 2:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(9);
                            break;
                        case 3:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(10);
                            break;
                        case 4:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(11);
                            break;
                        case 5:
                            obj4 = obj3;
                            str36 = str18;
                            s.j jVar = new s.j();
                            jVar.f8733f = false;
                            gVar = jVar;
                            break;
                        case 6:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(7);
                            break;
                        case 7:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(8);
                            break;
                        case 8:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(0);
                            break;
                        case 9:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(2);
                            break;
                        case 10:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(3);
                            break;
                        case 11:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(4);
                            break;
                        case 12:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(1);
                            break;
                        case 13:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.i();
                            break;
                        case 14:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(0);
                            break;
                        case 15:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = new s.g(0);
                            break;
                        default:
                            obj4 = obj3;
                            str36 = str18;
                            gVar = null;
                            break;
                    }
                } else {
                    SparseArray sparseArray = new SparseArray();
                    String str45 = str43.split(",")[1];
                    it2 = it3;
                    int size2 = arrayList3.size();
                    hashSet3 = hashSet5;
                    int i22 = 0;
                    while (i22 < size2) {
                        Object obj6 = arrayList3.get(i22);
                        int i23 = i22 + 1;
                        int i24 = size2;
                        c cVar2 = (c) obj6;
                        HashMap map6 = cVar2.d;
                        if (map6 != null && (aVar3 = (androidx.constraintlayout.widget.a) map6.get(str45)) != null) {
                            sparseArray.append(cVar2.f9154a, aVar3);
                        }
                        size2 = i24;
                        i22 = i23;
                    }
                    s.h hVar = new s.h();
                    String str46 = str43.split(",")[1];
                    hVar.f8731f = sparseArray;
                    xVar4 = xVar11;
                    arrayList2 = arrayList4;
                    xVar5 = xVar9;
                    str19 = str35;
                    str20 = str39;
                    str21 = str38;
                    str22 = str37;
                    gVar = hVar;
                    str23 = str40;
                }
                if (gVar != null) {
                    gVar.f8737e = str43;
                    this.f9252y.put(str43, gVar);
                }
                str35 = str19;
                str40 = str23;
                str37 = str22;
                str38 = str21;
                str39 = str20;
                hashSet5 = hashSet3;
                xVar11 = xVar4;
                xVar9 = xVar5;
                arrayList4 = arrayList2;
                it3 = it2;
            }
            xVar = xVar11;
            arrayList = arrayList4;
            xVar2 = xVar9;
            hashSet = hashSet5;
            str = str35;
            str2 = str39;
            str3 = str38;
            str4 = str37;
            str5 = str40;
            if (arrayList3 != null) {
                int size3 = arrayList3.size();
                int i25 = 0;
                while (i25 < size3) {
                    Object obj7 = arrayList3.get(i25);
                    i25++;
                    c cVar3 = (c) obj7;
                    int i26 = size3;
                    if (cVar3 instanceof e) {
                        cVar3.a(this.f9252y);
                    }
                    size3 = i26;
                }
            }
            lVar2.a(this.f9252y, 0);
            lVar3.a(this.f9252y, 100);
            Iterator it4 = this.f9252y.keySet().iterator();
            while (it4.hasNext()) {
                String str47 = (String) it4.next();
                int iIntValue = (!map5.containsKey(str47) || (num = (Integer) map5.get(str47)) == null) ? 0 : num.intValue();
                Iterator it5 = it4;
                s.k kVar = (s.k) this.f9252y.get(str47);
                if (kVar != null) {
                    kVar.d(iIntValue);
                }
                it4 = it5;
            }
        }
        if (hashSet4.isEmpty()) {
            str6 = "CUSTOM,";
            str7 = str31;
            str8 = str36;
        } else {
            if (this.f9251x == null) {
                this.f9251x = new HashMap();
            }
            Iterator it6 = hashSet4.iterator();
            while (it6.hasNext()) {
                String str48 = (String) it6.next();
                if (!this.f9251x.containsKey(str48)) {
                    if (str48.startsWith(str41)) {
                        SparseArray sparseArray2 = new SparseArray();
                        it = it6;
                        String str49 = str48.split(str42)[1];
                        str15 = str41;
                        int size4 = arrayList3.size();
                        map = map5;
                        int i27 = 0;
                        while (i27 < size4) {
                            Object obj8 = arrayList3.get(i27);
                            int i28 = i27 + 1;
                            c cVar4 = (c) obj8;
                            int i29 = size4;
                            HashMap map7 = cVar4.d;
                            if (map7 != null && (aVar2 = (androidx.constraintlayout.widget.a) map7.get(str49)) != null) {
                                sparseArray2.append(cVar4.f9154a, aVar2);
                            }
                            size4 = i29;
                            i27 = i28;
                        }
                        s.m mVar2 = new s.m();
                        mVar2.f8741i = new SparseArray();
                        mVar2.f8739g = str48.split(str42)[1];
                        mVar2.f8740h = sparseArray2;
                        mVar = mVar2;
                        str16 = str31;
                        str17 = str36;
                    } else {
                        map = map5;
                        str15 = str41;
                        it = it6;
                        switch (str48.hashCode()) {
                            case -1249320806:
                                obj2 = obj4;
                                str16 = str31;
                                str17 = str36;
                                b12 = str48.equals(obj2) ? (byte) 0 : (byte) -1;
                                break;
                            case -1249320805:
                                str16 = str31;
                                str17 = str36;
                                if (str48.equals(str16)) {
                                    obj2 = obj4;
                                    b12 = 1;
                                } else {
                                    obj2 = obj4;
                                }
                                break;
                            case -1225497657:
                                str17 = str36;
                                obj2 = obj4;
                                if (str48.equals(str17)) {
                                    str16 = str31;
                                    b12 = 2;
                                } else {
                                    str16 = str31;
                                }
                                break;
                            case -1225497656:
                                if (str48.equals(str)) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 3;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -1225497655:
                                if (str48.equals("translationZ")) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 4;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -1001078227:
                                if (str48.equals(str2)) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 5;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -908189618:
                                if (str48.equals(str3)) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 6;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -908189617:
                                if (str48.equals(str4)) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 7;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -40300674:
                                if (str48.equals(str5)) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 8;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case -4379043:
                                if (str48.equals("elevation")) {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                    b12 = 9;
                                } else {
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                break;
                            case 37232917:
                                if (str48.equals("transitionPathRotate")) {
                                    b13 = 10;
                                    b12 = b13;
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                obj2 = obj4;
                                str16 = str31;
                                str17 = str36;
                                break;
                            case 92909918:
                                if (str48.equals("alpha")) {
                                    b13 = ConstantPoolEntry.CP_InterfaceMethodref;
                                    b12 = b13;
                                    obj2 = obj4;
                                    str16 = str31;
                                    str17 = str36;
                                }
                                obj2 = obj4;
                                str16 = str31;
                                str17 = str36;
                                break;
                            default:
                                obj2 = obj4;
                                str16 = str31;
                                str17 = str36;
                                break;
                        }
                        switch (b12) {
                            case 0:
                                lVar = new s.l(3);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 1:
                                lVar = new s.l(4);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 2:
                                lVar = new s.l(7);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 3:
                                lVar = new s.l(8);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 4:
                                lVar = new s.l(9);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 5:
                                s.o oVar = new s.o();
                                oVar.f8743g = false;
                                lVar = oVar;
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 6:
                                lVar = new s.l(5);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 7:
                                lVar = new s.l(6);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 8:
                                lVar = new s.l(2);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 9:
                                lVar = new s.l(1);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 10:
                                lVar = new s.n();
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            case 11:
                                lVar = new s.l(0);
                                obj4 = obj2;
                                lVar.f8747e = j;
                                pVar = lVar;
                                break;
                            default:
                                obj4 = obj2;
                                mVar = null;
                                break;
                        }
                        if (pVar != null) {
                            pVar.f8745b = str48;
                            this.f9251x.put(str48, pVar);
                        }
                        it6 = it;
                        str41 = str15;
                        str31 = str16;
                        str36 = str17;
                        map5 = map;
                        str42 = str42;
                    }
                    pVar = mVar;
                    if (pVar != null) {
                        pVar.f8745b = str48;
                        this.f9251x.put(str48, pVar);
                    }
                    it6 = it;
                    str41 = str15;
                    str31 = str16;
                    str36 = str17;
                    map5 = map;
                    str42 = str42;
                }
            }
            HashMap map8 = map5;
            str6 = str41;
            str7 = str31;
            str8 = str36;
            if (arrayList3 != null) {
                int size5 = arrayList3.size();
                int i30 = 0;
                while (i30 < size5) {
                    Object obj9 = arrayList3.get(i30);
                    i30++;
                }
            }
            Iterator it7 = this.f9251x.keySet().iterator();
            while (it7.hasNext()) {
                String str50 = (String) it7.next();
                HashMap map9 = map8;
                Iterator it8 = it7;
                ((s.p) this.f9251x.get(str50)).c(map9.containsKey(str50) ? ((Integer) map9.get(str50)).intValue() : 0);
                it7 = it8;
                map8 = map9;
            }
        }
        int size6 = arrayList.size();
        int i31 = size6 + 2;
        x[] xVarArr2 = new x[i31];
        xVarArr2[0] = xVar;
        xVarArr2[size6 + 1] = xVar2;
        if (arrayList.size() > 0) {
            xVarArr = xVarArr2;
            if (this.f9233e == -1) {
                this.f9233e = 0;
            }
        } else {
            xVarArr = xVarArr2;
        }
        int i32 = 1;
        int i33 = 0;
        for (int size7 = arrayList.size(); i33 < size7; size7 = size7) {
            Object obj10 = arrayList.get(i33);
            i33++;
            xVarArr[i32] = (x) obj10;
            i32++;
        }
        HashSet hashSet7 = new HashSet();
        Iterator it9 = xVar2.f9299n.keySet().iterator();
        while (it9.hasNext()) {
            String str51 = (String) it9.next();
            Iterator it10 = it9;
            x xVar12 = xVar;
            ArrayList arrayList5 = arrayList3;
            if (xVar12.f9299n.containsKey(str51)) {
                xVar3 = xVar12;
                hashSet2 = hashSet;
                if (!hashSet2.contains(str6 + str51)) {
                    hashSet7.add(str51);
                }
            } else {
                xVar3 = xVar12;
                hashSet2 = hashSet;
            }
            hashSet = hashSet2;
            arrayList3 = arrayList5;
            xVar = xVar3;
            it9 = it10;
        }
        ArrayList arrayList6 = arrayList3;
        String[] strArr = (String[]) hashSet7.toArray(new String[0]);
        this.f9245r = strArr;
        this.f9246s = new int[strArr.length];
        int i34 = 0;
        while (true) {
            String[] strArr2 = this.f9245r;
            if (i34 < strArr2.length) {
                String str52 = strArr2[i34];
                this.f9246s[i34] = 0;
                for (int i35 = 0; i35 < i31; i35++) {
                    if (xVarArr[i35].f9299n.containsKey(str52) && (aVar = (androidx.constraintlayout.widget.a) xVarArr[i35].f9299n.get(str52)) != null) {
                        int[] iArr = this.f9246s;
                        iArr[i34] = aVar.c() + iArr[i34];
                        i34++;
                    }
                }
                i34++;
            } else {
                boolean z10 = xVarArr[0].j != -1;
                int length = 18 + strArr2.length;
                boolean[] zArr = new boolean[length];
                int i36 = 1;
                while (i36 < i31) {
                    boolean z11 = z10;
                    x xVar13 = xVarArr[i36];
                    boolean[] zArr2 = zArr;
                    x xVar14 = xVarArr[i36 - 1];
                    int i37 = i36;
                    String str53 = str7;
                    boolean zB = x.b(xVar13.f9291e, xVar14.f9291e);
                    boolean zB2 = x.b(xVar13.f9292f, xVar14.f9292f);
                    zArr2[0] = zArr2[0] | x.b(xVar13.d, xVar14.d);
                    boolean z12 = zB | zB2 | z11;
                    zArr2[1] = zArr2[1] | z12;
                    zArr2[2] = zArr2[2] | z12;
                    zArr2[3] = zArr2[3] | x.b(xVar13.f9293g, xVar14.f9293g);
                    zArr2[4] = zArr2[4] | x.b(xVar13.f9294h, xVar14.f9294h);
                    i36 = i37 + 1;
                    z10 = z11;
                    zArr = zArr2;
                    str7 = str53;
                }
                String str54 = str7;
                boolean[] zArr3 = zArr;
                int i38 = 0;
                for (int i39 = 1; i39 < length; i39++) {
                    if (zArr3[i39]) {
                        i38++;
                    }
                }
                this.f9242o = new int[i38];
                int iMax = Math.max(2, i38);
                this.f9243p = new double[iMax];
                this.f9244q = new double[iMax];
                int i40 = 0;
                for (int i41 = 1; i41 < length; i41++) {
                    if (zArr3[i41]) {
                        this.f9242o[i40] = i41;
                        i40++;
                    }
                }
                int[] iArr2 = {i31, this.f9242o.length};
                Class cls = Double.TYPE;
                double[][] dArr = (double[][]) Array.newInstance((Class<?>) cls, iArr2);
                double[] dArr2 = new double[i31];
                int i42 = 0;
                while (i42 < i31) {
                    x xVar15 = xVarArr[i42];
                    double[] dArr3 = dArr[i42];
                    int i43 = i42;
                    int[] iArr3 = this.f9242o;
                    String str55 = str8;
                    float[] fArr = {xVar15.d, xVar15.f9291e, xVar15.f9292f, xVar15.f9293g, xVar15.f9294h, xVar15.f9295i};
                    int i44 = 0;
                    int i45 = 0;
                    while (i44 < iArr3.length) {
                        int i46 = iArr3[i44];
                        int[] iArr4 = iArr3;
                        if (i46 < 6) {
                            dArr3[i45] = fArr[i46];
                            i45++;
                        }
                        i44++;
                        iArr3 = iArr4;
                    }
                    dArr2[i43] = xVarArr[i43].f9290c;
                    i42 = i43 + 1;
                    str8 = str55;
                }
                String str56 = str8;
                int i47 = 0;
                while (true) {
                    int[] iArr5 = this.f9242o;
                    if (i47 < iArr5.length) {
                        if (iArr5[i47] < 6) {
                            i11 = i47;
                            String strQ = a0.c.q(new StringBuilder(), x.f9287r[this.f9242o[i11]], " [");
                            for (int i48 = 0; i48 < i31; i48++) {
                                StringBuilder sbA = n.f.a(strQ);
                                sbA.append(dArr[i48][i11]);
                                strQ = sbA.toString();
                            }
                        } else {
                            i11 = i47;
                        }
                        i47 = i11 + 1;
                    } else {
                        this.j = new pa.e[this.f9245r.length + 1];
                        int i49 = 0;
                        while (true) {
                            String[] strArr3 = this.f9245r;
                            if (i49 >= strArr3.length) {
                                String str57 = str;
                                String str58 = str3;
                                String str59 = str34;
                                String str60 = str2;
                                this.j[0] = pa.e.i(this.f9233e, dArr2, dArr);
                                byte b17 = -1;
                                if (xVarArr[0].j != -1) {
                                    int[] iArr6 = new int[i31];
                                    double[] dArr4 = new double[i31];
                                    double[][] dArr5 = (double[][]) Array.newInstance((Class<?>) cls, i31, 2);
                                    for (int i50 = 0; i50 < i31; i50++) {
                                        x xVar16 = xVarArr[i50];
                                        iArr6[i50] = xVar16.j;
                                        dArr4[i50] = xVar16.f9290c;
                                        double[] dArr6 = dArr5[i50];
                                        dArr6[0] = xVar16.f9291e;
                                        dArr6[1] = xVar16.f9292f;
                                    }
                                    this.f9238k = new o.b(iArr6, dArr4, dArr5);
                                }
                                this.f9253z = new HashMap();
                                if (arrayList6 != null) {
                                    for (String str61 : hashSet6) {
                                        if (str61.startsWith("CUSTOM")) {
                                            s.c cVar5 = new s.c();
                                            cVar5.d = new float[1];
                                            bVar2 = cVar5;
                                            str9 = str59;
                                            obj = obj4;
                                            str10 = str54;
                                            str11 = str56;
                                            str12 = str57;
                                            str13 = str60;
                                            str14 = str58;
                                        } else {
                                            switch (str61.hashCode()) {
                                                case -1249320806:
                                                    str9 = str59;
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    b10 = str61.equals(obj) ? (byte) 0 : b17;
                                                    break;
                                                case -1249320805:
                                                    str9 = str59;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    if (str61.equals(str10)) {
                                                        obj = obj4;
                                                        b10 = 1;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                    }
                                                    break;
                                                case -1225497657:
                                                    str9 = str59;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    if (str61.equals(str11)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        b10 = 2;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                    }
                                                    break;
                                                case -1225497656:
                                                    str9 = str59;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    if (str61.equals(str12)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        b10 = 3;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                    }
                                                    break;
                                                case -1225497655:
                                                    str9 = str59;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    if (str61.equals("translationZ")) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        b10 = 4;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                    }
                                                    break;
                                                case -1001078227:
                                                    str9 = str59;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    if (str61.equals(str13)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        b10 = 5;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                    }
                                                    break;
                                                case -908189618:
                                                    str9 = str59;
                                                    str14 = str58;
                                                    if (str61.equals(str14)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        b10 = 6;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                    }
                                                    break;
                                                case -908189617:
                                                    str9 = str59;
                                                    if (str61.equals(str4)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                        b10 = 7;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                    }
                                                    break;
                                                case -797520672:
                                                    str9 = str59;
                                                    if (str61.equals("waveVariesBy")) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                        b10 = 8;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                    }
                                                    break;
                                                case -40300674:
                                                    str9 = str59;
                                                    if (str61.equals(str5)) {
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                        b10 = 9;
                                                    } else {
                                                        b10 = b17;
                                                        obj = obj4;
                                                        str10 = str54;
                                                        str11 = str56;
                                                        str12 = str57;
                                                        str13 = str60;
                                                        str14 = str58;
                                                    }
                                                    break;
                                                case -4379043:
                                                    str9 = str59;
                                                    if (str61.equals(str9)) {
                                                        b10 = 10;
                                                    } else {
                                                        b10 = b17;
                                                    }
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    break;
                                                case 37232917:
                                                    if (str61.equals("transitionPathRotate")) {
                                                        b11 = ConstantPoolEntry.CP_InterfaceMethodref;
                                                        b10 = b11;
                                                    } else {
                                                        b10 = b17;
                                                    }
                                                    str9 = str59;
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    break;
                                                case 92909918:
                                                    if (str61.equals("alpha")) {
                                                        b11 = ConstantPoolEntry.CP_NameAndType;
                                                        b10 = b11;
                                                    } else {
                                                        b10 = b17;
                                                    }
                                                    str9 = str59;
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    break;
                                                case 156108012:
                                                    if (str61.equals("waveOffset")) {
                                                        b11 = 13;
                                                        b10 = b11;
                                                    } else {
                                                        b10 = b17;
                                                    }
                                                    str9 = str59;
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    break;
                                                default:
                                                    b10 = b17;
                                                    str9 = str59;
                                                    obj = obj4;
                                                    str10 = str54;
                                                    str11 = str56;
                                                    str12 = str57;
                                                    str13 = str60;
                                                    str14 = str58;
                                                    break;
                                            }
                                            switch (b10) {
                                                case 0:
                                                    bVar3 = new s.b(3);
                                                    break;
                                                case 1:
                                                    bVar2 = new s.b(4);
                                                    break;
                                                case 2:
                                                    bVar2 = new s.b(7);
                                                    break;
                                                case 3:
                                                    bVar2 = new s.b(8);
                                                    break;
                                                case 4:
                                                    bVar2 = new s.b(9);
                                                    break;
                                                case 5:
                                                    s.e eVar = new s.e();
                                                    eVar.d = false;
                                                    bVar2 = eVar;
                                                    break;
                                                case 6:
                                                    bVar2 = new s.b(5);
                                                    break;
                                                case 7:
                                                    bVar2 = new s.b(6);
                                                    break;
                                                case 8:
                                                    bVar2 = new s.b(0);
                                                    break;
                                                case 9:
                                                    bVar2 = new s.b(2);
                                                    break;
                                                case 10:
                                                    bVar2 = new s.b(1);
                                                    break;
                                                case 11:
                                                    bVar2 = new s.d();
                                                    break;
                                                case 12:
                                                    bVar = new s.b(0);
                                                    bVar2 = bVar;
                                                    break;
                                                case 13:
                                                    bVar = new s.b(0);
                                                    bVar2 = bVar;
                                                    break;
                                                default:
                                                    bVar2 = null;
                                                    break;
                                            }
                                            if (bVar3 == null) {
                                                bVar3.f8728b = str61;
                                                this.f9253z.put(str61, bVar3);
                                            }
                                            str59 = str9;
                                            str57 = str12;
                                            str54 = str10;
                                            str58 = str14;
                                            obj4 = obj;
                                            str56 = str11;
                                            str60 = str13;
                                            b17 = -1;
                                        }
                                        bVar3 = bVar2;
                                        if (bVar3 == null) {
                                            bVar3.f8728b = str61;
                                            this.f9253z.put(str61, bVar3);
                                        }
                                        str59 = str9;
                                        str57 = str12;
                                        str54 = str10;
                                        str58 = str14;
                                        obj4 = obj;
                                        str56 = str11;
                                        str60 = str13;
                                        b17 = -1;
                                    }
                                    int size8 = arrayList6.size();
                                    int i51 = 0;
                                    while (i51 < size8) {
                                        ArrayList arrayList7 = arrayList6;
                                        Object obj11 = arrayList7.get(i51);
                                        i51++;
                                        arrayList6 = arrayList7;
                                    }
                                    Iterator it11 = this.f9253z.values().iterator();
                                    while (it11.hasNext()) {
                                        ((s.f) it11.next()).d();
                                    }
                                    return;
                                }
                                return;
                            }
                            String str62 = strArr3[i49];
                            String str63 = str;
                            int i52 = i49;
                            String str64 = str2;
                            double[] dArr7 = null;
                            int i53 = 0;
                            int i54 = 0;
                            double[][] dArr8 = null;
                            while (i54 < i31) {
                                int i55 = i54;
                                if (xVarArr[i55].f9299n.containsKey(str62)) {
                                    if (dArr8 == null) {
                                        double[] dArr9 = new double[i31];
                                        androidx.constraintlayout.widget.a aVar4 = (androidx.constraintlayout.widget.a) xVarArr[i55].f9299n.get(str62);
                                        dArr8 = (double[][]) Array.newInstance((Class<?>) cls, i31, aVar4 == null ? 0 : aVar4.c());
                                        dArr7 = dArr9;
                                    }
                                    x xVar17 = xVarArr[i55];
                                    double[] dArr10 = dArr7;
                                    dArr10[i53] = xVar17.f9290c;
                                    double[] dArr11 = dArr8[i53];
                                    androidx.constraintlayout.widget.a aVar5 = (androidx.constraintlayout.widget.a) xVar17.f9299n.get(str62);
                                    if (aVar5 != null) {
                                        if (aVar5.c() == 1) {
                                            dArr11[0] = aVar5.a();
                                        } else {
                                            int iC = aVar5.c();
                                            float[] fArr2 = new float[iC];
                                            aVar5.b(fArr2);
                                            int i56 = 0;
                                            int i57 = 0;
                                            while (i56 < iC) {
                                                double[] dArr12 = dArr11;
                                                dArr12[i57] = fArr2[i56];
                                                i56++;
                                                dArr11 = dArr12;
                                                iC = iC;
                                                i57++;
                                            }
                                        }
                                    }
                                    i53++;
                                    dArr7 = dArr10;
                                }
                                i54 = i55 + 1;
                                str34 = str34;
                                str3 = str3;
                            }
                            String str65 = str3;
                            double[] dArrCopyOf = Arrays.copyOf(dArr7, i53);
                            double[][] dArr13 = (double[][]) Arrays.copyOf(dArr8, i53);
                            i49 = i52 + 1;
                            this.j[i49] = pa.e.i(this.f9233e, dArrCopyOf, dArr13);
                            str34 = str34;
                            str = str63;
                            str2 = str64;
                            str3 = str65;
                        }
                    }
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(" start: x: ");
        x xVar = this.f9234f;
        sb.append(xVar.f9291e);
        sb.append(" y: ");
        sb.append(xVar.f9292f);
        sb.append(" end: x: ");
        x xVar2 = this.f9235g;
        sb.append(xVar2.f9291e);
        sb.append(" y: ");
        sb.append(xVar2.f9292f);
        return sb.toString();
    }
}
