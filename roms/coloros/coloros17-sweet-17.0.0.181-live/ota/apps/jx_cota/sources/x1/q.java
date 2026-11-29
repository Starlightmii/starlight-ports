package x1;

import java.io.IOException;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.commons.lang3.time.TimeZones;

/* JADX INFO: loaded from: classes.dex */
public final class q extends w1.b implements f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f10353a = new q();

    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) throws IOException {
        char[] charArray;
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        Class<?> cls = obj.getClass();
        TimeZone timeZone = xVar.f10379o;
        if (cls == Date.class && !n0Var.o(o0.WriteDateUseDateFormat)) {
            long time = ((Date) obj).getTime();
            if ((time + ((long) timeZone.getOffset(time))) % 86400000 == 0 && !o0.a(n0Var.f10318c, i7, o0.WriteClassName)) {
                n0Var.Q(obj.toString());
                return;
            }
        }
        if (cls == Time.class) {
            long time2 = ((Time) obj).getTime();
            if ("unixtime".equals(xVar.i())) {
                n0Var.M(time2 / 1000);
                return;
            } else if ("millis".equals(xVar.i())) {
                n0Var.M(time2);
                return;
            } else if (time2 < 86400000) {
                n0Var.Q(obj.toString());
                return;
            }
        }
        int nanos = cls == Timestamp.class ? ((Timestamp) obj).getNanos() : 0;
        java.util.Date dateJ = obj instanceof java.util.Date ? (java.util.Date) obj : b2.q.j(obj, null);
        if ("unixtime".equals(xVar.i())) {
            n0Var.M(dateJ.getTime() / 1000);
            return;
        }
        if ("millis".equals(xVar.i())) {
            n0Var.M(dateJ.getTime());
            return;
        }
        boolean zO = n0Var.o(o0.WriteDateUseDateFormat);
        Locale locale = xVar.f10380p;
        if (zO) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(s1.a.f8771e, locale);
            simpleDateFormat.setTimeZone(timeZone);
            n0Var.Q(simpleDateFormat.format(dateJ));
            return;
        }
        if (n0Var.o(o0.WriteClassName) && cls != type) {
            if (cls == java.util.Date.class) {
                n0Var.write("new Date(");
                n0Var.M(((java.util.Date) obj).getTime());
                n0Var.write(41);
                return;
            } else {
                n0Var.write(123);
                n0Var.F(s1.a.f8770c);
                xVar.n(cls.getName());
                n0Var.G(',', "val", ((java.util.Date) obj).getTime());
                n0Var.write(125);
                return;
            }
        }
        long time3 = dateJ.getTime();
        if (!n0Var.o(o0.UseISO8601DateFormat)) {
            n0Var.M(time3);
            return;
        }
        int i10 = n0Var.o(o0.UseSingleQuotes) ? 39 : 34;
        n0Var.write(i10);
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        calendar.setTimeInMillis(time3);
        int i11 = calendar.get(1);
        int i12 = calendar.get(2) + 1;
        int i13 = calendar.get(5);
        int i14 = calendar.get(11);
        int i15 = calendar.get(12);
        int i16 = calendar.get(13);
        int i17 = calendar.get(14);
        if (nanos > 0) {
            charArray = "0000-00-00 00:00:00.000000000".toCharArray();
            b2.g.d(charArray, nanos, 29);
            b2.g.d(charArray, i16, 19);
            b2.g.d(charArray, i15, 16);
            b2.g.d(charArray, i14, 13);
            b2.g.d(charArray, i13, 10);
            b2.g.d(charArray, i12, 7);
            b2.g.d(charArray, i11, 4);
        } else if (i17 != 0) {
            char[] charArray2 = "0000-00-00T00:00:00.000".toCharArray();
            b2.g.d(charArray2, i17, 23);
            b2.g.d(charArray2, i16, 19);
            b2.g.d(charArray2, i15, 16);
            b2.g.d(charArray2, i14, 13);
            b2.g.d(charArray2, i13, 10);
            b2.g.d(charArray2, i12, 7);
            b2.g.d(charArray2, i11, 4);
            charArray = charArray2;
        } else if (i16 == 0 && i15 == 0 && i14 == 0) {
            char[] charArray3 = "0000-00-00".toCharArray();
            b2.g.d(charArray3, i13, 10);
            b2.g.d(charArray3, i12, 7);
            b2.g.d(charArray3, i11, 4);
            charArray = charArray3;
        } else {
            charArray = "0000-00-00T00:00:00".toCharArray();
            b2.g.d(charArray, i16, 19);
            b2.g.d(charArray, i15, 16);
            b2.g.d(charArray, i14, 13);
            b2.g.d(charArray, i13, 10);
            b2.g.d(charArray, i12, 7);
            b2.g.d(charArray, i11, 4);
        }
        if (nanos > 0) {
            int i18 = 0;
            while (i18 < 9 && charArray[(charArray.length - i18) - 1] == '0') {
                i18++;
            }
            n0Var.write(charArray, 0, charArray.length - i18);
            n0Var.write(i10);
            return;
        }
        n0Var.write(charArray);
        float offset = calendar.getTimeZone().getOffset(calendar.getTimeInMillis()) / 3600000.0f;
        int i19 = (int) offset;
        if (i19 == 0.0d) {
            n0Var.write(90);
        } else {
            if (i19 > 9) {
                n0Var.write(43);
                n0Var.L(i19);
            } else if (i19 > 0) {
                n0Var.write(43);
                n0Var.write(48);
                n0Var.L(i19);
            } else if (i19 < -9) {
                n0Var.write(45);
                n0Var.L(-i19);
            } else if (i19 < 0) {
                n0Var.write(45);
                n0Var.write(48);
                n0Var.L(-i19);
            }
            n0Var.write(58);
            n0Var.b(String.format("%02d", Integer.valueOf((int) (Math.abs(offset - i19) * 60.0f))));
        }
        n0Var.write(i10);
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }

    @Override // w1.b
    public final Object f(v1.b bVar, Type type, Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof java.util.Date) {
            return obj;
        }
        if (obj instanceof BigDecimal) {
            return new java.util.Date(b2.q.a0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return new java.util.Date(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new s1.d("parse error");
        }
        String strH = (String) obj;
        if (strH.length() == 0) {
            return null;
        }
        if (strH.length() == 23 && strH.endsWith(" 000")) {
            strH = strH.substring(0, 19);
        }
        v1.g gVar = new v1.g(strH);
        try {
            if (gVar.B0(false)) {
                Calendar calendar = gVar.j;
                if (type == Calendar.class) {
                    gVar.close();
                    return calendar;
                }
                java.util.Date time = calendar.getTime();
                gVar.close();
                return time;
            }
            gVar.close();
            String str = bVar.f9717c;
            if (strH.length() == str.length() || ((strH.length() == 22 && str.equals("yyyyMMddHHmmssSSSZ")) || (strH.indexOf(84) != -1 && str.contains("'T'") && strH.length() + 2 == str.length()))) {
                try {
                    return bVar.E().parse(strH);
                } catch (ParseException unused) {
                }
            }
            if (strH.startsWith("/Date(") && strH.endsWith(")/")) {
                strH = okio.a.h(strH, 2, 6);
            }
            if ("0000-00-00".equals(strH) || "0000-00-00T00:00:00".equalsIgnoreCase(strH) || "0001-01-01T00:00:00+08:00".equalsIgnoreCase(strH)) {
                return null;
            }
            int iLastIndexOf = strH.lastIndexOf(124);
            if (iLastIndexOf > 20) {
                TimeZone timeZone = TimeZone.getTimeZone(strH.substring(iLastIndexOf + 1));
                if (!TimeZones.GMT_ID.equals(timeZone.getID())) {
                    v1.g gVar2 = new v1.g(strH.substring(0, iLastIndexOf));
                    try {
                        if (gVar2.B0(false)) {
                            Calendar calendar2 = gVar2.j;
                            calendar2.setTimeZone(timeZone);
                            return type == Calendar.class ? calendar2 : calendar2.getTime();
                        }
                    } finally {
                        gVar2.close();
                    }
                }
            }
            return new java.util.Date(Long.parseLong(strH));
        } catch (Throwable th) {
            gVar.close();
            throw th;
        }
    }
}
