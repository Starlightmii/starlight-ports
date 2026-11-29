package x1;

import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumSet;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public final class f implements f0, w1.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f10265b = new f(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f10266c = new f(1);
    public static final f d = new f(2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f10267e = new f(3);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final f f10268f = new f(4);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f10269g = new f(5);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final f f10270h = new f(6);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final f f10271i = new f(7);
    public static final f j = new f(8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final f f10272k = new f(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10273a;

    public /* synthetic */ f(int i7) {
        this.f10273a = i7;
    }

    public static String e(v1.b bVar) {
        v1.g gVar = bVar.f9718e;
        int i7 = gVar.f9751a;
        if (i7 == 4) {
            String strS0 = gVar.s0();
            gVar.Q(16);
            return strS0;
        }
        if (i7 == 2) {
            String strT = gVar.T();
            gVar.Q(16);
            return strT;
        }
        Object objI = bVar.I(null);
        if (objI == null) {
            return null;
        }
        return objI.toString();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    public static Object f(v1.b bVar, Class cls, s1.b bVar2) {
        Object objB;
        List list;
        if (bVar2 == null) {
            return null;
        }
        List list2 = bVar2.f8777i;
        int size = list2.size();
        Object objNewInstance = Array.newInstance((Class<?>) cls, size);
        for (int i7 = 0; i7 < size; i7++) {
            Object objF = list2.get(i7);
            if (objF == bVar2) {
                Array.set(objNewInstance, i7, objNewInstance);
            } else if (cls.isArray()) {
                if (!cls.isInstance(objF)) {
                    objF = f(bVar, cls, (s1.b) objF);
                }
                Array.set(objNewInstance, i7, objF);
            } else {
                if (objF instanceof s1.b) {
                    s1.b bVar3 = (s1.b) objF;
                    int size2 = bVar3.f8777i.size();
                    int i10 = 0;
                    boolean z10 = false;
                    while (true) {
                        list = bVar3.f8777i;
                        if (i10 >= size2) {
                            break;
                        }
                        if (list.get(i10) == bVar2) {
                            bVar3.set(i7, objNewInstance);
                            z10 = true;
                        }
                        i10++;
                    }
                    if (z10) {
                        objB = list.toArray();
                    } else {
                        objB = null;
                    }
                } else {
                    objB = null;
                }
                if (objB == null) {
                    objB = b2.q.b(objF, cls, bVar.f9716b);
                }
                Array.set(objNewInstance, i7, objB);
            }
        }
        bVar2.j = objNewInstance;
        bVar2.f8778k = cls;
        return objNewInstance;
    }

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
        Type type2;
        int i10 = i7;
        switch (this.f10273a) {
            case 0:
                n0 n0Var = xVar.j;
                if (obj instanceof AtomicInteger) {
                    n0Var.L(((AtomicInteger) obj).get());
                    return;
                }
                if (obj instanceof AtomicLong) {
                    n0Var.M(((AtomicLong) obj).get());
                    return;
                }
                if (obj instanceof AtomicBoolean) {
                    n0Var.b(((AtomicBoolean) obj).get() ? "true" : "false");
                    return;
                }
                if (obj == null) {
                    n0Var.P(o0.WriteNullListAsEmpty);
                    return;
                }
                int i11 = 0;
                if (obj instanceof AtomicIntegerArray) {
                    AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
                    int length = atomicIntegerArray.length();
                    n0Var.write(91);
                    while (i11 < length) {
                        int i12 = atomicIntegerArray.get(i11);
                        if (i11 != 0) {
                            n0Var.write(44);
                        }
                        n0Var.L(i12);
                        i11++;
                    }
                    n0Var.write(93);
                    return;
                }
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                int length2 = atomicLongArray.length();
                n0Var.write(91);
                while (i11 < length2) {
                    long j3 = atomicLongArray.get(i11);
                    if (i11 != 0) {
                        n0Var.write(44);
                    }
                    n0Var.M(j3);
                    i11++;
                }
                n0Var.write(93);
                return;
            case 1:
                n0 n0Var2 = xVar.j;
                Boolean bool = (Boolean) obj;
                if (bool == null) {
                    n0Var2.P(o0.WriteNullBooleanAsFalse);
                    return;
                } else if (bool.booleanValue()) {
                    n0Var2.write("true");
                    return;
                } else {
                    n0Var2.write("false");
                    return;
                }
            case 2:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byte[] bArrArray = byteBuffer.array();
                n0 n0Var3 = xVar.j;
                n0Var3.write(123);
                n0Var3.F("array");
                n0Var3.D(bArrArray);
                n0Var3.I("limit", byteBuffer.limit(), ',');
                n0Var3.I("position", byteBuffer.position(), ',');
                n0Var3.write(125);
                return;
            case 3:
                n0 n0Var4 = xVar.j;
                Character ch = (Character) obj;
                if (ch == null) {
                    n0Var4.Q("");
                    return;
                } else if (ch.charValue() == 0) {
                    n0Var4.Q("\u0000");
                    return;
                } else {
                    n0Var4.Q(ch.toString());
                    return;
                }
            case 4:
                n0 n0Var5 = xVar.j;
                if (obj == null) {
                    n0Var5.P(o0.WriteNullListAsEmpty);
                    return;
                }
                o0 o0Var = o0.WriteClassName;
                Type typeD = (n0Var5.o(o0Var) || (o0Var.f10352a & i10) != 0) ? b2.q.D(type) : null;
                Collection collection = (Collection) obj;
                i0 i0Var = xVar.f10378n;
                int i13 = 0;
                xVar.l(i0Var, obj, obj2, 0);
                if (n0Var5.o(o0Var)) {
                    if (HashSet.class.isAssignableFrom(collection.getClass())) {
                        n0Var5.b("Set");
                    } else if (TreeSet.class == collection.getClass()) {
                        n0Var5.b("TreeSet");
                    }
                }
                try {
                    n0Var5.write(91);
                    for (Object obj3 : collection) {
                        int i14 = i13 + 1;
                        if (i13 != 0) {
                            n0Var5.write(44);
                        }
                        if (obj3 == null) {
                            n0Var5.N();
                        } else {
                            Class<?> cls = obj3.getClass();
                            if (cls == Integer.class) {
                                n0Var5.L(((Integer) obj3).intValue());
                            } else {
                                if (cls == Long.class) {
                                    n0Var5.M(((Long) obj3).longValue());
                                    if (n0Var5.o(o0.WriteClassName)) {
                                        n0Var5.write(76);
                                    }
                                } else {
                                    f0 f0VarE = xVar.f10374i.e(cls);
                                    if (o0.b(i10, o0.WriteClassName) && (f0VarE instanceof y)) {
                                        type2 = typeD;
                                        ((y) f0VarE).m(xVar, obj3, Integer.valueOf(i13), type2, i10, false);
                                    } else {
                                        type2 = typeD;
                                        f0VarE.a(xVar, obj3, Integer.valueOf(i13), type2, i7);
                                    }
                                }
                                i10 = i7;
                                typeD = type2;
                                i13 = i14;
                            }
                        }
                        type2 = typeD;
                        i10 = i7;
                        typeD = type2;
                        i13 = i14;
                    }
                    n0Var5.write(93);
                    return;
                } finally {
                    xVar.f10378n = i0Var;
                }
            case 5:
                n0 n0Var6 = xVar.j;
                Number number = (Number) obj;
                if (number == null) {
                    n0Var6.P(o0.WriteNullNumberAsZero);
                    return;
                }
                if (obj instanceof Long) {
                    n0Var6.M(number.longValue());
                } else {
                    n0Var6.L(number.intValue());
                }
                if (n0Var6.o(o0.WriteClassName)) {
                    Class<?> cls2 = number.getClass();
                    if (cls2 == Byte.class) {
                        n0Var6.write(66);
                        return;
                    } else {
                        if (cls2 == Short.class) {
                            n0Var6.write(83);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                n0 n0Var7 = xVar.j;
                if (obj == null) {
                    n0Var7.P(o0.WriteNullNumberAsZero);
                    return;
                }
                long jLongValue = ((Long) obj).longValue();
                n0Var7.M(jLongValue);
                if (!n0Var7.o(o0.WriteClassName) || jLongValue > 2147483647L || jLongValue < -2147483648L || type == Long.class || type == Long.TYPE) {
                    return;
                }
                n0Var7.write(76);
                return;
            case 7:
                n0 n0Var8 = xVar.j;
                Object[] objArr = (Object[]) obj;
                if (obj == null) {
                    n0Var8.P(o0.WriteNullListAsEmpty);
                    return;
                }
                int length3 = objArr.length;
                int i15 = length3 - 1;
                if (i15 == -1) {
                    n0Var8.b(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                    return;
                }
                i0 i0Var2 = xVar.f10378n;
                xVar.l(i0Var2, obj, obj2, 0);
                try {
                    n0Var8.write(91);
                    if (n0Var8.o(o0.PrettyFormat)) {
                        xVar.f10375k++;
                        xVar.k();
                        for (int i16 = 0; i16 < length3; i16++) {
                            if (i16 != 0) {
                                n0Var8.write(44);
                                xVar.k();
                            }
                            xVar.q(objArr[i16], Integer.valueOf(i16));
                        }
                        xVar.f10375k--;
                        xVar.k();
                        n0Var8.write(93);
                    } else {
                        f0 f0VarE2 = null;
                        Class<?> cls3 = null;
                        for (int i17 = 0; i17 < i15; i17++) {
                            Object obj4 = objArr[i17];
                            if (obj4 == null) {
                                n0Var8.b("null,");
                            } else {
                                if (xVar.g(obj4)) {
                                    xVar.p(obj4);
                                } else {
                                    Class<?> cls4 = obj4.getClass();
                                    if (cls4 == cls3) {
                                        f0VarE2.a(xVar, obj4, Integer.valueOf(i17), null, 0);
                                    } else {
                                        f0VarE2 = xVar.f10374i.e(cls4);
                                        f0VarE2.a(xVar, obj4, Integer.valueOf(i17), null, 0);
                                        cls3 = cls4;
                                    }
                                }
                                n0Var8.write(44);
                            }
                        }
                        Object obj5 = objArr[i15];
                        if (obj5 == null) {
                            n0Var8.b("null]");
                        } else {
                            if (xVar.g(obj5)) {
                                xVar.p(obj5);
                            } else {
                                xVar.q(obj5, Integer.valueOf(i15));
                            }
                            n0Var8.write(93);
                        }
                    }
                    return;
                } finally {
                    xVar.f10378n = i0Var2;
                }
            case 8:
                xVar.m(obj instanceof AtomicReference ? ((AtomicReference) obj).get() : ((Reference) obj).get());
                return;
            default:
                String str = (String) obj;
                n0 n0Var9 = xVar.j;
                if (str == null) {
                    n0Var9.P(o0.WriteNullStringAsEmpty);
                    return;
                } else {
                    n0Var9.Q(str);
                    return;
                }
        }
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:264:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.concurrent.atomic.AtomicLongArray] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.concurrent.atomic.AtomicIntegerArray] */
    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        Boolean boolG;
        Collection arrayList;
        Class<?> cls;
        Collection collection;
        Integer numM;
        Integer num;
        Long lO;
        Type componentType;
        Class clsZ;
        switch (this.f10273a) {
            case 0:
                v1.g gVar = bVar.f9718e;
                Object atomicLongArray = 0;
                if (gVar.f9751a == 8) {
                    gVar.Q(16);
                } else {
                    s1.b bVar2 = new s1.b();
                    bVar.J(null, bVar2);
                    int i7 = 0;
                    List list = bVar2.f8777i;
                    if (type == AtomicIntegerArray.class) {
                        atomicLongArray = new AtomicIntegerArray(list.size());
                        while (i7 < list.size()) {
                            atomicLongArray.set(i7, b2.q.m(list.get(i7)).intValue());
                            i7++;
                        }
                    } else {
                        atomicLongArray = new AtomicLongArray(list.size());
                        while (i7 < list.size()) {
                            atomicLongArray.set(i7, b2.q.o(list.get(i7)).longValue());
                            i7++;
                        }
                    }
                }
                return atomicLongArray;
            case 1:
                v1.g gVar2 = bVar.f9718e;
                try {
                    int i10 = gVar2.f9751a;
                    if (i10 == 6) {
                        gVar2.Q(16);
                        boolG = Boolean.TRUE;
                    } else if (i10 == 7) {
                        gVar2.Q(16);
                        boolG = Boolean.FALSE;
                    } else if (i10 == 2) {
                        int iG = gVar2.G();
                        gVar2.Q(16);
                        boolG = iG == 1 ? Boolean.TRUE : Boolean.FALSE;
                    } else {
                        Object objI = bVar.I(null);
                        if (objI == null) {
                            return null;
                        }
                        boolG = b2.q.g(objI);
                    }
                    return type == AtomicBoolean.class ? new AtomicBoolean(boolG.booleanValue()) : boolG;
                } catch (Exception e10) {
                    throw new s1.d(okio.a.g(obj, "parseBoolean error, field : "), e10);
                }
            case 2:
                bVar.M(null, ra.i.class).getClass();
                throw new ClassCastException();
            case 3:
                Object objH = bVar.H();
                if (objH == null) {
                    return null;
                }
                return b2.q.i(objH);
            case 4:
                v1.g gVar3 = bVar.f9718e;
                int i11 = gVar3.f9751a;
                if (i11 == 8) {
                    gVar3.Q(16);
                    return null;
                }
                if (type == s1.b.class) {
                    Collection bVar3 = new s1.b();
                    bVar.J(null, bVar3);
                    return bVar3;
                }
                if (i11 == 21) {
                    gVar3.P();
                    Class clsM = b2.q.M(type);
                    if (clsM == AbstractCollection.class || clsM == Collection.class || clsM.isAssignableFrom(HashSet.class)) {
                        arrayList = new HashSet();
                    } else if (clsM.isAssignableFrom(LinkedHashSet.class)) {
                        arrayList = new LinkedHashSet();
                    } else if (clsM.isAssignableFrom(TreeSet.class)) {
                        arrayList = new TreeSet();
                    } else if (clsM.isAssignableFrom(EnumSet.class)) {
                        arrayList = EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
                    } else {
                        try {
                            collection = (Set) clsM.newInstance();
                            arrayList = collection;
                        } catch (Exception unused) {
                            throw new s1.d("create instance error, class ".concat(clsM.getName()));
                        }
                    }
                } else {
                    Class clsM2 = b2.q.M(type);
                    if (clsM2 == AbstractCollection.class || clsM2 == Collection.class) {
                        arrayList = new ArrayList();
                    } else if (clsM2.isAssignableFrom(HashSet.class)) {
                        arrayList = new HashSet();
                    } else if (clsM2.isAssignableFrom(LinkedHashSet.class)) {
                        arrayList = new LinkedHashSet();
                    } else if (clsM2.isAssignableFrom(TreeSet.class)) {
                        arrayList = new TreeSet();
                    } else if (clsM2.isAssignableFrom(ArrayList.class)) {
                        arrayList = new ArrayList();
                    } else if (clsM2.isAssignableFrom(EnumSet.class)) {
                        arrayList = EnumSet.noneOf((Class) (type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments()[0] : Object.class));
                    } else if (clsM2.isAssignableFrom(Queue.class) || ((cls = b2.q.L) != null && clsM2.isAssignableFrom(cls))) {
                        arrayList = new LinkedList();
                    } else {
                        try {
                            collection = (Collection) clsM2.newInstance();
                            arrayList = collection;
                        } catch (Exception unused2) {
                            throw new s1.d("create instance error, class ".concat(clsM2.getName()));
                        }
                    }
                }
                Collection collection2 = arrayList;
                bVar.K(b2.q.D(type), collection2, obj);
                return collection2;
            case 5:
                v1.g gVar4 = bVar.f9718e;
                int i12 = gVar4.f9751a;
                if (i12 == 8) {
                    gVar4.Q(16);
                    return null;
                }
                try {
                    if (i12 != 2) {
                        if (i12 == 3) {
                            Integer numValueOf = Integer.valueOf(b2.q.O(gVar4.o()));
                            gVar4.Q(16);
                            num = numValueOf;
                        } else if (i12 == 12) {
                            Map eVar = new s1.e(true);
                            bVar.N(null, eVar);
                            numM = b2.q.m(eVar);
                        } else {
                            numM = b2.q.m(bVar.I(null));
                        }
                        if (type == AtomicInteger.class) {
                            return new AtomicInteger(num.intValue());
                        }
                        return num;
                    }
                    int iG2 = gVar4.G();
                    gVar4.Q(16);
                    numM = Integer.valueOf(iG2);
                    num = numM;
                    if (type == AtomicInteger.class) {
                        return new AtomicInteger(num.intValue());
                    }
                    return num;
                } catch (Exception e11) {
                    throw new s1.d(obj != null ? okio.a.g(obj, "parseInt error, field : ") : "parseInt error", e11);
                }
            case 6:
                v1.g gVar5 = bVar.f9718e;
                try {
                    int i13 = gVar5.f9751a;
                    if (i13 == 2) {
                        long jM = gVar5.M();
                        gVar5.Q(16);
                        lO = Long.valueOf(jM);
                    } else if (i13 == 3) {
                        Long lValueOf = Long.valueOf(b2.q.a0(gVar5.o()));
                        gVar5.Q(16);
                        lO = lValueOf;
                    } else {
                        if (i13 == 12) {
                            Map eVar2 = new s1.e(true);
                            bVar.N(null, eVar2);
                            lO = b2.q.o(eVar2);
                        } else {
                            lO = b2.q.o(bVar.I(null));
                        }
                        if (lO == null) {
                            return null;
                        }
                    }
                    return type == AtomicLong.class ? new AtomicLong(lO.longValue()) : lO;
                } catch (Exception e12) {
                    throw new s1.d(okio.a.g(obj, "parseLong error, field : "), e12);
                }
            case 7:
                v1.g gVar6 = bVar.f9718e;
                int i14 = gVar6.f9751a;
                Type type2 = null;
                if (i14 == 8) {
                    gVar6.Q(16);
                    return null;
                }
                if (i14 == 4 || i14 == 26) {
                    byte[] bArrW0 = gVar6.w0();
                    gVar6.Q(16);
                    if (bArrW0.length != 0 || type == byte[].class) {
                        return bArrW0;
                    }
                    return null;
                }
                if (type instanceof GenericArrayType) {
                    componentType = ((GenericArrayType) type).getGenericComponentType();
                    if (componentType instanceof TypeVariable) {
                        TypeVariable typeVariable = (TypeVariable) componentType;
                        ParameterizedType parameterizedType = bVar.f9719f.f9768e;
                        if (parameterizedType != null) {
                            Type rawType = parameterizedType.getRawType();
                            if (rawType instanceof Class) {
                                TypeVariable[] typeParameters = ((Class) rawType).getTypeParameters();
                                for (int i15 = 0; i15 < typeParameters.length; i15++) {
                                    if (typeParameters[i15].getName().equals(typeVariable.getName())) {
                                        type2 = parameterizedType.getActualTypeArguments()[i15];
                                    }
                                }
                            }
                            clsZ = type2 instanceof Class ? (Class) type2 : Object.class;
                        } else {
                            clsZ = b2.q.z(typeVariable.getBounds()[0]);
                        }
                    } else {
                        clsZ = b2.q.z(componentType);
                    }
                } else {
                    componentType = ((Class) type).getComponentType();
                    clsZ = componentType;
                }
                s1.b bVar4 = new s1.b();
                bVar.K(componentType, bVar4, obj);
                return f(bVar, clsZ, bVar4);
            case 8:
                ParameterizedType parameterizedType2 = (ParameterizedType) type;
                Object objM = bVar.M(null, parameterizedType2.getActualTypeArguments()[0]);
                Type rawType2 = parameterizedType2.getRawType();
                if (rawType2 == AtomicReference.class) {
                    return new AtomicReference(objM);
                }
                if (rawType2 == WeakReference.class) {
                    return new WeakReference(objM);
                }
                if (rawType2 == SoftReference.class) {
                    return new SoftReference(objM);
                }
                throw new UnsupportedOperationException(rawType2.toString());
            default:
                if (type == StringBuffer.class) {
                    v1.g gVar7 = bVar.f9718e;
                    if (gVar7.f9751a == 4) {
                        String strS0 = gVar7.s0();
                        gVar7.Q(16);
                        return new StringBuffer(strS0);
                    }
                    Object objI2 = bVar.I(null);
                    if (objI2 == null) {
                        return null;
                    }
                    return new StringBuffer(objI2.toString());
                }
                if (type != StringBuilder.class) {
                    return e(bVar);
                }
                v1.g gVar8 = bVar.f9718e;
                if (gVar8.f9751a == 4) {
                    String strS1 = gVar8.s0();
                    gVar8.Q(16);
                    return new StringBuilder(strS1);
                }
                Object objI3 = bVar.I(null);
                if (objI3 == null) {
                    return null;
                }
                return new StringBuilder(objI3.toString());
        }
    }

    @Override // w1.r
    public final int d() {
        switch (this.f10273a) {
            case 0:
                return 14;
            case 1:
                return 6;
            case 2:
                return 14;
            case 3:
                return 4;
            case 4:
                return 14;
            case 5:
                return 2;
            case 6:
                return 2;
            case 7:
                return 14;
            case 8:
                return 12;
            default:
                return 4;
        }
    }
}
