package b2;

import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import s1.n0;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f2442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Field f2443c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Class f2444e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Type f2445f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Class f2446g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f2447h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2448i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f2450l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final char[] f2451m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f2452n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f2453o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2454p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final String f2455q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String[] f2456r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f2457s;

    public d(String str, Class cls, Class cls2, Type type, Field field, int i7, int i10, int i11) {
        this.d = 0;
        i7 = i7 < 0 ? 0 : i7;
        this.f2441a = str;
        this.f2446g = cls;
        this.f2444e = cls2;
        this.f2445f = type;
        this.f2442b = null;
        this.f2443c = field;
        this.d = i7;
        this.f2448i = i10;
        this.j = i11;
        this.f2452n = cls2.isEnum();
        if (field != null) {
            this.f2450l = Modifier.isTransient(field.getModifiers());
        } else {
            this.f2450l = false;
        }
        this.f2451m = b();
        if (field != null) {
            q.d0(field);
        }
        this.f2449k = "";
        t1.b bVar = field == null ? null : (t1.b) q.y(field);
        this.f2447h = false;
        this.f2453o = false;
        this.f2454p = false;
        this.f2455q = null;
        this.f2456r = new String[0];
        this.f2457s = (bVar == null || bVar.name().length() == 0) ? q.t(str) : q.u(str);
    }

    public static boolean d(Type[] typeArr, HashMap map) {
        if (map == null || map.size() == 0) {
            return false;
        }
        boolean z10 = false;
        for (int i7 = 0; i7 < typeArr.length; i7++) {
            Type type = typeArr[i7];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (d(actualTypeArguments, map)) {
                    typeArr[i7] = n0.a(new k(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z10 = true;
                }
            } else if ((type instanceof TypeVariable) && map.containsKey(type)) {
                typeArr[i7] = (Type) map.get(type);
                z10 = true;
            }
        }
        return z10;
    }

    public static boolean e(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z10 = false;
        for (int i7 = 0; i7 < typeArr.length; i7++) {
            Type type = typeArr[i7];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (e(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i7] = n0.a(new k(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType()));
                    z10 = true;
                }
            } else if (type instanceof TypeVariable) {
                for (int i10 = 0; i10 < typeVariableArr.length; i10++) {
                    if (type.equals(typeVariableArr[i10])) {
                        typeArr[i7] = typeArr2[i10];
                        z10 = true;
                    }
                }
            }
        }
        return z10;
    }

    public static Type f(Class cls, Type type, Type type2, HashMap map) {
        TypeVariable<Class<?>>[] typeParameters;
        ParameterizedType parameterizedType;
        if (cls != null && type != null) {
            if (type2 instanceof GenericArrayType) {
                Type genericComponentType = ((GenericArrayType) type2).getGenericComponentType();
                Type typeF = f(cls, type, genericComponentType, map);
                return genericComponentType != typeF ? Array.newInstance((Class<?>) q.z(typeF), 0).getClass() : type2;
            }
            if (q.R(type)) {
                if (type2 instanceof TypeVariable) {
                    ParameterizedType parameterizedType2 = (ParameterizedType) q.G(type);
                    TypeVariable typeVariable = (TypeVariable) type2;
                    TypeVariable[] typeParameters2 = q.z(parameterizedType2).getTypeParameters();
                    for (int i7 = 0; i7 < typeParameters2.length; i7++) {
                        if (typeParameters2[i7].getName().equals(typeVariable.getName())) {
                            return parameterizedType2.getActualTypeArguments()[i7];
                        }
                    }
                }
                if (type2 instanceof ParameterizedType) {
                    ParameterizedType parameterizedType3 = (ParameterizedType) type2;
                    Type[] actualTypeArguments = parameterizedType3.getActualTypeArguments();
                    boolean zD = d(actualTypeArguments, map);
                    if (!zD) {
                        if (type instanceof ParameterizedType) {
                            parameterizedType = (ParameterizedType) type;
                            typeParameters = cls.getTypeParameters();
                        } else if (cls.getGenericSuperclass() instanceof ParameterizedType) {
                            parameterizedType = (ParameterizedType) cls.getGenericSuperclass();
                            typeParameters = cls.getSuperclass().getTypeParameters();
                        } else {
                            typeParameters = type.getClass().getTypeParameters();
                            parameterizedType = parameterizedType3;
                        }
                        zD = e(actualTypeArguments, typeParameters, parameterizedType.getActualTypeArguments());
                    }
                    if (zD) {
                        return n0.a(new k(actualTypeArguments, parameterizedType3.getOwnerType(), parameterizedType3.getRawType()));
                    }
                }
            }
        }
        return type2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x0081  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0094 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d2  */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(d dVar) {
        Class<?> declaringClass;
        boolean z10;
        Class<?> cls;
        boolean z11;
        Class<?> cls2;
        Method method = dVar.f2442b;
        Method method2 = this.f2442b;
        Method method3 = dVar.f2442b;
        if (method == null || method2 == null || !method.isBridge() || method2.isBridge() || !method3.getName().equals(method2.getName())) {
            int i7 = this.d;
            int i10 = dVar.d;
            if (i7 < i10) {
                return -1;
            }
            if (i7 <= i10) {
                int iCompareTo = this.f2441a.compareTo(dVar.f2441a);
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                Class<?> declaringClass2 = null;
                Field field = this.f2443c;
                if (method2 != null) {
                    declaringClass = method2.getDeclaringClass();
                } else {
                    declaringClass = field != null ? field.getDeclaringClass() : null;
                }
                Field field2 = dVar.f2443c;
                if (method3 != null) {
                    declaringClass2 = method3.getDeclaringClass();
                } else if (field2 != null) {
                    declaringClass2 = field2.getDeclaringClass();
                }
                if (declaringClass == null || declaringClass2 == null || declaringClass == declaringClass2) {
                    z10 = false;
                    cls = this.f2444e;
                    if (field == null && field.getType() == cls) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    cls2 = dVar.f2444e;
                    if (field2 != null && field2.getType() == cls2) {
                        z10 = true;
                    }
                    if (z11 || z10) {
                        if (!z10 && !z11) {
                            return -1;
                        }
                        if (cls2.isPrimitive() || cls.isPrimitive()) {
                            if (!cls.isPrimitive() && !cls2.isPrimitive()) {
                                return -1;
                            }
                            if (cls2.getName().startsWith("java.") || cls.getName().startsWith("java.")) {
                                if (cls.getName().startsWith("java.") || cls2.getName().startsWith("java.")) {
                                    return cls.getName().compareTo(cls2.getName());
                                }
                                return -1;
                            }
                        }
                    }
                } else {
                    if (declaringClass.isAssignableFrom(declaringClass2)) {
                        return -1;
                    }
                    if (!declaringClass2.isAssignableFrom(declaringClass)) {
                        z10 = false;
                        cls = this.f2444e;
                        if (field == null) {
                            z11 = false;
                        } else {
                            z11 = false;
                        }
                        cls2 = dVar.f2444e;
                        if (field2 != null) {
                            z10 = true;
                        }
                        if (z11) {
                            if (!z10) {
                            }
                            if (cls2.isPrimitive()) {
                                if (!cls.isPrimitive()) {
                                }
                                if (cls2.getName().startsWith("java.")) {
                                }
                                if (cls.getName().startsWith("java.")) {
                                }
                                return cls.getName().compareTo(cls2.getName());
                            }
                            if (!cls.isPrimitive()) {
                            }
                            if (cls2.getName().startsWith("java.")) {
                            }
                            if (cls.getName().startsWith("java.")) {
                            }
                            return cls.getName().compareTo(cls2.getName());
                        }
                        if (!z10) {
                        }
                        if (cls2.isPrimitive()) {
                            if (!cls.isPrimitive()) {
                            }
                            if (cls2.getName().startsWith("java.")) {
                            }
                            if (cls.getName().startsWith("java.")) {
                            }
                            return cls.getName().compareTo(cls2.getName());
                        }
                        if (!cls.isPrimitive()) {
                        }
                        if (cls2.getName().startsWith("java.")) {
                        }
                        if (cls.getName().startsWith("java.")) {
                        }
                        return cls.getName().compareTo(cls2.getName());
                    }
                }
            }
        }
        return 1;
    }

    public final char[] b() {
        String str = this.f2441a;
        int length = str.length();
        char[] cArr = new char[length + 3];
        str.getChars(0, str.length(), cArr, 1);
        cArr[0] = '\"';
        cArr[length + 1] = '\"';
        cArr[length + 2] = ':';
        return cArr;
    }

    public final t1.b c() {
        return null;
    }

    public final String toString() {
        return this.f2441a;
    }

    public d(String str, Method method, Field field, Class cls, Type type, int i7, int i10, int i11, t1.b bVar, t1.b bVar2, String str2, HashMap map) {
        long jT;
        String str3;
        boolean zJsonDirect;
        boolean zIsFinal;
        Class<?> cls2;
        Type type2;
        Type[] actualTypeArguments;
        Class<?> cls3;
        Class<?> returnType;
        Type genericReturnType;
        this.d = 0;
        if (field != null) {
            String name = field.getName();
            if (name.equals(str)) {
                str = name;
            }
        }
        i7 = i7 < 0 ? 0 : i7;
        this.f2441a = str;
        this.f2442b = method;
        this.f2443c = field;
        this.d = i7;
        this.f2448i = i10;
        this.j = i11;
        if (field != null) {
            int modifiers = field.getModifiers();
            int i12 = modifiers & 1;
            this.f2450l = Modifier.isTransient(modifiers) || q.W(method);
        } else {
            this.f2450l = q.W(method);
        }
        if (str2 != null && str2.length() > 0) {
            this.f2449k = str2;
        } else {
            this.f2449k = "";
        }
        t1.b bVarC = c();
        if (bVarC != null && bVarC.name().length() != 0) {
            jT = q.u(str);
        } else {
            jT = q.t(str);
        }
        this.f2457s = jT;
        Type type3 = null;
        if (bVarC != null) {
            str3 = bVarC.format();
            str3 = str3.trim().length() == 0 ? null : str3;
            zJsonDirect = bVarC.jsonDirect();
            this.f2454p = bVarC.unwrapped();
            this.f2456r = bVarC.alternateNames();
        } else {
            this.f2454p = false;
            this.f2456r = new String[0];
            str3 = null;
            zJsonDirect = false;
        }
        this.f2455q = str3;
        this.f2451m = b();
        if (method != null) {
            q.d0(method);
        }
        if (field != null) {
            q.d0(field);
        }
        if (method != null) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 1) {
                zIsFinal = false;
                returnType = parameterTypes[0];
                genericReturnType = method.getGenericParameterTypes()[0];
            } else if (parameterTypes.length == 2 && (cls3 = parameterTypes[0]) == String.class && parameterTypes[1] == Object.class) {
                zIsFinal = false;
                returnType = cls3;
                genericReturnType = cls3;
            } else {
                zIsFinal = true;
                returnType = method.getReturnType();
                genericReturnType = method.getGenericReturnType();
            }
            this.f2446g = method.getDeclaringClass();
            cls2 = returnType;
            type2 = genericReturnType;
        } else {
            Class<?> type4 = field.getType();
            Type genericType = field.getGenericType();
            this.f2446g = field.getDeclaringClass();
            zIsFinal = Modifier.isFinal(field.getModifiers());
            cls2 = type4;
            type2 = genericType;
        }
        this.f2447h = zIsFinal;
        this.f2453o = zJsonDirect && cls2 == String.class;
        if (cls2 == Object.class && (type2 instanceof TypeVariable)) {
            TypeVariable typeVariable = (TypeVariable) type2;
            Class cls4 = typeVariable.getGenericDeclaration() instanceof Class ? (Class) typeVariable.getGenericDeclaration() : null;
            if (cls4 == cls) {
                actualTypeArguments = type instanceof ParameterizedType ? ((ParameterizedType) type).getActualTypeArguments() : null;
            } else {
                actualTypeArguments = null;
                for (Class superclass = cls; superclass != null && superclass != Object.class && superclass != cls4; superclass = superclass.getSuperclass()) {
                    Type genericSuperclass = superclass.getGenericSuperclass();
                    if (genericSuperclass instanceof ParameterizedType) {
                        Type[] actualTypeArguments2 = ((ParameterizedType) genericSuperclass).getActualTypeArguments();
                        e(actualTypeArguments2, superclass.getTypeParameters(), actualTypeArguments);
                        actualTypeArguments = actualTypeArguments2;
                    }
                }
            }
            if (actualTypeArguments != null && cls4 != null) {
                TypeVariable[] typeParameters = cls4.getTypeParameters();
                for (int i13 = 0; i13 < typeParameters.length; i13++) {
                    if (typeVariable.equals(typeParameters[i13])) {
                        type3 = actualTypeArguments[i13];
                        break;
                    }
                }
            }
            if (type3 != null) {
                this.f2444e = q.z(type3);
                this.f2445f = type3;
                this.f2452n = cls2.isEnum();
                return;
            }
        }
        boolean z10 = type2 instanceof Class;
        Class<?> cls5 = cls2;
        Type type5 = type2;
        if (!z10) {
            Type typeF = f(cls, type == null ? cls : type, type2, map);
            Class<?> clsZ = cls2;
            if (typeF != type2) {
                if (typeF instanceof ParameterizedType) {
                    clsZ = q.z(typeF);
                } else if (typeF instanceof Class) {
                    clsZ = cls2;
                    clsZ = q.z(typeF);
                }
            }
            clsZ = cls2;
            type5 = typeF;
            cls5 = clsZ;
        }
        this.f2445f = type5;
        this.f2444e = cls5;
        this.f2452n = cls5.isEnum();
    }
}
