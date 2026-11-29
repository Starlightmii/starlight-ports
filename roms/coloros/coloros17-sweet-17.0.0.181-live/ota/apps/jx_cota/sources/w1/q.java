package w1;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class q implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final q f9937b = new q(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f9938c = new q(1);
    public static final q d = new q(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9939a;

    public /* synthetic */ q(int i7) {
        this.f9939a = i7;
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        long timeInMillis;
        switch (this.f9939a) {
            case 0:
                v1.g gVar = bVar.f9718e;
                int i7 = gVar.f9751a;
                Class cls = Byte.TYPE;
                Class cls2 = Short.TYPE;
                Class cls3 = Double.TYPE;
                if (i7 == 2) {
                    if (type == cls3 || type == Double.class) {
                        String strT = gVar.T();
                        gVar.Q(16);
                        return Double.valueOf(Double.parseDouble(strT));
                    }
                    long jM = gVar.M();
                    gVar.Q(16);
                    if (type == cls2 || type == Short.class) {
                        if (jM > 32767 || jM < -32768) {
                            throw new s1.d(okio.a.j("short overflow : ", jM));
                        }
                        return Short.valueOf((short) jM);
                    }
                    if (type != cls && type != Byte.class) {
                        return (jM < -2147483648L || jM > 2147483647L) ? Long.valueOf(jM) : Integer.valueOf((int) jM);
                    }
                    if (jM > 127 || jM < -128) {
                        throw new s1.d(okio.a.j("short overflow : ", jM));
                    }
                    return Byte.valueOf((byte) jM);
                }
                if (i7 == 3) {
                    if (type == cls3 || type == Double.class) {
                        String strT2 = gVar.T();
                        gVar.Q(16);
                        return Double.valueOf(Double.parseDouble(strT2));
                    }
                    if (type == cls2 || type == Short.class) {
                        BigDecimal bigDecimalO = gVar.o();
                        gVar.Q(16);
                        Pattern pattern = b2.q.f2499a;
                        int iScale = bigDecimalO.scale();
                        return Short.valueOf((iScale < -100 || iScale > 100) ? bigDecimalO.shortValueExact() : bigDecimalO.shortValue());
                    }
                    if (type != cls && type != Byte.class) {
                        BigDecimal bigDecimalO2 = gVar.o();
                        gVar.Q(16);
                        return gVar.J(v1.c.UseBigDecimal.f9748a) ? bigDecimalO2 : Double.valueOf(bigDecimalO2.doubleValue());
                    }
                    BigDecimal bigDecimalO3 = gVar.o();
                    gVar.Q(16);
                    Pattern pattern2 = b2.q.f2499a;
                    int iScale2 = bigDecimalO3.scale();
                    return Byte.valueOf((iScale2 < -100 || iScale2 > 100) ? bigDecimalO3.byteValueExact() : bigDecimalO3.byteValue());
                }
                if (i7 == 18 && "NaN".equals(gVar.s0())) {
                    gVar.P();
                    if (type == Double.class) {
                        return Double.valueOf(Double.NaN);
                    }
                    if (type == Float.class) {
                        return Float.valueOf(Float.NaN);
                    }
                    return null;
                }
                Object objI = bVar.I(null);
                if (objI == null) {
                    return null;
                }
                if (type == cls3 || type == Double.class) {
                    try {
                        return b2.q.k(objI);
                    } catch (Exception e10) {
                        throw new s1.d(okio.a.g(obj, "parseDouble error, field : "), e10);
                    }
                }
                if (type == cls2 || type == Short.class) {
                    try {
                        return b2.q.p(objI);
                    } catch (Exception e11) {
                        throw new s1.d(okio.a.g(obj, "parseShort error, field : "), e11);
                    }
                }
                if (type != cls && type != Byte.class) {
                    return b2.q.e(objI);
                }
                try {
                    return b2.q.h(objI);
                } catch (Exception e12) {
                    throw new s1.d(okio.a.g(obj, "parseByte error, field : "), e12);
                }
            case 1:
                v1.g gVar2 = bVar.f9718e;
                int i10 = gVar2.f9751a;
                if (i10 == 8) {
                    gVar2.P();
                    return null;
                }
                if (i10 != 12 && i10 != 16) {
                    throw new s1.d("syntax error: ".concat(v1.h.h(gVar2.f9751a)));
                }
                String strS0 = null;
                String strS1 = null;
                String strS2 = null;
                int iG = 0;
                while (true) {
                    String strN0 = gVar2.n0(bVar.f9715a);
                    if (strN0 == null) {
                        int i11 = gVar2.f9751a;
                        if (i11 == 13) {
                            gVar2.Q(16);
                        } else if (i11 != 16 || !gVar2.J(v1.c.AllowArbitraryCommas.f9748a)) {
                        }
                        return new StackTraceElement(strS0, strS1, strS2, iG);
                    }
                    gVar2.R();
                    if ("className".equals(strN0)) {
                        int i12 = gVar2.f9751a;
                        if (i12 == 8) {
                            strS0 = null;
                        } else {
                            if (i12 != 4) {
                                throw new s1.d("syntax error");
                            }
                            strS0 = gVar2.s0();
                        }
                    } else if ("methodName".equals(strN0)) {
                        int i13 = gVar2.f9751a;
                        if (i13 == 8) {
                            strS1 = null;
                        } else {
                            if (i13 != 4) {
                                throw new s1.d("syntax error");
                            }
                            strS1 = gVar2.s0();
                        }
                    } else if ("fileName".equals(strN0)) {
                        int i14 = gVar2.f9751a;
                        if (i14 == 8) {
                            strS2 = null;
                        } else {
                            if (i14 != 4) {
                                throw new s1.d("syntax error");
                            }
                            strS2 = gVar2.s0();
                        }
                    } else if ("lineNumber".equals(strN0)) {
                        int i15 = gVar2.f9751a;
                        if (i15 == 8) {
                            iG = 0;
                        } else {
                            if (i15 != 2) {
                                throw new s1.d("syntax error");
                            }
                            iG = gVar2.G();
                        }
                    } else if ("nativeMethod".equals(strN0)) {
                        int i16 = gVar2.f9751a;
                        if (i16 != 8 && i16 != 6 && i16 != 7) {
                            throw new s1.d("syntax error");
                        }
                        gVar2.Q(16);
                    } else if (strN0 == s1.a.f8770c) {
                        int i17 = gVar2.f9751a;
                        if (i17 == 4) {
                            String strS3 = gVar2.s0();
                            if (!strS3.equals("java.lang.StackTraceElement")) {
                                throw new s1.d("syntax error : ".concat(strS3));
                            }
                        } else if (i17 != 8) {
                            throw new s1.d("syntax error");
                        }
                    } else if ("moduleName".equals(strN0)) {
                        int i18 = gVar2.f9751a;
                        if (i18 != 8) {
                            if (i18 != 4) {
                                throw new s1.d("syntax error");
                            }
                            gVar2.s0();
                        }
                    } else if ("moduleVersion".equals(strN0)) {
                        int i19 = gVar2.f9751a;
                        if (i19 != 8) {
                            if (i19 != 4) {
                                throw new s1.d("syntax error");
                            }
                            gVar2.s0();
                        }
                    } else {
                        if (!"classLoaderName".equals(strN0)) {
                            throw new s1.d(okio.a.k("syntax error : ", strN0));
                        }
                        int i20 = gVar2.f9751a;
                        if (i20 != 8) {
                            if (i20 != 4) {
                                throw new s1.d("syntax error");
                            }
                            gVar2.s0();
                        }
                    }
                    if (gVar2.f9751a == 13) {
                        gVar2.Q(16);
                        return new StackTraceElement(strS0, strS1, strS2, iG);
                    }
                }
                break;
            case 2:
                v1.g gVar3 = bVar.f9718e;
                if (gVar3.f9751a == 16) {
                    gVar3.Q(4);
                    if (gVar3.f9751a != 4) {
                        throw new s1.d("syntax error");
                    }
                    gVar3.R();
                    if (gVar3.f9751a != 2) {
                        throw new s1.d("syntax error");
                    }
                    long jM2 = gVar3.M();
                    gVar3.Q(13);
                    if (gVar3.f9751a != 13) {
                        throw new s1.d("syntax error");
                    }
                    gVar3.Q(16);
                    return new Time(jM2);
                }
                Object objI2 = bVar.I(null);
                if (objI2 == null) {
                    return null;
                }
                if (objI2 instanceof Time) {
                    return objI2;
                }
                if (objI2 instanceof BigDecimal) {
                    return new Time(b2.q.a0((BigDecimal) objI2));
                }
                if (objI2 instanceof Number) {
                    return new Time(((Number) objI2).longValue());
                }
                if (!(objI2 instanceof String)) {
                    throw new s1.d("parse error");
                }
                String str = (String) objI2;
                if (str.length() == 0) {
                    return null;
                }
                v1.g gVar4 = new v1.g(str);
                if (gVar4.B0(true)) {
                    timeInMillis = gVar4.j.getTimeInMillis();
                } else {
                    for (int i21 = 0; i21 < str.length(); i21++) {
                        char cCharAt = str.charAt(i21);
                        if (cCharAt < '0' || cCharAt > '9') {
                            gVar4.close();
                            return Time.valueOf(str);
                        }
                    }
                    timeInMillis = Long.parseLong(str);
                }
                gVar4.close();
                return new Time(timeInMillis);
            default:
                v1.g gVar5 = bVar.f9718e;
                v1.m mVar = bVar.f9715a;
                String strP0 = gVar5.p0(mVar);
                gVar5.P();
                int i22 = gVar5.f9751a;
                if (i22 == 25) {
                    String strP1 = gVar5.p0(mVar);
                    strP0 = a0.c.n(strP0, ".") + strP1;
                    gVar5.P();
                    i22 = gVar5.f9751a;
                }
                s1.f fVar = new s1.f(strP0);
                if (i22 != 10) {
                    throw new s1.d("illegal jsonp : " + gVar5.F());
                }
                gVar5.P();
                while (true) {
                    fVar.f8787b.add(bVar.I(null));
                    int i23 = gVar5.f9751a;
                    if (i23 != 16) {
                        if (i23 != 11) {
                            throw new s1.d("illegal jsonp : " + gVar5.F());
                        }
                        gVar5.P();
                        if (gVar5.f9751a == 24) {
                            gVar5.P();
                        }
                        return fVar;
                    }
                    gVar5.P();
                }
                break;
        }
    }

    @Override // w1.r
    public final int d() {
        switch (this.f9939a) {
            case 0:
                return 2;
            case 1:
                return 12;
            case 2:
                return 2;
            default:
                return 0;
        }
    }
}
