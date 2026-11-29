package io.protostuff.runtime;

import io.protostuff.ProtobufException;
import io.protostuff.ProtostuffException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.EnumMap;
import java.util.IdentityHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class b1 extends t0 {
    public static final m1 A;
    public static final m1 B;
    public static final IdentityHashMap d = new IdentityHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f10028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f10029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Field f10030g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Field f10031h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Field f10032i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Field f10033j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Field f10034p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Field f10035r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Field f10036s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Field f10037t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Field f10038u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final m1 f10039v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final m1 f10040w;
    public static final m1 x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final m1 f10041y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final m1 f10042z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f10043b;
    public final /* synthetic */ s0 c;

    static {
        g(1, "java.util.Collections$EmptyMap");
        Class clsG = g(2, "java.util.Collections$SingletonMap");
        Class clsG2 = g(3, "java.util.Collections$UnmodifiableMap");
        Class clsG3 = g(4, "java.util.Collections$UnmodifiableSortedMap");
        Class clsG4 = g(5, "java.util.Collections$SynchronizedMap");
        Class clsG5 = g(6, "java.util.Collections$SynchronizedSortedMap");
        Class clsG6 = g(7, "java.util.Collections$CheckedMap");
        Class clsG7 = g(8, "java.util.Collections$CheckedSortedMap");
        try {
            Field declaredField = clsG.getDeclaredField("k");
            f10028e = declaredField;
            Field declaredField2 = clsG.getDeclaredField("v");
            f10029f = declaredField2;
            Field declaredField3 = clsG2.getDeclaredField("m");
            f10030g = declaredField3;
            Field declaredField4 = clsG3.getDeclaredField("sm");
            f10031h = declaredField4;
            Field declaredField5 = clsG4.getDeclaredField("m");
            f10032i = declaredField5;
            Field declaredField6 = clsG5.getDeclaredField("sm");
            f10033j = declaredField6;
            Field declaredField7 = clsG4.getDeclaredField("mutex");
            f10034p = declaredField7;
            Field declaredField8 = clsG6.getDeclaredField("m");
            f10035r = declaredField8;
            Field declaredField9 = clsG7.getDeclaredField("sm");
            f10036s = declaredField9;
            Field declaredField10 = clsG6.getDeclaredField("keyType");
            f10037t = declaredField10;
            Field declaredField11 = clsG6.getDeclaredField("valueType");
            f10038u = declaredField11;
            f10039v = n1.b(clsG);
            f10040w = n1.b(clsG2);
            x = n1.b(clsG3);
            f10041y = n1.b(clsG4);
            f10042z = n1.b(clsG5);
            A = n1.b(clsG6);
            B = n1.b(clsG7);
            declaredField.setAccessible(true);
            declaredField2.setAccessible(true);
            declaredField3.setAccessible(true);
            declaredField4.setAccessible(true);
            declaredField5.setAccessible(true);
            declaredField6.setAccessible(true);
            declaredField7.setAccessible(true);
            declaredField8.setAccessible(true);
            declaredField9.setAccessible(true);
            declaredField10.setAccessible(true);
            declaredField11.setAccessible(true);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(n0 n0Var, s0 s0Var) {
        super(n0Var);
        this.c = s0Var;
        this.f10043b = new q0(this, this);
    }

    public static Class g(int i9, String str) {
        Class clsA = n1.a(str);
        d.put(clsA, Integer.valueOf(i9));
        return clsA;
    }

    public static void h(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var, Object obj, boolean z10) throws ProtostuffException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10117q);
        Object obj2 = m0Var.f10090a;
        if (1 != bVar.i()) {
            throw new ProtostuffException("Corrupt input.");
        }
        io.protostuff.q qVar2 = n0Var.f10115o;
        bVar.c(m0Var, qVar2);
        Object obj3 = m0Var.f10090a;
        if (2 != bVar.i()) {
            throw new ProtostuffException("Corrupt input.");
        }
        bVar.c(m0Var, qVar2);
        Object obj4 = m0Var.f10090a;
        try {
            f10035r.set(obj, obj2);
            f10037t.set(obj, obj3);
            f10038u.set(obj, obj4);
            if (z10) {
                f10036s.set(obj, obj2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static Object i(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var) {
        return j(bVar, qVar, n0Var, bVar.i());
    }

    public static Object j(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var, int i9) throws ProtostuffException {
        Object objB;
        if (i9 == 23) {
            EnumMap enumMap = new EnumMap(n0Var.j(bVar).f10096a);
            n0Var.f10112l.d(bVar, enumMap);
            return enumMap;
        }
        if (i9 == 26) {
            Map mapNewMessage = n0Var.k(bVar).newMessage();
            n0Var.f10112l.d(bVar, mapNewMessage);
            return mapNewMessage;
        }
        switch (i9) {
            case 1:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = Collections.EMPTY_MAP;
                break;
                break;
            case 2:
                Object objB2 = f10039v.b();
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int i10 = bVar.i();
                if (i10 != 0) {
                    Field field = f10029f;
                    if (i10 == 1) {
                        m0 m0Var = new m0();
                        bVar.c(m0Var, n0Var.f10114n);
                        Object obj = m0Var.f10090a;
                        int i11 = bVar.i();
                        Field field2 = f10028e;
                        if (i11 == 0) {
                            try {
                                field2.set(objB2, obj);
                            } catch (Exception e3) {
                                throw new RuntimeException(e3);
                            }
                            break;
                        } else {
                            if (i11 != 3) {
                                throw new ProtostuffException("Corrupt input.");
                            }
                            bVar.c(m0Var, n0Var.f10114n);
                            Object obj2 = m0Var.f10090a;
                            try {
                                field2.set(objB2, obj);
                                field.set(objB2, obj2);
                                if (bVar.i() != 0) {
                                    throw new ProtostuffException("Corrupt input.");
                                }
                            } catch (Exception e10) {
                                throw new RuntimeException(e10);
                            }
                        }
                    } else {
                        if (i10 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        m0 m0Var2 = new m0();
                        bVar.c(m0Var2, n0Var.f10114n);
                        try {
                            field.set(objB2, m0Var2.f10090a);
                            if (bVar.i() != 0) {
                                throw new ProtostuffException("Corrupt input.");
                            }
                        } catch (Exception e11) {
                            throw new RuntimeException(e11);
                        }
                    }
                }
                return objB2;
            case 3:
                objB = f10040w.b();
                l(bVar, n0Var, objB, false);
                break;
            case 4:
                objB = x.b();
                l(bVar, n0Var, objB, true);
                break;
            case 5:
                objB = f10041y.b();
                k(bVar, n0Var, objB, false);
                break;
            case 6:
                objB = f10042z.b();
                k(bVar, n0Var, objB, true);
                break;
            case 7:
                objB = A.b();
                h(bVar, qVar, n0Var, objB, false);
                break;
            case 8:
                objB = B.b();
                h(bVar, qVar, n0Var, objB, true);
                break;
            default:
                throw new ProtostuffException("Corrupt input.");
        }
        if (bVar.i() == 0) {
            return objB;
        }
        throw new ProtostuffException("Corrupt input.");
    }

    public static void k(io.protostuff.b bVar, n0 n0Var, Object obj, boolean z10) throws ProtobufException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10117q);
        Object obj2 = m0Var.f10090a;
        try {
            f10032i.set(obj, obj2);
            f10034p.set(obj, obj);
            if (z10) {
                f10033j.set(obj, obj2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void l(io.protostuff.b bVar, n0 n0Var, Object obj, boolean z10) throws ProtobufException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10117q);
        Object obj2 = m0Var.f10090a;
        try {
            f10030g.set(obj, obj2);
            if (z10) {
                f10031h.set(obj, obj2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void m(io.protostuff.p pVar, Object obj, n0 n0Var, int i9) {
        try {
            Object obj2 = f10035r.get(obj);
            Object obj3 = f10037t.get(obj);
            Object obj4 = f10038u.get(obj);
            pVar.i(i9, obj2, n0Var.f10117q);
            j8.b bVar = n0Var.f10115o;
            pVar.i(1, obj3, bVar);
            pVar.i(2, obj4, bVar);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void n(io.protostuff.p pVar, Object obj, n0 n0Var) {
        Integer num = (Integer) d.get(obj.getClass());
        if (num == null) {
            throw new RuntimeException("Unknown collection: " + obj.getClass());
        }
        int iIntValue = num.intValue();
        Field field = f10030g;
        switch (iIntValue) {
            case 1:
                pVar.k(iIntValue, 0);
                return;
            case 2:
                try {
                    Object obj2 = f10028e.get(obj);
                    Object obj3 = f10029f.get(obj);
                    pVar.k(iIntValue, 0);
                    if (obj2 != null) {
                        pVar.i(1, obj2, n0Var.f10114n);
                    }
                    if (obj3 != null) {
                        pVar.i(3, obj3, n0Var.f10114n);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 3:
                try {
                    pVar.i(iIntValue, field.get(obj), n0Var.f10117q);
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 4:
                try {
                    pVar.i(iIntValue, field.get(obj), n0Var.f10117q);
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 5:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 6:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 7:
                m(pVar, obj, n0Var, iIntValue);
                return;
            case 8:
                m(pVar, obj, n0Var, iIntValue);
                return;
            default:
                throw new RuntimeException("Should not happen.");
        }
    }

    public static void o(io.protostuff.p pVar, Object obj, n0 n0Var) {
        if (Collections.class == obj.getClass().getDeclaringClass()) {
            n(pVar, obj, n0Var);
            return;
        }
        Class<?> cls = obj.getClass();
        if (EnumMap.class.isAssignableFrom(cls)) {
            Field field = n.f10094j;
            if (field == null) {
                throw new RuntimeException("Could not access (reflection) the private field *keyType* (enumClass) from: class java.util.EnumMap");
            }
            try {
                n0Var.p(pVar, 23, (Class) field.get(obj));
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        } else {
            n0Var.q(pVar, cls);
        }
        n0Var.f10112l.f(pVar, (Map) obj);
    }

    public static void p(io.protostuff.p pVar, Object obj, n0 n0Var, int i9) {
        try {
            Object obj2 = f10032i.get(obj);
            if (f10034p.get(obj) != obj) {
                throw new RuntimeException("This exception is thrown to fail fast. Synchronized collections with a different mutex would only work if graph format is used, since the reference is retained.");
            }
            pVar.i(i9, obj2, n0Var.f10117q);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        return this.f10043b;
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) {
        e(i(bVar, this, this.f10198a), obj);
    }

    @Override // io.protostuff.runtime.t0
    public final void e(Object obj, Object obj2) {
        this.c.a(obj, obj2);
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        o(pVar, obj, this.f10198a);
    }
}
