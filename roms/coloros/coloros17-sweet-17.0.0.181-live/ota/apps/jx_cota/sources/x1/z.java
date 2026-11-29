package x1;

import java.lang.reflect.Type;
import java.util.Locale;
import java.util.TimeZone;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Duration;
import org.joda.time.Instant;
import org.joda.time.LocalDate;
import org.joda.time.LocalDateTime;
import org.joda.time.LocalTime;
import org.joda.time.Period;
import org.joda.time.ReadablePartial;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes.dex */
public final class z implements f0, o, w1.r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f10385a = new z();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final DateTimeFormatter f10386b = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final DateTimeFormatter f10387c = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss.SSS");
    public static final DateTimeFormatter d = DateTimeFormat.forPattern("yyyy/MM/dd HH:mm:ss");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DateTimeFormatter f10388e = DateTimeFormat.forPattern("yyyy年M月d日 HH:mm:ss");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final DateTimeFormatter f10389f = DateTimeFormat.forPattern("yyyy年M月d日 H时m分s秒");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final DateTimeFormatter f10390g = DateTimeFormat.forPattern("yyyy년M월d일 HH:mm:ss");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final DateTimeFormatter f10391h = DateTimeFormat.forPattern("MM/dd/yyyy HH:mm:ss");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final DateTimeFormatter f10392i = DateTimeFormat.forPattern("dd/MM/yyyy HH:mm:ss");
    public static final DateTimeFormatter j = DateTimeFormat.forPattern("dd.MM.yyyy HH:mm:ss");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final DateTimeFormatter f10393k = DateTimeFormat.forPattern("dd-MM-yyyy HH:mm:ss");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final DateTimeFormatter f10394l = DateTimeFormat.forPattern("yyyyMMdd");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final DateTimeFormatter f10395m = DateTimeFormat.forPattern("yyyy/MM/dd");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final DateTimeFormatter f10396n = DateTimeFormat.forPattern("yyyy年M月d日");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final DateTimeFormatter f10397o = DateTimeFormat.forPattern("yyyy년M월d일");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final DateTimeFormatter f10398p = DateTimeFormat.forPattern("MM/dd/yyyy");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final DateTimeFormatter f10399q = DateTimeFormat.forPattern("dd/MM/yyyy");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final DateTimeFormatter f10400r = DateTimeFormat.forPattern("dd.MM.yyyy");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final DateTimeFormatter f10401s = DateTimeFormat.forPattern("dd-MM-yyyy");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final DateTimeFormatter f10402t = DateTimeFormat.forPattern("yyyy-MM-dd HH:mm:ss").withZone(DateTimeZone.getDefault());

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final DateTimeFormatter f10403u = DateTimeFormat.forPattern("yyyy-MM-dd'T'HH:mm:ss");

    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    public static LocalDateTime f(String str, DateTimeFormatter dateTimeFormatter) {
        DateTimeFormatter dateTimeFormatter2;
        if (dateTimeFormatter == null) {
            if (str.length() == 19) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                char cCharAt3 = str.charAt(10);
                char cCharAt4 = str.charAt(13);
                char cCharAt5 = str.charAt(16);
                if (cCharAt4 != ':' || cCharAt5 != ':') {
                    dateTimeFormatter2 = dateTimeFormatter;
                } else if (cCharAt == '-' && cCharAt2 == '-') {
                    if (cCharAt3 == 'T') {
                        dateTimeFormatter2 = f10403u;
                    } else if (cCharAt3 == ' ') {
                        dateTimeFormatter2 = f10386b;
                    } else {
                        dateTimeFormatter2 = dateTimeFormatter;
                    }
                } else if (cCharAt == '/' && cCharAt2 == '/') {
                    dateTimeFormatter2 = d;
                } else {
                    char cCharAt6 = str.charAt(0);
                    char cCharAt7 = str.charAt(1);
                    char cCharAt8 = str.charAt(2);
                    char cCharAt9 = str.charAt(3);
                    char cCharAt10 = str.charAt(5);
                    if (cCharAt8 == '/' && cCharAt10 == '/') {
                        int i7 = (cCharAt - '0') + ((cCharAt9 - '0') * 10);
                        if ((cCharAt7 - '0') + ((cCharAt6 - '0') * 10) > 12) {
                            dateTimeFormatter2 = f10392i;
                        } else if (i7 > 12) {
                            dateTimeFormatter2 = f10391h;
                        } else {
                            String country = Locale.getDefault().getCountry();
                            if (country.equals("US")) {
                                dateTimeFormatter2 = f10391h;
                            } else if (country.equals("BR") || country.equals("AU")) {
                                dateTimeFormatter2 = f10392i;
                            } else {
                                dateTimeFormatter2 = dateTimeFormatter;
                            }
                        }
                    } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                        dateTimeFormatter2 = j;
                    } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                        dateTimeFormatter2 = f10393k;
                    } else {
                        dateTimeFormatter2 = dateTimeFormatter;
                    }
                }
            } else if (str.length() == 23) {
                char cCharAt11 = str.charAt(4);
                char cCharAt12 = str.charAt(7);
                char cCharAt13 = str.charAt(10);
                char cCharAt14 = str.charAt(13);
                char cCharAt15 = str.charAt(16);
                char cCharAt16 = str.charAt(19);
                if (cCharAt14 == ':' && cCharAt15 == ':' && cCharAt11 == '-' && cCharAt12 == '-' && cCharAt13 == ' ' && cCharAt16 == '.') {
                    dateTimeFormatter2 = f10387c;
                } else {
                    dateTimeFormatter2 = dateTimeFormatter;
                }
            } else {
                dateTimeFormatter2 = dateTimeFormatter;
            }
            if (str.length() >= 17) {
                char cCharAt17 = str.charAt(4);
                if (cCharAt17 == 24180) {
                    dateTimeFormatter2 = str.charAt(str.length() - 1) == 31186 ? f10389f : f10388e;
                } else if (cCharAt17 == 45380) {
                    dateTimeFormatter2 = f10390g;
                }
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt18 = str.charAt(i10);
                if (cCharAt18 >= '0' && cCharAt18 <= '9') {
                }
            }
            if (str.length() > 8 && str.length() < 19) {
                return new LocalDateTime(Long.parseLong(str), DateTimeZone.forTimeZone(s1.a.f8768a));
            }
        } else {
            dateTimeFormatter2 = dateTimeFormatter;
        }
        return dateTimeFormatter2 == null ? LocalDateTime.parse(str) : LocalDateTime.parse(str, dateTimeFormatter2);
    }

    public static LocalDate g(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 8) {
                dateTimeFormatter = f10394l;
            }
            if (str.length() == 10) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                if (cCharAt == '/' && cCharAt2 == '/') {
                    dateTimeFormatter = f10395m;
                }
                char cCharAt3 = str.charAt(0);
                char cCharAt4 = str.charAt(1);
                char cCharAt5 = str.charAt(2);
                char cCharAt6 = str.charAt(3);
                char cCharAt7 = str.charAt(5);
                if (cCharAt5 == '/' && cCharAt7 == '/') {
                    int i7 = (cCharAt - '0') + ((cCharAt6 - '0') * 10);
                    if ((cCharAt4 - '0') + ((cCharAt3 - '0') * 10) > 12) {
                        dateTimeFormatter = f10399q;
                    } else if (i7 > 12) {
                        dateTimeFormatter = f10398p;
                    } else {
                        String country = Locale.getDefault().getCountry();
                        if (country.equals("US")) {
                            dateTimeFormatter = f10398p;
                        } else if (country.equals("BR") || country.equals("AU")) {
                            dateTimeFormatter = f10399q;
                        }
                    }
                } else if (cCharAt5 == '.' && cCharAt7 == '.') {
                    dateTimeFormatter = f10400r;
                } else if (cCharAt5 == '-' && cCharAt7 == '-') {
                    dateTimeFormatter = f10401s;
                }
            }
            if (str.length() >= 9) {
                char cCharAt8 = str.charAt(4);
                if (cCharAt8 == 24180) {
                    dateTimeFormatter = f10396n;
                } else if (cCharAt8 == 45380) {
                    dateTimeFormatter = f10397o;
                }
            }
            for (int i10 = 0; i10 < str.length(); i10++) {
                char cCharAt9 = str.charAt(i10);
                if (cCharAt9 >= '0' && cCharAt9 <= '9') {
                }
            }
            if (str.length() > 8 && str.length() < 19) {
                return new LocalDateTime(Long.parseLong(str), DateTimeZone.forTimeZone(s1.a.f8768a)).toLocalDate();
            }
        }
        return dateTimeFormatter == null ? LocalDate.parse(str) : LocalDate.parse(str, dateTimeFormatter);
    }

    public static DateTime h(String str, DateTimeFormatter dateTimeFormatter) {
        if (dateTimeFormatter == null) {
            if (str.length() == 19) {
                char cCharAt = str.charAt(4);
                char cCharAt2 = str.charAt(7);
                char cCharAt3 = str.charAt(10);
                char cCharAt4 = str.charAt(13);
                char cCharAt5 = str.charAt(16);
                if (cCharAt4 == ':' && cCharAt5 == ':') {
                    if (cCharAt == '-' && cCharAt2 == '-') {
                        if (cCharAt3 == 'T') {
                            dateTimeFormatter = f10403u;
                        } else if (cCharAt3 == ' ') {
                            dateTimeFormatter = f10386b;
                        }
                    } else if (cCharAt == '/' && cCharAt2 == '/') {
                        dateTimeFormatter = d;
                    } else {
                        char cCharAt6 = str.charAt(0);
                        char cCharAt7 = str.charAt(1);
                        char cCharAt8 = str.charAt(2);
                        char cCharAt9 = str.charAt(3);
                        char cCharAt10 = str.charAt(5);
                        if (cCharAt8 == '/' && cCharAt10 == '/') {
                            int i7 = (cCharAt - '0') + ((cCharAt9 - '0') * 10);
                            if ((cCharAt7 - '0') + ((cCharAt6 - '0') * 10) > 12) {
                                dateTimeFormatter = f10392i;
                            } else if (i7 > 12) {
                                dateTimeFormatter = f10391h;
                            } else {
                                String country = Locale.getDefault().getCountry();
                                if (country.equals("US")) {
                                    dateTimeFormatter = f10391h;
                                } else if (country.equals("BR") || country.equals("AU")) {
                                    dateTimeFormatter = f10392i;
                                }
                            }
                        } else if (cCharAt8 == '.' && cCharAt10 == '.') {
                            dateTimeFormatter = j;
                        } else if (cCharAt8 == '-' && cCharAt10 == '-') {
                            dateTimeFormatter = f10393k;
                        }
                    }
                }
            }
            if (str.length() >= 17) {
                char cCharAt11 = str.charAt(4);
                if (cCharAt11 == 24180) {
                    dateTimeFormatter = str.charAt(str.length() - 1) == 31186 ? f10389f : f10388e;
                } else if (cCharAt11 == 45380) {
                    dateTimeFormatter = f10390g;
                }
            }
        }
        return dateTimeFormatter == null ? DateTime.parse(str) : DateTime.parse(str, dateTimeFormatter);
    }

    public static void i(n0 n0Var, ReadablePartial readablePartial, String str) {
        n0Var.Q((str.equals("yyyy-MM-dd'T'HH:mm:ss") ? f10403u : DateTimeFormat.forPattern(str)).print(readablePartial));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0041  */
    @Override // x1.f0
    public final void a(x xVar, Object obj, Object obj2, Type type, int i7) {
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
            if ((i10 & i7) == 0) {
                n0 n0Var2 = xVar.j;
                if (n0Var2.o(o0Var)) {
                    strI = "yyyy-MM-dd'T'HH:mm:ss";
                } else if (n0Var2.o(o0.WriteDateUseDateFormat)) {
                    strI = s1.a.f8771e;
                } else {
                    strI = localDateTime.getMillisOfSecond() == 0 ? "yyyy-MM-dd'T'HH:mm:ss.SSS" : "yyyy-MM-dd'T'HH:mm:ss.SSSSSSSSS";
                }
            } else {
                strI = "yyyy-MM-dd'T'HH:mm:ss";
            }
        }
        if (strI != null) {
            i(n0Var, localDateTime, strI);
        } else {
            n0Var.M(localDateTime.toDateTime(DateTimeZone.forTimeZone(s1.a.f8768a)).toInstant().getMillis());
        }
    }

    @Override // w1.r
    public final Object b(v1.b bVar, Type type, Object obj) {
        return e(bVar, type, obj, null, 0);
    }

    @Override // x1.o
    public final void c(x xVar, Object obj, i iVar) {
        i(xVar.j, (ReadablePartial) obj, (String) iVar.f10277c);
    }

    @Override // w1.r
    public final int d() {
        return 4;
    }

    public final Object e(v1.b bVar, Type type, Object obj, String str, int i7) {
        v1.g gVar = bVar.f9718e;
        int i10 = gVar.f9751a;
        if (i10 == 8) {
            gVar.P();
            return null;
        }
        if (i10 == 4) {
            String strS0 = gVar.s0();
            gVar.P();
            if (!"".equals(strS0)) {
                if (type == LocalDateTime.class) {
                    return (strS0.length() == 10 || strS0.length() == 8) ? g(strS0, null).toLocalDateTime(LocalTime.MIDNIGHT) : f(strS0, null);
                }
                if (type == LocalDate.class) {
                    return strS0.length() == 23 ? LocalDateTime.parse(strS0).toLocalDate() : g(strS0, null);
                }
                if (type == LocalTime.class) {
                    return strS0.length() == 23 ? LocalDateTime.parse(strS0).toLocalTime() : LocalTime.parse(strS0);
                }
                if (type == DateTime.class) {
                    return h(strS0, f10386b == null ? f10402t : null);
                }
                if (type == DateTimeZone.class) {
                    return DateTimeZone.forID(strS0);
                }
                if (type == Period.class) {
                    return Period.parse(strS0);
                }
                if (type == Duration.class) {
                    return Duration.parse(strS0);
                }
                if (type == Instant.class) {
                    for (int i11 = 0; i11 < strS0.length(); i11++) {
                        char cCharAt = strS0.charAt(i11);
                        if (cCharAt < '0' || cCharAt > '9') {
                            return Instant.parse(strS0);
                        }
                    }
                    if (strS0.length() > 8 && strS0.length() < 19) {
                        return new Instant(Long.parseLong(strS0));
                    }
                    return Instant.parse(strS0);
                }
                if (type == DateTimeFormatter.class) {
                    return DateTimeFormat.forPattern(strS0);
                }
            }
        } else {
            if (i10 == 2) {
                long jM = gVar.M();
                gVar.P();
                TimeZone timeZone = s1.a.f8768a;
                if (timeZone == null) {
                    timeZone = TimeZone.getDefault();
                }
                if (type == DateTime.class) {
                    return new DateTime(jM, DateTimeZone.forTimeZone(timeZone));
                }
                LocalDateTime localDateTime = new LocalDateTime(jM, DateTimeZone.forTimeZone(timeZone));
                if (type == LocalDateTime.class) {
                    return localDateTime;
                }
                if (type == LocalDate.class) {
                    return localDateTime.toLocalDate();
                }
                if (type == LocalTime.class) {
                    return localDateTime.toLocalTime();
                }
                if (type == Instant.class) {
                    return new Instant(jM);
                }
                throw new UnsupportedOperationException();
            }
            if (i10 != 12) {
                throw new UnsupportedOperationException();
            }
            s1.e eVarO = bVar.O();
            if (type == Instant.class) {
                Object obj2 = eVarO.get("epochSecond");
                if (obj2 instanceof Number) {
                    return Instant.ofEpochSecond(b2.q.Z((Number) obj2));
                }
                Object obj3 = eVarO.get("millis");
                if (obj3 instanceof Number) {
                    return Instant.ofEpochMilli(b2.q.Z((Number) obj3));
                }
            }
        }
        return null;
    }
}
