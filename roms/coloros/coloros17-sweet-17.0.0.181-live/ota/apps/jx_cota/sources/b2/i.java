package b2;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import s1.m0;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f2475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f2476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Constructor f2477c;
    public final Constructor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f2478e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Method f2479f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f2480g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d[] f2481h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d[] f2482i;
    public final int j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2483k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2484l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String[] f2485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Type[] f2486n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String[] f2487o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2488p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Constructor f2489q;

    public i(Class cls, Class cls2, Constructor constructor, Constructor constructor2, Method method, Method method2, t1.d dVar, ArrayList arrayList) {
        t1.b bVar;
        this.f2475a = cls;
        this.f2476b = cls2;
        this.f2477c = constructor;
        this.d = constructor2;
        this.f2478e = method;
        t1.d dVar2 = (t1.d) q.w(cls, t1.d.class);
        int i7 = 0;
        this.j = dVar2 == null ? 0 : v1.c.a(dVar2.parseFeatures());
        this.f2479f = method2;
        if (dVar != null) {
            String strTypeName = dVar.typeName();
            String strTypeKey = dVar.typeKey();
            this.f2484l = strTypeKey.length() <= 0 ? null : strTypeKey;
            if (strTypeName.length() != 0) {
                this.f2483k = strTypeName;
            } else {
                this.f2483k = cls.getName();
            }
            String[] strArrOrders = dVar.orders();
            this.f2485m = strArrOrders.length == 0 ? null : strArrOrders;
        } else {
            this.f2483k = cls.getName();
            this.f2484l = null;
            this.f2485m = null;
        }
        int size = arrayList.size();
        d[] dVarArr = new d[size];
        this.f2481h = dVarArr;
        arrayList.toArray(dVarArr);
        d[] dVarArr2 = new d[size];
        if (this.f2485m != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(arrayList.size());
            for (int i10 = 0; i10 < size; i10++) {
                d dVar3 = dVarArr[i10];
                linkedHashMap.put(dVar3.f2441a, dVar3);
            }
            int i11 = 0;
            for (String str : this.f2485m) {
                d dVar4 = (d) linkedHashMap.get(str);
                if (dVar4 != null) {
                    dVarArr2[i11] = dVar4;
                    linkedHashMap.remove(str);
                    i11++;
                }
            }
            Iterator it = linkedHashMap.values().iterator();
            while (it.hasNext()) {
                dVarArr2[i11] = (d) it.next();
                i11++;
            }
        } else {
            System.arraycopy(dVarArr, 0, dVarArr2, 0, size);
            Arrays.sort(dVarArr2);
        }
        this.f2482i = Arrays.equals(this.f2481h, dVarArr2) ? this.f2481h : dVarArr2;
        if (constructor != null) {
            this.f2480g = constructor.getParameterTypes().length;
        } else if (method != null) {
            this.f2480g = method.getParameterTypes().length;
        } else {
            this.f2480g = 0;
        }
        if (constructor2 != null) {
            Class<?>[] parameterTypes = constructor2.getParameterTypes();
            this.f2486n = parameterTypes;
            boolean zT = q.T(cls);
            this.f2488p = zT;
            if (!zT) {
                if (parameterTypes.length == this.f2481h.length) {
                    while (true) {
                        Type[] typeArr = this.f2486n;
                        if (i7 >= typeArr.length) {
                            return;
                        }
                        if (typeArr[i7] == this.f2481h[i7].f2444e) {
                            i7++;
                        }
                    }
                }
                this.f2487o = c.e(constructor2);
                return;
            }
            this.f2487o = q.H(cls);
            try {
                this.f2489q = cls.getConstructor(null);
            } catch (Throwable unused) {
            }
            Annotation[][] annotationArrJ = q.J(constructor2);
            for (int i12 = 0; i12 < this.f2487o.length && i12 < annotationArrJ.length; i12++) {
                Annotation[] annotationArr = annotationArrJ[i12];
                int length = annotationArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length) {
                        bVar = null;
                        break;
                    }
                    Annotation annotation = annotationArr[i13];
                    if (annotation instanceof t1.b) {
                        bVar = (t1.b) annotation;
                        break;
                    }
                    i13++;
                }
                if (bVar != null) {
                    String strName = bVar.name();
                    if (strName.length() > 0) {
                        this.f2487o[i12] = strName;
                    }
                }
            }
        }
    }

    public static void a(ArrayList arrayList, d dVar) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            d dVar2 = (d) arrayList.get(size);
            if (dVar2.f2441a.equals(dVar.f2441a) && (!dVar2.f2447h || dVar.f2447h)) {
                if (dVar2.f2444e.isAssignableFrom(dVar.f2444e)) {
                    arrayList.set(size, dVar);
                    return;
                } else {
                    if (dVar2.compareTo(dVar) < 0) {
                        arrayList.set(size, dVar);
                        return;
                    }
                    return;
                }
            }
        }
        arrayList.add(dVar);
    }

    /* JADX WARN: Code duplicated, block: B:180:0x0345  */
    /* JADX WARN: Code duplicated, block: B:181:0x034a  */
    /* JADX WARN: Code duplicated, block: B:221:0x0448  */
    /* JADX WARN: Code duplicated, block: B:224:0x0451  */
    /* JADX WARN: Code duplicated, block: B:226:0x045b  */
    /* JADX WARN: Code duplicated, block: B:227:0x0460  */
    /* JADX WARN: Code duplicated, block: B:229:0x0463  */
    /* JADX WARN: Code duplicated, block: B:232:0x046e  */
    /* JADX WARN: Code duplicated, block: B:234:0x047b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0499  */
    /* JADX WARN: Code duplicated, block: B:239:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:241:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:243:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:246:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:248:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:250:0x0535  */
    /* JADX WARN: Code duplicated, block: B:251:0x0555  */
    /* JADX WARN: Code duplicated, block: B:258:0x0594  */
    /* JADX WARN: Code duplicated, block: B:260:0x059a  */
    /* JADX WARN: Code duplicated, block: B:261:0x05a0  */
    /* JADX WARN: Code duplicated, block: B:264:0x05ab  */
    /* JADX WARN: Code duplicated, block: B:270:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:277:0x0630  */
    /* JADX WARN: Code duplicated, block: B:278:0x0635  */
    /* JADX WARN: Code duplicated, block: B:284:0x0641  */
    /* JADX WARN: Code duplicated, block: B:291:0x0654  */
    /* JADX WARN: Code duplicated, block: B:293:0x065c  */
    /* JADX WARN: Code duplicated, block: B:295:0x0664  */
    /* JADX WARN: Code duplicated, block: B:299:0x067f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0690  */
    /* JADX WARN: Code duplicated, block: B:302:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:309:0x06d1  */
    /* JADX WARN: Code duplicated, block: B:311:0x06f3  */
    /* JADX WARN: Code duplicated, block: B:313:0x06fa  */
    /* JADX WARN: Code duplicated, block: B:315:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:316:0x071b  */
    /* JADX WARN: Code duplicated, block: B:318:0x072d  */
    /* JADX WARN: Code duplicated, block: B:320:0x0730  */
    /* JADX WARN: Code duplicated, block: B:328:0x078f  */
    /* JADX WARN: Code duplicated, block: B:329:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:332:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:333:0x07d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:334:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:338:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:339:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:340:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:343:0x07ed  */
    /* JADX WARN: Code duplicated, block: B:345:0x080b  */
    /* JADX WARN: Code duplicated, block: B:346:0x0822 A[PHI: r0 r6 r7
      0x0822: PHI (r0v28 int) = (r30v2 int), (r0v71 int) binds: [B:339:0x07e4, B:344:0x0809] A[DONT_GENERATE, DONT_INLINE]
      0x0822: PHI (r6v6 int) = (r6v5 int), (r6v9 int) binds: [B:339:0x07e4, B:344:0x0809] A[DONT_GENERATE, DONT_INLINE]
      0x0822: PHI (r7v12 int) = (r7v11 int), (r7v15 int) binds: [B:339:0x07e4, B:344:0x0809] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:348:0x0826  */
    /* JADX WARN: Code duplicated, block: B:350:0x082c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:354:0x0836  */
    /* JADX WARN: Code duplicated, block: B:357:0x0841  */
    /* JADX WARN: Code duplicated, block: B:359:0x084d  */
    /* JADX WARN: Code duplicated, block: B:361:0x085b  */
    /* JADX WARN: Code duplicated, block: B:364:0x0869  */
    /* JADX WARN: Code duplicated, block: B:366:0x086d  */
    /* JADX WARN: Code duplicated, block: B:398:0x0912  */
    /* JADX WARN: Code duplicated, block: B:399:0x0928  */
    /* JADX WARN: Code duplicated, block: B:401:0x092c  */
    /* JADX WARN: Code duplicated, block: B:402:0x0936  */
    /* JADX WARN: Code duplicated, block: B:404:0x093d  */
    /* JADX WARN: Code duplicated, block: B:407:0x0944  */
    /* JADX WARN: Code duplicated, block: B:411:0x096c  */
    /* JADX WARN: Code duplicated, block: B:413:0x0975  */
    /* JADX WARN: Code duplicated, block: B:415:0x097b  */
    /* JADX WARN: Code duplicated, block: B:416:0x098a  */
    /* JADX WARN: Code duplicated, block: B:418:0x09a8  */
    /* JADX WARN: Code duplicated, block: B:420:0x09cc  */
    /* JADX WARN: Code duplicated, block: B:421:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:423:0x09da  */
    /* JADX WARN: Code duplicated, block: B:425:0x09e4  */
    /* JADX WARN: Code duplicated, block: B:427:0x09ff  */
    /* JADX WARN: Code duplicated, block: B:431:0x0a56  */
    /* JADX WARN: Code duplicated, block: B:433:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:483:0x0b56  */
    /* JADX WARN: Code duplicated, block: B:486:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:489:0x0b79  */
    /* JADX WARN: Code duplicated, block: B:499:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:500:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:512:0x0c11 A[LOOP:7: B:511:0x0c0f->B:512:0x0c11, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:517:0x064c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:530:0x0a36 A[EDGE_INSN: B:530:0x0a36->B:429:0x0a36 BREAK  A[LOOP:3: B:297:0x067a->B:428:0x0a1e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x0856 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x0b94 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x0b8d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:398:0x0912, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static i b(Type type, Class cls) {
        Class cls2;
        Class<?> cls3;
        t1.d dVar;
        Class cls4;
        m0 m0Var;
        int i7;
        Class<Collection> cls5;
        Class<String> cls6;
        Constructor<?> constructor;
        Method method;
        Class<t1.b> cls7;
        String str;
        Class<t1.b> cls8;
        Class<Collection> cls9;
        Field[] fieldArr;
        Method[] methodArr;
        Class<?> cls10;
        HashMap map;
        Field field;
        ArrayList arrayList;
        Class<String> cls11;
        String str2;
        Method method2;
        Method[] methodArr2;
        int length;
        int i10;
        String str3;
        Class cls12;
        m0 m0Var2;
        Field[] fieldArr2;
        Class<t1.b> cls13;
        Class cls14;
        Method[] methods;
        int length2;
        int i11;
        Class cls15;
        Class superclass;
        String name;
        String strL;
        Field fieldF;
        int size;
        int i12;
        Object obj;
        Class cls16;
        int i13;
        d dVar2;
        Field field2;
        int i14;
        Method method3;
        String name2;
        Class<?> returnType;
        Class<?> cls17;
        Class<?>[] parameterTypes;
        t1.b bVarN;
        int iOrdinal;
        int iC;
        int iA;
        char cCharAt;
        ArrayList arrayList2;
        String strL2;
        Field fieldF2;
        Object obj2;
        int iA2;
        t1.b bVar;
        t1.b bVar2;
        Field[] fieldArr3;
        String strSubstring;
        Field fieldF3;
        String strR;
        String strSubstring2;
        int i15;
        Class<String> cls18;
        Class<t1.c> cls19;
        t1.c cVar;
        String strWithPrefix;
        Method[] methods2;
        int length3;
        int i16;
        t1.c cVar2;
        String strBuildMethod;
        Method method4;
        String str4;
        Method method5;
        Class<t1.c> cls20;
        t1.b bVarN2;
        int iOrdinal2;
        int i17;
        int i18;
        String name3;
        String str5;
        StringBuilder sb;
        StringBuilder sb2;
        char cCharAt2;
        int i19;
        int iC2;
        int iA3;
        Constructor<?> constructorF;
        String[] strArr;
        int i20;
        String[] strArr2;
        String[] strArrE;
        Class<?>[] parameterTypes2;
        Class<?>[] clsArr;
        t1.b bVar3;
        int iOrdinal3;
        int iC3;
        int iA4;
        t1.b bVar4;
        int i21;
        int iC4;
        int iA5;
        String strName;
        Annotation[][] annotationArr;
        t1.b bVar5;
        String strName2;
        Field fieldF4;
        int iOrdinal4;
        int iC5;
        int iA6;
        String str6;
        Constructor constructorF2;
        m0 m0VarNaming;
        Class cls21 = cls;
        boolean z10 = true;
        t1.d dVar3 = (t1.d) q.w(cls21, t1.d.class);
        m0 m0Var3 = (dVar3 == null || (m0VarNaming = dVar3.naming()) == null || m0VarNaming == m0.f8816a) ? null : m0VarNaming;
        Class clsE = e(cls21, dVar3);
        Field[] declaredFields = cls21.getDeclaredFields();
        Method[] methods3 = cls21.getMethods();
        HashMap mapC = c(cls21);
        boolean zT = q.T(cls21);
        Constructor<?>[] declaredConstructors = cls21.getDeclaredConstructors();
        Constructor constructorG = (!zT || declaredConstructors.length == 1) ? clsE == null ? g(cls21, declaredConstructors) : g(clsE, clsE.getDeclaredConstructors()) : null;
        ArrayList arrayList3 = new ArrayList();
        boolean z11 = cls21.isInterface() || Modifier.isAbstract(cls21.getModifiers());
        Class<Collection> cls22 = Collection.class;
        Class<?> cls23 = Object.class;
        Class<String> cls24 = String.class;
        if ((constructorG == null && clsE == null) || z11) {
            Type typeB = s1.a.b(cls21);
            if (!(typeB instanceof Class) || (constructorF2 = f(((Class) typeB).getConstructors())) == null) {
                constructorF = null;
            } else {
                try {
                    constructorF = cls21.getConstructor(constructorF2.getParameterTypes());
                } catch (NoSuchMethodException unused) {
                    constructorF = null;
                }
            }
            if (constructorF == null) {
                constructorF = f(declaredConstructors);
            }
            constructor = constructorF;
            if (constructor == null || z11) {
                cls3 = cls23;
                dVar = dVar3;
                char c5 = 1;
                m0Var = m0Var3;
                int i22 = 2;
                i7 = 0;
                cls5 = cls22;
                cls6 = cls24;
                method = null;
                for (Method method6 : methods3) {
                    if (Modifier.isStatic(method6.getModifiers()) && cls21.isAssignableFrom(method6.getReturnType()) && ((t1.a) q.x(t1.a.class, method6)) != null) {
                        if (method != null) {
                            throw new s1.d("multi-JSONCreator");
                        }
                        method = method6;
                    }
                }
                if (method != null) {
                    q.d0(method);
                    Class<?>[] parameterTypes3 = method.getParameterTypes();
                    if (parameterTypes3.length > 0) {
                        Annotation[][] annotationArrK = q.K(method);
                        int i23 = 0;
                        String[] strArrE2 = null;
                        while (i23 < parameterTypes3.length) {
                            Annotation[] annotationArr2 = annotationArrK[i23];
                            int length4 = annotationArr2.length;
                            int i24 = 0;
                            while (true) {
                                if (i24 >= length4) {
                                    bVar4 = null;
                                    break;
                                }
                                Annotation annotation = annotationArr2[i24];
                                if (annotation instanceof t1.b) {
                                    bVar4 = (t1.b) annotation;
                                    break;
                                }
                                i24++;
                            }
                            if (bVar4 == null) {
                                throw new s1.d("illegal json creator");
                            }
                            if (bVar4 != null) {
                                strName = bVar4.name();
                                int iOrdinal5 = bVar4.ordinal();
                                iC4 = o0.c(bVar4.serialzeFeatures());
                                iA5 = v1.c.a(bVar4.parseFeatures());
                                i21 = iOrdinal5;
                            } else {
                                i21 = 0;
                                iC4 = 0;
                                iA5 = 0;
                                strName = null;
                            }
                            if (strName == null || strName.length() == 0) {
                                if (strArrE2 == null) {
                                    strArrE2 = c.e(method);
                                }
                                strName = strArrE2[i23];
                            }
                            String[] strArr3 = strArrE2;
                            String str7 = strName;
                            a(arrayList3, new d(str7, cls21, parameterTypes3[i23], method.getGenericParameterTypes()[i23], q.F(cls21, str7, declaredFields), i21, iC4, iA5));
                            i23++;
                            cls21 = cls;
                            strArrE2 = strArr3;
                            parameterTypes3 = parameterTypes3;
                        }
                        return new i(cls, clsE, null, null, method, null, dVar, arrayList3);
                    }
                } else if (!z11) {
                    String name4 = cls21.getName();
                    if (!zT || declaredConstructors.length <= 0) {
                        int length5 = declaredConstructors.length;
                        int i25 = 0;
                        String[] strArr4 = null;
                        while (true) {
                            if (i25 >= length5) {
                                strArr = strArr4;
                                break;
                            }
                            Constructor<?> constructor2 = declaredConstructors[i25];
                            Class<?>[] parameterTypes4 = constructor2.getParameterTypes();
                            if (name4.equals("org.springframework.security.web.authentication.WebAuthenticationDetails")) {
                                if (parameterTypes4.length == i22 && parameterTypes4[0] == cls6 && parameterTypes4[c5] == cls6) {
                                    constructor2.setAccessible(c5);
                                    strArrE = c.e(constructor2);
                                    constructor = constructor2;
                                } else {
                                    i20 = i22;
                                }
                            } else if (name4.equals("org.springframework.security.web.authentication.preauth.PreAuthenticatedAuthenticationToken")) {
                                i20 = i22;
                                if (parameterTypes4.length == 3 && parameterTypes4[0] == cls3 && parameterTypes4[1] == cls3 && parameterTypes4[i20] == cls5) {
                                    constructor2.setAccessible(true);
                                    strArr2 = new String[3];
                                    strArr2[0] = "principal";
                                    strArr2[1] = "credentials";
                                    strArr2[i20] = "authorities";
                                    strArr = strArr2;
                                    constructor = constructor2;
                                    break;
                                }
                            } else {
                                i20 = i22;
                                if (name4.equals("org.springframework.security.core.authority.SimpleGrantedAuthority")) {
                                    if (parameterTypes4.length == 1 && parameterTypes4[0] == cls6) {
                                        strArr2 = new String[]{"authority"};
                                        strArr = strArr2;
                                        constructor = constructor2;
                                        break;
                                    }
                                } else if ((constructor2.getModifiers() & 1) != 0) {
                                    String[] strArrE3 = c.e(constructor2);
                                    if (strArrE3.length != 0 && (constructor == null || strArr4 == null || strArrE3.length > strArr4.length)) {
                                        constructor = constructor2;
                                        strArr4 = strArrE3;
                                    }
                                }
                            }
                            i25++;
                            i22 = i20;
                            c5 = 1;
                        }
                        if (strArr != null) {
                            parameterTypes2 = constructor.getParameterTypes();
                        } else {
                            parameterTypes2 = null;
                        }
                        if (strArr != null || parameterTypes2.length != strArr.length) {
                            throw new s1.d("default constructor not found. " + cls21);
                        }
                        Annotation[][] annotationArrJ = q.J(constructor);
                        int i26 = 0;
                        while (i26 < parameterTypes2.length) {
                            Annotation[] annotationArr3 = annotationArrJ[i26];
                            String str8 = strArr[i26];
                            int length6 = annotationArr3.length;
                            int i27 = 0;
                            while (true) {
                                if (i27 >= length6) {
                                    clsArr = parameterTypes2;
                                    bVar3 = null;
                                    break;
                                }
                                Annotation annotation2 = annotationArr3[i27];
                                clsArr = parameterTypes2;
                                if (annotation2 instanceof t1.b) {
                                    bVar3 = (t1.b) annotation2;
                                    break;
                                }
                                i27++;
                                parameterTypes2 = clsArr;
                            }
                            Class<?> cls25 = clsArr[i26];
                            Type type2 = constructor.getGenericParameterTypes()[i26];
                            Field fieldF5 = q.F(cls21, str8, declaredFields);
                            if (fieldF5 != null && bVar3 == null) {
                                bVar3 = (t1.b) q.y(fieldF5);
                            }
                            if (bVar3 != null) {
                                String strName3 = bVar3.name();
                                if (strName3.length() != 0) {
                                    str8 = strName3;
                                }
                                iOrdinal3 = bVar3.ordinal();
                                iC3 = o0.c(bVar3.serialzeFeatures());
                                iA4 = v1.c.a(bVar3.parseFeatures());
                            } else if ("org.springframework.security.core.userdetails.User".equals(name4) && "password".equals(str8)) {
                                iA4 = v1.c.InitStringFieldAsEmpty.f9748a;
                                iOrdinal3 = 0;
                                iC3 = 0;
                            } else {
                                iOrdinal3 = 0;
                                iA4 = 0;
                                iC3 = 0;
                            }
                            a(arrayList3, new d(str8, cls, cls25, type2, fieldF5, iOrdinal3, iC3, iA4));
                            i26++;
                            cls21 = cls;
                            name4 = name4;
                            parameterTypes2 = clsArr;
                        }
                        if (!zT && !cls.getName().equals("javax.servlet.http.Cookie")) {
                            return new i(cls, clsE, null, constructor, null, null, dVar, arrayList3);
                        }
                        cls2 = cls;
                        arrayList3 = arrayList3;
                        cls4 = clsE;
                        constructor = constructor;
                    } else {
                        strArrE = q.H(cls21);
                        Constructor<?> constructorI = q.I(declaredConstructors, strArrE);
                        q.d0(constructorI);
                        constructor = constructorI;
                    }
                    strArr = strArrE;
                    if (strArr != null) {
                        parameterTypes2 = constructor.getParameterTypes();
                    } else {
                        parameterTypes2 = null;
                    }
                    if (strArr != null) {
                    }
                    throw new s1.d("default constructor not found. " + cls21);
                }
                cls2 = cls21;
                arrayList3 = arrayList3;
                cls4 = clsE;
            } else {
                q.d0(constructor);
                Class<?>[] parameterTypes5 = constructor.getParameterTypes();
                if (parameterTypes5.length > 0) {
                    Annotation[][] annotationArrJ2 = q.J(constructor);
                    int i28 = 0;
                    String[] strArrE4 = null;
                    while (i28 < parameterTypes5.length && i28 < annotationArrJ2.length) {
                        Annotation[] annotationArr4 = annotationArrJ2[i28];
                        boolean z12 = z10;
                        int length7 = annotationArr4.length;
                        Class<?>[] clsArr2 = parameterTypes5;
                        int i29 = 0;
                        while (true) {
                            if (i29 >= length7) {
                                annotationArr = annotationArrJ2;
                                bVar5 = null;
                                break;
                            }
                            int i30 = i29;
                            Annotation annotation3 = annotationArr4[i30];
                            annotationArr = annotationArrJ2;
                            if (annotation3 instanceof t1.b) {
                                bVar5 = (t1.b) annotation3;
                                break;
                            }
                            i29 = i30 + 1;
                            annotationArrJ2 = annotationArr;
                        }
                        Class<Collection> cls26 = cls22;
                        Class<?> cls27 = clsArr2[i28];
                        Type type3 = constructor.getGenericParameterTypes()[i28];
                        if (bVar5 != null) {
                            fieldF4 = q.F(cls21, bVar5.name(), declaredFields);
                            iOrdinal4 = bVar5.ordinal();
                            iC5 = o0.c(bVar5.serialzeFeatures());
                            iA6 = v1.c.a(bVar5.parseFeatures());
                            strName2 = bVar5.name();
                        } else {
                            strName2 = null;
                            fieldF4 = null;
                            iOrdinal4 = 0;
                            iC5 = 0;
                            iA6 = 0;
                        }
                        if (strName2 == null || strName2.length() == 0) {
                            if (strArrE4 == null) {
                                strArrE4 = c.e(constructor);
                            }
                            strName2 = strArrE4[i28];
                        }
                        if (fieldF4 == null) {
                            if (strArrE4 == null) {
                                strArrE4 = zT ? q.H(cls21) : c.e(constructor);
                            }
                            str6 = strName2;
                            if (strArrE4.length > i28) {
                                fieldF4 = q.F(cls21, strArrE4[i28], declaredFields);
                            }
                        } else {
                            str6 = strName2;
                        }
                        Class<?> cls28 = cls23;
                        Field field3 = fieldF4;
                        String[] strArr5 = strArrE4;
                        String str9 = str6;
                        int i31 = i28;
                        Class cls29 = cls21;
                        ArrayList arrayList4 = arrayList3;
                        cls21 = cls29;
                        a(arrayList4, new d(str9, cls29, cls27, type3, field3, iOrdinal4, iC5, iA6));
                        i28 = i31 + 1;
                        cls22 = cls26;
                        arrayList3 = arrayList4;
                        cls23 = cls28;
                        cls24 = cls24;
                        clsE = clsE;
                        z10 = z12;
                        strArrE4 = strArr5;
                        m0Var3 = m0Var3;
                        dVar3 = dVar3;
                        parameterTypes5 = clsArr2;
                        annotationArrJ2 = annotationArr;
                    }
                }
                cls3 = cls23;
                dVar = dVar3;
                Class cls30 = clsE;
                m0Var = m0Var3;
                i7 = 0;
                cls5 = cls22;
                cls6 = cls24;
                cls2 = cls21;
                arrayList3 = arrayList3;
                cls4 = cls30;
            }
            if (constructorG != null) {
                q.d0(constructorG);
            }
            cls7 = t1.b.class;
            str = "set";
            if (cls4 != null) {
                cls19 = t1.c.class;
                cVar = (t1.c) q.w(cls4, cls19);
                if (cVar != null) {
                    strWithPrefix = cVar.withPrefix();
                } else {
                    strWithPrefix = null;
                }
                if (strWithPrefix == null) {
                    strWithPrefix = "with";
                }
                methods2 = cls4.getMethods();
                length3 = methods2.length;
                i16 = i7;
                while (i16 < length3) {
                    str4 = str;
                    method5 = methods2[i16];
                    if (Modifier.isStatic(method5.getModifiers())) {
                        cls20 = cls19;
                    } else {
                        cls20 = cls19;
                        if (method5.getReturnType().equals(cls4)) {
                            bVarN2 = (t1.b) q.x(cls7, method5);
                            if (bVarN2 == null) {
                                bVarN2 = q.N(cls2, method5);
                            }
                            if (bVarN2 != null) {
                                length3 = length3;
                                iOrdinal2 = i7;
                                i17 = iOrdinal2;
                                i18 = i17;
                            } else if (bVarN2.deserialize()) {
                                i19 = length3;
                                iOrdinal2 = bVarN2.ordinal();
                                iC2 = o0.c(bVarN2.serialzeFeatures());
                                iA3 = v1.c.a(bVarN2.parseFeatures());
                                if (bVarN2.name().length() != 0) {
                                    methods3 = methods3;
                                    mapC = mapC;
                                    cls20 = cls20;
                                    cls7 = cls7;
                                    declaredFields = declaredFields;
                                    cls5 = cls5;
                                    i16 = i16;
                                    cls3 = cls3;
                                    cls6 = cls6;
                                    str4 = str4;
                                    methods2 = methods2;
                                    arrayList3 = arrayList3;
                                    length3 = i19;
                                    strWithPrefix = strWithPrefix;
                                    a(arrayList3, new d(bVarN2.name(), method5, null, cls, type, iOrdinal2, iC2, iA3, bVarN2, null, null, mapC));
                                } else {
                                    i17 = iC2;
                                    i18 = iA3;
                                    length3 = i19;
                                }
                                i16++;
                                cls2 = cls;
                                arrayList3 = arrayList3;
                                str = str4;
                                cls6 = cls6;
                                cls3 = cls3;
                                strWithPrefix = strWithPrefix;
                                methods2 = methods2;
                                length3 = length3;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                cls7 = cls7;
                                cls19 = cls20;
                                i7 = 0;
                                mapC = mapC;
                                methods3 = methods3;
                            }
                            name3 = method5.getName();
                            if (name3.startsWith(str4) || name3.length() <= 3) {
                                if (strWithPrefix.length() == 0) {
                                    sb2 = new StringBuilder(name3);
                                } else {
                                    str5 = strWithPrefix;
                                    if (name3.startsWith(str5) && name3.length() > str5.length()) {
                                        sb = new StringBuilder(name3.substring(str5.length()));
                                        cCharAt2 = sb.charAt(i7);
                                        if (str5.length() != 0 || Character.isUpperCase(cCharAt2)) {
                                            sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                                            strWithPrefix = str5;
                                            a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                                        }
                                    }
                                    i16++;
                                    cls2 = cls;
                                    arrayList3 = arrayList3;
                                    str = str4;
                                    cls6 = cls6;
                                    cls3 = cls3;
                                    strWithPrefix = strWithPrefix;
                                    methods2 = methods2;
                                    length3 = length3;
                                    declaredFields = declaredFields;
                                    cls5 = cls5;
                                    cls7 = cls7;
                                    cls19 = cls20;
                                    i7 = 0;
                                    mapC = mapC;
                                    methods3 = methods3;
                                }
                                strWithPrefix = str5;
                                i16++;
                                cls2 = cls;
                                arrayList3 = arrayList3;
                                str = str4;
                                cls6 = cls6;
                                cls3 = cls3;
                                strWithPrefix = strWithPrefix;
                                methods2 = methods2;
                                length3 = length3;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                cls7 = cls7;
                                cls19 = cls20;
                                i7 = 0;
                                mapC = mapC;
                                methods3 = methods3;
                            } else {
                                sb2 = new StringBuilder(name3.substring(3));
                            }
                            sb = sb2;
                            str5 = strWithPrefix;
                            cCharAt2 = sb.charAt(i7);
                            if (str5.length() != 0) {
                            }
                            sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                            strWithPrefix = str5;
                            a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                            i16++;
                            cls2 = cls;
                            arrayList3 = arrayList3;
                            str = str4;
                            cls6 = cls6;
                            cls3 = cls3;
                            strWithPrefix = strWithPrefix;
                            methods2 = methods2;
                            length3 = length3;
                            declaredFields = declaredFields;
                            cls5 = cls5;
                            cls7 = cls7;
                            cls19 = cls20;
                            i7 = 0;
                            mapC = mapC;
                            methods3 = methods3;
                        }
                        cls20 = cls20;
                    }
                    str4 = str4;
                    i16++;
                    cls2 = cls;
                    arrayList3 = arrayList3;
                    str = str4;
                    cls6 = cls6;
                    cls3 = cls3;
                    strWithPrefix = strWithPrefix;
                    methods2 = methods2;
                    length3 = length3;
                    declaredFields = declaredFields;
                    cls5 = cls5;
                    cls7 = cls7;
                    cls19 = cls20;
                    i7 = 0;
                    mapC = mapC;
                    methods3 = methods3;
                }
                cls8 = cls7;
                cls9 = cls5;
                fieldArr = declaredFields;
                methodArr = methods3;
                cls10 = cls3;
                map = mapC;
                arrayList = arrayList3;
                cls11 = cls6;
                str2 = str;
                cVar2 = (t1.c) q.w(cls4, cls19);
                if (cVar2 != null) {
                    strBuildMethod = cVar2.buildMethod();
                } else {
                    strBuildMethod = null;
                }
                if (strBuildMethod != null || strBuildMethod.length() == 0) {
                    strBuildMethod = "build";
                }
                field = null;
                try {
                    method4 = cls4.getMethod(strBuildMethod, null);
                } catch (NoSuchMethodException | SecurityException unused2) {
                    method4 = null;
                }
                if (method4 == null) {
                    try {
                        method4 = cls4.getMethod("create", null);
                    } catch (NoSuchMethodException | SecurityException unused3) {
                    }
                }
                if (method4 != null) {
                    throw new s1.d("buildMethod not found.");
                }
                q.d0(method4);
                method2 = method4;
            } else {
                cls8 = cls7;
                cls9 = cls5;
                fieldArr = declaredFields;
                methodArr = methods3;
                cls10 = cls3;
                map = mapC;
                field = null;
                arrayList = arrayList3;
                cls11 = cls6;
                str2 = "set";
                method2 = null;
            }
            methodArr2 = methodArr;
            length = methodArr2.length;
            i10 = 0;
            while (true) {
                str3 = "get";
                if (i10 < length) {
                    break;
                }
                i14 = length;
                method3 = methodArr2[i10];
                name2 = method3.getName();
                if (Modifier.isStatic(method3.getModifiers())) {
                    methodArr2 = methodArr2;
                    field = field;
                    i10 = i10;
                    i14 = i14;
                    str2 = str2;
                    cls11 = cls11;
                    cls17 = cls10;
                    m0Var = m0Var;
                    cls8 = cls8;
                    cls4 = cls4;
                    fieldArr = fieldArr;
                } else {
                    returnType = method3.getReturnType();
                    if (!returnType.equals(Void.TYPE) || returnType.equals(method3.getDeclaringClass())) {
                        cls17 = cls10;
                        if (method3.getDeclaringClass() == cls17) {
                            parameterTypes = method3.getParameterTypes();
                            if (parameterTypes.length != 0) {
                                methodArr2 = methodArr2;
                                field = field;
                                i10 = i10;
                                i14 = i14;
                                cls4 = cls4;
                                cls11 = cls11;
                                fieldArr = fieldArr;
                                cls8 = cls8;
                                cls17 = cls17;
                            } else if (parameterTypes.length > 2) {
                                cls8 = cls8;
                                bVarN = (t1.b) q.x(cls8, method3);
                                i14 = i14;
                                iOrdinal = 0;
                                iC = 0;
                                iA = 0;
                                if (bVarN != null) {
                                    cls11 = cls11;
                                    cls4 = cls4;
                                    field = field;
                                    i10 = i10;
                                } else if (parameterTypes.length == 2) {
                                    i10 = i10;
                                    cls18 = cls11;
                                    if (parameterTypes[0] == cls18 || parameterTypes[1] != cls17) {
                                        field = null;
                                        cls4 = cls4;
                                        cls11 = cls18;
                                    } else {
                                        field = null;
                                        cls8 = cls8;
                                        i14 = i14;
                                        cls11 = cls18;
                                        cls17 = cls17;
                                        cls4 = cls4;
                                        methodArr2 = methodArr2;
                                        a(arrayList, new d("", method3, null, cls, type, 0, 0, 0, bVarN, null, null, map));
                                    }
                                    methodArr2 = methodArr2;
                                } else {
                                    cls11 = cls11;
                                    cls4 = cls4;
                                    i10 = i10;
                                    field = null;
                                }
                                if (parameterTypes.length != 1) {
                                    methodArr2 = methodArr2;
                                } else {
                                    if (bVarN == 0) {
                                        bVarN = q.N(cls, method3);
                                    }
                                    if (bVarN != null && name2.length() < 4) {
                                        methodArr2 = methodArr2;
                                    } else if (bVarN != null) {
                                        if (bVarN.deserialize()) {
                                            iOrdinal = bVarN.ordinal();
                                            iC = o0.c(bVarN.serialzeFeatures());
                                            iA = v1.c.a(bVarN.parseFeatures());
                                            if (bVarN.name().length() != 0) {
                                                a(arrayList, new d(bVarN.name(), method3, null, cls, type, iOrdinal, iC, iA, bVarN, null, null, map));
                                            } else if (bVarN == null) {
                                                cCharAt = name2.charAt(3);
                                                if (zT) {
                                                    arrayList2 = new ArrayList();
                                                    for (i15 = 0; i15 < methodArr2.length; i15++) {
                                                        if (methodArr2[i15].getName().startsWith("get")) {
                                                            arrayList2.add(methodArr2[i15].getName());
                                                        }
                                                    }
                                                } else {
                                                    arrayList2 = field;
                                                }
                                                if (Character.isUpperCase(cCharAt)) {
                                                    fieldArr = fieldArr;
                                                    if (zT) {
                                                        strL2 = q.L("g" + name2.substring(1));
                                                    } else if (q.f2500b) {
                                                        strL2 = q.r(name2.substring(3));
                                                    } else {
                                                        strL2 = q.L(name2);
                                                    }
                                                    fieldF2 = field;
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar2 = (t1.b) q.y(fieldF2);
                                                        if (bVar2 == null) {
                                                            obj2 = bVar2;
                                                        } else if (bVar2.deserialize()) {
                                                            iOrdinal = bVar2.ordinal();
                                                            iC = o0.c(bVar2.serialzeFeatures());
                                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                                            if (bVar2.name().length() != 0) {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                            } else {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                if (m0Var != null) {
                                                                    bVar = bVar2;
                                                                    strL2 = m0Var.a(strL2);
                                                                }
                                                                bVar = bVar2;
                                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                            }
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            str2 = str2;
                                                            m0Var = m0Var;
                                                            fieldArr = fieldArr;
                                                        }
                                                    } else {
                                                        obj2 = field;
                                                    }
                                                    iA2 = iA;
                                                    bVar = obj2;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                } else {
                                                    fieldArr = fieldArr;
                                                    if (zT) {
                                                        strL2 = q.L("g" + name2.substring(1));
                                                    } else if (q.f2500b) {
                                                        strL2 = q.r(name2.substring(3));
                                                    } else {
                                                        strL2 = q.L(name2);
                                                    }
                                                    fieldF2 = field;
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar2 = (t1.b) q.y(fieldF2);
                                                        if (bVar2 == null) {
                                                            obj2 = bVar2;
                                                        } else if (bVar2.deserialize()) {
                                                            methodArr2 = methodArr2;
                                                            str2 = str2;
                                                            m0Var = m0Var;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = bVar2.ordinal();
                                                            iC = o0.c(bVar2.serialzeFeatures());
                                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                                            if (bVar2.name().length() != 0) {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                            } else {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                if (m0Var != null) {
                                                                    bVar = bVar2;
                                                                    strL2 = m0Var.a(strL2);
                                                                }
                                                                bVar = bVar2;
                                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = field;
                                                    }
                                                    iA2 = iA;
                                                    bVar = obj2;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            } else {
                                                cCharAt = name2.charAt(3);
                                                if (zT) {
                                                    arrayList2 = new ArrayList();
                                                    while (i15 < methodArr2.length) {
                                                        if (methodArr2[i15].getName().startsWith("get")) {
                                                            arrayList2.add(methodArr2[i15].getName());
                                                        }
                                                    }
                                                } else {
                                                    arrayList2 = field;
                                                }
                                                if (Character.isUpperCase(cCharAt)) {
                                                    fieldArr = fieldArr;
                                                    if (zT) {
                                                        strL2 = q.L("g" + name2.substring(1));
                                                    } else if (q.f2500b) {
                                                        strL2 = q.r(name2.substring(3));
                                                    } else {
                                                        strL2 = q.L(name2);
                                                    }
                                                    fieldF2 = field;
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar2 = (t1.b) q.y(fieldF2);
                                                        if (bVar2 == null) {
                                                            obj2 = bVar2;
                                                        } else if (bVar2.deserialize()) {
                                                            methodArr2 = methodArr2;
                                                            str2 = str2;
                                                            m0Var = m0Var;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = bVar2.ordinal();
                                                            iC = o0.c(bVar2.serialzeFeatures());
                                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                                            if (bVar2.name().length() != 0) {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                            } else {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                if (m0Var != null) {
                                                                    bVar = bVar2;
                                                                    strL2 = m0Var.a(strL2);
                                                                }
                                                                bVar = bVar2;
                                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = field;
                                                    }
                                                    iA2 = iA;
                                                    bVar = obj2;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                } else {
                                                    fieldArr = fieldArr;
                                                    if (zT) {
                                                        strL2 = q.L("g" + name2.substring(1));
                                                    } else if (q.f2500b) {
                                                        strL2 = q.r(name2.substring(3));
                                                    } else {
                                                        strL2 = q.L(name2);
                                                    }
                                                    fieldF2 = field;
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                                    }
                                                    if (fieldF2 == null) {
                                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                    }
                                                    if (fieldF2 != null) {
                                                        bVar2 = (t1.b) q.y(fieldF2);
                                                        if (bVar2 == null) {
                                                            obj2 = bVar2;
                                                        } else if (bVar2.deserialize()) {
                                                            methodArr2 = methodArr2;
                                                            str2 = str2;
                                                            m0Var = m0Var;
                                                            fieldArr = fieldArr;
                                                        } else {
                                                            iOrdinal = bVar2.ordinal();
                                                            iC = o0.c(bVar2.serialzeFeatures());
                                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                                            if (bVar2.name().length() != 0) {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                            } else {
                                                                methodArr2 = methodArr2;
                                                                fieldArr = fieldArr;
                                                                if (m0Var != null) {
                                                                    bVar = bVar2;
                                                                    strL2 = m0Var.a(strL2);
                                                                }
                                                                bVar = bVar2;
                                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                            }
                                                        }
                                                    } else {
                                                        obj2 = field;
                                                    }
                                                    iA2 = iA;
                                                    bVar = obj2;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        }
                                        methodArr2 = methodArr2;
                                    } else if ((bVarN == null || name2.startsWith(str2)) && cls4 == null) {
                                        cCharAt = name2.charAt(3);
                                        if (zT) {
                                            arrayList2 = new ArrayList();
                                            while (i15 < methodArr2.length) {
                                                if (methodArr2[i15].getName().startsWith("get")) {
                                                    arrayList2.add(methodArr2[i15].getName());
                                                }
                                            }
                                        } else {
                                            arrayList2 = field;
                                        }
                                        if (Character.isUpperCase(cCharAt) || cCharAt > 512) {
                                            fieldArr = fieldArr;
                                            if (zT) {
                                                strL2 = q.L("g" + name2.substring(1));
                                            } else if (q.f2500b) {
                                                strL2 = q.r(name2.substring(3));
                                            } else {
                                                strL2 = q.L(name2);
                                            }
                                        } else {
                                            if (cCharAt == '_') {
                                                if (zT) {
                                                    strSubstring = arrayList2.contains("g" + name2.substring(1)) ? name2.substring(3) : "is" + name2.substring(3);
                                                    fieldArr3 = fieldArr;
                                                    fieldF3 = q.F(cls, strSubstring, fieldArr3);
                                                } else {
                                                    fieldArr3 = fieldArr;
                                                    strSubstring = name2.substring(4);
                                                    fieldF2 = q.F(cls, strSubstring, fieldArr3);
                                                    if (fieldF2 == null && (fieldF2 = q.F(cls, (strSubstring2 = name2.substring(3)), fieldArr3)) != null) {
                                                        strSubstring = strSubstring2;
                                                    }
                                                }
                                                strL2 = strSubstring;
                                                fieldArr = fieldArr3;
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, strL2, fieldArr);
                                                }
                                                if (fieldF2 == null && parameterTypes[0] == Boolean.TYPE) {
                                                    fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                }
                                                if (fieldF2 != null) {
                                                    bVar2 = (t1.b) q.y(fieldF2);
                                                    if (bVar2 == null) {
                                                        obj2 = bVar2;
                                                    } else if (bVar2.deserialize()) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = bVar2.ordinal();
                                                        iC = o0.c(bVar2.serialzeFeatures());
                                                        iA2 = v1.c.a(bVar2.parseFeatures());
                                                        if (bVar2.name().length() != 0) {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            if (m0Var != null) {
                                                                bVar = bVar2;
                                                                strL2 = m0Var.a(strL2);
                                                            }
                                                            bVar = bVar2;
                                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                        }
                                                    }
                                                } else {
                                                    obj2 = field;
                                                }
                                                iA2 = iA;
                                                bVar = obj2;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            } else {
                                                fieldArr3 = fieldArr;
                                                if (cCharAt == 'f') {
                                                    strR = name2.substring(3);
                                                } else if (name2.length() < 5 || !Character.isUpperCase(name2.charAt(4))) {
                                                    strSubstring = name2.substring(3);
                                                    fieldF3 = q.F(cls, strSubstring, fieldArr3);
                                                    if (fieldF3 == null) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr3;
                                                    }
                                                } else {
                                                    strR = q.r(name2.substring(3));
                                                }
                                                strL2 = strR;
                                                fieldArr = fieldArr3;
                                            }
                                            fieldF2 = fieldF3;
                                            strL2 = strSubstring;
                                            fieldArr = fieldArr3;
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, strL2, fieldArr);
                                            }
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                            }
                                            if (fieldF2 != null) {
                                                bVar2 = (t1.b) q.y(fieldF2);
                                                if (bVar2 == null) {
                                                    obj2 = bVar2;
                                                } else if (bVar2.deserialize()) {
                                                    methodArr2 = methodArr2;
                                                    str2 = str2;
                                                    m0Var = m0Var;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = bVar2.ordinal();
                                                    iC = o0.c(bVar2.serialzeFeatures());
                                                    iA2 = v1.c.a(bVar2.parseFeatures());
                                                    if (bVar2.name().length() != 0) {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                    } else {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        if (m0Var != null) {
                                                            bVar = bVar2;
                                                            strL2 = m0Var.a(strL2);
                                                        }
                                                        bVar = bVar2;
                                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                    }
                                                }
                                            } else {
                                                obj2 = field;
                                            }
                                            iA2 = iA;
                                            bVar = obj2;
                                            if (m0Var != null) {
                                                bVar = bVar2;
                                                strL2 = m0Var.a(strL2);
                                            }
                                            bVar = bVar2;
                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                        }
                                        fieldF2 = field;
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, strL2, fieldArr);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                        }
                                        if (fieldF2 != null) {
                                            bVar2 = (t1.b) q.y(fieldF2);
                                            if (bVar2 == null) {
                                                obj2 = bVar2;
                                            } else if (bVar2.deserialize()) {
                                                methodArr2 = methodArr2;
                                                str2 = str2;
                                                m0Var = m0Var;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = bVar2.ordinal();
                                                iC = o0.c(bVar2.serialzeFeatures());
                                                iA2 = v1.c.a(bVar2.parseFeatures());
                                                if (bVar2.name().length() != 0) {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                } else {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        } else {
                                            obj2 = field;
                                        }
                                        iA2 = iA;
                                        bVar = obj2;
                                        if (m0Var != null) {
                                            bVar = bVar2;
                                            strL2 = m0Var.a(strL2);
                                        }
                                        bVar = bVar2;
                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                    } else {
                                        methodArr2 = methodArr2;
                                    }
                                }
                            }
                        }
                        cls17 = cls17;
                    } else {
                        methodArr2 = methodArr2;
                        field = field;
                        i10 = i10;
                        i14 = i14;
                        str2 = str2;
                        cls11 = cls11;
                        cls17 = cls10;
                        m0Var = m0Var;
                        cls8 = cls8;
                        cls4 = cls4;
                        fieldArr = fieldArr;
                    }
                }
                i10++;
                fieldArr = fieldArr;
                m0Var = m0Var;
                methodArr2 = methodArr2;
                cls4 = cls4;
                length = i14;
                field = field;
                str2 = str2;
                cls8 = cls8;
                cls10 = cls17;
                cls11 = cls11;
            }
            Field field4 = field;
            cls12 = cls4;
            m0Var2 = m0Var;
            fieldArr2 = fieldArr;
            cls13 = cls8;
            cls14 = cls;
            d(cls14, type, m0Var2, arrayList, cls14.getFields());
            methods = cls14.getMethods();
            length2 = methods.length;
            i11 = 0;
            while (i11 < length2) {
                int i32 = length2;
                Method method7 = methods[i11];
                name = method7.getName();
                if (name.length() < 4 && !Modifier.isStatic(method7.getModifiers())) {
                    if (cls12 != null && name.startsWith(str3) && Character.isUpperCase(name.charAt(3))) {
                        if (method7.getParameterTypes().length == 0) {
                            cls9 = cls9;
                            if (cls9.isAssignableFrom(method7.getReturnType()) || Map.class.isAssignableFrom(method7.getReturnType()) || AtomicBoolean.class == method7.getReturnType() || AtomicInteger.class == method7.getReturnType() || AtomicLong.class == method7.getReturnType()) {
                                Class<t1.b> cls31 = cls13;
                                t1.b bVar6 = (t1.b) q.x(cls31, method7);
                                if (bVar6 == null || !bVar6.deserialize()) {
                                    if (bVar6 == null || bVar6.name().length() <= 0) {
                                        strL = q.L(name);
                                        fieldF = q.F(cls14, strL, fieldArr2);
                                        if (fieldF != null) {
                                            t1.b bVar7 = (t1.b) q.y(fieldF);
                                            if (bVar7 == null || bVar7.deserialize()) {
                                                methods = methods;
                                                if (!cls9.isAssignableFrom(method7.getReturnType()) && !Map.class.isAssignableFrom(method7.getReturnType())) {
                                                }
                                                if (m0Var2 != null) {
                                                    strL = m0Var2.a(strL);
                                                }
                                                size = arrayList.size();
                                                i12 = 0;
                                                while (true) {
                                                    if (i12 >= size) {
                                                        obj = field4;
                                                        break;
                                                    }
                                                    Object obj3 = arrayList.get(i12);
                                                    i12++;
                                                    i13 = size;
                                                    dVar2 = (d) obj3;
                                                    if (!dVar2.f2441a.equals(strL) || ((field2 = dVar2.f2443c) != null && dVar2.c() != null && field2.getName().equals(strL))) {
                                                        obj = dVar2;
                                                        break;
                                                    }
                                                    size = i13;
                                                }
                                                if (obj != null) {
                                                    i11 = i11;
                                                    str3 = str3;
                                                    i32 = i32;
                                                    cls13 = cls31;
                                                    cls9 = cls9;
                                                    cls16 = cls;
                                                } else {
                                                    i32 = i32;
                                                    cls13 = cls31;
                                                    cls9 = cls9;
                                                    i11 = i11;
                                                    Field field5 = fieldF;
                                                    str3 = str3;
                                                    cls16 = cls;
                                                    a(arrayList, new d(strL, method7, field5, cls16, type, 0, 0, 0, bVar6, null, null, map));
                                                }
                                            }
                                        }
                                        fieldF = field4;
                                        if (m0Var2 != null) {
                                            strL = m0Var2.a(strL);
                                        }
                                        size = arrayList.size();
                                        i12 = 0;
                                        while (true) {
                                            if (i12 >= size) {
                                                obj = field4;
                                                break;
                                            }
                                            Object obj4 = arrayList.get(i12);
                                            i12++;
                                            i13 = size;
                                            dVar2 = (d) obj4;
                                            if (!dVar2.f2441a.equals(strL)) {
                                                size = i13;
                                            }
                                            obj = dVar2;
                                            break;
                                        }
                                        if (obj != null) {
                                            i11 = i11;
                                            str3 = str3;
                                            i32 = i32;
                                            cls13 = cls31;
                                            cls9 = cls9;
                                            cls16 = cls;
                                        } else {
                                            i32 = i32;
                                            cls13 = cls31;
                                            cls9 = cls9;
                                            i11 = i11;
                                            Field field6 = fieldF;
                                            str3 = str3;
                                            cls16 = cls;
                                            a(arrayList, new d(strL, method7, field6, cls16, type, 0, 0, 0, bVar6, null, null, map));
                                        }
                                    } else {
                                        strL = bVar6.name();
                                    }
                                    methods = methods;
                                    fieldF = field4;
                                    if (m0Var2 != null) {
                                        strL = m0Var2.a(strL);
                                    }
                                    size = arrayList.size();
                                    i12 = 0;
                                    while (true) {
                                        if (i12 >= size) {
                                            obj = field4;
                                            break;
                                        }
                                        Object obj5 = arrayList.get(i12);
                                        i12++;
                                        i13 = size;
                                        dVar2 = (d) obj5;
                                        if (!dVar2.f2441a.equals(strL)) {
                                            size = i13;
                                        }
                                        obj = dVar2;
                                        break;
                                    }
                                    if (obj != null) {
                                        i11 = i11;
                                        str3 = str3;
                                        i32 = i32;
                                        cls13 = cls31;
                                        cls9 = cls9;
                                        cls16 = cls;
                                    } else {
                                        i32 = i32;
                                        cls13 = cls31;
                                        cls9 = cls9;
                                        i11 = i11;
                                        Field field7 = fieldF;
                                        str3 = str3;
                                        cls16 = cls;
                                        a(arrayList, new d(strL, method7, field7, cls16, type, 0, 0, 0, bVar6, null, null, map));
                                    }
                                }
                                cls13 = cls31;
                            } else {
                                cls13 = cls13;
                            }
                        }
                    }
                    i11++;
                    cls14 = cls16;
                    str3 = str3;
                    methods = methods;
                    length2 = i32;
                    cls9 = cls9;
                    cls13 = cls13;
                }
                i11++;
                cls14 = cls16;
                str3 = str3;
                methods = methods;
                length2 = i32;
                cls9 = cls9;
                cls13 = cls13;
            }
            cls15 = cls14;
            if (arrayList.size() == 0 && q.X(cls15)) {
                for (superclass = cls15; superclass != null; superclass = superclass.getSuperclass()) {
                    d(cls15, type, m0Var2, arrayList, fieldArr2);
                }
            }
            return new i(cls15, cls12, constructorG, constructor, method, method2, dVar, arrayList);
        }
        cls2 = cls21;
        cls3 = cls23;
        dVar = dVar3;
        cls4 = clsE;
        m0Var = m0Var3;
        i7 = 0;
        cls5 = cls22;
        cls6 = cls24;
        constructor = null;
        method = null;
        if (constructorG != null) {
            q.d0(constructorG);
        }
        cls7 = t1.b.class;
        str = "set";
        if (cls4 != null) {
            cls19 = t1.c.class;
            cVar = (t1.c) q.w(cls4, cls19);
            if (cVar != null) {
                strWithPrefix = cVar.withPrefix();
            } else {
                strWithPrefix = null;
            }
            if (strWithPrefix == null) {
                strWithPrefix = "with";
            }
            methods2 = cls4.getMethods();
            length3 = methods2.length;
            i16 = i7;
            while (i16 < length3) {
                str4 = str;
                method5 = methods2[i16];
                if (Modifier.isStatic(method5.getModifiers())) {
                    cls20 = cls19;
                } else {
                    cls20 = cls19;
                    if (method5.getReturnType().equals(cls4)) {
                        bVarN2 = (t1.b) q.x(cls7, method5);
                        if (bVarN2 == null) {
                            bVarN2 = q.N(cls2, method5);
                        }
                        if (bVarN2 != null) {
                            length3 = length3;
                            iOrdinal2 = i7;
                            i17 = iOrdinal2;
                            i18 = i17;
                        } else if (bVarN2.deserialize()) {
                            i19 = length3;
                            iOrdinal2 = bVarN2.ordinal();
                            iC2 = o0.c(bVarN2.serialzeFeatures());
                            iA3 = v1.c.a(bVarN2.parseFeatures());
                            if (bVarN2.name().length() != 0) {
                                methods3 = methods3;
                                mapC = mapC;
                                cls20 = cls20;
                                cls7 = cls7;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                i16 = i16;
                                cls3 = cls3;
                                cls6 = cls6;
                                str4 = str4;
                                methods2 = methods2;
                                arrayList3 = arrayList3;
                                length3 = i19;
                                strWithPrefix = strWithPrefix;
                                a(arrayList3, new d(bVarN2.name(), method5, null, cls, type, iOrdinal2, iC2, iA3, bVarN2, null, null, mapC));
                            } else {
                                i17 = iC2;
                                i18 = iA3;
                                length3 = i19;
                            }
                            i16++;
                            cls2 = cls;
                            arrayList3 = arrayList3;
                            str = str4;
                            cls6 = cls6;
                            cls3 = cls3;
                            strWithPrefix = strWithPrefix;
                            methods2 = methods2;
                            length3 = length3;
                            declaredFields = declaredFields;
                            cls5 = cls5;
                            cls7 = cls7;
                            cls19 = cls20;
                            i7 = 0;
                            mapC = mapC;
                            methods3 = methods3;
                        }
                        name3 = method5.getName();
                        if (name3.startsWith(str4)) {
                            if (strWithPrefix.length() == 0) {
                                sb2 = new StringBuilder(name3);
                                sb = sb2;
                                str5 = strWithPrefix;
                                cCharAt2 = sb.charAt(i7);
                                if (str5.length() != 0) {
                                }
                                sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                                strWithPrefix = str5;
                                a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                                i16++;
                                cls2 = cls;
                                arrayList3 = arrayList3;
                                str = str4;
                                cls6 = cls6;
                                cls3 = cls3;
                                strWithPrefix = strWithPrefix;
                                methods2 = methods2;
                                length3 = length3;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                cls7 = cls7;
                                cls19 = cls20;
                                i7 = 0;
                                mapC = mapC;
                                methods3 = methods3;
                            } else {
                                str5 = strWithPrefix;
                                if (name3.startsWith(str5)) {
                                    sb = new StringBuilder(name3.substring(str5.length()));
                                    cCharAt2 = sb.charAt(i7);
                                    if (str5.length() != 0) {
                                    }
                                    sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                                    strWithPrefix = str5;
                                    a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                                    i16++;
                                    cls2 = cls;
                                    arrayList3 = arrayList3;
                                    str = str4;
                                    cls6 = cls6;
                                    cls3 = cls3;
                                    strWithPrefix = strWithPrefix;
                                    methods2 = methods2;
                                    length3 = length3;
                                    declaredFields = declaredFields;
                                    cls5 = cls5;
                                    cls7 = cls7;
                                    cls19 = cls20;
                                    i7 = 0;
                                    mapC = mapC;
                                    methods3 = methods3;
                                }
                            }
                        } else if (strWithPrefix.length() == 0) {
                            sb2 = new StringBuilder(name3);
                            sb = sb2;
                            str5 = strWithPrefix;
                            cCharAt2 = sb.charAt(i7);
                            if (str5.length() != 0) {
                            }
                            sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                            strWithPrefix = str5;
                            a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                            i16++;
                            cls2 = cls;
                            arrayList3 = arrayList3;
                            str = str4;
                            cls6 = cls6;
                            cls3 = cls3;
                            strWithPrefix = strWithPrefix;
                            methods2 = methods2;
                            length3 = length3;
                            declaredFields = declaredFields;
                            cls5 = cls5;
                            cls7 = cls7;
                            cls19 = cls20;
                            i7 = 0;
                            mapC = mapC;
                            methods3 = methods3;
                        } else {
                            str5 = strWithPrefix;
                            if (name3.startsWith(str5)) {
                                sb = new StringBuilder(name3.substring(str5.length()));
                                cCharAt2 = sb.charAt(i7);
                                if (str5.length() != 0) {
                                }
                                sb.setCharAt(i7, Character.toLowerCase(cCharAt2));
                                strWithPrefix = str5;
                                a(arrayList3, new d(sb.toString(), method5, null, cls, type, iOrdinal2, i17, i18, bVarN2, null, null, mapC));
                                i16++;
                                cls2 = cls;
                                arrayList3 = arrayList3;
                                str = str4;
                                cls6 = cls6;
                                cls3 = cls3;
                                strWithPrefix = strWithPrefix;
                                methods2 = methods2;
                                length3 = length3;
                                declaredFields = declaredFields;
                                cls5 = cls5;
                                cls7 = cls7;
                                cls19 = cls20;
                                i7 = 0;
                                mapC = mapC;
                                methods3 = methods3;
                            }
                        }
                        strWithPrefix = str5;
                        i16++;
                        cls2 = cls;
                        arrayList3 = arrayList3;
                        str = str4;
                        cls6 = cls6;
                        cls3 = cls3;
                        strWithPrefix = strWithPrefix;
                        methods2 = methods2;
                        length3 = length3;
                        declaredFields = declaredFields;
                        cls5 = cls5;
                        cls7 = cls7;
                        cls19 = cls20;
                        i7 = 0;
                        mapC = mapC;
                        methods3 = methods3;
                    }
                    cls20 = cls20;
                }
                str4 = str4;
                i16++;
                cls2 = cls;
                arrayList3 = arrayList3;
                str = str4;
                cls6 = cls6;
                cls3 = cls3;
                strWithPrefix = strWithPrefix;
                methods2 = methods2;
                length3 = length3;
                declaredFields = declaredFields;
                cls5 = cls5;
                cls7 = cls7;
                cls19 = cls20;
                i7 = 0;
                mapC = mapC;
                methods3 = methods3;
            }
            cls8 = cls7;
            cls9 = cls5;
            fieldArr = declaredFields;
            methodArr = methods3;
            cls10 = cls3;
            map = mapC;
            arrayList = arrayList3;
            cls11 = cls6;
            str2 = str;
            cVar2 = (t1.c) q.w(cls4, cls19);
            if (cVar2 != null) {
                strBuildMethod = cVar2.buildMethod();
            } else {
                strBuildMethod = null;
            }
            if (strBuildMethod != null) {
                strBuildMethod = "build";
            } else {
                strBuildMethod = "build";
            }
            field = null;
            method4 = cls4.getMethod(strBuildMethod, null);
            if (method4 == null) {
                method4 = cls4.getMethod("create", null);
            }
            if (method4 != null) {
                throw new s1.d("buildMethod not found.");
            }
            q.d0(method4);
            method2 = method4;
        } else {
            cls8 = cls7;
            cls9 = cls5;
            fieldArr = declaredFields;
            methodArr = methods3;
            cls10 = cls3;
            map = mapC;
            field = null;
            arrayList = arrayList3;
            cls11 = cls6;
            str2 = "set";
            method2 = null;
        }
        methodArr2 = methodArr;
        length = methodArr2.length;
        i10 = 0;
        while (true) {
            str3 = "get";
            if (i10 < length) {
                break;
                break;
            }
            i14 = length;
            method3 = methodArr2[i10];
            name2 = method3.getName();
            if (Modifier.isStatic(method3.getModifiers())) {
                methodArr2 = methodArr2;
                field = field;
                i10 = i10;
                i14 = i14;
                str2 = str2;
                cls11 = cls11;
                cls17 = cls10;
                m0Var = m0Var;
                cls8 = cls8;
                cls4 = cls4;
                fieldArr = fieldArr;
            } else {
                returnType = method3.getReturnType();
                if (returnType.equals(Void.TYPE)) {
                }
                cls17 = cls10;
                if (method3.getDeclaringClass() == cls17) {
                    parameterTypes = method3.getParameterTypes();
                    if (parameterTypes.length != 0) {
                        methodArr2 = methodArr2;
                        field = field;
                        i10 = i10;
                        i14 = i14;
                        cls4 = cls4;
                        cls11 = cls11;
                        fieldArr = fieldArr;
                        cls8 = cls8;
                        cls17 = cls17;
                    } else if (parameterTypes.length > 2) {
                        cls8 = cls8;
                        bVarN = (t1.b) q.x(cls8, method3);
                        i14 = i14;
                        iOrdinal = 0;
                        iC = 0;
                        iA = 0;
                        if (bVarN != null) {
                            cls11 = cls11;
                            cls4 = cls4;
                            field = field;
                            i10 = i10;
                        } else if (parameterTypes.length == 2) {
                            i10 = i10;
                            cls18 = cls11;
                            if (parameterTypes[0] == cls18) {
                            }
                            field = null;
                            cls4 = cls4;
                            cls11 = cls18;
                        } else {
                            cls11 = cls11;
                            cls4 = cls4;
                            i10 = i10;
                            field = null;
                        }
                        if (parameterTypes.length != 1) {
                            methodArr2 = methodArr2;
                        } else {
                            if (bVarN == 0) {
                                bVarN = q.N(cls, method3);
                            }
                            if (bVarN != null) {
                                if (bVarN != null) {
                                    if (bVarN.deserialize()) {
                                        iOrdinal = bVarN.ordinal();
                                        iC = o0.c(bVarN.serialzeFeatures());
                                        iA = v1.c.a(bVarN.parseFeatures());
                                        if (bVarN.name().length() != 0) {
                                            a(arrayList, new d(bVarN.name(), method3, null, cls, type, iOrdinal, iC, iA, bVarN, null, null, map));
                                        } else if (bVarN == null) {
                                            cCharAt = name2.charAt(3);
                                            if (zT) {
                                                arrayList2 = new ArrayList();
                                                while (i15 < methodArr2.length) {
                                                    if (methodArr2[i15].getName().startsWith("get")) {
                                                        arrayList2.add(methodArr2[i15].getName());
                                                    }
                                                }
                                            } else {
                                                arrayList2 = field;
                                            }
                                            if (Character.isUpperCase(cCharAt)) {
                                                fieldArr = fieldArr;
                                                if (zT) {
                                                    strL2 = q.L("g" + name2.substring(1));
                                                } else if (q.f2500b) {
                                                    strL2 = q.r(name2.substring(3));
                                                } else {
                                                    strL2 = q.L(name2);
                                                }
                                                fieldF2 = field;
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, strL2, fieldArr);
                                                }
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                }
                                                if (fieldF2 != null) {
                                                    bVar2 = (t1.b) q.y(fieldF2);
                                                    if (bVar2 == null) {
                                                        obj2 = bVar2;
                                                    } else if (bVar2.deserialize()) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = bVar2.ordinal();
                                                        iC = o0.c(bVar2.serialzeFeatures());
                                                        iA2 = v1.c.a(bVar2.parseFeatures());
                                                        if (bVar2.name().length() != 0) {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            if (m0Var != null) {
                                                                bVar = bVar2;
                                                                strL2 = m0Var.a(strL2);
                                                            }
                                                            bVar = bVar2;
                                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                        }
                                                    }
                                                } else {
                                                    obj2 = field;
                                                }
                                                iA2 = iA;
                                                bVar = obj2;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            } else {
                                                fieldArr = fieldArr;
                                                if (zT) {
                                                    strL2 = q.L("g" + name2.substring(1));
                                                } else if (q.f2500b) {
                                                    strL2 = q.r(name2.substring(3));
                                                } else {
                                                    strL2 = q.L(name2);
                                                }
                                                fieldF2 = field;
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, strL2, fieldArr);
                                                }
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                }
                                                if (fieldF2 != null) {
                                                    bVar2 = (t1.b) q.y(fieldF2);
                                                    if (bVar2 == null) {
                                                        obj2 = bVar2;
                                                    } else if (bVar2.deserialize()) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = bVar2.ordinal();
                                                        iC = o0.c(bVar2.serialzeFeatures());
                                                        iA2 = v1.c.a(bVar2.parseFeatures());
                                                        if (bVar2.name().length() != 0) {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            if (m0Var != null) {
                                                                bVar = bVar2;
                                                                strL2 = m0Var.a(strL2);
                                                            }
                                                            bVar = bVar2;
                                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                        }
                                                    }
                                                } else {
                                                    obj2 = field;
                                                }
                                                iA2 = iA;
                                                bVar = obj2;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        } else {
                                            cCharAt = name2.charAt(3);
                                            if (zT) {
                                                arrayList2 = new ArrayList();
                                                while (i15 < methodArr2.length) {
                                                    if (methodArr2[i15].getName().startsWith("get")) {
                                                        arrayList2.add(methodArr2[i15].getName());
                                                    }
                                                }
                                            } else {
                                                arrayList2 = field;
                                            }
                                            if (Character.isUpperCase(cCharAt)) {
                                                fieldArr = fieldArr;
                                                if (zT) {
                                                    strL2 = q.L("g" + name2.substring(1));
                                                } else if (q.f2500b) {
                                                    strL2 = q.r(name2.substring(3));
                                                } else {
                                                    strL2 = q.L(name2);
                                                }
                                                fieldF2 = field;
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, strL2, fieldArr);
                                                }
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                }
                                                if (fieldF2 != null) {
                                                    bVar2 = (t1.b) q.y(fieldF2);
                                                    if (bVar2 == null) {
                                                        obj2 = bVar2;
                                                    } else if (bVar2.deserialize()) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = bVar2.ordinal();
                                                        iC = o0.c(bVar2.serialzeFeatures());
                                                        iA2 = v1.c.a(bVar2.parseFeatures());
                                                        if (bVar2.name().length() != 0) {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            if (m0Var != null) {
                                                                bVar = bVar2;
                                                                strL2 = m0Var.a(strL2);
                                                            }
                                                            bVar = bVar2;
                                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                        }
                                                    }
                                                } else {
                                                    obj2 = field;
                                                }
                                                iA2 = iA;
                                                bVar = obj2;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            } else {
                                                fieldArr = fieldArr;
                                                if (zT) {
                                                    strL2 = q.L("g" + name2.substring(1));
                                                } else if (q.f2500b) {
                                                    strL2 = q.r(name2.substring(3));
                                                } else {
                                                    strL2 = q.L(name2);
                                                }
                                                fieldF2 = field;
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, strL2, fieldArr);
                                                }
                                                if (fieldF2 == null) {
                                                    fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                                }
                                                if (fieldF2 != null) {
                                                    bVar2 = (t1.b) q.y(fieldF2);
                                                    if (bVar2 == null) {
                                                        obj2 = bVar2;
                                                    } else if (bVar2.deserialize()) {
                                                        methodArr2 = methodArr2;
                                                        str2 = str2;
                                                        m0Var = m0Var;
                                                        fieldArr = fieldArr;
                                                    } else {
                                                        iOrdinal = bVar2.ordinal();
                                                        iC = o0.c(bVar2.serialzeFeatures());
                                                        iA2 = v1.c.a(bVar2.parseFeatures());
                                                        if (bVar2.name().length() != 0) {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                        } else {
                                                            methodArr2 = methodArr2;
                                                            fieldArr = fieldArr;
                                                            if (m0Var != null) {
                                                                bVar = bVar2;
                                                                strL2 = m0Var.a(strL2);
                                                            }
                                                            bVar = bVar2;
                                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                        }
                                                    }
                                                } else {
                                                    obj2 = field;
                                                }
                                                iA2 = iA;
                                                bVar = obj2;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        }
                                    }
                                    methodArr2 = methodArr2;
                                } else if (bVarN == null) {
                                    cCharAt = name2.charAt(3);
                                    if (zT) {
                                        arrayList2 = new ArrayList();
                                        while (i15 < methodArr2.length) {
                                            if (methodArr2[i15].getName().startsWith("get")) {
                                                arrayList2.add(methodArr2[i15].getName());
                                            }
                                        }
                                    } else {
                                        arrayList2 = field;
                                    }
                                    if (Character.isUpperCase(cCharAt)) {
                                        fieldArr = fieldArr;
                                        if (zT) {
                                            strL2 = q.L("g" + name2.substring(1));
                                        } else if (q.f2500b) {
                                            strL2 = q.r(name2.substring(3));
                                        } else {
                                            strL2 = q.L(name2);
                                        }
                                        fieldF2 = field;
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, strL2, fieldArr);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                        }
                                        if (fieldF2 != null) {
                                            bVar2 = (t1.b) q.y(fieldF2);
                                            if (bVar2 == null) {
                                                obj2 = bVar2;
                                            } else if (bVar2.deserialize()) {
                                                methodArr2 = methodArr2;
                                                str2 = str2;
                                                m0Var = m0Var;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = bVar2.ordinal();
                                                iC = o0.c(bVar2.serialzeFeatures());
                                                iA2 = v1.c.a(bVar2.parseFeatures());
                                                if (bVar2.name().length() != 0) {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                } else {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        } else {
                                            obj2 = field;
                                        }
                                        iA2 = iA;
                                        bVar = obj2;
                                        if (m0Var != null) {
                                            bVar = bVar2;
                                            strL2 = m0Var.a(strL2);
                                        }
                                        bVar = bVar2;
                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                    } else {
                                        fieldArr = fieldArr;
                                        if (zT) {
                                            strL2 = q.L("g" + name2.substring(1));
                                        } else if (q.f2500b) {
                                            strL2 = q.r(name2.substring(3));
                                        } else {
                                            strL2 = q.L(name2);
                                        }
                                        fieldF2 = field;
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, strL2, fieldArr);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                        }
                                        if (fieldF2 != null) {
                                            bVar2 = (t1.b) q.y(fieldF2);
                                            if (bVar2 == null) {
                                                obj2 = bVar2;
                                            } else if (bVar2.deserialize()) {
                                                methodArr2 = methodArr2;
                                                str2 = str2;
                                                m0Var = m0Var;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = bVar2.ordinal();
                                                iC = o0.c(bVar2.serialzeFeatures());
                                                iA2 = v1.c.a(bVar2.parseFeatures());
                                                if (bVar2.name().length() != 0) {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                } else {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        } else {
                                            obj2 = field;
                                        }
                                        iA2 = iA;
                                        bVar = obj2;
                                        if (m0Var != null) {
                                            bVar = bVar2;
                                            strL2 = m0Var.a(strL2);
                                        }
                                        bVar = bVar2;
                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                    }
                                } else {
                                    cCharAt = name2.charAt(3);
                                    if (zT) {
                                        arrayList2 = new ArrayList();
                                        while (i15 < methodArr2.length) {
                                            if (methodArr2[i15].getName().startsWith("get")) {
                                                arrayList2.add(methodArr2[i15].getName());
                                            }
                                        }
                                    } else {
                                        arrayList2 = field;
                                    }
                                    if (Character.isUpperCase(cCharAt)) {
                                        fieldArr = fieldArr;
                                        if (zT) {
                                            strL2 = q.L("g" + name2.substring(1));
                                        } else if (q.f2500b) {
                                            strL2 = q.r(name2.substring(3));
                                        } else {
                                            strL2 = q.L(name2);
                                        }
                                        fieldF2 = field;
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, strL2, fieldArr);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                        }
                                        if (fieldF2 != null) {
                                            bVar2 = (t1.b) q.y(fieldF2);
                                            if (bVar2 == null) {
                                                obj2 = bVar2;
                                            } else if (bVar2.deserialize()) {
                                                methodArr2 = methodArr2;
                                                str2 = str2;
                                                m0Var = m0Var;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = bVar2.ordinal();
                                                iC = o0.c(bVar2.serialzeFeatures());
                                                iA2 = v1.c.a(bVar2.parseFeatures());
                                                if (bVar2.name().length() != 0) {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                } else {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        } else {
                                            obj2 = field;
                                        }
                                        iA2 = iA;
                                        bVar = obj2;
                                        if (m0Var != null) {
                                            bVar = bVar2;
                                            strL2 = m0Var.a(strL2);
                                        }
                                        bVar = bVar2;
                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                    } else {
                                        fieldArr = fieldArr;
                                        if (zT) {
                                            strL2 = q.L("g" + name2.substring(1));
                                        } else if (q.f2500b) {
                                            strL2 = q.r(name2.substring(3));
                                        } else {
                                            strL2 = q.L(name2);
                                        }
                                        fieldF2 = field;
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, strL2, fieldArr);
                                        }
                                        if (fieldF2 == null) {
                                            fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                        }
                                        if (fieldF2 != null) {
                                            bVar2 = (t1.b) q.y(fieldF2);
                                            if (bVar2 == null) {
                                                obj2 = bVar2;
                                            } else if (bVar2.deserialize()) {
                                                methodArr2 = methodArr2;
                                                str2 = str2;
                                                m0Var = m0Var;
                                                fieldArr = fieldArr;
                                            } else {
                                                iOrdinal = bVar2.ordinal();
                                                iC = o0.c(bVar2.serialzeFeatures());
                                                iA2 = v1.c.a(bVar2.parseFeatures());
                                                if (bVar2.name().length() != 0) {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                } else {
                                                    methodArr2 = methodArr2;
                                                    fieldArr = fieldArr;
                                                    if (m0Var != null) {
                                                        bVar = bVar2;
                                                        strL2 = m0Var.a(strL2);
                                                    }
                                                    bVar = bVar2;
                                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                }
                                            }
                                        } else {
                                            obj2 = field;
                                        }
                                        iA2 = iA;
                                        bVar = obj2;
                                        if (m0Var != null) {
                                            bVar = bVar2;
                                            strL2 = m0Var.a(strL2);
                                        }
                                        bVar = bVar2;
                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                    }
                                }
                            } else if (bVarN != null) {
                                if (bVarN.deserialize()) {
                                    iOrdinal = bVarN.ordinal();
                                    iC = o0.c(bVarN.serialzeFeatures());
                                    iA = v1.c.a(bVarN.parseFeatures());
                                    if (bVarN.name().length() != 0) {
                                        a(arrayList, new d(bVarN.name(), method3, null, cls, type, iOrdinal, iC, iA, bVarN, null, null, map));
                                    } else if (bVarN == null) {
                                        cCharAt = name2.charAt(3);
                                        if (zT) {
                                            arrayList2 = new ArrayList();
                                            while (i15 < methodArr2.length) {
                                                if (methodArr2[i15].getName().startsWith("get")) {
                                                    arrayList2.add(methodArr2[i15].getName());
                                                }
                                            }
                                        } else {
                                            arrayList2 = field;
                                        }
                                        if (Character.isUpperCase(cCharAt)) {
                                            fieldArr = fieldArr;
                                            if (zT) {
                                                strL2 = q.L("g" + name2.substring(1));
                                            } else if (q.f2500b) {
                                                strL2 = q.r(name2.substring(3));
                                            } else {
                                                strL2 = q.L(name2);
                                            }
                                            fieldF2 = field;
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, strL2, fieldArr);
                                            }
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                            }
                                            if (fieldF2 != null) {
                                                bVar2 = (t1.b) q.y(fieldF2);
                                                if (bVar2 == null) {
                                                    obj2 = bVar2;
                                                } else if (bVar2.deserialize()) {
                                                    methodArr2 = methodArr2;
                                                    str2 = str2;
                                                    m0Var = m0Var;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = bVar2.ordinal();
                                                    iC = o0.c(bVar2.serialzeFeatures());
                                                    iA2 = v1.c.a(bVar2.parseFeatures());
                                                    if (bVar2.name().length() != 0) {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                    } else {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        if (m0Var != null) {
                                                            bVar = bVar2;
                                                            strL2 = m0Var.a(strL2);
                                                        }
                                                        bVar = bVar2;
                                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                    }
                                                }
                                            } else {
                                                obj2 = field;
                                            }
                                            iA2 = iA;
                                            bVar = obj2;
                                            if (m0Var != null) {
                                                bVar = bVar2;
                                                strL2 = m0Var.a(strL2);
                                            }
                                            bVar = bVar2;
                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                        } else {
                                            fieldArr = fieldArr;
                                            if (zT) {
                                                strL2 = q.L("g" + name2.substring(1));
                                            } else if (q.f2500b) {
                                                strL2 = q.r(name2.substring(3));
                                            } else {
                                                strL2 = q.L(name2);
                                            }
                                            fieldF2 = field;
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, strL2, fieldArr);
                                            }
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                            }
                                            if (fieldF2 != null) {
                                                bVar2 = (t1.b) q.y(fieldF2);
                                                if (bVar2 == null) {
                                                    obj2 = bVar2;
                                                } else if (bVar2.deserialize()) {
                                                    methodArr2 = methodArr2;
                                                    str2 = str2;
                                                    m0Var = m0Var;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = bVar2.ordinal();
                                                    iC = o0.c(bVar2.serialzeFeatures());
                                                    iA2 = v1.c.a(bVar2.parseFeatures());
                                                    if (bVar2.name().length() != 0) {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                    } else {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        if (m0Var != null) {
                                                            bVar = bVar2;
                                                            strL2 = m0Var.a(strL2);
                                                        }
                                                        bVar = bVar2;
                                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                    }
                                                }
                                            } else {
                                                obj2 = field;
                                            }
                                            iA2 = iA;
                                            bVar = obj2;
                                            if (m0Var != null) {
                                                bVar = bVar2;
                                                strL2 = m0Var.a(strL2);
                                            }
                                            bVar = bVar2;
                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                        }
                                    } else {
                                        cCharAt = name2.charAt(3);
                                        if (zT) {
                                            arrayList2 = new ArrayList();
                                            while (i15 < methodArr2.length) {
                                                if (methodArr2[i15].getName().startsWith("get")) {
                                                    arrayList2.add(methodArr2[i15].getName());
                                                }
                                            }
                                        } else {
                                            arrayList2 = field;
                                        }
                                        if (Character.isUpperCase(cCharAt)) {
                                            fieldArr = fieldArr;
                                            if (zT) {
                                                strL2 = q.L("g" + name2.substring(1));
                                            } else if (q.f2500b) {
                                                strL2 = q.r(name2.substring(3));
                                            } else {
                                                strL2 = q.L(name2);
                                            }
                                            fieldF2 = field;
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, strL2, fieldArr);
                                            }
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                            }
                                            if (fieldF2 != null) {
                                                bVar2 = (t1.b) q.y(fieldF2);
                                                if (bVar2 == null) {
                                                    obj2 = bVar2;
                                                } else if (bVar2.deserialize()) {
                                                    methodArr2 = methodArr2;
                                                    str2 = str2;
                                                    m0Var = m0Var;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = bVar2.ordinal();
                                                    iC = o0.c(bVar2.serialzeFeatures());
                                                    iA2 = v1.c.a(bVar2.parseFeatures());
                                                    if (bVar2.name().length() != 0) {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                    } else {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        if (m0Var != null) {
                                                            bVar = bVar2;
                                                            strL2 = m0Var.a(strL2);
                                                        }
                                                        bVar = bVar2;
                                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                    }
                                                }
                                            } else {
                                                obj2 = field;
                                            }
                                            iA2 = iA;
                                            bVar = obj2;
                                            if (m0Var != null) {
                                                bVar = bVar2;
                                                strL2 = m0Var.a(strL2);
                                            }
                                            bVar = bVar2;
                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                        } else {
                                            fieldArr = fieldArr;
                                            if (zT) {
                                                strL2 = q.L("g" + name2.substring(1));
                                            } else if (q.f2500b) {
                                                strL2 = q.r(name2.substring(3));
                                            } else {
                                                strL2 = q.L(name2);
                                            }
                                            fieldF2 = field;
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, strL2, fieldArr);
                                            }
                                            if (fieldF2 == null) {
                                                fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                            }
                                            if (fieldF2 != null) {
                                                bVar2 = (t1.b) q.y(fieldF2);
                                                if (bVar2 == null) {
                                                    obj2 = bVar2;
                                                } else if (bVar2.deserialize()) {
                                                    methodArr2 = methodArr2;
                                                    str2 = str2;
                                                    m0Var = m0Var;
                                                    fieldArr = fieldArr;
                                                } else {
                                                    iOrdinal = bVar2.ordinal();
                                                    iC = o0.c(bVar2.serialzeFeatures());
                                                    iA2 = v1.c.a(bVar2.parseFeatures());
                                                    if (bVar2.name().length() != 0) {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                                    } else {
                                                        methodArr2 = methodArr2;
                                                        fieldArr = fieldArr;
                                                        if (m0Var != null) {
                                                            bVar = bVar2;
                                                            strL2 = m0Var.a(strL2);
                                                        }
                                                        bVar = bVar2;
                                                        a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                                    }
                                                }
                                            } else {
                                                obj2 = field;
                                            }
                                            iA2 = iA;
                                            bVar = obj2;
                                            if (m0Var != null) {
                                                bVar = bVar2;
                                                strL2 = m0Var.a(strL2);
                                            }
                                            bVar = bVar2;
                                            a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                        }
                                    }
                                }
                                methodArr2 = methodArr2;
                            } else if (bVarN == null) {
                                cCharAt = name2.charAt(3);
                                if (zT) {
                                    arrayList2 = new ArrayList();
                                    while (i15 < methodArr2.length) {
                                        if (methodArr2[i15].getName().startsWith("get")) {
                                            arrayList2.add(methodArr2[i15].getName());
                                        }
                                    }
                                } else {
                                    arrayList2 = field;
                                }
                                if (Character.isUpperCase(cCharAt)) {
                                    fieldArr = fieldArr;
                                    if (zT) {
                                        strL2 = q.L("g" + name2.substring(1));
                                    } else if (q.f2500b) {
                                        strL2 = q.r(name2.substring(3));
                                    } else {
                                        strL2 = q.L(name2);
                                    }
                                    fieldF2 = field;
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                    }
                                    if (fieldF2 != null) {
                                        bVar2 = (t1.b) q.y(fieldF2);
                                        if (bVar2 == null) {
                                            obj2 = bVar2;
                                        } else if (bVar2.deserialize()) {
                                            methodArr2 = methodArr2;
                                            str2 = str2;
                                            m0Var = m0Var;
                                            fieldArr = fieldArr;
                                        } else {
                                            iOrdinal = bVar2.ordinal();
                                            iC = o0.c(bVar2.serialzeFeatures());
                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                            if (bVar2.name().length() != 0) {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                            } else {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        }
                                    } else {
                                        obj2 = field;
                                    }
                                    iA2 = iA;
                                    bVar = obj2;
                                    if (m0Var != null) {
                                        bVar = bVar2;
                                        strL2 = m0Var.a(strL2);
                                    }
                                    bVar = bVar2;
                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                } else {
                                    fieldArr = fieldArr;
                                    if (zT) {
                                        strL2 = q.L("g" + name2.substring(1));
                                    } else if (q.f2500b) {
                                        strL2 = q.r(name2.substring(3));
                                    } else {
                                        strL2 = q.L(name2);
                                    }
                                    fieldF2 = field;
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                    }
                                    if (fieldF2 != null) {
                                        bVar2 = (t1.b) q.y(fieldF2);
                                        if (bVar2 == null) {
                                            obj2 = bVar2;
                                        } else if (bVar2.deserialize()) {
                                            methodArr2 = methodArr2;
                                            str2 = str2;
                                            m0Var = m0Var;
                                            fieldArr = fieldArr;
                                        } else {
                                            iOrdinal = bVar2.ordinal();
                                            iC = o0.c(bVar2.serialzeFeatures());
                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                            if (bVar2.name().length() != 0) {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                            } else {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        }
                                    } else {
                                        obj2 = field;
                                    }
                                    iA2 = iA;
                                    bVar = obj2;
                                    if (m0Var != null) {
                                        bVar = bVar2;
                                        strL2 = m0Var.a(strL2);
                                    }
                                    bVar = bVar2;
                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                }
                            } else {
                                cCharAt = name2.charAt(3);
                                if (zT) {
                                    arrayList2 = new ArrayList();
                                    while (i15 < methodArr2.length) {
                                        if (methodArr2[i15].getName().startsWith("get")) {
                                            arrayList2.add(methodArr2[i15].getName());
                                        }
                                    }
                                } else {
                                    arrayList2 = field;
                                }
                                if (Character.isUpperCase(cCharAt)) {
                                    fieldArr = fieldArr;
                                    if (zT) {
                                        strL2 = q.L("g" + name2.substring(1));
                                    } else if (q.f2500b) {
                                        strL2 = q.r(name2.substring(3));
                                    } else {
                                        strL2 = q.L(name2);
                                    }
                                    fieldF2 = field;
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                    }
                                    if (fieldF2 != null) {
                                        bVar2 = (t1.b) q.y(fieldF2);
                                        if (bVar2 == null) {
                                            obj2 = bVar2;
                                        } else if (bVar2.deserialize()) {
                                            methodArr2 = methodArr2;
                                            str2 = str2;
                                            m0Var = m0Var;
                                            fieldArr = fieldArr;
                                        } else {
                                            iOrdinal = bVar2.ordinal();
                                            iC = o0.c(bVar2.serialzeFeatures());
                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                            if (bVar2.name().length() != 0) {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                            } else {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        }
                                    } else {
                                        obj2 = field;
                                    }
                                    iA2 = iA;
                                    bVar = obj2;
                                    if (m0Var != null) {
                                        bVar = bVar2;
                                        strL2 = m0Var.a(strL2);
                                    }
                                    bVar = bVar2;
                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                } else {
                                    fieldArr = fieldArr;
                                    if (zT) {
                                        strL2 = q.L("g" + name2.substring(1));
                                    } else if (q.f2500b) {
                                        strL2 = q.r(name2.substring(3));
                                    } else {
                                        strL2 = q.L(name2);
                                    }
                                    fieldF2 = field;
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, strL2, fieldArr);
                                    }
                                    if (fieldF2 == null) {
                                        fieldF2 = q.F(cls, "is" + Character.toUpperCase(strL2.charAt(0)) + strL2.substring(1), fieldArr);
                                    }
                                    if (fieldF2 != null) {
                                        bVar2 = (t1.b) q.y(fieldF2);
                                        if (bVar2 == null) {
                                            obj2 = bVar2;
                                        } else if (bVar2.deserialize()) {
                                            methodArr2 = methodArr2;
                                            str2 = str2;
                                            m0Var = m0Var;
                                            fieldArr = fieldArr;
                                        } else {
                                            iOrdinal = bVar2.ordinal();
                                            iC = o0.c(bVar2.serialzeFeatures());
                                            iA2 = v1.c.a(bVar2.parseFeatures());
                                            if (bVar2.name().length() != 0) {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                a(arrayList, new d(bVar2.name(), method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar2, null, map));
                                            } else {
                                                methodArr2 = methodArr2;
                                                fieldArr = fieldArr;
                                                if (m0Var != null) {
                                                    bVar = bVar2;
                                                    strL2 = m0Var.a(strL2);
                                                }
                                                bVar = bVar2;
                                                a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                            }
                                        }
                                    } else {
                                        obj2 = field;
                                    }
                                    iA2 = iA;
                                    bVar = obj2;
                                    if (m0Var != null) {
                                        bVar = bVar2;
                                        strL2 = m0Var.a(strL2);
                                    }
                                    bVar = bVar2;
                                    a(arrayList, new d(strL2, method3, fieldF2, cls, type, iOrdinal, iC, iA2, bVarN, bVar, null, map));
                                }
                            }
                        }
                    }
                }
                cls17 = cls17;
            }
            i10++;
            fieldArr = fieldArr;
            m0Var = m0Var;
            methodArr2 = methodArr2;
            cls4 = cls4;
            length = i14;
            field = field;
            str2 = str2;
            cls8 = cls8;
            cls10 = cls17;
            cls11 = cls11;
        }
        Field field8 = field;
        cls12 = cls4;
        m0Var2 = m0Var;
        fieldArr2 = fieldArr;
        cls13 = cls8;
        cls14 = cls;
        d(cls14, type, m0Var2, arrayList, cls14.getFields());
        methods = cls14.getMethods();
        length2 = methods.length;
        i11 = 0;
        while (i11 < length2) {
            int i33 = length2;
            Method method8 = methods[i11];
            name = method8.getName();
            cls16 = name.length() < 4 ? cls14 : cls12 != null ? cls14 : cls14;
            i11++;
            cls14 = cls16;
            str3 = str3;
            methods = methods;
            length2 = i33;
            cls9 = cls9;
            cls13 = cls13;
        }
        cls15 = cls14;
        if (arrayList.size() == 0) {
            while (superclass != null) {
                d(cls15, type, m0Var2, arrayList, fieldArr2);
            }
        }
        return new i(cls15, cls12, constructorG, constructor, method, method2, dVar, arrayList);
    }

    public static HashMap c(Class cls) {
        Class superclass = cls.getSuperclass();
        HashMap map = null;
        if (superclass == null) {
            return null;
        }
        while (true) {
            Class cls2 = superclass;
            Class cls3 = cls;
            cls = cls2;
            if (cls == null || cls == Object.class) {
                break;
            }
            if (cls3.getGenericSuperclass() instanceof ParameterizedType) {
                Type[] actualTypeArguments = ((ParameterizedType) cls3.getGenericSuperclass()).getActualTypeArguments();
                TypeVariable[] typeParameters = cls.getTypeParameters();
                for (int i7 = 0; i7 < actualTypeArguments.length; i7++) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    if (map.containsKey(actualTypeArguments[i7])) {
                        map.put(typeParameters[i7], (Type) map.get(actualTypeArguments[i7]));
                    } else {
                        map.put(typeParameters[i7], actualTypeArguments[i7]);
                    }
                }
            }
            superclass = cls.getSuperclass();
        }
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    /* JADX WARN: Code duplicated, block: B:21:0x0059  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0082  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:42:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x001b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:20:0x0057->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    public static void d(Class cls, Type type, m0 m0Var, ArrayList arrayList, Field[] fieldArr) {
        int size;
        int i7;
        String name;
        t1.b bVar;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        Object obj;
        HashMap mapC = c(cls);
        int length = fieldArr.length;
        int i15 = 0;
        while (i15 < length) {
            Field field = fieldArr[i15];
            int modifiers = field.getModifiers();
            if ((modifiers & 8) != 0) {
                i13 = length;
                i14 = i15;
                break;
                break;
            }
            if ((modifiers & 16) == 0) {
                size = arrayList.size();
                i7 = 0;
                while (true) {
                    if (i7 < size) {
                        name = field.getName();
                        bVar = (t1.b) q.y(field);
                        if (bVar != null) {
                            i10 = 0;
                            i11 = 0;
                            i12 = 0;
                        } else if (!bVar.deserialize()) {
                            int iOrdinal = bVar.ordinal();
                            int iC = o0.c(bVar.serialzeFeatures());
                            int iA = v1.c.a(bVar.parseFeatures());
                            if (bVar.name().length() != 0) {
                                name = bVar.name();
                            }
                            i11 = iC;
                            i12 = iA;
                            i10 = iOrdinal;
                        }
                        if (m0Var != null) {
                            name = m0Var.a(name);
                        }
                        i13 = length;
                        i14 = i15;
                        a(arrayList, new d(name, null, field, cls, type, i10, i11, i12, null, bVar, null, mapC));
                        break;
                        break;
                    }
                    obj = arrayList.get(i7);
                    i7++;
                    if (((d) obj).f2441a.equals(field.getName())) {
                    }
                    i13 = length;
                    i14 = i15;
                    break;
                    break;
                }
            } else {
                Class<?> type2 = field.getType();
                if (!Map.class.isAssignableFrom(type2) && !Collection.class.isAssignableFrom(type2) && !AtomicLong.class.equals(type2) && !AtomicInteger.class.equals(type2) && !AtomicBoolean.class.equals(type2)) {
                    i13 = length;
                    i14 = i15;
                    break;
                    break;
                }
                size = arrayList.size();
                i7 = 0;
                while (true) {
                    if (i7 < size) {
                        name = field.getName();
                        bVar = (t1.b) q.y(field);
                        if (bVar != null) {
                            i10 = 0;
                            i11 = 0;
                            i12 = 0;
                        } else if (!bVar.deserialize()) {
                            int iOrdinal2 = bVar.ordinal();
                            int iC2 = o0.c(bVar.serialzeFeatures());
                            int iA2 = v1.c.a(bVar.parseFeatures());
                            if (bVar.name().length() != 0) {
                                name = bVar.name();
                            }
                            i11 = iC2;
                            i12 = iA2;
                            i10 = iOrdinal2;
                        }
                        if (m0Var != null) {
                            name = m0Var.a(name);
                        }
                        i13 = length;
                        i14 = i15;
                        a(arrayList, new d(name, null, field, cls, type, i10, i11, i12, null, bVar, null, mapC));
                        break;
                    }
                    obj = arrayList.get(i7);
                    i7++;
                    if (((d) obj).f2441a.equals(field.getName())) {
                    }
                    i13 = length;
                    i14 = i15;
                    break;
                }
            }
            i15 = i14 + 1;
            length = i13;
        }
    }

    public static Class e(Class cls, t1.d dVar) {
        Class clsBuilder;
        if (cls.getName().equals("org.springframework.security.web.savedrequest.DefaultSavedRequest")) {
            return q.Y("org.springframework.security.web.savedrequest.DefaultSavedRequest$Builder");
        }
        if (dVar == null || (clsBuilder = dVar.builder()) == Void.class) {
            return null;
        }
        return clsBuilder;
    }

    public static Constructor f(Constructor[] constructorArr) {
        Constructor constructor = null;
        for (Constructor constructor2 : constructorArr) {
            if (((t1.a) constructor2.getAnnotation(t1.a.class)) != null) {
                if (constructor != null) {
                    throw new s1.d("multi-JSONCreator");
                }
                constructor = constructor2;
            }
        }
        if (constructor != null) {
            return constructor;
        }
        for (Constructor constructor3 : constructorArr) {
            Annotation[][] annotationArrJ = q.J(constructor3);
            if (annotationArrJ.length != 0) {
                int length = annotationArrJ.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        if (constructor != null) {
                            throw new s1.d("multi-JSONCreator");
                        }
                        constructor = constructor3;
                        break;
                    }
                    Annotation[] annotationArr = annotationArrJ[i7];
                    int length2 = annotationArr.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            break;
                        }
                        if (annotationArr[i10] instanceof t1.b) {
                            break;
                        }
                        i10++;
                    }
                    i7++;
                }
            }
        }
        return constructor;
    }

    public static Constructor g(Class cls, Constructor[] constructorArr) {
        Constructor constructor = null;
        if (Modifier.isAbstract(cls.getModifiers())) {
            return null;
        }
        for (Constructor constructor2 : constructorArr) {
            if (constructor2.getParameterTypes().length == 0) {
                constructor = constructor2;
                break;
            }
        }
        if (constructor == null && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            for (Constructor constructor3 : constructorArr) {
                Class<?>[] parameterTypes = constructor3.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0].equals(cls.getDeclaringClass())) {
                    return constructor3;
                }
            }
        }
        return constructor;
    }
}
