package io.protostuff.runtime;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class p1 implements k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f10145b;
    public static final p1 c;
    public static final p1 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final p1 f10146e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final p1 f10147f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p1 f10148g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final p1 f10149h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final p1 f10150i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final p1 f10151j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final p1 f10152k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final p1 f10153l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final p1 f10154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final p1 f10155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final p1 f10156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final p1 f10157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final p1 f10158q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final p1 f10159r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final p1 f10160s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final p1 f10161t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final o1 f10162u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final p1 f10163v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final a f10164w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10165a;

    static {
        HashMap map = new HashMap();
        f10145b = map;
        f10162u = new o1(25);
        if (n1.f10133j) {
            c = s4.f10194q;
            d = s4.f10195r;
            f10146e = s4.f10186i;
            f10147f = s4.d;
            f10148g = s4.f10188k;
            f10149h = s4.f10189l;
            f10150i = s4.f10181b;
            f10151j = s4.f10196s;
            f10152k = s4.f10185h;
            f10153l = s4.f10184g;
            f10154m = s4.f10182e;
            f10155n = s4.f10183f;
            f10156o = s4.c;
            f10157p = s4.f10187j;
            f10158q = s4.f10190m;
            f10159r = s4.f10193p;
            f10160s = s4.f10191n;
            f10161t = s4.f10192o;
            f10163v = s4.f10197t;
            f10164w = t4.d;
        } else {
            c = y2.f10234p;
            d = y2.f10235q;
            f10146e = y2.f10226h;
            f10147f = y2.c;
            f10148g = y2.f10228j;
            f10149h = y2.f10229k;
            f10150i = y2.f10221a;
            f10151j = y2.f10236r;
            f10152k = y2.f10225g;
            f10153l = y2.f10224f;
            f10154m = y2.d;
            f10155n = y2.f10223e;
            f10156o = y2.f10222b;
            f10157p = y2.f10227i;
            f10158q = y2.f10230l;
            f10159r = y2.f10233o;
            f10160s = y2.f10231m;
            f10161t = y2.f10232n;
            f10163v = y2.f10237s;
            f10164w = e1.c;
        }
        String name = Integer.TYPE.getName();
        p1 p1Var = f10154m;
        map.put(name, p1Var);
        map.put(Integer.class.getName(), p1Var);
        String name2 = Long.TYPE.getName();
        p1 p1Var2 = f10155n;
        map.put(name2, p1Var2);
        map.put(Long.class.getName(), p1Var2);
        String name3 = Float.TYPE.getName();
        p1 p1Var3 = f10153l;
        map.put(name3, p1Var3);
        map.put(Float.class.getName(), p1Var3);
        String name4 = Double.TYPE.getName();
        p1 p1Var4 = f10152k;
        map.put(name4, p1Var4);
        map.put(Double.class.getName(), p1Var4);
        String name5 = Boolean.TYPE.getName();
        p1 p1Var5 = f10146e;
        map.put(name5, p1Var5);
        map.put(Boolean.class.getName(), p1Var5);
        String name6 = Character.TYPE.getName();
        p1 p1Var6 = f10150i;
        map.put(name6, p1Var6);
        map.put(Character.class.getName(), p1Var6);
        String name7 = Short.TYPE.getName();
        p1 p1Var7 = f10156o;
        map.put(name7, p1Var7);
        map.put(Short.class.getName(), p1Var7);
        String name8 = Byte.TYPE.getName();
        p1 p1Var8 = f10147f;
        map.put(name8, p1Var8);
        map.put(Byte.class.getName(), p1Var8);
        map.put(String.class.getName(), f10157p);
        map.put(io.protostuff.c.class.getName(), f10148g);
        map.put(byte[].class.getName(), f10149h);
        map.put(BigInteger.class.getName(), d);
        map.put(BigDecimal.class.getName(), c);
        map.put(Date.class.getName(), f10151j);
    }

    public p1(int i9) {
        this.f10165a = i9;
    }

    public static p1 f(Class cls, n0 n0Var) {
        if (((j) n0Var).X.containsKey(cls.getName())) {
            return f10163v;
        }
        p1 p1Var = (p1) f10145b.get(cls.getName());
        if (p1Var != null) {
            return p1Var;
        }
        if (io.protostuff.n.class.isAssignableFrom(cls)) {
            return f10160s;
        }
        if (cls.isEnum()) {
            return f10158q;
        }
        boolean zIsArray = cls.isArray();
        p1 p1Var2 = f10159r;
        if (zIsArray || Object.class == cls || Number.class == cls || Class.class == cls || Enum.class == cls) {
            return p1Var2;
        }
        n0Var.e(cls);
        if (Throwable.class.isAssignableFrom(cls)) {
            return p1Var2;
        }
        if (Map.class.isAssignableFrom(cls)) {
            return y1.f10220a;
        }
        if (Collection.class.isAssignableFrom(cls)) {
            return f10162u;
        }
        return cls.isInterface() ? p1Var2 : f10161t;
    }

    public static Class g(Field field, int i9) {
        try {
            Type type = ((ParameterizedType) field.getGenericType()).getActualTypeArguments()[i9];
            if (!(type instanceof GenericArrayType)) {
                if (!(type instanceof ParameterizedType)) {
                    return (Class) type;
                }
                Type rawType = ((ParameterizedType) type).getRawType();
                if (Class.class == rawType) {
                    return Class.class;
                }
                if (Enum.class == rawType) {
                    return Enum.class;
                }
                return null;
            }
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            int i10 = 1;
            while (genericComponentType instanceof GenericArrayType) {
                i10++;
                genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            }
            if (i10 == 1) {
                return Array.newInstance((Class<?>) genericComponentType, 0).getClass();
            }
            int[] iArr = new int[i10];
            iArr[0] = 0;
            return Array.newInstance((Class<?>) genericComponentType, iArr).getClass();
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean h(Class cls, io.protostuff.o oVar, n0 n0Var) {
        if (Modifier.isFinal(cls.getModifiers())) {
            return true;
        }
        if (Modifier.isAbstract(cls.getModifiers())) {
            n0Var.e(cls);
            return false;
        }
        if (oVar != null) {
            return !oVar.value();
        }
        return (n0Var.f10103a & 8) == 0;
    }

    public abstract o e(int i9, String str, Field field, n0 n0Var);
}
