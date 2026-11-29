package x1;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import okhttp3.HttpUrl;
import org.apache.commons.compress.archivers.tar.TarConstants;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f10235c = b2.c.f(x.class);
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f10236e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f10237f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f10238g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f10239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f10240i;
    public static final String j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.b f10241a = new b2.b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f10242b = new AtomicLong();

    static {
        String strF = b2.c.f(f0.class);
        d = strF;
        f10236e = a0.c.o("L", strF, ";");
        String strF2 = b2.c.f(n0.class);
        f10237f = strF2;
        f10238g = a0.c.o("L", strF2, ";");
        f10239h = b2.c.f(y.class);
        b2.c.f(y.class);
        f10240i = b2.c.b(i0.class);
        j = b2.c.b(m0.class);
    }

    /* JADX WARN: Code duplicated, block: B:109:0x048f  */
    /* JADX WARN: Code duplicated, block: B:111:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:114:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:117:0x04e5 A[LOOP:0: B:113:0x04d0->B:117:0x04e5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:121:0x0523  */
    /* JADX WARN: Code duplicated, block: B:122:0x0540  */
    /* JADX WARN: Code duplicated, block: B:124:0x054b  */
    /* JADX WARN: Code duplicated, block: B:125:0x055f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0565  */
    /* JADX WARN: Code duplicated, block: B:128:0x0579  */
    /* JADX WARN: Code duplicated, block: B:130:0x057d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0595  */
    /* JADX WARN: Code duplicated, block: B:133:0x0599  */
    /* JADX WARN: Code duplicated, block: B:134:0x05b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:137:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:139:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:140:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:142:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:143:0x060c  */
    /* JADX WARN: Code duplicated, block: B:145:0x0610  */
    /* JADX WARN: Code duplicated, block: B:146:0x0622  */
    /* JADX WARN: Code duplicated, block: B:148:0x0628  */
    /* JADX WARN: Code duplicated, block: B:149:0x0638  */
    /* JADX WARN: Code duplicated, block: B:151:0x063e  */
    /* JADX WARN: Code duplicated, block: B:152:0x064e  */
    /* JADX WARN: Code duplicated, block: B:154:0x0656  */
    /* JADX WARN: Code duplicated, block: B:155:0x0666  */
    /* JADX WARN: Code duplicated, block: B:158:0x04ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x04ef A[EDGE_INSN: B:159:0x04ef->B:119:0x04ef BREAK  A[LOOP:0: B:113:0x04d0->B:117:0x04e5], SYNTHETIC] */
    public static void a(u1.e eVar, b2.d dVar, a aVar, u1.c cVar) {
        Class cls;
        Class cls2;
        String str;
        Class cls3;
        String str2;
        Class cls4;
        Class cls5;
        Class cls6;
        u1.c cVar2;
        int i7;
        int i10;
        b2.d[] dVarArr;
        int length;
        b2.d[] dVarArr2;
        int i11;
        if (dVar.f2450l) {
            eVar.i(25, aVar.a("out"));
            eVar.f(Integer.valueOf(o0.SkipTransientField.f10352a));
            eVar.g(182, f10237f, "isEnabled", "(I)Z");
            eVar.d(154, cVar);
        }
        Class cls7 = Byte.TYPE;
        boolean z10 = aVar.d;
        Class cls8 = Double.TYPE;
        Class cls9 = Float.TYPE;
        String str3 = "long";
        Class cls10 = Long.TYPE;
        Class cls11 = Integer.TYPE;
        Class cls12 = Short.TYPE;
        Class cls13 = cls8;
        Class cls14 = Boolean.TYPE;
        Class cls15 = dVar.f2444e;
        if (z10) {
            str = "boolean";
            cls2 = cls14;
            cls = cls9;
        } else {
            u1.c cVar3 = new u1.c();
            cls = cls9;
            eVar.i(21, aVar.a("notWriteDefaultValue"));
            eVar.d(153, cVar3);
            if (cls15 == cls14) {
                cls2 = cls14;
                eVar.i(21, aVar.a("boolean"));
                eVar.d(153, cVar);
            } else {
                cls2 = cls14;
                if (cls15 == cls7) {
                    eVar.i(21, aVar.a("byte"));
                    eVar.d(153, cVar);
                } else if (cls15 == cls12) {
                    eVar.i(21, aVar.a("short"));
                    eVar.d(153, cVar);
                } else {
                    if (cls15 == cls11) {
                        eVar.i(21, aVar.a("int"));
                        eVar.d(153, cVar);
                    } else if (cls15 == cls10) {
                        str3 = "long";
                        eVar.i(22, aVar.a(str3));
                        eVar.b(9);
                        eVar.b(TarConstants.CHKSUM_OFFSET);
                        eVar.d(153, cVar);
                        str = "boolean";
                    } else {
                        cls = cls;
                        str3 = "long";
                        if (cls15 == cls) {
                            str = "boolean";
                            eVar.i(23, aVar.a("float"));
                            eVar.b(11);
                            eVar.b(149);
                            eVar.d(153, cVar);
                        } else {
                            str = "boolean";
                            if (cls15 == cls13) {
                                eVar.i(24, aVar.a("double"));
                                eVar.b(14);
                                eVar.b(151);
                                eVar.d(153, cVar);
                            }
                        }
                    }
                    eVar.e(cVar3);
                }
            }
            str3 = "long";
            str = "boolean";
            eVar.e(cVar3);
        }
        if (aVar.d) {
            return;
        }
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.i(25, 2);
        eVar.i(25, 6);
        String str4 = "(D)Ljava/lang/Double;";
        String str5 = "java/lang/Double";
        String str6 = "(F)Ljava/lang/Float;";
        String str7 = "java/lang/Float";
        Class cls16 = cls;
        String str8 = "(J)Ljava/lang/Long;";
        String str9 = "java/lang/Long";
        String str10 = str3;
        Class cls17 = cls10;
        String str11 = "(C)Ljava/lang/Character;";
        String str12 = "java/lang/Character";
        Class cls18 = Character.TYPE;
        if (cls15 == cls7) {
            cls3 = cls7;
            str2 = "byte";
            eVar.i(21, aVar.a("byte"));
            eVar.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
            cls4 = cls12;
        } else {
            cls3 = cls7;
            str2 = "byte";
            if (cls15 == cls12) {
                cls4 = cls12;
                eVar.i(21, aVar.a("short"));
                eVar.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            } else {
                cls4 = cls12;
                if (cls15 == cls11) {
                    eVar.i(21, aVar.a("int"));
                    eVar.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                } else if (cls15 == cls18) {
                    cls18 = cls18;
                    eVar.i(21, aVar.a("char"));
                    eVar.g(184, str12, "valueOf", str11);
                } else if (cls15 == cls17) {
                    cls18 = cls18;
                    cls17 = cls17;
                    str11 = str11;
                    eVar.i(22, aVar.b(str10));
                    str12 = str12;
                    eVar.g(184, str9, "valueOf", str8);
                } else if (cls15 == cls16) {
                    cls18 = cls18;
                    cls17 = cls17;
                    str11 = str11;
                    str12 = str12;
                    str8 = str8;
                    cls16 = cls16;
                    eVar.i(23, aVar.a("float"));
                    str9 = str9;
                    eVar.g(184, str7, "valueOf", str6);
                } else if (cls15 == cls13) {
                    cls18 = cls18;
                    cls17 = cls17;
                    str11 = str11;
                    str12 = str12;
                    str8 = str8;
                    str9 = str9;
                    cls16 = cls16;
                    str6 = str6;
                    cls13 = cls13;
                    eVar.i(24, aVar.b("double"));
                    str7 = str7;
                    eVar.g(184, str5, "valueOf", str4);
                } else {
                    Class cls19 = cls2;
                    if (cls15 == cls19) {
                        cls18 = cls18;
                        cls17 = cls17;
                        str11 = str11;
                        str12 = str12;
                        str8 = str8;
                        str9 = str9;
                        cls16 = cls16;
                        str6 = str6;
                        cls13 = cls13;
                        str7 = str7;
                        str4 = str4;
                        cls2 = cls19;
                        eVar.i(21, aVar.a(str));
                        str5 = str5;
                        eVar.g(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                    } else {
                        cls2 = cls19;
                        if (cls15 == BigDecimal.class) {
                            cls18 = cls18;
                            cls17 = cls17;
                            str11 = str11;
                            str12 = str12;
                            str8 = str8;
                            str9 = str9;
                            cls16 = cls16;
                            str6 = str6;
                            cls13 = cls13;
                            str7 = str7;
                            str4 = str4;
                            str5 = str5;
                            eVar.i(25, aVar.a("decimal"));
                        } else if (cls15 == String.class) {
                            cls18 = cls18;
                            cls17 = cls17;
                            str11 = str11;
                            str12 = str12;
                            str8 = str8;
                            str9 = str9;
                            cls16 = cls16;
                            str6 = str6;
                            cls13 = cls13;
                            str7 = str7;
                            str4 = str4;
                            str5 = str5;
                            eVar.i(25, aVar.a("string"));
                        } else if (cls15.isEnum()) {
                            cls18 = cls18;
                            cls17 = cls17;
                            str11 = str11;
                            str12 = str12;
                            str8 = str8;
                            str9 = str9;
                            cls16 = cls16;
                            str6 = str6;
                            cls13 = cls13;
                            str7 = str7;
                            str4 = str4;
                            str5 = str5;
                            eVar.i(25, aVar.a("enum"));
                        } else if (List.class.isAssignableFrom(cls15)) {
                            cls18 = cls18;
                            cls17 = cls17;
                            str11 = str11;
                            str12 = str12;
                            str8 = str8;
                            str9 = str9;
                            cls16 = cls16;
                            str6 = str6;
                            cls13 = cls13;
                            str7 = str7;
                            str4 = str4;
                            str5 = str5;
                            eVar.i(25, aVar.a("list"));
                        } else {
                            cls18 = cls18;
                            cls17 = cls17;
                            str11 = str11;
                            str12 = str12;
                            str8 = str8;
                            str9 = str9;
                            cls16 = cls16;
                            str6 = str6;
                            cls13 = cls13;
                            str7 = str7;
                            str4 = str4;
                            str5 = str5;
                            eVar.i(25, aVar.a("object"));
                        }
                    }
                }
            }
        }
        StringBuilder sb = new StringBuilder("(L");
        String str13 = f10235c;
        String strQ = a0.c.q(sb, str13, ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Z");
        String str14 = f10239h;
        String str15 = "java/lang/Integer";
        eVar.g(182, str14, "apply", strQ);
        eVar.d(153, cVar);
        u1.c cVar4 = new u1.c();
        eVar.i(21, aVar.a("hasNameFilters"));
        eVar.d(153, cVar4);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.i(25, 2);
        eVar.i(25, 6);
        Class cls20 = cls3;
        if (cls15 != cls20) {
            cls5 = cls20;
            Class cls21 = cls4;
            if (cls15 == cls21) {
                cls4 = cls21;
                eVar.i(21, aVar.a("short"));
                eVar.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            } else {
                cls4 = cls21;
                if (cls15 == cls11) {
                    cls6 = cls11;
                    eVar.i(21, aVar.a("int"));
                    eVar.g(184, str15, "valueOf", "(I)Ljava/lang/Integer;");
                } else {
                    cls6 = cls11;
                    Class cls22 = cls18;
                    if (cls15 == cls22) {
                        cls18 = cls22;
                        str15 = str15;
                        eVar.i(21, aVar.a("char"));
                        eVar.g(184, str12, "valueOf", str11);
                    } else {
                        cls18 = cls22;
                        Class cls23 = cls17;
                        String str16 = str11;
                        String str17 = str12;
                        if (cls15 == cls23) {
                            str15 = str15;
                            cls17 = cls23;
                            str11 = str16;
                            eVar.i(22, aVar.b(str10));
                            str12 = str17;
                            eVar.g(184, str9, "valueOf", str8);
                        } else {
                            cls17 = cls23;
                            str11 = str16;
                            str12 = str17;
                            Class cls24 = cls16;
                            String str18 = str8;
                            String str19 = str9;
                            if (cls15 == cls24) {
                                str15 = str15;
                                str8 = str18;
                                cls16 = cls24;
                                eVar.i(23, aVar.a("float"));
                                str9 = str19;
                                eVar.g(184, str7, "valueOf", str6);
                            } else {
                                str8 = str18;
                                str9 = str19;
                                cls16 = cls24;
                                Class cls25 = cls13;
                                String str20 = str6;
                                String str21 = str7;
                                if (cls15 == cls25) {
                                    str15 = str15;
                                    str6 = str20;
                                    cls13 = cls25;
                                    eVar.i(24, aVar.b("double"));
                                    str7 = str21;
                                    eVar.g(184, str5, "valueOf", str4);
                                } else {
                                    str6 = str20;
                                    cls13 = cls25;
                                    str7 = str21;
                                    Class cls26 = cls2;
                                    String str22 = str4;
                                    String str23 = str5;
                                    if (cls15 == cls26) {
                                        str15 = str15;
                                        str4 = str22;
                                        cls2 = cls26;
                                        eVar.i(21, aVar.a(str));
                                        str5 = str23;
                                        eVar.g(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                                    } else {
                                        str4 = str22;
                                        str5 = str23;
                                        cls2 = cls26;
                                        if (cls15 == BigDecimal.class) {
                                            str15 = str15;
                                            eVar.i(25, aVar.a("decimal"));
                                        } else if (cls15 == String.class) {
                                            str15 = str15;
                                            eVar.i(25, aVar.a("string"));
                                        } else if (cls15.isEnum()) {
                                            str15 = str15;
                                            eVar.i(25, aVar.a("enum"));
                                        } else if (List.class.isAssignableFrom(cls15)) {
                                            str15 = str15;
                                            eVar.i(25, aVar.a("list"));
                                        } else {
                                            str15 = str15;
                                            eVar.i(25, aVar.a("object"));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            eVar.g(182, str14, "processKey", a0.c.o("(L", str13, ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;"));
            eVar.i(58, 6);
            eVar.e(cVar4);
            cVar2 = new u1.c();
            if (cls15.isPrimitive()) {
                u1.c cVar5 = new u1.c();
                eVar.i(21, aVar.a("checkValue"));
                eVar.d(154, cVar5);
                i7 = 1;
                eVar.b(1);
                eVar.b(89);
                eVar.i(58, 7);
                eVar.i(58, 8);
                eVar.d(167, cVar2);
                eVar.e(cVar5);
            } else {
                i7 = 1;
            }
            i10 = 0;
            eVar.i(25, 0);
            eVar.i(25, i7);
            eVar.i(25, 0);
            dVarArr = aVar.f10229a;
            length = dVarArr.length;
            while (true) {
                if (i10 < length) {
                    i10 = -1;
                    break;
                }
                dVarArr2 = dVarArr;
                i11 = length;
                if (dVarArr[i10].f2441a.equals(dVar.f2441a)) {
                    break;
                }
                i10++;
                dVarArr = dVarArr2;
                length = i11;
            }
            eVar.f(Integer.valueOf(i10));
            String str24 = "(I)" + b2.c.b(i.class);
            String str25 = f10239h;
            eVar.g(182, str25, "getBeanContext", str24);
            eVar.i(25, 2);
            eVar.i(25, 6);
            if (cls15 == cls5) {
                eVar.i(21, aVar.a(str2));
                eVar.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls4) {
                eVar.i(21, aVar.a("short"));
                eVar.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls6) {
                eVar.i(21, aVar.a("int"));
                eVar.g(184, str15, "valueOf", "(I)Ljava/lang/Integer;");
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls18) {
                eVar.i(21, aVar.a("char"));
                eVar.g(184, str12, "valueOf", str11);
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls17) {
                eVar.i(22, aVar.b(str10));
                eVar.g(184, str9, "valueOf", str8);
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls16) {
                eVar.i(23, aVar.a("float"));
                eVar.g(184, str7, "valueOf", str6);
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls13) {
                eVar.i(24, aVar.b("double"));
                eVar.g(184, str5, "valueOf", str4);
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == cls2) {
                eVar.i(21, aVar.a(str));
                eVar.g(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
                eVar.b(89);
                eVar.i(58, 7);
            } else if (cls15 == BigDecimal.class) {
                eVar.i(25, aVar.a("decimal"));
                eVar.i(58, 7);
                eVar.i(25, 7);
            } else if (cls15 == String.class) {
                eVar.i(25, aVar.a("string"));
                eVar.i(58, 7);
                eVar.i(25, 7);
            } else if (cls15.isEnum()) {
                eVar.i(25, aVar.a("enum"));
                eVar.i(58, 7);
                eVar.i(25, 7);
            } else if (List.class.isAssignableFrom(cls15)) {
                eVar.i(25, aVar.a("list"));
                eVar.i(58, 7);
                eVar.i(25, 7);
            } else {
                eVar.i(25, aVar.a("object"));
                eVar.i(58, 7);
                eVar.i(25, 7);
            }
            eVar.g(182, str25, "processValue", "(L" + f10235c + ";" + b2.c.b(i.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
            eVar.i(58, 8);
            eVar.i(25, 7);
            eVar.i(25, 8);
            eVar.d(165, cVar2);
            j(eVar, dVar, aVar, cVar);
            eVar.d(167, cVar);
            eVar.e(cVar2);
        }
        cls5 = cls20;
        eVar.i(21, aVar.a(str2));
        eVar.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
        cls6 = cls11;
        eVar.g(182, str14, "processKey", a0.c.o("(L", str13, ";Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;"));
        eVar.i(58, 6);
        eVar.e(cVar4);
        cVar2 = new u1.c();
        if (cls15.isPrimitive()) {
            u1.c cVar6 = new u1.c();
            eVar.i(21, aVar.a("checkValue"));
            eVar.d(154, cVar6);
            i7 = 1;
            eVar.b(1);
            eVar.b(89);
            eVar.i(58, 7);
            eVar.i(58, 8);
            eVar.d(167, cVar2);
            eVar.e(cVar6);
        } else {
            i7 = 1;
        }
        i10 = 0;
        eVar.i(25, 0);
        eVar.i(25, i7);
        eVar.i(25, 0);
        dVarArr = aVar.f10229a;
        length = dVarArr.length;
        while (true) {
            if (i10 < length) {
                i10 = -1;
                break;
            }
            dVarArr2 = dVarArr;
            i11 = length;
            if (dVarArr[i10].f2441a.equals(dVar.f2441a)) {
                break;
                break;
            } else {
                i10++;
                dVarArr = dVarArr2;
                length = i11;
            }
        }
        eVar.f(Integer.valueOf(i10));
        String str26 = "(I)" + b2.c.b(i.class);
        String str27 = f10239h;
        eVar.g(182, str27, "getBeanContext", str26);
        eVar.i(25, 2);
        eVar.i(25, 6);
        if (cls15 == cls5) {
            eVar.i(21, aVar.a(str2));
            eVar.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls4) {
            eVar.i(21, aVar.a("short"));
            eVar.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls6) {
            eVar.i(21, aVar.a("int"));
            eVar.g(184, str15, "valueOf", "(I)Ljava/lang/Integer;");
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls18) {
            eVar.i(21, aVar.a("char"));
            eVar.g(184, str12, "valueOf", str11);
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls17) {
            eVar.i(22, aVar.b(str10));
            eVar.g(184, str9, "valueOf", str8);
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls16) {
            eVar.i(23, aVar.a("float"));
            eVar.g(184, str7, "valueOf", str6);
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls13) {
            eVar.i(24, aVar.b("double"));
            eVar.g(184, str5, "valueOf", str4);
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == cls2) {
            eVar.i(21, aVar.a(str));
            eVar.g(184, "java/lang/Boolean", "valueOf", "(Z)Ljava/lang/Boolean;");
            eVar.b(89);
            eVar.i(58, 7);
        } else if (cls15 == BigDecimal.class) {
            eVar.i(25, aVar.a("decimal"));
            eVar.i(58, 7);
            eVar.i(25, 7);
        } else if (cls15 == String.class) {
            eVar.i(25, aVar.a("string"));
            eVar.i(58, 7);
            eVar.i(25, 7);
        } else if (cls15.isEnum()) {
            eVar.i(25, aVar.a("enum"));
            eVar.i(58, 7);
            eVar.i(25, 7);
        } else if (List.class.isAssignableFrom(cls15)) {
            eVar.i(25, aVar.a("list"));
            eVar.i(58, 7);
            eVar.i(25, 7);
        } else {
            eVar.i(25, aVar.a("object"));
            eVar.i(58, 7);
            eVar.i(25, 7);
        }
        eVar.g(182, str27, "processValue", "(L" + f10235c + ";" + b2.c.b(i.class) + "Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object;");
        eVar.i(58, 8);
        eVar.i(25, 7);
        eVar.i(25, 8);
        eVar.d(165, cVar2);
        j(eVar, dVar, aVar, cVar);
        eVar.d(167, cVar);
        eVar.e(cVar2);
    }

    public static void b(b2.d dVar, u1.e eVar, a aVar) {
        Method method = dVar.f2442b;
        Class cls = dVar.f2444e;
        if (method != null) {
            eVar.i(25, aVar.a("entity"));
            Class<?> declaringClass = method.getDeclaringClass();
            eVar.g(declaringClass.isInterface() ? 185 : 182, b2.c.f(declaringClass), method.getName(), b2.c.c(method));
            if (method.getReturnType().equals(cls)) {
                return;
            }
            eVar.h(192, b2.c.f(cls));
            return;
        }
        eVar.i(25, aVar.a("entity"));
        String strF = b2.c.f(dVar.f2446g);
        Field field = dVar.f2443c;
        eVar.a(180, strF, field.getName(), b2.c.b(field.getType()));
        if (field.getType().equals(cls)) {
            return;
        }
        eVar.h(192, b2.c.f(cls));
    }

    public static void c(b2.d dVar, u1.e eVar, a aVar) {
        u1.c cVar = new u1.c();
        eVar.i(25, 0);
        StringBuilder sb = new StringBuilder();
        String str = dVar.f2441a;
        String strQ = a0.c.q(sb, str, "_asm_ser_");
        String str2 = aVar.f10230b;
        String str3 = f10236e;
        eVar.a(180, str2, strQ, str3);
        eVar.d(199, cVar);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.f(u1.f.c(b2.c.b(dVar.f2444e)));
        eVar.g(182, f10235c, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
        eVar.a(181, str2, a0.c.q(new StringBuilder(), str, "_asm_ser_"), str3);
        eVar.e(cVar);
        eVar.i(25, 0);
        eVar.a(180, str2, str + "_asm_ser_", str3);
    }

    public static void d(a aVar, u1.e eVar, b2.d dVar, Class cls) {
        u1.c cVar = new u1.c();
        eVar.i(25, 0);
        StringBuilder sb = new StringBuilder();
        String str = dVar.f2441a;
        String strQ = a0.c.q(sb, str, "_asm_list_item_ser_");
        String str2 = aVar.f10230b;
        String str3 = f10236e;
        eVar.a(180, str2, strQ, str3);
        eVar.d(199, cVar);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.f(u1.f.c(b2.c.b(cls)));
        eVar.g(182, f10235c, "getObjectWriter", "(Ljava/lang/Class;)" + str3);
        eVar.a(181, str2, a0.c.q(new StringBuilder(), str, "_asm_list_item_ser_"), str3);
        eVar.e(cVar);
        eVar.i(25, 0);
        eVar.a(180, str2, str + "_asm_list_item_ser_", str3);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0114  */
    public static void e(b2.d dVar, u1.e eVar, a aVar) {
        int i7;
        int i10;
        int i11;
        int i12;
        String str;
        u1.c cVar = new u1.c();
        u1.c cVar2 = new u1.c();
        u1.c cVar3 = new u1.c();
        u1.c cVar4 = new u1.c();
        eVar.e(cVar);
        t1.b bVarC = dVar.c();
        int iC = bVarC != null ? o0.c(bVarC.serialzeFeatures()) : 0;
        aVar.f10231c.getClass();
        Class cls = dVar.f2444e;
        if (cls == String.class) {
            i10 = o0.WriteMapNullValue.f10352a;
            i11 = o0.WriteNullStringAsEmpty.f10352a;
        } else if (Number.class.isAssignableFrom(cls)) {
            i10 = o0.WriteMapNullValue.f10352a;
            i11 = o0.WriteNullNumberAsZero.f10352a;
        } else {
            if (!Collection.class.isAssignableFrom(cls)) {
                if (Boolean.class == cls) {
                    i10 = o0.WriteMapNullValue.f10352a;
                    i11 = o0.WriteNullBooleanAsFalse.f10352a;
                } else {
                    i7 = o0.E;
                }
                i12 = iC & i7;
                str = f10237f;
                if (i12 == 0) {
                    eVar.i(25, aVar.a("out"));
                    eVar.f(Integer.valueOf(i7));
                    eVar.g(182, str, "isEnabled", "(I)Z");
                    eVar.d(153, cVar2);
                }
                eVar.e(cVar3);
                eVar.i(25, aVar.a("out"));
                eVar.i(21, aVar.a("seperator"));
                eVar.g(182, str, "write", "(I)V");
                i(eVar, aVar);
                eVar.i(25, aVar.a("out"));
                eVar.f(Integer.valueOf(iC));
                if (cls != String.class || cls == Character.class) {
                    eVar.f(Integer.valueOf(o0.WriteNullStringAsEmpty.f10352a));
                } else if (Number.class.isAssignableFrom(cls)) {
                    eVar.f(Integer.valueOf(o0.WriteNullNumberAsZero.f10352a));
                } else if (cls == Boolean.class) {
                    eVar.f(Integer.valueOf(o0.WriteNullBooleanAsFalse.f10352a));
                } else if (Collection.class.isAssignableFrom(cls) || cls.isArray()) {
                    eVar.f(Integer.valueOf(o0.WriteNullListAsEmpty.f10352a));
                } else {
                    eVar.f(0);
                }
                eVar.g(182, str, "writeNull", "(II)V");
                h(eVar, aVar);
                eVar.d(167, cVar4);
                eVar.e(cVar2);
                eVar.e(cVar4);
            }
            i10 = o0.WriteMapNullValue.f10352a;
            i11 = o0.WriteNullListAsEmpty.f10352a;
        }
        i7 = i10 | i11;
        i12 = iC & i7;
        str = f10237f;
        if (i12 == 0) {
            eVar.i(25, aVar.a("out"));
            eVar.f(Integer.valueOf(i7));
            eVar.g(182, str, "isEnabled", "(I)Z");
            eVar.d(153, cVar2);
        }
        eVar.e(cVar3);
        eVar.i(25, aVar.a("out"));
        eVar.i(21, aVar.a("seperator"));
        eVar.g(182, str, "write", "(I)V");
        i(eVar, aVar);
        eVar.i(25, aVar.a("out"));
        eVar.f(Integer.valueOf(iC));
        if (cls != String.class) {
            eVar.f(Integer.valueOf(o0.WriteNullStringAsEmpty.f10352a));
        } else {
            eVar.f(Integer.valueOf(o0.WriteNullStringAsEmpty.f10352a));
        }
        eVar.g(182, str, "writeNull", "(II)V");
        h(eVar, aVar);
        eVar.d(167, cVar4);
        eVar.e(cVar2);
        eVar.e(cVar4);
    }

    public static void f(u1.e eVar, b2.d dVar, a aVar, int i7, char c5) {
        u1.c cVar = new u1.c();
        g(eVar, dVar, aVar, cVar);
        b(dVar, eVar, aVar);
        eVar.i(54, i7);
        a(eVar, dVar, aVar, cVar);
        eVar.i(25, aVar.a("out"));
        eVar.i(21, aVar.a("seperator"));
        eVar.i(25, 6);
        eVar.i(21, i7);
        eVar.g(182, f10237f, "writeFieldValue", "(CLjava/lang/String;" + c5 + ")V");
        h(eVar, aVar);
        eVar.e(cVar);
    }

    public static void g(u1.e eVar, b2.d dVar, a aVar, u1.c cVar) {
        if (!aVar.d) {
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(25, 6);
            StringBuilder sb = new StringBuilder("(L");
            String str = f10235c;
            String strQ = a0.c.q(sb, str, ";Ljava/lang/Object;Ljava/lang/String;)Z");
            String str2 = f10239h;
            eVar.g(182, str2, "applyName", strQ);
            eVar.d(153, cVar);
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.f(dVar.f2449k);
            eVar.g(182, str2, "applyLabel", "(L" + str + ";Ljava/lang/String;)Z");
            eVar.d(153, cVar);
        }
        if (dVar.f2443c == null) {
            eVar.i(25, aVar.a("out"));
            eVar.f(Integer.valueOf(o0.IgnoreNonFieldGetter.f10352a));
            eVar.g(182, f10237f, "isEnabled", "(I)Z");
            eVar.d(154, cVar);
        }
    }

    public static void h(u1.e eVar, a aVar) {
        eVar.i(16, 44);
        eVar.i(54, aVar.a("seperator"));
    }

    public static void i(u1.e eVar, a aVar) {
        boolean z10 = aVar.d;
        String str = f10237f;
        if (z10) {
            eVar.i(25, aVar.a("out"));
            eVar.i(25, 6);
            eVar.g(182, str, "writeFieldNameDirect", "(Ljava/lang/String;)V");
        } else {
            eVar.i(25, aVar.a("out"));
            eVar.i(25, 6);
            eVar.b(3);
            eVar.g(182, str, "writeFieldName", "(Ljava/lang/String;Z)V");
        }
    }

    public static void j(u1.e eVar, b2.d dVar, a aVar, u1.c cVar) {
        int i7;
        boolean z10;
        u1.c cVar2;
        Class cls;
        u1.c cVar3;
        boolean z11;
        String str;
        u1.c cVar4 = new u1.c();
        boolean z12 = aVar.d;
        if (z12) {
            eVar.i(25, aVar.a("object"));
        } else {
            eVar.i(25, 8);
        }
        eVar.b(89);
        eVar.i(58, aVar.a("object"));
        eVar.d(199, cVar4);
        e(dVar, eVar, aVar);
        eVar.d(167, cVar);
        eVar.e(cVar4);
        eVar.i(25, aVar.a("out"));
        eVar.i(21, aVar.a("seperator"));
        eVar.g(182, f10237f, "write", "(I)V");
        i(eVar, aVar);
        u1.c cVar5 = new u1.c();
        u1.c cVar6 = new u1.c();
        Class cls2 = dVar.f2444e;
        boolean zIsPublic = Modifier.isPublic(cls2.getModifiers());
        String str2 = f10235c;
        String str3 = dVar.f2441a;
        int i10 = dVar.f2448i;
        String str4 = aVar.f10230b;
        if (!zIsPublic || v1.l.g(cls2)) {
            i7 = i10;
            z10 = z12;
            cVar2 = cVar5;
            cls = cls2;
            cVar3 = cVar6;
        } else {
            i7 = i10;
            eVar.i(25, aVar.a("object"));
            z10 = z12;
            cls = cls2;
            eVar.g(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            eVar.f(u1.f.c(b2.c.b(cls)));
            eVar.d(166, cVar6);
            c(dVar, eVar, aVar);
            eVar.i(58, aVar.a("fied_ser"));
            u1.c cVar7 = new u1.c();
            u1.c cVar8 = new u1.c();
            eVar.i(25, aVar.a("fied_ser"));
            String str5 = f10239h;
            eVar.h(193, str5);
            eVar.d(153, cVar7);
            boolean z13 = (i7 & o0.DisableCircularReferenceDetect.f10352a) != 0;
            boolean z14 = (i7 & o0.BeanToArray.f10352a) != 0;
            if (z13) {
                z11 = z14;
            } else {
                z11 = z14;
                if (!aVar.f10234g || !z10) {
                    str = z11 ? "writeAsArray" : "write";
                }
                eVar.i(25, aVar.a("fied_ser"));
                eVar.h(192, str5);
                eVar.i(25, 1);
                eVar.i(25, aVar.a("object"));
                eVar.i(25, 6);
                eVar.i(25, 0);
                eVar.a(180, str4, a0.c.q(new StringBuilder(), str3, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
                eVar.f(Integer.valueOf(i7));
                eVar.g(182, str5, str, "(L" + str2 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                eVar.d(167, cVar8);
                eVar.e(cVar7);
                eVar.i(25, aVar.a("fied_ser"));
                eVar.i(25, 1);
                eVar.i(25, aVar.a("object"));
                eVar.i(25, 6);
                eVar.i(25, 0);
                eVar.a(180, str4, a0.c.q(new StringBuilder(), str3, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
                eVar.f(Integer.valueOf(i7));
                eVar.g(185, d, "write", "(L" + str2 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                eVar.e(cVar8);
                cVar2 = cVar5;
                eVar.d(167, cVar2);
                cVar3 = cVar6;
            }
            str = z11 ? "writeAsArrayNonContext" : "writeDirectNonContext";
            eVar.i(25, aVar.a("fied_ser"));
            eVar.h(192, str5);
            eVar.i(25, 1);
            eVar.i(25, aVar.a("object"));
            eVar.i(25, 6);
            eVar.i(25, 0);
            eVar.a(180, str4, a0.c.q(new StringBuilder(), str3, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
            eVar.f(Integer.valueOf(i7));
            eVar.g(182, str5, str, "(L" + str2 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            eVar.d(167, cVar8);
            eVar.e(cVar7);
            eVar.i(25, aVar.a("fied_ser"));
            eVar.i(25, 1);
            eVar.i(25, aVar.a("object"));
            eVar.i(25, 6);
            eVar.i(25, 0);
            eVar.a(180, str4, a0.c.q(new StringBuilder(), str3, "_asm_fieldType"), "Ljava/lang/reflect/Type;");
            eVar.f(Integer.valueOf(i7));
            eVar.g(185, d, "write", "(L" + str2 + ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            eVar.e(cVar8);
            cVar2 = cVar5;
            eVar.d(167, cVar2);
            cVar3 = cVar6;
        }
        eVar.e(cVar3);
        eVar.i(25, 1);
        if (z10) {
            eVar.i(25, aVar.a("object"));
        } else {
            eVar.i(25, 8);
        }
        String str6 = dVar.f2455q;
        if (str6 != null) {
            eVar.f(str6);
            eVar.g(182, str2, "writeWithFormat", "(Ljava/lang/Object;Ljava/lang/String;)V");
        } else {
            eVar.i(25, 6);
            Type type = dVar.f2445f;
            if ((type instanceof Class) && ((Class) type).isPrimitive()) {
                eVar.g(182, str2, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
            } else {
                if (cls == String.class) {
                    eVar.f(u1.f.c(b2.c.b(String.class)));
                } else {
                    eVar.i(25, 0);
                    eVar.a(180, str4, str3 + "_asm_fieldType", "Ljava/lang/reflect/Type;");
                }
                eVar.f(Integer.valueOf(i7));
                eVar.g(182, str2, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
            }
        }
        eVar.e(cVar2);
        h(eVar, aVar);
    }

    public static void k(u1.e eVar, b2.d[] dVarArr, a aVar) {
        String str;
        int i7;
        String str2;
        String str3;
        int i10;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        u1.c cVar;
        String str10;
        int i11;
        int i12;
        int i13;
        u1.c cVar2 = new u1.c();
        int length = dVarArr.length;
        String str11 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
        boolean z10 = aVar.d;
        String str12 = f10239h;
        String str13 = "(L";
        String str14 = f10237f;
        String str15 = f10235c;
        String str16 = "out";
        if (!z10) {
            u1.c cVar3 = new u1.c();
            u1.c cVar4 = new u1.c();
            eVar.i(25, aVar.a("out"));
            eVar.f(Integer.valueOf(o0.PrettyFormat.f10352a));
            eVar.g(182, str14, "isEnabled", "(I)Z");
            eVar.d(154, cVar4);
            int length2 = dVarArr.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length2) {
                    eVar.d(167, cVar3);
                    break;
                } else {
                    if (dVarArr[i14].f2442b != null) {
                        eVar.i(25, aVar.a("out"));
                        eVar.f(Integer.valueOf(o0.IgnoreErrorGetter.f10352a));
                        eVar.g(182, str14, "isEnabled", "(I)Z");
                        eVar.d(153, cVar3);
                        break;
                    }
                    i14++;
                }
            }
            eVar.e(cVar4);
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(25, 3);
            eVar.i(25, 4);
            eVar.i(21, 5);
            eVar.g(183, str12, "write", a0.c.o("(L", str15, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
            eVar.b(177);
            eVar.e(cVar3);
        }
        boolean z11 = aVar.f10234g;
        if (!z11) {
            u1.c cVar5 = new u1.c();
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(21, 5);
            eVar.g(182, str12, "writeReference", a0.c.o("(L", str15, ";Ljava/lang/Object;I)Z"));
            eVar.d(153, cVar5);
            eVar.b(177);
            eVar.e(cVar5);
        }
        if (z10 != 0) {
            str = z11 ? "writeAsArrayNonContext" : "writeAsArray";
        } else {
            str = "writeAsArrayNormal";
        }
        j0 j0Var = aVar.f10231c;
        int i15 = j0Var.f10281a;
        o0 o0Var = o0.BeanToArray;
        int i16 = o0Var.f10352a & i15;
        String str17 = aVar.f10230b;
        if (i16 == 0) {
            u1.c cVar6 = new u1.c();
            eVar.i(25, aVar.a("out"));
            eVar.f(Integer.valueOf(o0Var.f10352a));
            eVar.g(182, str14, "isEnabled", "(I)Z");
            eVar.d(153, cVar6);
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(25, 3);
            eVar.i(25, 4);
            eVar.i(21, 5);
            eVar.g(182, str17, str, a0.c.o("(L", str15, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
            eVar.b(177);
            eVar.e(cVar6);
        } else {
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(25, 3);
            eVar.i(25, 4);
            eVar.i(21, 5);
            eVar.g(182, str17, str, a0.c.o("(L", str15, ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V"));
            eVar.b(177);
        }
        String str18 = "setContext";
        String str19 = "(";
        if (!z11) {
            eVar.i(25, 1);
            StringBuilder sb = new StringBuilder("()");
            String str20 = f10240i;
            sb.append(str20);
            eVar.g(182, str15, "getContext", sb.toString());
            eVar.i(58, aVar.a("parent"));
            eVar.i(25, 1);
            eVar.i(25, aVar.a("parent"));
            eVar.i(25, 2);
            eVar.i(25, 3);
            eVar.f(Integer.valueOf(j0Var.f10281a));
            eVar.g(182, str15, "setContext", "(" + str20 + "Ljava/lang/Object;Ljava/lang/Object;I)V");
        }
        boolean z12 = (j0Var.f10281a & o0.WriteClassName.f10352a) != 0;
        String str21 = "(I)V";
        if (z12 || !z10) {
            u1.c cVar7 = new u1.c();
            u1.c cVar8 = new u1.c();
            u1.c cVar9 = new u1.c();
            if (z12) {
                i7 = 182;
            } else {
                eVar.i(25, 1);
                eVar.i(25, 4);
                eVar.i(25, 2);
                i7 = 182;
                eVar.g(182, str15, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
                eVar.d(153, cVar8);
            }
            eVar.i(25, 4);
            eVar.i(25, 2);
            eVar.g(i7, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
            eVar.d(165, cVar8);
            eVar.e(cVar9);
            eVar.i(25, aVar.a("out"));
            eVar.i(16, 123);
            str2 = r13;
            eVar.g(i7, str14, str2, "(I)V");
            eVar.i(25, 0);
            eVar.i(25, 1);
            String str22 = (String) j0Var.d;
            if (str22 != null) {
                eVar.f(str22);
            } else {
                eVar.b(1);
            }
            eVar.i(25, 2);
            str3 = str12;
            eVar.g(182, str3, "writeClassName", "(L" + str15 + ";Ljava/lang/String;Ljava/lang/Object;)V");
            eVar.i(16, 44);
            eVar.d(167, cVar7);
            eVar.e(cVar8);
            eVar.i(16, 123);
            eVar.e(cVar7);
        } else {
            eVar.i(16, 123);
            str11 = ";Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V";
            str3 = str12;
            str2 = "write";
        }
        String str23 = "seperator";
        eVar.i(54, aVar.a("seperator"));
        if (z10 == 0) {
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(21, aVar.a("seperator"));
            i10 = 182;
            eVar.g(182, str3, "writeBefore", a0.c.q(new StringBuilder("(L"), str15, ";Ljava/lang/Object;C)C"));
            eVar.i(54, aVar.a("seperator"));
        } else {
            i10 = 182;
        }
        if (z10 == 0) {
            eVar.i(25, aVar.a("out"));
            eVar.g(i10, str14, "isNotWriteDefaultValue", "()Z");
            eVar.i(54, aVar.a("notWriteDefaultValue"));
            eVar.i(25, 1);
            eVar.i(25, 0);
            StringBuilder sb2 = new StringBuilder("(");
            String str24 = j;
            eVar.g(182, str15, "checkValue", a0.c.q(sb2, str24, ")Z"));
            eVar.i(54, aVar.a("checkValue"));
            eVar.i(25, 1);
            eVar.i(25, 0);
            eVar.g(182, str15, "hasNameFilters", a0.c.o("(", str24, ")Z"));
            eVar.i(54, aVar.a("hasNameFilters"));
        }
        int i17 = length;
        int i18 = 0;
        while (i18 < i17) {
            b2.d dVar = dVarArr[i18];
            Class cls = dVar.f2444e;
            int i19 = i18;
            eVar.f(dVar.f2441a);
            int i20 = i17;
            eVar.i(58, 6);
            if (cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE) {
                str2 = str2;
                str23 = str23;
                j0Var = j0Var;
                str4 = str19;
                str16 = str16;
                str14 = str14;
                str3 = str3;
                str5 = str21;
                str6 = str13;
                f(eVar, dVar, aVar, aVar.a(cls.getName()), 'I');
            } else {
                if (cls == Long.TYPE) {
                    u1.c cVar10 = new u1.c();
                    g(eVar, dVar, aVar, cVar10);
                    b(dVar, eVar, aVar);
                    str4 = str19;
                    str6 = str13;
                    eVar.i(55, aVar.b("long"));
                    a(eVar, dVar, aVar, cVar10);
                    eVar.i(25, aVar.a(str16));
                    eVar.i(21, aVar.a(str23));
                    eVar.i(25, 6);
                    eVar.i(22, aVar.b("long"));
                    eVar.g(182, str14, "writeFieldValue", "(CLjava/lang/String;J)V");
                    h(eVar, aVar);
                    eVar.e(cVar10);
                } else {
                    str4 = str19;
                    str6 = str13;
                    if (cls == Float.TYPE) {
                        u1.c cVar11 = new u1.c();
                        g(eVar, dVar, aVar, cVar11);
                        b(dVar, eVar, aVar);
                        eVar.i(56, aVar.a("float"));
                        a(eVar, dVar, aVar, cVar11);
                        eVar.i(25, aVar.a(str16));
                        eVar.i(21, aVar.a(str23));
                        eVar.i(25, 6);
                        eVar.i(23, aVar.a("float"));
                        eVar.g(182, str14, "writeFieldValue", "(CLjava/lang/String;F)V");
                        h(eVar, aVar);
                        eVar.e(cVar11);
                    } else if (cls == Double.TYPE) {
                        u1.c cVar12 = new u1.c();
                        g(eVar, dVar, aVar, cVar12);
                        b(dVar, eVar, aVar);
                        eVar.i(57, aVar.b("double"));
                        a(eVar, dVar, aVar, cVar12);
                        eVar.i(25, aVar.a(str16));
                        eVar.i(21, aVar.a(str23));
                        eVar.i(25, 6);
                        eVar.i(24, aVar.b("double"));
                        eVar.g(182, str14, "writeFieldValue", "(CLjava/lang/String;D)V");
                        h(eVar, aVar);
                        eVar.e(cVar12);
                    } else if (cls == Boolean.TYPE) {
                        f(eVar, dVar, aVar, aVar.a("boolean"), 'Z');
                    } else if (cls == Character.TYPE) {
                        f(eVar, dVar, aVar, aVar.a("char"), 'C');
                    } else if (cls == String.class) {
                        u1.c cVar13 = new u1.c();
                        if (dVar.f2441a.equals((String) j0Var.d)) {
                            eVar.i(25, 1);
                            eVar.i(25, 4);
                            eVar.i(25, 2);
                            eVar.g(182, str15, "isWriteClassName", "(Ljava/lang/reflect/Type;Ljava/lang/Object;)Z");
                            eVar.d(154, cVar13);
                        }
                        g(eVar, dVar, aVar, cVar13);
                        b(dVar, eVar, aVar);
                        eVar.i(58, aVar.a("string"));
                        a(eVar, dVar, aVar, cVar13);
                        u1.c cVar14 = new u1.c();
                        u1.c cVar15 = new u1.c();
                        eVar.i(25, aVar.a("string"));
                        eVar.d(199, cVar14);
                        e(dVar, eVar, aVar);
                        eVar.d(167, cVar15);
                        eVar.e(cVar14);
                        if ("trim".equals(dVar.f2455q)) {
                            eVar.i(25, aVar.a("string"));
                            eVar.g(182, "java/lang/String", "trim", "()Ljava/lang/String;");
                            eVar.i(58, aVar.a("string"));
                        }
                        if (z10 != 0) {
                            eVar.i(25, aVar.a(str16));
                            eVar.i(21, aVar.a(str23));
                            eVar.i(25, 6);
                            eVar.i(25, aVar.a("string"));
                            eVar.g(182, str14, "writeFieldValueStringWithDoubleQuoteCheck", "(CLjava/lang/String;Ljava/lang/String;)V");
                        } else {
                            eVar.i(25, aVar.a(str16));
                            eVar.i(21, aVar.a(str23));
                            eVar.i(25, 6);
                            eVar.i(25, aVar.a("string"));
                            eVar.g(182, str14, "writeFieldValue", "(CLjava/lang/String;Ljava/lang/String;)V");
                        }
                        h(eVar, aVar);
                        eVar.e(cVar15);
                        eVar.e(cVar13);
                        str5 = str21;
                    } else {
                        j0Var = j0Var;
                        str3 = str3;
                        if (cls == BigDecimal.class) {
                            u1.c cVar16 = new u1.c();
                            g(eVar, dVar, aVar, cVar16);
                            b(dVar, eVar, aVar);
                            eVar.i(58, aVar.a("decimal"));
                            a(eVar, dVar, aVar, cVar16);
                            u1.c cVar17 = new u1.c();
                            u1.c cVar18 = new u1.c();
                            u1.c cVar19 = new u1.c();
                            eVar.e(cVar17);
                            eVar.i(25, aVar.a("decimal"));
                            eVar.d(199, cVar18);
                            e(dVar, eVar, aVar);
                            eVar.d(167, cVar19);
                            eVar.e(cVar18);
                            eVar.i(25, aVar.a(str16));
                            eVar.i(21, aVar.a(str23));
                            eVar.i(25, 6);
                            eVar.i(25, aVar.a("decimal"));
                            eVar.g(182, str14, "writeFieldValue", "(CLjava/lang/String;Ljava/math/BigDecimal;)V");
                            h(eVar, aVar);
                            eVar.d(167, cVar19);
                            eVar.e(cVar19);
                            eVar.e(cVar16);
                            str2 = str2;
                            str23 = str23;
                            str16 = str16;
                            str14 = str14;
                            str5 = str21;
                        } else {
                            boolean zIsAssignableFrom = List.class.isAssignableFrom(cls);
                            int i21 = dVar.f2448i;
                            if (zIsAssignableFrom) {
                                Type typeD = b2.q.D(dVar.f2445f);
                                Class cls2 = typeD instanceof Class ? (Class) typeD : null;
                                if (cls2 == Object.class || cls2 == Serializable.class) {
                                    cls2 = null;
                                }
                                u1.c cVar20 = new u1.c();
                                u1.c cVar21 = new u1.c();
                                u1.c cVar22 = new u1.c();
                                g(eVar, dVar, aVar, cVar20);
                                b(dVar, eVar, aVar);
                                eVar.h(192, "java/util/List");
                                Class cls3 = cls2;
                                eVar.i(58, aVar.a("list"));
                                a(eVar, dVar, aVar, cVar20);
                                eVar.i(25, aVar.a("list"));
                                eVar.d(199, cVar21);
                                e(dVar, eVar, aVar);
                                eVar.d(167, cVar22);
                                eVar.e(cVar21);
                                eVar.i(25, aVar.a(str16));
                                eVar.i(21, aVar.a(str23));
                                eVar.g(182, str14, str2, str21);
                                i(eVar, aVar);
                                eVar.i(25, aVar.a("list"));
                                eVar.g(185, "java/util/List", "size", "()I");
                                eVar.i(54, aVar.a("size"));
                                u1.c cVar23 = new u1.c();
                                u1.c cVar24 = new u1.c();
                                String str25 = str23;
                                eVar.i(21, aVar.a("size"));
                                eVar.b(3);
                                eVar.d(160, cVar23);
                                eVar.i(25, aVar.a(str16));
                                eVar.f(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI);
                                eVar.g(182, str14, str2, "(Ljava/lang/String;)V");
                                eVar.d(167, cVar24);
                                eVar.e(cVar23);
                                if (z11) {
                                    str18 = str18;
                                } else {
                                    eVar.i(25, 1);
                                    eVar.i(25, aVar.a("list"));
                                    eVar.i(25, 6);
                                    str18 = str18;
                                    eVar.g(182, str15, str18, "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                }
                                if (typeD != String.class || z10 == 0) {
                                    eVar.i(25, aVar.a(str16));
                                    eVar.i(16, 91);
                                    eVar.g(182, str14, str2, str21);
                                    u1.c cVar25 = new u1.c();
                                    u1.c cVar26 = new u1.c();
                                    u1.c cVar27 = new u1.c();
                                    eVar.b(3);
                                    String str26 = str15;
                                    eVar.i(54, aVar.a("i"));
                                    eVar.e(cVar25);
                                    eVar.i(21, aVar.a("i"));
                                    eVar.i(21, aVar.a("size"));
                                    eVar.d(162, cVar27);
                                    eVar.i(21, aVar.a("i"));
                                    eVar.d(153, cVar26);
                                    eVar.i(25, aVar.a(str16));
                                    eVar.i(16, 44);
                                    eVar.g(182, str14, str2, str21);
                                    eVar.e(cVar26);
                                    eVar.i(25, aVar.a("list"));
                                    eVar.i(21, aVar.a("i"));
                                    eVar.g(185, "java/util/List", "get", "(I)Ljava/lang/Object;");
                                    eVar.i(58, aVar.a("list_item"));
                                    u1.c cVar28 = new u1.c();
                                    u1.c cVar29 = new u1.c();
                                    eVar.i(25, aVar.a("list_item"));
                                    eVar.d(199, cVar29);
                                    eVar.i(25, aVar.a(str16));
                                    eVar.g(182, str14, "writeNull", "()V");
                                    eVar.d(167, cVar28);
                                    eVar.e(cVar29);
                                    u1.c cVar30 = new u1.c();
                                    u1.c cVar31 = new u1.c();
                                    String str27 = str14;
                                    String str28 = str21;
                                    if (cls3 == null || !Modifier.isPublic(cls3.getModifiers())) {
                                        cVar28 = cVar28;
                                        str7 = str11;
                                        str8 = str3;
                                        str9 = str2;
                                        cVar = cVar30;
                                        cVar31 = cVar31;
                                        str10 = str6;
                                        str15 = str26;
                                    } else {
                                        eVar.i(25, aVar.a("list_item"));
                                        eVar.g(182, "java/lang/Object", "getClass", "()Ljava/lang/Class;");
                                        eVar.f(u1.f.c(b2.c.b(cls3)));
                                        eVar.d(166, cVar31);
                                        d(aVar, eVar, dVar, cls3);
                                        eVar.i(58, aVar.a("list_item_desc"));
                                        u1.c cVar32 = new u1.c();
                                        u1.c cVar33 = new u1.c();
                                        if (z10 != 0) {
                                            String str29 = (!z11 || z10 == 0) ? str2 : "writeDirectNonContext";
                                            cls3 = cls3;
                                            eVar.i(25, aVar.a("list_item_desc"));
                                            str8 = str3;
                                            eVar.h(193, str8);
                                            eVar.d(153, cVar32);
                                            eVar.i(25, aVar.a("list_item_desc"));
                                            eVar.h(192, str8);
                                            eVar.i(25, 1);
                                            eVar.i(25, aVar.a("list_item"));
                                            if (z11) {
                                                eVar.b(1);
                                            } else {
                                                eVar.i(21, aVar.a("i"));
                                                eVar.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                            }
                                            eVar.f(u1.f.c(b2.c.b(cls3)));
                                            eVar.f(Integer.valueOf(i21));
                                            str10 = str6;
                                            StringBuilder sb3 = new StringBuilder(str10);
                                            str15 = str26;
                                            sb3.append(str15);
                                            sb3.append(str11);
                                            eVar.g(182, str8, str29, sb3.toString());
                                            eVar.d(167, cVar33);
                                            eVar.e(cVar32);
                                        } else {
                                            cls3 = cls3;
                                            str8 = str3;
                                            str10 = str6;
                                            str15 = str26;
                                        }
                                        eVar.i(25, aVar.a("list_item_desc"));
                                        eVar.i(25, 1);
                                        eVar.i(25, aVar.a("list_item"));
                                        if (z11) {
                                            eVar.b(1);
                                        } else {
                                            eVar.i(21, aVar.a("i"));
                                            eVar.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                        }
                                        eVar.f(u1.f.c(b2.c.b(cls3)));
                                        eVar.f(Integer.valueOf(i21));
                                        StringBuilder sb4 = new StringBuilder(str10);
                                        sb4.append(str15);
                                        str7 = str11;
                                        sb4.append(str7);
                                        str9 = str2;
                                        eVar.g(185, d, str9, sb4.toString());
                                        eVar.e(cVar33);
                                        cVar = cVar30;
                                        eVar.d(167, cVar);
                                    }
                                    eVar.e(cVar31);
                                    eVar.i(25, 1);
                                    eVar.i(25, aVar.a("list_item"));
                                    if (z11) {
                                        eVar.b(1);
                                    } else {
                                        eVar.i(21, aVar.a("i"));
                                        eVar.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    }
                                    if (cls3 == null || !Modifier.isPublic(cls3.getModifiers())) {
                                        eVar.g(182, str15, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;)V");
                                    } else {
                                        eVar.f(u1.f.c(b2.c.b((Class) typeD)));
                                        eVar.f(Integer.valueOf(i21));
                                        eVar.g(182, str15, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                    }
                                    eVar.e(cVar);
                                    eVar.e(cVar28);
                                    int iA = aVar.a("i");
                                    v1.m mVar = eVar.f9548g;
                                    mVar.e(132);
                                    i11 = 1;
                                    mVar.c(iA, 1);
                                    eVar.d(167, cVar25);
                                    eVar.e(cVar27);
                                    str16 = str16;
                                    i12 = 25;
                                    eVar.i(25, aVar.a(str16));
                                    eVar.i(16, 93);
                                    str14 = str27;
                                    str5 = str28;
                                    i13 = 182;
                                    eVar.g(182, str14, str9, str5);
                                } else {
                                    eVar.i(25, aVar.a(str16));
                                    eVar.i(25, aVar.a("list"));
                                    eVar.g(182, str14, str2, "(Ljava/util/List;)V");
                                    String str30 = str16;
                                    str9 = str2;
                                    str16 = str30;
                                    i13 = 182;
                                    i12 = 25;
                                    str14 = str14;
                                    str5 = str21;
                                    str7 = str11;
                                    str10 = str6;
                                    str8 = str3;
                                    i11 = 1;
                                }
                                eVar.i(i12, i11);
                                eVar.g(i13, str15, "popContext", "()V");
                                eVar.e(cVar24);
                                h(eVar, aVar);
                                eVar.e(cVar22);
                                eVar.e(cVar20);
                                str11 = str7;
                                str3 = str8;
                                str2 = str9;
                                str6 = str10;
                                str23 = str25;
                            } else {
                                String str31 = str16;
                                str2 = str2;
                                str16 = str31;
                                String str32 = str23;
                                str14 = str14;
                                str5 = str21;
                                String str33 = str11;
                                if (cls.isEnum()) {
                                    u1.c cVar34 = new u1.c();
                                    u1.c cVar35 = new u1.c();
                                    u1.c cVar36 = new u1.c();
                                    g(eVar, dVar, aVar, cVar36);
                                    b(dVar, eVar, aVar);
                                    str11 = str33;
                                    eVar.h(192, "java/lang/Enum");
                                    eVar.i(58, aVar.a("enum"));
                                    a(eVar, dVar, aVar, cVar36);
                                    eVar.i(25, aVar.a("enum"));
                                    eVar.d(199, cVar34);
                                    e(dVar, eVar, aVar);
                                    eVar.d(167, cVar35);
                                    eVar.e(cVar34);
                                    if (z10 != 0) {
                                        str3 = str3;
                                        str6 = str6;
                                        eVar.i(25, aVar.a(str16));
                                        str23 = str32;
                                        eVar.i(21, aVar.a(str23));
                                        eVar.i(25, 6);
                                        eVar.i(25, aVar.a("enum"));
                                        eVar.g(182, "java/lang/Enum", "name", "()Ljava/lang/String;");
                                        eVar.g(182, str14, "writeFieldValueStringWithDoubleQuote", "(CLjava/lang/String;Ljava/lang/String;)V");
                                    } else {
                                        str3 = str3;
                                        str6 = str6;
                                        str23 = str32;
                                        eVar.i(25, aVar.a(str16));
                                        eVar.i(21, aVar.a(str23));
                                        eVar.g(182, str14, str2, str5);
                                        eVar.i(25, aVar.a(str16));
                                        eVar.i(25, 6);
                                        eVar.b(3);
                                        eVar.g(182, str14, "writeFieldName", "(Ljava/lang/String;Z)V");
                                        eVar.i(25, 1);
                                        eVar.i(25, aVar.a("enum"));
                                        eVar.i(25, 6);
                                        eVar.f(u1.f.c(b2.c.b(dVar.f2444e)));
                                        eVar.f(Integer.valueOf(i21));
                                        eVar.g(182, str15, "writeWithFieldName", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/reflect/Type;I)V");
                                    }
                                    h(eVar, aVar);
                                    eVar.e(cVar35);
                                    eVar.e(cVar36);
                                } else {
                                    str11 = str33;
                                    str3 = str3;
                                    str2 = str2;
                                    str6 = str6;
                                    str23 = str32;
                                    u1.c cVar37 = new u1.c();
                                    g(eVar, dVar, aVar, cVar37);
                                    b(dVar, eVar, aVar);
                                    eVar.i(58, aVar.a("object"));
                                    a(eVar, dVar, aVar, cVar37);
                                    j(eVar, dVar, aVar, cVar37);
                                    eVar.e(cVar37);
                                }
                            }
                        }
                    }
                }
                str5 = str21;
            }
            String str34 = str23;
            i18 = i19 + 1;
            str23 = str34;
            str16 = str16;
            str21 = str5;
            i17 = i20;
            str19 = str4;
            str13 = str6;
            str3 = str3;
            str2 = str2;
            str14 = str14;
            j0Var = j0Var;
        }
        String str35 = str2;
        String str36 = str23;
        String str37 = str19;
        String str38 = str16;
        String str39 = str14;
        String str40 = str3;
        String str41 = str21;
        String str42 = str13;
        if (z10 == 0) {
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 2);
            eVar.i(21, aVar.a(str36));
            eVar.g(182, str40, "writeAfter", a0.c.q(new StringBuilder(str42), str15, ";Ljava/lang/Object;C)C"));
            eVar.i(54, aVar.a(str36));
        }
        u1.c cVar38 = new u1.c();
        u1.c cVar39 = new u1.c();
        eVar.i(21, aVar.a(str36));
        eVar.c(16, 123);
        eVar.d(160, cVar38);
        eVar.i(25, aVar.a(str38));
        eVar.i(16, 123);
        eVar.g(182, str39, str35, str41);
        eVar.e(cVar38);
        eVar.i(25, aVar.a(str38));
        eVar.i(16, 125);
        eVar.g(182, str39, str35, str41);
        eVar.e(cVar39);
        eVar.e(cVar2);
        if (z11) {
            return;
        }
        eVar.i(25, 1);
        eVar.i(25, aVar.a("parent"));
        eVar.g(182, str15, str18, a0.c.q(new StringBuilder(str37), f10240i, ")V"));
    }
}
