package w1;

import java.lang.reflect.Type;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.TemporalAccessor;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.internal.connection.RealConnection;
import org.apache.commons.compress.harmony.pack200.PackingOptions;
import x1.f0;
import x1.n0;
import x1.o0;

/* JADX INFO: loaded from: classes.dex */
public final class o extends e implements f0, x1.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f9917a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DateTimeFormatter f9918b = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DateTimeFormatter f9919c = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static final DateTimeFormatter d = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DateTimeFormatter f9920e = DateTimeFormatter.ofPattern("yyyy年M月d日 HH:mm:ss");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DateTimeFormatter f9921f = DateTimeFormatter.ofPattern("yyyy年M月d日 H时m分s秒");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DateTimeFormatter f9922g = DateTimeFormatter.ofPattern("yyyy년M월d일 HH:mm:ss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DateTimeFormatter f9923h = DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm:ss");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DateTimeFormatter f9924i = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
    public static final DateTimeFormatter j = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final DateTimeFormatter f9925k = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DateTimeFormatter f9926l = DateTimeFormatter.ofPattern("yyyyMMdd");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final DateTimeFormatter f9927m = DateTimeFormatter.ofPattern("yyyy/MM/dd");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final DateTimeFormatter f9928n = DateTimeFormatter.ofPattern("yyyy年M月d日");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final DateTimeFormatter f9929o = DateTimeFormatter.ofPattern("yyyy년M월d일");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final DateTimeFormatter f9930p = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final DateTimeFormatter f9931q = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final DateTimeFormatter f9932r = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final DateTimeFormatter f9933s = DateTimeFormatter.ofPattern("dd-MM-yyyy");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final DateTimeFormatter f9934t = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss").withZone(ZoneId.systemDefault());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final DateTimeFormatter f9935u = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss");

    /* JADX WARN: Code duplicated, block: B:17:0x0053  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public static LocalDate f(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 8) {
                dateTimeFormatter = f9926l;
            }
            if (str.length() == 10) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                if (cCharAt == '/' && cCharAt2 == '/') {
                    dateTimeFormatter = f9927m;
                }
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.charAt(1);
                char cCharAt5 = str.charAt(2);
                char cCharAt6 = str.charAt(3);
                char cCharAt7 = str.charAt(5);
                if (cCharAt5 == '/' && cCharAt7 == '/') {
                    int i7 = (cCharAt4 - '0') + ((cCharAt3 - '0') * 10);
                    int i10 = (cCharAt - '0') + ((cCharAt6 - '0') * 10);
                    DateTimeFormatter dateTimeFormatter2 = f9931q;
                    if (i7 > 12) {
                        dateTimeFormatter = dateTimeFormatter2;
                    } else {
                        DateTimeFormatter dateTimeFormatter3 = f9930p;
                        if (i10 > 12) {
                            dateTimeFormatter = dateTimeFormatter3;
                        } else {
                            String country = Locale.getDefault().getCountry();
                            if (country.equals("US")) {
                                dateTimeFormatter = dateTimeFormatter3;
                            } else if (country.equals("BR") || country.equals("AU")) {
                                dateTimeFormatter = dateTimeFormatter2;
                            }
                        }
                    }
                } else if (cCharAt5 == '.' && cCharAt7 == '.') {
                    dateTimeFormatter = f9932r;
                } else if (cCharAt5 == '-' && cCharAt7 == '-') {
                    dateTimeFormatter = f9933s;
                }
            }
            if (str.length() >= 9) {
                char cCharAt8 = str.charAt(4);
                if (cCharAt8 == 24180) {
                    dateTimeFormatter = f9928n;
                } else if (cCharAt8 == 45380) {
                    dateTimeFormatter = f9929o;
                }
            }
            for (int i11 = 0; i11 < str.length(); i11++) {
                char cCharAt9 = str.charAt(i11);
                if (cCharAt9 >= '0' && cCharAt9 <= '9') {
                }
            }
            if (str.length() > 8 && str.length() < 19) {
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(str)), s1.a.f8768a.toZoneId()).toLocalDate();
            }
        }
        return dateTimeFormatter == null ? LocalDate.parse(str) : LocalDate.parse(str, dateTimeFormatter);
    }

    public static void g(n0 n0Var, TemporalAccessor temporalAccessor, String str) {
        Instant instant;
        if ("unixtime".equals(str)) {
            if (temporalAccessor instanceof ChronoZonedDateTime) {
                n0Var.L((int) ((ChronoZonedDateTime) temporalAccessor).toEpochSecond());
                return;
            } else if (temporalAccessor instanceof LocalDateTime) {
                n0Var.L((int) ((LocalDateTime) temporalAccessor).atZone(s1.a.f8768a.toZoneId()).toEpochSecond());
                return;
            }
        }
        if ("millis".equals(str)) {
            if (temporalAccessor instanceof ChronoZonedDateTime) {
                instant = ((ChronoZonedDateTime) temporalAccessor).toInstant();
            } else {
                instant = temporalAccessor instanceof LocalDateTime ? ((LocalDateTime) temporalAccessor).atZone(s1.a.f8768a.toZoneId()).toInstant() : null;
            }
            if (instant != null) {
                n0Var.M(instant.toEpochMilli());
                return;
            }
        }
        n0Var.Q((str == "yyyy-MM-dd'T'HH:mm:ss" ? f9935u : DateTimeFormatter.ofPattern(str)).format(temporalAccessor));
    }

    @Override // x1.f0
    public final void a(x1.x xVar, Object obj, Object obj2, Type type, int i7) {
        n0 n0Var = xVar.j;
        if (obj == null) {
            n0Var.N();
            return;
        }
        if (type == null) {
            type = obj.getClass();
        }
        if (type != LocalDateTime.class) {
            n0Var.Q(obj.toString());
            return;
        }
        o0 o0Var = o0.UseISO8601DateFormat;
        int i10 = o0Var.f10352a;
        LocalDateTime localDateTime = (LocalDateTime) obj;
        String strI = xVar.i();
        if (strI == null) {
            strI = "yyyy-MM-dd'T'HH:mm:ss";
            if ((i10 & i7) == 0) {
                n0 n0Var2 = xVar.j;
                if (!n0Var2.o(o0Var)) {
                    if (n0Var2.o(o0.WriteDateUseDateFormat)) {
                        strI = s1.a.f8771e;
                    } else {
                        int nano = localDateTime.getNano();
                        if (nano != 0) {
                            strI = nano % 1000000 == 0 ? "yyyy-MM-dd'T'HH:mm:ss.SSS" : "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
                        }
                    }
                }
            }
        }
        if (strI != null) {
            g(n0Var, localDateTime, strI);
        } else {
            n0Var.M(localDateTime.atZone(s1.a.f8768a.toZoneId()).toInstant().toEpochMilli());
        }
    }

    @Override // x1.o
    public final void c(x1.x xVar, Object obj, x1.i iVar) {
        g(xVar.j, (TemporalAccessor) obj, (String) iVar.f10277c);
    }

    @Override // w1.r
    public final int d() {
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:184:0x032c  */
    /* JADX WARN: Code duplicated, block: B:203:0x0362  */
    /* JADX WARN: Code duplicated, block: B:215:0x038f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:68:0x011a  */
    @Override // w1.e
    public final Object e(v1.b bVar, Type type, Object obj, String str, int i7) {
        Long lO;
        DateTimeFormatter dateTimeFormatterOfPattern;
        v1.g gVar = bVar.f9718e;
        int i10 = gVar.f9751a;
        if (i10 == 8) {
            gVar.P();
            return null;
        }
        if (i10 != 4) {
            if (i10 != 2) {
                if (i10 != 12) {
                    throw new UnsupportedOperationException();
                }
                s1.e eVarO = bVar.O();
                if (type != Instant.class) {
                    if (type != Duration.class || (lO = b2.q.o(eVarO.get("seconds"))) == null) {
                        return null;
                    }
                    Long lO2 = b2.q.o(eVarO.get("nano"));
                    return Duration.ofSeconds(lO.longValue(), lO2 == null ? 0L : lO2.longValue());
                }
                Object obj2 = eVarO.get("epochSecond");
                Object obj3 = eVarO.get("nano");
                boolean z10 = obj2 instanceof Number;
                if (z10 && (obj3 instanceof Number)) {
                    return Instant.ofEpochSecond(b2.q.Z((Number) obj2), b2.q.Z((Number) obj3));
                }
                if (z10) {
                    return Instant.ofEpochSecond(b2.q.Z((Number) obj2));
                }
                return null;
            }
            long jM = gVar.M();
            gVar.P();
            if ("unixtime".equals(str)) {
                jM *= 1000;
            } else if ("yyyyMMddHHmmss".equals(str)) {
                int i11 = (int) (jM / RealConnection.IDLE_CONNECTION_HEALTHY_NS);
                int i12 = (int) ((jM / 100000000) % 100);
                int i13 = (int) ((jM / PackingOptions.SEGMENT_LIMIT) % 100);
                int i14 = (int) ((jM / com.heytap.mcssdk.constant.a.f5014q) % 100);
                int i15 = (int) ((jM / 100) % 100);
                int i16 = (int) (jM % 100);
                if (type == LocalDateTime.class) {
                    return LocalDateTime.of(i11, i12, i13, i14, i15, i16);
                }
            }
            if (type == LocalDateTime.class) {
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(jM), s1.a.f8768a.toZoneId());
            }
            if (type == LocalDate.class) {
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(jM), s1.a.f8768a.toZoneId()).toLocalDate();
            }
            if (type == LocalTime.class) {
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(jM), s1.a.f8768a.toZoneId()).toLocalTime();
            }
            if (type == ZonedDateTime.class) {
                return ZonedDateTime.ofInstant(Instant.ofEpochMilli(jM), s1.a.f8768a.toZoneId());
            }
            if (type == Instant.class) {
                return Instant.ofEpochMilli(jM);
            }
            throw new UnsupportedOperationException();
        }
        String strS0 = gVar.s0();
        gVar.P();
        DateTimeFormatter dateTimeFormatter = f9918b;
        if (str != null) {
            dateTimeFormatterOfPattern = "yyyy-MM-dd HH:mm:ss".equals(str) ? dateTimeFormatter : DateTimeFormatter.ofPattern(str);
        } else {
            dateTimeFormatterOfPattern = null;
        }
        if ("".equals(strS0)) {
            return null;
        }
        DateTimeFormatter dateTimeFormatter2 = f9922g;
        DateTimeFormatter dateTimeFormatter3 = f9920e;
        DateTimeFormatter dateTimeFormatter4 = f9921f;
        DateTimeFormatter dateTimeFormatter5 = f9925k;
        DateTimeFormatter dateTimeFormatter6 = j;
        DateTimeFormatter dateTimeFormatter7 = f9923h;
        DateTimeFormatter dateTimeFormatter8 = f9924i;
        DateTimeFormatter dateTimeFormatter9 = d;
        char c5 = '0';
        int i17 = 0;
        if (type == LocalDateTime.class) {
            if (strS0.length() == 10 || strS0.length() == 8) {
                return LocalDateTime.of(f(strS0, dateTimeFormatterOfPattern), LocalTime.MIN);
            }
            if (dateTimeFormatterOfPattern == null) {
                if (strS0.length() == 19) {
                    char cCharAt = strS0.charAt(4);
                    char cCharAt2 = strS0.charAt(7);
                    char cCharAt3 = strS0.charAt(10);
                    char cCharAt4 = strS0.charAt(13);
                    char cCharAt5 = strS0.charAt(16);
                    if (cCharAt4 != ':' || cCharAt5 != ':') {
                        dateTimeFormatter = dateTimeFormatterOfPattern;
                    } else if (cCharAt == '-' && cCharAt2 == '-') {
                        if (cCharAt3 == 'T') {
                            dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                        } else if (cCharAt3 != ' ') {
                            dateTimeFormatter = dateTimeFormatterOfPattern;
                        }
                    } else if (cCharAt == '/' && cCharAt2 == '/') {
                        dateTimeFormatter = dateTimeFormatter9;
                    } else {
                        char cCharAt6 = strS0.charAt(0);
                        char cCharAt7 = strS0.charAt(1);
                        char cCharAt8 = strS0.charAt(2);
                        char cCharAt9 = strS0.charAt(3);
                        char cCharAt10 = strS0.charAt(5);
                        if (cCharAt8 == '/' && cCharAt10 == '/') {
                            int i18 = (cCharAt - '0') + ((cCharAt9 - '0') * 10);
                            if ((cCharAt7 - '0') + ((cCharAt6 - '0') * 10) <= 12) {
                                if (i18 <= 12) {
                                    String country = Locale.getDefault().getCountry();
                                    if (!country.equals("US")) {
                                        if (country.equals("BR") || country.equals("AU")) {
                                            dateTimeFormatter = dateTimeFormatter8;
                                        } else {
                                            dateTimeFormatter = dateTimeFormatterOfPattern;
                                        }
                                    }
                                }
                                dateTimeFormatter = dateTimeFormatter7;
                            } else {
                                dateTimeFormatter = dateTimeFormatter8;
                            }
                        } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                            dateTimeFormatter = dateTimeFormatter6;
                        } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                            dateTimeFormatter = dateTimeFormatter5;
                        } else {
                            dateTimeFormatter = dateTimeFormatterOfPattern;
                        }
                    }
                    dateTimeFormatterOfPattern = dateTimeFormatter;
                } else if (strS0.length() == 23) {
                    char cCharAt11 = strS0.charAt(4);
                    char cCharAt12 = strS0.charAt(7);
                    char cCharAt13 = strS0.charAt(10);
                    char cCharAt14 = strS0.charAt(13);
                    char cCharAt15 = strS0.charAt(16);
                    char cCharAt16 = strS0.charAt(19);
                    if (cCharAt14 == ':' && cCharAt15 == ':' && cCharAt11 == '-' && cCharAt12 == '-' && cCharAt13 == ' ' && cCharAt16 == '.') {
                        dateTimeFormatterOfPattern = f9919c;
                    }
                }
                if (strS0.length() >= 17) {
                    char cCharAt17 = strS0.charAt(4);
                    if (cCharAt17 == 24180) {
                        dateTimeFormatterOfPattern = strS0.charAt(strS0.length() + (-1)) == 31186 ? dateTimeFormatter4 : dateTimeFormatter3;
                    } else if (cCharAt17 == 45380) {
                        dateTimeFormatterOfPattern = dateTimeFormatter2;
                    }
                }
            }
            if (dateTimeFormatterOfPattern == null) {
                v1.g gVar2 = new v1.g(strS0);
                if (gVar2.B0(false)) {
                    return LocalDateTime.ofInstant(gVar2.j.toInstant(), ZoneId.systemDefault());
                }
                while (i17 < strS0.length()) {
                    char cCharAt18 = strS0.charAt(i17);
                    if (cCharAt18 >= c5 && cCharAt18 <= '9') {
                        i17++;
                        c5 = '0';
                    }
                }
                if (strS0.length() > 8 && strS0.length() < 19) {
                    return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strS0)), s1.a.f8768a.toZoneId());
                }
            }
            return dateTimeFormatterOfPattern == null ? LocalDateTime.parse(strS0) : LocalDateTime.parse(strS0, dateTimeFormatterOfPattern);
        }
        if (type == LocalDate.class) {
            if (strS0.length() != 23) {
                return f(strS0, dateTimeFormatterOfPattern);
            }
            LocalDateTime localDateTime = LocalDateTime.parse(strS0);
            return LocalDate.of(localDateTime.getYear(), localDateTime.getMonthValue(), localDateTime.getDayOfMonth());
        }
        if (type == LocalTime.class) {
            if (strS0.length() == 23) {
                LocalDateTime localDateTime2 = LocalDateTime.parse(strS0);
                return LocalTime.of(localDateTime2.getHour(), localDateTime2.getMinute(), localDateTime2.getSecond(), localDateTime2.getNano());
            }
            while (i17 < strS0.length()) {
                char cCharAt19 = strS0.charAt(i17);
                if (cCharAt19 < '0' || cCharAt19 > '9') {
                    return LocalTime.parse(strS0);
                }
                i17++;
            }
            if (strS0.length() > 8 && strS0.length() < 19) {
                return LocalDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strS0)), s1.a.f8768a.toZoneId()).toLocalTime();
            }
            return LocalTime.parse(strS0);
        }
        if (type != ZonedDateTime.class) {
            if (type == OffsetDateTime.class) {
                return OffsetDateTime.parse(strS0);
            }
            if (type == OffsetTime.class) {
                return OffsetTime.parse(strS0);
            }
            if (type == ZoneId.class) {
                return ZoneId.of(strS0);
            }
            if (type == Period.class) {
                return Period.parse(strS0);
            }
            if (type == Duration.class) {
                return Duration.parse(strS0);
            }
            if (type != Instant.class) {
                return null;
            }
            while (i17 < strS0.length()) {
                char cCharAt20 = strS0.charAt(i17);
                if (cCharAt20 < '0' || cCharAt20 > '9') {
                    return Instant.parse(strS0);
                }
                i17++;
            }
            if (strS0.length() > 8 && strS0.length() < 19) {
                return Instant.ofEpochMilli(Long.parseLong(strS0));
            }
            return Instant.parse(strS0);
        }
        if (dateTimeFormatterOfPattern == dateTimeFormatter) {
            dateTimeFormatterOfPattern = f9934t;
        }
        if (dateTimeFormatterOfPattern == null && strS0.length() <= 19) {
            v1.g gVar3 = new v1.g(strS0);
            TimeZone timeZone = bVar.f9718e.f9759k;
            gVar3.f9759k = timeZone;
            if (gVar3.B0(false)) {
                return ZonedDateTime.ofInstant(gVar3.j.getTime().toInstant(), timeZone.toZoneId());
            }
        }
        if (dateTimeFormatterOfPattern == null) {
            if (strS0.length() == 19) {
                char cCharAt21 = strS0.charAt(4);
                char cCharAt22 = strS0.charAt(7);
                char cCharAt23 = strS0.charAt(10);
                char cCharAt24 = strS0.charAt(13);
                char cCharAt25 = strS0.charAt(16);
                if (cCharAt24 != ':' || cCharAt25 != ':') {
                    dateTimeFormatter = dateTimeFormatterOfPattern;
                } else if (cCharAt21 == '-' && cCharAt22 == '-') {
                    if (cCharAt23 == 'T') {
                        dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;
                    } else if (cCharAt23 != ' ') {
                        dateTimeFormatter = dateTimeFormatterOfPattern;
                    }
                } else if (cCharAt21 == '/' && cCharAt22 == '/') {
                    dateTimeFormatter = dateTimeFormatter9;
                } else {
                    char cCharAt26 = strS0.charAt(0);
                    char cCharAt27 = strS0.charAt(1);
                    char cCharAt28 = strS0.charAt(2);
                    char cCharAt29 = strS0.charAt(3);
                    char cCharAt30 = strS0.charAt(5);
                    if (cCharAt28 == '/' && cCharAt30 == '/') {
                        int i19 = (cCharAt21 - '0') + ((cCharAt29 - '0') * 10);
                        if ((cCharAt27 - '0') + ((cCharAt26 - '0') * 10) <= 12) {
                            if (i19 <= 12) {
                                String country2 = Locale.getDefault().getCountry();
                                if (!country2.equals("US")) {
                                    if (country2.equals("BR") || country2.equals("AU")) {
                                        dateTimeFormatter = dateTimeFormatter8;
                                    } else {
                                        dateTimeFormatter = dateTimeFormatterOfPattern;
                                    }
                                }
                            }
                            dateTimeFormatter = dateTimeFormatter7;
                        } else {
                            dateTimeFormatter = dateTimeFormatter8;
                        }
                    } else if (cCharAt28 == '.' && cCharAt30 == '.') {
                        dateTimeFormatter = dateTimeFormatter6;
                    } else if (cCharAt28 == '-' && cCharAt30 == '-') {
                        dateTimeFormatter = dateTimeFormatter5;
                    } else {
                        dateTimeFormatter = dateTimeFormatterOfPattern;
                    }
                }
            } else {
                dateTimeFormatter = dateTimeFormatterOfPattern;
            }
            if (strS0.length() < 17) {
                dateTimeFormatter2 = dateTimeFormatter;
            } else {
                char cCharAt31 = strS0.charAt(4);
                if (cCharAt31 == 24180) {
                    dateTimeFormatter2 = strS0.charAt(strS0.length() + (-1)) == 31186 ? dateTimeFormatter4 : dateTimeFormatter3;
                } else if (cCharAt31 != 45380) {
                    dateTimeFormatter2 = dateTimeFormatter;
                }
            }
            while (true) {
                if (i17 >= strS0.length()) {
                    if (strS0.length() <= 8 || strS0.length() >= 19) {
                        break;
                        break;
                    }
                    return ZonedDateTime.ofInstant(Instant.ofEpochMilli(Long.parseLong(strS0)), s1.a.f8768a.toZoneId());
                }
                char cCharAt32 = strS0.charAt(i17);
                if (cCharAt32 < '0' || cCharAt32 > '9') {
                    break;
                }
                i17++;
            }
            dateTimeFormatterOfPattern = dateTimeFormatter2;
        }
        return dateTimeFormatterOfPattern == null ? ZonedDateTime.parse(strS0) : ZonedDateTime.parse(strS0, dateTimeFormatterOfPattern);
    }
}
