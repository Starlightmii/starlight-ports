package w1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.MathContext;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import s1.k0;

/* JADX INFO: loaded from: classes.dex */
public class m implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l[] f9908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l[] f9909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f9910c;
    public final b2.i d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ConcurrentHashMap f9911e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap f9912f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f9913g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient long[] f9914h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient short[] f9915i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public m(v1.l lVar, Class cls, Type type) {
        this(lVar, b2.i.b(type, cls));
        lVar.getClass();
    }

    public static m h(v1.l lVar, b2.i iVar, String str) {
        iVar.getClass();
        return null;
    }

    public static boolean i(int i7, int[] iArr) {
        int i10;
        if (iArr != null && (i10 = i7 / 32) < iArr.length) {
            if (((1 << (i7 % 32)) & iArr[i10]) != 0) {
                return true;
            }
        }
        return false;
    }

    public static Enum k(v1.g gVar, char[] cArr, r rVar) {
        h hVar = rVar instanceof h ? (h) rVar : null;
        if (hVar == null) {
            gVar.f9761m = -1;
            return null;
        }
        gVar.f9761m = 0;
        long j = 0;
        if (gVar.b(cArr)) {
            int length = cArr.length;
            int i7 = length + 1;
            if (gVar.j(gVar.f9754e + length) != '\"') {
                gVar.f9761m = -1;
            } else {
                long j3 = -3750763034362895579L;
                while (true) {
                    int i10 = i7 + 1;
                    char cJ = gVar.j(gVar.f9754e + i7);
                    if (cJ == '\"') {
                        int i11 = i7 + 2;
                        char cJ2 = gVar.j(gVar.f9754e + i10);
                        if (cJ2 != ',') {
                            if (cJ2 != '}') {
                                gVar.f9761m = -1;
                                break;
                            }
                            int i12 = i7 + 3;
                            char cJ3 = gVar.j(gVar.f9754e + i11);
                            if (cJ3 != ',') {
                                if (cJ3 != ']') {
                                    if (cJ3 != '}') {
                                        if (cJ3 != 26) {
                                            gVar.f9761m = -1;
                                            break;
                                        }
                                        gVar.f9751a = 20;
                                        gVar.f9754e = i11 + gVar.f9754e;
                                        gVar.d = (char) 26;
                                    } else {
                                        gVar.f9751a = 13;
                                        int i13 = gVar.f9754e + i12;
                                        gVar.f9754e = i13;
                                        gVar.d = gVar.j(i13);
                                    }
                                } else {
                                    gVar.f9751a = 15;
                                    int i14 = gVar.f9754e + i12;
                                    gVar.f9754e = i14;
                                    gVar.d = gVar.j(i14);
                                }
                            } else {
                                gVar.f9751a = 16;
                                int i15 = gVar.f9754e + i12;
                                gVar.f9754e = i15;
                                gVar.d = gVar.j(i15);
                            }
                            gVar.f9761m = 4;
                        } else {
                            int i16 = gVar.f9754e + i11;
                            gVar.f9754e = i16;
                            gVar.d = gVar.j(i16);
                            gVar.f9761m = 3;
                        }
                        j = j3;
                        break;
                    }
                    j3 = (j3 ^ ((long) ((cJ < 'A' || cJ > 'Z') ? cJ : cJ + ' '))) * 1099511628211L;
                    if (cJ == '\\') {
                        gVar.f9761m = -1;
                        break;
                    }
                    i7 = i10;
                }
            }
        } else {
            gVar.f9761m = -2;
        }
        if (gVar.f9761m > 0) {
            Enum enumA = hVar.a(j);
            if (enumA == null) {
                if (j != -3750763034362895579L) {
                    if (gVar.J(v1.c.ErrorOnEnumNotMatch.f9748a)) {
                        throw new s1.d("not match enum value, " + hVar.f9903a);
                    }
                }
            }
            return enumA;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:157:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:159:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:171:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:173:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:214:0x0369  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    public final Object a(Map map, v1.l lVar) throws IllegalAccessException {
        boolean z10;
        Constructor constructor;
        Integer num;
        Class<?> cls;
        Iterator it;
        String str;
        Object objD;
        double d;
        double d2;
        double d9;
        float f2;
        float f10;
        float f11;
        String strH;
        boolean zBooleanValue;
        b2.i iVar = this.d;
        Constructor constructor2 = iVar.d;
        Method method = iVar.f2478e;
        Class<?> cls2 = Double.TYPE;
        Class<?> cls3 = Float.TYPE;
        Class<?> cls4 = Long.TYPE;
        Class<?> cls5 = Integer.TYPE;
        Class<?> cls6 = Boolean.TYPE;
        int[] iArr = null;
        if (constructor2 != null || method != null) {
            b2.d[] dVarArr = iVar.f2481h;
            int length = dVarArr.length;
            Object[] objArr = new Object[length];
            int i7 = 0;
            HashMap map2 = null;
            while (i7 < length) {
                b2.d dVar = dVarArr[i7];
                int i10 = i7;
                Object objValueOf = map.get(dVar.f2441a);
                if (objValueOf == null) {
                    Class<?> cls7 = dVar.f2444e;
                    if (cls7 == cls5) {
                        objValueOf = 0;
                    } else {
                        if (cls7 == cls4) {
                            objValueOf = 0L;
                        } else {
                            cls = cls4;
                            if (cls7 == Short.TYPE) {
                                objValueOf = (short) 0;
                            } else if (cls7 == Byte.TYPE) {
                                objValueOf = (byte) 0;
                            } else if (cls7 == cls3) {
                                objValueOf = Float.valueOf(0.0f);
                            } else if (cls7 == cls2) {
                                objValueOf = Double.valueOf(0.0d);
                            } else if (cls7 == Character.TYPE) {
                                objValueOf = '0';
                            } else if (cls7 == cls6) {
                                objValueOf = Boolean.FALSE;
                            }
                        }
                        if (map2 == null) {
                            map2 = new HashMap();
                        }
                        map2.put(dVar.f2441a, Integer.valueOf(i10));
                    }
                    cls = cls4;
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    map2.put(dVar.f2441a, Integer.valueOf(i10));
                } else {
                    cls = cls4;
                }
                objArr[i10] = objValueOf;
                i7 = i10 + 1;
                cls4 = cls;
            }
            if (map2 != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    l lVarL = l(str2, null);
                    if (lVarL != null && (num = (Integer) map2.get(lVarL.f9906a.f2441a)) != null) {
                        objArr[num.intValue()] = value;
                    }
                }
            }
            Constructor constructor3 = iVar.d;
            if (constructor3 == null) {
                if (method == null) {
                    return null;
                }
                try {
                    return method.invoke(null, objArr);
                } catch (Exception e10) {
                    throw new s1.d("create factory method error, " + method.toString(), e10);
                }
            }
            if (iVar.f2488p) {
                boolean z11 = false;
                for (int i11 = 0; i11 < length; i11++) {
                    Object obj = objArr[i11];
                    if (obj != null) {
                        Class<?> cls8 = obj.getClass();
                        Class<?> cls9 = dVarArr[i11].f2444e;
                        if (cls8 != cls9) {
                            objArr[i11] = b2.q.b(obj, cls9, lVar);
                        }
                    } else if (dVarArr != null && i11 < dVarArr.length && dVarArr[i11].f2444e == String.class) {
                        z11 = true;
                    }
                }
                z10 = z11;
            } else {
                z10 = false;
            }
            if (!z10 || (constructor = iVar.f2489q) == null) {
                try {
                    return constructor3.newInstance(objArr);
                } catch (Exception e11) {
                    throw new s1.d("create instance error, " + constructor3.toGenericString(), e11);
                }
            }
            try {
                Object objNewInstance = constructor.newInstance(null);
                for (int i12 = 0; i12 < length; i12++) {
                    Object obj2 = objArr[i12];
                    if (obj2 != null && dVarArr != null && i12 < dVarArr.length) {
                        b2.d dVar2 = dVarArr[i12];
                        Method method2 = dVar2.f2442b;
                        if (method2 != null) {
                            method2.invoke(objNewInstance, obj2);
                        } else {
                            dVar2.f2443c.set(objNewInstance, obj2);
                        }
                    }
                }
                return objNewInstance;
            } catch (Exception e12) {
                throw new s1.d("create instance error, " + constructor3.toGenericString(), e12);
            }
        }
        Object objC = c(null, this.f9910c);
        Iterator it2 = map.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            String str3 = (String) entry2.getKey();
            Object value2 = entry2.getValue();
            l lVarL2 = l(str3, iArr);
            if (lVarL2 != null) {
                b2.d dVar3 = lVarL2.f9906a;
                Field field = dVar3.f2443c;
                t1.b bVarC = dVar3.c();
                Class cls10 = dVar3.f2446g;
                Type type = dVar3.f2445f;
                if (cls10 != null) {
                    if (dVar3.f2444e.isInstance(value2)) {
                        if (bVarC != null) {
                            it = it2;
                            if (bVarC.deserializeUsing() != Void.class) {
                            }
                        }
                        if (field == null && dVar3.f2442b == null) {
                            Class<?> type2 = field.getType();
                            if (type2 == cls6) {
                                if (value2 == Boolean.FALSE) {
                                    field.setBoolean(objC, false);
                                } else if (value2 == Boolean.TRUE) {
                                    field.setBoolean(objC, true);
                                } else {
                                    str = dVar3.f2455q;
                                    if (str == null) {
                                        if (str == null) {
                                            if (type instanceof ParameterizedType) {
                                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                            } else {
                                                objD = b2.q.d(value2, type, lVar);
                                            }
                                        } else if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                    lVarL2.d(objC, objD);
                                }
                            } else if (type2 == cls5) {
                                if (value2 instanceof Number) {
                                    field.setInt(objC, ((Number) value2).intValue());
                                } else {
                                    str = dVar3.f2455q;
                                    if (str == null) {
                                        if (str == null) {
                                            if (type instanceof ParameterizedType) {
                                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                            } else {
                                                objD = b2.q.d(value2, type, lVar);
                                            }
                                        } else if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                    lVarL2.d(objC, objD);
                                }
                            } else if (type2 == cls4) {
                                if (value2 instanceof Number) {
                                    field.setLong(objC, ((Number) value2).longValue());
                                } else {
                                    str = dVar3.f2455q;
                                    if (str == null) {
                                        if (str == null) {
                                            if (type instanceof ParameterizedType) {
                                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                            } else {
                                                objD = b2.q.d(value2, type, lVar);
                                            }
                                        } else if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                    lVarL2.d(objC, objD);
                                }
                            } else if (type2 == cls3) {
                                if (value2 instanceof Number) {
                                    field.setFloat(objC, ((Number) value2).floatValue());
                                } else if (value2 instanceof String) {
                                    String str4 = (String) value2;
                                    if (str4.length() <= 10) {
                                        Pattern pattern = b2.q.f2499a;
                                        int length2 = str4.length();
                                        if (length2 < 10) {
                                            long j = 0;
                                            int i13 = 0;
                                            int i14 = 0;
                                            boolean z12 = false;
                                            while (true) {
                                                if (i13 >= length2) {
                                                    String str5 = str4;
                                                    if (z12) {
                                                        j = -j;
                                                    }
                                                    switch (i14) {
                                                        case 0:
                                                            f2 = j;
                                                            break;
                                                        case 1:
                                                            f10 = j;
                                                            f11 = 10.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 2:
                                                            f10 = j;
                                                            f11 = 100.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 3:
                                                            f10 = j;
                                                            f11 = 1000.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 4:
                                                            f10 = j;
                                                            f11 = 10000.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 5:
                                                            f10 = j;
                                                            f11 = 100000.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 6:
                                                            f10 = j;
                                                            f11 = 1000000.0f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 7:
                                                            f10 = j;
                                                            f11 = 1.0E7f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 8:
                                                            f10 = j;
                                                            f11 = 1.0E8f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        case 9:
                                                            f10 = j;
                                                            f11 = 1.0E9f;
                                                            f2 = f10 / f11;
                                                            break;
                                                        default:
                                                            f2 = Float.parseFloat(str5);
                                                            break;
                                                    }
                                                } else {
                                                    int i15 = length2;
                                                    char cCharAt = str4.charAt(i13);
                                                    int i16 = i13;
                                                    if (cCharAt == '-' && i16 == 0) {
                                                        z12 = true;
                                                    } else if (cCharAt == '.') {
                                                        if (i14 != 0) {
                                                            f2 = Float.parseFloat(str4);
                                                        } else {
                                                            i14 = (i15 - i16) - 1;
                                                        }
                                                    } else if (cCharAt < '0' || cCharAt > '9') {
                                                        f2 = Float.parseFloat(str4);
                                                    } else {
                                                        j = (j * 10) + ((long) (cCharAt - '0'));
                                                    }
                                                    i13 = i16 + 1;
                                                    length2 = i15;
                                                    str4 = str4;
                                                }
                                            }
                                        } else {
                                            f2 = Float.parseFloat(str4);
                                        }
                                    } else {
                                        f2 = Float.parseFloat(str4);
                                    }
                                    field.setFloat(objC, f2);
                                } else {
                                    str = dVar3.f2455q;
                                    if (str == null) {
                                        if (str == null) {
                                            if (type instanceof ParameterizedType) {
                                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                            } else {
                                                objD = b2.q.d(value2, type, lVar);
                                            }
                                        } else if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                    lVarL2.d(objC, objD);
                                }
                            } else if (type2 == cls2) {
                                if (value2 instanceof Number) {
                                    field.setDouble(objC, ((Number) value2).doubleValue());
                                } else if (value2 instanceof String) {
                                    String str6 = (String) value2;
                                    if (str6.length() <= 10) {
                                        Pattern pattern2 = b2.q.f2499a;
                                        int length3 = str6.length();
                                        if (length3 <= 10) {
                                            long j3 = 0;
                                            int i17 = 0;
                                            int i18 = 0;
                                            boolean z13 = false;
                                            while (true) {
                                                if (i17 >= length3) {
                                                    String str7 = str6;
                                                    if (z13) {
                                                        j3 = -j3;
                                                    }
                                                    switch (i18) {
                                                        case 0:
                                                            d = j3;
                                                            break;
                                                        case 1:
                                                            d2 = j3;
                                                            d9 = 10.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 2:
                                                            d2 = j3;
                                                            d9 = 100.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 3:
                                                            d2 = j3;
                                                            d9 = 1000.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 4:
                                                            d2 = j3;
                                                            d9 = 10000.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 5:
                                                            d2 = j3;
                                                            d9 = 100000.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 6:
                                                            d2 = j3;
                                                            d9 = 1000000.0d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 7:
                                                            d2 = j3;
                                                            d9 = 1.0E7d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 8:
                                                            d2 = j3;
                                                            d9 = 1.0E8d;
                                                            d = d2 / d9;
                                                            break;
                                                        case 9:
                                                            d2 = j3;
                                                            d9 = 1.0E9d;
                                                            d = d2 / d9;
                                                            break;
                                                        default:
                                                            d = Double.parseDouble(str7);
                                                            break;
                                                    }
                                                } else {
                                                    int i19 = length3;
                                                    char cCharAt2 = str6.charAt(i17);
                                                    int i20 = i17;
                                                    if (cCharAt2 == '-' && i20 == 0) {
                                                        z13 = true;
                                                    } else if (cCharAt2 == '.') {
                                                        if (i18 != 0) {
                                                            d = Double.parseDouble(str6);
                                                        } else {
                                                            i18 = (i19 - i20) - 1;
                                                        }
                                                    } else if (cCharAt2 < '0' || cCharAt2 > '9') {
                                                        d = Double.parseDouble(str6);
                                                    } else {
                                                        j3 = (j3 * 10) + ((long) (cCharAt2 - '0'));
                                                    }
                                                    i17 = i20 + 1;
                                                    str6 = str6;
                                                    length3 = i19;
                                                }
                                            }
                                        } else {
                                            d = Double.parseDouble(str6);
                                        }
                                    } else {
                                        d = Double.parseDouble(str6);
                                    }
                                    field.setDouble(objC, d);
                                } else {
                                    str = dVar3.f2455q;
                                    if (str == null) {
                                        if (str == null) {
                                            if (type instanceof ParameterizedType) {
                                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                            } else {
                                                objD = b2.q.d(value2, type, lVar);
                                            }
                                        } else if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                    lVarL2.d(objC, objD);
                                }
                            } else if (value2 == null || type != value2.getClass()) {
                                str = dVar3.f2455q;
                                if (str == null) {
                                    if (str == null) {
                                        if (type instanceof ParameterizedType) {
                                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                        } else {
                                            objD = b2.q.d(value2, type, lVar);
                                        }
                                    } else if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                } else if (str == null) {
                                    if (type instanceof ParameterizedType) {
                                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                    } else {
                                        objD = b2.q.d(value2, type, lVar);
                                    }
                                } else if (type instanceof ParameterizedType) {
                                    objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                                } else {
                                    objD = b2.q.d(value2, type, lVar);
                                }
                                lVarL2.d(objC, objD);
                            } else {
                                field.set(objC, value2);
                            }
                        } else {
                            str = dVar3.f2455q;
                            if (str == null && type == Date.class) {
                                objD = b2.q.j(value2, str);
                            } else if (str == null && (type instanceof Class) && ((Class) type).getName().equals("java.time.LocalDateTime")) {
                                o oVar = o.f9917a;
                                objD = value2 == null ? null : LocalDateTime.parse(value2.toString(), DateTimeFormatter.ofPattern(str));
                            } else if (type instanceof ParameterizedType) {
                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                            } else {
                                objD = b2.q.d(value2, type, lVar);
                            }
                            lVarL2.d(objC, objD);
                        }
                        it2 = it;
                        iArr = null;
                    } else {
                        it = it2;
                    }
                    if (value2 instanceof String) {
                        strH = (String) value2;
                        k0 k0Var = new k0(strH);
                        Boolean bool = k0Var.d;
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            if (k0Var.b()) {
                                k0Var.o();
                                if (k0Var.f8803a) {
                                    k0Var.d = Boolean.TRUE;
                                    zBooleanValue = true;
                                } else {
                                    k0Var.d = Boolean.FALSE;
                                }
                            } else {
                                k0Var.d = Boolean.FALSE;
                            }
                            zBooleanValue = false;
                        }
                        if (!zBooleanValue) {
                            strH = s1.a.h(value2);
                        }
                    } else {
                        strH = s1.a.h(value2);
                    }
                    lVarL2.c(new v1.b(strH), objC, type, null);
                    iArr = null;
                    it2 = it;
                }
                it = it2;
                if (field == null) {
                    str = dVar3.f2455q;
                    if (str == null) {
                        if (str == null) {
                            if (type instanceof ParameterizedType) {
                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                            } else {
                                objD = b2.q.d(value2, type, lVar);
                            }
                        } else if (type instanceof ParameterizedType) {
                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                        } else {
                            objD = b2.q.d(value2, type, lVar);
                        }
                    } else if (str == null) {
                        if (type instanceof ParameterizedType) {
                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                        } else {
                            objD = b2.q.d(value2, type, lVar);
                        }
                    } else if (type instanceof ParameterizedType) {
                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                    } else {
                        objD = b2.q.d(value2, type, lVar);
                    }
                    lVarL2.d(objC, objD);
                } else {
                    str = dVar3.f2455q;
                    if (str == null) {
                        if (str == null) {
                            if (type instanceof ParameterizedType) {
                                objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                            } else {
                                objD = b2.q.d(value2, type, lVar);
                            }
                        } else if (type instanceof ParameterizedType) {
                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                        } else {
                            objD = b2.q.d(value2, type, lVar);
                        }
                    } else if (str == null) {
                        if (type instanceof ParameterizedType) {
                            objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                        } else {
                            objD = b2.q.d(value2, type, lVar);
                        }
                    } else if (type instanceof ParameterizedType) {
                        objD = b2.q.c(value2, (ParameterizedType) type, lVar);
                    } else {
                        objD = b2.q.d(value2, type, lVar);
                    }
                    lVarL2.d(objC, objD);
                }
                it2 = it;
                iArr = null;
            }
        }
        Method method3 = iVar.f2479f;
        if (method3 == null) {
            return objC;
        }
        try {
            return method3.invoke(objC, null);
        } catch (Exception e13) {
            throw new s1.d("build object error", e13);
        }
    }

    @Override // w1.r
    public Object b(v1.b bVar, Type type, Object obj) {
        return e(bVar, type, obj, 0);
    }

    public final Object c(v1.b bVar, Type type) {
        Object objNewInstance;
        boolean z10 = type instanceof Class;
        Class cls = this.f9910c;
        if (z10 && cls.isInterface()) {
            return Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{(Class) type}, new s1.e());
        }
        b2.i iVar = this.d;
        Constructor constructor = iVar.f2477c;
        Method method = iVar.f2478e;
        Object obj = null;
        if (constructor != null || method != null) {
            int i7 = iVar.f2480g;
            if (method == null || i7 <= 0) {
                try {
                    if (i7 == 0) {
                        objNewInstance = constructor != null ? constructor.newInstance(null) : method.invoke(null, null);
                    } else {
                        v1.i iVar2 = bVar.f9719f;
                        if (iVar2 == null || iVar2.f9765a == null) {
                            throw new s1.d("can't create non-static inner class instance.");
                        }
                        if (!(type instanceof Class)) {
                            throw new s1.d("can't create non-static inner class instance.");
                        }
                        String name = ((Class) type).getName();
                        String strSubstring = name.substring(0, name.lastIndexOf(36));
                        Object obj2 = iVar2.f9765a;
                        String name2 = obj2.getClass().getName();
                        if (!name2.equals(strSubstring)) {
                            v1.i iVar3 = iVar2.f9766b;
                            if (iVar3 == null || iVar3.f9765a == null || !("java.util.ArrayList".equals(name2) || "java.util.List".equals(name2) || "java.util.Collection".equals(name2) || "java.util.Map".equals(name2) || "java.util.HashMap".equals(name2))) {
                                obj = obj2;
                            } else if (iVar3.f9765a.getClass().getName().equals(strSubstring)) {
                                obj = iVar3.f9765a;
                            }
                            obj2 = obj;
                        }
                        if (obj2 == null || ((obj2 instanceof Collection) && ((Collection) obj2).isEmpty())) {
                            throw new s1.d("can't create non-static inner class instance.");
                        }
                        objNewInstance = constructor.newInstance(obj2);
                    }
                    if (bVar != null) {
                        v1.c cVar = v1.c.InitStringFieldAsEmpty;
                        v1.g gVar = bVar.f9718e;
                        gVar.getClass();
                        if (gVar.J(cVar.f9748a)) {
                            for (b2.d dVar : iVar.f2481h) {
                                if (dVar.f2444e == String.class) {
                                    try {
                                        Method method2 = dVar.f2442b;
                                        if (method2 != null) {
                                            method2.invoke(objNewInstance, "");
                                        } else {
                                            dVar.f2443c.set(objNewInstance, "");
                                        }
                                    } catch (Exception e10) {
                                        throw new s1.d("create instance error, class ".concat(cls.getName()), e10);
                                    }
                                }
                            }
                        }
                    }
                    return objNewInstance;
                } catch (s1.d e11) {
                    throw e11;
                } catch (Exception e12) {
                    throw new s1.d("create instance error, class ".concat(cls.getName()), e12);
                }
            }
        }
        return null;
    }

    @Override // w1.r
    public int d() {
        return 12;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 27431. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final java.lang.Object e(v1.b r42, java.lang.reflect.Type r43, java.lang.Object r44, int r45) {
        /*
            Method dump skipped, instruction units count: 2743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w1.m.e(v1.b, java.lang.reflect.Type, java.lang.Object, int):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0300  */
    /* JADX WARN: Code duplicated, block: B:130:0x0302  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:169:0x03db A[LOOP:8: B:165:0x03c4->B:169:0x03db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:214:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:216:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:223:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:229:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:232:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:233:0x0501  */
    /* JADX WARN: Code duplicated, block: B:241:0x051c  */
    /* JADX WARN: Code duplicated, block: B:243:0x0527  */
    /* JADX WARN: Code duplicated, block: B:244:0x053b  */
    /* JADX WARN: Code duplicated, block: B:314:0x0693  */
    /* JADX WARN: Code duplicated, block: B:316:0x0696  */
    /* JADX WARN: Code duplicated, block: B:323:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:328:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:330:0x06c5  */
    /* JADX WARN: Code duplicated, block: B:332:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:333:0x06cd  */
    /* JADX WARN: Code duplicated, block: B:334:0x06e0  */
    /* JADX WARN: Code duplicated, block: B:342:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:344:0x0706  */
    /* JADX WARN: Code duplicated, block: B:345:0x0717  */
    /* JADX WARN: Code duplicated, block: B:346:0x071c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0720  */
    /* JADX WARN: Code duplicated, block: B:350:0x072a  */
    /* JADX WARN: Code duplicated, block: B:352:0x0734  */
    /* JADX WARN: Code duplicated, block: B:354:0x073c  */
    /* JADX WARN: Code duplicated, block: B:362:0x0767  */
    /* JADX WARN: Code duplicated, block: B:365:0x077a  */
    /* JADX WARN: Code duplicated, block: B:367:0x0780 A[LOOP:16: B:359:0x0752->B:367:0x0780, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:369:0x078e  */
    /* JADX WARN: Code duplicated, block: B:412:0x083a  */
    /* JADX WARN: Code duplicated, block: B:414:0x0847  */
    /* JADX WARN: Code duplicated, block: B:419:0x0850  */
    /* JADX WARN: Code duplicated, block: B:421:0x085c  */
    /* JADX WARN: Code duplicated, block: B:425:0x086d  */
    /* JADX WARN: Code duplicated, block: B:427:0x0871  */
    /* JADX WARN: Code duplicated, block: B:428:0x0875  */
    /* JADX WARN: Code duplicated, block: B:429:0x0889  */
    /* JADX WARN: Code duplicated, block: B:432:0x0895  */
    /* JADX WARN: Code duplicated, block: B:434:0x08a6  */
    /* JADX WARN: Code duplicated, block: B:436:0x08c0  */
    /* JADX WARN: Code duplicated, block: B:438:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:440:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:442:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:444:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:445:0x08f5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:446:0x08f7  */
    /* JADX WARN: Code duplicated, block: B:447:0x0905  */
    /* JADX WARN: Code duplicated, block: B:449:0x0909  */
    /* JADX WARN: Code duplicated, block: B:451:0x0918  */
    /* JADX WARN: Code duplicated, block: B:453:0x0923  */
    /* JADX WARN: Code duplicated, block: B:506:0x0927 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:525:0x03ea A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:545:0x0756 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:546:0x076c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:547:0x0789 A[SYNTHETIC] */
    public final Object f(v1.b bVar, Type type) {
        String strA;
        l[] lVarArr;
        int i7;
        int i10;
        char c5;
        char c10;
        int i11;
        v1.b bVar2;
        int i12;
        BigDecimal bigDecimal;
        int i13;
        char cJ;
        int i14;
        int i15;
        int iA;
        int i16;
        int i17;
        char cJ2;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        char cJ3;
        double d;
        int i23;
        char cJ4;
        boolean z10;
        boolean z11;
        int i24;
        int i25;
        int i26;
        double d2;
        int i27;
        int i28;
        int i29;
        char cJ5;
        boolean z12;
        int iA2;
        int i30;
        int i31;
        float f2;
        int i32;
        int i33;
        boolean z13;
        String strA2;
        Enum enumValueOf;
        String strT0;
        int iIndexOf;
        v1.b bVar3 = bVar;
        v1.g gVar = bVar3.f9718e;
        if (gVar.f9751a != 14) {
            throw new s1.d("error");
        }
        int i34 = gVar.f9754e;
        String str = gVar.f9763q;
        boolean zStartsWith = str.startsWith("\"@type\":\"", i34);
        int i35 = -1;
        int i36 = 2;
        v1.m mVar = bVar3.f9715a;
        char c11 = ',';
        char c12 = ']';
        char c13 = '\"';
        int i37 = 0;
        if (!zStartsWith || (iIndexOf = str.indexOf(34, gVar.f9754e + 9)) == -1) {
            strA = null;
        } else {
            int i38 = gVar.f9754e + 9;
            gVar.f9754e = i38;
            int iCharAt = 0;
            while (i38 < iIndexOf) {
                iCharAt = str.charAt(i38) + (iCharAt * 31);
                i38++;
            }
            int i39 = gVar.f9754e;
            strA = mVar.a(i39, iIndexOf - i39, iCharAt, str);
            char cCharAt = str.charAt(iIndexOf + 1);
            if (cCharAt == ',' || cCharAt == ']') {
                int i40 = iIndexOf + 2;
                gVar.f9754e = i40;
                gVar.d = str.charAt(i40);
            } else {
                strA = null;
            }
        }
        v1.l lVar = bVar3.f9716b;
        if (strA != null) {
            r rVarH = h(lVar, this.d, strA);
            if (rVarH == null) {
                b2.q.z(type);
                int i41 = gVar.f9753c;
                lVar.getClass();
                v1.l.a(strA);
                rVarH = lVar.c(null);
            }
            if (rVarH instanceof m) {
                return ((m) rVarH).f(bVar3, type);
            }
        }
        Object objC = c(bVar, type);
        l[] lVarArr2 = this.f9909b;
        int length = lVarArr2.length;
        int i42 = 0;
        while (i42 < length) {
            char c14 = i42 == length + (-1) ? c12 : c11;
            l lVar2 = lVarArr2[i42];
            int i43 = i36;
            Class cls = lVar2.f9906a.f2444e;
            if (cls == Integer.TYPE) {
                lVar2.d(objC, Integer.valueOf(gVar.C0(c14)));
                int i44 = i37;
                bVar2 = bVar3;
                c5 = c13;
                i11 = i44;
                lVarArr = lVarArr2;
                lVar = lVar;
                i10 = i35;
                i7 = i42;
                c10 = ',';
            } else {
                int i45 = 1;
                if (cls == String.class) {
                    gVar.f9761m = i37;
                    char cJ6 = gVar.j(gVar.f9754e);
                    if (cJ6 != 'n') {
                        int i46 = 1;
                        while (true) {
                            if (cJ6 != '\"') {
                                lVarArr = lVarArr2;
                                if (!v1.e.L(cJ6)) {
                                    gVar.f9761m = -1;
                                    strT0 = gVar.f9762n;
                                    break;
                                }
                                cJ6 = gVar.j(gVar.f9754e + i46);
                                i46++;
                                lVarArr2 = lVarArr;
                            } else {
                                int i47 = gVar.f9754e + i46;
                                String str2 = gVar.f9763q;
                                int iIndexOf2 = str2.indexOf(34, i47);
                                if (iIndexOf2 == -1) {
                                    throw new s1.d("unclosed str");
                                }
                                strT0 = gVar.t0(gVar.f9754e + i46, iIndexOf2 - i47);
                                lVarArr = lVarArr2;
                                if (strT0.indexOf(92) != -1) {
                                    while (true) {
                                        int i48 = iIndexOf2 - 1;
                                        int i49 = 0;
                                        while (i48 >= 0) {
                                            int i50 = i48;
                                            if (gVar.j(i48) != '\\') {
                                                break;
                                            }
                                            i49++;
                                            i48 = i50 - 1;
                                        }
                                        if (i49 % 2 == 0) {
                                            break;
                                        }
                                        iIndexOf2 = str2.indexOf(34, iIndexOf2 + 1);
                                    }
                                    int i51 = iIndexOf2 - i47;
                                    strT0 = v1.e.W(i51, gVar.u0(gVar.f9754e + 1, i51));
                                }
                                int i52 = (iIndexOf2 - i47) + 1 + i46;
                                int i53 = i52 + 1;
                                char cJ7 = gVar.j(gVar.f9754e + i52);
                                while (true) {
                                    if (cJ7 != c14) {
                                        if (!v1.e.L(cJ7)) {
                                            if (cJ7 != ']') {
                                                break;
                                            }
                                            int i54 = gVar.f9754e + i53;
                                            gVar.f9754e = i54;
                                            gVar.d = gVar.j(i54);
                                            gVar.f9761m = -1;
                                            break;
                                        }
                                        cJ7 = gVar.j(gVar.f9754e + i53);
                                        i53++;
                                    } else {
                                        int i55 = gVar.f9754e + i53;
                                        gVar.f9754e = i55;
                                        gVar.d = gVar.j(i55);
                                        gVar.f9761m = 3;
                                        gVar.f9751a = 16;
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        if (gVar.j(gVar.f9754e + 1) == 'u' && gVar.j(gVar.f9754e + 2) == 'l' && gVar.j(gVar.f9754e + 3) == 'l' && gVar.j(gVar.f9754e + 4) == c14) {
                            int i56 = gVar.f9754e + 5;
                            gVar.f9754e = i56;
                            gVar.d = gVar.j(i56);
                            gVar.f9761m = 3;
                        } else {
                            gVar.f9761m = -1;
                        }
                        lVarArr = lVarArr2;
                        strT0 = null;
                    }
                    lVar2.d(objC, strT0);
                } else {
                    lVarArr = lVarArr2;
                    if (cls == Long.TYPE) {
                        lVar2.d(objC, Long.valueOf(gVar.D0(c14)));
                    } else {
                        char c15 = '9';
                        if (cls.isEnum()) {
                            char c16 = gVar.d;
                            if (c16 == '\"' || c16 == 'n') {
                                gVar.f9761m = 0;
                                char cJ8 = gVar.j(gVar.f9754e);
                                if (cJ8 != 'n') {
                                    char c17 = '\"';
                                    if (cJ8 != '\"') {
                                        gVar.f9761m = -1;
                                    } else {
                                        int i57 = 1;
                                        int i58 = 0;
                                        while (true) {
                                            int i59 = i57 + 1;
                                            char cJ9 = gVar.j(gVar.f9754e + i57);
                                            if (cJ9 == c17) {
                                                int i60 = gVar.f9754e;
                                                int i61 = i60 + 1;
                                                strA2 = mVar.a(i61, a0.c.A(i60, i59, i61, i45), i58, gVar.f9763q);
                                                int i62 = i57 + 2;
                                                char cJ10 = gVar.j(gVar.f9754e + i59);
                                                while (true) {
                                                    if (cJ10 != c14) {
                                                        if (!v1.e.L(cJ10)) {
                                                            gVar.f9761m = -1;
                                                            break;
                                                        }
                                                        cJ10 = gVar.j(gVar.f9754e + i62);
                                                        i62++;
                                                    } else {
                                                        int i63 = gVar.f9754e + i62;
                                                        gVar.f9754e = i63;
                                                        gVar.d = gVar.j(i63);
                                                        gVar.f9761m = 3;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                i58 = (i58 * 31) + cJ9;
                                                if (cJ9 == '\\') {
                                                    gVar.f9761m = -1;
                                                } else {
                                                    i57 = i59;
                                                    c17 = '\"';
                                                    i45 = 1;
                                                }
                                            }
                                        }
                                        if (strA2 == null) {
                                            enumValueOf = null;
                                        } else {
                                            enumValueOf = Enum.valueOf(cls, strA2);
                                        }
                                    }
                                } else if (gVar.j(gVar.f9754e + 1) == 'u' && gVar.j(gVar.f9754e + 2) == 'l' && gVar.j(gVar.f9754e + 3) == 'l' && gVar.j(gVar.f9754e + 4) == c14) {
                                    int i64 = gVar.f9754e + 5;
                                    gVar.f9754e = i64;
                                    gVar.d = gVar.j(i64);
                                    gVar.f9761m = 3;
                                } else {
                                    gVar.f9761m = -1;
                                }
                                strA2 = null;
                                if (strA2 == null) {
                                    enumValueOf = null;
                                } else {
                                    enumValueOf = Enum.valueOf(cls, strA2);
                                }
                            } else {
                                if (c16 < '0' || c16 > '9') {
                                    throw new s1.d("illegal enum. " + gVar.F());
                                }
                                enumValueOf = ((h) ((f) lVar2).f(lVar)).f9905c[gVar.C0(c14)];
                            }
                            lVar2.d(objC, enumValueOf);
                        } else {
                            if (cls == Boolean.TYPE) {
                                gVar.f9761m = 0;
                                char cJ11 = gVar.j(gVar.f9754e);
                                if (cJ11 != 't') {
                                    if (cJ11 != 'f') {
                                        if (cJ11 == '1') {
                                            cJ11 = gVar.j(gVar.f9754e + 1);
                                            i33 = i43;
                                            z13 = true;
                                        } else if (cJ11 == '0') {
                                            cJ11 = gVar.j(gVar.f9754e + 1);
                                            i33 = i43;
                                        } else {
                                            i33 = 1;
                                        }
                                        while (true) {
                                            if (cJ11 != c14) {
                                                if (!v1.e.L(cJ11)) {
                                                    gVar.f9761m = -1;
                                                    break;
                                                }
                                                cJ11 = gVar.j(gVar.f9754e + i33);
                                                i33++;
                                            } else {
                                                int i65 = gVar.f9754e + i33;
                                                gVar.f9754e = i65;
                                                gVar.d = gVar.j(i65);
                                                gVar.f9761m = 3;
                                                break;
                                            }
                                        }
                                    } else if (gVar.j(gVar.f9754e + 1) == 'a' && gVar.j(gVar.f9754e + 2) == 'l' && gVar.j(gVar.f9754e + 3) == 's' && gVar.j(gVar.f9754e + 4) == 'e') {
                                        cJ11 = gVar.j(gVar.f9754e + 5);
                                        i33 = 6;
                                    } else {
                                        gVar.f9761m = -1;
                                        z13 = false;
                                    }
                                    z13 = false;
                                    while (true) {
                                        if (cJ11 != c14) {
                                            if (!v1.e.L(cJ11)) {
                                                gVar.f9761m = -1;
                                                break;
                                            }
                                            cJ11 = gVar.j(gVar.f9754e + i33);
                                            i33++;
                                        } else {
                                            int i66 = gVar.f9754e + i33;
                                            gVar.f9754e = i66;
                                            gVar.d = gVar.j(i66);
                                            gVar.f9761m = 3;
                                            break;
                                        }
                                    }
                                } else if (gVar.j(gVar.f9754e + 1) == 'r' && gVar.j(gVar.f9754e + 2) == 'u' && gVar.j(gVar.f9754e + 3) == 'e') {
                                    cJ11 = gVar.j(gVar.f9754e + 4);
                                    i33 = 5;
                                    z13 = true;
                                    while (true) {
                                        if (cJ11 != c14) {
                                            if (!v1.e.L(cJ11)) {
                                                gVar.f9761m = -1;
                                                break;
                                            }
                                            cJ11 = gVar.j(gVar.f9754e + i33);
                                            i33++;
                                        } else {
                                            int i67 = gVar.f9754e + i33;
                                            gVar.f9754e = i67;
                                            gVar.d = gVar.j(i67);
                                            gVar.f9761m = 3;
                                            break;
                                        }
                                    }
                                } else {
                                    gVar.f9761m = -1;
                                    z13 = false;
                                }
                                lVar2.d(objC, Boolean.valueOf(z13));
                            } else {
                                long j = 1;
                                char c18 = '.';
                                if (cls == Float.TYPE) {
                                    gVar.f9761m = 0;
                                    char cJ12 = gVar.j(gVar.f9754e);
                                    boolean z14 = cJ12 == '\"';
                                    if (z14) {
                                        cJ12 = gVar.j(gVar.f9754e + 1);
                                        i28 = i43;
                                    } else {
                                        i28 = 1;
                                    }
                                    boolean z15 = cJ12 == '-';
                                    if (z15) {
                                        cJ12 = gVar.j(gVar.f9754e + i28);
                                        i28++;
                                    }
                                    float f10 = 0.0f;
                                    if (cJ12 < '0' || cJ12 > '9') {
                                        lVar = lVar;
                                        i7 = i42;
                                        if (cJ12 == 'n' && gVar.j(gVar.f9754e + i28) == 'u' && gVar.j(gVar.f9754e + i28 + 1) == 'l' && gVar.j(gVar.f9754e + i28 + 2) == 'l') {
                                            gVar.f9761m = 5;
                                            int i68 = i28 + 4;
                                            char cJ13 = gVar.j(gVar.f9754e + i28 + 3);
                                            if (z14 && cJ13 == '\"') {
                                                cJ13 = gVar.j(gVar.f9754e + i68);
                                                i68 = i28 + 5;
                                            }
                                            while (true) {
                                                if (cJ13 != ',') {
                                                    if (cJ13 != ']') {
                                                        if (!v1.e.L(cJ13)) {
                                                            gVar.f9761m = -1;
                                                            break;
                                                        }
                                                        cJ13 = gVar.j(gVar.f9754e + i68);
                                                        i68++;
                                                    } else {
                                                        int i69 = gVar.f9754e + i68;
                                                        gVar.f9754e = i69;
                                                        gVar.d = gVar.j(i69);
                                                        gVar.f9761m = 5;
                                                        gVar.f9751a = 15;
                                                        break;
                                                    }
                                                } else {
                                                    int i70 = gVar.f9754e + i68;
                                                    gVar.f9754e = i70;
                                                    gVar.d = gVar.j(i70);
                                                    gVar.f9761m = 5;
                                                    gVar.f9751a = 16;
                                                    break;
                                                }
                                            }
                                        } else {
                                            gVar.f9761m = -1;
                                        }
                                    } else {
                                        long j3 = cJ12 - '0';
                                        while (true) {
                                            i29 = i28 + 1;
                                            cJ5 = gVar.j(gVar.f9754e + i28);
                                            if (cJ5 < '0' || cJ5 > c15) {
                                                break;
                                            }
                                            j3 = (j3 * 10) + ((long) (cJ5 - '0'));
                                            i28 = i29;
                                            i42 = i42;
                                            c15 = '9';
                                        }
                                        i7 = i42;
                                        if (cJ5 == '.') {
                                            int i71 = i28 + 2;
                                            char cJ14 = gVar.j(gVar.f9754e + i29);
                                            if (cJ14 < '0' || cJ14 > '9') {
                                                gVar.f9761m = -1;
                                            } else {
                                                j3 = (j3 * 10) + ((long) (cJ14 - '0'));
                                                j = 10;
                                                while (true) {
                                                    i29 = i71 + 1;
                                                    cJ5 = gVar.j(gVar.f9754e + i71);
                                                    if (cJ5 < '0' || cJ5 > '9') {
                                                        break;
                                                    }
                                                    j3 = (j3 * 10) + ((long) (cJ5 - '0'));
                                                    j *= 10;
                                                    i71 = i29;
                                                }
                                                long j4 = j;
                                                if (cJ5 != 'e' || cJ5 == 'E') {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                                if (z12) {
                                                    i32 = i29 + 1;
                                                    cJ5 = gVar.j(gVar.f9754e + i29);
                                                    if (cJ5 != '+' || cJ5 == '-') {
                                                        i29 += 2;
                                                        cJ5 = gVar.j(gVar.f9754e + i32);
                                                    } else {
                                                        i29 = i32;
                                                    }
                                                    while (cJ5 >= '0' && cJ5 <= '9') {
                                                        cJ5 = gVar.j(gVar.f9754e + i29);
                                                        i29++;
                                                    }
                                                }
                                                if (z14) {
                                                    int i72 = gVar.f9754e;
                                                    iA2 = a0.c.A(i72, i29, i72, 1);
                                                    i30 = i29;
                                                    i31 = i72;
                                                } else if (cJ5 != '\"') {
                                                    gVar.f9761m = -1;
                                                } else {
                                                    i30 = i29 + 1;
                                                    cJ5 = gVar.j(gVar.f9754e + i29);
                                                    int i73 = gVar.f9754e;
                                                    i31 = i73 + 1;
                                                    iA2 = a0.c.A(i73, i30, i31, i43);
                                                }
                                                if (!z12 || iA2 >= 17) {
                                                    f2 = Float.parseFloat(gVar.t0(i31, iA2));
                                                } else {
                                                    f2 = (float) (j3 / j4);
                                                    if (z15) {
                                                        f2 = -f2;
                                                    }
                                                }
                                                f10 = f2;
                                                if (cJ5 == c14) {
                                                    int i74 = gVar.f9754e + i30;
                                                    gVar.f9754e = i74;
                                                    gVar.d = gVar.j(i74);
                                                    gVar.f9761m = 3;
                                                    gVar.f9751a = 16;
                                                } else {
                                                    gVar.f9761m = -1;
                                                }
                                            }
                                            lVar = lVar;
                                        } else {
                                            long j6 = j;
                                            if (cJ5 != 'e') {
                                                z12 = true;
                                            } else {
                                                z12 = true;
                                            }
                                            if (z12) {
                                                i32 = i29 + 1;
                                                cJ5 = gVar.j(gVar.f9754e + i29);
                                                if (cJ5 != '+') {
                                                    i29 += 2;
                                                    cJ5 = gVar.j(gVar.f9754e + i32);
                                                } else {
                                                    i29 += 2;
                                                    cJ5 = gVar.j(gVar.f9754e + i32);
                                                }
                                                while (cJ5 >= '0') {
                                                    cJ5 = gVar.j(gVar.f9754e + i29);
                                                    i29++;
                                                }
                                            }
                                            if (z14) {
                                                int i75 = gVar.f9754e;
                                                iA2 = a0.c.A(i75, i29, i75, 1);
                                                i30 = i29;
                                                i31 = i75;
                                            } else if (cJ5 != '\"') {
                                                gVar.f9761m = -1;
                                                lVar = lVar;
                                            } else {
                                                i30 = i29 + 1;
                                                cJ5 = gVar.j(gVar.f9754e + i29);
                                                int i76 = gVar.f9754e;
                                                i31 = i76 + 1;
                                                iA2 = a0.c.A(i76, i30, i31, i43);
                                            }
                                            if (z12) {
                                                f2 = Float.parseFloat(gVar.t0(i31, iA2));
                                            } else {
                                                f2 = Float.parseFloat(gVar.t0(i31, iA2));
                                            }
                                            f10 = f2;
                                            if (cJ5 == c14) {
                                                int i77 = gVar.f9754e + i30;
                                                gVar.f9754e = i77;
                                                gVar.d = gVar.j(i77);
                                                gVar.f9761m = 3;
                                                gVar.f9751a = 16;
                                            } else {
                                                gVar.f9761m = -1;
                                            }
                                        }
                                    }
                                    lVar2.d(objC, Float.valueOf(f10));
                                } else {
                                    lVar = lVar;
                                    i7 = i42;
                                    if (cls == Double.TYPE) {
                                        gVar.f9761m = 0;
                                        int i78 = gVar.f9754e;
                                        int i79 = i78 + 1;
                                        char cJ15 = gVar.j(i78);
                                        boolean z16 = cJ15 == '\"';
                                        if (z16) {
                                            cJ15 = gVar.j(i79);
                                            i79 = i78 + 2;
                                        }
                                        boolean z17 = cJ15 == '-';
                                        if (z17) {
                                            cJ15 = gVar.j(i79);
                                            i79++;
                                        }
                                        char c19 = '0';
                                        if (cJ15 >= '0') {
                                            char c20 = '9';
                                            if (cJ15 <= '9') {
                                                long j7 = cJ15 - '0';
                                                while (true) {
                                                    i23 = i79 + 1;
                                                    cJ4 = gVar.j(i79);
                                                    if (cJ4 < c19 || cJ4 > c20) {
                                                        break;
                                                    }
                                                    j7 = (j7 * 10) + ((long) (cJ4 - '0'));
                                                    i79 = i23;
                                                    c20 = '9';
                                                    c19 = '0';
                                                    c18 = '.';
                                                }
                                                if (cJ4 == c18) {
                                                    int i80 = i79 + 2;
                                                    char cJ16 = gVar.j(i23);
                                                    char c21 = '0';
                                                    if (cJ16 < '0' || cJ16 > '9') {
                                                        gVar.f9761m = -1;
                                                    } else {
                                                        j7 = (j7 * 10) + ((long) (cJ16 - '0'));
                                                        j = 10;
                                                        while (true) {
                                                            i23 = i80 + 1;
                                                            cJ4 = gVar.j(i80);
                                                            if (cJ4 < c21 || cJ4 > '9') {
                                                                break;
                                                            }
                                                            j7 = (j7 * 10) + ((long) (cJ4 - '0'));
                                                            j *= 10;
                                                            i80 = i23;
                                                            c21 = '0';
                                                        }
                                                        long j10 = j;
                                                        if (cJ4 != 'e' || cJ4 == 'E') {
                                                            z10 = true;
                                                        } else {
                                                            z10 = false;
                                                        }
                                                        if (z10) {
                                                            i27 = i23 + 1;
                                                            cJ4 = gVar.j(i23);
                                                            z11 = z17;
                                                            if (cJ4 != '+' || cJ4 == '-') {
                                                                i23 += 2;
                                                                cJ4 = gVar.j(i27);
                                                            } else {
                                                                i23 = i27;
                                                            }
                                                            while (cJ4 >= '0' && cJ4 <= '9') {
                                                                cJ4 = gVar.j(i23);
                                                                i23++;
                                                            }
                                                        } else {
                                                            z11 = z17;
                                                        }
                                                        if (z16) {
                                                            int i81 = gVar.f9754e;
                                                            i24 = (i23 - i81) - 1;
                                                            int i82 = i23;
                                                            i25 = i81;
                                                            i26 = i82;
                                                        } else if (cJ4 != '\"') {
                                                            gVar.f9761m = -1;
                                                        } else {
                                                            i26 = i23 + 1;
                                                            cJ4 = gVar.j(i23);
                                                            i25 = gVar.f9754e + 1;
                                                            i24 = (i26 - i25) - 2;
                                                        }
                                                        if (!z10 || i24 >= 18) {
                                                            d2 = Double.parseDouble(gVar.t0(i25, i24));
                                                        } else {
                                                            d = j7 / j10;
                                                            if (z11) {
                                                                d2 = -d;
                                                            } else if (cJ4 == c14) {
                                                                gVar.f9754e = i26;
                                                                gVar.d = gVar.j(i26);
                                                                gVar.f9761m = 3;
                                                                gVar.f9751a = 16;
                                                            } else {
                                                                gVar.f9761m = -1;
                                                            }
                                                        }
                                                        d = d2;
                                                        if (cJ4 == c14) {
                                                            gVar.f9754e = i26;
                                                            gVar.d = gVar.j(i26);
                                                            gVar.f9761m = 3;
                                                            gVar.f9751a = 16;
                                                        } else {
                                                            gVar.f9761m = -1;
                                                        }
                                                    }
                                                } else {
                                                    long j11 = j;
                                                    if (cJ4 != 'e') {
                                                        z10 = true;
                                                    } else {
                                                        z10 = true;
                                                    }
                                                    if (z10) {
                                                        i27 = i23 + 1;
                                                        cJ4 = gVar.j(i23);
                                                        z11 = z17;
                                                        if (cJ4 != '+') {
                                                            i23 += 2;
                                                            cJ4 = gVar.j(i27);
                                                        } else {
                                                            i23 += 2;
                                                            cJ4 = gVar.j(i27);
                                                        }
                                                        while (cJ4 >= '0') {
                                                            cJ4 = gVar.j(i23);
                                                            i23++;
                                                        }
                                                    } else {
                                                        z11 = z17;
                                                    }
                                                    if (z16) {
                                                        int i83 = gVar.f9754e;
                                                        i24 = (i23 - i83) - 1;
                                                        int i84 = i23;
                                                        i25 = i83;
                                                        i26 = i84;
                                                    } else if (cJ4 != '\"') {
                                                        gVar.f9761m = -1;
                                                    } else {
                                                        i26 = i23 + 1;
                                                        cJ4 = gVar.j(i23);
                                                        i25 = gVar.f9754e + 1;
                                                        i24 = (i26 - i25) - 2;
                                                    }
                                                    if (z10) {
                                                        d2 = Double.parseDouble(gVar.t0(i25, i24));
                                                        d = d2;
                                                    } else {
                                                        d2 = Double.parseDouble(gVar.t0(i25, i24));
                                                        d = d2;
                                                    }
                                                    if (cJ4 == c14) {
                                                        gVar.f9754e = i26;
                                                        gVar.d = gVar.j(i26);
                                                        gVar.f9761m = 3;
                                                        gVar.f9751a = 16;
                                                    } else {
                                                        gVar.f9761m = -1;
                                                    }
                                                }
                                            } else if (cJ15 == 'n') {
                                                i19 = i79 + 1;
                                                if (gVar.j(i79) == 'u') {
                                                    i20 = i79 + 2;
                                                    if (gVar.j(i19) == 'l') {
                                                        i21 = i79 + 3;
                                                        if (gVar.j(i20) == 'l') {
                                                            gVar.f9761m = 5;
                                                            i22 = i79 + 4;
                                                            cJ3 = gVar.j(i21);
                                                            if (z16 && cJ3 == '\"') {
                                                                cJ3 = gVar.j(i22);
                                                                i22 = i79 + 5;
                                                            }
                                                            while (true) {
                                                                if (cJ3 == ',') {
                                                                    if (cJ3 == ']') {
                                                                        if (v1.e.L(cJ3)) {
                                                                            gVar.f9761m = -1;
                                                                            break;
                                                                        }
                                                                        char cJ17 = gVar.j(i22);
                                                                        i22++;
                                                                        cJ3 = cJ17;
                                                                    } else {
                                                                        gVar.f9754e = i22;
                                                                        gVar.d = gVar.j(i22);
                                                                        gVar.f9761m = 5;
                                                                        gVar.f9751a = 15;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    gVar.f9754e = i22;
                                                                    gVar.d = gVar.j(i22);
                                                                    gVar.f9761m = 5;
                                                                    gVar.f9751a = 16;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            gVar.f9761m = -1;
                                                        }
                                                    } else {
                                                        gVar.f9761m = -1;
                                                    }
                                                } else {
                                                    gVar.f9761m = -1;
                                                }
                                            } else {
                                                gVar.f9761m = -1;
                                            }
                                            d = 0.0d;
                                        } else {
                                            if (cJ15 == 'n') {
                                                i19 = i79 + 1;
                                                if (gVar.j(i79) == 'u') {
                                                    i20 = i79 + 2;
                                                    if (gVar.j(i19) == 'l') {
                                                        i21 = i79 + 3;
                                                        if (gVar.j(i20) == 'l') {
                                                            gVar.f9761m = 5;
                                                            i22 = i79 + 4;
                                                            cJ3 = gVar.j(i21);
                                                            if (z16) {
                                                                cJ3 = gVar.j(i22);
                                                                i22 = i79 + 5;
                                                            }
                                                            while (true) {
                                                                if (cJ3 == ',') {
                                                                    if (cJ3 == ']') {
                                                                        if (v1.e.L(cJ3)) {
                                                                            gVar.f9761m = -1;
                                                                            break;
                                                                        }
                                                                        char cJ18 = gVar.j(i22);
                                                                        i22++;
                                                                        cJ3 = cJ18;
                                                                    } else {
                                                                        gVar.f9754e = i22;
                                                                        gVar.d = gVar.j(i22);
                                                                        gVar.f9761m = 5;
                                                                        gVar.f9751a = 15;
                                                                        break;
                                                                    }
                                                                } else {
                                                                    gVar.f9754e = i22;
                                                                    gVar.d = gVar.j(i22);
                                                                    gVar.f9761m = 5;
                                                                    gVar.f9751a = 16;
                                                                    break;
                                                                }
                                                            }
                                                        } else {
                                                            gVar.f9761m = -1;
                                                        }
                                                    } else {
                                                        gVar.f9761m = -1;
                                                    }
                                                } else {
                                                    gVar.f9761m = -1;
                                                }
                                            } else {
                                                gVar.f9761m = -1;
                                            }
                                            d = 0.0d;
                                        }
                                        lVar2.d(objC, Double.valueOf(d));
                                    } else if (cls == Date.class && gVar.d == '1') {
                                        lVar2.d(objC, new Date(gVar.D0(c14)));
                                    } else if (cls == BigDecimal.class) {
                                        gVar.f9761m = 0;
                                        char cJ19 = gVar.j(gVar.f9754e);
                                        boolean z18 = cJ19 == '\"';
                                        if (z18) {
                                            cJ19 = gVar.j(gVar.f9754e + 1);
                                            i12 = 2;
                                        } else {
                                            i12 = 1;
                                        }
                                        if (cJ19 == '-') {
                                            cJ19 = gVar.j(gVar.f9754e + i12);
                                            i12++;
                                        }
                                        char c22 = '0';
                                        if (cJ19 < '0' || cJ19 > '9') {
                                            i11 = 0;
                                            if (cJ19 == 'n' && gVar.j(gVar.f9754e + i12) == 'u' && gVar.j(gVar.f9754e + i12 + 1) == 'l') {
                                                i43 = 2;
                                                if (gVar.j(gVar.f9754e + i12 + 2) == 'l') {
                                                    gVar.f9761m = 5;
                                                    int i85 = i12 + 4;
                                                    char cJ20 = gVar.j(gVar.f9754e + i12 + 3);
                                                    if (z18) {
                                                        c5 = '\"';
                                                        if (cJ20 == '\"') {
                                                            cJ20 = gVar.j(gVar.f9754e + i85);
                                                            i85 = i12 + 5;
                                                        }
                                                    } else {
                                                        c5 = '\"';
                                                    }
                                                    c10 = ',';
                                                    while (true) {
                                                        if (cJ20 != ',') {
                                                            if (cJ20 != '}') {
                                                                if (!v1.e.L(cJ20)) {
                                                                    i10 = -1;
                                                                    gVar.f9761m = -1;
                                                                    break;
                                                                }
                                                                cJ20 = gVar.j(gVar.f9754e + i85);
                                                                i85++;
                                                            } else {
                                                                int i86 = gVar.f9754e + i85;
                                                                gVar.f9754e = i86;
                                                                gVar.d = gVar.j(i86);
                                                                gVar.f9761m = 5;
                                                                gVar.f9751a = 13;
                                                            }
                                                        } else {
                                                            int i87 = gVar.f9754e + i85;
                                                            gVar.f9754e = i87;
                                                            gVar.d = gVar.j(i87);
                                                            gVar.f9761m = 5;
                                                            gVar.f9751a = 16;
                                                        }
                                                        i10 = -1;
                                                        break;
                                                    }
                                                } else {
                                                    i10 = -1;
                                                    c5 = '\"';
                                                    c10 = ',';
                                                }
                                                bigDecimal = null;
                                            } else {
                                                i10 = -1;
                                                c5 = '\"';
                                                c10 = ',';
                                                i43 = 2;
                                            }
                                            gVar.f9761m = i10;
                                            bigDecimal = null;
                                        } else {
                                            while (true) {
                                                i13 = i12 + 1;
                                                cJ = gVar.j(gVar.f9754e + i12);
                                                if (cJ < '0' || cJ > '9') {
                                                    break;
                                                }
                                                i12 = i13;
                                            }
                                            if (cJ == '.') {
                                                int i88 = i12 + 2;
                                                char cJ21 = gVar.j(gVar.f9754e + i13);
                                                if (cJ21 < '0' || cJ21 > '9') {
                                                    i18 = -1;
                                                    gVar.f9761m = -1;
                                                } else {
                                                    while (true) {
                                                        i13 = i88 + 1;
                                                        cJ = gVar.j(gVar.f9754e + i88);
                                                        if (cJ < c22 || cJ > '9') {
                                                            break;
                                                        }
                                                        i88 = i13;
                                                        c22 = '0';
                                                    }
                                                    if (cJ != 'e' || cJ == 'E') {
                                                        i14 = i13 + 1;
                                                        cJ = gVar.j(gVar.f9754e + i13);
                                                        if (cJ != '+' || cJ == '-') {
                                                            i13 += 2;
                                                            cJ = gVar.j(gVar.f9754e + i14);
                                                        } else {
                                                            i13 = i14;
                                                        }
                                                        while (cJ >= '0' && cJ <= '9') {
                                                            cJ = gVar.j(gVar.f9754e + i13);
                                                            i13++;
                                                        }
                                                    }
                                                    if (z18) {
                                                        i15 = gVar.f9754e;
                                                        iA = a0.c.A(i15, i13, i15, 1);
                                                    } else if (cJ != '\"') {
                                                        i18 = -1;
                                                        gVar.f9761m = -1;
                                                    } else {
                                                        int i89 = i13 + 1;
                                                        cJ = gVar.j(gVar.f9754e + i13);
                                                        int i90 = gVar.f9754e;
                                                        i15 = i90 + 1;
                                                        iA = a0.c.A(i90, i89, i15, 2);
                                                        i13 = i89;
                                                    }
                                                    if (iA <= 65535) {
                                                        throw new s1.d("decimal overflow");
                                                    }
                                                    char[] cArrU0 = gVar.u0(i15, iA);
                                                    i11 = 0;
                                                    BigDecimal bigDecimal2 = new BigDecimal(cArrU0, 0, cArrU0.length, MathContext.UNLIMITED);
                                                    if (cJ == ',') {
                                                        int i91 = gVar.f9754e + i13;
                                                        gVar.f9754e = i91;
                                                        gVar.d = gVar.j(i91);
                                                        gVar.f9761m = 3;
                                                        gVar.f9751a = 16;
                                                    } else {
                                                        if (cJ == ']') {
                                                            i17 = i13 + 1;
                                                            cJ2 = gVar.j(gVar.f9754e + i13);
                                                            if (cJ2 == ',') {
                                                                gVar.f9751a = 16;
                                                                int i92 = gVar.f9754e + i17;
                                                                gVar.f9754e = i92;
                                                                gVar.d = gVar.j(i92);
                                                            } else if (cJ2 == ']') {
                                                                gVar.f9751a = 15;
                                                                int i93 = gVar.f9754e + i17;
                                                                gVar.f9754e = i93;
                                                                gVar.d = gVar.j(i93);
                                                            } else if (cJ2 == '}') {
                                                                gVar.f9751a = 13;
                                                                int i94 = gVar.f9754e + i17;
                                                                gVar.f9754e = i94;
                                                                gVar.d = gVar.j(i94);
                                                            } else if (cJ2 == 26) {
                                                                gVar.f9751a = 20;
                                                                gVar.f9754e += i13;
                                                                gVar.d = (char) 26;
                                                            } else {
                                                                i16 = -1;
                                                                gVar.f9761m = -1;
                                                            }
                                                            gVar.f9761m = 4;
                                                        } else {
                                                            i16 = -1;
                                                            gVar.f9761m = -1;
                                                        }
                                                        i10 = i16;
                                                        c5 = '\"';
                                                        c10 = ',';
                                                        bigDecimal = null;
                                                    }
                                                    bigDecimal = bigDecimal2;
                                                    i10 = -1;
                                                    c5 = '\"';
                                                    c10 = ',';
                                                }
                                                i10 = i18;
                                                c5 = '\"';
                                                c10 = ',';
                                                bigDecimal = null;
                                                i11 = 0;
                                            } else {
                                                if (cJ != 'e') {
                                                    i14 = i13 + 1;
                                                    cJ = gVar.j(gVar.f9754e + i13);
                                                    if (cJ != '+') {
                                                        i13 += 2;
                                                        cJ = gVar.j(gVar.f9754e + i14);
                                                    } else {
                                                        i13 += 2;
                                                        cJ = gVar.j(gVar.f9754e + i14);
                                                    }
                                                    while (cJ >= '0') {
                                                        cJ = gVar.j(gVar.f9754e + i13);
                                                        i13++;
                                                    }
                                                } else {
                                                    i14 = i13 + 1;
                                                    cJ = gVar.j(gVar.f9754e + i13);
                                                    if (cJ != '+') {
                                                        i13 += 2;
                                                        cJ = gVar.j(gVar.f9754e + i14);
                                                    } else {
                                                        i13 += 2;
                                                        cJ = gVar.j(gVar.f9754e + i14);
                                                    }
                                                    while (cJ >= '0') {
                                                        cJ = gVar.j(gVar.f9754e + i13);
                                                        i13++;
                                                    }
                                                }
                                                if (z18) {
                                                    i15 = gVar.f9754e;
                                                    iA = a0.c.A(i15, i13, i15, 1);
                                                } else if (cJ != '\"') {
                                                    i18 = -1;
                                                    gVar.f9761m = -1;
                                                    i10 = i18;
                                                    c5 = '\"';
                                                    c10 = ',';
                                                    bigDecimal = null;
                                                    i11 = 0;
                                                } else {
                                                    int i810 = i13 + 1;
                                                    cJ = gVar.j(gVar.f9754e + i13);
                                                    int i95 = gVar.f9754e;
                                                    i15 = i95 + 1;
                                                    iA = a0.c.A(i95, i810, i15, 2);
                                                    i13 = i810;
                                                }
                                                if (iA <= 65535) {
                                                    throw new s1.d("decimal overflow");
                                                }
                                                char[] cArrU1 = gVar.u0(i15, iA);
                                                i11 = 0;
                                                BigDecimal bigDecimal3 = new BigDecimal(cArrU1, 0, cArrU1.length, MathContext.UNLIMITED);
                                                if (cJ == ',') {
                                                    int i96 = gVar.f9754e + i13;
                                                    gVar.f9754e = i96;
                                                    gVar.d = gVar.j(i96);
                                                    gVar.f9761m = 3;
                                                    gVar.f9751a = 16;
                                                } else {
                                                    if (cJ == ']') {
                                                        i17 = i13 + 1;
                                                        cJ2 = gVar.j(gVar.f9754e + i13);
                                                        if (cJ2 == ',') {
                                                            gVar.f9751a = 16;
                                                            int i97 = gVar.f9754e + i17;
                                                            gVar.f9754e = i97;
                                                            gVar.d = gVar.j(i97);
                                                        } else if (cJ2 == ']') {
                                                            gVar.f9751a = 15;
                                                            int i98 = gVar.f9754e + i17;
                                                            gVar.f9754e = i98;
                                                            gVar.d = gVar.j(i98);
                                                        } else if (cJ2 == '}') {
                                                            gVar.f9751a = 13;
                                                            int i99 = gVar.f9754e + i17;
                                                            gVar.f9754e = i99;
                                                            gVar.d = gVar.j(i99);
                                                        } else if (cJ2 == 26) {
                                                            gVar.f9751a = 20;
                                                            gVar.f9754e += i13;
                                                            gVar.d = (char) 26;
                                                        } else {
                                                            i16 = -1;
                                                            gVar.f9761m = -1;
                                                        }
                                                        gVar.f9761m = 4;
                                                    } else {
                                                        i16 = -1;
                                                        gVar.f9761m = -1;
                                                    }
                                                    i10 = i16;
                                                    c5 = '\"';
                                                    c10 = ',';
                                                    bigDecimal = null;
                                                }
                                                bigDecimal = bigDecimal3;
                                                i10 = -1;
                                                c5 = '\"';
                                                c10 = ',';
                                            }
                                            i43 = 2;
                                        }
                                        lVar2.d(objC, bigDecimal);
                                        bVar2 = bVar;
                                    } else {
                                        i10 = -1;
                                        c5 = '\"';
                                        c10 = ',';
                                        i11 = 0;
                                        i43 = 2;
                                        gVar.Q(14);
                                        b2.d dVar = lVar2.f9906a;
                                        bVar2 = bVar;
                                        lVar2.d(objC, bVar2.M(dVar.f2441a, dVar.f2445f));
                                        int i100 = gVar.f9751a;
                                        if (i100 == 15) {
                                            break;
                                        }
                                        c12 = ']';
                                        if (i100 != (c14 != ']' ? 16 : 15)) {
                                            throw new s1.d("syntax error");
                                        }
                                    }
                                }
                                bVar2 = bVar;
                                i10 = -1;
                                c5 = '\"';
                                c10 = ',';
                                c12 = ']';
                                i11 = 0;
                                i43 = 2;
                            }
                            i42 = i7 + 1;
                            int i101 = i11;
                            c13 = c5;
                            bVar3 = bVar2;
                            i37 = i101;
                            i35 = i10;
                            c11 = c10;
                            i36 = i43;
                            lVarArr2 = lVarArr;
                            lVar = lVar;
                        }
                    }
                }
                bVar2 = bVar3;
                lVar = lVar;
                i7 = i42;
                i10 = -1;
                c5 = '\"';
                c10 = ',';
                c12 = ']';
                i11 = 0;
                i42 = i7 + 1;
                int i102 = i11;
                c13 = c5;
                bVar3 = bVar2;
                i37 = i102;
                i35 = i10;
                c11 = c10;
                i36 = i43;
                lVarArr2 = lVarArr;
                lVar = lVar;
            }
            c12 = ']';
            i42 = i7 + 1;
            int i103 = i11;
            c13 = c5;
            bVar3 = bVar2;
            i37 = i103;
            i35 = i10;
            c11 = c10;
            i36 = i43;
            lVarArr2 = lVarArr;
            lVar = lVar;
        }
        gVar.Q(16);
        return objC;
    }

    public final l g(String str, int[] iArr) {
        l lVar;
        if (str == null) {
            return null;
        }
        HashMap map = this.f9913g;
        if (map != null && (lVar = (l) map.get(str)) != null) {
            return lVar;
        }
        l[] lVarArr = this.f9909b;
        int length = lVarArr.length - 1;
        int i7 = 0;
        while (i7 <= length) {
            int i10 = (i7 + length) >>> 1;
            int iCompareTo = lVarArr[i10].f9906a.f2441a.compareTo(str);
            if (iCompareTo < 0) {
                i7 = i10 + 1;
            } else {
                if (iCompareTo <= 0) {
                    if (i(i10, iArr)) {
                        return null;
                    }
                    return lVarArr[i10];
                }
                length = i10 - 1;
            }
        }
        HashMap map2 = this.f9912f;
        if (map2 != null) {
            return (l) map2.get(str);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:111:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:118:0x0217  */
    /* JADX WARN: Code duplicated, block: B:121:0x021e  */
    /* JADX WARN: Code duplicated, block: B:124:0x0224 A[LOOP:3: B:119:0x021b->B:124:0x0224, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:134:0x0241  */
    /* JADX WARN: Code duplicated, block: B:137:0x024e  */
    /* JADX WARN: Code duplicated, block: B:158:0x0227 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x0222 A[EDGE_INSN: B:159:0x0222->B:123:0x0222 BREAK  A[LOOP:3: B:119:0x021b->B:124:0x0224], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x012a  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x013a  */
    /* JADX WARN: Instruction removed from duplicated block: B:116:0x01f7, please report this as an issue */
    /* JADX WARN: Type inference failed for: r17v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    public final boolean j(v1.b bVar, String str, Object obj, Type type, HashMap map, int[] iArr) {
        l lVar;
        v1.l lVar2;
        boolean z10;
        l lVar3;
        ?? r17;
        l[] lVarArr;
        int i7;
        int[] iArr2;
        int i10;
        int i11;
        b2.d dVar;
        Type type2;
        v1.l lVar4;
        String str2;
        v1.g gVar = bVar.f9718e;
        int i12 = v1.c.DisableFieldSmartMatch.f9748a;
        int i13 = v1.c.InitStringFieldAsEmpty.f9748a;
        boolean zJ = gVar.J(i12);
        b2.i iVar = this.d;
        l lVarG = (zJ || (i12 & iVar.j) != 0) ? g(str, null) : (gVar.J(i13) || (iVar.j & i13) != 0) ? l(str, null) : l(str, iArr);
        int i14 = v1.c.SupportNonPublicField.f9748a;
        v1.l lVar5 = bVar.f9716b;
        Class cls = this.f9910c;
        if (lVarG == null && (gVar.J(i14) || (i14 & iVar.j) != 0)) {
            if (this.f9911e == null) {
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(1, 0.75f, 1);
                Class superclass = cls;
                while (superclass != null && superclass != Object.class) {
                    Field[] declaredFields = superclass.getDeclaredFields();
                    int length = declaredFields.length;
                    int i15 = 0;
                    while (i15 < length) {
                        l lVar6 = lVarG;
                        Field field = declaredFields[i15];
                        v1.l lVar7 = lVar5;
                        String name = field.getName();
                        Class cls2 = superclass;
                        if (g(name, null) == null) {
                            int modifiers = field.getModifiers();
                            if ((modifiers & 16) == 0 && (modifiers & 8) == 0) {
                                t1.b bVar2 = (t1.b) b2.q.y(field);
                                if (bVar2 != null) {
                                    String strName = bVar2.name();
                                    if (!"".equals(strName)) {
                                        str2 = strName;
                                    }
                                    concurrentHashMap.put(str2, field);
                                }
                                str2 = name;
                                concurrentHashMap.put(str2, field);
                            }
                        }
                        i15++;
                        lVarG = lVar6;
                        lVar5 = lVar7;
                        superclass = cls2;
                    }
                    superclass = superclass.getSuperclass();
                }
                lVar = lVarG;
                lVar4 = lVar5;
                this.f9911e = concurrentHashMap;
            } else {
                lVar = lVarG;
                lVar4 = lVar5;
            }
            Object obj2 = this.f9911e.get(str);
            if (obj2 == null) {
                lVar2 = lVar4;
                z10 = true;
            } else if (obj2 instanceof l) {
                lVar3 = (l) obj2;
                cls = cls;
                lVar2 = lVar4;
                r17 = 1;
            } else {
                Field field2 = (Field) obj2;
                field2.setAccessible(true);
                r17 = 1;
                cls = cls;
                lVar2 = lVar4;
                f fVar = new f(cls, new b2.d(str, field2.getDeclaringClass(), field2.getType(), field2.getGenericType(), field2, 0, 0, 0));
                this.f9911e.put(str, fVar);
                lVar3 = fVar;
            }
            lVarArr = this.f9909b;
            if (lVar3 == null) {
                i7 = 0;
                while (true) {
                    if (i7 < lVarArr.length) {
                        i7 = -1;
                        break;
                    }
                    if (lVarArr[i7] == lVar3) {
                        break;
                    }
                    i7++;
                }
                if (i7 == -1 && iArr != null && str.startsWith("_")) {
                    iArr2 = iArr;
                    if (i(i7, iArr2)) {
                        bVar.L();
                        return false;
                    }
                } else {
                    iArr2 = iArr;
                }
                lVar3.b();
                gVar.R();
                lVar3.c(bVar, obj, type, map);
                if (iArr2 != null) {
                    int i16 = i7 / 32;
                    iArr2[i16] = iArr2[i16] | (r17 << (i7 % 32));
                }
            } else {
                if (gVar.J(v1.c.IgnoreNotMatch.f9748a)) {
                    throw new s1.d("setter not found, class " + cls.getName() + ", property " + str);
                }
                i11 = -1;
                for (i10 = 0; i10 < lVarArr.length; i10++) {
                    l lVar8 = lVarArr[i10];
                    dVar = lVar8.f9906a;
                    if (!dVar.f2454p && (lVar8 instanceof f)) {
                        Field field3 = dVar.f2443c;
                        if (field3 != null) {
                            r rVarF = ((f) lVar8).f(lVar2);
                            boolean z11 = rVarF instanceof m;
                            Type type3 = dVar.f2445f;
                            if (z11) {
                                l lVarG2 = ((m) rVarF).g(str, null);
                                if (lVarG2 != null) {
                                    try {
                                        Object objC = field3.get(obj);
                                        if (objC == null) {
                                            objC = ((m) rVarF).c(bVar, type3);
                                            lVar8.d(obj, objC);
                                        }
                                        gVar.R();
                                        type2 = type;
                                        lVarG2.c(bVar, objC, type2, map);
                                        i11 = i10;
                                    } catch (Exception e10) {
                                        throw new s1.d("parse unwrapped field error.", e10);
                                    }
                                } else {
                                    type2 = type;
                                }
                            } else if (rVarF instanceof p) {
                                p pVar = (p) rVarF;
                                try {
                                    Map mapF = (Map) field3.get(obj);
                                    if (mapF == null) {
                                        pVar.getClass();
                                        mapF = p.f(type3, s1.a.f8773g);
                                        lVar8.d(obj, mapF);
                                    }
                                    gVar.R();
                                    mapF.put(str, bVar.I(str));
                                    i11 = i10;
                                } catch (Exception e11) {
                                    throw new s1.d("parse unwrapped field error.", e11);
                                }
                            } else {
                                continue;
                            }
                        } else {
                            Method method = dVar.f2442b;
                            if (method.getParameterTypes().length == 2) {
                                gVar.R();
                                try {
                                    method.invoke(obj, str, bVar.I(str));
                                    i11 = i10;
                                } catch (Exception e12) {
                                    throw new s1.d("parse unwrapped field error.", e12);
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                if (i11 != -1) {
                    bVar.L();
                    return false;
                }
                if (iArr != null) {
                    int i17 = i11 / 32;
                    iArr[i17] = iArr[i17] | (r17 << (i11 % 32));
                    return r17;
                }
            }
            return r17;
        }
        lVar = lVarG;
        lVar2 = lVar5;
        z10 = true;
        lVar3 = lVar;
        r17 = z10;
        lVarArr = this.f9909b;
        if (lVar3 == null) {
            i7 = 0;
            while (true) {
                if (i7 < lVarArr.length) {
                    i7 = -1;
                    break;
                }
                if (lVarArr[i7] == lVar3) {
                    break;
                    break;
                }
                i7++;
            }
            if (i7 == -1) {
                iArr2 = iArr;
            } else {
                iArr2 = iArr;
            }
            lVar3.b();
            gVar.R();
            lVar3.c(bVar, obj, type, map);
            if (iArr2 != null) {
                int i18 = i7 / 32;
                iArr2[i18] = iArr2[i18] | (r17 << (i7 % 32));
            }
        } else {
            if (gVar.J(v1.c.IgnoreNotMatch.f9748a)) {
                throw new s1.d("setter not found, class " + cls.getName() + ", property " + str);
            }
            i11 = -1;
            while (i10 < lVarArr.length) {
                l lVar9 = lVarArr[i10];
                dVar = lVar9.f9906a;
                if (!dVar.f2454p) {
                }
            }
            if (i11 != -1) {
                bVar.L();
                return false;
            }
            if (iArr != null) {
                int i19 = i11 / 32;
                iArr[i19] = iArr[i19] | (r17 << (i11 % 32));
                return r17;
            }
        }
        return r17;
    }

    public final l l(String str, int[] iArr) {
        boolean zStartsWith;
        if (str == null) {
            return null;
        }
        l lVarG = g(str, iArr);
        if (lVarG == null) {
            long[] jArr = this.f9914h;
            l[] lVarArr = this.f9909b;
            if (jArr == null) {
                long[] jArr2 = new long[lVarArr.length];
                for (int i7 = 0; i7 < lVarArr.length; i7++) {
                    jArr2[i7] = lVarArr[i7].f9906a.f2457s;
                }
                Arrays.sort(jArr2);
                this.f9914h = jArr2;
            }
            int iBinarySearch = Arrays.binarySearch(this.f9914h, b2.q.u(str));
            if (iBinarySearch < 0) {
                iBinarySearch = Arrays.binarySearch(this.f9914h, b2.q.t(str));
            }
            if (iBinarySearch < 0) {
                zStartsWith = str.startsWith("is");
                if (zStartsWith) {
                    iBinarySearch = Arrays.binarySearch(this.f9914h, b2.q.t(str.substring(2)));
                }
            } else {
                zStartsWith = false;
            }
            if (iBinarySearch >= 0) {
                if (this.f9915i == null) {
                    short[] sArr = new short[this.f9914h.length];
                    Arrays.fill(sArr, (short) -1);
                    for (int i10 = 0; i10 < lVarArr.length; i10++) {
                        int iBinarySearch2 = Arrays.binarySearch(this.f9914h, lVarArr[i10].f9906a.f2457s);
                        if (iBinarySearch2 >= 0) {
                            sArr[iBinarySearch2] = (short) i10;
                        }
                    }
                    this.f9915i = sArr;
                }
                short s9 = this.f9915i[iBinarySearch];
                if (s9 != -1 && !i(s9, iArr)) {
                    lVarG = lVarArr[s9];
                }
            }
            if (lVarG != null) {
                b2.d dVar = lVarG.f9906a;
                if ((dVar.j & v1.c.DisableFieldSmartMatch.f9748a) != 0) {
                    return null;
                }
                if (zStartsWith) {
                    Class cls = Boolean.TYPE;
                    Class cls2 = dVar.f2444e;
                    if (cls2 != cls && cls2 != Boolean.class) {
                        return null;
                    }
                }
            }
        }
        return lVarG;
    }

    public m(v1.l lVar, b2.i iVar) {
        l fVar;
        Class clsDeserializeUsing;
        Class cls = iVar.f2475a;
        this.f9910c = cls;
        this.d = iVar;
        b2.d[] dVarArr = iVar.f2482i;
        this.f9909b = new l[dVarArr.length];
        int length = dVarArr.length;
        HashMap map = null;
        for (int i7 = 0; i7 < length; i7++) {
            b2.d dVar = dVarArr[i7];
            lVar.getClass();
            Class cls2 = dVar.f2444e;
            t1.b bVarC = dVar.c();
            if (((bVarC == null || (clsDeserializeUsing = bVarC.deserializeUsing()) == Void.class) ? null : clsDeserializeUsing) == null && (cls2 == List.class || cls2 == ArrayList.class)) {
                fVar = new c(cls, dVar);
            } else {
                fVar = new f(cls, dVar);
            }
            this.f9909b[i7] = fVar;
            if (length > 128) {
                if (this.f9913g == null) {
                    this.f9913g = new HashMap();
                }
                this.f9913g.put(dVar.f2441a, fVar);
            }
            for (String str : dVar.f2456r) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put(str, fVar);
            }
        }
        this.f9912f = map;
        b2.d[] dVarArr2 = iVar.f2481h;
        this.f9908a = new l[dVarArr2.length];
        int length2 = dVarArr2.length;
        for (int i10 = 0; i10 < length2; i10++) {
            this.f9908a[i10] = g(dVarArr2[i10].f2441a, null);
        }
    }
}
