package w1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeSet;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.commons.io.IOUtils;
import x1.j0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f9895c = b2.c.f(v1.b.class);
    public static final String d = b2.c.f(v1.e.class);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b2.b f9896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicLong f9897b = new AtomicLong();

    public a(b2.b bVar) {
        this.f9896a = bVar;
    }

    public static void a(j0 j0Var, u1.e eVar, boolean z10) {
        int length = ((b2.d[]) j0Var.f10284e).length;
        for (int i7 = 0; i7 < length; i7++) {
            u1.c cVar = new u1.c();
            if (z10) {
                eVar.i(21, j0Var.f("_asm_flag_" + (i7 / 32)));
                eVar.f(Integer.valueOf(1 << i7));
                eVar.b(126);
                eVar.d(153, cVar);
            }
            b2.d dVar = ((b2.d[]) j0Var.f10284e)[i7];
            Class cls = dVar.f2444e;
            if (cls == Boolean.TYPE || cls == Byte.TYPE || cls == Short.TYPE || cls == Integer.TYPE || cls == Character.TYPE) {
                eVar.i(25, j0Var.f("instance"));
                eVar.i(21, j0Var.g(dVar));
                k(eVar, dVar);
            } else if (cls == Long.TYPE) {
                eVar.i(25, j0Var.f("instance"));
                eVar.i(22, j0Var.h(dVar));
                Method method = dVar.f2442b;
                if (method != null) {
                    Class cls2 = ((b2.i) j0Var.f10285f).f2476b;
                    if (cls2 == null) {
                        cls2 = (Class) j0Var.f10282b;
                    }
                    eVar.g(182, b2.c.f(cls2), method.getName(), b2.c.c(method));
                    if (!method.getReturnType().equals(Void.TYPE)) {
                        eVar.b(87);
                    }
                } else {
                    eVar.a(181, b2.c.f(dVar.f2446g), dVar.f2443c.getName(), b2.c.b(dVar.f2444e));
                }
            } else if (cls == Float.TYPE) {
                eVar.i(25, j0Var.f("instance"));
                eVar.i(23, j0Var.g(dVar));
                k(eVar, dVar);
            } else if (cls == Double.TYPE) {
                eVar.i(25, j0Var.f("instance"));
                eVar.i(24, j0Var.h(dVar));
                k(eVar, dVar);
            } else if (cls == String.class || cls.isEnum() || !Collection.class.isAssignableFrom(cls)) {
                eVar.i(25, j0Var.f("instance"));
                eVar.i(25, j0Var.g(dVar));
                k(eVar, dVar);
            } else {
                eVar.i(25, j0Var.f("instance"));
                if (b2.q.A(dVar.f2445f) == String.class) {
                    eVar.i(25, j0Var.g(dVar));
                    eVar.h(192, b2.c.f(cls));
                } else {
                    eVar.i(25, j0Var.g(dVar));
                }
                k(eVar, dVar);
            }
            if (z10) {
                eVar.e(cVar);
            }
        }
    }

    public static void b(j0 j0Var, u1.e eVar) {
        b2.i iVar = (b2.i) j0Var.f10285f;
        Constructor constructor = iVar.f2477c;
        boolean zIsPublic = Modifier.isPublic(constructor.getModifiers());
        Class cls = (Class) j0Var.f10282b;
        if (zIsPublic) {
            Class cls2 = iVar.f2476b;
            if (cls2 != null) {
                cls = cls2;
            }
            eVar.h(187, b2.c.f(cls));
            eVar.b(89);
            eVar.g(183, b2.c.f(constructor.getDeclaringClass()), "<init>", "()V");
        } else {
            eVar.i(25, 0);
            eVar.i(25, 1);
            eVar.i(25, 0);
            eVar.a(180, b2.c.f(m.class), "clazz", "Ljava/lang/Class;");
            eVar.g(183, b2.c.f(m.class), "createInstance", a0.c.q(new StringBuilder("(L"), f9895c, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;"));
            Class cls3 = iVar.f2476b;
            if (cls3 != null) {
                cls = cls3;
            }
            eVar.h(192, b2.c.f(cls));
        }
        eVar.i(58, j0Var.f("instance"));
    }

    public static void c(j0 j0Var, u1.e eVar, b2.d dVar, Class cls, int i7) {
        int i10;
        g(j0Var, eVar, dVar);
        u1.c cVar = new u1.c();
        u1.c cVar2 = new u1.c();
        int i11 = v1.c.SupportArrayToBean.f9748a;
        int i12 = dVar.j;
        int i13 = i11 & i12;
        String str = f9895c;
        String str2 = dVar.f2441a;
        Class cls2 = dVar.f2444e;
        Type type = dVar.f2445f;
        if (i13 != 0) {
            eVar.b(89);
            eVar.h(193, b2.c.f(m.class));
            eVar.d(153, cVar);
            eVar.h(192, b2.c.f(m.class));
            eVar.i(25, 1);
            if (type instanceof Class) {
                eVar.f(u1.f.c(b2.c.b(cls2)));
                i10 = 182;
            } else {
                eVar.i(25, 0);
                eVar.f(Integer.valueOf(i7));
                i10 = 182;
                eVar.g(182, b2.c.f(m.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            }
            eVar.f(str2);
            eVar.f(Integer.valueOf(i12));
            eVar.g(i10, b2.c.f(m.class), "deserialze", a0.c.o("(L", str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"));
            eVar.h(192, b2.c.f(cls));
            eVar.i(58, j0Var.g(dVar));
            eVar.d(167, cVar2);
            eVar.e(cVar);
        }
        eVar.i(25, 1);
        if (type instanceof Class) {
            eVar.f(u1.f.c(b2.c.b(cls2)));
        } else {
            eVar.i(25, 0);
            eVar.f(Integer.valueOf(i7));
            eVar.g(182, b2.c.f(m.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
        }
        eVar.f(str2);
        eVar.g(185, b2.c.f(r.class), "deserialze", a0.c.o("(L", str, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
        eVar.h(192, b2.c.f(cls));
        eVar.i(58, j0Var.g(dVar));
        eVar.e(cVar2);
    }

    public static void d(j0 j0Var, u1.e eVar, u1.c cVar) {
        eVar.c(21, j0Var.f("matchedCount"));
        eVar.d(158, cVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, d, "token", "()I");
        eVar.f(13);
        eVar.d(160, cVar);
        j(j0Var, eVar);
    }

    public static void e(u1.a aVar, j0 j0Var) {
        String str;
        String str2;
        String str3;
        char c5;
        char c10;
        char c11;
        String str4 = "(L";
        StringBuilder sb = new StringBuilder("(L");
        String str5 = f9895c;
        u1.e eVar = new u1.e(aVar, "deserialzeArrayMapping", a0.c.q(sb, str5, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"), null);
        n(j0Var, eVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.i(25, 1);
        String str6 = "()";
        StringBuilder sb2 = new StringBuilder("()");
        Class<v1.m> cls = v1.m.class;
        sb2.append(b2.c.b(cls));
        eVar.g(182, str5, "getSymbolTable", sb2.toString());
        String str7 = "(";
        String str8 = "(" + b2.c.b(cls) + ")Ljava/lang/String;";
        String str9 = d;
        eVar.g(182, str9, "scanTypeName", str8);
        eVar.i(58, j0Var.f("typeName"));
        u1.c cVar = new u1.c();
        eVar.i(25, j0Var.f("typeName"));
        eVar.d(198, cVar);
        eVar.i(25, 1);
        eVar.g(182, str5, "getConfig", "()" + b2.c.b(v1.l.class));
        eVar.i(25, 0);
        Class<m> cls2 = m.class;
        eVar.a(180, b2.c.f(cls2), "beanInfo", b2.c.b(b2.i.class));
        eVar.i(25, j0Var.f("typeName"));
        eVar.g(184, b2.c.f(cls2), "getSeeAlso", "(" + b2.c.b(v1.l.class) + b2.c.b(b2.i.class) + "Ljava/lang/String;)" + b2.c.b(cls2));
        eVar.i(58, j0Var.f("userTypeDeser"));
        eVar.i(25, j0Var.f("userTypeDeser"));
        eVar.h(193, b2.c.f(cls2));
        eVar.d(153, cVar);
        eVar.i(25, j0Var.f("userTypeDeser"));
        eVar.i(25, 1);
        eVar.i(25, 2);
        eVar.i(25, 3);
        eVar.i(25, 4);
        eVar.g(182, b2.c.f(cls2), "deserialzeArrayMapping", a0.c.o("(L", str5, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"));
        eVar.b(176);
        eVar.e(cVar);
        b(j0Var, eVar);
        b2.d[] dVarArr = ((b2.i) j0Var.f10285f).f2482i;
        int length = dVarArr.length;
        int i7 = 0;
        while (true) {
            b2.d[] dVarArr2 = dVarArr;
            Class<v1.m> cls3 = cls;
            Class<m> cls4 = cls2;
            String str10 = str7;
            if (i7 >= length) {
                a(j0Var, eVar, false);
                u1.c cVar2 = new u1.c();
                u1.c cVar3 = new u1.c();
                u1.c cVar4 = new u1.c();
                u1.c cVar5 = new u1.c();
                eVar.i(25, j0Var.f("lexer"));
                eVar.g(182, str9, "getCurrent", "()C");
                eVar.b(89);
                eVar.i(54, j0Var.f("ch"));
                eVar.i(16, 44);
                eVar.d(160, cVar3);
                eVar.i(25, j0Var.f("lexer"));
                eVar.g(182, str9, "next", "()C");
                eVar.b(87);
                eVar.i(25, j0Var.f("lexer"));
                eVar.f(16);
                eVar.g(182, str9, "setToken", "(I)V");
                eVar.d(167, cVar5);
                eVar.e(cVar3);
                eVar.i(21, j0Var.f("ch"));
                eVar.i(16, 93);
                eVar.d(160, cVar4);
                eVar.i(25, j0Var.f("lexer"));
                eVar.g(182, str9, "next", "()C");
                eVar.b(87);
                eVar.i(25, j0Var.f("lexer"));
                eVar.f(15);
                eVar.g(182, str9, "setToken", "(I)V");
                eVar.d(167, cVar5);
                eVar.e(cVar4);
                eVar.i(21, j0Var.f("ch"));
                eVar.i(16, 26);
                eVar.d(160, cVar2);
                eVar.i(25, j0Var.f("lexer"));
                eVar.g(182, str9, "next", "()C");
                eVar.b(87);
                eVar.i(25, j0Var.f("lexer"));
                eVar.f(20);
                eVar.g(182, str9, "setToken", "(I)V");
                eVar.d(167, cVar5);
                eVar.e(cVar2);
                eVar.i(25, j0Var.f("lexer"));
                eVar.f(16);
                eVar.g(182, str9, "nextToken", "(I)V");
                eVar.e(cVar5);
                eVar.i(25, j0Var.f("instance"));
                eVar.b(176);
                int i10 = j0Var.f10281a;
                eVar.f9549h = 5;
                eVar.f9550i = i10;
                return;
            }
            boolean z10 = i7 == length + (-1);
            int i11 = length;
            int i12 = z10 ? 93 : 44;
            boolean z11 = z10;
            b2.d dVar = dVarArr2[i7];
            int i13 = i7;
            Class cls5 = dVar.f2444e;
            if (cls5 == Byte.TYPE || cls5 == Short.TYPE || cls5 == Integer.TYPE) {
                str = str4;
                str2 = str5;
                str3 = str6;
                str10 = str10;
                i13 = i13;
                c5 = 184;
                eVar.i(25, j0Var.f("lexer"));
                eVar.i(16, i12);
                eVar.g(182, str9, "scanInt", "(C)I");
                eVar.i(54, j0Var.g(dVar));
            } else {
                str = str4;
                str2 = str5;
                str3 = str6;
                if (cls5 == Byte.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanInt", "(C)I");
                    eVar.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar6 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar6);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar6);
                } else if (cls5 == Short.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanInt", "(C)I");
                    eVar.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar7 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar7);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar7);
                } else if (cls5 == Integer.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanInt", "(C)I");
                    eVar.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar8 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar8);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar8);
                } else if (cls5 == Long.TYPE) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanLong", "(C)J");
                    eVar.i(55, j0Var.h(dVar));
                } else if (cls5 == Long.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanLong", "(C)J");
                    eVar.g(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar9 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar9);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar9);
                } else if (cls5 == Boolean.TYPE) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanBoolean", "(C)Z");
                    eVar.i(54, j0Var.g(dVar));
                } else if (cls5 == Float.TYPE) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanFloat", "(C)F");
                    eVar.i(56, j0Var.g(dVar));
                } else if (cls5 == Float.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanFloat", "(C)F");
                    eVar.g(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar10 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar10);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar10);
                } else if (cls5 == Double.TYPE) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanDouble", "(C)D");
                    eVar.i(57, j0Var.h(dVar));
                } else if (cls5 == Double.class) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanDouble", "(C)D");
                    eVar.g(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                    eVar.i(58, j0Var.g(dVar));
                    u1.c cVar11 = new u1.c();
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.a(180, str9, "matchStat", "I");
                    eVar.f(5);
                    eVar.d(160, cVar11);
                    eVar.b(1);
                    eVar.i(58, j0Var.g(dVar));
                    eVar.e(cVar11);
                } else if (cls5 == Character.TYPE) {
                    eVar.i(25, j0Var.f("lexer"));
                    eVar.i(16, i12);
                    eVar.g(182, str9, "scanString", "(C)Ljava/lang/String;");
                    eVar.b(3);
                    eVar.g(182, "java/lang/String", "charAt", "(I)C");
                    eVar.i(54, j0Var.g(dVar));
                } else {
                    if (cls5 == String.class) {
                        eVar.i(25, j0Var.f("lexer"));
                        eVar.i(16, i12);
                        eVar.g(182, str9, "scanString", "(C)Ljava/lang/String;");
                        c11 = ':';
                        eVar.i(58, j0Var.g(dVar));
                    } else if (cls5 == BigDecimal.class) {
                        eVar.i(25, j0Var.f("lexer"));
                        eVar.i(16, i12);
                        eVar.g(182, str9, "scanDecimal", "(C)Ljava/math/BigDecimal;");
                        c11 = ':';
                        eVar.i(58, j0Var.g(dVar));
                    } else {
                        if (cls5 == Date.class) {
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.i(16, i12);
                            eVar.g(182, str9, "scanDate", "(C)Ljava/util/Date;");
                            eVar.i(58, j0Var.g(dVar));
                        } else if (cls5 == UUID.class) {
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.i(16, i12);
                            eVar.g(182, str9, "scanUUID", "(C)Ljava/util/UUID;");
                            eVar.i(58, j0Var.g(dVar));
                        } else if (cls5.isEnum()) {
                            u1.c cVar12 = new u1.c();
                            u1.c cVar13 = new u1.c();
                            u1.c cVar14 = new u1.c();
                            u1.c cVar15 = new u1.c();
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.g(182, str9, "getCurrent", "()C");
                            eVar.b(89);
                            eVar.i(54, j0Var.f("ch"));
                            eVar.f(110);
                            eVar.d(159, cVar15);
                            eVar.i(21, j0Var.f("ch"));
                            eVar.f(34);
                            eVar.d(160, cVar12);
                            eVar.e(cVar15);
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.f(u1.f.c(b2.c.b(cls5)));
                            eVar.i(25, 1);
                            eVar.g(182, str2, "getSymbolTable", str3 + b2.c.b(cls3));
                            eVar.i(16, i12);
                            eVar.g(182, str9, "scanEnum", "(Ljava/lang/Class;" + b2.c.b(cls3) + "C)Ljava/lang/Enum;");
                            eVar.d(167, cVar14);
                            eVar.e(cVar12);
                            eVar.i(21, j0Var.f("ch"));
                            eVar.f(48);
                            eVar.d(161, cVar13);
                            eVar.i(21, j0Var.f("ch"));
                            eVar.f(57);
                            eVar.d(163, cVar13);
                            g(j0Var, eVar, dVar);
                            eVar.h(192, b2.c.f(h.class));
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.i(16, i12);
                            eVar.g(182, str9, "scanInt", "(C)I");
                            eVar.g(182, b2.c.f(h.class), "valueOf", "(I)Ljava/lang/Enum;");
                            eVar.d(167, cVar14);
                            eVar.e(cVar13);
                            eVar.i(25, 0);
                            eVar.i(25, j0Var.f("lexer"));
                            eVar.i(16, i12);
                            eVar.g(182, b2.c.f(cls4), "scanEnum", a0.c.o(str, str9, ";C)Ljava/lang/Enum;"));
                            eVar.e(cVar14);
                            eVar.h(192, b2.c.f(cls5));
                            eVar.i(58, j0Var.g(dVar));
                        } else if (Collection.class.isAssignableFrom(cls5)) {
                            Class clsA = b2.q.A(dVar.f2445f);
                            if (clsA == String.class) {
                                if (cls5 == List.class || cls5 == Collections.class || cls5 == ArrayList.class) {
                                    eVar.h(187, b2.c.f(ArrayList.class));
                                    eVar.b(89);
                                    eVar.g(183, b2.c.f(ArrayList.class), "<init>", "()V");
                                } else {
                                    eVar.f(u1.f.c(b2.c.b(cls5)));
                                    eVar.g(184, b2.c.f(b2.q.class), "createCollection", "(Ljava/lang/Class;)Ljava/util/Collection;");
                                }
                                eVar.i(58, j0Var.g(dVar));
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.i(25, j0Var.g(dVar));
                                eVar.i(16, i12);
                                eVar.g(182, str9, "scanStringArray", "(Ljava/util/Collection;C)V");
                                u1.c cVar16 = new u1.c();
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.a(180, str9, "matchStat", "I");
                                eVar.f(5);
                                eVar.d(160, cVar16);
                                eVar.b(1);
                                eVar.i(58, j0Var.g(dVar));
                                eVar.e(cVar16);
                                i13 = i13;
                                c10 = 184;
                            } else {
                                u1.c cVar17 = new u1.c();
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.g(182, str9, "token", "()I");
                                eVar.i(54, j0Var.f("token"));
                                eVar.i(21, j0Var.f("token"));
                                int i14 = i13 == 0 ? 14 : 16;
                                eVar.f(Integer.valueOf(i14));
                                eVar.d(159, cVar17);
                                eVar.i(25, 1);
                                eVar.f(Integer.valueOf(i14));
                                eVar.g(182, str2, "throwException", "(I)V");
                                eVar.e(cVar17);
                                u1.c cVar18 = new u1.c();
                                u1.c cVar19 = new u1.c();
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.g(182, str9, "getCurrent", "()C");
                                eVar.i(16, 91);
                                eVar.d(160, cVar18);
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.g(182, str9, "next", "()C");
                                eVar.b(87);
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.f(14);
                                eVar.g(182, str9, "setToken", "(I)V");
                                eVar.d(167, cVar19);
                                eVar.e(cVar18);
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.f(14);
                                eVar.g(182, str9, "nextToken", "(I)V");
                                eVar.e(cVar19);
                                i13 = i13;
                                h(eVar, cls5, i13, false);
                                eVar.b(89);
                                eVar.i(58, j0Var.g(dVar));
                                f(j0Var, eVar, dVar, clsA);
                                eVar.i(25, 1);
                                eVar.f(u1.f.c(b2.c.b(clsA)));
                                eVar.i(25, 3);
                                c10 = 184;
                                eVar.g(184, b2.c.f(cls4), "parseArray", "(Ljava/util/Collection;" + b2.c.b(r.class) + "L" + str2 + ";Ljava/lang/reflect/Type;Ljava/lang/Object;)V");
                            }
                            c5 = c10;
                            str2 = str2;
                            str10 = str10;
                        } else {
                            i13 = i13;
                            c5 = 184;
                            if (cls5.isArray()) {
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.f(14);
                                eVar.g(182, str9, "nextToken", "(I)V");
                                eVar.i(25, 1);
                                eVar.i(25, 0);
                                eVar.f(Integer.valueOf(i13));
                                eVar.g(182, b2.c.f(cls4), "getFieldType", "(I)Ljava/lang/reflect/Type;");
                                eVar.g(182, str2, "parseObject", "(Ljava/lang/reflect/Type;)Ljava/lang/Object;");
                                eVar.h(192, b2.c.f(cls5));
                                eVar.i(58, j0Var.g(dVar));
                                str2 = str2;
                                str10 = str10;
                            } else {
                                u1.c cVar20 = new u1.c();
                                u1.c cVar21 = new u1.c();
                                if (cls5 == Date.class) {
                                    str2 = str2;
                                    eVar.i(25, j0Var.f("lexer"));
                                    eVar.g(182, str9, "getCurrent", "()C");
                                    eVar.f(49);
                                    eVar.d(160, cVar20);
                                    eVar.h(187, b2.c.f(Date.class));
                                    eVar.b(89);
                                    eVar.i(25, j0Var.f("lexer"));
                                    eVar.i(16, i12);
                                    eVar.g(182, str9, "scanLong", "(C)J");
                                    eVar.g(183, b2.c.f(Date.class), "<init>", "(J)V");
                                    eVar.i(58, j0Var.g(dVar));
                                    eVar.d(167, cVar21);
                                } else {
                                    str2 = str2;
                                }
                                eVar.e(cVar20);
                                i(14, eVar, j0Var);
                                c(j0Var, eVar, dVar, cls5, i13);
                                eVar.i(25, j0Var.f("lexer"));
                                eVar.g(182, str9, "token", "()I");
                                eVar.f(15);
                                eVar.d(159, cVar21);
                                eVar.i(25, 0);
                                eVar.i(25, j0Var.f("lexer"));
                                if (z11) {
                                    eVar.f(15);
                                } else {
                                    eVar.f(16);
                                }
                                str10 = str10;
                                eVar.g(183, b2.c.f(cls4), "check", str10 + b2.c.b(v1.d.class) + "I)V");
                                eVar.e(cVar21);
                            }
                        }
                        c5 = 184;
                    }
                    c5 = 184;
                }
                c5 = 184;
            }
            int i15 = i13 + 1;
            str7 = str10;
            dVarArr = dVarArr2;
            cls = cls3;
            cls2 = cls4;
            length = i11;
            str5 = str2;
            str6 = str3;
            i7 = i15;
            str4 = str;
        }
    }

    public static void f(j0 j0Var, u1.e eVar, b2.d dVar, Class cls) {
        u1.c cVar = new u1.c();
        eVar.i(25, 0);
        StringBuilder sb = new StringBuilder();
        String str = dVar.f2441a;
        String strQ = a0.c.q(sb, str, "_asm_list_item_deser__");
        String strB = b2.c.b(r.class);
        String str2 = (String) j0Var.f10283c;
        eVar.a(180, str2, strQ, strB);
        eVar.d(199, cVar);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.g(182, f9895c, "getConfig", "()" + b2.c.b(v1.l.class));
        eVar.f(u1.f.c(b2.c.b(cls)));
        eVar.g(182, b2.c.f(v1.l.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + b2.c.b(r.class));
        eVar.a(181, str2, a0.c.q(new StringBuilder(), str, "_asm_list_item_deser__"), b2.c.b(r.class));
        eVar.e(cVar);
        eVar.i(25, 0);
        eVar.a(180, str2, str + "_asm_list_item_deser__", b2.c.b(r.class));
    }

    public static void g(j0 j0Var, u1.e eVar, b2.d dVar) {
        u1.c cVar = new u1.c();
        eVar.i(25, 0);
        String strB = j0.b(dVar);
        String strB2 = b2.c.b(r.class);
        String str = (String) j0Var.f10283c;
        eVar.a(180, str, strB, strB2);
        eVar.d(199, cVar);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.g(182, f9895c, "getConfig", "()" + b2.c.b(v1.l.class));
        eVar.f(u1.f.c(b2.c.b(dVar.f2444e)));
        eVar.g(182, b2.c.f(v1.l.class), "getDeserializer", "(Ljava/lang/reflect/Type;)" + b2.c.b(r.class));
        eVar.a(181, str, j0.b(dVar), b2.c.b(r.class));
        eVar.e(cVar);
        eVar.i(25, 0);
        eVar.a(180, str, j0.b(dVar), b2.c.b(r.class));
    }

    public static void h(u1.e eVar, Class cls, int i7, boolean z10) {
        if (cls.isAssignableFrom(ArrayList.class) && !z10) {
            eVar.h(187, "java/util/ArrayList");
            eVar.b(89);
            eVar.g(183, "java/util/ArrayList", "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedList.class) && !z10) {
            eVar.h(187, b2.c.f(LinkedList.class));
            eVar.b(89);
            eVar.g(183, b2.c.f(LinkedList.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(HashSet.class)) {
            eVar.h(187, b2.c.f(HashSet.class));
            eVar.b(89);
            eVar.g(183, b2.c.f(HashSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(TreeSet.class)) {
            eVar.h(187, b2.c.f(TreeSet.class));
            eVar.b(89);
            eVar.g(183, b2.c.f(TreeSet.class), "<init>", "()V");
        } else if (cls.isAssignableFrom(LinkedHashSet.class)) {
            eVar.h(187, b2.c.f(LinkedHashSet.class));
            eVar.b(89);
            eVar.g(183, b2.c.f(LinkedHashSet.class), "<init>", "()V");
        } else if (z10) {
            eVar.h(187, b2.c.f(HashSet.class));
            eVar.b(89);
            eVar.g(183, b2.c.f(HashSet.class), "<init>", "()V");
        } else {
            eVar.i(25, 0);
            eVar.f(Integer.valueOf(i7));
            eVar.g(182, b2.c.f(m.class), "getFieldType", "(I)Ljava/lang/reflect/Type;");
            eVar.g(184, b2.c.f(b2.q.class), "createCollection", "(Ljava/lang/reflect/Type;)Ljava/util/Collection;");
        }
        eVar.h(192, b2.c.f(cls));
    }

    public static void i(int i7, u1.e eVar, j0 j0Var) {
        u1.c cVar = new u1.c();
        u1.c cVar2 = new u1.c();
        eVar.i(25, j0Var.f("lexer"));
        String str = d;
        eVar.g(182, str, "getCurrent", "()C");
        if (i7 == 12) {
            eVar.i(16, 123);
        } else {
            if (i7 != 14) {
                throw new IllegalStateException();
            }
            eVar.i(16, 91);
        }
        eVar.d(160, cVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, str, "next", "()C");
        eVar.b(87);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(Integer.valueOf(i7));
        eVar.g(182, str, "setToken", "(I)V");
        eVar.d(167, cVar2);
        eVar.e(cVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(Integer.valueOf(i7));
        eVar.g(182, str, "nextToken", "(I)V");
        eVar.e(cVar2);
    }

    public static void j(j0 j0Var, u1.e eVar) {
        u1.c cVar = new u1.c();
        u1.c cVar2 = new u1.c();
        u1.c cVar3 = new u1.c();
        u1.c cVar4 = new u1.c();
        u1.c cVar5 = new u1.c();
        eVar.i(25, j0Var.f("lexer"));
        String str = d;
        eVar.g(182, str, "getCurrent", "()C");
        eVar.b(89);
        eVar.i(54, j0Var.f("ch"));
        eVar.i(16, 44);
        eVar.d(160, cVar2);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, str, "next", "()C");
        eVar.b(87);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(16);
        eVar.g(182, str, "setToken", "(I)V");
        eVar.d(167, cVar5);
        eVar.e(cVar2);
        eVar.i(21, j0Var.f("ch"));
        eVar.i(16, 125);
        eVar.d(160, cVar3);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, str, "next", "()C");
        eVar.b(87);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(13);
        eVar.g(182, str, "setToken", "(I)V");
        eVar.d(167, cVar5);
        eVar.e(cVar3);
        eVar.i(21, j0Var.f("ch"));
        eVar.i(16, 93);
        eVar.d(160, cVar4);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, str, "next", "()C");
        eVar.b(87);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(15);
        eVar.g(182, str, "setToken", "(I)V");
        eVar.d(167, cVar5);
        eVar.e(cVar4);
        eVar.i(21, j0Var.f("ch"));
        eVar.i(16, 26);
        eVar.d(160, cVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.f(20);
        eVar.g(182, str, "setToken", "(I)V");
        eVar.d(167, cVar5);
        eVar.e(cVar);
        eVar.i(25, j0Var.f("lexer"));
        eVar.g(182, str, "nextToken", "()V");
        eVar.e(cVar5);
    }

    public static void k(u1.e eVar, b2.d dVar) {
        Method method = dVar.f2442b;
        Class cls = dVar.f2446g;
        if (method == null) {
            eVar.a(181, b2.c.f(cls), dVar.f2443c.getName(), b2.c.b(dVar.f2444e));
            return;
        }
        eVar.g(method.getDeclaringClass().isInterface() ? 185 : 182, b2.c.f(cls), method.getName(), b2.c.c(method));
        if (method.getReturnType().equals(Void.TYPE)) {
            return;
        }
        eVar.b(87);
    }

    public static void l(int i7, u1.e eVar, j0 j0Var) {
        String str = "_asm_flag_" + (i7 / 32);
        eVar.i(21, j0Var.f(str));
        eVar.f(Integer.valueOf(1 << i7));
        eVar.b(128);
        eVar.i(54, j0Var.f(str));
    }

    public static void n(j0 j0Var, u1.e eVar) {
        eVar.i(25, 1);
        eVar.a(180, f9895c, "lexer", b2.c.b(v1.d.class));
        eVar.h(192, d);
        eVar.i(58, j0Var.f("lexer"));
    }

    /* JADX WARN: Code duplicated, block: B:168:0x0c04  */
    public final r m(v1.l lVar, b2.i iVar) {
        String str;
        Class<Collection> cls;
        int i7;
        Class<String> cls2;
        int i10;
        u1.c cVar;
        int i11;
        Class<Collection> cls3;
        String str2;
        Class<Collection> cls4;
        String str3;
        String str4;
        String str5;
        u1.c cVar2;
        u1.c cVar3;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        int i12;
        String str11;
        String str12;
        Class<String> cls5;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        int i13;
        char c5;
        u1.c cVar4;
        Class cls6 = iVar.f2475a;
        if (cls6.isPrimitive()) {
            throw new IllegalArgumentException("not support type :".concat(cls6.getName()));
        }
        String str18 = "FastjsonASMDeserializer_" + this.f9897b.incrementAndGet() + "_" + cls6.getSimpleName();
        Package r5 = a.class.getPackage();
        if (r5 != null) {
            String name = r5.getName();
            String str19 = name.replace('.', IOUtils.DIR_SEPARATOR_UNIX) + "/" + str18;
            str = name + "." + str18;
            str18 = str19;
        } else {
            str = str18;
        }
        u1.a aVar = new u1.a();
        aVar.g(str18, b2.c.f(m.class), null);
        new HashMap();
        b2.d[] dVarArr = iVar.f2481h;
        for (b2.d dVar : dVarArr) {
            new com.google.android.material.datepicker.u(aVar, j0.c(dVar), "[C");
        }
        int length = dVarArr.length;
        int i14 = 0;
        while (true) {
            cls = Collection.class;
            if (i14 >= length) {
                break;
            }
            b2.d dVar2 = dVarArr[i14];
            Class<?> cls7 = dVar2.f2444e;
            if (!cls7.isPrimitive()) {
                if (cls.isAssignableFrom(cls7)) {
                    new com.google.android.material.datepicker.u(aVar, a0.c.q(new StringBuilder(), dVar2.f2441a, "_asm_list_item_deser__"), b2.c.b(r.class));
                } else {
                    new com.google.android.material.datepicker.u(aVar, j0.b(dVar2), b2.c.b(r.class));
                }
            }
            i14++;
        }
        StringBuilder sb = new StringBuilder("(");
        sb.append(b2.c.b(v1.l.class));
        Class cls8 = cls6;
        sb.append(b2.c.b(b2.i.class));
        sb.append(")V");
        u1.e eVar = new u1.e(aVar, "<init>", sb.toString(), null);
        eVar.i(25, 0);
        eVar.i(25, 1);
        eVar.i(25, 2);
        eVar.g(183, b2.c.f(m.class), "<init>", "(" + b2.c.b(v1.l.class) + b2.c.b(b2.i.class) + ")V");
        int i15 = 0;
        for (int length2 = dVarArr.length; i15 < length2; length2 = length2) {
            b2.d dVar3 = dVarArr[i15];
            eVar.i(25, 0);
            eVar.f("\"" + dVar3.f2441a + "\":");
            eVar.g(182, "java/lang/String", "toCharArray", "()[C");
            eVar.a(181, str18, j0.c(dVar3), "[C");
            i15++;
            dVarArr = dVarArr;
        }
        eVar.b(177);
        eVar.f9549h = 4;
        eVar.f9550i = 4;
        new HashMap();
        boolean zIsPublic = Modifier.isPublic(iVar.f2477c.getModifiers());
        String str20 = f9895c;
        String str21 = "(L";
        if (zIsPublic) {
            u1.e eVar2 = new u1.e(aVar, "createInstance", a0.c.o("(L", str20, ";Ljava/lang/reflect/Type;)Ljava/lang/Object;"), null);
            Class cls9 = iVar.f2476b;
            if (cls9 == null) {
                cls9 = cls8;
            }
            eVar2.h(187, b2.c.f(cls9));
            eVar2.b(89);
            Class cls10 = iVar.f2476b;
            if (cls10 != null) {
                cls8 = cls10;
            }
            eVar2.g(183, b2.c.f(cls8), "<init>", "()V");
            eVar2.b(176);
            eVar2.f9549h = 3;
            eVar2.f9550i = 3;
        }
        int i16 = 5;
        j0 j0Var = new j0(str18, iVar, 5);
        b2.d[] dVarArr2 = (b2.d[]) j0Var.f10284e;
        if (dVarArr2.length != 0) {
            int length3 = dVarArr2.length;
            int i17 = 0;
            while (true) {
                if (i17 < length3) {
                    int i18 = i16;
                    b2.d dVar4 = dVarArr2[i17];
                    Class<?> cls11 = dVar4.f2444e;
                    b2.d[] dVarArr3 = dVarArr2;
                    if (cls11 == Character.TYPE) {
                        break;
                    }
                    if (cls.isAssignableFrom(cls11)) {
                        Type type = dVar4.f2445f;
                        if (!(type instanceof ParameterizedType) || !(((ParameterizedType) type).getActualTypeArguments()[0] instanceof Class)) {
                            break;
                        }
                    }
                    i17++;
                    i16 = i18;
                    dVarArr2 = dVarArr3;
                } else {
                    int i19 = i16;
                    b2.i iVar2 = (b2.i) j0Var.f10285f;
                    j0Var.f10284e = iVar2.f2482i;
                    u1.e eVar3 = new u1.e(aVar, "deserialze", a0.c.o("(L", str20, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"), null);
                    u1.c cVar5 = new u1.c();
                    u1.c cVar6 = new u1.c();
                    u1.c cVar7 = new u1.c();
                    u1.c cVar8 = new u1.c();
                    n(j0Var, eVar3);
                    u1.c cVar9 = new u1.c();
                    String str22 = "lexer";
                    String str23 = ")V";
                    eVar3.i(25, j0Var.f("lexer"));
                    String str24 = "deserialze";
                    String str25 = d;
                    u1.c cVar10 = cVar8;
                    eVar3.g(182, str25, "token", "()I");
                    eVar3.f(14);
                    eVar3.d(160, cVar9);
                    v1.c cVar11 = v1.c.SupportArrayToBean;
                    if ((cVar11.f9748a & iVar2.j) == 0) {
                        i7 = 25;
                        eVar3.i(25, j0Var.f("lexer"));
                        eVar3.i(21, 4);
                        eVar3.f(Integer.valueOf(cVar11.f9748a));
                        eVar3.g(182, str25, "isEnabled", "(II)Z");
                        eVar3.d(153, cVar9);
                    } else {
                        i7 = 25;
                    }
                    eVar3.i(i7, 0);
                    eVar3.i(i7, 1);
                    eVar3.i(i7, 2);
                    eVar3.i(i7, 3);
                    eVar3.b(1);
                    String strQ = a0.c.q(new StringBuilder("(L"), str20, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;");
                    String str26 = (String) j0Var.f10283c;
                    eVar3.g(183, str26, "deserialzeArrayMapping", strQ);
                    eVar3.b(176);
                    eVar3.e(cVar9);
                    eVar3.i(25, j0Var.f("lexer"));
                    eVar3.f(Integer.valueOf(v1.c.SortFeidFastMatch.f9748a));
                    eVar3.g(182, str25, "isEnabled", "(I)Z");
                    u1.c cVar12 = new u1.c();
                    eVar3.d(154, cVar12);
                    eVar3.d(200, cVar6);
                    eVar3.e(cVar12);
                    eVar3.i(25, j0Var.f("lexer"));
                    Class cls12 = (Class) j0Var.f10282b;
                    eVar3.f(cls12.getName());
                    eVar3.g(182, str25, "scanType", "(Ljava/lang/String;)I");
                    eVar3.f(-1);
                    u1.c cVar13 = new u1.c();
                    eVar3.d(160, cVar13);
                    eVar3.d(200, cVar6);
                    eVar3.e(cVar13);
                    eVar3.i(25, 1);
                    String str27 = "getContext";
                    eVar3.g(182, str20, "getContext", "()" + b2.c.b(v1.i.class));
                    eVar3.i(58, j0Var.f("mark_context"));
                    eVar3.b(3);
                    String str28 = "matchedCount";
                    eVar3.i(54, j0Var.f("matchedCount"));
                    b(j0Var, eVar3);
                    eVar3.i(25, 1);
                    eVar3.g(182, str20, "getContext", "()" + b2.c.b(v1.i.class));
                    eVar3.i(58, j0Var.f("context"));
                    eVar3.i(25, 1);
                    eVar3.i(25, j0Var.f("context"));
                    eVar3.i(25, j0Var.f("instance"));
                    eVar3.i(25, 3);
                    eVar3.g(182, str20, "setContext", "(" + b2.c.b(v1.i.class) + "Ljava/lang/Object;Ljava/lang/Object;)" + b2.c.b(v1.i.class));
                    eVar3.i(58, j0Var.f("childContext"));
                    eVar3.i(25, j0Var.f("lexer"));
                    String str29 = "matchStat";
                    String str30 = "(";
                    String str31 = "I";
                    eVar3.a(180, str25, "matchStat", "I");
                    eVar3.f(4);
                    u1.c cVar14 = new u1.c();
                    String str32 = "setContext";
                    eVar3.d(160, cVar14);
                    eVar3.d(200, cVar7);
                    eVar3.e(cVar14);
                    eVar3.b(3);
                    eVar3.c(54, j0Var.f("matchStat"));
                    int length4 = ((b2.d[]) j0Var.f10284e).length;
                    int i20 = 0;
                    while (i20 < length4) {
                        int i21 = i20;
                        eVar3.b(3);
                        eVar3.i(54, j0Var.f("_asm_flag_" + (i21 / 32)));
                        i20 = i21 + 32;
                        cVar7 = cVar7;
                    }
                    u1.c cVar15 = cVar7;
                    eVar3.i(25, j0Var.f("lexer"));
                    eVar3.f(Integer.valueOf(v1.c.InitStringFieldAsEmpty.f9748a));
                    eVar3.g(182, str25, "isEnabled", "(I)Z");
                    eVar3.c(54, j0Var.f("initStringFieldAsEmpty"));
                    int i22 = 0;
                    while (true) {
                        cls2 = String.class;
                        if (i22 >= length4) {
                            break;
                        }
                        b2.d dVar5 = ((b2.d[]) j0Var.f10284e)[i22];
                        String str33 = str27;
                        Class<String> cls13 = dVar5.f2444e;
                        String str34 = str20;
                        if (cls13 == Boolean.TYPE || cls13 == Byte.TYPE || cls13 == Short.TYPE || cls13 == Integer.TYPE) {
                            str28 = str28;
                            i22 = i22;
                            eVar3.b(3);
                            eVar3.i(54, j0Var.g(dVar5));
                        } else {
                            if (cls13 == Long.TYPE) {
                                eVar3.b(9);
                                eVar3.i(55, j0Var.h(dVar5));
                            } else if (cls13 == Float.TYPE) {
                                eVar3.b(11);
                                eVar3.i(56, j0Var.g(dVar5));
                            } else if (cls13 == Double.TYPE) {
                                eVar3.b(14);
                                eVar3.i(57, j0Var.h(dVar5));
                            } else {
                                if (cls13 == cls2) {
                                    u1.c cVar16 = new u1.c();
                                    u1.c cVar17 = new u1.c();
                                    eVar3.i(21, j0Var.f("initStringFieldAsEmpty"));
                                    eVar3.d(153, cVar17);
                                    l(i22, eVar3, j0Var);
                                    eVar3.i(25, j0Var.f("lexer"));
                                    eVar3.g(182, str25, "stringDefaultValue", "()Ljava/lang/String;");
                                    eVar3.d(167, cVar16);
                                    eVar3.e(cVar17);
                                    eVar3.b(1);
                                    eVar3.e(cVar16);
                                } else {
                                    eVar3.b(1);
                                }
                                eVar3.h(192, b2.c.f(cls13));
                                eVar3.i(58, j0Var.g(dVar5));
                            }
                            str28 = str28;
                            i22 = i22;
                        }
                        i22++;
                        str27 = str33;
                        str20 = str34;
                        str28 = str28;
                    }
                    String str35 = str28;
                    String str36 = str27;
                    String str37 = str20;
                    int i23 = 0;
                    while (i23 < length4) {
                        b2.d dVar6 = ((b2.d[]) j0Var.f10284e)[i23];
                        Class<String> cls14 = dVar6.f2444e;
                        u1.c cVar18 = new u1.c();
                        int i24 = length4;
                        if (cls14 == Boolean.TYPE) {
                            eVar3.i(25, j0Var.f(str22));
                            eVar3.i(25, 0);
                            eVar3.a(180, str26, j0.c(dVar6), "[C");
                            eVar3.g(182, str25, "scanFieldBoolean", "([C)Z");
                            eVar3.i(54, j0Var.g(dVar6));
                            i11 = i23;
                            cVar = cVar18;
                        } else {
                            cVar = cVar18;
                            i11 = i23;
                            if (cls14 == Byte.TYPE) {
                                eVar3.i(25, j0Var.f(str22));
                                eVar3.i(25, 0);
                                eVar3.a(180, str26, j0.c(dVar6), "[C");
                                eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                eVar3.i(54, j0Var.g(dVar6));
                            } else {
                                Class<Collection> cls15 = cls;
                                String str38 = str21;
                                if (cls14 == Byte.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                    eVar3.g(184, "java/lang/Byte", "valueOf", "(B)Ljava/lang/Byte;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar19 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar19);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar19);
                                } else if (cls14 == Short.TYPE) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                    eVar3.i(54, j0Var.g(dVar6));
                                } else if (cls14 == Short.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                    eVar3.g(184, "java/lang/Short", "valueOf", "(S)Ljava/lang/Short;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar20 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar20);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar20);
                                } else if (cls14 == Integer.TYPE) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                    eVar3.i(54, j0Var.g(dVar6));
                                } else if (cls14 == Integer.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldInt", "([C)I");
                                    eVar3.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar21 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar21);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar21);
                                } else if (cls14 == Long.TYPE) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldLong", "([C)J");
                                    eVar3.i(55, j0Var.h(dVar6));
                                } else if (cls14 == Long.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldLong", "([C)J");
                                    eVar3.g(184, "java/lang/Long", "valueOf", "(J)Ljava/lang/Long;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar22 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar22);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar22);
                                } else if (cls14 == Float.TYPE) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldFloat", "([C)F");
                                    eVar3.i(56, j0Var.g(dVar6));
                                } else if (cls14 == Float.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldFloat", "([C)F");
                                    eVar3.g(184, "java/lang/Float", "valueOf", "(F)Ljava/lang/Float;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar23 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar23);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar23);
                                } else if (cls14 == Double.TYPE) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldDouble", "([C)D");
                                    eVar3.i(57, j0Var.h(dVar6));
                                } else if (cls14 == Double.class) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.i(25, 0);
                                    eVar3.a(180, str26, j0.c(dVar6), "[C");
                                    eVar3.g(182, str25, "scanFieldDouble", "([C)D");
                                    eVar3.g(184, "java/lang/Double", "valueOf", "(D)Ljava/lang/Double;");
                                    eVar3.i(58, j0Var.g(dVar6));
                                    u1.c cVar24 = new u1.c();
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(Integer.valueOf(i19));
                                    eVar3.d(160, cVar24);
                                    eVar3.b(1);
                                    eVar3.i(58, j0Var.g(dVar6));
                                    eVar3.e(cVar24);
                                } else {
                                    if (cls14 == cls2) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldString", "([C)Ljava/lang/String;");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == Date.class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldDate", "([C)Ljava/util/Date;");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == UUID.class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldUUID", "([C)Ljava/util/UUID;");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == BigDecimal.class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldDecimal", "([C)Ljava/math/BigDecimal;");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == BigInteger.class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldBigInteger", "([C)Ljava/math/BigInteger;");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == int[].class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldIntArray", "([C)[I");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == float[].class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldFloatArray", "([C)[F");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else if (cls14 == float[][].class) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.i(25, 0);
                                        eVar3.a(180, str26, j0.c(dVar6), "[C");
                                        eVar3.g(182, str25, "scanFieldFloatArray2", "([C)[[F");
                                        c5 = ':';
                                        eVar3.i(58, j0Var.g(dVar6));
                                    } else {
                                        if (cls14.isEnum()) {
                                            eVar3.i(25, 0);
                                            eVar3.i(25, j0Var.f(str22));
                                            eVar3.i(25, 0);
                                            eVar3.a(180, str26, j0.c(dVar6), "[C");
                                            g(j0Var, eVar3, dVar6);
                                            String strF = b2.c.f(m.class);
                                            str2 = str38;
                                            StringBuilder sbT = a0.c.t(str2, str25, ";[C");
                                            sbT.append(b2.c.b(r.class));
                                            sbT.append(")Ljava/lang/Enum;");
                                            eVar3.g(182, strF, "scanEnum", sbT.toString());
                                            eVar3.h(192, b2.c.f(cls14));
                                            eVar3.i(58, j0Var.g(dVar6));
                                            cls3 = cls15;
                                        } else {
                                            cls3 = cls15;
                                            str2 = str38;
                                            if (cls3.isAssignableFrom(cls14)) {
                                                eVar3.i(25, j0Var.f(str22));
                                                eVar3.i(25, 0);
                                                eVar3.a(180, str26, j0.c(dVar6), "[C");
                                                Class<String> clsA = b2.q.A(dVar6.f2445f);
                                                if (clsA == cls2) {
                                                    eVar3.f(u1.f.c(b2.c.b(cls14)));
                                                    eVar3.g(182, str25, "scanFieldStringArray", "([CLjava/lang/Class;)" + b2.c.b(cls3));
                                                    eVar3.i(58, j0Var.g(dVar6));
                                                } else {
                                                    cls4 = cls3;
                                                    u1.c cVar25 = cVar10;
                                                    u1.c cVar26 = cVar5;
                                                    String str39 = str35;
                                                    str11 = str22;
                                                    u1.c cVar27 = new u1.c();
                                                    str12 = str26;
                                                    cls5 = cls2;
                                                    str3 = str31;
                                                    String str40 = d;
                                                    str13 = str25;
                                                    eVar3.g(182, str40, "matchField", "([C)Z");
                                                    eVar3.d(153, cVar27);
                                                    l(i11, eVar3, j0Var);
                                                    u1.c cVar28 = new u1.c();
                                                    str5 = str29;
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    str10 = str39;
                                                    eVar3.g(182, str40, "token", "()I");
                                                    eVar3.f(8);
                                                    eVar3.d(160, cVar28);
                                                    str4 = str2;
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.f(16);
                                                    cVar2 = cVar25;
                                                    eVar3.g(182, str40, "nextToken", "(I)V");
                                                    eVar3.d(167, cVar27);
                                                    eVar3.e(cVar28);
                                                    u1.c cVar29 = new u1.c();
                                                    u1.c cVar30 = new u1.c();
                                                    u1.c cVar31 = new u1.c();
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(182, str40, "token", "()I");
                                                    eVar3.f(21);
                                                    eVar3.d(160, cVar30);
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.f(14);
                                                    eVar3.g(182, str40, "nextToken", "(I)V");
                                                    h(eVar3, cls14, i11, true);
                                                    eVar3.d(167, cVar29);
                                                    eVar3.e(cVar30);
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(182, str40, "token", "()I");
                                                    eVar3.f(14);
                                                    eVar3.d(159, cVar31);
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(182, str40, "token", "()I");
                                                    eVar3.f(12);
                                                    eVar3.d(160, cVar26);
                                                    h(eVar3, cls14, i11, false);
                                                    eVar3.i(58, j0Var.g(dVar6));
                                                    f(j0Var, eVar3, dVar6, clsA);
                                                    eVar3.i(25, 1);
                                                    eVar3.f(u1.f.c(b2.c.b(clsA)));
                                                    eVar3.b(3);
                                                    eVar3.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                    str9 = str37;
                                                    String str41 = str24;
                                                    eVar3.g(185, b2.c.f(r.class), str41, a0.c.o("(L", str9, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
                                                    eVar3.i(58, j0Var.f("list_item_value"));
                                                    eVar3.i(25, j0Var.g(dVar6));
                                                    eVar3.i(25, j0Var.f("list_item_value"));
                                                    if (cls14.isInterface()) {
                                                        eVar3.g(185, b2.c.f(cls14), "add", "(Ljava/lang/Object;)Z");
                                                    } else {
                                                        eVar3.g(182, b2.c.f(cls14), "add", "(Ljava/lang/Object;)Z");
                                                    }
                                                    eVar3.b(87);
                                                    eVar3.d(167, cVar27);
                                                    eVar3.e(cVar31);
                                                    h(eVar3, cls14, i11, false);
                                                    eVar3.e(cVar29);
                                                    eVar3.i(58, j0Var.g(dVar6));
                                                    boolean zG = v1.l.g(dVar6.f2444e);
                                                    f(j0Var, eVar3, dVar6, clsA);
                                                    if (zG) {
                                                        eVar3.g(185, b2.c.f(r.class), "getFastMatchToken", "()I");
                                                        eVar3.i(54, j0Var.f("fastMatchToken"));
                                                        eVar3.i(25, j0Var.f("lexer"));
                                                        eVar3.i(21, j0Var.f("fastMatchToken"));
                                                        str16 = "nextToken";
                                                        str17 = str40;
                                                        eVar3.g(182, str17, str16, "(I)V");
                                                    } else {
                                                        str16 = "nextToken";
                                                        str17 = str40;
                                                        eVar3.b(87);
                                                        eVar3.f(12);
                                                        eVar3.i(54, j0Var.f("fastMatchToken"));
                                                        i(12, eVar3, j0Var);
                                                    }
                                                    eVar3.i(25, 1);
                                                    String str42 = str36;
                                                    eVar3.g(182, str9, str42, "()" + b2.c.b(v1.i.class));
                                                    str8 = str42;
                                                    eVar3.i(58, j0Var.f("listContext"));
                                                    eVar3.i(25, 1);
                                                    eVar3.i(25, j0Var.g(dVar6));
                                                    String str43 = dVar6.f2441a;
                                                    eVar3.f(str43);
                                                    String str44 = str32;
                                                    eVar3.g(182, str9, str44, "(Ljava/lang/Object;Ljava/lang/Object;)" + b2.c.b(v1.i.class));
                                                    eVar3.b(87);
                                                    u1.c cVar32 = new u1.c();
                                                    u1.c cVar33 = new u1.c();
                                                    eVar3.b(3);
                                                    String str45 = str16;
                                                    eVar3.i(54, j0Var.f("i"));
                                                    eVar3.e(cVar32);
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(182, str17, "token", "()I");
                                                    eVar3.f(15);
                                                    eVar3.d(159, cVar33);
                                                    eVar3.i(25, 0);
                                                    eVar3.a(180, (String) j0Var.f10283c, str43 + "_asm_list_item_deser__", b2.c.b(r.class));
                                                    eVar3.i(25, 1);
                                                    eVar3.f(u1.f.c(b2.c.b(clsA)));
                                                    eVar3.i(21, j0Var.f("i"));
                                                    eVar3.g(184, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;");
                                                    eVar3.g(185, b2.c.f(r.class), str41, a0.c.o("(L", str9, ";Ljava/lang/reflect/Type;Ljava/lang/Object;)Ljava/lang/Object;"));
                                                    eVar3.i(58, j0Var.f("list_item_value"));
                                                    int iF = j0Var.f("i");
                                                    v1.m mVar = eVar3.f9548g;
                                                    mVar.e(132);
                                                    mVar.c(iF, 1);
                                                    eVar3.i(25, j0Var.g(dVar6));
                                                    eVar3.i(25, j0Var.f("list_item_value"));
                                                    if (cls14.isInterface()) {
                                                        eVar3.g(185, b2.c.f(cls14), "add", "(Ljava/lang/Object;)Z");
                                                        i13 = 182;
                                                    } else {
                                                        i13 = 182;
                                                        eVar3.g(182, b2.c.f(cls14), "add", "(Ljava/lang/Object;)Z");
                                                    }
                                                    eVar3.b(87);
                                                    eVar3.i(25, 1);
                                                    eVar3.i(25, j0Var.g(dVar6));
                                                    eVar3.g(i13, str9, "checkListResolve", "(Ljava/util/Collection;)V");
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(i13, str17, "token", "()I");
                                                    eVar3.f(16);
                                                    eVar3.d(160, cVar32);
                                                    if (zG) {
                                                        eVar3.i(25, j0Var.f("lexer"));
                                                        eVar3.i(21, j0Var.f("fastMatchToken"));
                                                        eVar3.g(i13, str17, str45, "(I)V");
                                                    } else {
                                                        i(12, eVar3, j0Var);
                                                    }
                                                    eVar3.d(167, cVar32);
                                                    eVar3.e(cVar33);
                                                    eVar3.i(25, 1);
                                                    eVar3.i(25, j0Var.f("listContext"));
                                                    str6 = str30;
                                                    StringBuilder sb2 = new StringBuilder(str6);
                                                    sb2.append(b2.c.b(v1.i.class));
                                                    str14 = str23;
                                                    sb2.append(str14);
                                                    str7 = str44;
                                                    eVar3.g(182, str9, str7, sb2.toString());
                                                    eVar3.i(25, j0Var.f("lexer"));
                                                    eVar3.g(182, str17, "token", "()I");
                                                    eVar3.f(15);
                                                    cVar3 = cVar26;
                                                    eVar3.d(160, cVar3);
                                                    j(j0Var, eVar3);
                                                    eVar3.e(cVar27);
                                                    i12 = i11;
                                                    if (i12 == i24 - 1) {
                                                        d(j0Var, eVar3, cVar3);
                                                    }
                                                    str15 = str41;
                                                }
                                            } else {
                                                cls4 = cls3;
                                                str3 = str31;
                                                str4 = str2;
                                                str5 = str29;
                                                cVar2 = cVar10;
                                                cVar3 = cVar5;
                                                str6 = str30;
                                                str7 = str32;
                                                str8 = str36;
                                                str9 = str37;
                                                str10 = str35;
                                                i12 = i11;
                                                str11 = str22;
                                                str12 = str26;
                                                cls5 = cls2;
                                                str13 = str25;
                                                str14 = str23;
                                                u1.c cVar34 = new u1.c();
                                                u1.c cVar35 = new u1.c();
                                                eVar3.i(25, j0Var.f("lexer"));
                                                eVar3.i(25, 0);
                                                eVar3.a(180, (String) j0Var.f10283c, j0.c(dVar6), "[C");
                                                eVar3.g(182, d, "matchField", "([C)Z");
                                                eVar3.d(154, cVar34);
                                                eVar3.b(1);
                                                eVar3.i(58, j0Var.g(dVar6));
                                                eVar3.d(167, cVar35);
                                                eVar3.e(cVar34);
                                                l(i12, eVar3, j0Var);
                                                eVar3.i(21, j0Var.f("matchedCount"));
                                                eVar3.b(4);
                                                eVar3.b(96);
                                                eVar3.i(54, j0Var.f("matchedCount"));
                                                c(j0Var, eVar3, dVar6, cls14, i12);
                                                eVar3.i(25, 1);
                                                String str46 = f9895c;
                                                eVar3.g(182, str46, "getResolveStatus", "()I");
                                                eVar3.f(1);
                                                eVar3.d(160, cVar35);
                                                eVar3.i(25, 1);
                                                eVar3.g(182, str46, "getLastResolveTask", "()" + b2.c.b(v1.a.class));
                                                eVar3.i(58, j0Var.f("resolveTask"));
                                                eVar3.i(25, j0Var.f("resolveTask"));
                                                eVar3.i(25, 1);
                                                eVar3.g(182, str46, "getContext", "()" + b2.c.b(v1.i.class));
                                                str15 = str24;
                                                eVar3.a(181, b2.c.f(v1.a.class), "ownerContext", b2.c.b(v1.i.class));
                                                eVar3.i(25, j0Var.f("resolveTask"));
                                                eVar3.i(25, 0);
                                                eVar3.f(dVar6.f2441a);
                                                eVar3.g(182, b2.c.f(m.class), "getFieldDeserializer", "(Ljava/lang/String;)" + b2.c.b(l.class));
                                                eVar3.a(181, b2.c.f(v1.a.class), "fieldDeserializer", b2.c.b(l.class));
                                                eVar3.i(25, 1);
                                                eVar3.f(0);
                                                eVar3.g(182, str46, "setResolveStatus", "(I)V");
                                                eVar3.e(cVar35);
                                                if (i12 == i24 - 1) {
                                                    d(j0Var, eVar3, cVar3);
                                                }
                                            }
                                        }
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.a(180, str25, str29, str31);
                                        u1.c cVar36 = new u1.c();
                                        eVar3.d(158, cVar36);
                                        i12 = i11;
                                        l(i12, eVar3, j0Var);
                                        eVar3.e(cVar36);
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.a(180, str25, str29, str31);
                                        eVar3.b(89);
                                        eVar3.i(54, j0Var.f(str29));
                                        eVar3.f(-1);
                                        cVar4 = cVar5;
                                        eVar3.d(159, cVar4);
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.a(180, str25, str29, str31);
                                        u1.c cVar37 = cVar;
                                        eVar3.d(158, cVar37);
                                        String str47 = str35;
                                        eVar3.i(21, j0Var.f(str47));
                                        eVar3.b(4);
                                        eVar3.b(96);
                                        cls4 = cls3;
                                        eVar3.i(54, j0Var.f(str47));
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.a(180, str25, str29, str31);
                                        eVar3.f(4);
                                        u1.c cVar38 = cVar10;
                                        eVar3.d(159, cVar38);
                                        eVar3.e(cVar37);
                                        if (i12 == i24 - 1) {
                                            eVar3.i(25, j0Var.f(str22));
                                            eVar3.a(180, str25, str29, str31);
                                            eVar3.f(4);
                                            eVar3.d(160, cVar4);
                                        }
                                        str11 = str22;
                                        cVar3 = cVar4;
                                        str12 = str26;
                                        cVar2 = cVar38;
                                        cls5 = cls2;
                                        str3 = str31;
                                        str4 = str2;
                                        str13 = str25;
                                        str5 = str29;
                                        str10 = str47;
                                        str14 = str23;
                                        str15 = str24;
                                        str6 = str30;
                                        str7 = str32;
                                        str8 = str36;
                                        str9 = str37;
                                    }
                                    cls3 = cls15;
                                    str2 = str38;
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    u1.c cVar39 = new u1.c();
                                    eVar3.d(158, cVar39);
                                    i12 = i11;
                                    l(i12, eVar3, j0Var);
                                    eVar3.e(cVar39);
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.b(89);
                                    eVar3.i(54, j0Var.f(str29));
                                    eVar3.f(-1);
                                    cVar4 = cVar5;
                                    eVar3.d(159, cVar4);
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    u1.c cVar310 = cVar;
                                    eVar3.d(158, cVar310);
                                    String str48 = str35;
                                    eVar3.i(21, j0Var.f(str48));
                                    eVar3.b(4);
                                    eVar3.b(96);
                                    cls4 = cls3;
                                    eVar3.i(54, j0Var.f(str48));
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(4);
                                    u1.c cVar311 = cVar10;
                                    eVar3.d(159, cVar311);
                                    eVar3.e(cVar310);
                                    if (i12 == i24 - 1) {
                                        eVar3.i(25, j0Var.f(str22));
                                        eVar3.a(180, str25, str29, str31);
                                        eVar3.f(4);
                                        eVar3.d(160, cVar4);
                                    }
                                    str11 = str22;
                                    cVar3 = cVar4;
                                    str12 = str26;
                                    cVar2 = cVar311;
                                    cls5 = cls2;
                                    str3 = str31;
                                    str4 = str2;
                                    str13 = str25;
                                    str5 = str29;
                                    str10 = str48;
                                    str14 = str23;
                                    str15 = str24;
                                    str6 = str30;
                                    str7 = str32;
                                    str8 = str36;
                                    str9 = str37;
                                }
                                cls3 = cls15;
                                str2 = str38;
                                eVar3.i(25, j0Var.f(str22));
                                eVar3.a(180, str25, str29, str31);
                                u1.c cVar312 = new u1.c();
                                eVar3.d(158, cVar312);
                                i12 = i11;
                                l(i12, eVar3, j0Var);
                                eVar3.e(cVar312);
                                eVar3.i(25, j0Var.f(str22));
                                eVar3.a(180, str25, str29, str31);
                                eVar3.b(89);
                                eVar3.i(54, j0Var.f(str29));
                                eVar3.f(-1);
                                cVar4 = cVar5;
                                eVar3.d(159, cVar4);
                                eVar3.i(25, j0Var.f(str22));
                                eVar3.a(180, str25, str29, str31);
                                u1.c cVar313 = cVar;
                                eVar3.d(158, cVar313);
                                String str49 = str35;
                                eVar3.i(21, j0Var.f(str49));
                                eVar3.b(4);
                                eVar3.b(96);
                                cls4 = cls3;
                                eVar3.i(54, j0Var.f(str49));
                                eVar3.i(25, j0Var.f(str22));
                                eVar3.a(180, str25, str29, str31);
                                eVar3.f(4);
                                u1.c cVar314 = cVar10;
                                eVar3.d(159, cVar314);
                                eVar3.e(cVar313);
                                if (i12 == i24 - 1) {
                                    eVar3.i(25, j0Var.f(str22));
                                    eVar3.a(180, str25, str29, str31);
                                    eVar3.f(4);
                                    eVar3.d(160, cVar4);
                                }
                                str11 = str22;
                                cVar3 = cVar4;
                                str12 = str26;
                                cVar2 = cVar314;
                                cls5 = cls2;
                                str3 = str31;
                                str4 = str2;
                                str13 = str25;
                                str5 = str29;
                                str10 = str49;
                                str14 = str23;
                                str15 = str24;
                                str6 = str30;
                                str7 = str32;
                                str8 = str36;
                                str9 = str37;
                            }
                            int i25 = i12 + 1;
                            str30 = str6;
                            str23 = str14;
                            str32 = str7;
                            str37 = str9;
                            str26 = str12;
                            cls2 = cls5;
                            length4 = i24;
                            str31 = str3;
                            str25 = str13;
                            cls = cls4;
                            str29 = str5;
                            str35 = str10;
                            str21 = str4;
                            str36 = str8;
                            str24 = str15;
                            cVar5 = cVar3;
                            i23 = i25;
                            str22 = str11;
                            cVar10 = cVar2;
                        }
                        cls3 = cls;
                        str2 = str21;
                        eVar3.i(25, j0Var.f(str22));
                        eVar3.a(180, str25, str29, str31);
                        u1.c cVar315 = new u1.c();
                        eVar3.d(158, cVar315);
                        i12 = i11;
                        l(i12, eVar3, j0Var);
                        eVar3.e(cVar315);
                        eVar3.i(25, j0Var.f(str22));
                        eVar3.a(180, str25, str29, str31);
                        eVar3.b(89);
                        eVar3.i(54, j0Var.f(str29));
                        eVar3.f(-1);
                        cVar4 = cVar5;
                        eVar3.d(159, cVar4);
                        eVar3.i(25, j0Var.f(str22));
                        eVar3.a(180, str25, str29, str31);
                        u1.c cVar316 = cVar;
                        eVar3.d(158, cVar316);
                        String str410 = str35;
                        eVar3.i(21, j0Var.f(str410));
                        eVar3.b(4);
                        eVar3.b(96);
                        cls4 = cls3;
                        eVar3.i(54, j0Var.f(str410));
                        eVar3.i(25, j0Var.f(str22));
                        eVar3.a(180, str25, str29, str31);
                        eVar3.f(4);
                        u1.c cVar317 = cVar10;
                        eVar3.d(159, cVar317);
                        eVar3.e(cVar316);
                        if (i12 == i24 - 1) {
                            eVar3.i(25, j0Var.f(str22));
                            eVar3.a(180, str25, str29, str31);
                            eVar3.f(4);
                            eVar3.d(160, cVar4);
                        }
                        str11 = str22;
                        cVar3 = cVar4;
                        str12 = str26;
                        cVar2 = cVar317;
                        cls5 = cls2;
                        str3 = str31;
                        str4 = str2;
                        str13 = str25;
                        str5 = str29;
                        str10 = str410;
                        str14 = str23;
                        str15 = str24;
                        str6 = str30;
                        str7 = str32;
                        str8 = str36;
                        str9 = str37;
                        int i26 = i12 + 1;
                        str30 = str6;
                        str23 = str14;
                        str32 = str7;
                        str37 = str9;
                        str26 = str12;
                        cls2 = cls5;
                        length4 = i24;
                        str31 = str3;
                        str25 = str13;
                        cls = cls4;
                        str29 = str5;
                        str35 = str10;
                        str21 = str4;
                        str36 = str8;
                        str24 = str15;
                        cVar5 = cVar3;
                        i23 = i26;
                        str22 = str11;
                        cVar10 = cVar2;
                    }
                    int i27 = length4;
                    String str50 = str21;
                    String str51 = str23;
                    String str52 = str24;
                    u1.c cVar40 = cVar5;
                    String str53 = str30;
                    String str54 = str32;
                    String str55 = str37;
                    eVar3.e(cVar10);
                    if (cls12.isInterface() || Modifier.isAbstract(cls12.getModifiers())) {
                        i10 = 1;
                    } else {
                        i10 = 1;
                        a(j0Var, eVar3, true);
                    }
                    eVar3.e(cVar15);
                    eVar3.i(25, i10);
                    eVar3.i(25, j0Var.f("context"));
                    eVar3.g(182, str55, str54, str53 + b2.c.b(v1.i.class) + str51);
                    u1.c cVar41 = new u1.c();
                    eVar3.i(25, j0Var.f("childContext"));
                    eVar3.d(198, cVar41);
                    eVar3.i(25, j0Var.f("childContext"));
                    eVar3.i(25, j0Var.f("instance"));
                    eVar3.a(181, b2.c.f(v1.i.class), "object", "Ljava/lang/Object;");
                    eVar3.e(cVar41);
                    eVar3.i(25, j0Var.f("instance"));
                    b2.i iVar3 = (b2.i) j0Var.f10285f;
                    Method method = iVar3.f2479f;
                    if (method != null) {
                        Class cls16 = iVar3.f2476b;
                        if (cls16 == null) {
                            cls16 = (Class) j0Var.f10282b;
                        }
                        eVar3.g(182, b2.c.f(cls16), method.getName(), "()" + b2.c.b(method.getReturnType()));
                    }
                    eVar3.b(176);
                    eVar3.e(cVar40);
                    a(j0Var, eVar3, true);
                    eVar3.i(25, 0);
                    eVar3.i(25, 1);
                    eVar3.i(25, 2);
                    eVar3.i(25, 3);
                    eVar3.i(25, j0Var.f("instance"));
                    eVar3.i(21, 4);
                    int i28 = i27 / 32;
                    if (i27 != 0 && i27 % 32 != 0) {
                        i28++;
                    }
                    if (i28 == 1) {
                        eVar3.b(4);
                    } else {
                        eVar3.c(16, i28);
                    }
                    eVar3.c(188, 10);
                    for (int i29 = 0; i29 < i28; i29++) {
                        eVar3.b(89);
                        if (i29 == 0) {
                            eVar3.b(3);
                        } else {
                            if (i29 == 1) {
                                eVar3.b(4);
                            } else {
                                eVar3.c(16, i29);
                            }
                            eVar3.i(21, j0Var.f("_asm_flag_" + i29));
                            eVar3.b(79);
                        }
                        eVar3.i(21, j0Var.f("_asm_flag_" + i29));
                        eVar3.b(79);
                    }
                    eVar3.g(182, b2.c.f(m.class), "parseRest", a0.c.o(str50, str55, ";Ljava/lang/reflect/Type;Ljava/lang/Object;Ljava/lang/Object;I[I)Ljava/lang/Object;"));
                    eVar3.h(192, b2.c.f(cls12));
                    eVar3.b(176);
                    eVar3.e(cVar6);
                    eVar3.i(25, 0);
                    eVar3.i(25, 1);
                    eVar3.i(25, 2);
                    eVar3.i(25, 3);
                    eVar3.i(21, 4);
                    eVar3.g(183, b2.c.f(m.class), str52, a0.c.o(str50, str55, ";Ljava/lang/reflect/Type;Ljava/lang/Object;I)Ljava/lang/Object;"));
                    eVar3.b(176);
                    int i30 = j0Var.f10281a;
                    eVar3.f9549h = 10;
                    eVar3.f9550i = i30;
                }
            }
        }
        e(aVar, new j0(str18, iVar, 4));
        byte[] bArrF = aVar.f();
        return (r) this.f9896a.a(str, bArrF.length, bArrF).getConstructor(v1.l.class, b2.i.class).newInstance(lVar, iVar);
    }
}
