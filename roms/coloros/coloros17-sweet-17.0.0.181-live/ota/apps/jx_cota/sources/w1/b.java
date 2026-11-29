package w1;

import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends e {
    @Override // w1.e, w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        return e(bVar, type, obj, null, 0);
    }

    @Override // w1.e
    public final Object e(v1.b bVar, Type type, Object obj, String str, int i7) {
        Object objI;
        Object obj2;
        Object time;
        SimpleDateFormat simpleDateFormat;
        Object obj3;
        SimpleDateFormat simpleDateFormat2;
        v1.g gVar = bVar.f9718e;
        int i10 = gVar.f9751a;
        if (i10 == 2) {
            long jM = gVar.M();
            gVar.Q(16);
            if ("unixtime".equals(str)) {
                jM *= 1000;
            }
            objI = Long.valueOf(jM);
        } else {
            Object obj4 = null;
            if (i10 == 4) {
                String strS0 = gVar.s0();
                if (str != null) {
                    if ("yyyy-MM-dd HH:mm:ss.SSSSSSSSS".equals(str) && (type instanceof Class) && ((Class) type).getName().equals("java.sql.Timestamp")) {
                        return b2.j.a(b2.q.P, strS0);
                    }
                    try {
                        simpleDateFormat = new SimpleDateFormat(str, gVar.f9760l);
                    } catch (IllegalArgumentException e10) {
                        if (str.contains("T")) {
                            try {
                                simpleDateFormat = new SimpleDateFormat(str.replaceAll("T", "'T'"), gVar.f9760l);
                            } catch (IllegalArgumentException unused) {
                                throw e10;
                            }
                        } else {
                            simpleDateFormat = null;
                        }
                    }
                    if (s1.a.f8768a != null) {
                        simpleDateFormat.setTimeZone(gVar.f9759k);
                    }
                    try {
                        obj3 = simpleDateFormat.parse(strS0);
                    } catch (ParseException unused2) {
                        obj3 = null;
                    }
                    if (obj3 == null && s1.a.f8769b == Locale.CHINA) {
                        try {
                            simpleDateFormat2 = new SimpleDateFormat(str, Locale.US);
                        } catch (IllegalArgumentException e11) {
                            simpleDateFormat2 = simpleDateFormat;
                            if (str.contains("T")) {
                                try {
                                    simpleDateFormat2 = new SimpleDateFormat(str.replaceAll("T", "'T'"), gVar.f9760l);
                                } catch (IllegalArgumentException unused3) {
                                    throw e11;
                                }
                            }
                        }
                        simpleDateFormat2.setTimeZone(gVar.f9759k);
                        try {
                            obj3 = simpleDateFormat2.parse(strS0);
                        } catch (ParseException unused4) {
                            obj3 = null;
                        }
                    }
                    if (obj3 != null) {
                        obj4 = obj3;
                    } else if (str.equals("yyyy-MM-dd'T'HH:mm:ss.SSS") && strS0.length() == 19) {
                        try {
                            SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", s1.a.f8769b);
                            simpleDateFormat3.setTimeZone(s1.a.f8768a);
                            obj4 = simpleDateFormat3.parse(strS0);
                        } catch (ParseException unused5) {
                        }
                    }
                }
                if (obj4 == null) {
                    gVar.Q(16);
                    if (gVar.J(v1.c.AllowISO8601DateFormat.f9748a)) {
                        v1.g gVar2 = new v1.g(strS0);
                        if (gVar2.B0(true)) {
                            obj2 = strS0;
                            time = strS0;
                            time = gVar2.j.getTime();
                        }
                        obj2 = strS0;
                        time = strS0;
                        gVar2.close();
                        obj2 = time;
                    }
                    obj2 = strS0;
                    objI = obj2;
                } else {
                    objI = obj4;
                }
            } else if (i10 == 8) {
                gVar.P();
                objI = obj4;
            } else if (i10 == 12) {
                gVar.P();
                if (gVar.f9751a != 4) {
                    throw new s1.d("syntax error");
                }
                if (s1.a.f8770c.equals(gVar.s0())) {
                    gVar.P();
                    bVar.b(17);
                    String strS1 = gVar.s0();
                    bVar.f9716b.getClass();
                    v1.l.a(strS1);
                    bVar.b(4);
                    bVar.b(16);
                }
                gVar.R();
                if (gVar.f9751a != 2) {
                    throw new s1.d("syntax error : ".concat(v1.h.h(gVar.f9751a)));
                }
                long jM2 = gVar.M();
                gVar.P();
                Object objValueOf = Long.valueOf(jM2);
                bVar.b(13);
                objI = objValueOf;
            } else if (bVar.j == 2) {
                bVar.j = 0;
                bVar.b(16);
                if (gVar.f9751a != 4) {
                    throw new s1.d("syntax error");
                }
                if (!"val".equals(gVar.s0())) {
                    throw new s1.d("syntax error");
                }
                gVar.P();
                bVar.b(17);
                Object objI2 = bVar.I(null);
                bVar.b(13);
                objI = objI2;
            } else {
                objI = bVar.I(null);
            }
        }
        return f(bVar, type, objI);
    }

    public abstract Object f(v1.b bVar, Type type, Object obj);
}
