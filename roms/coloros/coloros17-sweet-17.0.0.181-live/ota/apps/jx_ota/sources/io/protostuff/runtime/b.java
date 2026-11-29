package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10027b;
    public final io.protostuff.s c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(n0 n0Var, int i9) {
        super(n0Var);
        this.f10027b = i9;
        switch (i9) {
            case 1:
                super(n0Var);
                this.c = new io.protostuff.j(this, this);
                break;
            case 2:
                super(n0Var);
                this.c = new io.protostuff.j(this, this);
                break;
            case 3:
                super(n0Var);
                this.c = new io.protostuff.j(this, this);
                break;
            case 4:
                super(n0Var);
                this.c = new q0(this, this);
                break;
            default:
                this.c = new io.protostuff.j(this, this);
                break;
        }
    }

    public static Class g(io.protostuff.b bVar, io.protostuff.q qVar, Class cls) throws ProtostuffException {
        if (bVar.i() != 2) {
            throw new ProtostuffException("Corrupt input.");
        }
        int iR = bVar.r();
        if (iR == 1) {
            return Array.newInstance((Class<?>) cls, 0).getClass();
        }
        int[] iArr = new int[iR];
        iArr[0] = 0;
        return Array.newInstance((Class<?>) cls, iArr).getClass();
    }

    public static o0 h(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var) throws ProtostuffException {
        ((j) n0Var).getClass();
        Class clsS = j.s(bVar.q());
        if (bVar.i() != 3) {
            throw new ProtostuffException("Corrupt input.");
        }
        int iR = bVar.r();
        if (bVar.i() != 2) {
            throw new ProtostuffException("Corrupt input.");
        }
        int iR2 = bVar.r();
        if (iR2 == 1) {
            return new o0(Array.newInstance((Class<?>) clsS, iR));
        }
        int[] iArr = new int[iR2];
        iArr[0] = iR;
        return new o0(Array.newInstance((Class<?>) clsS, iArr));
    }

    public static Class i(io.protostuff.b bVar, io.protostuff.q qVar, n0 n0Var) {
        Class clsG;
        switch (bVar.i()) {
            case 18:
                clsG = n0Var.g(bVar);
                break;
            case 19:
                clsG = n0Var.g(bVar);
                break;
            case 20:
                clsG = g(bVar, qVar, n0Var.g(bVar));
                break;
            case 21:
                clsG = g(bVar, qVar, n0Var.g(bVar));
                break;
            default:
                throw new ProtostuffException("Corrupt input.");
        }
        if (bVar.i() == 0) {
            return clsG;
        }
        throw new ProtostuffException("Corrupt input.");
    }

    public static Object j(io.protostuff.b bVar, io.protostuff.q qVar, Object obj, n0 n0Var) {
        Object objA;
        int i9;
        int i10 = bVar.i();
        if (i10 == 52) {
            return d1.g(bVar, n0Var, i10);
        }
        if (i10 == 127) {
            io.protostuff.q qVarA = n0Var.l(bVar).a();
            Object objNewMessage = qVarA.newMessage();
            qVarA.d(bVar, objNewMessage);
            return objNewMessage;
        }
        switch (i10) {
            case 1:
                objA = p1.f10146e.a(bVar);
                break;
            case 2:
                objA = p1.f10147f.a(bVar);
                break;
            case 3:
                objA = p1.f10150i.a(bVar);
                break;
            case 4:
                objA = p1.f10156o.a(bVar);
                break;
            case 5:
                objA = p1.f10154m.a(bVar);
                break;
            case 6:
                objA = p1.f10155n.a(bVar);
                break;
            case 7:
                objA = p1.f10153l.a(bVar);
                break;
            case 8:
                objA = p1.f10152k.a(bVar);
                break;
            case 9:
                objA = p1.f10157p.a(bVar);
                break;
            case 10:
                objA = p1.f10148g.a(bVar);
                break;
            case 11:
                objA = p1.f10149h.a(bVar);
                break;
            case 12:
                objA = p1.c.a(bVar);
                break;
            case 13:
                objA = p1.d.a(bVar);
                break;
            case 14:
                objA = p1.f10151j.a(bVar);
                break;
            case 15:
                o0 o0VarH = h(bVar, qVar, n0Var);
                n0Var.f10110j.d(bVar, o0VarH);
                return o0VarH.f10142a;
            case 16:
                if (bVar.r() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objA = new Object();
                break;
                break;
            case 17:
                o0 o0VarH2 = h(bVar, qVar, n0Var);
                n0Var.f10110j.d(bVar, o0VarH2);
                return o0VarH2.f10142a;
            case 18:
                objA = n0Var.g(bVar);
                break;
            case 19:
                objA = n0Var.g(bVar);
                break;
            case 20:
                objA = g(bVar, qVar, n0Var.g(bVar));
                break;
            case 21:
                objA = g(bVar, qVar, n0Var.g(bVar));
                break;
            case 22:
                EnumSet enumSetNoneOf = EnumSet.noneOf(n0Var.j(bVar).f10096a);
                n0Var.f10110j.d(bVar, enumSetNoneOf);
                return enumSetNoneOf;
            case 23:
                EnumMap enumMap = new EnumMap(n0Var.j(bVar).f10096a);
                n0Var.f10112l.d(bVar, enumMap);
                return enumMap;
            case 24:
                n nVarJ = n0Var.j(bVar);
                if (bVar.i() != 1) {
                    throw new ProtostuffException("Corrupt input.");
                }
                objA = nVarJ.b(bVar);
                break;
                break;
            case 25:
                Collection collectionNewMessage = n0Var.h(bVar).newMessage();
                n0Var.f10110j.d(bVar, collectionNewMessage);
                return collectionNewMessage;
            case 26:
                Map mapNewMessage = n0Var.k(bVar).newMessage();
                n0Var.f10112l.d(bVar, mapNewMessage);
                return mapNewMessage;
            default:
                switch (i10) {
                    case 28:
                        if (bVar.r() == 0) {
                            return a1.i(bVar, n0Var.f10116p, n0Var);
                        }
                        throw new ProtostuffException("Corrupt input.");
                    case 29:
                        if (bVar.r() == 0) {
                            return b1.i(bVar, n0Var.f10117q, n0Var);
                        }
                        throw new ProtostuffException("Corrupt input.");
                    case 30:
                        n0Var.i(bVar);
                        throw null;
                    default:
                        switch (i10) {
                            case 32:
                                n0Var.i(bVar);
                                throw null;
                            case 33:
                                int iR = bVar.r();
                                if (iR < 8) {
                                    i9 = iR + 1;
                                } else {
                                    i9 = iR < 16 ? (iR & 7) + 1 : iR - 7;
                                }
                                return m1.a(i9, iR < 8, n0Var).g(bVar, obj);
                            case 34:
                                return n0Var.j(bVar).c.g(bVar, obj);
                            case 35:
                                return n0Var.l(bVar).f10066b.g(bVar, obj);
                            default:
                                throw new ProtostuffException(androidx.view.e.f(i10, "Corrupt input.  Unknown field number: "));
                        }
                }
        }
        if (bVar.i() == 0) {
            return objA;
        }
        throw new ProtostuffException("Corrupt input.");
    }

    public static void k(io.protostuff.p pVar, Object obj, n0 n0Var, Class cls, int i9) {
        ((j) n0Var).getClass();
        pVar.j(15, cls.getName());
        pVar.k(3, ((Object[]) obj).length);
        pVar.k(2, i9);
        n0Var.f10111k.f(pVar, obj);
    }

    public static void l(io.protostuff.p pVar, Object obj, n0 n0Var) {
        Class cls = (Class) obj;
        if (!cls.isArray()) {
            n0Var.n(pVar, cls, false);
            return;
        }
        Class<?> componentType = cls.getComponentType();
        int i9 = 1;
        while (componentType.isArray()) {
            i9++;
            componentType = componentType.getComponentType();
        }
        n0Var.n(pVar, componentType, true);
        pVar.k(2, i9);
    }

    public static void m(io.protostuff.p pVar, Object obj, n0 n0Var) {
        int i9;
        Class<?> cls = obj.getClass();
        if (((j) n0Var).X.get(cls.getName()) != null) {
            throw new ClassCastException();
        }
        HashMap map = p1.f10145b;
        p1 p1Var = (p1) map.get(cls.getName());
        if (p1Var != null) {
            p1Var.d(pVar, p1Var.f10165a, obj, false);
            return;
        }
        int i10 = 2;
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (((j) n0Var).X.get(componentType.getName()) != null) {
                throw new ClassCastException();
            }
            p1 p1Var2 = (p1) map.get(componentType.getName());
            if (p1Var2 != null) {
                boolean zIsPrimitive = componentType.isPrimitive();
                int i11 = p1Var2.f10165a;
                c cVarA = m1.a(i11, zIsPrimitive, n0Var);
                if (zIsPrimitive) {
                    i9 = i11 - 1;
                } else {
                    i9 = i11 < 9 ? (i11 - 1) | 8 : i11 + 7;
                }
                pVar.k(33, i9);
                cVarA.f(pVar, obj);
                return;
            }
            if (componentType.isArray()) {
                Class<?> componentType2 = componentType.getComponentType();
                while (componentType2.isArray()) {
                    i10++;
                    componentType2 = componentType2.getComponentType();
                }
                k(pVar, obj, n0Var, componentType2, i10);
                return;
            }
            if (!componentType.isEnum()) {
                Class<? super Object> superclass = componentType.getSuperclass();
                if (superclass == null || !superclass.isEnum()) {
                    if (Object.class == componentType || Class.class == componentType) {
                        k(pVar, obj, n0Var, componentType, 1);
                        return;
                    }
                    g gVarM = n0Var.m(pVar, 35, componentType, false);
                    if (gVarM != null) {
                        gVarM.f10066b.f(pVar, obj);
                        return;
                    }
                    if (componentType.isInterface() || Modifier.isAbstract(componentType.getModifiers()) || (!io.protostuff.n.class.isAssignableFrom(componentType) && (Throwable.class.isAssignableFrom(componentType) || Map.class.isAssignableFrom(componentType) || Collection.class.isAssignableFrom(componentType)))) {
                        k(pVar, obj, n0Var, componentType, 1);
                        return;
                    } else {
                        n0Var.r(pVar, 35, componentType).f10066b.f(pVar, obj);
                        return;
                    }
                }
                componentType = superclass;
            }
            n nVarC = n0Var.c(componentType);
            pVar.j(34, componentType.getName());
            nVarC.c.f(pVar, obj);
            return;
        }
        if (!cls.isEnum()) {
            Class<? super Object> superclass2 = cls.getSuperclass();
            if (superclass2 == null || !superclass2.isEnum()) {
                if (Object.class == cls) {
                    pVar.k(16, 0);
                    return;
                }
                if (Class.class == obj.getClass()) {
                    Class cls2 = (Class) obj;
                    if (!cls2.isArray()) {
                        n0Var.n(pVar, cls2, false);
                        return;
                    }
                    Class<?> componentType3 = cls2.getComponentType();
                    int i12 = 1;
                    while (componentType3.isArray()) {
                        i12++;
                        componentType3 = componentType3.getComponentType();
                    }
                    n0Var.n(pVar, componentType3, true);
                    pVar.k(2, i12);
                    return;
                }
                if (io.protostuff.n.class.isAssignableFrom(cls)) {
                    throw new ClassCastException();
                }
                g gVarM2 = n0Var.m(pVar, 127, cls, false);
                if (gVarM2 != null) {
                    gVarM2.a().f(pVar, obj);
                    return;
                }
                if (Throwable.class.isAssignableFrom(cls)) {
                    d1.h(pVar, obj, n0Var);
                    return;
                }
                if (Map.class.isAssignableFrom(cls)) {
                    if (Collections.class == cls.getDeclaringClass()) {
                        pVar.k(29, 0);
                        b1.n(pVar, obj, n0Var);
                        return;
                    }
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
                    return;
                }
                if (!Collection.class.isAssignableFrom(cls)) {
                    n0Var.r(pVar, 127, cls).a().f(pVar, obj);
                    return;
                }
                if (Collections.class == cls.getDeclaringClass()) {
                    pVar.k(28, 0);
                    a1.n(pVar, obj, n0Var);
                    return;
                }
                if (EnumSet.class.isAssignableFrom(cls)) {
                    Field field2 = n.f10095p;
                    if (field2 == null) {
                        throw new RuntimeException("Could not access (reflection) the private field *elementType* (enumClass) from: class java.util.EnumSet");
                    }
                    try {
                        n0Var.p(pVar, 22, (Class) field2.get(obj));
                    } catch (Exception e10) {
                        throw new RuntimeException(e10);
                    }
                } else {
                    n0Var.o(pVar, cls);
                }
                n0Var.f10110j.f(pVar, (Collection) obj);
                return;
            }
            cls = superclass2;
        }
        n nVarC2 = n0Var.c(cls);
        pVar.j(24, cls.getName());
        nVarC2.c(pVar, 1, false, (Enum) obj);
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        switch (this.f10027b) {
            case 0:
                return (io.protostuff.j) this.c;
            case 1:
                return (io.protostuff.j) this.c;
            case 2:
                return (io.protostuff.j) this.c;
            case 3:
                return (io.protostuff.j) this.c;
            default:
                return (q0) this.c;
        }
    }

    @Override // io.protostuff.q
    public final void d(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        Object objA;
        Object objNewMessage;
        switch (this.f10027b) {
            case 0:
                int i9 = bVar.i();
                if (i9 != 15 && i9 != 17) {
                    throw new ProtostuffException("Corrupt input.");
                }
                n0 n0Var = this.f10198a;
                o0 o0VarH = h(bVar, this, n0Var);
                n0Var.f10110j.d(bVar, o0VarH);
                e(o0VarH.f10142a, obj);
                return;
            case 1:
                e(i(bVar, this, this.f10198a), obj);
                return;
            case 2:
                int i10 = bVar.i();
                if (i10 == 127) {
                    io.protostuff.q qVarA = this.f10198a.l(bVar).a();
                    objNewMessage = qVarA.newMessage();
                    qVarA.d(bVar, objNewMessage);
                } else {
                    if (i10 == 2) {
                        objA = p1.f10147f.a(bVar);
                    } else if (i10 == 12) {
                        objA = p1.c.a(bVar);
                    } else if (i10 != 13) {
                        switch (i10) {
                            case 4:
                                objA = p1.f10156o.a(bVar);
                                break;
                            case 5:
                                objA = p1.f10154m.a(bVar);
                                break;
                            case 6:
                                objA = p1.f10155n.a(bVar);
                                break;
                            case 7:
                                objA = p1.f10153l.a(bVar);
                                break;
                            case 8:
                                objA = p1.f10152k.a(bVar);
                                break;
                            default:
                                throw new ProtostuffException("Corrupt input.");
                        }
                    } else {
                        objA = p1.d.a(bVar);
                    }
                    objNewMessage = objA;
                    if (bVar.i() != 0) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                }
                e(objNewMessage, obj);
                return;
            case 3:
                e(j(bVar, this, obj, this.f10198a), obj);
                return;
            default:
                if (24 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                n nVarJ = this.f10198a.j(bVar);
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                Enum enumB = nVarJ.b(bVar);
                if (bVar.i() != 0) {
                    throw new ProtostuffException("Corrupt input.");
                }
                e(enumB, obj);
                return;
        }
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        switch (this.f10027b) {
            case 0:
                Class<?> componentType = obj.getClass().getComponentType();
                int i9 = 1;
                while (componentType.isArray()) {
                    i9++;
                    componentType = componentType.getComponentType();
                }
                n0 n0Var = this.f10198a;
                ((j) n0Var).getClass();
                pVar.j(15, componentType.getName());
                pVar.k(3, ((Object[]) obj).length);
                pVar.k(2, i9);
                n0Var.f10111k.f(pVar, obj);
                break;
            case 1:
                l(pVar, obj, this.f10198a);
                break;
            case 2:
                Class<?> cls = obj.getClass();
                p1 p1Var = (p1) p1.f10145b.get(cls.getName());
                if (p1Var == null) {
                    this.f10198a.r(pVar, 127, cls).a().f(pVar, obj);
                } else {
                    p1Var.d(pVar, p1Var.f10165a, obj, false);
                }
                break;
            case 3:
                m(pVar, obj, this.f10198a);
                break;
            default:
                Class<?> cls2 = obj.getClass();
                Class<? super Object> superclass = cls2.getSuperclass();
                n0 n0Var2 = this.f10198a;
                if (superclass != null && cls2.getSuperclass().isEnum()) {
                    n nVarC = n0Var2.c(cls2.getSuperclass());
                    n0Var2.p(pVar, 24, cls2.getSuperclass());
                    nVarC.c(pVar, 1, false, (Enum) obj);
                } else {
                    n nVarC2 = n0Var2.c(cls2);
                    pVar.j(24, cls2.getName());
                    nVarC2.c(pVar, 1, false, (Enum) obj);
                }
                break;
        }
    }
}
