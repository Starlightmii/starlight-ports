package b2;

import java.io.InputStream;
import java.io.Reader;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.compress.archivers.cpio.CpioConstants;
import s1.m0;
import w1.r;
import x1.j0;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {
    public static volatile HashMap A;
    public static volatile boolean B;
    public static Class D;
    public static final Class L;
    public static final w6.e M;
    public static final r2.b N;
    public static final w6.e O;
    public static final r2.b P;
    public static final w6.e Q;
    public static final r2.b R;
    public static final p S;
    public static Object T;
    public static boolean U;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final boolean f2500b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final boolean f2501c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static Method f2503f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Method f2505h;
    public static Class j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static Class f2508l;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static volatile Class f2515s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static volatile boolean f2516t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static volatile boolean f2517u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static volatile Constructor f2518v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static volatile Method f2519w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static volatile Method f2520x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static volatile Method f2521y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static volatile boolean f2522z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Pattern f2499a = Pattern.compile("\\.0*$");
    public static boolean d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static boolean f2502e = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static boolean f2504g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f2506i = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f2507k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Class f2509m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f2510n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static Class f2511o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static boolean f2512p = false;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static Method f2513q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f2514r = false;
    public static final ConcurrentHashMap C = new ConcurrentHashMap(CpioConstants.C_IRUSR, 0.75f, 1);
    public static boolean E = false;
    public static volatile Class F = null;
    public static volatile Class G = null;
    public static volatile boolean H = false;
    public static volatile Method I = null;
    public static volatile Field J = null;
    public static volatile Object K = null;

    static {
        f2500b = false;
        f2501c = false;
        L = null;
        try {
            f2500b = "true".equals(g.e("fastjson.compatibleWithJavaBean"));
            f2501c = "true".equals(g.e("fastjson.compatibleWithFieldName"));
        } catch (Throwable unused) {
        }
        try {
            L = Deque.class;
        } catch (Throwable unused2) {
        }
        M = new w6.e(4);
        N = new r2.b(5);
        O = new w6.e(5);
        P = new r2.b(6);
        Q = new w6.e(6);
        R = new r2.b(7);
        ConcurrentHashMap concurrentHashMap = C;
        Class cls = Byte.TYPE;
        concurrentHashMap.put("byte", cls);
        Class cls2 = Short.TYPE;
        concurrentHashMap.put("short", cls2);
        Class cls3 = Integer.TYPE;
        concurrentHashMap.put("int", cls3);
        Class cls4 = Long.TYPE;
        concurrentHashMap.put("long", cls4);
        Class cls5 = Float.TYPE;
        concurrentHashMap.put("float", cls5);
        Class cls6 = Double.TYPE;
        concurrentHashMap.put("double", cls6);
        Class cls7 = Boolean.TYPE;
        concurrentHashMap.put("boolean", cls7);
        Class cls8 = Character.TYPE;
        concurrentHashMap.put("char", cls8);
        concurrentHashMap.put("[byte", byte[].class);
        concurrentHashMap.put("[short", short[].class);
        concurrentHashMap.put("[int", int[].class);
        concurrentHashMap.put("[long", long[].class);
        concurrentHashMap.put("[float", float[].class);
        concurrentHashMap.put("[double", double[].class);
        concurrentHashMap.put("[boolean", boolean[].class);
        concurrentHashMap.put("[char", char[].class);
        concurrentHashMap.put("[B", byte[].class);
        concurrentHashMap.put("[S", short[].class);
        concurrentHashMap.put("[I", int[].class);
        concurrentHashMap.put("[J", long[].class);
        concurrentHashMap.put("[F", float[].class);
        concurrentHashMap.put("[D", double[].class);
        concurrentHashMap.put("[C", char[].class);
        concurrentHashMap.put("[Z", boolean[].class);
        Class[] clsArr = {Object.class, Cloneable.class, Y("java.lang.AutoCloseable"), Exception.class, RuntimeException.class, IllegalAccessError.class, IllegalAccessException.class, IllegalArgumentException.class, IllegalMonitorStateException.class, IllegalStateException.class, IllegalThreadStateException.class, IndexOutOfBoundsException.class, InstantiationError.class, InstantiationException.class, InternalError.class, InterruptedException.class, LinkageError.class, NegativeArraySizeException.class, NoClassDefFoundError.class, NoSuchFieldError.class, NoSuchFieldException.class, NoSuchMethodError.class, NoSuchMethodException.class, NullPointerException.class, NumberFormatException.class, OutOfMemoryError.class, SecurityException.class, StackOverflowError.class, StringIndexOutOfBoundsException.class, TypeNotPresentException.class, VerifyError.class, StackTraceElement.class, HashMap.class, LinkedHashMap.class, Hashtable.class, TreeMap.class, IdentityHashMap.class, WeakHashMap.class, LinkedHashMap.class, HashSet.class, LinkedHashSet.class, TreeSet.class, ArrayList.class, TimeUnit.class, ConcurrentHashMap.class, AtomicInteger.class, AtomicLong.class, Collections.EMPTY_MAP.getClass(), Boolean.class, Character.class, Byte.class, Short.class, Integer.class, Long.class, Float.class, Double.class, Number.class, String.class, BigDecimal.class, BigInteger.class, BitSet.class, Calendar.class, Date.class, Locale.class, UUID.class, SimpleDateFormat.class, s1.e.class, s1.f.class, s1.b.class};
        for (int i7 = 0; i7 < 69; i7++) {
            Class cls9 = clsArr[i7];
            if (cls9 != null) {
                concurrentHashMap.put(cls9.getName(), cls9);
            }
        }
        j.a(R, concurrentHashMap);
        o oVar = new o(8);
        oVar.put(cls7, "Z");
        oVar.put(cls8, "C");
        oVar.put(cls, "B");
        oVar.put(cls2, "S");
        oVar.put(cls3, "I");
        oVar.put(cls4, "J");
        oVar.put(cls5, "F");
        oVar.put(cls6, "D");
        p pVar = new p(6);
        pVar.add("net.sf.cglib.proxy.Factory");
        pVar.add("org.springframework.cglib.proxy.Factory");
        pVar.add("javassist.util.proxy.ProxyObject");
        pVar.add("org.apache.ibatis.javassist.util.proxy.ProxyObject");
        pVar.add("org.hibernate.proxy.HibernateProxy");
        pVar.add("org.springframework.context.annotation.ConfigurationClassEnhancer$EnhancedConfiguration");
        S = pVar;
        U = false;
    }

    public static Class A(Type type) {
        if (!(type instanceof ParameterizedType)) {
            return Object.class;
        }
        Type type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
        if (type2 instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            if (upperBounds.length == 1) {
                type2 = upperBounds[0];
            }
        }
        if (!(type2 instanceof Class)) {
            throw new s1.d("can not create ASMParser");
        }
        Class cls = (Class) type2;
        if (Modifier.isPublic(cls.getModifiers())) {
            return cls;
        }
        throw new s1.d("can not create ASMParser");
    }

    public static Type B(Class cls) {
        return cls.getName().startsWith("java.") ? Object.class : D(E(cls));
    }

    public static Type C(ParameterizedType parameterizedType) {
        Type rawType = parameterizedType.getRawType();
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (rawType == Collection.class) {
            Type type = actualTypeArguments[0];
            if (!(type instanceof WildcardType)) {
                return type;
            }
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            return upperBounds.length > 0 ? upperBounds[0] : Object.class;
        }
        Class cls = (Class) rawType;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        int length = typeParameters.length;
        HashMap map = new HashMap(length);
        for (int i7 = 0; i7 < length; i7++) {
            map.put(typeParameters[i7], actualTypeArguments[i7]);
        }
        Type typeE = E(cls);
        if (!(typeE instanceof ParameterizedType)) {
            return B((Class) typeE);
        }
        Class clsM = M(typeE);
        Type[] actualTypeArguments2 = ((ParameterizedType) typeE).getActualTypeArguments();
        return actualTypeArguments2.length > 0 ? C(b0(clsM, actualTypeArguments2, map)) : B(clsM);
    }

    public static Type D(Type type) {
        if (type instanceof ParameterizedType) {
            return C((ParameterizedType) type);
        }
        return type instanceof Class ? B((Class) type) : Object.class;
    }

    public static Type E(Class cls) {
        Type type = null;
        for (Type type2 : cls.getGenericInterfaces()) {
            Class clsM = M(type2);
            if (clsM == Collection.class) {
                return type2;
            }
            if (Collection.class.isAssignableFrom(clsM)) {
                type = type2;
            }
        }
        return type == null ? cls.getGenericSuperclass() : type;
    }

    public static Field F(Class cls, String str, Field[] fieldArr) {
        char cCharAt;
        char cCharAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name) || (str.length() > 2 && (cCharAt = str.charAt(0)) >= 'a' && cCharAt <= 'z' && (cCharAt2 = str.charAt(1)) >= 'A' && cCharAt2 <= 'Z' && str.equalsIgnoreCase(name))) {
                return field;
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        return F(superclass, str, superclass.getDeclaredFields());
    }

    public static Type G(Type type) {
        return (!(type instanceof ParameterizedType) && (type instanceof Class)) ? G(((Class) type).getGenericSuperclass()) : type;
    }

    public static String[] H(Class cls) {
        if (f2518v == null && !f2517u) {
            try {
                f2518v = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getConstructor(Class.class);
            } catch (Throwable unused) {
                f2517u = true;
            }
        }
        if (f2518v != null) {
            if (f2519w == null && !f2517u) {
                try {
                    f2519w = Class.forName("kotlin.reflect.jvm.internal.KClassImpl").getMethod("getConstructors", null);
                } catch (Throwable unused2) {
                    f2517u = true;
                }
            }
            if (f2520x == null && !f2517u) {
                try {
                    f2520x = ka.h.class.getMethod("getParameters", null);
                } catch (Throwable unused3) {
                    f2517u = true;
                }
            }
            if (f2521y == null && !f2517u) {
                try {
                    f2521y = qa.c.class.getMethod("getName", null);
                } catch (Throwable unused4) {
                    f2517u = true;
                }
            }
            if (!f2522z) {
                try {
                    Iterator it = ((Iterable) f2519w.invoke(f2518v.newInstance(cls), null)).iterator();
                    Object obj = null;
                    while (it.hasNext()) {
                        Object next = it.next();
                        List list = (List) f2520x.invoke(next, null);
                        if (obj == null || list.size() != 0) {
                            obj = next;
                        }
                        it.hasNext();
                    }
                    if (obj != null) {
                        List list2 = (List) f2520x.invoke(obj, null);
                        String[] strArr = new String[list2.size()];
                        for (int i7 = 0; i7 < list2.size(); i7++) {
                            strArr[i7] = (String) f2521y.invoke(list2.get(i7), null);
                        }
                        return strArr;
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    f2522z = true;
                    return null;
                }
            }
        }
        return null;
    }

    public static Constructor I(Constructor[] constructorArr, String[] strArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            if ((strArr == null || parameterTypes.length == strArr.length) && ((parameterTypes.length <= 0 || !parameterTypes[parameterTypes.length - 1].getName().equals("ka.f")) && (constructor == null || constructor.getParameterTypes().length < parameterTypes.length))) {
                constructor = constructor2;
            }
        }
        return constructor;
    }

    public static Annotation[][] J(Constructor constructor) {
        Annotation[][] parameterAnnotations;
        Constructor declaredConstructor;
        Annotation[][] parameterAnnotations2 = constructor.getParameterAnnotations();
        Type typeB = s1.a.b(constructor.getDeclaringClass());
        Constructor constructor2 = null;
        Class cls = typeB instanceof Class ? (Class) typeB : null;
        if (cls != null) {
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            ArrayList arrayList = new ArrayList(2);
            for (Class<?> enclosingClass = cls.getEnclosingClass(); enclosingClass != null; enclosingClass = enclosingClass.getEnclosingClass()) {
                arrayList.add(enclosingClass);
            }
            int size = arrayList.size();
            for (Class superclass = cls; superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                try {
                    if (size != 0) {
                        Class<?>[] clsArr = new Class[parameterTypes.length + size];
                        System.arraycopy(parameterTypes, 0, clsArr, size, parameterTypes.length);
                        for (int i7 = size; i7 > 0; i7--) {
                            int i10 = i7 - 1;
                            clsArr[i10] = (Class) arrayList.get(i10);
                        }
                        declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    } else {
                        declaredConstructor = cls.getDeclaredConstructor(parameterTypes);
                    }
                    constructor2 = declaredConstructor;
                    break;
                } catch (NoSuchMethodException unused) {
                    size--;
                }
            }
            if (constructor2 != null && (parameterAnnotations = constructor2.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static Annotation[][] K(Method method) {
        Annotation[][] parameterAnnotations;
        Annotation[][] parameterAnnotations2 = method.getParameterAnnotations();
        Type typeB = s1.a.b(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = typeB instanceof Class ? (Class) typeB : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (parameterAnnotations = declaredMethod.getParameterAnnotations()) != null) {
                return parameterAnnotations;
            }
        }
        return parameterAnnotations2;
    }

    public static String L(String str) {
        return Character.toLowerCase(str.charAt(3)) + str.substring(4);
    }

    public static Class M(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return M(((ParameterizedType) type).getRawType());
        }
        if (!(type instanceof WildcardType)) {
            throw new s1.d("TODO");
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        if (upperBounds.length == 1) {
            return M(upperBounds[0]);
        }
        throw new s1.d("TODO");
    }

    public static t1.b N(Class cls, Method method) {
        Class<?>[] interfaces = cls.getInterfaces();
        if (interfaces.length > 0) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            for (Class<?> cls2 : interfaces) {
                for (Method method2 : cls2.getMethods()) {
                    Class<?>[] parameterTypes2 = method2.getParameterTypes();
                    if (parameterTypes2.length == parameterTypes.length && method2.getName().equals(method.getName())) {
                        int i7 = 0;
                        while (true) {
                            if (i7 >= parameterTypes.length) {
                                t1.b bVar = (t1.b) x(t1.b.class, method2);
                                if (bVar == null) {
                                    break;
                                }
                                return bVar;
                            }
                            if (!parameterTypes2[i7].equals(parameterTypes[i7])) {
                                break;
                            }
                            i7++;
                        }
                    }
                }
            }
        }
        Class superclass = cls.getSuperclass();
        if (superclass == null || !Modifier.isAbstract(superclass.getModifiers())) {
            return null;
        }
        Class<?>[] parameterTypes3 = method.getParameterTypes();
        for (Method method3 : superclass.getMethods()) {
            Class<?>[] parameterTypes4 = method3.getParameterTypes();
            if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                int i10 = 0;
                while (true) {
                    if (i10 >= parameterTypes3.length) {
                        t1.b bVar2 = (t1.b) x(t1.b.class, method3);
                        if (bVar2 == null) {
                            break;
                        }
                        return bVar2;
                    }
                    if (!parameterTypes4[i10].equals(parameterTypes3[i10])) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return null;
    }

    public static int O(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.intValueExact() : bigDecimal.intValue();
    }

    public static boolean P(Method method) {
        if (method == null) {
            return false;
        }
        if (f2511o == null && !f2512p) {
            try {
                f2511o = Class.forName("javax.persistence.ManyToMany");
            } catch (Throwable unused) {
                f2512p = true;
            }
        }
        if (f2511o != null) {
            return method.isAnnotationPresent(f2509m) || method.isAnnotationPresent(f2511o);
        }
        return false;
    }

    public static boolean Q(Method method) {
        if (method == null) {
            return false;
        }
        if (f2509m == null && !f2510n) {
            try {
                f2509m = Class.forName("javax.persistence.OneToMany");
            } catch (Throwable unused) {
                f2510n = true;
            }
        }
        Class<? extends Annotation> cls = f2509m;
        return cls != null && method.isAnnotationPresent(cls);
    }

    public static boolean R(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && R(genericSuperclass);
    }

    public static boolean S(Class cls, String str) {
        t1.d dVar = (t1.d) w(cls, t1.d.class);
        if (dVar != null) {
            String[] strArrIncludes = dVar.includes();
            if (strArrIncludes.length > 0) {
                for (String str2 : strArrIncludes) {
                    if (str.equals(str2)) {
                        return false;
                    }
                }
                return true;
            }
            for (String str3 : dVar.ignores()) {
                if (str.equals(str3)) {
                    return true;
                }
            }
        }
        if (cls.getSuperclass() == Object.class || cls.getSuperclass() == null) {
            return false;
        }
        return S(cls.getSuperclass(), str);
    }

    public static boolean T(Class cls) {
        if (f2515s == null && !f2516t) {
            try {
                f2515s = w9.e.class;
            } catch (Throwable unused) {
                f2516t = true;
            }
        }
        return f2515s != null && cls.isAnnotationPresent(f2515s);
    }

    public static boolean U(String str) {
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt == '+' || cCharAt == '-') {
                if (i7 != 0) {
                    return false;
                }
            } else if (cCharAt < '0' || cCharAt > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean V(Class cls) {
        for (Class<?> cls2 : cls.getInterfaces()) {
            if (S.contains(cls2.getName())) {
                return true;
            }
        }
        return false;
    }

    public static boolean W(Method method) {
        if (method == null) {
            return false;
        }
        if (!f2507k) {
            try {
                f2508l = Class.forName("java.beans.Transient");
            } catch (Exception unused) {
            } finally {
                f2507k = true;
            }
        }
        Class cls = f2508l;
        return (cls == null || x(cls, method) == null) ? false : true;
    }

    public static boolean X(Class cls) {
        Annotation annotationW;
        Object objInvoke;
        if (G == null && !H) {
            try {
                G = Class.forName("javax.xml.bind.annotation.XmlAccessorType");
            } catch (Throwable unused) {
                H = true;
            }
        }
        if (G != null && (annotationW = w(cls, G)) != null) {
            if (I == null && !H) {
                try {
                    I = G.getMethod("value", null);
                } catch (Throwable unused2) {
                    H = true;
                }
            }
            if (I != null) {
                if (H) {
                    objInvoke = null;
                } else {
                    try {
                        objInvoke = I.invoke(annotationW, null);
                    } catch (Throwable unused3) {
                        H = true;
                        objInvoke = null;
                    }
                }
                if (objInvoke != null) {
                    if (F == null && !H) {
                        try {
                            F = Class.forName("javax.xml.bind.annotation.XmlAccessType");
                            J = F.getField("FIELD");
                            K = J.get(null);
                        } catch (Throwable unused4) {
                            H = true;
                        }
                    }
                    return objInvoke == K;
                }
            }
        }
        return false;
    }

    public static Class Y(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() > 198) {
            throw new s1.d("illegal className : ".concat(str));
        }
        Class cls = (Class) C.get(str);
        if (cls != null) {
            return cls;
        }
        if (str.charAt(0) == '[') {
            return Array.newInstance((Class<?>) Y(str.substring(1)), 0).getClass();
        }
        if (str.startsWith("L") && str.endsWith(";")) {
            return Y(str.substring(1, str.length() - 1));
        }
        try {
            ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
            if (contextClassLoader != null) {
                return contextClassLoader.loadClass(str);
            }
        } catch (Throwable unused) {
        }
        try {
            return Class.forName(str);
        } catch (Throwable unused2) {
            return cls;
        }
    }

    public static long Z(Number number) {
        return number instanceof BigDecimal ? ((BigDecimal) number).longValueExact() : number.longValue();
    }

    public static j0 a(Class cls) {
        String[] strArrOrders;
        String strTypeName;
        String str;
        int iC;
        ArrayList arrayList;
        t1.d dVar = (t1.d) w(cls, t1.d.class);
        m0 m0Var = null;
        if (dVar != null) {
            strArrOrders = dVar.orders();
            strTypeName = dVar.typeName();
            if (strTypeName.length() == 0) {
                strTypeName = null;
            }
            m0 m0VarNaming = dVar.naming();
            if (m0VarNaming == m0.f8817b) {
                m0VarNaming = null;
            }
            iC = o0.c(dVar.serialzeFeatures());
            String strTypeKey = null;
            for (Class superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
                t1.d dVar2 = (t1.d) w(superclass, t1.d.class);
                if (dVar2 == null) {
                    break;
                }
                strTypeKey = dVar2.typeKey();
                if (strTypeKey.length() != 0) {
                    break;
                }
            }
            for (Class<?> cls2 : cls.getInterfaces()) {
                t1.d dVar3 = (t1.d) w(cls2, t1.d.class);
                if (dVar3 != null) {
                    strTypeKey = dVar3.typeKey();
                    if (strTypeKey.length() != 0) {
                        break;
                    }
                }
            }
            m0 m0Var2 = m0VarNaming;
            str = (strTypeKey == null || strTypeKey.length() != 0) ? strTypeKey : null;
            m0Var = m0Var2;
        } else {
            strArrOrders = null;
            strTypeName = null;
            str = null;
            iC = 0;
        }
        HashMap map = new HashMap();
        v1.l.h(cls, map);
        ArrayList arrayListQ = q(cls, map, false, m0Var);
        d[] dVarArr = new d[arrayListQ.size()];
        arrayListQ.toArray(dVarArr);
        if (strArrOrders == null || strArrOrders.length == 0) {
            arrayList = new ArrayList(arrayListQ);
            Collections.sort(arrayList);
        } else {
            arrayList = q(cls, map, true, m0Var);
        }
        d[] dVarArr2 = new d[arrayList.size()];
        arrayList.toArray(dVarArr2);
        return new j0(cls, dVar, strTypeName, str, iC, dVarArr, Arrays.equals(dVarArr2, dVarArr) ? dVarArr : dVarArr2);
    }

    public static long a0(BigDecimal bigDecimal) {
        if (bigDecimal == null) {
            return 0L;
        }
        int iScale = bigDecimal.scale();
        return (iScale < -100 || iScale > 100) ? bigDecimal.longValueExact() : bigDecimal.longValue();
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0161  */
    public static Object b(Object obj, Class cls, v1.l lVar) {
        Object objA;
        Calendar calendar;
        Class cls2 = Boolean.TYPE;
        Class cls3 = Double.TYPE;
        Class cls4 = Float.TYPE;
        Class cls5 = Byte.TYPE;
        Class cls6 = Short.TYPE;
        Class cls7 = Long.TYPE;
        Class cls8 = Integer.TYPE;
        int i7 = 0;
        if (obj != null) {
            if (cls == null) {
                throw new IllegalArgumentException("clazz is null");
            }
            if (cls != obj.getClass()) {
                if (!(obj instanceof Map)) {
                    if (cls.isArray()) {
                        if (obj instanceof Collection) {
                            Collection collection = (Collection) obj;
                            Object objNewInstance = Array.newInstance(cls.getComponentType(), collection.size());
                            Iterator it = collection.iterator();
                            while (it.hasNext()) {
                                Array.set(objNewInstance, i7, b(it.next(), cls.getComponentType(), lVar));
                                i7++;
                            }
                            return objNewInstance;
                        }
                        if (cls == byte[].class) {
                            if (obj instanceof byte[]) {
                                return (byte[]) obj;
                            }
                            if (obj instanceof String) {
                                return g.b((String) obj);
                            }
                            throw new s1.d(okio.a.g(obj, "can not cast to byte[], value : "));
                        }
                    }
                    if (!cls.isAssignableFrom(obj.getClass())) {
                        if (cls == cls2 || cls == Boolean.class) {
                            return g(obj);
                        }
                        if (cls == cls5 || cls == Byte.class) {
                            return h(obj);
                        }
                        if (cls == Character.TYPE || cls == Character.class) {
                            return i(obj);
                        }
                        if (cls == cls6 || cls == Short.class) {
                            return p(obj);
                        }
                        if (cls == cls8 || cls == Integer.class) {
                            return m(obj);
                        }
                        if (cls == cls7 || cls == Long.class) {
                            return o(obj);
                        }
                        if (cls == cls4 || cls == Float.class) {
                            return l(obj);
                        }
                        if (cls == cls3 || cls == Double.class) {
                            return k(obj);
                        }
                        if (cls == String.class) {
                            return obj.toString();
                        }
                        if (cls == BigDecimal.class) {
                            return e(obj);
                        }
                        if (cls == BigInteger.class) {
                            return f(obj);
                        }
                        if (cls == Date.class) {
                            return j(obj, null);
                        }
                        if (j.f2490a) {
                            Q.getClass();
                            if (cls == java.sql.Date.class) {
                                objA = j.a(N, obj);
                            } else if (cls == Time.class) {
                                objA = j.a(O, obj);
                            } else if (cls == Timestamp.class) {
                                objA = j.a(P, obj);
                            } else {
                                objA = null;
                            }
                        } else {
                            objA = null;
                        }
                        if (objA != null) {
                            return objA;
                        }
                        if (!cls.isEnum()) {
                            if (Calendar.class.isAssignableFrom(cls)) {
                                Date dateJ = j(obj, null);
                                if (cls == Calendar.class) {
                                    calendar = Calendar.getInstance(s1.a.f8768a, s1.a.f8769b);
                                } else {
                                    try {
                                        calendar = (Calendar) cls.newInstance();
                                    } catch (Exception e10) {
                                        throw new s1.d("can not cast to : ".concat(cls.getName()), e10);
                                    }
                                }
                                calendar.setTime(dateJ);
                                return calendar;
                            }
                            String name = cls.getName();
                            if (name.equals("javax.xml.datatype.XMLGregorianCalendar")) {
                                Date dateJ2 = j(obj, null);
                                Calendar calendar2 = Calendar.getInstance(s1.a.f8768a, s1.a.f8769b);
                                calendar2.setTime(dateJ2);
                                return x1.m.f10304b.f(calendar2);
                            }
                            if (obj instanceof String) {
                                String str = (String) obj;
                                if (str.length() != 0 && !"null".equals(str) && !"NULL".equals(str)) {
                                    if (cls == Currency.class) {
                                        return Currency.getInstance(str);
                                    }
                                    if (cls == Locale.class) {
                                        return e0(str);
                                    }
                                    if (name.startsWith("java.time.")) {
                                        return s1.a.e(cls, s1.a.h(str));
                                    }
                                }
                            }
                            if (lVar.b(cls) != null) {
                                return s1.a.e(cls, s1.a.h(obj));
                            }
                            throw new s1.d("can not cast to : ".concat(cls.getName()));
                        }
                        try {
                            if (!(obj instanceof String)) {
                                if (obj instanceof BigDecimal) {
                                    int iO = O((BigDecimal) obj);
                                    Object[] enumConstants = cls.getEnumConstants();
                                    if (iO < enumConstants.length) {
                                        return enumConstants[iO];
                                    }
                                }
                                if (obj instanceof Number) {
                                    int iIntValue = ((Number) obj).intValue();
                                    Object[] enumConstants2 = cls.getEnumConstants();
                                    if (iIntValue < enumConstants2.length) {
                                        return enumConstants2[iIntValue];
                                    }
                                }
                                throw new s1.d("can not cast to : ".concat(cls.getName()));
                            }
                            String str2 = (String) obj;
                            if (str2.length() != 0) {
                                if (lVar == null) {
                                    lVar = v1.l.f9776p;
                                }
                                r rVarC = lVar.c(cls);
                                return rVarC instanceof w1.h ? ((w1.h) rVarC).a(s(str2)) : Enum.valueOf(cls, str2);
                            }
                        } catch (Exception e11) {
                            throw new s1.d("can not cast to : ".concat(cls.getName()), e11);
                        }
                    }
                } else if (cls != Map.class) {
                    Map map = (Map) obj;
                    if (cls != Object.class || map.containsKey(s1.a.f8770c)) {
                        return n(map, cls, lVar);
                    }
                }
            }
            return obj;
        }
        if (cls == cls8) {
            return 0;
        }
        if (cls == cls7) {
            return 0L;
        }
        if (cls == cls6) {
            return (short) 0;
        }
        if (cls == cls5) {
            return (byte) 0;
        }
        if (cls == cls4) {
            return Float.valueOf(0.0f);
        }
        if (cls == cls3) {
            return Double.valueOf(0.0d);
        }
        if (cls == cls2) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static k b0(Class cls, Type[] typeArr, HashMap map) {
        int length = typeArr.length;
        Type[] typeArr2 = new Type[length];
        for (int i7 = 0; i7 < length; i7++) {
            typeArr2[i7] = v(typeArr[i7], map);
        }
        return new k(typeArr2, null, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.util.Map, s1.e] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.Map, s1.e] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    public static Object c(Object obj, ParameterizedType parameterizedType, v1.l lVar) {
        ?? D2;
        ?? D3;
        Type rawType = parameterizedType.getRawType();
        if (rawType == List.class || rawType == ArrayList.class) {
            Type type = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof List) {
                List list = (List) obj;
                ArrayList arrayList = new ArrayList(list.size());
                for (Object obj2 : list) {
                    if (!(type instanceof Class)) {
                        D2 = d(obj2, type, lVar);
                    } else if (obj2 == null || obj2.getClass() != s1.e.class) {
                        D2 = b(obj2, (Class) type, lVar);
                    } else {
                        D2 = (s1.e) obj2;
                        Class cls = (Class) type;
                        if (cls != Map.class && (cls != Object.class || D2.containsKey(s1.a.f8770c))) {
                            D2 = n(D2, cls, lVar);
                        }
                    }
                    arrayList.add(D2);
                }
                return arrayList;
            }
        }
        if (rawType == Set.class || rawType == HashSet.class || rawType == TreeSet.class || rawType == Collection.class || rawType == List.class || rawType == ArrayList.class) {
            Type type2 = parameterizedType.getActualTypeArguments()[0];
            if (obj instanceof Iterable) {
                Collection hashSet = (rawType == Set.class || rawType == HashSet.class) ? new HashSet() : rawType == TreeSet.class ? new TreeSet() : new ArrayList();
                for (Object obj3 : (Iterable) obj) {
                    if (!(type2 instanceof Class)) {
                        D3 = d(obj3, type2, lVar);
                    } else if (obj3 == null || obj3.getClass() != s1.e.class) {
                        D3 = b(obj3, (Class) type2, lVar);
                    } else {
                        D3 = (s1.e) obj3;
                        Class cls2 = (Class) type2;
                        if (cls2 != Map.class && (cls2 != Object.class || D3.containsKey(s1.a.f8770c))) {
                            D3 = n(D3, cls2, lVar);
                        }
                    }
                    hashSet.add(D3);
                }
                return hashSet;
            }
        }
        if (rawType == Map.class || rawType == HashMap.class) {
            Type type3 = parameterizedType.getActualTypeArguments()[0];
            Type type4 = parameterizedType.getActualTypeArguments()[1];
            if (obj instanceof Map) {
                HashMap map = new HashMap();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    map.put(d(entry.getKey(), type3, lVar), d(entry.getValue(), type4, lVar));
                }
                return map;
            }
        }
        if ((obj instanceof String) && ((String) obj).length() == 0) {
            return null;
        }
        Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
        if (actualTypeArguments.length == 1 && (parameterizedType.getActualTypeArguments()[0] instanceof WildcardType)) {
            return d(obj, rawType, lVar);
        }
        if (rawType == Map.Entry.class && (obj instanceof Map)) {
            Map map2 = (Map) obj;
            if (map2.size() == 1) {
                Map.Entry entry2 = (Map.Entry) map2.entrySet().iterator().next();
                Object value = entry2.getValue();
                if (actualTypeArguments.length == 2 && (value instanceof Map)) {
                    entry2.setValue(d(value, actualTypeArguments[1], lVar));
                }
                return entry2;
            }
        }
        if (rawType instanceof Class) {
            if (lVar == null) {
                lVar = v1.l.f9776p;
            }
            r rVarC = lVar.c(rawType);
            if (rVarC != null) {
                String strH = s1.a.h(obj);
                return rVarC.b(new v1.b(strH, new v1.g(strH, s1.a.f8772f), lVar), parameterizedType, null);
            }
        }
        throw new s1.d("can not cast to : " + parameterizedType);
    }

    public static int c0(char c5, char c10) {
        if (c5 < '0' || c5 > '9' || c10 < '0' || c10 > '9') {
            return -1;
        }
        return (c10 - '0') + ((c5 - '0') * 10);
    }

    public static Object d(Object obj, Type type, v1.l lVar) {
        if (obj == null) {
            return null;
        }
        if (type instanceof Class) {
            return b(obj, (Class) type, lVar);
        }
        if (type instanceof ParameterizedType) {
            return c(obj, (ParameterizedType) type, lVar);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new s1.d("can not cast to : " + type);
    }

    public static void d0(AccessibleObject accessibleObject) {
        if (d && !accessibleObject.isAccessible()) {
            try {
                accessibleObject.setAccessible(true);
            } catch (Throwable unused) {
                d = false;
            }
        }
    }

    public static BigDecimal e(Object obj) {
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (Float.isNaN(f2.floatValue()) || Float.isInfinite(f2.floatValue())) {
                return null;
            }
        } else if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (Double.isNaN(d2.doubleValue()) || Double.isInfinite(d2.doubleValue())) {
                return null;
            }
        } else {
            if (obj instanceof BigDecimal) {
                return (BigDecimal) obj;
            }
            if (obj instanceof BigInteger) {
                return new BigDecimal((BigInteger) obj);
            }
            if ((obj instanceof Map) && ((Map) obj).size() == 0) {
                return null;
            }
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigDecimal(string);
        }
        throw new s1.d("decimal overflow");
    }

    public static Locale e0(String str) {
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length == 1) {
            return new Locale(strArrSplit[0]);
        }
        return strArrSplit.length == 2 ? new Locale(strArrSplit[0], strArrSplit[1]) : new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
    }

    public static BigInteger f(Object obj) {
        BigDecimal bigDecimal;
        int iScale;
        if (obj instanceof Float) {
            Float f2 = (Float) obj;
            if (Float.isNaN(f2.floatValue()) || Float.isInfinite(f2.floatValue())) {
                return null;
            }
            return BigInteger.valueOf(f2.longValue());
        }
        if (obj instanceof Double) {
            Double d2 = (Double) obj;
            if (Double.isNaN(d2.doubleValue()) || Double.isInfinite(d2.doubleValue())) {
                return null;
            }
            return BigInteger.valueOf(d2.longValue());
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof BigDecimal) && (iScale = (bigDecimal = (BigDecimal) obj).scale()) > -1000 && iScale < 1000) {
            return bigDecimal.toBigInteger();
        }
        String string = obj.toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return null;
        }
        if (string.length() <= 65535) {
            return new BigInteger(string);
        }
        throw new s1.d("decimal overflow");
    }

    public static Boolean g(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof BigDecimal) {
            return Boolean.valueOf(O((BigDecimal) obj) == 1);
        }
        if (obj instanceof Number) {
            return Boolean.valueOf(((Number) obj).intValue() == 1);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
                return Boolean.FALSE;
            }
            if ("Y".equalsIgnoreCase(str) || "T".equals(str)) {
                return Boolean.TRUE;
            }
            if ("F".equalsIgnoreCase(str) || "N".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new s1.d(okio.a.g(obj, "can not cast to boolean, value : "));
    }

    public static Byte h(Object obj) {
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            int iScale = bigDecimal.scale();
            return Byte.valueOf((iScale < -100 || iScale > 100) ? bigDecimal.byteValueExact() : bigDecimal.byteValue());
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Byte.valueOf(((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0);
            }
            throw new s1.d(okio.a.g(obj, "can not cast to byte, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
            return null;
        }
        return Byte.valueOf(Byte.parseByte(str));
    }

    public static Character i(Object obj) {
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (!(obj instanceof String)) {
            throw new s1.d(okio.a.g(obj, "can not cast to char, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0) {
            return null;
        }
        if (str.length() == 1) {
            return Character.valueOf(str.charAt(0));
        }
        throw new s1.d(okio.a.g(obj, "can not cast to char, value : "));
    }

    public static Date j(Object obj, String str) {
        long j3;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof BigDecimal) {
            return new Date(a0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            long jLongValue = ((Number) obj).longValue();
            if ("unixtime".equals(str)) {
                jLongValue *= 1000;
            }
            return new Date(jLongValue);
        }
        if (obj instanceof String) {
            String strH = (String) obj;
            v1.g gVar = new v1.g(strH);
            try {
                if (gVar.B0(false)) {
                    Date time = gVar.j.getTime();
                    gVar.close();
                    return time;
                }
                gVar.close();
                if (strH.startsWith("/Date(") && strH.endsWith(")/")) {
                    strH = okio.a.h(strH, 2, 6);
                }
                if (strH.indexOf(45) > 0 || strH.indexOf(43) > 0 || str != null) {
                    if (str == null) {
                        int length = strH.length();
                        str = s1.a.f8771e;
                        if (length != str.length() && (length != 22 || !str.equals("yyyyMMddHHmmssSSSZ"))) {
                            if (length == 10) {
                                str = "yyyy-MM-dd";
                            } else if (length == 19) {
                                str = "yyyy-MM-dd HH:mm:ss";
                            } else if (length == 29 && strH.charAt(26) == ':' && strH.charAt(28) == '0') {
                                str = "yyyy-MM-dd'T'HH:mm:ss.SSSXXX";
                            } else {
                                str = (length == 23 && strH.charAt(19) == ',') ? "yyyy-MM-dd HH:mm:ss,SSS" : "yyyy-MM-dd HH:mm:ss.SSS";
                            }
                        }
                    }
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, s1.a.f8769b);
                    simpleDateFormat.setTimeZone(s1.a.f8768a);
                    try {
                        return simpleDateFormat.parse(strH);
                    } catch (ParseException unused) {
                        throw new s1.d("can not cast to Date, value : ".concat(strH));
                    }
                }
                if (strH.length() == 0) {
                    return null;
                }
                j3 = Long.parseLong(strH);
            } catch (Throwable th) {
                gVar.close();
                throw th;
            }
        } else {
            j3 = -1;
        }
        if (j3 != -1) {
            return new Date(j3);
        }
        Class<?> cls = obj.getClass();
        if ("oracle.sql.TIMESTAMP".equals(cls.getName())) {
            if (f2503f == null && !f2502e) {
                try {
                    f2503f = cls.getMethod("toJdbc", null);
                } catch (NoSuchMethodException unused2) {
                } finally {
                    f2502e = true;
                }
            }
            try {
                return (Date) f2503f.invoke(obj, null);
            } catch (Exception e10) {
                throw new s1.d("can not cast oracle.sql.TIMESTAMP to Date", e10);
            }
        }
        if (!"oracle.sql.DATE".equals(cls.getName())) {
            throw new s1.d(okio.a.g(obj, "can not cast to Date, value : "));
        }
        if (f2505h == null && !f2504g) {
            try {
                f2505h = cls.getMethod("toJdbc", null);
            } catch (NoSuchMethodException unused3) {
            } finally {
                f2504g = true;
            }
        }
        try {
            return (Date) f2505h.invoke(obj, null);
        } catch (Exception e11) {
            throw new s1.d("can not cast oracle.sql.DATE to Date", e11);
        }
    }

    public static Double k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Double.valueOf(((Boolean) obj).booleanValue() ? 1.0d : 0.0d);
            }
            throw new s1.d(okio.a.g(obj, "can not cast to double, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Double.valueOf(Double.parseDouble(string));
    }

    public static Float l(Object obj) {
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Float.valueOf(((Boolean) obj).booleanValue() ? 1.0f : 0.0f);
            }
            throw new s1.d(okio.a.g(obj, "can not cast to float, value : "));
        }
        String string = obj.toString();
        if (string.length() == 0 || "null".equals(string) || "NULL".equals(string)) {
            return null;
        }
        if (string.indexOf(44) != -1) {
            string = string.replaceAll(",", "");
        }
        return Float.valueOf(Float.parseFloat(string));
    }

    public static Integer m(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof BigDecimal) {
            return Integer.valueOf(O((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || "null".equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            Matcher matcher = f2499a.matcher(strReplaceAll);
            if (matcher.find()) {
                strReplaceAll = matcher.replaceAll("");
            }
            return Integer.valueOf(Integer.parseInt(strReplaceAll));
        }
        if (obj instanceof Boolean) {
            return Integer.valueOf(((Boolean) obj).booleanValue() ? 1 : 0);
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return m(it.next());
            }
        }
        throw new s1.d(okio.a.g(obj, "can not cast to int, value : "));
    }

    public static Object n(Map map, Class cls, v1.l lVar) {
        int iIntValueExact;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get("fileName");
                Number number = (Number) map.get("lineNumber");
                if (number == null) {
                    iIntValueExact = 0;
                } else {
                    iIntValueExact = number instanceof BigDecimal ? ((BigDecimal) number).intValueExact() : number.intValue();
                }
                return new StackTraceElement(str, str2, str3, iIntValueExact);
            }
            Object obj = map.get(s1.a.f8770c);
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (lVar == null) {
                    lVar = v1.l.f9776p;
                }
                lVar.getClass();
                v1.l.a(str4);
                throw new ClassNotFoundException(str4 + " not found");
            }
            if (cls.isInterface()) {
                s1.e eVar = map instanceof s1.e ? (s1.e) map : new s1.e(map);
                if (lVar == null) {
                    lVar = v1.l.f9776p;
                }
                return lVar.b(cls) != null ? s1.a.e(cls, s1.a.h(eVar)) : Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, eVar);
            }
            if (cls == Locale.class) {
                Object obj2 = map.get("language");
                Object obj3 = map.get("country");
                if (obj2 instanceof String) {
                    String str5 = (String) obj2;
                    if (obj3 instanceof String) {
                        return new Locale(str5, (String) obj3);
                    }
                    if (obj3 == null) {
                        return new Locale(str5);
                    }
                }
            }
            if (cls == String.class && (map instanceof s1.e)) {
                return map.toString();
            }
            if (cls == s1.a.class && (map instanceof s1.e)) {
                return map;
            }
            if (cls == LinkedHashMap.class && (map instanceof s1.e)) {
                Map map2 = ((s1.e) map).f8783i;
                if (map2 instanceof LinkedHashMap) {
                    return map2;
                }
            }
            if (cls.isInstance(map)) {
                return map;
            }
            if (cls == s1.e.class) {
                return new s1.e(map);
            }
            if (lVar == null) {
                lVar = v1.l.f9776p;
            }
            r rVarC = lVar.c(cls);
            w1.m mVar = rVarC instanceof w1.m ? (w1.m) rVarC : null;
            if (mVar != null) {
                return mVar.a(map, lVar);
            }
            throw new s1.d("can not get javaBeanDeserializer. ".concat(cls.getName()));
        } catch (Exception e10) {
            throw new s1.d(e10.getMessage(), e10);
        }
    }

    public static Long o(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return Long.valueOf(a0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String strReplaceAll = (String) obj;
            if (strReplaceAll.length() == 0 || "null".equals(strReplaceAll) || "NULL".equals(strReplaceAll)) {
                return null;
            }
            if (strReplaceAll.indexOf(44) != -1) {
                strReplaceAll = strReplaceAll.replaceAll(",", "");
            }
            try {
                return Long.valueOf(Long.parseLong(strReplaceAll));
            } catch (NumberFormatException unused) {
                v1.g gVar = new v1.g(strReplaceAll);
                Calendar calendar = gVar.B0(false) ? gVar.j : null;
                gVar.close();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
            if (map.size() == 2 && map.containsKey("andIncrement") && map.containsKey("andDecrement")) {
                Iterator it = map.values().iterator();
                it.next();
                return o(it.next());
            }
        }
        if (obj instanceof Boolean) {
            return Long.valueOf(((Boolean) obj).booleanValue() ? 1L : 0L);
        }
        throw new s1.d(okio.a.g(obj, "can not cast to long, value : "));
    }

    public static Short p(Object obj) {
        if (obj instanceof BigDecimal) {
            BigDecimal bigDecimal = (BigDecimal) obj;
            int iScale = bigDecimal.scale();
            return Short.valueOf((iScale < -100 || iScale > 100) ? bigDecimal.shortValueExact() : bigDecimal.shortValue());
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (!(obj instanceof String)) {
            if (obj instanceof Boolean) {
                return Short.valueOf(((Boolean) obj).booleanValue() ? (short) 1 : (short) 0);
            }
            throw new s1.d(okio.a.g(obj, "can not cast to short, value : "));
        }
        String str = (String) obj;
        if (str.length() == 0 || "null".equals(str) || "NULL".equals(str)) {
            return null;
        }
        return Short.valueOf(Short.parseShort(str));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:109:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:114:0x0211  */
    /* JADX WARN: Code duplicated, block: B:116:0x023b  */
    /* JADX WARN: Code duplicated, block: B:118:0x0254  */
    /* JADX WARN: Code duplicated, block: B:120:0x025a  */
    /* JADX WARN: Code duplicated, block: B:123:0x0277  */
    /* JADX WARN: Code duplicated, block: B:126:0x027f  */
    /* JADX WARN: Code duplicated, block: B:136:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:158:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:160:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:161:0x0301  */
    /* JADX WARN: Code duplicated, block: B:164:0x0309  */
    /* JADX WARN: Code duplicated, block: B:169:0x031a  */
    /* JADX WARN: Code duplicated, block: B:173:0x0324 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x0326  */
    /* JADX WARN: Code duplicated, block: B:176:0x032c  */
    /* JADX WARN: Code duplicated, block: B:184:0x034e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0356  */
    /* JADX WARN: Code duplicated, block: B:189:0x035e  */
    /* JADX WARN: Code duplicated, block: B:191:0x037c  */
    /* JADX WARN: Code duplicated, block: B:194:0x038f  */
    /* JADX WARN: Code duplicated, block: B:197:0x039c  */
    /* JADX WARN: Code duplicated, block: B:199:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:202:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:207:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:209:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:246:0x0471 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:247:0x0473  */
    /* JADX WARN: Code duplicated, block: B:249:0x0479  */
    /* JADX WARN: Code duplicated, block: B:251:0x047f  */
    /* JADX WARN: Code duplicated, block: B:253:0x0487  */
    /* JADX WARN: Code duplicated, block: B:256:0x048f  */
    /* JADX WARN: Code duplicated, block: B:258:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:261:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:263:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:266:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:270:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:277:0x0512  */
    /* JADX WARN: Code duplicated, block: B:60:0x0116  */
    /* JADX WARN: Code duplicated, block: B:74:0x0159 A[PHI: r7 r8 r10
      0x0159: PHI (r7v24 java.lang.reflect.Constructor<?>[]) = 
      (r7v1 java.lang.reflect.Constructor<?>[])
      (r7v26 java.lang.reflect.Constructor<?>[])
      (r7v26 java.lang.reflect.Constructor<?>[])
     binds: [B:64:0x0120, B:66:0x012b, B:68:0x0135] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r8v19 java.lang.String[]) = (r8v1 java.lang.String[]), (r8v1 java.lang.String[]), (r8v21 java.lang.String[]) binds: [B:64:0x0120, B:66:0x012b, B:68:0x0135] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r10v30 java.lang.annotation.Annotation[][]) = 
      (r10v1 java.lang.annotation.Annotation[][])
      (r10v1 java.lang.annotation.Annotation[][])
      (r10v32 java.lang.annotation.Annotation[][])
     binds: [B:64:0x0120, B:66:0x012b, B:68:0x0135] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    public static ArrayList q(Class cls, HashMap map, boolean z10, m0 m0Var) {
        int i7;
        int i10;
        int i11;
        String strLabel;
        int i12;
        int i13;
        int i14;
        Method[] methodArr;
        Class<?> cls2;
        Boolean bool;
        t1.b bVarN;
        t1.b bVar;
        Method method;
        Constructor<?>[] constructorArr;
        short[] sArr;
        Annotation[][] annotationArr;
        t1.b bVar2;
        String[] strArr;
        String strLabel2;
        Field field;
        int iOrdinal;
        int iC;
        int iA;
        String str;
        String strSubstring;
        Field fieldF;
        String strSubstring2;
        int i15;
        t1.b bVar3;
        String str2;
        t1.b bVar4;
        char cCharAt;
        String strL;
        String strSubstring3;
        Field fieldF2;
        String strA;
        t1.b bVar5;
        t1.b bVar6;
        char cCharAt2;
        int i16;
        int iOrdinal2;
        t1.b bVar7;
        Field fieldF3;
        Constructor constructorI;
        String[] strArr2;
        Class cls3 = cls;
        HashMap map2 = map;
        int i17 = 1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zT = T(cls3);
        Method[] methods = cls3.getMethods();
        try {
            Arrays.sort(methods, new androidx.viewpager2.widget.a(i17));
        } catch (Throwable unused) {
        }
        int length = methods.length;
        int i18 = 0;
        Constructor<?>[] declaredConstructors = null;
        String[] strArrH = null;
        short[] sArr2 = null;
        Annotation[][] annotationArrJ = null;
        while (i18 < length) {
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            Method method2 = methods[i18];
            String name = method2.getName();
            if (Modifier.isStatic(method2.getModifiers())) {
                methodArr = methods;
                i14 = length;
            } else {
                i14 = length;
                Class<?> returnType = method2.getReturnType();
                boolean z11 = i17;
                if (returnType.equals(Void.TYPE) || method2.getParameterTypes().length != 0 || returnType == ClassLoader.class || returnType == InputStream.class || returnType == Reader.class || ((name.equals("getMetaClass") && returnType.getName().equals("groovy.lang.MetaClass")) || (name.equals("getSuppressed") && method2.getDeclaringClass() == Throwable.class))) {
                    methodArr = methods;
                } else {
                    if (zT) {
                        if (A != null || B) {
                            methodArr = methods;
                            cls2 = returnType;
                        } else {
                            try {
                                HashMap map3 = new HashMap();
                                methodArr = methods;
                                try {
                                    int i19 = pa.c.f8296c;
                                    cls2 = returnType;
                                    try {
                                        map3.put(pa.c.class, new String[]{"getEndInclusive", "isEmpty"});
                                        pa.h hVar = pa.h.d;
                                        map3.put(pa.h.class, new String[]{"getEndInclusive", "isEmpty"});
                                        map3.put(pa.i.class, new String[]{"getEndInclusive", "isEmpty"});
                                        map3.put(pa.e.class, new String[]{"getEndInclusive", "isEmpty"});
                                        map3.put(pa.d.class, new String[]{"getEndInclusive", "isEmpty"});
                                        A = map3;
                                    } catch (Throwable unused2) {
                                        B = z11;
                                    }
                                } catch (Throwable unused3) {
                                    cls2 = returnType;
                                    B = z11;
                                    if (A != null) {
                                        i14 = i14;
                                        i18++;
                                        cls3 = cls;
                                        linkedHashMap = linkedHashMap2;
                                        length = i14;
                                        methods = methodArr;
                                        i17 = 1;
                                    }
                                    bool = Boolean.FALSE;
                                    bVarN = (t1.b) x(t1.b.class, method2);
                                    if (bVarN == null) {
                                        bVarN = N(cls3, method2);
                                    }
                                    if (bVarN == null) {
                                        bool = bool;
                                        bVar = bVarN;
                                        method = method2;
                                        constructorArr = declaredConstructors;
                                        sArr = sArr2;
                                        annotationArr = annotationArrJ;
                                        bVar2 = bVar;
                                        strArr = strArrH;
                                    } else {
                                        bool = bool;
                                        bVar = bVarN;
                                        method = method2;
                                        constructorArr = declaredConstructors;
                                        sArr = sArr2;
                                        annotationArr = annotationArrJ;
                                        bVar2 = bVar;
                                        strArr = strArrH;
                                    }
                                    strLabel2 = null;
                                    if (bVar2 != null) {
                                        if (bVar2.serialize()) {
                                            i16 = i18;
                                            iOrdinal2 = bVar2.ordinal();
                                            iC = o0.c(bVar2.serialzeFeatures());
                                            iA = v1.c.a(bVar2.parseFeatures());
                                            if (bVar2.name().length() != 0) {
                                                String strName = bVar2.name();
                                                Method method3 = method;
                                                i18 = i16;
                                                i14 = i14;
                                                constructorArr = constructorArr;
                                                linkedHashMap2 = linkedHashMap2;
                                                linkedHashMap2.put(strName, new d(strName, method3, null, cls3, null, iOrdinal2, iC, iA, bVar2, null, null, null));
                                            } else {
                                                field = null;
                                                i18 = i16;
                                                strLabel2 = bVar2.label().length() != 0 ? bVar2.label() : null;
                                                iOrdinal = iOrdinal2;
                                            }
                                        } else {
                                            i18 = i18;
                                            i14 = i14;
                                            constructorArr = constructorArr;
                                            linkedHashMap2 = linkedHashMap2;
                                        }
                                        declaredConstructors = constructorArr;
                                        strArrH = strArr;
                                        sArr2 = sArr;
                                        annotationArrJ = annotationArr;
                                        i18++;
                                        cls3 = cls;
                                        linkedHashMap = linkedHashMap2;
                                        length = i14;
                                        methods = methodArr;
                                        i17 = 1;
                                    } else {
                                        field = null;
                                        i18 = i18;
                                        iOrdinal = 0;
                                        iC = 0;
                                        iA = 0;
                                    }
                                    if (name.startsWith("get")) {
                                        if (name.length() >= 4) {
                                            cCharAt = name.charAt(3);
                                            if (Character.isUpperCase(cCharAt)) {
                                                if (f2500b) {
                                                    strL = r(name.substring(3));
                                                } else {
                                                    strL = L(name);
                                                }
                                                if (f2501c) {
                                                    strSubstring3 = strL;
                                                } else {
                                                    strSubstring3 = strL;
                                                }
                                                fieldF2 = field;
                                                if (!S(cls3, strSubstring3)) {
                                                    if (fieldF2 == null) {
                                                        fieldF2 = v1.l.f(strSubstring3, map2);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar6 = (t1.b) y(fieldF2);
                                                        if (bVar6 != null) {
                                                            if (!bVar6.serialize()) {
                                                                iOrdinal = bVar6.ordinal();
                                                                iC = o0.c(bVar6.serialzeFeatures());
                                                                iA = v1.c.a(bVar6.parseFeatures());
                                                                if (bVar6.name().length() != 0) {
                                                                    bool = Boolean.TRUE;
                                                                    strSubstring3 = bVar6.name();
                                                                }
                                                                if (bVar6.label().length() != 0) {
                                                                    strLabel2 = bVar6.label();
                                                                }
                                                            }
                                                            declaredConstructors = constructorArr;
                                                            strArrH = strArr;
                                                            sArr2 = sArr;
                                                            annotationArrJ = annotationArr;
                                                            i18++;
                                                            cls3 = cls;
                                                            linkedHashMap = linkedHashMap2;
                                                            length = i14;
                                                            methods = methodArr;
                                                            i17 = 1;
                                                        }
                                                        String str3 = strSubstring3;
                                                        bVar5 = bVar6;
                                                        strA = str3;
                                                    } else {
                                                        strA = strSubstring3;
                                                        bVar5 = field;
                                                    }
                                                    int i20 = iOrdinal;
                                                    Boolean bool2 = bool;
                                                    if (m0Var == null) {
                                                    }
                                                    str = name;
                                                    linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i20, iC, iA, bVar2, bVar5, strLabel2, null));
                                                    iOrdinal = i20;
                                                }
                                            } else {
                                                if (f2500b) {
                                                    strL = r(name.substring(3));
                                                } else {
                                                    strL = L(name);
                                                }
                                                if (f2501c) {
                                                    strSubstring3 = strL;
                                                } else {
                                                    strSubstring3 = strL;
                                                }
                                                fieldF2 = field;
                                                if (!S(cls3, strSubstring3)) {
                                                    if (fieldF2 == null) {
                                                        fieldF2 = v1.l.f(strSubstring3, map2);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar6 = (t1.b) y(fieldF2);
                                                        if (bVar6 != null) {
                                                            if (!bVar6.serialize()) {
                                                                iOrdinal = bVar6.ordinal();
                                                                iC = o0.c(bVar6.serialzeFeatures());
                                                                iA = v1.c.a(bVar6.parseFeatures());
                                                                if (bVar6.name().length() != 0) {
                                                                    bool = Boolean.TRUE;
                                                                    strSubstring3 = bVar6.name();
                                                                }
                                                                if (bVar6.label().length() != 0) {
                                                                    strLabel2 = bVar6.label();
                                                                }
                                                            }
                                                            declaredConstructors = constructorArr;
                                                            strArrH = strArr;
                                                            sArr2 = sArr;
                                                            annotationArrJ = annotationArr;
                                                            i18++;
                                                            cls3 = cls;
                                                            linkedHashMap = linkedHashMap2;
                                                            length = i14;
                                                            methods = methodArr;
                                                            i17 = 1;
                                                        }
                                                        String str4 = strSubstring3;
                                                        bVar5 = bVar6;
                                                        strA = str4;
                                                    } else {
                                                        strA = strSubstring3;
                                                        bVar5 = field;
                                                    }
                                                    int i21 = iOrdinal;
                                                    Boolean bool3 = bool;
                                                    if (m0Var == null) {
                                                    }
                                                    str = name;
                                                    linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i21, iC, iA, bVar2, bVar5, strLabel2, null));
                                                    iOrdinal = i21;
                                                }
                                            }
                                        }
                                        declaredConstructors = constructorArr;
                                        strArrH = strArr;
                                        sArr2 = sArr;
                                        annotationArrJ = annotationArr;
                                        i18++;
                                        cls3 = cls;
                                        linkedHashMap = linkedHashMap2;
                                        length = i14;
                                        methods = methodArr;
                                        i17 = 1;
                                    } else {
                                        str = name;
                                    }
                                    if (str.startsWith("is")) {
                                        map2 = map;
                                    } else {
                                        map2 = map;
                                    }
                                    declaredConstructors = constructorArr;
                                    strArrH = strArr;
                                    sArr2 = sArr;
                                    annotationArrJ = annotationArr;
                                    i18++;
                                    cls3 = cls;
                                    linkedHashMap = linkedHashMap2;
                                    length = i14;
                                    methods = methodArr;
                                    i17 = 1;
                                }
                            } catch (Throwable unused4) {
                                methodArr = methods;
                            }
                        }
                        if (A != null && (strArr2 = (String[]) A.get(cls3)) != null && Arrays.binarySearch(strArr2, name) >= 0) {
                        }
                        i18++;
                        cls3 = cls;
                        linkedHashMap = linkedHashMap2;
                        length = i14;
                        methods = methodArr;
                        i17 = 1;
                    } else {
                        methodArr = methods;
                        cls2 = returnType;
                    }
                    bool = Boolean.FALSE;
                    bVarN = (t1.b) x(t1.b.class, method2);
                    if (bVarN == null) {
                        bVarN = N(cls3, method2);
                    }
                    if (bVarN == null || !zT) {
                        bool = bool;
                        bVar = bVarN;
                    } else {
                        if (declaredConstructors == null && (constructorI = I((declaredConstructors = cls3.getDeclaredConstructors()), null)) != null) {
                            annotationArrJ = J(constructorI);
                            strArrH = H(cls3);
                            if (strArrH != null) {
                                String[] strArr3 = new String[strArrH.length];
                                System.arraycopy(strArrH, 0, strArr3, 0, strArrH.length);
                                Arrays.sort(strArr3);
                                short[] sArr3 = new short[strArrH.length];
                                for (short s9 = 0; s9 < strArrH.length; s9 = (short) (s9 + 1)) {
                                    sArr3[Arrays.binarySearch(strArr3, strArrH[s9])] = s9;
                                }
                                strArrH = strArr3;
                                sArr2 = sArr3;
                            }
                        }
                        if (strArrH == null || sArr2 == null || !name.startsWith("get")) {
                            bVar = bVarN;
                        } else {
                            String strR = r(name.substring(3));
                            int iBinarySearch = Arrays.binarySearch(strArrH, strR);
                            bVar = bVarN;
                            if (iBinarySearch < 0) {
                                for (int i22 = 0; i22 < strArrH.length; i22++) {
                                    if (strR.equalsIgnoreCase(strArrH[i22])) {
                                        iBinarySearch = i22;
                                        break;
                                    }
                                }
                            }
                            if (iBinarySearch >= 0) {
                                Annotation[] annotationArr2 = annotationArrJ[sArr2[iBinarySearch]];
                                if (annotationArr2 == null) {
                                    method = method2;
                                    bVar7 = bVar;
                                    break;
                                }
                                int length2 = annotationArr2.length;
                                int i23 = 0;
                                while (true) {
                                    if (i23 >= length2) {
                                        method = method2;
                                        bVar7 = bVar;
                                        break;
                                    }
                                    Annotation[] annotationArr3 = annotationArr2;
                                    Annotation annotation = annotationArr3[i23];
                                    method = method2;
                                    if (annotation instanceof t1.b) {
                                        bVar7 = (t1.b) annotation;
                                        break;
                                    }
                                    i23++;
                                    annotationArr2 = annotationArr3;
                                    method2 = method;
                                }
                                if (bVar7 == null && (fieldF3 = v1.l.f(strR, map2)) != null) {
                                    bVar7 = (t1.b) y(fieldF3);
                                }
                                constructorArr = declaredConstructors;
                                strArr = strArrH;
                                sArr = sArr2;
                                annotationArr = annotationArrJ;
                                bVar2 = bVar7;
                            }
                            strLabel2 = null;
                            if (bVar2 != null) {
                                if (bVar2.serialize()) {
                                    i18 = i18;
                                    i14 = i14;
                                    constructorArr = constructorArr;
                                    linkedHashMap2 = linkedHashMap2;
                                } else {
                                    i16 = i18;
                                    iOrdinal2 = bVar2.ordinal();
                                    iC = o0.c(bVar2.serialzeFeatures());
                                    iA = v1.c.a(bVar2.parseFeatures());
                                    if (bVar2.name().length() != 0) {
                                        String strName2 = bVar2.name();
                                        Method method4 = method;
                                        i18 = i16;
                                        i14 = i14;
                                        constructorArr = constructorArr;
                                        linkedHashMap2 = linkedHashMap2;
                                        linkedHashMap2.put(strName2, new d(strName2, method4, null, cls3, null, iOrdinal2, iC, iA, bVar2, null, null, null));
                                    } else {
                                        field = null;
                                        i18 = i16;
                                        if (bVar2.label().length() != 0) {
                                        }
                                        iOrdinal = iOrdinal2;
                                    }
                                }
                                declaredConstructors = constructorArr;
                                strArrH = strArr;
                                sArr2 = sArr;
                                annotationArrJ = annotationArr;
                                i18++;
                                cls3 = cls;
                                linkedHashMap = linkedHashMap2;
                                length = i14;
                                methods = methodArr;
                                i17 = 1;
                            } else {
                                field = null;
                                i18 = i18;
                                iOrdinal = 0;
                                iC = 0;
                                iA = 0;
                            }
                            if (name.startsWith("get")) {
                                if (name.length() >= 4 && !name.equals("getClass") && (!name.equals("getDeclaringClass") || !cls3.isEnum())) {
                                    cCharAt = name.charAt(3);
                                    if (Character.isUpperCase(cCharAt) || cCharAt > 512) {
                                        if (f2500b) {
                                            strL = r(name.substring(3));
                                        } else {
                                            strL = L(name);
                                        }
                                        if (f2501c || map2.containsKey(strL)) {
                                            strSubstring3 = strL;
                                        } else {
                                            strSubstring3 = name.substring(3);
                                            if (!map2.containsKey(strSubstring3)) {
                                                strSubstring3 = strL;
                                            }
                                        }
                                    } else {
                                        if (cCharAt == '_') {
                                            strSubstring3 = name.substring(3);
                                            Field field2 = (Field) map2.get(strSubstring3);
                                            if (field2 == null) {
                                                String strSubstring4 = name.substring(4);
                                                fieldF2 = v1.l.f(strSubstring4, map2);
                                                if (fieldF2 != null) {
                                                    strSubstring3 = strSubstring4;
                                                }
                                            } else {
                                                fieldF2 = field2;
                                            }
                                        } else if (cCharAt == 'f') {
                                            strSubstring3 = name.substring(3);
                                        } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                            strSubstring3 = name.substring(3);
                                            fieldF2 = v1.l.f(strSubstring3, map2);
                                            if (fieldF2 != null) {
                                            }
                                        } else {
                                            strSubstring3 = r(name.substring(3));
                                        }
                                        if (!S(cls3, strSubstring3)) {
                                            if (fieldF2 == null) {
                                                fieldF2 = v1.l.f(strSubstring3, map2);
                                            }
                                            if (fieldF2 == null && strSubstring3.length() > 1 && (cCharAt2 = strSubstring3.charAt(1)) >= 'A' && cCharAt2 <= 'Z') {
                                                fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                            }
                                            if (fieldF2 != null) {
                                                bVar6 = (t1.b) y(fieldF2);
                                                if (bVar6 != null) {
                                                    if (!bVar6.serialize()) {
                                                        iOrdinal = bVar6.ordinal();
                                                        iC = o0.c(bVar6.serialzeFeatures());
                                                        iA = v1.c.a(bVar6.parseFeatures());
                                                        if (bVar6.name().length() != 0) {
                                                            bool = Boolean.TRUE;
                                                            strSubstring3 = bVar6.name();
                                                        }
                                                        if (bVar6.label().length() != 0) {
                                                            strLabel2 = bVar6.label();
                                                        }
                                                    }
                                                    declaredConstructors = constructorArr;
                                                    strArrH = strArr;
                                                    sArr2 = sArr;
                                                    annotationArrJ = annotationArr;
                                                    i18++;
                                                    cls3 = cls;
                                                    linkedHashMap = linkedHashMap2;
                                                    length = i14;
                                                    methods = methodArr;
                                                    i17 = 1;
                                                }
                                                String str5 = strSubstring3;
                                                bVar5 = bVar6;
                                                strA = str5;
                                            } else {
                                                strA = strSubstring3;
                                                bVar5 = field;
                                            }
                                            int i24 = iOrdinal;
                                            Boolean bool4 = bool;
                                            if (m0Var == null && !bool4.booleanValue()) {
                                                strA = m0Var.a(strA);
                                            }
                                            str = name;
                                            linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i24, iC, iA, bVar2, bVar5, strLabel2, null));
                                            iOrdinal = i24;
                                        }
                                    }
                                    fieldF2 = field;
                                    if (!S(cls3, strSubstring3)) {
                                        if (fieldF2 == null) {
                                            fieldF2 = v1.l.f(strSubstring3, map2);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                        }
                                        if (fieldF2 != null) {
                                            bVar6 = (t1.b) y(fieldF2);
                                            if (bVar6 != null) {
                                                if (!bVar6.serialize()) {
                                                    iOrdinal = bVar6.ordinal();
                                                    iC = o0.c(bVar6.serialzeFeatures());
                                                    iA = v1.c.a(bVar6.parseFeatures());
                                                    if (bVar6.name().length() != 0) {
                                                        bool = Boolean.TRUE;
                                                        strSubstring3 = bVar6.name();
                                                    }
                                                    if (bVar6.label().length() != 0) {
                                                        strLabel2 = bVar6.label();
                                                    }
                                                }
                                                declaredConstructors = constructorArr;
                                                strArrH = strArr;
                                                sArr2 = sArr;
                                                annotationArrJ = annotationArr;
                                                i18++;
                                                cls3 = cls;
                                                linkedHashMap = linkedHashMap2;
                                                length = i14;
                                                methods = methodArr;
                                                i17 = 1;
                                            }
                                            String str6 = strSubstring3;
                                            bVar5 = bVar6;
                                            strA = str6;
                                        } else {
                                            strA = strSubstring3;
                                            bVar5 = field;
                                        }
                                        int i25 = iOrdinal;
                                        Boolean bool5 = bool;
                                        if (m0Var == null) {
                                        }
                                        str = name;
                                        linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i25, iC, iA, bVar2, bVar5, strLabel2, null));
                                        iOrdinal = i25;
                                    }
                                }
                                declaredConstructors = constructorArr;
                                strArrH = strArr;
                                sArr2 = sArr;
                                annotationArrJ = annotationArr;
                                i18++;
                                cls3 = cls;
                                linkedHashMap = linkedHashMap2;
                                length = i14;
                                methods = methodArr;
                                i17 = 1;
                            } else {
                                str = name;
                            }
                            if (str.startsWith("is") || str.length() < 3 || !(cls2 == Boolean.TYPE || cls2 == Boolean.class)) {
                                map2 = map;
                            } else {
                                char cCharAt3 = str.charAt(2);
                                if (Character.isUpperCase(cCharAt3)) {
                                    strSubstring = f2500b ? r(str.substring(2)) : Character.toLowerCase(str.charAt(2)) + str.substring(3);
                                    map2 = map;
                                    if (f2501c && !map2.containsKey(strSubstring)) {
                                        String strSubstring5 = str.substring(2);
                                        if (map2.containsKey(strSubstring5)) {
                                            strSubstring = strSubstring5;
                                        }
                                    }
                                } else {
                                    map2 = map;
                                    if (cCharAt3 == '_') {
                                        strSubstring = str.substring(3);
                                        fieldF = (Field) map2.get(strSubstring);
                                        if (fieldF == null && (fieldF = v1.l.f((strSubstring2 = str.substring(2)), map2)) != null) {
                                            strSubstring = strSubstring2;
                                        }
                                    } else if (cCharAt3 == 'f') {
                                        strSubstring = str.substring(2);
                                    } else {
                                        strSubstring = str.substring(2);
                                        fieldF = v1.l.f(strSubstring, map2);
                                        if (fieldF == null) {
                                        }
                                        declaredConstructors = constructorArr;
                                        strArrH = strArr;
                                        sArr2 = sArr;
                                        annotationArrJ = annotationArr;
                                        i18++;
                                        cls3 = cls;
                                        linkedHashMap = linkedHashMap2;
                                        length = i14;
                                        methods = methodArr;
                                        i17 = 1;
                                    }
                                    if (!S(cls3, strSubstring)) {
                                        if (fieldF == null) {
                                            fieldF = v1.l.f(strSubstring, map2);
                                        }
                                        if (fieldF == null) {
                                            fieldF = v1.l.f(str, map2);
                                        }
                                        if (fieldF != null) {
                                            bVar4 = (t1.b) y(fieldF);
                                            if (bVar4 != null) {
                                                if (!bVar4.serialize()) {
                                                    iOrdinal = bVar4.ordinal();
                                                    iC = o0.c(bVar4.serialzeFeatures());
                                                    iA = v1.c.a(bVar4.parseFeatures());
                                                    if (bVar4.name().length() != 0) {
                                                        strSubstring = bVar4.name();
                                                    }
                                                    if (bVar4.label().length() != 0) {
                                                        strLabel2 = bVar4.label();
                                                    }
                                                }
                                            }
                                            i15 = iOrdinal;
                                            bVar3 = bVar4;
                                        } else {
                                            i15 = iOrdinal;
                                            bVar3 = field;
                                        }
                                        if (m0Var != null) {
                                            strSubstring = m0Var.a(strSubstring);
                                        }
                                        str2 = strSubstring;
                                        if (!linkedHashMap2.containsKey(str2)) {
                                            linkedHashMap2.put(str2, new d(str2, method, fieldF, cls3, null, i15, iC, iA, bVar2, bVar3, strLabel2, null));
                                        }
                                    }
                                    declaredConstructors = constructorArr;
                                    strArrH = strArr;
                                    sArr2 = sArr;
                                    annotationArrJ = annotationArr;
                                    i18++;
                                    cls3 = cls;
                                    linkedHashMap = linkedHashMap2;
                                    length = i14;
                                    methods = methodArr;
                                    i17 = 1;
                                }
                                fieldF = field;
                                if (!S(cls3, strSubstring)) {
                                    if (fieldF == null) {
                                        fieldF = v1.l.f(strSubstring, map2);
                                    }
                                    if (fieldF == null) {
                                        fieldF = v1.l.f(str, map2);
                                    }
                                    if (fieldF != null) {
                                        bVar4 = (t1.b) y(fieldF);
                                        if (bVar4 != null) {
                                            if (!bVar4.serialize()) {
                                                iOrdinal = bVar4.ordinal();
                                                iC = o0.c(bVar4.serialzeFeatures());
                                                iA = v1.c.a(bVar4.parseFeatures());
                                                if (bVar4.name().length() != 0) {
                                                    strSubstring = bVar4.name();
                                                }
                                                if (bVar4.label().length() != 0) {
                                                    strLabel2 = bVar4.label();
                                                }
                                            }
                                        }
                                        i15 = iOrdinal;
                                        bVar3 = bVar4;
                                    } else {
                                        i15 = iOrdinal;
                                        bVar3 = field;
                                    }
                                    if (m0Var != null) {
                                        strSubstring = m0Var.a(strSubstring);
                                    }
                                    str2 = strSubstring;
                                    if (!linkedHashMap2.containsKey(str2)) {
                                        linkedHashMap2.put(str2, new d(str2, method, fieldF, cls3, null, i15, iC, iA, bVar2, bVar3, strLabel2, null));
                                    }
                                }
                                declaredConstructors = constructorArr;
                                strArrH = strArr;
                                sArr2 = sArr;
                                annotationArrJ = annotationArr;
                                i18++;
                                cls3 = cls;
                                linkedHashMap = linkedHashMap2;
                                length = i14;
                                methods = methodArr;
                                i17 = 1;
                            }
                            declaredConstructors = constructorArr;
                            strArrH = strArr;
                            sArr2 = sArr;
                            annotationArrJ = annotationArr;
                            i18++;
                            cls3 = cls;
                            linkedHashMap = linkedHashMap2;
                            length = i14;
                            methods = methodArr;
                            i17 = 1;
                        }
                    }
                    method = method2;
                    constructorArr = declaredConstructors;
                    sArr = sArr2;
                    annotationArr = annotationArrJ;
                    bVar2 = bVar;
                    strArr = strArrH;
                    strLabel2 = null;
                    if (bVar2 != null) {
                        if (bVar2.serialize()) {
                            i18 = i18;
                            i14 = i14;
                            constructorArr = constructorArr;
                            linkedHashMap2 = linkedHashMap2;
                        } else {
                            i16 = i18;
                            iOrdinal2 = bVar2.ordinal();
                            iC = o0.c(bVar2.serialzeFeatures());
                            iA = v1.c.a(bVar2.parseFeatures());
                            if (bVar2.name().length() != 0) {
                                String strName3 = bVar2.name();
                                Method method5 = method;
                                i18 = i16;
                                i14 = i14;
                                constructorArr = constructorArr;
                                linkedHashMap2 = linkedHashMap2;
                                linkedHashMap2.put(strName3, new d(strName3, method5, null, cls3, null, iOrdinal2, iC, iA, bVar2, null, null, null));
                            } else {
                                field = null;
                                i18 = i16;
                                if (bVar2.label().length() != 0) {
                                }
                                iOrdinal = iOrdinal2;
                            }
                        }
                        declaredConstructors = constructorArr;
                        strArrH = strArr;
                        sArr2 = sArr;
                        annotationArrJ = annotationArr;
                        i18++;
                        cls3 = cls;
                        linkedHashMap = linkedHashMap2;
                        length = i14;
                        methods = methodArr;
                        i17 = 1;
                    } else {
                        field = null;
                        i18 = i18;
                        iOrdinal = 0;
                        iC = 0;
                        iA = 0;
                    }
                    if (name.startsWith("get")) {
                        if (name.length() >= 4) {
                            cCharAt = name.charAt(3);
                            if (Character.isUpperCase(cCharAt)) {
                                if (f2500b) {
                                    strL = r(name.substring(3));
                                } else {
                                    strL = L(name);
                                }
                                if (f2501c) {
                                    strSubstring3 = strL;
                                } else {
                                    strSubstring3 = strL;
                                }
                                fieldF2 = field;
                                if (!S(cls3, strSubstring3)) {
                                    if (fieldF2 == null) {
                                        fieldF2 = v1.l.f(strSubstring3, map2);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                    }
                                    if (fieldF2 != null) {
                                        bVar6 = (t1.b) y(fieldF2);
                                        if (bVar6 != null) {
                                            if (!bVar6.serialize()) {
                                                iOrdinal = bVar6.ordinal();
                                                iC = o0.c(bVar6.serialzeFeatures());
                                                iA = v1.c.a(bVar6.parseFeatures());
                                                if (bVar6.name().length() != 0) {
                                                    bool = Boolean.TRUE;
                                                    strSubstring3 = bVar6.name();
                                                }
                                                if (bVar6.label().length() != 0) {
                                                    strLabel2 = bVar6.label();
                                                }
                                            }
                                            declaredConstructors = constructorArr;
                                            strArrH = strArr;
                                            sArr2 = sArr;
                                            annotationArrJ = annotationArr;
                                            i18++;
                                            cls3 = cls;
                                            linkedHashMap = linkedHashMap2;
                                            length = i14;
                                            methods = methodArr;
                                            i17 = 1;
                                        }
                                        String str7 = strSubstring3;
                                        bVar5 = bVar6;
                                        strA = str7;
                                    } else {
                                        strA = strSubstring3;
                                        bVar5 = field;
                                    }
                                    int i26 = iOrdinal;
                                    Boolean bool6 = bool;
                                    if (m0Var == null) {
                                    }
                                    str = name;
                                    linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i26, iC, iA, bVar2, bVar5, strLabel2, null));
                                    iOrdinal = i26;
                                }
                            } else {
                                if (f2500b) {
                                    strL = r(name.substring(3));
                                } else {
                                    strL = L(name);
                                }
                                if (f2501c) {
                                    strSubstring3 = strL;
                                } else {
                                    strSubstring3 = strL;
                                }
                                fieldF2 = field;
                                if (!S(cls3, strSubstring3)) {
                                    if (fieldF2 == null) {
                                        fieldF2 = v1.l.f(strSubstring3, map2);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = v1.l.f(r(name.substring(3)), map2);
                                    }
                                    if (fieldF2 != null) {
                                        bVar6 = (t1.b) y(fieldF2);
                                        if (bVar6 != null) {
                                            if (!bVar6.serialize()) {
                                                iOrdinal = bVar6.ordinal();
                                                iC = o0.c(bVar6.serialzeFeatures());
                                                iA = v1.c.a(bVar6.parseFeatures());
                                                if (bVar6.name().length() != 0) {
                                                    bool = Boolean.TRUE;
                                                    strSubstring3 = bVar6.name();
                                                }
                                                if (bVar6.label().length() != 0) {
                                                    strLabel2 = bVar6.label();
                                                }
                                            }
                                            declaredConstructors = constructorArr;
                                            strArrH = strArr;
                                            sArr2 = sArr;
                                            annotationArrJ = annotationArr;
                                            i18++;
                                            cls3 = cls;
                                            linkedHashMap = linkedHashMap2;
                                            length = i14;
                                            methods = methodArr;
                                            i17 = 1;
                                        }
                                        String str8 = strSubstring3;
                                        bVar5 = bVar6;
                                        strA = str8;
                                    } else {
                                        strA = strSubstring3;
                                        bVar5 = field;
                                    }
                                    int i27 = iOrdinal;
                                    Boolean bool7 = bool;
                                    if (m0Var == null) {
                                    }
                                    str = name;
                                    linkedHashMap2.put(strA, new d(strA, method, fieldF2, cls3, null, i27, iC, iA, bVar2, bVar5, strLabel2, null));
                                    iOrdinal = i27;
                                }
                            }
                        }
                        declaredConstructors = constructorArr;
                        strArrH = strArr;
                        sArr2 = sArr;
                        annotationArrJ = annotationArr;
                        i18++;
                        cls3 = cls;
                        linkedHashMap = linkedHashMap2;
                        length = i14;
                        methods = methodArr;
                        i17 = 1;
                    } else {
                        str = name;
                    }
                    if (str.startsWith("is")) {
                        map2 = map;
                    } else {
                        map2 = map;
                    }
                    declaredConstructors = constructorArr;
                    strArrH = strArr;
                    sArr2 = sArr;
                    annotationArrJ = annotationArr;
                    i18++;
                    cls3 = cls;
                    linkedHashMap = linkedHashMap2;
                    length = i14;
                    methods = methodArr;
                    i17 = 1;
                }
                i14 = i14;
            }
            i18++;
            cls3 = cls;
            linkedHashMap = linkedHashMap2;
            length = i14;
            methods = methodArr;
            i17 = 1;
        }
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        Field[] fields = cls.getFields();
        int i28 = 0;
        for (int length3 = fields.length; i28 < length3; length3 = i13) {
            Field field3 = fields[i28];
            if (Modifier.isStatic(field3.getModifiers())) {
                i13 = length3;
                i12 = i28;
            } else {
                t1.b bVar8 = (t1.b) y(field3);
                String name2 = field3.getName();
                if (bVar8 == null) {
                    i7 = 0;
                    i10 = 0;
                    i11 = 0;
                    strLabel = null;
                } else if (bVar8.serialize()) {
                    int iOrdinal3 = bVar8.ordinal();
                    int iC2 = o0.c(bVar8.serialzeFeatures());
                    int iA2 = v1.c.a(bVar8.parseFeatures());
                    if (bVar8.name().length() != 0) {
                        name2 = bVar8.name();
                    }
                    if (bVar8.label().length() != 0) {
                        i11 = iA2;
                        strLabel = bVar8.label();
                        i7 = iOrdinal3;
                        i10 = iC2;
                    } else {
                        i10 = iC2;
                        i11 = iA2;
                        strLabel = null;
                        i7 = iOrdinal3;
                    }
                } else {
                    i13 = length3;
                    i12 = i28;
                }
                if (m0Var != null) {
                    name2 = m0Var.a(name2);
                }
                if (linkedHashMap3.containsKey(name2)) {
                    i13 = length3;
                    i12 = i28;
                } else {
                    int i29 = i28;
                    String str9 = name2;
                    i12 = i29;
                    i13 = length3;
                    linkedHashMap3.put(str9, new d(str9, null, field3, cls, null, i7, i10, i11, null, bVar8, strLabel, null));
                }
            }
            i28 = i12 + 1;
        }
        ArrayList arrayList = new ArrayList();
        t1.d dVar = (t1.d) w(cls, t1.d.class);
        String[] strArrOrders = dVar != null ? dVar.orders() : null;
        if (strArrOrders == null || strArrOrders.length <= 0) {
            arrayList.addAll(linkedHashMap3.values());
            if (z10) {
                Collections.sort(arrayList);
            }
        } else {
            LinkedHashMap linkedHashMap4 = new LinkedHashMap(linkedHashMap3.size());
            for (d dVar2 : linkedHashMap3.values()) {
                linkedHashMap4.put(dVar2.f2441a, dVar2);
            }
            for (String str10 : strArrOrders) {
                d dVar3 = (d) linkedHashMap4.get(str10);
                if (dVar3 != null) {
                    arrayList.add(dVar3);
                    linkedHashMap4.remove(str10);
                }
            }
            arrayList.addAll(linkedHashMap4.values());
        }
        return arrayList;
    }

    public static String r(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        if (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    public static long s(String str) {
        long jCharAt = -3750763034362895579L;
        for (int i7 = 0; i7 < str.length(); i7++) {
            jCharAt = (jCharAt ^ ((long) str.charAt(i7))) * 1099511628211L;
        }
        return jCharAt;
    }

    public static long t(String str) {
        long j3 = -3750763034362895579L;
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt != '_' && cCharAt != '-') {
                if (cCharAt >= 'A' && cCharAt <= 'Z') {
                    cCharAt = (char) (cCharAt + ' ');
                }
                j3 = (j3 ^ ((long) cCharAt)) * 1099511628211L;
            }
        }
        return j3;
    }

    public static long u(String str) {
        long j3 = -3750763034362895579L;
        for (int i7 = 0; i7 < str.length(); i7++) {
            char cCharAt = str.charAt(i7);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                cCharAt = (char) (cCharAt + ' ');
            }
            j3 = (j3 ^ ((long) cCharAt)) * 1099511628211L;
        }
        return j3;
    }

    public static Type v(Type type, HashMap map) {
        if (type instanceof TypeVariable) {
            return (Type) map.get(type);
        }
        if (type instanceof ParameterizedType) {
            return b0(M(type), ((ParameterizedType) type).getActualTypeArguments(), map);
        }
        return type instanceof GenericArrayType ? new f(v(((GenericArrayType) type).getGenericComponentType(), map)) : type;
    }

    public static Annotation w(Class cls, Class cls2) {
        Annotation annotation = cls.getAnnotation(cls2);
        Type typeB = s1.a.b(cls);
        Class cls3 = typeB instanceof Class ? (Class) typeB : null;
        if (cls3 != null) {
            Annotation annotation2 = cls3.getAnnotation(cls2);
            Annotation[] annotations = cls3.getAnnotations();
            if (annotation2 == null && annotations.length > 0) {
                for (Annotation annotation3 : annotations) {
                    annotation2 = annotation3.annotationType().getAnnotation(cls2);
                    if (annotation2 != null) {
                        break;
                    }
                }
            }
            if (annotation2 != null) {
                return annotation2;
            }
        }
        Annotation[] annotations2 = cls.getAnnotations();
        if (annotation == null && annotations2.length > 0) {
            for (Annotation annotation4 : annotations2) {
                annotation = annotation4.annotationType().getAnnotation(cls2);
                if (annotation != null) {
                    return annotation;
                }
            }
        }
        return annotation;
    }

    public static Annotation x(Class cls, Method method) {
        Annotation annotation;
        Annotation annotation2 = method.getAnnotation(cls);
        Type typeB = s1.a.b(method.getDeclaringClass());
        Method declaredMethod = null;
        Class superclass = typeB instanceof Class ? (Class) typeB : null;
        if (superclass != null) {
            String name = method.getName();
            Class<?>[] parameterTypes = method.getParameterTypes();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredMethod = superclass.getDeclaredMethod(name, parameterTypes);
                    break;
                } catch (NoSuchMethodException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredMethod != null && (annotation = declaredMethod.getAnnotation(cls)) != null) {
                return annotation;
            }
        }
        return annotation2;
    }

    public static Annotation y(Field field) {
        Annotation annotation;
        Annotation annotation2 = field.getAnnotation(t1.b.class);
        Type typeB = s1.a.b(field.getDeclaringClass());
        Field declaredField = null;
        Class superclass = typeB instanceof Class ? (Class) typeB : null;
        if (superclass != null) {
            String name = field.getName();
            while (superclass != null && superclass != Object.class) {
                try {
                    declaredField = superclass.getDeclaredField(name);
                    break;
                } catch (NoSuchFieldException unused) {
                    superclass = superclass.getSuperclass();
                }
            }
            if (declaredField != null && (annotation = declaredField.getAnnotation(t1.b.class)) != null) {
                return annotation;
            }
        }
        return annotation2;
    }

    public static Class z(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return z(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            Type type2 = ((TypeVariable) type).getBounds()[0];
            return type2 instanceof Class ? (Class) type2 : z(type2);
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        return upperBounds.length == 1 ? z(upperBounds[0]) : Object.class;
    }
}
