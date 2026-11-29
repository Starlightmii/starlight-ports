package zg;

import androidx.core.view.z;
import com.heytap.mcssdk.mode.Message;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.lang3.ObjectUtils$Null;
import org.apache.commons.lang3.e;
import org.apache.commons.lang3.l;
import org.apache.commons.lang3.n;
import ta.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13814a = new b((String) null, (String) null, " & ", new z(16));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f13815b = new b((String) null, (String) null, ", ", new z(17));
    public static final b c = new b("<", ">", ", ", new z(18));

    static {
        ObjectUtils$Null objectUtils$Null = n.f12371a;
    }

    public static String a(Class cls) {
        if (cls.isArray()) {
            return m(cls.getComponentType()) + "[]";
        }
        for (TypeVariable typeVariable : cls.getTypeParameters()) {
            for (Type type : typeVariable.getBounds()) {
                if (type.getTypeName().contains(cls.getName())) {
                    return cls.getSimpleName().concat("(cycle)");
                }
            }
        }
        StringBuilder sb2 = new StringBuilder();
        if (cls.getEnclosingClass() != null) {
            sb2.append(a(cls.getEnclosingClass()));
            sb2.append('.');
            sb2.append(cls.getSimpleName());
        } else {
            sb2.append(cls.getName());
        }
        if (cls.getTypeParameters().length > 0) {
            f13815b.e(cls.getTypeParameters(), sb2);
        }
        return sb2.toString();
    }

    public static Type b(Class cls, Class cls2) {
        Class clsF;
        if (cls2.isInterface()) {
            Type type = null;
            for (Type type2 : cls.getGenericInterfaces()) {
                if (type2 instanceof ParameterizedType) {
                    clsF = f((ParameterizedType) type2);
                } else {
                    if (!(type2 instanceof Class)) {
                        throw new IllegalStateException("Unexpected generic interface type found: " + type2);
                    }
                    clsF = (Class) type2;
                }
                if (i(clsF, cls2) && j(type, clsF)) {
                    type = type2;
                }
            }
            if (type != null) {
                return type;
            }
        }
        return cls.getGenericSuperclass();
    }

    public static Type[] c(TypeVariable typeVariable) {
        Objects.requireNonNull(typeVariable, "typeVariable");
        return l(typeVariable.getBounds());
    }

    public static Type[] d(WildcardType wildcardType) {
        Objects.requireNonNull(wildcardType, "wildcardType");
        Type[] lowerBounds = wildcardType.getLowerBounds();
        return lowerBounds.length == 0 ? new Type[]{null} : lowerBounds;
    }

    public static Type[] e(WildcardType wildcardType) {
        Objects.requireNonNull(wildcardType, "wildcardType");
        return l(wildcardType.getUpperBounds());
    }

    public static Class f(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        if (rawType instanceof Class) {
            return (Class) rawType;
        }
        throw new IllegalStateException("Type of rawType: " + rawType);
    }

    public static Map g(ParameterizedType parameterizedType, Class cls, Map map) {
        Map map2;
        Class clsF = f(parameterizedType);
        if (!i(clsF, cls)) {
            return null;
        }
        Type ownerType = parameterizedType.getOwnerType();
        if (ownerType instanceof ParameterizedType) {
            ParameterizedType parameterizedType2 = (ParameterizedType) ownerType;
            map2 = g(parameterizedType2, f(parameterizedType2), map);
        } else {
            map2 = map == null ? new HashMap() : new HashMap(map);
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        TypeVariable[] typeParameters = clsF.getTypeParameters();
        for (int i9 = 0; i9 < typeParameters.length; i9++) {
            Type type = actualTypeArguments[i9];
            map2.put(typeParameters[i9], (Type) map2.getOrDefault(type, type));
        }
        return cls.equals(clsF) ? map2 : h(b(clsF, cls), cls, map2);
    }

    public static Map h(Type type, Class cls, Map map) {
        if (type instanceof Class) {
            Class cls2 = (Class) type;
            if (!i(cls2, cls)) {
                return null;
            }
            if (cls2.isPrimitive()) {
                if (cls.isPrimitive()) {
                    return new HashMap();
                }
                HashMap map2 = l.f12367a;
                if (cls2.isPrimitive()) {
                    cls2 = (Class) l.f12367a.get(cls2);
                }
            }
            HashMap map3 = map == null ? new HashMap() : new HashMap(map);
            return cls.equals(cls2) ? map3 : h(b(cls2, cls), cls, map3);
        }
        if (type instanceof ParameterizedType) {
            return g((ParameterizedType) type, cls, map);
        }
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (cls.isArray()) {
                cls = cls.getComponentType();
            }
            return h(genericComponentType, cls, map);
        }
        int i9 = 0;
        if (type instanceof WildcardType) {
            Type[] typeArrE = e((WildcardType) type);
            int length = typeArrE.length;
            while (i9 < length) {
                Type type2 = typeArrE[i9];
                if (i(type2, cls)) {
                    return h(type2, cls, map);
                }
                i9++;
            }
            return null;
        }
        if (!(type instanceof TypeVariable)) {
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        Type[] typeArrC = c((TypeVariable) type);
        int length2 = typeArrC.length;
        while (i9 < length2) {
            Type type3 = typeArrC[i9];
            if (i(type3, cls)) {
                return h(type3, cls, map);
            }
            i9++;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:129:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0040 A[PHI: r8
      0x0040: PHI (r8v11 java.lang.Class<?>) = (r8v10 java.lang.Class<?>), (r8v10 java.lang.Class<?>), (r8v35 java.lang.Class<?>) binds: [B:18:0x0025, B:20:0x002b, B:24:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0057 A[PHI: r8
      0x0057: PHI (r8v12 java.lang.Class<?>) = (r8v11 java.lang.Class<?>), (r8v11 java.lang.Class<?>), (r8v34 java.lang.Class<?>) binds: [B:27:0x0044, B:29:0x004a, B:31:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:36:0x005f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x008e  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009e  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:86:0x0105  */
    /* JADX WARN: Code duplicated, block: B:93:0x0118  */
    public static boolean i(Type type, Class cls) {
        Class cls2;
        Class cls3;
        Class cls4;
        Class cls5;
        Class cls6;
        if (type == null) {
            return cls == null || !cls.isPrimitive();
        }
        if (cls == null) {
            return false;
        }
        if (cls.equals(type)) {
            return true;
        }
        if (!(type instanceof Class)) {
            if (type instanceof ParameterizedType) {
                return i(f((ParameterizedType) type), cls);
            }
            if (type instanceof TypeVariable) {
                for (Type type2 : ((TypeVariable) type).getBounds()) {
                    if (i(type2, cls)) {
                        return true;
                    }
                }
                return false;
            }
            if (type instanceof GenericArrayType) {
                if (cls.equals(Object.class)) {
                    return true;
                }
                return cls.isArray() && i(((GenericArrayType) type).getGenericComponentType(), cls.getComponentType());
            }
            if (type instanceof WildcardType) {
                return false;
            }
            throw new IllegalStateException("found an unhandled type: " + type);
        }
        Class<?> cls7 = (Class) type;
        HashMap map = l.f12367a;
        if (cls7.isPrimitive() && !cls.isPrimitive()) {
            if (cls7.isPrimitive()) {
                cls7 = (Class) l.f12367a.get(cls7);
            }
            if (cls7 != null) {
                if (cls.isPrimitive()) {
                    if (cls7.equals(cls)) {
                        return true;
                    }
                    if (!cls7.isPrimitive()) {
                        return cls.isAssignableFrom(cls7);
                    }
                    if (cls.isPrimitive()) {
                        cls2 = Integer.TYPE;
                        if (!cls2.equals(cls7)) {
                            if (Long.TYPE.equals(cls)) {
                                return true;
                            }
                            return true;
                        }
                        cls3 = Long.TYPE;
                        if (cls3.equals(cls7)) {
                            if (Float.TYPE.equals(cls)) {
                                return true;
                            }
                            return true;
                        }
                        if (!Boolean.TYPE.equals(cls7)) {
                            cls4 = Double.TYPE;
                            if (!cls4.equals(cls7)) {
                                cls5 = Float.TYPE;
                                if (cls5.equals(cls7)) {
                                    return cls4.equals(cls);
                                }
                                if (Character.TYPE.equals(cls7)) {
                                    if (cls2.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                cls6 = Short.TYPE;
                                if (cls6.equals(cls7)) {
                                    if (cls2.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (Byte.TYPE.equals(cls7)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else {
                    if (cls7.equals(cls)) {
                        return true;
                    }
                    if (!cls7.isPrimitive()) {
                        return cls.isAssignableFrom(cls7);
                    }
                    if (cls.isPrimitive()) {
                        cls2 = Integer.TYPE;
                        if (!cls2.equals(cls7)) {
                            if (Long.TYPE.equals(cls)) {
                                return true;
                            }
                            return true;
                        }
                        cls3 = Long.TYPE;
                        if (cls3.equals(cls7)) {
                            if (Float.TYPE.equals(cls)) {
                                return true;
                            }
                            return true;
                        }
                        if (!Boolean.TYPE.equals(cls7)) {
                            cls4 = Double.TYPE;
                            if (!cls4.equals(cls7)) {
                                cls5 = Float.TYPE;
                                if (cls5.equals(cls7)) {
                                    return cls4.equals(cls);
                                }
                                if (Character.TYPE.equals(cls7)) {
                                    if (cls2.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                cls6 = Short.TYPE;
                                if (cls6.equals(cls7)) {
                                    if (cls2.equals(cls)) {
                                        return true;
                                    }
                                    return true;
                                }
                                if (Byte.TYPE.equals(cls7)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        } else if (cls.isPrimitive() || cls7.isPrimitive() || (cls7 = (Class) l.f12368b.get(cls7)) != null) {
            if (cls7.equals(cls)) {
                return true;
            }
            if (!cls7.isPrimitive()) {
                return cls.isAssignableFrom(cls7);
            }
            if (cls.isPrimitive()) {
                cls2 = Integer.TYPE;
                if (!cls2.equals(cls7)) {
                    cls3 = Long.TYPE;
                    if (cls3.equals(cls7)) {
                        if (Float.TYPE.equals(cls) || Double.TYPE.equals(cls)) {
                            return true;
                        }
                    } else if (!Boolean.TYPE.equals(cls7)) {
                        cls4 = Double.TYPE;
                        if (!cls4.equals(cls7)) {
                            cls5 = Float.TYPE;
                            if (cls5.equals(cls7)) {
                                return cls4.equals(cls);
                            }
                            if (Character.TYPE.equals(cls7)) {
                                if (cls2.equals(cls)) {
                                    return true;
                                }
                                return true;
                            }
                            cls6 = Short.TYPE;
                            if (cls6.equals(cls7)) {
                                if (cls2.equals(cls) || cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls)) {
                                    return true;
                                }
                            } else if (Byte.TYPE.equals(cls7) && (cls6.equals(cls) || cls2.equals(cls) || cls3.equals(cls) || cls5.equals(cls) || cls4.equals(cls))) {
                                return true;
                            }
                        }
                    }
                } else if (Long.TYPE.equals(cls) || Float.TYPE.equals(cls) || Double.TYPE.equals(cls)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean j(Type type, Type type2) {
        Type type3;
        Type type4;
        if (type2 == null || (type2 instanceof Class)) {
            return i(type, (Class) type2);
        }
        if (type2 instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type2;
            if (type == null) {
                return true;
            }
            if (!(type instanceof GenericArrayType)) {
                if (parameterizedType.equals(type)) {
                    return true;
                }
                Class clsF = f(parameterizedType);
                Map mapH = h(type, clsF, null);
                if (mapH != null) {
                    if (mapH.isEmpty()) {
                        return true;
                    }
                    Map mapG = g(parameterizedType, clsF, null);
                    for (TypeVariable typeVariable : mapG.keySet()) {
                        TypeVariable typeVariable2 = typeVariable;
                        while (true) {
                            type3 = (Type) mapG.get(typeVariable2);
                            if (!(type3 instanceof TypeVariable) || type3.equals(typeVariable2)) {
                                break;
                            }
                            typeVariable2 = (TypeVariable) type3;
                        }
                        while (true) {
                            type4 = (Type) mapH.get(typeVariable);
                            if (!(type4 instanceof TypeVariable) || type4.equals(typeVariable)) {
                                break;
                            }
                            typeVariable = (TypeVariable) type4;
                        }
                        if (type3 != null || !(type4 instanceof Class)) {
                            if (type4 == null || type3 == null || type3.equals(type4) || ((type3 instanceof WildcardType) && j(type4, type3))) {
                            }
                        }
                    }
                    return true;
                }
            }
            return false;
        }
        if (type2 instanceof GenericArrayType) {
            GenericArrayType genericArrayType = (GenericArrayType) type2;
            if (type == null || genericArrayType.equals(type)) {
                return true;
            }
            Type genericComponentType = genericArrayType.getGenericComponentType();
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (cls.isArray() && j(cls.getComponentType(), genericComponentType)) {
                    return true;
                }
            } else {
                if (type instanceof GenericArrayType) {
                    return j(((GenericArrayType) type).getGenericComponentType(), genericComponentType);
                }
                if (type instanceof WildcardType) {
                    for (Type type5 : e((WildcardType) type)) {
                        if (j(type5, genericArrayType)) {
                            return true;
                        }
                    }
                } else if (type instanceof TypeVariable) {
                    for (Type type6 : c((TypeVariable) type)) {
                        if (j(type6, genericArrayType)) {
                            return true;
                        }
                    }
                } else if (!(type instanceof ParameterizedType)) {
                    throw new IllegalStateException("found an unhandled type: " + type);
                }
            }
            return false;
        }
        if (!(type2 instanceof WildcardType)) {
            if (type2 instanceof TypeVariable) {
                return k(type, (TypeVariable) type2);
            }
            throw new IllegalStateException("found an unhandled type: " + type2);
        }
        WildcardType wildcardType = (WildcardType) type2;
        if (type == null || wildcardType.equals(type)) {
            return true;
        }
        Type[] typeArrE = e(wildcardType);
        Type[] typeArrD = d(wildcardType);
        if (!(type instanceof WildcardType)) {
            for (Type type7 : typeArrE) {
                boolean z10 = type7 instanceof TypeVariable;
                if (j(type, type7)) {
                }
            }
            for (Type type8 : typeArrD) {
                boolean z11 = type8 instanceof TypeVariable;
                if (j(type8, type)) {
                }
            }
            return true;
        }
        WildcardType wildcardType2 = (WildcardType) type;
        Type[] typeArrE2 = e(wildcardType2);
        Type[] typeArrD2 = d(wildcardType2);
        for (Type type9 : typeArrE) {
            boolean z12 = type9 instanceof TypeVariable;
            for (Type type10 : typeArrE2) {
                if (j(type10, type9)) {
                }
            }
        }
        for (Type type11 : typeArrD) {
            boolean z13 = type11 instanceof TypeVariable;
            for (Type type12 : typeArrD2) {
                if (j(type11, type12)) {
                }
            }
        }
        return true;
        return false;
    }

    public static boolean k(Type type, TypeVariable typeVariable) {
        if (type == null) {
            return true;
        }
        if (typeVariable == null) {
            return false;
        }
        if (typeVariable.equals(type)) {
            return true;
        }
        if (type instanceof TypeVariable) {
            for (Type type2 : c((TypeVariable) type)) {
                if (k(type2, typeVariable)) {
                    return true;
                }
            }
        }
        if ((type instanceof Class) || (type instanceof ParameterizedType) || (type instanceof GenericArrayType) || (type instanceof WildcardType)) {
            return false;
        }
        throw new IllegalStateException("found an unhandled type: " + type);
    }

    public static Type[] l(Type[] typeArr) {
        if (typeArr.length == 0) {
            return new Type[]{Object.class};
        }
        if (typeArr.length < 2) {
            return typeArr;
        }
        HashSet hashSet = new HashSet(typeArr.length);
        for (Type type : typeArr) {
            int length = typeArr.length;
            int i9 = 0;
            while (true) {
                if (i9 >= length) {
                    hashSet.add(type);
                    break;
                }
                Type type2 = typeArr[i9];
                if (type != type2 && j(type2, type)) {
                    break;
                }
                i9++;
            }
        }
        return (Type[]) hashSet.toArray(e.d);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01b7  */
    public static String m(Type type) {
        int i9;
        Object obj;
        Object objNewInstance;
        Objects.requireNonNull(type, Message.TYPE);
        if (type instanceof Class) {
            return a((Class) type);
        }
        if (!(type instanceof ParameterizedType)) {
            boolean z10 = type instanceof WildcardType;
            b bVar = f13814a;
            if (z10) {
                WildcardType wildcardType = (WildcardType) type;
                StringBuilder sb2 = new StringBuilder();
                sb2.append('?');
                Type[] lowerBounds = wildcardType.getLowerBounds();
                Type[] upperBounds = wildcardType.getUpperBounds();
                if (lowerBounds.length > 1 || (lowerBounds.length == 1 && lowerBounds[0] != null)) {
                    sb2.append(" super ");
                    bVar.e(lowerBounds, sb2);
                } else if (upperBounds.length > 1 || (upperBounds.length == 1 && !Object.class.equals(upperBounds[0]))) {
                    sb2.append(" extends ");
                    bVar.e(upperBounds, sb2);
                }
                return sb2.toString();
            }
            if (!(type instanceof TypeVariable)) {
                if (type instanceof GenericArrayType) {
                    return androidx.view.e.l(m(((GenericArrayType) type).getGenericComponentType()), "[]");
                }
                ObjectUtils$Null objectUtils$Null = n.f12371a;
                String name = type.getClass().getName();
                String hexString = Integer.toHexString(System.identityHashCode(type));
                StringBuilder sb3 = new StringBuilder(hexString.length() + name.length() + 1);
                sb3.append(name);
                sb3.append('@');
                sb3.append(hexString);
                throw new IllegalArgumentException(sb3.toString());
            }
            TypeVariable typeVariable = (TypeVariable) type;
            StringBuilder sb4 = new StringBuilder(typeVariable.getName());
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length > 0 && (bounds.length != 1 || !Object.class.equals(bounds[0]))) {
                Type type2 = bounds[0];
                if (type2 instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type2).getRawType();
                    if (!(rawType instanceof Class) || !((Class) rawType).isInterface()) {
                        sb4.append(" extends ");
                        bVar.e(bounds, sb4);
                    }
                } else {
                    sb4.append(" extends ");
                    bVar.e(bounds, sb4);
                }
            }
            return sb4.toString();
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        StringBuilder sb5 = new StringBuilder();
        Type ownerType = parameterizedType.getOwnerType();
        Class cls = (Class) parameterizedType.getRawType();
        if (ownerType == null) {
            sb5.append(cls.getName());
        } else {
            if (ownerType instanceof Class) {
                sb5.append(((Class) ownerType).getName());
            } else {
                sb5.append(ownerType);
            }
            sb5.append('.');
            sb5.append(cls.getSimpleName());
        }
        Type[] typeArr = (Type[]) Arrays.copyOf(parameterizedType.getActualTypeArguments(), parameterizedType.getActualTypeArguments().length);
        int[] iArr = new int[0];
        for (int i10 = 0; i10 < typeArr.length; i10++) {
            Type type3 = typeArr[i10];
            if ((type3 instanceof TypeVariable) && e.a(((TypeVariable) type3).getBounds(), parameterizedType)) {
                Class cls2 = Integer.TYPE;
                if (iArr != null) {
                    int length = Array.getLength(iArr);
                    objNewInstance = Array.newInstance(iArr.getClass().getComponentType(), length + 1);
                    System.arraycopy(iArr, 0, objNewInstance, 0, length);
                } else {
                    objNewInstance = Array.newInstance((Class<?>) cls2, 1);
                }
                int[] iArr2 = (int[]) objNewInstance;
                iArr2[iArr2.length - 1] = i10;
                iArr = iArr2;
            }
        }
        int length2 = iArr.length;
        b bVar2 = c;
        if (length2 > 0) {
            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
            for (int i11 = 0; i11 < iArr.length; i11++) {
                bVar2.e(new Object[]{actualTypeArguments[i11].toString()}, sb5);
            }
            if (actualTypeArguments == null) {
                obj = null;
            } else {
                int iB = e.b(actualTypeArguments);
                int[] iArr3 = (int[]) iArr.clone();
                Arrays.sort(iArr3);
                if (!e.c(iArr3)) {
                    int length3 = iArr3.length;
                    i9 = 0;
                    int i12 = iB;
                    while (true) {
                        length3--;
                        if (length3 < 0) {
                            break;
                        }
                        int i13 = iArr3[length3];
                        if (i13 < 0 || i13 >= iB) {
                            throw new IndexOutOfBoundsException(androidx.view.e.g(i13, "Index: ", iB, ", Length: "));
                        }
                        if (i13 < i12) {
                            i9++;
                            i12 = i13;
                        }
                    }
                } else {
                    i9 = 0;
                }
                int i14 = iB - i9;
                Object objNewInstance2 = Array.newInstance(actualTypeArguments.getClass().getComponentType(), i14);
                if (i9 < iB) {
                    int length4 = iArr3.length - 1;
                    while (length4 >= 0) {
                        int i15 = iArr3[length4];
                        int i16 = iB - i15;
                        if (i16 > 1) {
                            int i17 = i16 - 1;
                            i14 -= i17;
                            System.arraycopy(actualTypeArguments, i15 + 1, objNewInstance2, i14, i17);
                        }
                        length4--;
                        iB = i15;
                    }
                    if (iB > 0) {
                        System.arraycopy(actualTypeArguments, 0, objNewInstance2, 0, iB);
                    }
                }
                obj = objNewInstance2;
            }
            Type[] typeArr2 = (Type[]) ((Object[]) obj);
            if (typeArr2.length > 0) {
                bVar2.e(typeArr2, sb5);
            }
        } else {
            bVar2.e(parameterizedType.getActualTypeArguments(), sb5);
        }
        return sb5.toString();
    }
}
