package x1;

import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.file.Path;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;
import org.apache.commons.io.IOUtils;
import org.w3c.dom.Node;

/* JADX INFO: loaded from: classes.dex */
public final class k0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final k0 f10289h = new k0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static boolean f10290i = false;
    public static boolean j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static boolean f10291k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f10292l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static boolean f10293m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static boolean f10294n = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f10296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f10297c = s1.a.f8770c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long[] f10299f = {4165360493669296979L, 4446674157046724083L};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f10300g = new ArrayList();
    public final b2.h d = new b2.h(8192);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b2.h f10298e = new b2.h(16);

    public k0() {
        this.f10295a = !b2.c.f2440a;
        try {
            if (this.f10295a) {
                this.f10296b = new b();
            }
        } catch (Throwable unused) {
            this.f10295a = false;
        }
        f(Boolean.class, f.f10266c);
        f(Character.class, f.f10267e);
        f fVar = f.f10269g;
        f(Byte.class, fVar);
        f(Short.class, fVar);
        f(Integer.class, fVar);
        f(Long.class, f.f10270h);
        f(Float.class, u.f10371b);
        f(Double.class, r.f10354b);
        f(BigDecimal.class, k.f10288c);
        f(BigInteger.class, l.f10303c);
        f(String.class, f.f10272k);
        c cVar = c.f10254o;
        f(byte[].class, cVar);
        f(short[].class, cVar);
        f(int[].class, cVar);
        f(long[].class, cVar);
        f(float[].class, cVar);
        f(double[].class, cVar);
        f(boolean[].class, cVar);
        f(char[].class, cVar);
        f(Object[].class, f.f10271i);
        d0 d0Var = d0.f10261b;
        f(Class.class, d0Var);
        f(SimpleDateFormat.class, d0Var);
        f(Currency.class, new d0());
        f(TimeZone.class, d0Var);
        f(InetAddress.class, d0Var);
        f(Inet4Address.class, d0Var);
        f(Inet6Address.class, d0Var);
        f(InetSocketAddress.class, d0Var);
        f(File.class, d0Var);
        c cVar2 = c.f10248h;
        f(Appendable.class, cVar2);
        f(StringBuffer.class, cVar2);
        f(StringBuilder.class, cVar2);
        c cVar3 = c.f10255p;
        f(Charset.class, cVar3);
        f(Pattern.class, cVar3);
        f(Locale.class, cVar3);
        f(URI.class, cVar3);
        f(URL.class, cVar3);
        f(UUID.class, cVar3);
        f fVar2 = f.f10265b;
        f(AtomicBoolean.class, fVar2);
        f(AtomicInteger.class, fVar2);
        f(AtomicLong.class, fVar2);
        f fVar3 = f.j;
        f(AtomicReference.class, fVar3);
        f(AtomicIntegerArray.class, fVar2);
        f(AtomicLongArray.class, fVar2);
        f(WeakReference.class, fVar3);
        f(SoftReference.class, fVar3);
        f(LinkedList.class, f.f10268f);
    }

    public static Member d(Class cls) {
        Field field = null;
        for (Method method : cls.getMethods()) {
            if (method.getReturnType() != Void.class && ((t1.b) method.getAnnotation(t1.b.class)) != null) {
                if (field != null) {
                    return null;
                }
                field = method;
            }
        }
        for (Field field2 : cls.getFields()) {
            if (((t1.b) field2.getAnnotation(t1.b.class)) != null) {
                if (field != null) {
                    return null;
                }
                field = field2;
            }
        }
        return field;
    }

    /* JADX WARN: Code duplicated, block: B:167:0x0812  */
    /* JADX WARN: Code duplicated, block: B:169:0x093e  */
    /* JADX WARN: Code duplicated, block: B:185:0x0a93  */
    /* JADX WARN: Code duplicated, block: B:188:0x0abe  */
    /* JADX WARN: Code duplicated, block: B:189:0x0ac6  */
    /* JADX WARN: Code duplicated, block: B:191:0x0ad6  */
    /* JADX WARN: Code duplicated, block: B:194:0x0b00  */
    public final y a(j0 j0Var) {
        String str;
        String str2;
        String str3;
        String str4;
        Class cls;
        Class<String> cls2;
        boolean z10;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        b bVar;
        String str10;
        String str11;
        String str12;
        String str13;
        boolean z11;
        y yVar;
        String str14;
        boolean z12;
        boolean z13;
        String str15;
        String str16;
        String str17;
        String str18;
        Class<String> cls3;
        String str19;
        int i7;
        int i10;
        Type type;
        Class<String> cls4;
        String str20;
        String str21;
        u1.c cVar;
        Class<String> cls5;
        u1.c cVar2;
        u1.c cVar3;
        u1.c cVar4;
        boolean z14;
        boolean z15;
        u1.c cVar5;
        int i11;
        int i12;
        String str22;
        String str23;
        int i13;
        String str24;
        String str25;
        String str26;
        boolean z16;
        boolean z17;
        int i14;
        int i15;
        int i16;
        int i17;
        Class<String> cls6;
        Method method;
        b bVar2 = this.f10296b;
        bVar2.getClass();
        Class cls7 = (Class) j0Var.f10282b;
        if (cls7.isPrimitive()) {
            throw new s1.d("unsupportd class ".concat(cls7.getName()));
        }
        t1.d dVar = (t1.d) b2.q.w(cls7, t1.d.class);
        b2.d[] dVarArr = (b2.d[]) j0Var.f10284e;
        int length = dVarArr.length;
        int i18 = 0;
        while (true) {
            if (i18 < length) {
                b2.d dVar2 = dVarArr[i18];
                if (dVar2.f2443c == null && (method = dVar2.f2442b) != null && method.getDeclaringClass().isInterface()) {
                    yVar = new y(j0Var);
                    break;
                }
                i18++;
            } else {
                b2.d[] dVarArr2 = (b2.d[]) j0Var.f10285f;
                boolean z18 = dVarArr2 == dVarArr;
                if (dVarArr2.length > 256) {
                    yVar = new y(j0Var);
                    break;
                }
                int length2 = dVarArr2.length;
                int i19 = 0;
                while (true) {
                    if (i19 >= length2) {
                        String str27 = "ASMSerializer_" + bVar2.f10242b.incrementAndGet() + "_" + cls7.getSimpleName();
                        Package r5 = b.class.getPackage();
                        if (r5 != null) {
                            String name = r5.getName();
                            str2 = name + "." + str27;
                            str = name.replace('.', IOUtils.DIR_SEPARATOR_UNIX) + "/" + str27;
                        } else {
                            str = str27;
                            str2 = str;
                        }
                        u1.a aVar = new u1.a();
                        aVar.g(str, b.f10239h, new String[]{b.d});
                        int length3 = dVarArr2.length;
                        int i20 = 0;
                        while (true) {
                            str3 = "Ljava/lang/reflect/Type;";
                            str4 = "_asm_fieldType";
                            cls = cls7;
                            cls2 = String.class;
                            if (i20 >= length3) {
                                break;
                            }
                            int i21 = length3;
                            b2.d dVar3 = dVarArr2[i20];
                            if (!dVar3.f2444e.isPrimitive() && (cls6 = dVar3.f2444e) != cls2) {
                                StringBuilder sb = new StringBuilder();
                                String str28 = dVar3.f2441a;
                                new com.google.android.material.datepicker.u(aVar, a0.c.q(sb, str28, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
                                if (List.class.isAssignableFrom(cls6)) {
                                    new com.google.android.material.datepicker.u(aVar, a0.c.n(str28, "_asm_list_item_ser_"), b.f10236e);
                                }
                                new com.google.android.material.datepicker.u(aVar, a0.c.n(str28, "_asm_ser_"), b.f10236e);
                            }
                            i20++;
                            cls7 = cls;
                            length3 = i21;
                        }
                        String str29 = "(";
                        StringBuilder sb2 = new StringBuilder("(");
                        Class cls8 = List.class;
                        sb2.append(b2.c.b(j0.class));
                        sb2.append(")V");
                        boolean z19 = z18;
                        u1.e eVar = new u1.e(aVar, "<init>", sb2.toString(), null);
                        eVar.i(25, 0);
                        eVar.i(25, 1);
                        String str30 = "(" + b2.c.b(j0.class) + ")V";
                        String str31 = b.f10239h;
                        eVar.g(183, str31, "<init>", str30);
                        int i22 = 0;
                        while (i22 < dVarArr2.length) {
                            b2.d dVar4 = dVarArr2[i22];
                            if (dVar4.f2444e.isPrimitive() || dVar4.f2444e == cls2) {
                                i17 = i22;
                                str29 = str29;
                            } else {
                                eVar.i(25, 0);
                                Method method2 = dVar4.f2442b;
                                if (method2 != null) {
                                    eVar.f(u1.f.c(b2.c.b(dVar4.f2446g)));
                                    eVar.f(method2.getName());
                                    i17 = i22;
                                    eVar.g(184, b2.c.f(b2.c.class), "getMethodType", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/reflect/Type;");
                                } else {
                                    i17 = i22;
                                    eVar.i(25, 0);
                                    eVar.f(Integer.valueOf(i17));
                                    eVar.g(183, str31, "getFieldType", "(I)Ljava/lang/reflect/Type;");
                                }
                                eVar.a(181, str, a0.c.q(new StringBuilder(), dVar4.f2441a, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
                            }
                            i22 = i17 + 1;
                            dVarArr2 = dVarArr2;
                            str29 = str29;
                        }
                        b2.d[] dVarArr3 = dVarArr2;
                        String str32 = str29;
                        eVar.b(177);
                        eVar.f9549h = 4;
                        eVar.f9550i = 4;
                        if (dVar == null) {
                            z10 = false;
                            break;
                        }
                        o0[] o0VarArrSerialzeFeatures = dVar.serialzeFeatures();
                        int length4 = o0VarArrSerialzeFeatures.length;
                        int i23 = 0;
                        while (true) {
                            if (i23 >= length4) {
                                z10 = false;
                                break;
                            }
                            if (o0VarArrSerialzeFeatures[i23] == o0.DisableCircularReferenceDetect) {
                                z10 = true;
                                break;
                            }
                            i23++;
                        }
                        int i24 = 0;
                        while (true) {
                            str5 = "write";
                            str6 = "()V";
                            str7 = "writeNull";
                            str8 = str2;
                            str9 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
                            bVar = bVar2;
                            str10 = "(L";
                            str11 = str3;
                            str12 = "out";
                            str13 = str4;
                            if (i24 >= 3) {
                                break;
                            }
                            if (i24 == 0) {
                                str26 = "writeDirectNonContext";
                                z17 = z10;
                                z16 = true;
                            } else if (i24 == 1) {
                                str26 = "writeDirectNonContext";
                                str5 = "writeNormal";
                                z17 = z10;
                                z16 = false;
                            } else {
                                str5 = "writeDirectNonContext";
                                str26 = str5;
                                z16 = true;
                                z17 = true;
                            }
                            Class cls9 = cls8;
                            b2.d[] dVarArr4 = dVarArr3;
                            String str33 = str26;
                            Class<String> cls10 = cls2;
                            a aVar2 = new a(dVarArr4, j0Var, str, z16, z17);
                            StringBuilder sb3 = new StringBuilder("(L");
                            boolean z20 = z17;
                            String str34 = b.f10235c;
                            b2.d[] dVarArr5 = dVarArr;
                            u1.e eVar2 = new u1.e(aVar, str5, a0.c.q(sb3, str34, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"), new String[]{"java/io/IOException"});
                            u1.c cVar6 = new u1.c();
                            eVar2.i(25, 2);
                            eVar2.d(199, cVar6);
                            eVar2.i(25, 1);
                            eVar2.g(182, str34, "writeNull", "()V");
                            eVar2.b(177);
                            eVar2.e(cVar6);
                            eVar2.i(25, 1);
                            eVar2.a(180, str34, "out", b.f10238g);
                            eVar2.i(58, aVar2.a("out"));
                            boolean z21 = aVar2.d;
                            if (!z19 && !z21 && (dVar == null || dVar.alphabetic())) {
                                u1.c cVar7 = new u1.c();
                                eVar2.i(25, aVar2.a("out"));
                                eVar2.g(182, b.f10237f, "isSortField", "()Z");
                                eVar2.d(154, cVar7);
                                eVar2.i(25, 0);
                                eVar2.i(25, 1);
                                eVar2.i(25, 2);
                                eVar2.i(25, 3);
                                eVar2.i(25, 4);
                                eVar2.i(21, 5);
                                eVar2.g(182, str, "writeUnsorted", a0.c.o("(L", str34, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
                                eVar2.b(177);
                                eVar2.e(cVar7);
                            }
                            if (!z21 || z20) {
                                i14 = 177;
                                i15 = 25;
                                i16 = 2;
                            } else {
                                u1.c cVar8 = new u1.c();
                                u1.c cVar9 = new u1.c();
                                eVar2.i(25, 0);
                                eVar2.i(25, 1);
                                eVar2.g(182, str31, "writeDirect", a0.c.o("(L", str34, ";)Z"));
                                eVar2.d(154, cVar9);
                                eVar2.i(25, 0);
                                eVar2.i(25, 1);
                                eVar2.i(25, 2);
                                eVar2.i(25, 3);
                                eVar2.i(25, 4);
                                eVar2.i(21, 5);
                                eVar2.g(182, str, "writeNormal", a0.c.o("(L", str34, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
                                eVar2.b(177);
                                eVar2.e(cVar9);
                                i15 = 25;
                                eVar2.i(25, aVar2.a("out"));
                                eVar2.f(Integer.valueOf(o0.DisableCircularReferenceDetect.f10352a));
                                eVar2.g(182, b.f10237f, "isEnabled", "(I)Z");
                                eVar2.d(153, cVar8);
                                eVar2.i(25, 0);
                                eVar2.i(25, 1);
                                i16 = 2;
                                eVar2.i(25, 2);
                                eVar2.i(25, 3);
                                eVar2.i(25, 4);
                                eVar2.i(21, 5);
                                eVar2.g(182, str, str33, a0.c.o("(L", str34, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
                                i14 = 177;
                                eVar2.b(177);
                                eVar2.e(cVar8);
                            }
                            eVar2.i(i15, i16);
                            eVar2.h(192, b2.c.f(cls));
                            eVar2.i(58, aVar2.a("entity"));
                            b.k(eVar2, dVarArr4, aVar2);
                            eVar2.b(i14);
                            int i25 = aVar2.f10233f + i16;
                            eVar2.f9549h = 7;
                            eVar2.f9550i = i25;
                            i24++;
                            dVarArr3 = dVarArr4;
                            cls2 = cls10;
                            dVarArr = dVarArr5;
                            str2 = str8;
                            bVar2 = bVar;
                            str3 = str11;
                            str4 = str13;
                            cls8 = cls9;
                        }
                        String str35 = "entity";
                        b2.d[] dVarArr6 = dVarArr;
                        Class cls11 = cls8;
                        Class<String> cls12 = cls2;
                        b2.d[] dVarArr7 = dVarArr3;
                        if (z19) {
                            z11 = z10;
                        } else {
                            boolean z22 = z10;
                            a aVar3 = new a(dVarArr7, j0Var, str, false, z22);
                            z11 = z22;
                            StringBuilder sb4 = new StringBuilder("(L");
                            String str36 = b.f10235c;
                            u1.e eVar3 = new u1.e(aVar, "writeUnsorted", a0.c.q(sb4, str36, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"), new String[]{"java/io/IOException"});
                            eVar3.i(25, 1);
                            eVar3.a(180, str36, "out", b.f10238g);
                            eVar3.i(58, aVar3.a("out"));
                            eVar3.i(25, 2);
                            eVar3.h(192, b2.c.f(cls));
                            eVar3.i(58, aVar3.a(str35));
                            b.k(eVar3, dVarArr6, aVar3);
                            eVar3.b(177);
                            int i26 = aVar3.f10233f + 2;
                            eVar3.f9549h = 7;
                            eVar3.f9550i = i26;
                        }
                        int i27 = 0;
                        while (i27 < 3) {
                            String str37 = "writeAsArrayNonContext";
                            if (i27 == 0) {
                                str14 = "writeAsArray";
                                z13 = z11;
                                z12 = true;
                            } else if (i27 == 1) {
                                str14 = "writeAsArrayNormal";
                                z13 = z11;
                                z12 = false;
                            } else {
                                str14 = "writeAsArrayNonContext";
                                z12 = true;
                                z13 = true;
                            }
                            int i28 = i27;
                            a aVar4 = new a(dVarArr7, j0Var, str, z12, z13);
                            StringBuilder sb5 = new StringBuilder(str10);
                            String str38 = b.f10235c;
                            String str39 = str;
                            u1.e eVar4 = new u1.e(aVar, str14, a0.c.q(sb5, str38, str9), new String[]{"java/io/IOException"});
                            eVar4.i(25, 1);
                            eVar4.a(180, str38, str12, b.f10238g);
                            eVar4.i(58, aVar4.a(str12));
                            eVar4.i(25, 2);
                            eVar4.h(192, b2.c.f(cls));
                            eVar4.i(58, aVar4.a(str35));
                            u1.c cVar10 = new u1.c();
                            eVar4.i(25, 1);
                            eVar4.i(25, 0);
                            String str40 = str35;
                            eVar4.g(182, str38, "hasPropertyFilters", a0.c.q(new StringBuilder(str32), b.j, ")Z"));
                            eVar4.d(154, cVar10);
                            eVar4.i(25, 0);
                            eVar4.i(25, 1);
                            eVar4.i(25, 2);
                            eVar4.i(25, 3);
                            eVar4.i(25, 4);
                            eVar4.i(21, 5);
                            eVar4.g(183, str31, "writeNoneASM", a0.c.o(str10, str38, str9));
                            eVar4.b(177);
                            eVar4.e(cVar10);
                            eVar4.i(25, aVar4.a(str12));
                            eVar4.i(16, 91);
                            String str41 = b.f10237f;
                            String str42 = "(I)V";
                            String str43 = str5;
                            eVar4.g(182, str41, str43, "(I)V");
                            int length5 = dVarArr7.length;
                            b2.d[] dVarArr8 = dVarArr7;
                            if (length5 == 0) {
                                eVar4.i(25, aVar4.a(str12));
                                eVar4.i(16, 93);
                                eVar4.g(182, str41, str43, "(I)V");
                                str15 = str43;
                                str16 = str9;
                            } else {
                                int i29 = 0;
                                while (i29 < length5) {
                                    int i30 = length5;
                                    u1.a aVar5 = aVar;
                                    int i31 = i29 == i30 + (-1) ? 93 : 44;
                                    b2.d dVar5 = dVarArr8[i29];
                                    int i32 = i29;
                                    Class<String> cls13 = dVar5.f2444e;
                                    String str44 = str37;
                                    String str45 = dVar5.f2441a;
                                    eVar4.f(str45);
                                    String str46 = str9;
                                    eVar4.i(58, 6);
                                    if (cls13 == Byte.TYPE || cls13 == Short.TYPE || cls13 == Integer.TYPE) {
                                        String str47 = str31;
                                        str17 = str38;
                                        str10 = str10;
                                        str18 = str47;
                                        str7 = str7;
                                        str42 = str42;
                                        str6 = str6;
                                        String str48 = str41;
                                        str12 = str12;
                                        cls3 = cls12;
                                        str11 = str11;
                                        str13 = str13;
                                        str44 = str44;
                                        str43 = str43;
                                        str19 = str46;
                                        eVar4.i(25, aVar4.a(str12));
                                        eVar4.b(89);
                                        b.b(dVar5, eVar4, aVar4);
                                        str41 = str48;
                                        eVar4.g(182, str41, "writeInt", str42);
                                        eVar4.i(16, i31);
                                        eVar4.g(182, str41, str43, str42);
                                    } else {
                                        if (cls13 == Long.TYPE) {
                                            eVar4.i(25, aVar4.a(str12));
                                            eVar4.b(89);
                                            b.b(dVar5, eVar4, aVar4);
                                            eVar4.g(182, str41, "writeLong", "(J)V");
                                            eVar4.i(16, i31);
                                            eVar4.g(182, str41, str43, str42);
                                        } else if (cls13 == Float.TYPE) {
                                            eVar4.i(25, aVar4.a(str12));
                                            eVar4.b(89);
                                            b.b(dVar5, eVar4, aVar4);
                                            eVar4.b(4);
                                            eVar4.g(182, str41, "writeFloat", "(FZ)V");
                                            eVar4.i(16, i31);
                                            eVar4.g(182, str41, str43, str42);
                                        } else if (cls13 == Double.TYPE) {
                                            eVar4.i(25, aVar4.a(str12));
                                            eVar4.b(89);
                                            b.b(dVar5, eVar4, aVar4);
                                            eVar4.b(4);
                                            eVar4.g(182, str41, "writeDouble", "(DZ)V");
                                            eVar4.i(16, i31);
                                            eVar4.g(182, str41, str43, str42);
                                            String str49 = str31;
                                            str17 = str38;
                                            str10 = str10;
                                            str18 = str49;
                                            str7 = str7;
                                            str42 = str42;
                                            str6 = str6;
                                            str41 = str41;
                                            str12 = str12;
                                            cls3 = cls12;
                                            str11 = str11;
                                            str13 = str13;
                                            str44 = str44;
                                            str19 = str46;
                                        } else if (cls13 == Boolean.TYPE) {
                                            eVar4.i(25, aVar4.a(str12));
                                            eVar4.b(89);
                                            b.b(dVar5, eVar4, aVar4);
                                            eVar4.g(182, str41, str43, "(Z)V");
                                            eVar4.i(16, i31);
                                            eVar4.g(182, str41, str43, str42);
                                        } else {
                                            if (cls13 == Character.TYPE) {
                                                eVar4.i(25, aVar4.a(str12));
                                                b.b(dVar5, eVar4, aVar4);
                                                String str50 = str38;
                                                eVar4.g(184, "java/lang/Character", "toString", "(C)Ljava/lang/String;");
                                                eVar4.i(16, i31);
                                                eVar4.g(182, str41, "writeString", "(Ljava/lang/String;C)V");
                                                str7 = str7;
                                                str42 = str42;
                                                str10 = str10;
                                                str6 = str6;
                                                str41 = str41;
                                                str12 = str12;
                                                str18 = str31;
                                                cls3 = cls12;
                                                str11 = str11;
                                                str13 = str13;
                                                str44 = str44;
                                                str17 = str50;
                                            } else {
                                                String str51 = str38;
                                                cls3 = cls12;
                                                if (cls13 == cls3) {
                                                    eVar4.i(25, aVar4.a(str12));
                                                    b.b(dVar5, eVar4, aVar4);
                                                    eVar4.i(16, i31);
                                                    eVar4.g(182, str41, "writeString", "(Ljava/lang/String;C)V");
                                                    cls3 = cls3;
                                                    str18 = str31;
                                                    str17 = str51;
                                                } else if (cls13.isEnum()) {
                                                    eVar4.i(25, aVar4.a(str12));
                                                    eVar4.b(89);
                                                    b.b(dVar5, eVar4, aVar4);
                                                    eVar4.g(182, str41, "writeEnum", "(Ljava/lang/Enum;)V");
                                                    eVar4.i(16, i31);
                                                    eVar4.g(182, str41, str43, str42);
                                                    str7 = str7;
                                                    cls3 = cls3;
                                                    str10 = str10;
                                                    str6 = str6;
                                                    str41 = str41;
                                                    str18 = str31;
                                                    str11 = str11;
                                                    str44 = str44;
                                                    str17 = str51;
                                                    str42 = str42;
                                                    str12 = str12;
                                                    str13 = str13;
                                                } else {
                                                    boolean zIsAssignableFrom = cls11.isAssignableFrom(cls13);
                                                    boolean z23 = aVar4.d;
                                                    int i33 = dVar5.f2448i;
                                                    if (zIsAssignableFrom) {
                                                        Type type2 = dVar5.f2445f;
                                                        Type type3 = type2 instanceof Class ? Object.class : ((ParameterizedType) type2).getActualTypeArguments()[0];
                                                        if (type3 instanceof Class) {
                                                            cls4 = (Class) type3;
                                                            type = type3;
                                                            if (cls4 == Object.class) {
                                                            }
                                                            b.b(dVar5, eVar4, aVar4);
                                                            int i34 = i31;
                                                            eVar4.h(192, "java/util/List");
                                                            str20 = str10;
                                                            eVar4.i(58, aVar4.a("list"));
                                                            if (cls4 == cls3 || !z23) {
                                                                u1.c cVar11 = new u1.c();
                                                                u1.c cVar12 = new u1.c();
                                                                str21 = str31;
                                                                eVar4.i(25, aVar4.a("list"));
                                                                eVar4.d(199, cVar12);
                                                                eVar4.i(25, aVar4.a(str12));
                                                                eVar4.g(182, str41, str7, str6);
                                                                eVar4.d(167, cVar11);
                                                                eVar4.e(cVar12);
                                                                eVar4.i(25, aVar4.a("list"));
                                                                eVar4.g(185, "java/util/List", "size", "()I");
                                                                eVar4.i(54, aVar4.a("size"));
                                                                eVar4.i(25, aVar4.a(str12));
                                                                eVar4.i(16, 91);
                                                                eVar4.g(182, str41, str43, str42);
                                                                cVar = new u1.c();
                                                                u1.c cVar13 = new u1.c();
                                                                u1.c cVar14 = new u1.c();
                                                                cls5 = cls4;
                                                                eVar4.b(3);
                                                                String str52 = str7;
                                                                eVar4.i(54, aVar4.a("i"));
                                                                eVar4.e(cVar);
                                                                eVar4.i(21, aVar4.a("i"));
                                                                eVar4.i(21, aVar4.a("size"));
                                                                eVar4.d(162, cVar14);
                                                                eVar4.i(21, aVar4.a("i"));
                                                                eVar4.d(153, cVar13);
                                                                eVar4.i(25, aVar4.a(str12));
                                                                eVar4.i(16, 44);
                                                                eVar4.g(182, str41, str43, str42);
                                                                eVar4.e(cVar13);
                                                                eVar4.i(25, aVar4.a("list"));
                                                                eVar4.i(21, aVar4.a("i"));
                                                                eVar4.g(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                                                                eVar4.i(58, aVar4.a("list_item"));
                                                                cVar2 = new u1.c();
                                                                u1.c cVar15 = new u1.c();
                                                                eVar4.i(25, aVar4.a("list_item"));
                                                                eVar4.d(199, cVar15);
                                                                eVar4.i(25, aVar4.a(str12));
                                                                eVar4.g(182, str41, str52, str6);
                                                                eVar4.d(167, cVar2);
                                                                eVar4.e(cVar15);
                                                                cVar3 = new u1.c();
                                                                cVar4 = new u1.c();
                                                                str7 = str52;
                                                                String str53 = str42;
                                                                z14 = aVar4.f10234g;
                                                                if (cls5 == null && Modifier.isPublic(cls5.getModifiers())) {
                                                                    z15 = z14;
                                                                    eVar4.i(25, aVar4.a("list_item"));
                                                                    eVar4.g(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                                                    eVar4.f(u1.f.c(b2.c.b(cls5)));
                                                                    eVar4.d(166, cVar4);
                                                                    b.d(aVar4, eVar4, dVar5, cls5);
                                                                    eVar4.i(58, aVar4.a("list_item_desc"));
                                                                    u1.c cVar16 = new u1.c();
                                                                    u1.c cVar17 = new u1.c();
                                                                    if (z23) {
                                                                        eVar4.i(25, aVar4.a("list_item_desc"));
                                                                        str18 = str21;
                                                                        eVar4.h(193, str18);
                                                                        eVar4.d(153, cVar16);
                                                                        eVar4.i(25, aVar4.a("list_item_desc"));
                                                                        eVar4.h(192, str18);
                                                                        eVar4.i(25, 1);
                                                                        eVar4.i(25, aVar4.a("list_item"));
                                                                        if (z15) {
                                                                            cls5 = cls5;
                                                                            eVar4.b(1);
                                                                        } else {
                                                                            cls5 = cls5;
                                                                            eVar4.i(21, aVar4.a("i"));
                                                                            eVar4.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                                        }
                                                                        eVar4.f(u1.f.c(b2.c.b(cls5)));
                                                                        eVar4.f(Integer.valueOf(i33));
                                                                        str10 = str20;
                                                                        StringBuilder sb6 = new StringBuilder(str10);
                                                                        str17 = str51;
                                                                        sb6.append(str17);
                                                                        sb6.append(str46);
                                                                        str25 = str46;
                                                                        str24 = str44;
                                                                        eVar4.g(182, str18, str24, sb6.toString());
                                                                        eVar4.d(167, cVar17);
                                                                        eVar4.e(cVar16);
                                                                    } else {
                                                                        cls5 = cls5;
                                                                        str18 = str21;
                                                                        str10 = str20;
                                                                        str17 = str51;
                                                                        str24 = str44;
                                                                        str25 = str46;
                                                                    }
                                                                    eVar4.i(25, aVar4.a("list_item_desc"));
                                                                    eVar4.i(25, 1);
                                                                    eVar4.i(25, aVar4.a("list_item"));
                                                                    if (z15) {
                                                                        eVar4.b(1);
                                                                    } else {
                                                                        eVar4.i(21, aVar4.a("i"));
                                                                        eVar4.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                                    }
                                                                    eVar4.f(u1.f.c(b2.c.b(cls5)));
                                                                    eVar4.f(Integer.valueOf(i33));
                                                                    StringBuilder sb7 = new StringBuilder(str10);
                                                                    sb7.append(str17);
                                                                    str19 = str25;
                                                                    sb7.append(str19);
                                                                    str44 = str24;
                                                                    str43 = str43;
                                                                    eVar4.g(185, b.d, str43, sb7.toString());
                                                                    eVar4.e(cVar17);
                                                                    cVar5 = cVar3;
                                                                    eVar4.d(167, cVar5);
                                                                } else {
                                                                    z15 = z14;
                                                                    cVar = cVar;
                                                                    cVar5 = cVar3;
                                                                    str18 = str21;
                                                                    str43 = str43;
                                                                    cVar2 = cVar2;
                                                                    str19 = str46;
                                                                    str10 = str20;
                                                                    cVar4 = cVar4;
                                                                    str17 = str51;
                                                                }
                                                                eVar4.e(cVar4);
                                                                eVar4.i(25, 1);
                                                                eVar4.i(25, aVar4.a("list_item"));
                                                                if (z15) {
                                                                    eVar4.b(1);
                                                                } else {
                                                                    eVar4.i(21, aVar4.a("i"));
                                                                    eVar4.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                                }
                                                                if (cls5 == null && Modifier.isPublic(cls5.getModifiers())) {
                                                                    eVar4.f(u1.f.c(b2.c.b((Class) type)));
                                                                    eVar4.f(Integer.valueOf(i33));
                                                                    eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                                                } else {
                                                                    eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                                }
                                                                eVar4.e(cVar5);
                                                                eVar4.e(cVar2);
                                                                int iA = aVar4.a("i");
                                                                v1.m mVar = eVar4.f9548g;
                                                                mVar.e(132);
                                                                mVar.c(iA, 1);
                                                                eVar4.d(167, cVar);
                                                                eVar4.e(cVar14);
                                                                str12 = str12;
                                                                i11 = 25;
                                                                eVar4.i(25, aVar4.a(str12));
                                                                i12 = 16;
                                                                eVar4.i(16, 93);
                                                                str22 = str53;
                                                                str23 = str41;
                                                                i13 = 182;
                                                                eVar4.g(182, str23, str43, str22);
                                                                eVar4.e(cVar11);
                                                            } else {
                                                                eVar4.i(25, aVar4.a(str12));
                                                                eVar4.i(25, aVar4.a("list"));
                                                                eVar4.g(182, str41, str43, "(Ljava/util/List;)V");
                                                                str7 = str7;
                                                                i13 = 182;
                                                                str18 = str31;
                                                                str17 = str51;
                                                                str10 = str20;
                                                                i12 = 16;
                                                                i11 = 25;
                                                                str22 = str42;
                                                                str12 = str12;
                                                                str23 = str41;
                                                                str43 = str43;
                                                                str19 = str46;
                                                            }
                                                            eVar4.i(i11, aVar4.a(str12));
                                                            eVar4.i(i12, i34);
                                                            eVar4.g(i13, str23, str43, str22);
                                                            str42 = str22;
                                                            str41 = str23;
                                                            str11 = str11;
                                                            str13 = str13;
                                                            str44 = str44;
                                                        } else {
                                                            type = type3;
                                                        }
                                                        cls4 = null;
                                                        b.b(dVar5, eVar4, aVar4);
                                                        int i35 = i31;
                                                        eVar4.h(192, "java/util/List");
                                                        str20 = str10;
                                                        eVar4.i(58, aVar4.a("list"));
                                                        if (cls4 == cls3) {
                                                            u1.c cVar18 = new u1.c();
                                                            u1.c cVar19 = new u1.c();
                                                            str21 = str31;
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.d(199, cVar19);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.g(182, str41, str7, str6);
                                                            eVar4.d(167, cVar18);
                                                            eVar4.e(cVar19);
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.g(185, "java/util/List", "size", "()I");
                                                            eVar4.i(54, aVar4.a("size"));
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.i(16, 91);
                                                            eVar4.g(182, str41, str43, str42);
                                                            cVar = new u1.c();
                                                            u1.c cVar110 = new u1.c();
                                                            u1.c cVar111 = new u1.c();
                                                            cls5 = cls4;
                                                            eVar4.b(3);
                                                            String str54 = str7;
                                                            eVar4.i(54, aVar4.a("i"));
                                                            eVar4.e(cVar);
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.i(21, aVar4.a("size"));
                                                            eVar4.d(162, cVar111);
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.d(153, cVar110);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.i(16, 44);
                                                            eVar4.g(182, str41, str43, str42);
                                                            eVar4.e(cVar110);
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.g(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                                                            eVar4.i(58, aVar4.a("list_item"));
                                                            cVar2 = new u1.c();
                                                            u1.c cVar112 = new u1.c();
                                                            eVar4.i(25, aVar4.a("list_item"));
                                                            eVar4.d(199, cVar112);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.g(182, str41, str54, str6);
                                                            eVar4.d(167, cVar2);
                                                            eVar4.e(cVar112);
                                                            cVar3 = new u1.c();
                                                            cVar4 = new u1.c();
                                                            str7 = str54;
                                                            String str55 = str42;
                                                            z14 = aVar4.f10234g;
                                                            if (cls5 == null) {
                                                                z15 = z14;
                                                                cVar = cVar;
                                                                cVar5 = cVar3;
                                                                str18 = str21;
                                                                str43 = str43;
                                                                cVar2 = cVar2;
                                                                str19 = str46;
                                                                str10 = str20;
                                                                cVar4 = cVar4;
                                                                str17 = str51;
                                                            } else {
                                                                z15 = z14;
                                                                cVar = cVar;
                                                                cVar5 = cVar3;
                                                                str18 = str21;
                                                                str43 = str43;
                                                                cVar2 = cVar2;
                                                                str19 = str46;
                                                                str10 = str20;
                                                                cVar4 = cVar4;
                                                                str17 = str51;
                                                            }
                                                            eVar4.e(cVar4);
                                                            eVar4.i(25, 1);
                                                            eVar4.i(25, aVar4.a("list_item"));
                                                            if (z15) {
                                                                eVar4.b(1);
                                                            } else {
                                                                eVar4.i(21, aVar4.a("i"));
                                                                eVar4.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                            }
                                                            if (cls5 == null) {
                                                                eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                            } else {
                                                                eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                            }
                                                            eVar4.e(cVar5);
                                                            eVar4.e(cVar2);
                                                            int iA2 = aVar4.a("i");
                                                            v1.m mVar2 = eVar4.f9548g;
                                                            mVar2.e(132);
                                                            mVar2.c(iA2, 1);
                                                            eVar4.d(167, cVar);
                                                            eVar4.e(cVar111);
                                                            str12 = str12;
                                                            i11 = 25;
                                                            eVar4.i(25, aVar4.a(str12));
                                                            i12 = 16;
                                                            eVar4.i(16, 93);
                                                            str22 = str55;
                                                            str23 = str41;
                                                            i13 = 182;
                                                            eVar4.g(182, str23, str43, str22);
                                                            eVar4.e(cVar18);
                                                        } else {
                                                            u1.c cVar113 = new u1.c();
                                                            u1.c cVar114 = new u1.c();
                                                            str21 = str31;
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.d(199, cVar114);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.g(182, str41, str7, str6);
                                                            eVar4.d(167, cVar113);
                                                            eVar4.e(cVar114);
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.g(185, "java/util/List", "size", "()I");
                                                            eVar4.i(54, aVar4.a("size"));
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.i(16, 91);
                                                            eVar4.g(182, str41, str43, str42);
                                                            cVar = new u1.c();
                                                            u1.c cVar115 = new u1.c();
                                                            u1.c cVar116 = new u1.c();
                                                            cls5 = cls4;
                                                            eVar4.b(3);
                                                            String str56 = str7;
                                                            eVar4.i(54, aVar4.a("i"));
                                                            eVar4.e(cVar);
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.i(21, aVar4.a("size"));
                                                            eVar4.d(162, cVar116);
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.d(153, cVar115);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.i(16, 44);
                                                            eVar4.g(182, str41, str43, str42);
                                                            eVar4.e(cVar115);
                                                            eVar4.i(25, aVar4.a("list"));
                                                            eVar4.i(21, aVar4.a("i"));
                                                            eVar4.g(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                                                            eVar4.i(58, aVar4.a("list_item"));
                                                            cVar2 = new u1.c();
                                                            u1.c cVar117 = new u1.c();
                                                            eVar4.i(25, aVar4.a("list_item"));
                                                            eVar4.d(199, cVar117);
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.g(182, str41, str56, str6);
                                                            eVar4.d(167, cVar2);
                                                            eVar4.e(cVar117);
                                                            cVar3 = new u1.c();
                                                            cVar4 = new u1.c();
                                                            str7 = str56;
                                                            String str57 = str42;
                                                            z14 = aVar4.f10234g;
                                                            if (cls5 == null) {
                                                                z15 = z14;
                                                                cVar = cVar;
                                                                cVar5 = cVar3;
                                                                str18 = str21;
                                                                str43 = str43;
                                                                cVar2 = cVar2;
                                                                str19 = str46;
                                                                str10 = str20;
                                                                cVar4 = cVar4;
                                                                str17 = str51;
                                                            } else {
                                                                z15 = z14;
                                                                cVar = cVar;
                                                                cVar5 = cVar3;
                                                                str18 = str21;
                                                                str43 = str43;
                                                                cVar2 = cVar2;
                                                                str19 = str46;
                                                                str10 = str20;
                                                                cVar4 = cVar4;
                                                                str17 = str51;
                                                            }
                                                            eVar4.e(cVar4);
                                                            eVar4.i(25, 1);
                                                            eVar4.i(25, aVar4.a("list_item"));
                                                            if (z15) {
                                                                eVar4.b(1);
                                                            } else {
                                                                eVar4.i(21, aVar4.a("i"));
                                                                eVar4.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                            }
                                                            if (cls5 == null) {
                                                                eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                            } else {
                                                                eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                            }
                                                            eVar4.e(cVar5);
                                                            eVar4.e(cVar2);
                                                            int iA3 = aVar4.a("i");
                                                            v1.m mVar3 = eVar4.f9548g;
                                                            mVar3.e(132);
                                                            mVar3.c(iA3, 1);
                                                            eVar4.d(167, cVar);
                                                            eVar4.e(cVar116);
                                                            str12 = str12;
                                                            i11 = 25;
                                                            eVar4.i(25, aVar4.a(str12));
                                                            i12 = 16;
                                                            eVar4.i(16, 93);
                                                            str22 = str57;
                                                            str23 = str41;
                                                            i13 = 182;
                                                            eVar4.g(182, str23, str43, str22);
                                                            eVar4.e(cVar113);
                                                        }
                                                        eVar4.i(i11, aVar4.a(str12));
                                                        eVar4.i(i12, i35);
                                                        eVar4.g(i13, str23, str43, str22);
                                                        str42 = str22;
                                                        str41 = str23;
                                                        str11 = str11;
                                                        str13 = str13;
                                                        str44 = str44;
                                                    } else {
                                                        String str58 = str7;
                                                        String str59 = str42;
                                                        cls3 = cls3;
                                                        str10 = str10;
                                                        int i36 = i31;
                                                        String str60 = str6;
                                                        String str61 = str12;
                                                        str18 = str31;
                                                        str17 = str51;
                                                        String str62 = str41;
                                                        str43 = str43;
                                                        str19 = str46;
                                                        u1.c cVar20 = new u1.c();
                                                        u1.c cVar21 = new u1.c();
                                                        b.b(dVar5, eVar4, aVar4);
                                                        eVar4.b(89);
                                                        Class cls14 = dVar5.f2444e;
                                                        eVar4.i(58, aVar4.a("field_".concat(cls14.getName())));
                                                        eVar4.d(199, cVar21);
                                                        eVar4.i(25, aVar4.a(str61));
                                                        eVar4.g(182, str62, str58, str60);
                                                        eVar4.d(167, cVar20);
                                                        eVar4.e(cVar21);
                                                        u1.c cVar22 = new u1.c();
                                                        u1.c cVar23 = new u1.c();
                                                        eVar4.i(25, aVar4.a("field_".concat(cls14.getName())));
                                                        eVar4.g(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                                        eVar4.f(u1.f.c(b2.c.b(cls13)));
                                                        eVar4.d(166, cVar23);
                                                        b.c(dVar5, eVar4, aVar4);
                                                        eVar4.i(58, aVar4.a("fied_ser"));
                                                        u1.c cVar24 = new u1.c();
                                                        u1.c cVar25 = new u1.c();
                                                        if (z23 && Modifier.isPublic(cls13.getModifiers())) {
                                                            str6 = str60;
                                                            str7 = str58;
                                                            eVar4.i(25, aVar4.a("fied_ser"));
                                                            eVar4.h(193, str18);
                                                            eVar4.d(153, cVar24);
                                                            eVar4.i(25, aVar4.a("fied_ser"));
                                                            eVar4.h(192, str18);
                                                            eVar4.i(25, 1);
                                                            eVar4.i(25, aVar4.a("field_".concat(cls14.getName())));
                                                            eVar4.i(25, 6);
                                                            eVar4.f(u1.f.c(b2.c.b(cls13)));
                                                            eVar4.f(Integer.valueOf(i33));
                                                            str44 = str44;
                                                            eVar4.g(182, str18, str44, a0.c.o(str10, str17, str19));
                                                            eVar4.d(167, cVar25);
                                                            eVar4.e(cVar24);
                                                        } else {
                                                            str6 = str60;
                                                            str7 = str58;
                                                            str6 = str60;
                                                            str7 = str58;
                                                            str44 = str44;
                                                        }
                                                        eVar4.i(25, aVar4.a("fied_ser"));
                                                        eVar4.i(25, 1);
                                                        eVar4.i(25, aVar4.a("field_".concat(cls14.getName())));
                                                        eVar4.i(25, 6);
                                                        eVar4.f(u1.f.c(b2.c.b(cls13)));
                                                        eVar4.f(Integer.valueOf(i33));
                                                        eVar4.g(185, b.d, str43, a0.c.o(str10, str17, str19));
                                                        eVar4.e(cVar25);
                                                        eVar4.d(167, cVar22);
                                                        eVar4.e(cVar23);
                                                        eVar4.i(25, 1);
                                                        eVar4.i(25, aVar4.a("field_".concat(cls14.getName())));
                                                        String str63 = dVar5.f2455q;
                                                        if (str63 != null) {
                                                            eVar4.f(str63);
                                                            i7 = 182;
                                                            eVar4.g(182, str17, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
                                                        } else {
                                                            i7 = 182;
                                                            eVar4.i(25, 6);
                                                            Type type4 = dVar5.f2445f;
                                                            if ((type4 instanceof Class) && ((Class) type4).isPrimitive()) {
                                                                eVar4.g(182, str17, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                                            } else {
                                                                eVar4.i(25, 0);
                                                                StringBuilder sb8 = new StringBuilder();
                                                                sb8.append(str45);
                                                                str13 = str13;
                                                                sb8.append(str13);
                                                                str11 = str11;
                                                                eVar4.a(180, aVar4.f10230b, sb8.toString(), str11);
                                                                eVar4.f(Integer.valueOf(i33));
                                                                i10 = 182;
                                                                eVar4.g(182, str17, r9, "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                                            }
                                                            eVar4.e(cVar22);
                                                            eVar4.e(cVar20);
                                                            str12 = str61;
                                                            eVar4.i(25, aVar4.a(str12));
                                                            eVar4.i(16, i36);
                                                            str42 = str59;
                                                            eVar4.g(i10, str62, str43, str42);
                                                            str41 = str62;
                                                        }
                                                        i10 = i7;
                                                        str11 = str11;
                                                        str13 = str13;
                                                        eVar4.e(cVar22);
                                                        eVar4.e(cVar20);
                                                        str12 = str61;
                                                        eVar4.i(25, aVar4.a(str12));
                                                        eVar4.i(16, i36);
                                                        str42 = str59;
                                                        eVar4.g(i10, str62, str43, str42);
                                                        str41 = str62;
                                                    }
                                                }
                                            }
                                            str19 = str46;
                                        }
                                        String str64 = str31;
                                        str17 = str38;
                                        str18 = str64;
                                        cls3 = cls12;
                                        str19 = str46;
                                    }
                                    String str65 = str18;
                                    str10 = str10;
                                    str38 = str17;
                                    str31 = str65;
                                    str9 = str19;
                                    str43 = str43;
                                    str13 = str13;
                                    str11 = str11;
                                    aVar = aVar5;
                                    cls12 = cls3;
                                    str7 = str7;
                                    str12 = str12;
                                    str41 = str41;
                                    str42 = str42;
                                    str6 = str6;
                                    str37 = str44;
                                    i29 = i32 + 1;
                                    length5 = i30;
                                }
                                str15 = str43;
                                str16 = str9;
                            }
                            String str66 = str7;
                            String str67 = str10;
                            String str68 = str6;
                            String str69 = str12;
                            String str70 = str31;
                            u1.a aVar6 = aVar;
                            Class<String> cls15 = cls12;
                            String str71 = str11;
                            String str72 = str13;
                            eVar4.b(177);
                            int i37 = aVar4.f10233f + 2;
                            eVar4.f9549h = 7;
                            eVar4.f9550i = i37;
                            i27 = i28 + 1;
                            str9 = str16;
                            str31 = str70;
                            str5 = str15;
                            str13 = str72;
                            str11 = str71;
                            str = str39;
                            str35 = str40;
                            dVarArr7 = dVarArr8;
                            aVar = aVar6;
                            str6 = str68;
                            cls12 = cls15;
                            str7 = str66;
                            str12 = str69;
                            str10 = str67;
                        }
                        byte[] bArrF = aVar.f();
                        yVar = (y) bVar.f10241a.a(str8, bArrF.length, bArrF).getConstructor(j0.class).newInstance(j0Var);
                        break;
                    }
                    b2.d dVar6 = dVarArr2[i19];
                    Member member = dVar6.f2442b;
                    if (member == null) {
                        member = dVar6.f2443c;
                    }
                    if (!b2.c.a(member.getName())) {
                        yVar = new y(j0Var);
                        break;
                    }
                    i19++;
                }
            }
        }
        int i38 = 0;
        while (true) {
            t[] tVarArr = yVar.j;
            if (i38 >= tVarArr.length) {
                return yVar;
            }
            Class cls16 = tVarArr[i38].f10358a.f2444e;
            if (cls16.isEnum()) {
                boolean z24 = e(cls16) instanceof s;
            }
            i38++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005a  */
    /* JADX WARN: Code duplicated, block: B:23:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    public final f0 b(Class cls) {
        Method method;
        String name = cls.getName();
        if (Arrays.binarySearch(this.f10299f, b2.q.s(name)) >= 0) {
            throw new s1.d("not support class : ".concat(name));
        }
        j0 j0VarA = b2.q.a(cls);
        b2.d[] dVarArr = (b2.d[]) j0VarA.f10284e;
        if (dVarArr.length == 0 && Iterable.class.isAssignableFrom(cls)) {
            return d0.f10261b;
        }
        boolean z10 = this.f10295a;
        boolean z11 = false;
        Class cls2 = (Class) j0VarA.f10282b;
        if (!Modifier.isPublic(cls2.getModifiers())) {
            return new y(j0VarA);
        }
        if (z10) {
            ClassLoader parent = this.f10296b.f10241a;
            parent.getClass();
            ClassLoader classLoader = cls2.getClassLoader();
            if (classLoader != null) {
                while (true) {
                    if (parent != null) {
                        if (parent != classLoader) {
                            parent = parent.getParent();
                        } else if (cls2 != Serializable.class) {
                        }
                    }
                    z10 = false;
                }
            } else if (cls2 != Serializable.class || cls2 == Object.class) {
                z10 = false;
            }
        } else if (cls2 != Serializable.class) {
            z10 = false;
        } else {
            z10 = false;
        }
        if (z10 && !b2.c.a(cls2.getSimpleName())) {
            z10 = false;
        }
        if (z10 && cls2.isInterface()) {
            z10 = false;
        }
        if (!z10) {
            z11 = z10;
            break;
        }
        int length = dVarArr.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                z11 = z10;
                break;
            }
            b2.d dVar = dVarArr[i7];
            Field field = dVar.f2443c;
            Class cls3 = dVar.f2444e;
            if ((field != null && !field.getType().equals(cls3)) || (((method = dVar.f2442b) != null && !method.getReturnType().equals(cls3)) || (cls3.isEnum() && c(cls3) != s.f10356b))) {
                break;
            }
            t1.b bVarC = dVar.c();
            if (bVarC != null) {
                String str = bVarC.format();
                if ((str.length() != 0 && (cls3 != String.class || !"trim".equals(str))) || !b2.c.a(bVarC.name()) || bVarC.jsonDirect() || bVarC.serializeUsing() != Void.class || bVarC.unwrapped()) {
                    break;
                }
                for (o0 o0Var : bVarC.serialzeFeatures()) {
                    if (o0.WriteNonStringValueAsString == o0Var || o0.WriteEnumUsingToString == o0Var || o0.NotWriteDefaultValue == o0Var || o0.BrowserCompatible == o0Var || o0.WriteClassName == o0Var) {
                        z10 = false;
                        break;
                    }
                }
                if (b2.q.Q(method) || b2.q.P(method) || (bVarC.defaultValue() != null && !"".equals(bVarC.defaultValue()))) {
                    break;
                }
            }
            i7++;
        }
        if (z11) {
            try {
                return a(j0VarA);
            } catch (ClassCastException | ClassFormatError | ClassNotFoundException unused) {
            } catch (OutOfMemoryError e10) {
                if (e10.getMessage().indexOf("Metaspace") != -1) {
                    throw e10;
                }
            } catch (Throwable th) {
                throw new s1.d("create asm serializer error, verson 1.2.83, class " + cls2, th);
            }
        }
        return new y(j0VarA);
    }

    public final f0 c(Class cls) {
        Type typeB = s1.a.b(cls);
        if (typeB == null) {
            return (f0) this.d.a(cls);
        }
        b2.h hVar = (b2.h) this.f10298e.a(cls);
        if (hVar == null) {
            return null;
        }
        return (f0) hVar.a(typeB);
    }

    /* JADX WARN: Code duplicated, block: B:261:0x047d  */
    /* JADX WARN: Code duplicated, block: B:62:0x011a  */
    public final f0 e(Class cls) {
        f0 f0VarB;
        Class<?> cls2;
        f0 f0Var;
        Member memberD;
        ClassLoader classLoader;
        f0 f0VarC = c(cls);
        if (f0VarC != null) {
            return f0VarC;
        }
        try {
            Iterator it = b2.n.a(g.class, Thread.currentThread().getContextClassLoader()).iterator();
            while (it.hasNext()) {
                it.next();
            }
        } catch (ClassCastException unused) {
        }
        f0 f0VarC2 = c(cls);
        if (f0VarC2 == null && (classLoader = s1.a.class.getClassLoader()) != Thread.currentThread().getContextClassLoader()) {
            try {
                Iterator it2 = b2.n.a(g.class, classLoader).iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            } catch (ClassCastException unused2) {
            }
            f0VarC2 = c(cls);
        }
        Iterator it3 = this.f10300g.iterator();
        if (it3.hasNext()) {
            throw okio.a.e(it3);
        }
        if (f0VarC2 == null) {
            String name = cls.getName();
            if (Map.class.isAssignableFrom(cls)) {
                f0VarB = c0.f10257i;
                f(cls, f0VarB);
            } else if (List.class.isAssignableFrom(cls)) {
                f0VarB = c.f10253n;
                f(cls, f0VarB);
            } else if (Collection.class.isAssignableFrom(cls)) {
                f0VarB = f.f10268f;
                f(cls, f0VarB);
            } else {
                boolean zIsAssignableFrom = Date.class.isAssignableFrom(cls);
                q qVar = q.f10353a;
                if (zIsAssignableFrom) {
                    f(cls, qVar);
                    f0VarC2 = qVar;
                } else if (s1.c.class.isAssignableFrom(cls)) {
                    f0VarB = c.f10250k;
                    f(cls, f0VarB);
                } else if (w.class.isAssignableFrom(cls)) {
                    f0VarB = c.f10252m;
                    f(cls, f0VarB);
                } else if (s1.j0.class.isAssignableFrom(cls)) {
                    f0VarB = d0.f10261b;
                    f(cls, f0VarB);
                } else {
                    boolean zIsEnum = cls.isEnum();
                    f0 f0VarB2 = s.f10356b;
                    if (zIsEnum) {
                        Class cls3 = (Class) s1.a.b(cls);
                        t1.d dVar = cls3 != null ? (t1.d) b2.q.w(cls3, t1.d.class) : (t1.d) b2.q.w(cls, t1.d.class);
                        if (dVar == null || !dVar.serializeEnumAsJavaBean()) {
                            if (cls3 != null) {
                                Member memberD2 = d(cls3);
                                if (memberD2 != null) {
                                    try {
                                        if (memberD2 instanceof Method) {
                                            Method method = (Method) memberD2;
                                            memberD = cls.getMethod(method.getName(), method.getParameterTypes());
                                        } else {
                                            memberD = null;
                                        }
                                    } catch (Exception unused3) {
                                    }
                                } else {
                                    memberD = null;
                                }
                            } else {
                                memberD = d(cls);
                            }
                            if (memberD != null) {
                                f0VarB2 = new s(memberD);
                                f(cls, f0VarB2);
                            } else {
                                f(cls, f0VarB2);
                            }
                        } else {
                            f0VarB2 = b(cls);
                            f(cls, f0VarB2);
                        }
                    } else {
                        Class superclass = cls.getSuperclass();
                        if (superclass != null && superclass.isEnum()) {
                            t1.d dVar2 = (t1.d) b2.q.w(superclass, t1.d.class);
                            if (dVar2 == null || !dVar2.serializeEnumAsJavaBean()) {
                                f(cls, f0VarB2);
                            } else {
                                f0VarB2 = b(cls);
                                f(cls, f0VarB2);
                            }
                        } else if (cls.isArray()) {
                            Class<?> componentType = cls.getComponentType();
                            e eVar = new e(componentType, e(componentType));
                            f(cls, eVar);
                            f0VarC2 = eVar;
                        } else if (Throwable.class.isAssignableFrom(cls)) {
                            j0 j0VarA = b2.q.a(cls);
                            j0VarA.f10281a |= o0.WriteClassName.f10352a;
                            y yVar = new y(j0VarA);
                            f(cls, yVar);
                            f0VarC2 = yVar;
                        } else if (TimeZone.class.isAssignableFrom(cls) || Map.Entry.class.isAssignableFrom(cls)) {
                            f0VarB = d0.f10261b;
                            f(cls, f0VarB);
                        } else if (Appendable.class.isAssignableFrom(cls)) {
                            f0VarB = c.f10248h;
                            f(cls, f0VarB);
                        } else {
                            boolean zIsAssignableFrom2 = Charset.class.isAssignableFrom(cls);
                            f0VarB2 = c.f10255p;
                            if (zIsAssignableFrom2) {
                                f(cls, f0VarB2);
                            } else if (Enumeration.class.isAssignableFrom(cls)) {
                                f0VarB = c.j;
                                f(cls, f0VarB);
                            } else if (Calendar.class.isAssignableFrom(cls) || XMLGregorianCalendar.class.isAssignableFrom(cls)) {
                                f0VarB = m.f10304b;
                                f(cls, f0VarB);
                            } else {
                                Boolean bool = (Boolean) b2.j.a(b2.q.M, cls);
                                int i7 = 0;
                                if (bool != null ? bool.booleanValue() : false) {
                                    f0VarB = c.f10249i;
                                    f(cls, f0VarB);
                                } else {
                                    if (b2.q.D == null && !b2.q.E) {
                                        try {
                                            b2.q.D = Path.class;
                                        } catch (Throwable unused4) {
                                            b2.q.E = true;
                                        }
                                    }
                                    Class cls4 = b2.q.D;
                                    if (cls4 != null ? cls4.isAssignableFrom(cls) : false) {
                                        f(cls, f0VarB2);
                                    } else if (Iterator.class.isAssignableFrom(cls)) {
                                        f0VarB = d0.f10261b;
                                        f(cls, f0VarB);
                                    } else if (Node.class.isAssignableFrom(cls)) {
                                        f0VarB = d0.f10261b;
                                        f(cls, f0VarB);
                                    } else {
                                        if (name.startsWith("java.awt.") && h.i(cls) && !f10290i) {
                                            try {
                                                String[] strArr = {"java.awt.Color", "java.awt.Font", "java.awt.Point", "java.awt.Rectangle"};
                                                for (int i10 = 0; i10 < 4; i10++) {
                                                    String str = strArr[i10];
                                                    if (str.equals(name)) {
                                                        Class<?> cls5 = Class.forName(str);
                                                        h hVar = h.f10274a;
                                                        f(cls5, hVar);
                                                        return hVar;
                                                    }
                                                }
                                            } catch (Throwable unused5) {
                                                f10290i = true;
                                            }
                                        }
                                        if (!j && (name.startsWith("java.time.") || name.startsWith("java.util.Optional") || name.equals("java.util.concurrent.atomic.LongAdder") || name.equals("java.util.concurrent.atomic.DoubleAdder"))) {
                                            try {
                                                String[] strArr2 = {"java.time.LocalDateTime", "java.time.LocalDate", "java.time.LocalTime", "java.time.ZonedDateTime", "java.time.OffsetDateTime", "java.time.OffsetTime", "java.time.ZoneOffset", "java.time.ZoneRegion", "java.time.Period", "java.time.Duration", "java.time.Instant"};
                                                for (int i11 = 0; i11 < 11; i11++) {
                                                    String str2 = strArr2[i11];
                                                    if (str2.equals(name)) {
                                                        Class<?> cls6 = Class.forName(str2);
                                                        f0Var = w1.o.f9917a;
                                                        f(cls6, f0Var);
                                                        return f0Var;
                                                    }
                                                }
                                                String[] strArr3 = {"java.util.Optional", "java.util.OptionalDouble", "java.util.OptionalInt", "java.util.OptionalLong"};
                                                for (int i12 = 0; i12 < 4; i12++) {
                                                    String str3 = strArr3[i12];
                                                    if (str3.equals(name)) {
                                                        Class<?> cls7 = Class.forName(str3);
                                                        f0Var = w1.s.f9940a;
                                                        f(cls7, f0Var);
                                                        return f0Var;
                                                    }
                                                }
                                                String[] strArr4 = {"java.util.concurrent.atomic.LongAdder", "java.util.concurrent.atomic.DoubleAdder"};
                                                for (int i13 = 0; i13 < 2; i13++) {
                                                    String str4 = strArr4[i13];
                                                    if (str4.equals(name)) {
                                                        Class<?> cls8 = Class.forName(str4);
                                                        f0Var = c.f10243b;
                                                        f(cls8, f0Var);
                                                        return f0Var;
                                                    }
                                                }
                                            } catch (Throwable unused6) {
                                                j = true;
                                            }
                                        }
                                        if (!f10291k && name.startsWith("oracle.sql.")) {
                                            try {
                                                String[] strArr5 = {"oracle.sql.DATE", "oracle.sql.TIMESTAMP"};
                                                for (int i14 = 0; i14 < 2; i14++) {
                                                    String str5 = strArr5[i14];
                                                    if (str5.equals(name)) {
                                                        f(Class.forName(str5), qVar);
                                                        return qVar;
                                                    }
                                                }
                                            } catch (Throwable unused7) {
                                                f10291k = true;
                                            }
                                        }
                                        if (!f10292l && name.equals("springfox.documentation.spring.web.json.Json")) {
                                            try {
                                                Class<?> cls9 = Class.forName("springfox.documentation.spring.web.json.Json");
                                                a2.a aVar = a2.a.f22a;
                                                f(cls9, aVar);
                                                return aVar;
                                            } catch (ClassNotFoundException unused8) {
                                                f10292l = true;
                                            }
                                        }
                                        if (!f10293m && name.startsWith("com.google.common.collect.")) {
                                            try {
                                                String[] strArr6 = {"com.google.common.collect.HashMultimap", "com.google.common.collect.LinkedListMultimap", "com.google.common.collect.LinkedHashMultimap", "com.google.common.collect.ArrayListMultimap", "com.google.common.collect.TreeMultimap"};
                                                for (int i15 = 0; i15 < 5; i15++) {
                                                    String str6 = strArr6[i15];
                                                    if (str6.equals(name)) {
                                                        Class<?> cls10 = Class.forName(str6);
                                                        v vVar = v.f10373a;
                                                        f(cls10, vVar);
                                                        return vVar;
                                                    }
                                                }
                                            } catch (ClassNotFoundException unused9) {
                                                f10293m = true;
                                            }
                                        }
                                        if (name.equals("net.sf.json.JSONNull")) {
                                            d0 d0Var = d0.f10261b;
                                            f(cls, d0Var);
                                            return d0Var;
                                        }
                                        if (name.equals("org.json.JSONObject")) {
                                            c cVar = c.f10251l;
                                            f(cls, cVar);
                                            return cVar;
                                        }
                                        if (!f10294n && name.startsWith("org.joda.")) {
                                            try {
                                                String[] strArr7 = {"org.joda.time.LocalDate", "org.joda.time.LocalDateTime", "org.joda.time.LocalTime", "org.joda.time.Instant", "org.joda.time.DateTime", "org.joda.time.Period", "org.joda.time.Duration", "org.joda.time.DateTimeZone", "org.joda.time.UTCDateTimeZone", "org.joda.time.tz.CachedDateTimeZone", "org.joda.time.tz.FixedDateTimeZone"};
                                                for (int i16 = 0; i16 < 11; i16++) {
                                                    String str7 = strArr7[i16];
                                                    if (str7.equals(name)) {
                                                        Class<?> cls11 = Class.forName(str7);
                                                        z zVar = z.f10385a;
                                                        f(cls11, zVar);
                                                        return zVar;
                                                    }
                                                }
                                            } catch (ClassNotFoundException unused10) {
                                                f10294n = true;
                                            }
                                        }
                                        if ("java.nio.HeapByteBuffer".equals(name)) {
                                            f fVar = f.d;
                                            f(cls, fVar);
                                            return fVar;
                                        }
                                        if ("org.javamoney.moneta.Money".equals(name)) {
                                            z1.a aVar2 = z1.a.f10890a;
                                            f(cls, aVar2);
                                            return aVar2;
                                        }
                                        if ("com.google.protobuf.Descriptors$FieldDescriptor".equals(name)) {
                                            f(cls, f0VarB2);
                                            return f0VarB2;
                                        }
                                        Class<?>[] interfaces = cls.getInterfaces();
                                        if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
                                            c cVar2 = c.f10247g;
                                            f(cls, cVar2);
                                            return cVar2;
                                        }
                                        if (b2.q.V(cls)) {
                                            f0 f0VarE = e(cls.getSuperclass());
                                            f(cls, f0VarE);
                                            return f0VarE;
                                        }
                                        if (Proxy.isProxyClass(cls)) {
                                            if (interfaces.length != 2) {
                                                int length = interfaces.length;
                                                Class<?> cls12 = null;
                                                while (true) {
                                                    if (i7 >= length) {
                                                        cls2 = cls12;
                                                        break;
                                                    }
                                                    Class<?> cls13 = interfaces[i7];
                                                    if (!cls13.getName().startsWith("org.springframework.aop.")) {
                                                        if (cls12 != null) {
                                                            cls2 = null;
                                                            break;
                                                        }
                                                        cls12 = cls13;
                                                    }
                                                    i7++;
                                                }
                                            } else {
                                                cls2 = interfaces[1];
                                            }
                                            if (cls2 != null) {
                                                f0 f0VarE2 = e(cls2);
                                                f(cls, f0VarE2);
                                                return f0VarE2;
                                            }
                                        }
                                        f0VarB = b(cls);
                                        f(cls, f0VarB);
                                    }
                                }
                            }
                        }
                    }
                    f0VarC2 = f0VarB2;
                }
                if (f0VarC2 == null) {
                    f0VarC2 = c(cls);
                }
            }
            f0VarC2 = f0VarB;
            if (f0VarC2 == null) {
                f0VarC2 = c(cls);
            }
        }
        return f0VarC2;
    }

    public final void f(Class cls, f0 f0Var) {
        Type typeB = s1.a.b(cls);
        if (typeB == null) {
            this.d.b(f0Var, cls);
            return;
        }
        b2.h hVar = this.f10298e;
        b2.h hVar2 = (b2.h) hVar.a(cls);
        if (hVar2 == null) {
            hVar2 = new b2.h(4);
            hVar.b(hVar2, cls);
        }
        hVar2.b(f0Var, typeB);
    }
}
