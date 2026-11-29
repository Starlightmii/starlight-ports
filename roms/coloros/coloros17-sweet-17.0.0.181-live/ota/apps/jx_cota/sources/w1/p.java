package w1;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.SortedMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
public final class p extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f9936a = new p();

    public static Map f(Type type, int i7) {
        if (type == Properties.class) {
            return new Properties();
        }
        if (type == Hashtable.class) {
            return new Hashtable();
        }
        if (type == IdentityHashMap.class) {
            return new IdentityHashMap();
        }
        if (type == SortedMap.class || type == TreeMap.class) {
            return new TreeMap();
        }
        if (type == ConcurrentMap.class || type == ConcurrentHashMap.class) {
            return new ConcurrentHashMap();
        }
        if (type == Map.class) {
            return (v1.c.OrderedField.f9748a & i7) != 0 ? new LinkedHashMap() : new HashMap();
        }
        if (type == HashMap.class) {
            return new HashMap();
        }
        if (type == LinkedHashMap.class) {
            return new LinkedHashMap();
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Type rawType = parameterizedType.getRawType();
            return EnumMap.class.equals(rawType) ? new EnumMap((Class) parameterizedType.getActualTypeArguments()[0]) : f(rawType, i7);
        }
        Class cls = (Class) type;
        if (cls.isInterface()) {
            throw new s1.d("unsupport type " + type);
        }
        if ("java.util.Collections$UnmodifiableMap".equals(cls.getName())) {
            return new HashMap();
        }
        try {
            return (Map) cls.newInstance();
        } catch (Exception e10) {
            throw new s1.d("unsupport type " + type, e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:164:0x0307 A[Catch: all -> 0x027f, TRY_LEAVE, TryCatch #2 {all -> 0x027f, blocks: (B:127:0x0272, B:129:0x0278, B:135:0x0284, B:138:0x028a, B:140:0x0296, B:142:0x02a4, B:144:0x02b0, B:146:0x02bb, B:148:0x02c5, B:150:0x02cc, B:152:0x02d8, B:162:0x0300, B:164:0x0307, B:167:0x030e, B:168:0x0315, B:154:0x02df, B:157:0x02e8, B:160:0x02ee, B:161:0x02f1, B:169:0x0316, B:170:0x0332, B:173:0x033a, B:175:0x0340, B:177:0x0344, B:179:0x0350, B:181:0x035a, B:183:0x0366, B:186:0x036d, B:188:0x0377, B:190:0x037b, B:192:0x037f, B:194:0x03a1, B:196:0x03a7, B:198:0x03bc, B:200:0x03c7, B:201:0x03df, B:193:0x039c), top: B:210:0x0272 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x030e A[Catch: all -> 0x027f, TRY_ENTER, TryCatch #2 {all -> 0x027f, blocks: (B:127:0x0272, B:129:0x0278, B:135:0x0284, B:138:0x028a, B:140:0x0296, B:142:0x02a4, B:144:0x02b0, B:146:0x02bb, B:148:0x02c5, B:150:0x02cc, B:152:0x02d8, B:162:0x0300, B:164:0x0307, B:167:0x030e, B:168:0x0315, B:154:0x02df, B:157:0x02e8, B:160:0x02ee, B:161:0x02f1, B:169:0x0316, B:170:0x0332, B:173:0x033a, B:175:0x0340, B:177:0x0344, B:179:0x0350, B:181:0x035a, B:183:0x0366, B:186:0x036d, B:188:0x0377, B:190:0x037b, B:192:0x037f, B:194:0x03a1, B:196:0x03a7, B:198:0x03bc, B:200:0x03c7, B:201:0x03df, B:193:0x039c), top: B:210:0x0272 }] */
    public static Object g(v1.b bVar, Type type, Object obj, Map map, int i7) {
        Object objB;
        int i10;
        Object obj2;
        String strP0;
        Object objM;
        boolean z10 = true;
        if (!(type instanceof ParameterizedType)) {
            return bVar.N(obj, map);
        }
        ParameterizedType parameterizedType = (ParameterizedType) type;
        Type type2 = parameterizedType.getActualTypeArguments()[0];
        Type type3 = map.getClass().getName().equals("org.springframework.util.LinkedMultiValueMap") ? List.class : parameterizedType.getActualTypeArguments()[1];
        if (String.class == type2) {
            v1.g gVar = bVar.f9718e;
            int i11 = gVar.f9751a;
            if (i11 != 12) {
                if (i11 == 4) {
                    String strS0 = gVar.s0();
                    if (strS0.length() == 0 || strS0.equals("null")) {
                        return null;
                    }
                }
                String strConcat = "syntax error, expect {, actual ".concat(v1.h.h(gVar.f9751a));
                if (obj instanceof String) {
                    strConcat = a0.c.n(strConcat, ", fieldName ") + obj;
                }
                StringBuilder sbA = n.f.a(a0.c.n(strConcat, ", "));
                sbA.append(gVar.F());
                String string = sbA.toString();
                if (i11 != 4) {
                    s1.b bVar2 = new s1.b();
                    bVar.J(obj, bVar2);
                    List list = bVar2.f8777i;
                    if (list.size() == 1) {
                        Object obj3 = list.get(0);
                        if (obj3 instanceof s1.e) {
                            return (s1.e) obj3;
                        }
                    }
                }
                throw new s1.d(string);
            }
            v1.i iVar = bVar.f9719f;
            int i12 = 0;
            while (true) {
                try {
                    gVar.r0();
                    char c5 = gVar.d;
                    if (gVar.J(v1.c.AllowArbitraryCommas.f9748a)) {
                        while (c5 == ',') {
                            gVar.O();
                            gVar.r0();
                            c5 = gVar.d;
                        }
                    }
                    boolean z11 = z10;
                    v1.m mVar = bVar.f9715a;
                    if (c5 != '\"') {
                        if (c5 == '}') {
                            gVar.O();
                            gVar.f9756g = 0;
                            gVar.Q(16);
                        } else if (c5 == '\'') {
                            if (!gVar.J(v1.c.AllowSingleQuotes.f9748a)) {
                                throw new s1.d("syntax error");
                            }
                            strP0 = gVar.o0(mVar, '\'');
                            gVar.r0();
                            if (gVar.d != ':') {
                                throw new s1.d("expect ':' at " + gVar.f9752b);
                            }
                        } else {
                            if (!gVar.J(v1.c.AllowUnQuotedFieldNames.f9748a)) {
                                throw new s1.d("syntax error");
                            }
                            strP0 = gVar.p0(mVar);
                            gVar.r0();
                            char c10 = gVar.d;
                            if (c10 != ':') {
                                throw new s1.d("expect ':' at " + gVar.f9752b + ", actual " + c10);
                            }
                        }
                        bVar.U(iVar);
                        return map;
                    }
                    strP0 = gVar.o0(mVar, '\"');
                    gVar.r0();
                    if (gVar.d != ':') {
                        throw new s1.d("expect ':' at " + gVar.f9752b);
                    }
                    gVar.O();
                    gVar.r0();
                    gVar.f9756g = 0;
                    if (strP0 == s1.a.f8770c) {
                        v1.c cVar = v1.c.DisableSpecialKeyDetect;
                        if (!gVar.J(cVar.f9748a) && (i7 & cVar.f9748a) == 0) {
                            String strO0 = gVar.o0(mVar, '\"');
                            v1.l lVar = bVar.f9716b;
                            Class<HashMap> cls = HashMap.class;
                            if (!strO0.equals("java.util.HashMap")) {
                                if (strO0.equals("java.util.LinkedHashMap")) {
                                    cls = LinkedHashMap.class;
                                } else if (!lVar.j) {
                                    try {
                                        int i13 = gVar.f9753c;
                                        v1.l.a(strO0);
                                        cls = null;
                                    } catch (s1.d unused) {
                                    }
                                }
                            }
                            if (!Map.class.isAssignableFrom(cls)) {
                                r rVarC = lVar.c(cls);
                                gVar.Q(16);
                                bVar.j = 2;
                                if (iVar != null && !(obj instanceof Integer)) {
                                    bVar.Q();
                                }
                                Map map2 = (Map) rVarC.b(bVar, cls, obj);
                                bVar.U(iVar);
                                return map2;
                            }
                            gVar.Q(16);
                            if (gVar.f9751a == 13) {
                                gVar.Q(16);
                                bVar.U(iVar);
                                return map;
                            }
                            i12++;
                            z10 = z11;
                        }
                    }
                    gVar.P();
                    if (i12 != 0) {
                        bVar.U(iVar);
                    }
                    if (gVar.f9751a == 8) {
                        gVar.P();
                        objM = null;
                    } else {
                        objM = bVar.M(strP0, type3);
                    }
                    map.put(strP0, objM);
                    bVar.o(strP0, map);
                    bVar.T(iVar, objM, strP0);
                    bVar.U(iVar);
                    int i14 = gVar.f9751a;
                    if (i14 != 20 && i14 != 15) {
                        if (i14 == 13) {
                            gVar.P();
                        } else {
                            i12++;
                            z10 = z11;
                        }
                    }
                    bVar.U(iVar);
                    return map;
                } catch (Throwable th) {
                    bVar.U(iVar);
                    throw th;
                }
            }
        }
        int i15 = 1;
        v1.g gVar2 = bVar.f9718e;
        int i16 = gVar2.f9751a;
        if (i16 != 12 && i16 != 16) {
            throw new s1.d("syntax error, expect {, actual ".concat(v1.h.h(gVar2.f9751a)));
        }
        v1.l lVar2 = bVar.f9716b;
        r rVarC2 = lVar2.c(type2);
        r rVarC3 = lVar2.c(type3);
        gVar2.Q(rVarC2.d());
        v1.i iVar2 = bVar.f9719f;
        while (true) {
            try {
                int i17 = gVar2.f9751a;
                if (i17 == 13) {
                    gVar2.Q(16);
                    bVar.U(iVar2);
                    return map;
                }
                if (i17 == 4 && gVar2.f9756g == 4 && gVar2.j(gVar2.f9757h + 1) == '$' && gVar2.j(gVar2.f9757h + 2) == 'r' && gVar2.j(gVar2.f9757h + 3) == 'e' && gVar2.j(gVar2.f9757h + 4) == 'f' && !gVar2.J(v1.c.DisableSpecialKeyDetect.f9748a)) {
                    gVar2.R();
                    if (gVar2.f9751a != 4) {
                        throw new s1.d("illegal ref, " + v1.h.h(gVar2.f9751a));
                    }
                    String strS1 = gVar2.s0();
                    if (!"..".equals(strS1)) {
                        if ("$".equals(strS1)) {
                            v1.i iVar3 = iVar2;
                            while (true) {
                                v1.i iVar4 = iVar3.f9766b;
                                if (iVar4 == null) {
                                    break;
                                }
                                iVar3 = iVar4;
                            }
                            obj2 = iVar3.f9765a;
                        } else {
                            bVar.j(new v1.a(iVar2, strS1));
                            bVar.j = i15;
                            i10 = 13;
                            obj2 = null;
                        }
                        gVar2.Q(i10);
                        if (gVar2.f9751a == i10) {
                            throw new s1.d("illegal ref");
                        }
                        gVar2.Q(16);
                        bVar.U(iVar2);
                        return obj2;
                    }
                    obj2 = iVar2.f9766b.f9765a;
                    i10 = 13;
                    gVar2.Q(i10);
                    if (gVar2.f9751a == i10) {
                        throw new s1.d("illegal ref");
                    }
                    gVar2.Q(16);
                    bVar.U(iVar2);
                    return obj2;
                }
                if (map.size() == 0 && gVar2.f9751a == 4 && s1.a.f8770c.equals(gVar2.s0()) && !gVar2.J(v1.c.DisableSpecialKeyDetect.f9748a)) {
                    gVar2.R();
                    gVar2.Q(16);
                    if (gVar2.f9751a == 13) {
                        gVar2.P();
                        bVar.U(iVar2);
                        return map;
                    }
                    gVar2.Q(rVarC2.d());
                }
                if (gVar2.f9751a == 4 && (rVarC2 instanceof m)) {
                    String strS2 = gVar2.s0();
                    gVar2.P();
                    v1.b bVar3 = new v1.b(strS2, lVar2, bVar.f9718e.f9753c);
                    bVar3.f9717c = bVar.f9717c;
                    bVar3.d = null;
                    objB = rVarC2.b(bVar3, type2, null);
                } else {
                    objB = rVarC2.b(bVar, type2, null);
                }
                if (gVar2.f9751a != 17) {
                    throw new s1.d("syntax error, expect :, actual " + gVar2.f9751a);
                }
                gVar2.Q(rVarC3.d());
                Object objB2 = rVarC3.b(bVar, type3, objB);
                bVar.o(objB, map);
                map.put(objB, objB2);
                if (gVar2.f9751a == 16) {
                    gVar2.Q(rVarC2.d());
                }
                i15 = 1;
            } catch (Throwable th2) {
                bVar.U(iVar2);
                throw th2;
            }
        }
    }

    @Override // w1.r
    public final int d() {
        return 12;
    }

    @Override // w1.e
    public final Object e(v1.b bVar, Type type, Object obj, String str, int i7) {
        if (type == s1.e.class) {
            bVar.getClass();
            return bVar.O();
        }
        v1.g gVar = bVar.f9718e;
        if (gVar.f9751a == 8) {
            gVar.Q(16);
            return null;
        }
        boolean z10 = (type instanceof Class) && "java.util.Collections$UnmodifiableMap".equals(((Class) type).getName());
        int i10 = v1.c.OrderedField.f9748a;
        int i11 = gVar.f9753c;
        Map mapF = (i10 & i11) != 0 ? f(type, i11) : f(type, s1.a.f8773g);
        v1.i iVar = bVar.f9719f;
        try {
            bVar.T(iVar, mapF, obj);
            Object objG = g(bVar, type, obj, mapF, i7);
            if (z10) {
                objG = Collections.unmodifiableMap((Map) objG);
            }
            return objG;
        } finally {
            bVar.U(iVar);
        }
    }
}
