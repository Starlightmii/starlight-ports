package pa;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.j2;
import androidx.recyclerview.widget.a1;
import androidx.recyclerview.widget.p1;
import ja.l;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import ka.p;
import ka.r;
import w6.w;
import x1.b0;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {
    public static String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb.append(String.format("%02x", Byte.valueOf(b10)));
        }
        return sb.toString();
    }

    public static final void b(qa.b bVar, Object obj) {
        boolean zIsInstance;
        String str;
        ka.i.e(bVar, "<this>");
        Class cls = ((ka.e) bVar).f6741a;
        ka.i.e(cls, "jClass");
        Map map = ka.e.f6739b;
        ka.i.c(map, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            zIsInstance = r.c(num.intValue(), obj);
        } else {
            zIsInstance = (cls.isPrimitive() ? d.g(p.a(cls)) : cls).isInstance(obj);
        }
        if (zIsInstance) {
            ka.i.c(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
            return;
        }
        StringBuilder sb = new StringBuilder("Value cannot be cast to ");
        String canonicalName = null;
        if (!cls.isAnonymousClass() && !cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            HashMap map2 = ka.e.f6740c;
            if (zIsArray) {
                Class<?> componentType = cls.getComponentType();
                if (componentType.isPrimitive() && (str = (String) map2.get(componentType.getName())) != null) {
                    canonicalName = str.concat("Array");
                }
                if (canonicalName == null) {
                    canonicalName = "kotlin.Array";
                }
            } else {
                canonicalName = (String) map2.get(cls.getName());
                if (canonicalName == null) {
                    canonicalName = cls.getCanonicalName();
                }
            }
        }
        sb.append(canonicalName);
        throw new ClassCastException(sb.toString());
    }

    public static int c(int i7, int i10) {
        return a0.d.f(i7, (Color.alpha(i7) * i10) / 255);
    }

    public static int d(p1 p1Var, androidx.emoji2.text.f fVar, View view, View view2, a1 a1Var, boolean z10) {
        if (a1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(a1.J(view) - a1.J(view2)) + 1;
        }
        return Math.min(fVar.l(), fVar.b(view2) - fVar.e(view));
    }

    public static int e(p1 p1Var, androidx.emoji2.text.f fVar, View view, View view2, a1 a1Var, boolean z10, boolean z11) {
        if (a1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (p1Var.b() - Math.max(a1.J(view), a1.J(view2))) - 1) : Math.max(0, Math.min(a1.J(view), a1.J(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(fVar.b(view2) - fVar.e(view)) / (Math.abs(a1.J(view) - a1.J(view2)) + 1))) + (fVar.k() - fVar.e(view)));
        }
        return iMax;
    }

    public static int f(p1 p1Var, androidx.emoji2.text.f fVar, View view, View view2, a1 a1Var, boolean z10) {
        if (a1Var.v() == 0 || p1Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return p1Var.b();
        }
        return (int) (((fVar.b(view2) - fVar.e(view)) / (Math.abs(a1.J(view) - a1.J(view2)) + 1)) * p1Var.b());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static long[] g(Serializable serializable) {
        if (!(serializable instanceof int[])) {
            if (serializable instanceof long[]) {
                return (long[]) serializable;
            }
            return null;
        }
        int[] iArr = (int[]) serializable;
        long[] jArr = new long[iArr.length];
        for (int i7 = 0; i7 < iArr.length; i7++) {
            jArr[i7] = iArr[i7];
        }
        return jArr;
    }

    public static final void h(int i7, int i10) {
        if (i7 <= i10) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i7 + ") is greater than size (" + i10 + ").");
    }

    public static e i(int i7, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i7 = 2;
        }
        if (i7 == 0) {
            return new o.h(dArr, dArr2);
        }
        if (i7 == 2) {
            double d = dArr[0];
            double[] dArr3 = dArr2[0];
            o.c cVar = new o.c();
            cVar.f7387a = d;
            cVar.f7388b = dArr3;
            return cVar;
        }
        o.g gVar = new o.g();
        int length = dArr2[0].length;
        gVar.f7406c = new double[length];
        gVar.f7404a = dArr;
        gVar.f7405b = dArr2;
        if (length > 2) {
            double d2 = 0.0d;
            int i10 = 0;
            while (true) {
                double d9 = d2;
                if (i10 >= dArr.length) {
                    break;
                }
                double d10 = dArr2[i10][0];
                if (i10 > 0) {
                    Math.hypot(d10 - d2, d10 - d9);
                }
                i10++;
                d2 = d10;
            }
        }
        return gVar;
    }

    public static int j(Context context, int i7, int i10) {
        TypedValue typedValueZ = b0.z(context, i7);
        return typedValueZ != null ? typedValueZ.data : i10;
    }

    public static int k(View view, int i7) {
        return b0.A(i7, view.getContext(), view.getClass().getCanonicalName());
    }

    public static float m(int i7, int i10, boolean z10, l lVar) {
        int i11 = i7 * i10;
        a4.a aVar = z10 ? new a4.a(120, 120, 0.1f, 0.2f, 0.2f, 0.363f, 0.2f, 0.23f, 0.2f) : new a4.a(120, 120, 0.1f, 0.197f, 0.1f, 0.18f, 0.1f, 0.28f, 0.18f);
        a4.a aVar2 = z10 ? new a4.a(280, 120, 0.1f, 0.2f, 0.1f, 0.28f, 0.1f, 0.193f, 0.23f) : new a4.a(280, 120, 0.1f, 0.21f, 0.1f, 0.219f, 0.1f, 0.46f, 0.234f);
        a4.a aVar3 = z10 ? new a4.a(200, 300, 0.1f, 0.217f, 0.1f, 0.391f, 0.1f, 0.22f, 0.25f) : new a4.a(200, 300, 0.1f, 0.235f, 0.1f, 0.22f, 0.1f, 0.33f, 0.199f);
        a4.a aVar4 = z10 ? new a4.a(350, 350, 0.2f, 0.279f, 0.1f, 0.42f, 0.1f, 0.288f, 0.3f) : new a4.a(350, 350, 0.1f, 0.35f, 0.1f, 0.338f, 0.1f, 0.53f, 0.323f);
        if (i11 <= aVar.a()) {
            return ((Number) lVar.invoke(aVar)).floatValue();
        }
        if (i11 >= aVar4.a()) {
            return ((Number) lVar.invoke(aVar4)).floatValue();
        }
        if (i7 >= i10) {
            return i11 <= aVar2.a() ? y(i11, aVar.a(), aVar2.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar2)).floatValue()) : y(i11, aVar2.a(), aVar4.a(), ((Number) lVar.invoke(aVar2)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
        }
        return i11 <= aVar3.a() ? y(i11, aVar.a(), aVar3.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar3)).floatValue()) : y(i11, aVar3.a(), aVar4.a(), ((Number) lVar.invoke(aVar3)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
    }

    public static Drawable n(Context context, int i7) {
        return j2.b().c(context, i7);
    }

    public static float o(int i7, int i10, boolean z10, l lVar) {
        int i11 = i7 * i10;
        a4.a aVar = z10 ? new a4.a(120, 120, 0.2f, 0.339f, 0.1f, 0.14f, 0.1f, 0.275f, 0.2f) : new a4.a(120, 120, 0.2f, 0.34f, 0.2f, 0.334f, 0.1f, 0.28f, 0.2f);
        a4.a aVar2 = z10 ? new a4.a(280, 120, 0.2f, 0.46f, 0.1f, 0.23f, 0.1f, 0.36f, 0.2f) : new a4.a(280, 120, 0.2f, 0.436f, 0.1f, 0.33f, 0.1f, 0.15f, 0.2f);
        a4.a aVar3 = z10 ? new a4.a(200, 300, 0.2f, 0.48f, 0.1f, 0.23f, 0.1f, 0.4f, 0.2f) : new a4.a(200, 300, 0.2f, 0.512f, 0.1f, 0.399f, 0.1f, 0.17f, 0.315f);
        a4.a aVar4 = z10 ? new a4.a(350, 350, 0.2f, 0.533f, 0.1f, 0.32f, 0.1f, 0.437f, 0.25f) : new a4.a(350, 350, 0.2f, 0.47f, 0.1f, 0.37f, 0.1f, 0.14f, 0.28f);
        if (i11 <= aVar.a()) {
            return ((Number) lVar.invoke(aVar)).floatValue();
        }
        if (i11 >= aVar4.a()) {
            return ((Number) lVar.invoke(aVar4)).floatValue();
        }
        if (i7 >= i10) {
            return i11 <= aVar2.a() ? y(i11, aVar.a(), aVar2.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar2)).floatValue()) : y(i11, aVar2.a(), aVar4.a(), ((Number) lVar.invoke(aVar2)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
        }
        return i11 <= aVar3.a() ? y(i11, aVar.a(), aVar3.a(), ((Number) lVar.invoke(aVar)).floatValue(), ((Number) lVar.invoke(aVar3)).floatValue()) : y(i11, aVar3.a(), aVar4.a(), ((Number) lVar.invoke(aVar3)).floatValue(), ((Number) lVar.invoke(aVar4)).floatValue());
    }

    public static final int s(int i7, int i10, int i11) {
        if (i11 > 0) {
            if (i7 < i10) {
                int i12 = i10 % i11;
                if (i12 < 0) {
                    i12 += i11;
                }
                int i13 = i7 % i11;
                if (i13 < 0) {
                    i13 += i11;
                }
                int i14 = (i12 - i13) % i11;
                if (i14 < 0) {
                    i14 += i11;
                }
                return i10 - i14;
            }
        } else {
            if (i11 >= 0) {
                throw new IllegalArgumentException("Step is zero.");
            }
            if (i7 > i10) {
                int i15 = -i11;
                int i16 = i7 % i15;
                if (i16 < 0) {
                    i16 += i15;
                }
                int i17 = i10 % i15;
                if (i17 < 0) {
                    i17 += i15;
                }
                int i18 = (i16 - i17) % i15;
                if (i18 < 0) {
                    i18 += i15;
                }
                return i18 + i10;
            }
        }
        return i10;
    }

    public static boolean w(int i7) {
        if (i7 == 0) {
            return false;
        }
        ThreadLocal threadLocal = a0.d.f8a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i7);
        int iGreen = Color.green(i7);
        int iBlue = Color.blue(i7);
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = ((double) iRed) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) iGreen) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d9 = ((double) iBlue) / 255.0d;
        double dPow3 = d9 < 0.04045d ? d9 / 12.92d : Math.pow((d9 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d10 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d10;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d10 / 100.0d > 0.5d;
    }

    public static int x(int i7, int i10, float f2) {
        return a0.d.c(a0.d.f(i10, Math.round(Color.alpha(i10) * f2)), i7);
    }

    public static float y(int i7, int i10, int i11, float f2, float f10) {
        return i11 == i10 ? f2 : okio.a.c(f10, f2, (i7 - i10) / (i11 - i10), f2);
    }

    public abstract void l(w wVar, float f2, float f10);

    public abstract double p(double d);

    public abstract void q(double d, float[] fArr);

    public abstract void r(double[] dArr, double d);

    public abstract double t(double d);

    public abstract void u(double[] dArr, double d);

    public abstract double[] v();
}
