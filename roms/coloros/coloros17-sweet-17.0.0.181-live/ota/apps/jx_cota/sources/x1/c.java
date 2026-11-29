package x1;

import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.sql.Clob;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;
import okhttp3.HttpUrl;
import org.apache.commons.io.IOUtils;

/* JADX INFO: loaded from: classes.dex */
public final class c implements f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Class f10244c = null;
    public static volatile boolean d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile Method f10245e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static volatile Method f10246f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10256a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f10243b = new c(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final c f10247g = new c(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final c f10248h = new c(2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final c f10249i = new c(3);
    public static final c j = new c(4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final c f10250k = new c(5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c f10251l = new c(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final c f10252m = new c(7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final c f10253n = new c(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final c f10254o = new c(9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final c f10255p = new c(10);

    public /* synthetic */ c(int i7) {
        this.f10256a = i7;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0345 A[Catch: all -> 0x0361, TRY_LEAVE, TryCatch #0 {all -> 0x0361, blocks: (B:193:0x0339, B:197:0x0345), top: B:353:0x0339 }] */
    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) throws Throwable {
        i0 i0Var;
        int i10;
        int i11;
        k0 k0Var;
        x xVar2 = xVar;
        Type type2 = null;
        int i12 = 93;
        int i13 = 44;
        int i14 = 0;
        boolean z10 = true;
        switch (this.f10256a) {
            case 0:
                n0 n0Var = xVar2.j;
                if (obj instanceof LongAdder) {
                    n0Var.G('{', "value", ((LongAdder) obj).longValue());
                    n0Var.write(125);
                    return;
                } else {
                    if (obj instanceof DoubleAdder) {
                        double dDoubleValue = ((DoubleAdder) obj).doubleValue();
                        n0Var.write(123);
                        n0Var.F("value");
                        n0Var.E(dDoubleValue, false);
                        n0Var.write(125);
                        return;
                    }
                    return;
                }
            case 1:
                Class<?>[] interfaces = obj.getClass().getInterfaces();
                if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
                    Class<?> cls = interfaces[0];
                    if (f10244c == null && !d) {
                        try {
                            f10244c = Class.forName("sun.reflect.annotation.AnnotationType");
                        } catch (Throwable th) {
                            d = true;
                            throw new s1.d("not support Type Annotation.", th);
                        }
                    }
                    if (f10244c == null) {
                        throw new s1.d("not support Type Annotation.");
                    }
                    if (f10245e == null && !d) {
                        try {
                            f10245e = f10244c.getMethod("getInstance", Class.class);
                        } catch (Throwable th2) {
                            d = true;
                            throw new s1.d("not support Type Annotation.", th2);
                        }
                    }
                    if (f10246f == null && !d) {
                        try {
                            f10246f = f10244c.getMethod("members", null);
                        } catch (Throwable th3) {
                            d = true;
                            throw new s1.d("not support Type Annotation.", th3);
                        }
                    }
                    if (f10245e == null || d) {
                        throw new s1.d("not support Type Annotation.");
                    }
                    try {
                        try {
                            Map map = (Map) f10246f.invoke(f10245e.invoke(null, cls), null);
                            s1.e eVar = new s1.e(map.size(), false);
                            Object objInvoke = null;
                            for (Map.Entry entry : map.entrySet()) {
                                try {
                                    objInvoke = ((Method) entry.getValue()).invoke(obj, null);
                                } catch (IllegalAccessException | InvocationTargetException unused) {
                                }
                                eVar.f8783i.put((String) entry.getKey(), s1.a.g(objInvoke, k0.f10289h));
                            }
                            xVar2.m(eVar);
                            return;
                        } catch (Throwable th4) {
                            d = true;
                            throw new s1.d("not support Type Annotation.", th4);
                        }
                    } catch (Throwable th5) {
                        d = true;
                        throw new s1.d("not support Type Annotation.", th5);
                    }
                    break;
                    break;
                }
                return;
            case 2:
                if (obj == null) {
                    xVar2.j.P(o0.WriteNullStringAsEmpty);
                    return;
                } else {
                    xVar2.n(obj.toString());
                    return;
                }
            case 3:
                try {
                    if (obj == null) {
                        xVar2.o();
                        return;
                    }
                    Reader characterStream = ((Clob) obj).getCharacterStream();
                    StringBuilder sb = new StringBuilder();
                    try {
                        char[] cArr = new char[2048];
                        while (true) {
                            int i15 = characterStream.read(cArr, 0, 2048);
                            if (i15 < 0) {
                                String string = sb.toString();
                                characterStream.close();
                                xVar2.n(string);
                                return;
                            }
                            sb.append(cArr, 0, i15);
                        }
                    } catch (Exception e10) {
                        throw new s1.d("read string from reader error", e10);
                    }
                } catch (SQLException e11) {
                    throw new IOException("write clob error", e11);
                }
                break;
            case 4:
                n0 n0Var2 = xVar2.j;
                if (obj == null) {
                    n0Var2.P(o0.WriteNullListAsEmpty);
                    return;
                }
                if (n0Var2.o(o0.WriteClassName) && (type instanceof ParameterizedType)) {
                    type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
                }
                Type type3 = type2;
                Enumeration enumeration = (Enumeration) obj;
                i0 i0Var2 = xVar2.f10378n;
                xVar2.l(i0Var2, obj, obj2, 0);
                try {
                    n0Var2.write(91);
                    int i16 = 0;
                    while (enumeration.hasMoreElements()) {
                        Object objNextElement = enumeration.nextElement();
                        int i17 = i16 + 1;
                        if (i16 != 0) {
                            n0Var2.write(44);
                        }
                        if (objNextElement == null) {
                            n0Var2.N();
                        } else {
                            xVar2.f10374i.e(objNextElement.getClass()).a(xVar2, objNextElement, Integer.valueOf(i16), type3, 0);
                        }
                        i16 = i17;
                    }
                    n0Var2.write(93);
                    return;
                } finally {
                    xVar2.f10378n = i0Var2;
                }
            case 5:
                n0 n0Var3 = xVar2.j;
                if (obj == null) {
                    n0Var3.N();
                    return;
                } else {
                    n0Var3.write(((s1.c) obj).a());
                    return;
                }
            case 6:
                n0 n0Var4 = xVar2.j;
                c0 c0Var = c0.f10257i;
                try {
                    Field declaredField = obj.getClass().getDeclaredField("map");
                    if (Modifier.isPrivate(declaredField.getModifiers())) {
                        declaredField.setAccessible(true);
                    }
                    c0Var.g(xVar2, declaredField.get(obj), obj2, type, i7, false);
                    return;
                } catch (Exception unused2) {
                    n0Var4.N();
                    return;
                }
            case 7:
                w wVar = (w) obj;
                if (wVar == null) {
                    xVar2.o();
                    return;
                }
                s1.f fVar = (s1.f) wVar;
                n0 n0Var5 = xVar2.j;
                int i18 = o0.BrowserSecure.f10352a;
                if ((i7 & i18) != 0 || n0Var5.n(i18)) {
                    n0Var5.write("/**/");
                }
                n0Var5.write(fVar.f8786a);
                n0Var5.write(40);
                int i19 = 0;
                while (true) {
                    ArrayList arrayList = fVar.f8787b;
                    if (i19 >= arrayList.size()) {
                        n0Var5.write(41);
                        return;
                    }
                    if (i19 != 0) {
                        n0Var5.write(44);
                    }
                    xVar2.m(arrayList.get(i19));
                    i19++;
                }
                break;
            case 8:
                n0 n0Var6 = xVar2.j;
                o0 o0Var = o0.WriteClassName;
                boolean z11 = n0Var6.o(o0Var) || (i7 & o0Var.f10352a) != 0;
                Type typeD = z11 ? b2.q.D(type) : null;
                n0 n0Var7 = xVar2.j;
                if (obj == null) {
                    n0Var7.P(o0.WriteNullListAsEmpty);
                    return;
                }
                List list = (List) obj;
                if (list.size() == 0) {
                    n0Var7.b(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    return;
                }
                i0 i0Var3 = xVar2.f10378n;
                xVar2.l(i0Var3, obj, obj2, 0);
                try {
                    boolean zO = n0Var7.o(o0.PrettyFormat);
                    k0 k0Var2 = xVar2.f10374i;
                    if (zO) {
                        n0Var7.write(91);
                        xVar2.f10375k++;
                        int i20 = 0;
                        for (Object obj3 : list) {
                            if (i20 != 0) {
                                n0Var7.write(44);
                            }
                            xVar2.k();
                            if (obj3 == null) {
                                k0Var = k0Var2;
                                n0Var7.N();
                            } else if (xVar2.g(obj3)) {
                                xVar2.p(obj3);
                                k0Var = k0Var2;
                            } else {
                                f0 f0VarE = k0Var2.e(obj3.getClass());
                                xVar2.f10378n = new i0(i0Var3, obj, obj2, 0);
                                k0Var = k0Var2;
                                f0VarE.a(xVar2, obj3, Integer.valueOf(i20), typeD, i7);
                            }
                            i20++;
                            k0Var2 = k0Var;
                            z10 = z10;
                        }
                        xVar2.f10375k--;
                        xVar2.k();
                        n0Var7.write(93);
                        xVar2.f10378n = i0Var3;
                        return;
                    }
                    n0Var7.write(91);
                    int size = list.size();
                    int i21 = 0;
                    while (i21 < size) {
                        int i22 = i21;
                        Object obj4 = list.get(i22);
                        if (i22 != 0) {
                            n0Var7.write(i13);
                        }
                        try {
                            if (obj4 == null) {
                                n0Var7.b("null");
                            } else {
                                Class<?> cls2 = obj4.getClass();
                                if (cls2 == Integer.class) {
                                    n0Var7.L(((Integer) obj4).intValue());
                                } else {
                                    if (cls2 != Long.class) {
                                        if ((o0.DisableCircularReferenceDetect.f10352a & i7) != 0) {
                                            i11 = i22;
                                            i10 = size;
                                            k0Var2.e(obj4.getClass()).a(xVar2, obj4, Integer.valueOf(i22), typeD, i7);
                                        } else {
                                            i10 = size;
                                            i11 = i22;
                                            if (!n0Var7.f10321g) {
                                                xVar2.f10378n = new i0(i0Var3, obj, obj2, i14);
                                            }
                                            if (xVar2.g(obj4)) {
                                                xVar2.p(obj4);
                                            } else {
                                                f0 f0VarE2 = k0Var2.e(obj4.getClass());
                                                if ((o0.WriteClassName.f10352a & i7) != 0) {
                                                    try {
                                                        if (f0VarE2 instanceof y) {
                                                            i0Var = i0Var3;
                                                            try {
                                                                ((y) f0VarE2).m(xVar2, obj4, Integer.valueOf(i11), typeD, i7, false);
                                                                xVar2 = xVar;
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                xVar2 = xVar;
                                                                xVar2.f10378n = i0Var;
                                                                throw th;
                                                            }
                                                        } else {
                                                            i0Var = i0Var3;
                                                            xVar2 = xVar;
                                                            f0VarE2.a(xVar2, obj4, Integer.valueOf(i11), typeD, i7);
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        i0Var = i0Var3;
                                                    }
                                                } else {
                                                    i0Var = i0Var3;
                                                    xVar2 = xVar;
                                                    f0VarE2.a(xVar2, obj4, Integer.valueOf(i11), typeD, i7);
                                                }
                                            }
                                        }
                                        i0Var = i0Var3;
                                        break;
                                    } else {
                                        long jLongValue = ((Long) obj4).longValue();
                                        if (z11) {
                                            n0Var7.M(jLongValue);
                                            n0Var7.write(76);
                                        } else {
                                            n0Var7.M(jLongValue);
                                        }
                                    }
                                    i21 = i11 + 1;
                                    size = i10;
                                    i0Var3 = i0Var;
                                    i14 = i14;
                                    i12 = 93;
                                    i13 = 44;
                                }
                            }
                            i21 = i11 + 1;
                            size = i10;
                            i0Var3 = i0Var;
                            i14 = i14;
                            i12 = 93;
                            i13 = 44;
                        } catch (Throwable th8) {
                            th = th8;
                            xVar2.f10378n = i0Var;
                            throw th;
                        }
                        i10 = size;
                        i11 = i22;
                        i0Var = i0Var3;
                    }
                    i0Var = i0Var3;
                    n0Var7.write(i12);
                    xVar2.f10378n = i0Var;
                    return;
                } catch (Throwable th9) {
                    th = th9;
                    i0Var = i0Var3;
                }
                break;
            case 9:
                n0 n0Var8 = xVar2.j;
                if (obj == null) {
                    n0Var8.P(o0.WriteNullListAsEmpty);
                    return;
                }
                if (obj instanceof int[]) {
                    int[] iArr = (int[]) obj;
                    n0Var8.write(91);
                    while (i14 < iArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        n0Var8.L(iArr[i14]);
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof short[]) {
                    short[] sArr = (short[]) obj;
                    n0Var8.write(91);
                    while (i14 < sArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        n0Var8.L(sArr[i14]);
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof long[]) {
                    long[] jArr = (long[]) obj;
                    n0Var8.write(91);
                    while (i14 < jArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        n0Var8.M(jArr[i14]);
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof boolean[]) {
                    boolean[] zArr = (boolean[]) obj;
                    n0Var8.write(91);
                    while (i14 < zArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        if (zArr[i14]) {
                            n0Var8.write("true");
                        } else {
                            n0Var8.write("false");
                        }
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof float[]) {
                    float[] fArr = (float[]) obj;
                    n0Var8.write(91);
                    while (i14 < fArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        float f2 = fArr[i14];
                        if (Float.isNaN(f2)) {
                            n0Var8.N();
                        } else {
                            n0Var8.b(Float.toString(f2));
                        }
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof double[]) {
                    double[] dArr = (double[]) obj;
                    n0Var8.write(91);
                    while (i14 < dArr.length) {
                        if (i14 != 0) {
                            n0Var8.write(44);
                        }
                        double d2 = dArr[i14];
                        if (Double.isNaN(d2)) {
                            n0Var8.N();
                        } else {
                            n0Var8.b(Double.toString(d2));
                        }
                        i14++;
                    }
                    n0Var8.write(93);
                    return;
                }
                if (obj instanceof byte[]) {
                    n0Var8.D((byte[]) obj);
                    return;
                }
                char[] cArr2 = (char[]) obj;
                if (!n0Var8.d) {
                    n0Var8.R(new String(cArr2), (char) 0);
                    return;
                }
                int length = cArr2.length;
                int i23 = n0Var8.f10317b + length + 2;
                if (i23 > n0Var8.f10316a.length) {
                    n0Var8.j(i23);
                }
                int i24 = n0Var8.f10317b;
                int i25 = i24 + 1;
                int i26 = length + i25;
                char[] cArr3 = n0Var8.f10316a;
                cArr3[i24] = '\'';
                System.arraycopy(cArr2, 0, cArr3, i25, cArr2.length);
                n0Var8.f10317b = i23;
                int i27 = -1;
                char c5 = 0;
                for (int i28 = i25; i28 < i26; i28++) {
                    char c10 = n0Var8.f10316a[i28];
                    if (c10 <= '\r' || c10 == '\\' || c10 == '\'' || (c10 == '/' && n0Var8.o(o0.WriteSlashAsSpecial))) {
                        i14++;
                        i27 = i28;
                        c5 = c10;
                    }
                }
                int i29 = i23 + i14;
                if (i29 > n0Var8.f10316a.length) {
                    n0Var8.j(i29);
                }
                n0Var8.f10317b = i29;
                if (i14 == 1) {
                    char[] cArr4 = n0Var8.f10316a;
                    int i30 = i27 + 1;
                    System.arraycopy(cArr4, i30, cArr4, i27 + 2, (i26 - i27) - 1);
                    char[] cArr5 = n0Var8.f10316a;
                    cArr5[i27] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr5[i30] = b2.g.f2466i[c5];
                } else if (i14 > 1) {
                    char[] cArr6 = n0Var8.f10316a;
                    int i31 = i27 + 1;
                    System.arraycopy(cArr6, i31, cArr6, i27 + 2, (i26 - i27) - 1);
                    char[] cArr7 = n0Var8.f10316a;
                    cArr7[i27] = IOUtils.DIR_SEPARATOR_WINDOWS;
                    cArr7[i31] = b2.g.f2466i[c5];
                    while (true) {
                        i26++;
                        while (true) {
                            i27--;
                            if (i27 >= i25) {
                                char c11 = n0Var8.f10316a[i27];
                                if (c11 <= '\r' || c11 == '\\' || c11 == '\'' || (c11 == '/' && n0Var8.o(o0.WriteSlashAsSpecial))) {
                                    char[] cArr8 = n0Var8.f10316a;
                                    int i32 = i27 + 1;
                                    System.arraycopy(cArr8, i32, cArr8, i27 + 2, (i26 - i27) - 1);
                                    char[] cArr9 = n0Var8.f10316a;
                                    cArr9[i27] = IOUtils.DIR_SEPARATOR_WINDOWS;
                                    cArr9[i32] = b2.g.f2466i[c11];
                                }
                            }
                        }
                    }
                }
                n0Var8.f10316a[n0Var8.f10317b - 1] = '\'';
                return;
            default:
                n0 n0Var9 = xVar2.j;
                if (obj == null) {
                    n0Var9.N();
                    return;
                } else {
                    n0Var9.Q(obj.toString());
                    return;
                }
        }
    }
}
