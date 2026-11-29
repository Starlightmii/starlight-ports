package io.protostuff.runtime;

import com.heytap.mcssdk.mode.Message;
import io.protostuff.ProtobufException;
import io.protostuff.ProtostuffException;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class a1 extends t0 {
    public static final Field A;
    public static final m1 B;
    public static final m1 C;
    public static final m1 D;
    public static final m1 E;
    public static final m1 F;
    public static final m1 G;
    public static final m1 H;
    public static final m1 I;
    public static final m1 J;
    public static final m1 K;
    public static final m1 L;
    public static final m1 M;
    public static final m1 N;
    public static final m1 O;
    public static final m1 P;
    public static final m1 Q;
    public static final m1 R;
    public static final m1 S;
    public static final m1 T;
    public static final IdentityHashMap d = new IdentityHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Field f10006e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Field f10007f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Field f10008g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Field f10009h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Field f10010i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Field f10011j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Field f10012p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Field f10013r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Field f10014s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Field f10015t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Field f10016u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final Field f10017v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Field f10018w;
    public static final Field x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final Field f10019y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Field f10020z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q0 f10021b;
    public final /* synthetic */ s0 c;

    static {
        g(1, "java.util.Collections$EmptySet");
        g(2, "java.util.Collections$EmptyList");
        Class clsG = g(3, "java.util.Collections$SingletonSet");
        Class clsG2 = g(4, "java.util.Collections$SingletonList");
        Class clsG3 = g(5, "java.util.Collections$SetFromMap");
        Class clsG4 = g(6, "java.util.Collections$CopiesList");
        Class clsG5 = g(7, "java.util.Collections$UnmodifiableCollection");
        Class clsG6 = g(8, "java.util.Collections$UnmodifiableSet");
        Class clsG7 = g(9, "java.util.Collections$UnmodifiableSortedSet");
        Class clsG8 = g(10, "java.util.Collections$UnmodifiableList");
        Class clsG9 = g(11, "java.util.Collections$UnmodifiableRandomAccessList");
        Class clsG10 = g(12, "java.util.Collections$SynchronizedCollection");
        Class clsG11 = g(13, "java.util.Collections$SynchronizedSet");
        Class clsG12 = g(14, "java.util.Collections$SynchronizedSortedSet");
        Class clsG13 = g(15, "java.util.Collections$SynchronizedList");
        Class clsG14 = g(16, "java.util.Collections$SynchronizedRandomAccessList");
        Class clsG15 = g(17, "java.util.Collections$CheckedCollection");
        Class clsG16 = g(18, "java.util.Collections$CheckedSet");
        Class clsG17 = g(19, "java.util.Collections$CheckedSortedSet");
        Class clsG18 = g(20, "java.util.Collections$CheckedList");
        Class clsG19 = g(21, "java.util.Collections$CheckedRandomAccessList");
        try {
            Field declaredField = clsG.getDeclaredField("element");
            f10006e = declaredField;
            Field declaredField2 = clsG2.getDeclaredField("element");
            f10007f = declaredField2;
            Field declaredField3 = clsG3.getDeclaredField("m");
            x = declaredField3;
            Field declaredField4 = clsG3.getDeclaredField("s");
            f10019y = declaredField4;
            Field declaredField5 = clsG4.getDeclaredField("n");
            f10020z = declaredField5;
            Field declaredField6 = clsG4.getDeclaredField("element");
            A = declaredField6;
            Field declaredField7 = clsG5.getDeclaredField("c");
            f10008g = declaredField7;
            Field declaredField8 = clsG7.getDeclaredField("ss");
            f10009h = declaredField8;
            Field declaredField9 = clsG8.getDeclaredField("list");
            f10010i = declaredField9;
            Field declaredField10 = clsG10.getDeclaredField("c");
            f10011j = declaredField10;
            Field declaredField11 = clsG10.getDeclaredField("mutex");
            f10014s = declaredField11;
            Field declaredField12 = clsG12.getDeclaredField("ss");
            f10012p = declaredField12;
            Field declaredField13 = clsG13.getDeclaredField("list");
            f10013r = declaredField13;
            Field declaredField14 = clsG15.getDeclaredField("c");
            f10015t = declaredField14;
            Field declaredField15 = clsG15.getDeclaredField(Message.TYPE);
            f10018w = declaredField15;
            Field declaredField16 = clsG17.getDeclaredField("ss");
            f10016u = declaredField16;
            Field declaredField17 = clsG18.getDeclaredField("list");
            f10017v = declaredField17;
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
            declaredField12.setAccessible(true);
            declaredField13.setAccessible(true);
            declaredField14.setAccessible(true);
            declaredField15.setAccessible(true);
            declaredField16.setAccessible(true);
            declaredField17.setAccessible(true);
            B = n1.b(clsG);
            C = n1.b(clsG2);
            S = n1.b(clsG3);
            T = n1.b(clsG4);
            D = n1.b(clsG5);
            E = n1.b(clsG6);
            F = n1.b(clsG7);
            G = n1.b(clsG8);
            H = n1.b(clsG9);
            I = n1.b(clsG10);
            J = n1.b(clsG11);
            K = n1.b(clsG12);
            L = n1.b(clsG13);
            M = n1.b(clsG14);
            N = n1.b(clsG15);
            O = n1.b(clsG16);
            P = n1.b(clsG17);
            Q = n1.b(clsG18);
            R = n1.b(clsG19);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(n0 n0Var, s0 s0Var) {
        super(n0Var);
        this.c = s0Var;
        this.f10021b = new q0(this, this);
    }

    public static Class g(int i9, String str) {
        Class clsA = n1.a(str);
        d.put(clsA, Integer.valueOf(i9));
        return clsA;
    }

    public static void h(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var, Object obj, boolean z10, boolean z11) throws ProtostuffException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10116p);
        Object obj2 = m0Var.f10090a;
        if (1 != bVar.i()) {
            throw new ProtostuffException("Corrupt input.");
        }
        bVar.c(m0Var, n0Var.f10115o);
        Object obj3 = m0Var.f10090a;
        try {
            f10015t.set(obj, obj2);
            f10018w.set(obj, obj3);
            if (z10) {
                f10016u.set(obj, obj2);
            }
            if (z11) {
                f10017v.set(obj, obj2);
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
        if (i9 == 25) {
            Collection collectionNewMessage = n0Var.h(bVar).newMessage();
            n0Var.f10110j.d(bVar, collectionNewMessage);
            return collectionNewMessage;
        }
        switch (i9) {
            case 1:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = Collections.EMPTY_SET;
                break;
                break;
            case 2:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = Collections.EMPTY_LIST;
                break;
                break;
            case 3:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = B.b();
                int i10 = bVar.i();
                if (i10 == 0) {
                    return objB;
                }
                if (i10 != 1) {
                    throw new ProtostuffException("Corrupt input");
                }
                m0 m0Var = new m0();
                bVar.c(m0Var, n0Var.f10114n);
                try {
                    f10006e.set(objB, m0Var.f10090a);
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
                break;
                break;
            case 4:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = C.b();
                int i11 = bVar.i();
                if (i11 == 0) {
                    return objB;
                }
                if (i11 != 1) {
                    throw new ProtostuffException("Corrupt input.");
                }
                m0 m0Var2 = new m0();
                bVar.c(m0Var2, n0Var.f10114n);
                try {
                    f10007f.set(objB, m0Var2.f10090a);
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
                break;
                break;
            case 5:
                objB = S.b();
                m0 m0Var3 = new m0();
                bVar.c(m0Var3, n0Var.f10117q);
                Object obj = m0Var3.f10090a;
                try {
                    x.set(objB, obj);
                    f10019y.set(objB, ((Map) obj).keySet());
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
                break;
            case 6:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objB = T.b();
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iR = bVar.r();
                int i12 = bVar.i();
                Field field = f10020z;
                if (i12 == 0) {
                    try {
                        field.setInt(objB, iR);
                        return objB;
                    } catch (Exception e12) {
                        throw new RuntimeException(e12);
                    }
                }
                if (i12 != 2) {
                    throw new ProtostuffException("Corrupt input.");
                }
                m0 m0Var4 = new m0();
                bVar.c(m0Var4, n0Var.f10114n);
                Object obj2 = m0Var4.f10090a;
                try {
                    field.setInt(objB, iR);
                    A.set(objB, obj2);
                } catch (Exception e13) {
                    throw new RuntimeException(e13);
                }
                break;
                break;
            case 7:
                objB = D.b();
                l(bVar, n0Var, objB, false, false);
                break;
            case 8:
                objB = E.b();
                l(bVar, n0Var, objB, false, false);
                break;
            case 9:
                objB = F.b();
                l(bVar, n0Var, objB, true, false);
                break;
            case 10:
                objB = G.b();
                l(bVar, n0Var, objB, false, true);
                break;
            case 11:
                objB = H.b();
                l(bVar, n0Var, objB, false, true);
                break;
            case 12:
                objB = I.b();
                k(bVar, n0Var, objB, false, false);
                break;
            case 13:
                objB = J.b();
                k(bVar, n0Var, objB, false, false);
                break;
            case 14:
                objB = K.b();
                k(bVar, n0Var, objB, true, false);
                break;
            case 15:
                objB = L.b();
                k(bVar, n0Var, objB, false, true);
                break;
            case 16:
                objB = M.b();
                k(bVar, n0Var, objB, false, true);
                break;
            case 17:
                objB = N.b();
                h(bVar, qVar, n0Var, objB, false, false);
                break;
            case 18:
                objB = O.b();
                h(bVar, qVar, n0Var, objB, false, false);
                break;
            case 19:
                objB = P.b();
                h(bVar, qVar, n0Var, objB, true, false);
                break;
            case 20:
                objB = Q.b();
                h(bVar, qVar, n0Var, objB, false, true);
                break;
            case 21:
                objB = R.b();
                h(bVar, qVar, n0Var, objB, false, true);
                break;
            case 22:
                EnumSet enumSetNoneOf = EnumSet.noneOf(n0Var.j(bVar).f10096a);
                n0Var.f10110j.d(bVar, enumSetNoneOf);
                return enumSetNoneOf;
            default:
                throw new ProtostuffException("Corrupt input.");
        }
        if (bVar.i() == 0) {
            return objB;
        }
        throw new ProtostuffException("Corrupt input.");
    }

    public static void k(io.protostuff.b bVar, n0 n0Var, Object obj, boolean z10, boolean z11) throws ProtobufException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10116p);
        Object obj2 = m0Var.f10090a;
        try {
            f10011j.set(obj, obj2);
            f10014s.set(obj, obj);
            if (z10) {
                f10012p.set(obj, obj2);
            }
            if (z11) {
                f10013r.set(obj, obj2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void l(io.protostuff.b bVar, n0 n0Var, Object obj, boolean z10, boolean z11) throws ProtobufException {
        m0 m0Var = new m0();
        bVar.c(m0Var, n0Var.f10116p);
        Object obj2 = m0Var.f10090a;
        try {
            f10008g.set(obj, obj2);
            if (z10) {
                f10009h.set(obj, obj2);
            }
            if (z11) {
                f10010i.set(obj, obj2);
            }
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void m(io.protostuff.p pVar, Object obj, n0 n0Var, int i9) {
        try {
            Object obj2 = f10015t.get(obj);
            Object obj3 = f10018w.get(obj);
            pVar.i(i9, obj2, n0Var.f10116p);
            pVar.i(1, obj3, n0Var.f10115o);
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
        switch (iIntValue) {
            case 1:
                pVar.k(iIntValue, 0);
                return;
            case 2:
                pVar.k(iIntValue, 0);
                return;
            case 3:
                pVar.k(iIntValue, 0);
                try {
                    Object obj2 = f10006e.get(obj);
                    if (obj2 != null) {
                        pVar.i(1, obj2, n0Var.f10114n);
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    throw new RuntimeException(e3);
                }
            case 4:
                pVar.k(iIntValue, 0);
                Object obj3 = ((List) obj).get(0);
                if (obj3 != null) {
                    pVar.i(1, obj3, n0Var.f10114n);
                    return;
                }
                return;
            case 5:
                try {
                    pVar.i(iIntValue, x.get(obj), n0Var.f10117q);
                    return;
                } catch (Exception e10) {
                    throw new RuntimeException(e10);
                }
            case 6:
                pVar.k(iIntValue, 0);
                int size = ((List) obj).size();
                try {
                    Object obj4 = A.get(obj);
                    pVar.k(1, size);
                    if (obj4 != null) {
                        pVar.i(2, obj4, n0Var.f10114n);
                        return;
                    }
                    return;
                } catch (Exception e11) {
                    throw new RuntimeException(e11);
                }
            case 7:
                q(pVar, obj, n0Var, iIntValue);
                return;
            case 8:
                q(pVar, obj, n0Var, iIntValue);
                return;
            case 9:
                q(pVar, obj, n0Var, iIntValue);
                return;
            case 10:
                q(pVar, obj, n0Var, iIntValue);
                return;
            case 11:
                q(pVar, obj, n0Var, iIntValue);
                return;
            case 12:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 13:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 14:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 15:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 16:
                p(pVar, obj, n0Var, iIntValue);
                return;
            case 17:
                m(pVar, obj, n0Var, iIntValue);
                return;
            case 18:
                m(pVar, obj, n0Var, iIntValue);
                return;
            case 19:
                m(pVar, obj, n0Var, iIntValue);
                return;
            case 20:
                m(pVar, obj, n0Var, iIntValue);
                return;
            case 21:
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
        if (EnumSet.class.isAssignableFrom(obj.getClass())) {
            Field field = n.f10095p;
            if (field == null) {
                throw new RuntimeException("Could not access (reflection) the private field *elementType* (enumClass) from: class java.util.EnumSet");
            }
            try {
                n0Var.p(pVar, 22, (Class) field.get(obj));
            } catch (Exception e3) {
                throw new RuntimeException(e3);
            }
        } else {
            n0Var.o(pVar, obj.getClass());
        }
        n0Var.f10110j.f(pVar, (Collection) obj);
    }

    public static void p(io.protostuff.p pVar, Object obj, n0 n0Var, int i9) {
        try {
            Object obj2 = f10011j.get(obj);
            if (f10014s.get(obj) != obj) {
                throw new RuntimeException("This exception is thrown to fail fast. Synchronized collections with a different mutex would only work if graph format is used, since the reference is retained.");
            }
            pVar.i(i9, obj2, n0Var.f10116p);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    public static void q(io.protostuff.p pVar, Object obj, n0 n0Var, int i9) {
        try {
            pVar.i(i9, f10008g.get(obj), n0Var.f10116p);
        } catch (Exception e3) {
            throw new RuntimeException(e3);
        }
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        return this.f10021b;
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
