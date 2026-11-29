package w1;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.text.ParseException;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public final class w extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f9947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f9948c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9949a;

    static {
        w wVar = new w();
        wVar.f9949a = false;
        f9947b = wVar;
        w wVar2 = new w();
        wVar2.f9949a = true;
        f9948c = wVar2;
    }

    @Override // w1.r
    public final int d() {
        return 2;
    }

    @Override // w1.b
    public final Object f(v1.b bVar, Type type, Object obj) {
        long timeInMillis;
        long timeInMillis2;
        if (!this.f9949a) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof Date) {
                return new java.sql.Date(((Date) obj).getTime());
            }
            if (obj instanceof BigDecimal) {
                return new java.sql.Date(b2.q.a0((BigDecimal) obj));
            }
            if (obj instanceof Number) {
                return new java.sql.Date(((Number) obj).longValue());
            }
            if (!(obj instanceof String)) {
                throw new s1.d(okio.a.g(obj, "parse error : "));
            }
            String str = (String) obj;
            if (str.length() == 0) {
                return null;
            }
            v1.g gVar = new v1.g(str);
            try {
                if (gVar.B0(true)) {
                    timeInMillis = gVar.j.getTimeInMillis();
                } else {
                    try {
                        java.sql.Date date = new java.sql.Date(bVar.E().parse(str).getTime());
                        gVar.close();
                        return date;
                    } catch (ParseException unused) {
                        timeInMillis = Long.parseLong(str);
                    }
                }
                gVar.close();
                return new java.sql.Date(timeInMillis);
            } catch (Throwable th) {
                gVar.close();
                throw th;
            }
        }
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return new Timestamp(((Date) obj).getTime());
        }
        if (obj instanceof BigDecimal) {
            return new Timestamp(b2.q.a0((BigDecimal) obj));
        }
        if (obj instanceof Number) {
            return new Timestamp(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new s1.d("parse error");
        }
        String str2 = (String) obj;
        if (str2.length() == 0) {
            return null;
        }
        v1.g gVar2 = new v1.g(str2);
        try {
            if (str2.length() > 19 && str2.charAt(4) == '-' && str2.charAt(7) == '-' && str2.charAt(10) == ' ' && str2.charAt(13) == ':' && str2.charAt(16) == ':' && str2.charAt(19) == '.') {
                String str3 = bVar.f9717c;
                if (str3.length() != str2.length() && str3 == s1.a.f8771e) {
                    Timestamp timestampValueOf = Timestamp.valueOf(str2);
                    gVar2.close();
                    return timestampValueOf;
                }
            }
            if (gVar2.B0(false)) {
                timeInMillis2 = gVar2.j.getTimeInMillis();
            } else {
                try {
                    Timestamp timestamp = new Timestamp(bVar.E().parse(str2).getTime());
                    gVar2.close();
                    return timestamp;
                } catch (ParseException unused2) {
                    timeInMillis2 = Long.parseLong(str2);
                }
            }
            gVar2.close();
            return new Timestamp(timeInMillis2);
        } catch (Throwable th2) {
            gVar2.close();
            throw th2;
        }
    }
}
