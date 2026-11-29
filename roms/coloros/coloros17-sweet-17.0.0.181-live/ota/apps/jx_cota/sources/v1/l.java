package v1;

import b2.q;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.AccessControlException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;
import s1.g0;
import s1.n0;
import w1.n;
import w1.o;
import w1.p;
import w1.r;
import w1.s;
import w1.t;
import w1.x;
import x1.d0;
import x1.u;
import x1.v;
import x1.z;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f9772l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String[] f9773m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f9774n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final boolean f9775o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l f9776p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static boolean f9777q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static boolean f9778r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static boolean f9779s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static boolean f9780t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final r2.b f9781u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.h f9782a = new b2.h(8192);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b2.h f9783b = new b2.h(16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9784c;
    public final m d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w1.a f9785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f9786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long[] f9787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long[] f9788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f9789i;
    public final boolean j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f9790k;

    static {
        String strE = b2.g.e("fastjson.parser.deny.internal");
        String[] strArrSplit = null;
        f9772l = (strE == null || strE.length() <= 0) ? null : strE.split(",");
        String strE2 = b2.g.e("fastjson.parser.deny");
        f9773m = (strE2 == null || strE2.length() <= 0) ? null : strE2.split(",");
        "true".equals(b2.g.e("fastjson.parser.autoTypeSupport"));
        f9775o = "true".equals(b2.g.e("fastjson.parser.safeMode"));
        String strE3 = b2.g.e("fastjson.parser.autoTypeAccept");
        if (strE3 != null && strE3.length() > 0) {
            strArrSplit = strE3.split(",");
        }
        if (strArrSplit == null) {
            strArrSplit = new String[0];
        }
        f9774n = strArrSplit;
        f9776p = new l();
        f9777q = false;
        f9778r = false;
        f9779s = false;
        f9780t = false;
        f9781u = new r2.b(28);
    }

    public l() {
        w1.a aVar;
        int i7 = 0;
        new ConcurrentHashMap(16, 0.75f, 1);
        this.f9784c = !b2.c.f2440a;
        this.d = new m(0);
        boolean z10 = q.f2500b;
        this.f9789i = new ArrayList();
        this.j = f9775o;
        this.f9787g = new long[]{-9164606388214699518L, -8754006975464705441L, -8720046426850100497L, -8649961213709896794L, -8614556368991373401L, -8382625455832334425L, -8165637398350707645L, -8109300701639721088L, -7966123100503199569L, -7921218830998286408L, -7775351613326101303L, -7768608037458185275L, -7766605818834748097L, -6835437086156813536L, -6316154655839304624L, -6179589609550493385L, -6149130139291498841L, -6149093380703242441L, -6088208984980396913L, -6025144546313590215L, -5939269048541779808L, -5885964883385605994L, -5767141746063564198L, -5764804792063216819L, -5472097725414717105L, -5194641081268104286L, -5076846148177416215L, -4837536971810737970L, -4836620931940850535L, -4733542790109620528L, -4703320437989596122L, -4608341446948126581L, -4537258998789938600L, -4438775680185074100L, -4314457471973557243L, -4150995715611818742L, -4082057040235125754L, -3975378478825053783L, -3967588558552655563L, -3935185854875733362L, -3750763034362895579L, -3319207949486691020L, -3077205613010077203L, -3053747177772160511L, -2995060141064716555L, -2825378362173150292L, -2533039401923731906L, -2439930098895578154L, -2378990704010641148L, -2364987994247679115L, -2262244760619952081L, -2192804397019347313L, -2095516571388852610L, -1872417015366588117L, -1800035667138631116L, -1650485814983027158L, -1589194880214235129L, -1363634950764737555L, -965955008570215305L, -905177026366752536L, -831789045734283466L, -803541446955902575L, -731978084025273882L, -666475508176557463L, -582813228520337988L, -254670111376247151L, -219577392946377768L, -190281065685395680L, -26639035867733124L, -9822483067882491L, 4750336058574309L, 33238344207745342L, 156405680656087946L, 218512992947536312L, 313864100207897507L, 386461436234701831L, 744602970950881621L, 823641066473609950L, 860052378298585747L, 1073634739308289776L, 1153291637701043748L, 1203232727967308606L, 1214780596910349029L, 1268707909007641340L, 1459860845934817624L, 1502845958873959152L, 1534439610567445754L, 1698504441317515818L, 1818089308493370394L, 2078113382421334967L, 2164696723069287854L, 2622551729063269307L, 2653453629929770569L, 2660670623866180977L, 2731823439467737506L, 2836431254737891113L, 2930861374593775110L, 3058452313624178956L, 3085473968517218653L, 3089451460101527857L, 3114862868117605599L, 3129395579983849527L, 3256258368248066264L, 3452379460455804429L, 3547627781654598988L, 3637939656440441093L, 3688179072722109200L, 3718352661124136681L, 3730752432285826863L, 3740226159580918099L, 3794316665763266033L, 3977090344859527316L, 4000049462512838776L, 4046190361520671643L, 4147696707147271408L, 4193204392725694463L, 4215053018660518963L, 4241163808635564644L, 4254584350247334433L, 4319304524795015394L, 4814658433570175913L, 4841947709850912914L, 4904007817188630457L, 5100336081510080343L, 5120543992130540564L, 5274044858141538265L, 5347909877633654828L, 5450448828334921485L, 5474268165959054640L, 5545425291794704408L, 5596129856135573697L, 5688200883751798389L, 5751393439502795295L, 5916409771425455946L, 5944107969236155580L, 6007332606592876737L, 6090377589998869205L, 6280357960959217660L, 6456855723474196908L, 6511035576063254270L, 6534946468240507089L, 6584624952928234050L, 6734240326434096246L, 6742705432718011780L, 6800727078373023163L, 6854854816081053523L, 7045245923763966215L, 7123326897294507060L, 7164889056054194741L, 7179336928365889465L, 7240293012336844478L, 7347653049056829645L, 7375862386996623731L, 7442624256860549330L, 7617522210483516279L, 7658177784286215602L, 8055461369741094911L, 8064026652676081192L, 8389032537095247355L, 8409640769019589119L, 8488266005336625107L, 8537233257283452655L, 8711531061028787095L, 8735538376409180149L, 8838294710098435315L, 8861402923078831179L, 9140390920032557669L, 9140416208800006522L, 9144212112462101475L};
        String[] strArr = f9774n;
        long[] jArr = new long[strArr.length];
        for (int i10 = 0; i10 < strArr.length; i10++) {
            jArr[i10] = q.s(strArr[i10]);
        }
        Arrays.sort(jArr);
        this.f9788h = jArr;
        this.f9790k = new j(i7, this);
        if (b2.c.f2440a) {
            aVar = null;
        } else {
            try {
                aVar = new w1.a(new b2.b());
            } catch (ExceptionInInitializerError | NoClassDefFoundError | AccessControlException unused) {
                aVar = null;
            }
        }
        this.f9785e = aVar;
        if (aVar == null) {
            this.f9784c = false;
        }
        d0 d0Var = d0.f10261b;
        b2.h hVar = this.f9782a;
        hVar.b(d0Var, SimpleDateFormat.class);
        x1.m mVar = x1.m.f10304b;
        hVar.b(mVar, Calendar.class);
        hVar.b(mVar, XMLGregorianCalendar.class);
        p pVar = p.f9936a;
        hVar.b(pVar, s1.e.class);
        x1.f fVar = x1.f.f10268f;
        hVar.b(fVar, s1.b.class);
        hVar.b(pVar, Map.class);
        hVar.b(pVar, HashMap.class);
        hVar.b(pVar, LinkedHashMap.class);
        hVar.b(pVar, TreeMap.class);
        hVar.b(pVar, ConcurrentMap.class);
        hVar.b(pVar, ConcurrentHashMap.class);
        hVar.b(fVar, Collection.class);
        hVar.b(fVar, List.class);
        hVar.b(fVar, ArrayList.class);
        n nVar = n.f9916a;
        hVar.b(nVar, Object.class);
        x1.f fVar2 = x1.f.f10272k;
        hVar.b(fVar2, String.class);
        hVar.b(fVar2, StringBuffer.class);
        hVar.b(fVar2, StringBuilder.class);
        x1.f fVar3 = x1.f.f10267e;
        hVar.b(fVar3, Character.TYPE);
        hVar.b(fVar3, Character.class);
        w1.q qVar = w1.q.f9937b;
        hVar.b(qVar, Byte.TYPE);
        hVar.b(qVar, Byte.class);
        hVar.b(qVar, Short.TYPE);
        hVar.b(qVar, Short.class);
        x1.f fVar4 = x1.f.f10269g;
        hVar.b(fVar4, Integer.TYPE);
        hVar.b(fVar4, Integer.class);
        x1.f fVar5 = x1.f.f10270h;
        hVar.b(fVar5, Long.TYPE);
        hVar.b(fVar5, Long.class);
        hVar.b(x1.l.f10303c, BigInteger.class);
        hVar.b(x1.k.f10288c, BigDecimal.class);
        u uVar = u.f10371b;
        hVar.b(uVar, Float.TYPE);
        hVar.b(uVar, Float.class);
        hVar.b(qVar, Double.TYPE);
        hVar.b(qVar, Double.class);
        x1.f fVar6 = x1.f.f10266c;
        hVar.b(fVar6, Boolean.TYPE);
        hVar.b(fVar6, Boolean.class);
        hVar.b(d0Var, Class.class);
        hVar.b(new x1.n(), char[].class);
        hVar.b(fVar6, AtomicBoolean.class);
        hVar.b(fVar4, AtomicInteger.class);
        hVar.b(fVar5, AtomicLong.class);
        x1.f fVar7 = x1.f.j;
        hVar.b(fVar7, AtomicReference.class);
        hVar.b(fVar7, WeakReference.class);
        hVar.b(fVar7, SoftReference.class);
        hVar.b(d0Var, UUID.class);
        hVar.b(d0Var, TimeZone.class);
        hVar.b(d0Var, Locale.class);
        hVar.b(d0Var, Currency.class);
        hVar.b(d0Var, Inet4Address.class);
        hVar.b(d0Var, Inet6Address.class);
        hVar.b(d0Var, InetSocketAddress.class);
        hVar.b(d0Var, File.class);
        hVar.b(d0Var, URI.class);
        hVar.b(d0Var, URL.class);
        hVar.b(d0Var, Pattern.class);
        hVar.b(d0Var, Charset.class);
        hVar.b(d0Var, g0.class);
        hVar.b(qVar, Number.class);
        x1.f fVar8 = x1.f.f10265b;
        hVar.b(fVar8, AtomicIntegerArray.class);
        hVar.b(fVar8, AtomicLongArray.class);
        hVar.b(w1.q.f9938c, StackTraceElement.class);
        hVar.b(nVar, Serializable.class);
        hVar.b(nVar, Cloneable.class);
        hVar.b(nVar, Comparable.class);
        hVar.b(nVar, Closeable.class);
        hVar.b(new w1.q(3), s1.f.class);
        j jVar = this.f9790k;
        if (b2.j.f2490a) {
            try {
                jVar.call();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
        String[] strArr2 = f9773m;
        if (strArr2 != null) {
            for (String str : strArr2) {
                if (str != null && str.length() != 0) {
                    long jS = q.s(str);
                    if (Arrays.binarySearch(this.f9787g, jS) < 0) {
                        long[] jArr2 = this.f9787g;
                        int length = jArr2.length;
                        long[] jArr3 = new long[length + 1];
                        jArr3[length] = jS;
                        System.arraycopy(jArr2, 0, jArr3, 0, jArr2.length);
                        Arrays.sort(jArr3);
                        this.f9787g = jArr3;
                    }
                }
            }
        }
        String[] strArr3 = f9772l;
        if (strArr3 != null) {
            for (String str2 : strArr3) {
                if (str2 != null && str2.length() != 0) {
                    long jS2 = q.s(str2);
                    long[] jArr4 = this.f9786f;
                    if (jArr4 == null) {
                        this.f9786f = new long[]{jS2};
                    } else if (Arrays.binarySearch(jArr4, jS2) < 0) {
                        long[] jArr5 = this.f9786f;
                        int length2 = jArr5.length;
                        long[] jArr6 = new long[length2 + 1];
                        jArr6[length2] = jS2;
                        System.arraycopy(jArr5, 0, jArr6, 0, jArr5.length);
                        Arrays.sort(jArr6);
                        this.f9786f = jArr6;
                    }
                }
            }
        }
        for (String str3 : strArr) {
            if (str3 != null && str3.length() != 0) {
                long jS3 = q.s(str3);
                if (Arrays.binarySearch(this.f9788h, jS3) < 0) {
                    long[] jArr7 = this.f9788h;
                    int length3 = jArr7.length;
                    long[] jArr8 = new long[length3 + 1];
                    jArr8[length3] = jS3;
                    System.arraycopy(jArr7, 0, jArr8, 0, jArr7.length);
                    Arrays.sort(jArr8);
                    this.f9788h = jArr8;
                }
            }
        }
    }

    public static void a(String str) {
        if (str != null) {
            throw new s1.d("safeMode not support autoType : ".concat(str));
        }
    }

    public static Method e(Class cls, Class cls2) {
        for (Method method : cls.getMethods()) {
            if (Modifier.isStatic(method.getModifiers()) && method.getReturnType() == cls2 && method.getParameterTypes().length == 1 && ((t1.a) method.getAnnotation(t1.a.class)) != null) {
                return method;
            }
        }
        return null;
    }

    public static Field f(String str, HashMap map) {
        Field field = (Field) map.get(str);
        if (field == null) {
            field = (Field) map.get("_" + str);
        }
        if (field == null) {
            field = (Field) map.get("m_" + str);
        }
        if (field == null) {
            char cCharAt = str.charAt(0);
            if (cCharAt >= 'a' && cCharAt <= 'z') {
                char[] charArray = str.toCharArray();
                charArray[0] = (char) (charArray[0] - ' ');
                field = (Field) map.get(new String(charArray));
            }
            if (str.length() > 2) {
                char cCharAt2 = str.charAt(1);
                if (cCharAt >= 'a' && cCharAt <= 'z' && cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                    for (Map.Entry entry : map.entrySet()) {
                        if (str.equalsIgnoreCase((String) entry.getKey())) {
                            return (Field) entry.getValue();
                        }
                    }
                }
            }
        }
        return field;
    }

    public static boolean g(Class cls) {
        boolean z10 = cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls.isEnum();
        Boolean boolValueOf = Boolean.valueOf(z10);
        if (!z10) {
            boolValueOf = (Boolean) b2.j.a(f9781u, cls);
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public static void h(Class cls, HashMap map) {
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (cls.getSuperclass() == null || cls.getSuperclass() == Object.class) {
            return;
        }
        h(cls.getSuperclass(), map);
    }

    public final r b(Type type) {
        Type typeB = s1.a.b(type);
        if (typeB == null) {
            return (r) this.f9782a.a(type);
        }
        b2.h hVar = (b2.h) this.f9783b.a(type);
        if (hVar == null) {
            return null;
        }
        return (r) hVar.a(typeB);
    }

    public final r c(Type type) {
        r rVarB = b(type);
        if (rVarB != null) {
            return rVarB;
        }
        if (type instanceof Class) {
            return d(type, (Class) type);
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            return rawType instanceof Class ? d(type, (Class) rawType) : c(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return c(upperBounds[0]);
            }
        }
        return n.f9916a;
    }

    /* JADX WARN: Code duplicated, block: B:250:0x0375  */
    public final r d(Type type, Class cls) {
        r mVar;
        r mVar2;
        t1.b bVarC;
        r rVar;
        Class clsMappingTo;
        Type type2 = type;
        r rVarB = b(type);
        if (rVarB == null && (type2 instanceof b2.k)) {
            rVarB = b(n0.a((b2.k) type2));
        }
        if (rVarB != null) {
            return rVarB;
        }
        if (type2 == null) {
            type2 = cls;
        }
        r rVarB2 = b(type2);
        if (rVarB2 != null) {
            return rVarB2;
        }
        t1.d dVar = (t1.d) q.w(cls, t1.d.class);
        if (dVar != null && (clsMappingTo = dVar.mappingTo()) != Void.class) {
            return d(clsMappingTo, clsMappingTo);
        }
        if ((type2 instanceof WildcardType) || (type2 instanceof TypeVariable) || (type2 instanceof ParameterizedType)) {
            rVarB2 = b(cls);
        }
        if (rVarB2 != null) {
            return rVarB2;
        }
        Iterator it = this.f9789i.iterator();
        if (it.hasNext()) {
            throw okio.a.e(it);
        }
        String strReplace = cls.getName().replace('$', '.');
        if (strReplace.startsWith("java.awt.") && x1.h.i(cls) && !f9777q) {
            String[] strArr = {"java.awt.Point", "java.awt.Font", "java.awt.Rectangle", "java.awt.Color"};
            int i7 = 0;
            while (true) {
                rVar = x1.h.f10274a;
                if (i7 >= 4) {
                    break;
                }
                try {
                    String str = strArr[i7];
                    if (str.equals(strReplace)) {
                        i(Class.forName(str), rVar);
                        return rVar;
                    }
                    i7++;
                } catch (Throwable unused) {
                    f9777q = true;
                }
            }
            rVarB2 = rVar;
        }
        if (!f9778r) {
            try {
                if (strReplace.startsWith("java.time.")) {
                    String[] strArr2 = {"java.time.LocalDateTime", "java.time.LocalDate", "java.time.LocalTime", "java.time.ZonedDateTime", "java.time.OffsetDateTime", "java.time.OffsetTime", "java.time.ZoneOffset", "java.time.ZoneRegion", "java.time.ZoneId", "java.time.Period", "java.time.Duration", "java.time.Instant"};
                    for (int i10 = 0; i10 < 12; i10++) {
                        String str2 = strArr2[i10];
                        if (str2.equals(strReplace)) {
                            Type cls2 = Class.forName(str2);
                            r rVar2 = o.f9917a;
                            i(cls2, rVar2);
                            return rVar2;
                        }
                    }
                } else if (strReplace.startsWith("java.util.Optional")) {
                    String[] strArr3 = {"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"};
                    for (int i11 = 0; i11 < 4; i11++) {
                        String str3 = strArr3[i11];
                        if (str3.equals(strReplace)) {
                            Type cls3 = Class.forName(str3);
                            r rVar3 = s.f9940a;
                            i(cls3, rVar3);
                            return rVar3;
                        }
                    }
                }
            } catch (Throwable unused2) {
                f9778r = true;
            }
        }
        if (!f9779s) {
            try {
                if (strReplace.startsWith("org.joda.time.")) {
                    String[] strArr4 = {"org.joda.time.DateTime", "org.joda.time.LocalDate", "org.joda.time.LocalDateTime", "org.joda.time.LocalTime", "org.joda.time.Instant", "org.joda.time.Period", "org.joda.time.Duration", "org.joda.time.DateTimeZone", "org.joda.time.format.DateTimeFormatter"};
                    for (int i12 = 0; i12 < 9; i12++) {
                        String str4 = strArr4[i12];
                        if (str4.equals(strReplace)) {
                            Type cls4 = Class.forName(str4);
                            rVarB2 = z.f10385a;
                            i(cls4, rVarB2);
                            return rVarB2;
                        }
                    }
                }
            } catch (Throwable unused3) {
                f9779s = true;
            }
        }
        if (!f9780t && strReplace.startsWith("com.google.common.collect.")) {
            try {
                String[] strArr5 = {"com.google.common.collect.HashMultimap", "com.google.common.collect.LinkedListMultimap", "com.google.common.collect.LinkedHashMultimap", "com.google.common.collect.ArrayListMultimap", "com.google.common.collect.TreeMultimap"};
                for (int i13 = 0; i13 < 5; i13++) {
                    String str5 = strArr5[i13];
                    if (str5.equals(strReplace)) {
                        Type cls5 = Class.forName(str5);
                        rVarB2 = v.f10373a;
                        i(cls5, rVarB2);
                        return rVarB2;
                    }
                }
            } catch (ClassNotFoundException unused4) {
                f9780t = true;
            }
        }
        if (strReplace.equals("java.nio.ByteBuffer")) {
            rVarB2 = x1.f.d;
            i(cls, rVarB2);
        }
        if (strReplace.equals("java.nio.file.Path")) {
            rVarB2 = d0.f10261b;
            i(cls, rVarB2);
        }
        if (cls == Map.Entry.class) {
            rVarB2 = d0.f10261b;
            i(cls, rVarB2);
        }
        if (strReplace.equals("org.javamoney.moneta.Money")) {
            rVarB2 = z1.a.f10890a;
            i(cls, rVarB2);
        }
        Method methodE = null;
        try {
            Iterator it2 = b2.n.a(w1.d.class, Thread.currentThread().getContextClassLoader()).iterator();
            if (it2.hasNext()) {
                if (it2.next() == null) {
                    throw null;
                }
                throw new ClassCastException();
            }
            if (rVarB2 == null) {
                rVarB2 = b(type2);
            }
            if (rVarB2 != null) {
                return rVarB2;
            }
            if (cls.isEnum()) {
                Class cls6 = (Class) s1.a.b(cls);
                t1.d dVar2 = (t1.d) q.w(cls6 != null ? cls6 : cls, t1.d.class);
                if (dVar2 != null) {
                    try {
                        r rVar4 = (r) dVar2.deserializer().newInstance();
                        i(cls, rVar4);
                        return rVar4;
                    } catch (Throwable unused5) {
                    }
                }
                if (cls6 != null) {
                    Method methodE2 = e(cls6, cls);
                    if (methodE2 != null) {
                        try {
                            methodE = cls.getMethod(methodE2.getName(), methodE2.getParameterTypes());
                        } catch (Exception unused6) {
                        }
                    }
                } else {
                    methodE = e(cls, cls);
                }
                if (methodE != null) {
                    r gVar = new w1.g(methodE);
                    i(cls, gVar);
                    return gVar;
                }
                mVar = new w1.h(cls);
            } else if (cls.isArray()) {
                mVar = x1.f.f10271i;
            } else {
                r rVar5 = x1.f.f10268f;
                if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class || Collection.class.isAssignableFrom(cls)) {
                    mVar = rVar5;
                } else if (Map.class.isAssignableFrom(cls)) {
                    mVar = p.f9936a;
                } else if (Throwable.class.isAssignableFrom(cls)) {
                    mVar = new x(this, cls, cls);
                } else if (t.class.isAssignableFrom(cls)) {
                    mVar = new w1.u(cls);
                } else if (cls == InetAddress.class) {
                    mVar = d0.f10261b;
                } else {
                    boolean zA = this.f9784c;
                    if (zA) {
                        t1.d dVar3 = (t1.d) q.w(cls, t1.d.class);
                        if (dVar3 != null) {
                            Class clsDeserializer = dVar3.deserializer();
                            if (clsDeserializer != Void.class) {
                                try {
                                    Object objNewInstance = clsDeserializer.newInstance();
                                    if (objNewInstance instanceof r) {
                                        rVar5 = (r) objNewInstance;
                                        mVar = rVar5;
                                    }
                                } catch (Throwable unused7) {
                                }
                            }
                            zA = dVar3.asm() && dVar3.parseFeatures().length == 0;
                        }
                        if (zA) {
                            Class clsE = b2.i.e(cls, dVar3);
                            if (clsE == null) {
                                clsE = cls;
                            }
                            do {
                                if (!Modifier.isPublic(clsE.getModifiers())) {
                                    zA = false;
                                    break;
                                }
                                clsE = clsE.getSuperclass();
                                if (clsE == Object.class) {
                                    break;
                                }
                            } while (clsE != null);
                        }
                    }
                    if (cls.getTypeParameters().length != 0) {
                        zA = false;
                    }
                    w1.a aVar = this.f9785e;
                    if (zA && aVar != null) {
                        ClassLoader parent = aVar.f9896a;
                        parent.getClass();
                        ClassLoader classLoader = cls.getClassLoader();
                        if (classLoader != null) {
                            while (true) {
                                if (parent == null) {
                                    zA = false;
                                    break;
                                }
                                if (parent == classLoader) {
                                    break;
                                }
                                parent = parent.getParent();
                            }
                        }
                    }
                    if (zA) {
                        zA = b2.c.a(cls.getSimpleName());
                    }
                    if (zA) {
                        if (cls.isInterface()) {
                            zA = false;
                        }
                        Pattern pattern = q.f2499a;
                        b2.i iVarB = b2.i.b(type2, cls);
                        b2.d[] dVarArr = iVarB.f2481h;
                        if (zA && dVarArr.length > 200) {
                            zA = false;
                        }
                        if (zA && iVarB.f2477c == null && !cls.isInterface()) {
                            zA = false;
                        }
                        int length = dVarArr.length;
                        int i14 = 0;
                        while (i14 < length) {
                            b2.d dVar4 = dVarArr[i14];
                            if (!dVar4.f2447h) {
                                Class cls7 = dVar4.f2444e;
                                if (Modifier.isPublic(cls7.getModifiers()) && (!cls7.isMemberClass() || Modifier.isStatic(cls7.getModifiers()))) {
                                    Member member = dVar4.f2443c;
                                    Method method = dVar4.f2442b;
                                    if ((method != null ? method : member) == null) {
                                        bVarC = dVar4.c();
                                        if ((bVarC != null || (b2.c.a(bVarC.name()) && bVarC.format().length() == 0 && bVarC.deserializeUsing() == Void.class && bVarC.parseFeatures().length == 0 && !bVarC.unwrapped())) && ((method == null || method.getParameterTypes().length <= 1) && (!cls7.isEnum() || (c(cls7) instanceof w1.h)))) {
                                        }
                                    } else {
                                        if (method != null) {
                                            member = method;
                                        }
                                        if (b2.c.a(member.getName())) {
                                            bVarC = dVar4.c();
                                            i14 = bVarC != null ? i14 + 1 : i14 + 1;
                                        }
                                    }
                                }
                            }
                            zA = false;
                            break;
                        }
                    }
                    if (zA && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
                        zA = false;
                    }
                    if ((zA && q.X(cls)) ? false : zA) {
                        Pattern pattern2 = q.f2499a;
                        b2.i iVarB2 = b2.i.b(type2, cls);
                        try {
                            mVar2 = aVar.m(this, iVarB2);
                        } catch (NoSuchMethodException unused8) {
                            mVar = new w1.m(this, cls, type2);
                        } catch (s1.d unused9) {
                            mVar2 = new w1.m(this, iVarB2);
                        } catch (Exception e10) {
                            throw new s1.d("create asm deserializer error, ".concat(cls.getName()), e10);
                        }
                        mVar = mVar2;
                    } else {
                        mVar = new w1.m(this, cls, type2);
                    }
                }
            }
            i(type2, mVar);
            return mVar;
        } catch (Exception unused10) {
        }
    }

    public final void i(Type type, r rVar) {
        Type typeB = s1.a.b(type);
        if (typeB == null) {
            this.f9782a.b(rVar, type);
            return;
        }
        b2.h hVar = this.f9783b;
        b2.h hVar2 = (b2.h) hVar.a(type);
        if (hVar2 == null) {
            hVar2 = new b2.h(4);
            hVar.b(hVar2, type);
        }
        hVar2.b(rVar, typeB);
    }
}
