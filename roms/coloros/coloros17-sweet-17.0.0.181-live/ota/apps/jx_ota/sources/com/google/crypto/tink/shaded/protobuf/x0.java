package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import okio.Segment;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements l1 {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f6891o = new int[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Unsafe f6892p = x1.l();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f6893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f6894b;
    public final int c;
    public final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w0 f6895e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f6896f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f6897g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int[] f6898h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f6899i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f6900j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final z0 f6901k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q0 f6902l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n1 f6903m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final t0 f6904n;

    public x0(int[] iArr, Object[] objArr, int i9, int i10, w0 w0Var, boolean z10, int[] iArr2, int i11, int i12, z0 z0Var, q0 q0Var, n1 n1Var, y yVar, t0 t0Var) {
        this.f6893a = iArr;
        this.f6894b = objArr;
        this.c = i9;
        this.d = i10;
        this.f6896f = w0Var instanceof f0;
        this.f6897g = z10;
        this.f6898h = iArr2;
        this.f6899i = i11;
        this.f6900j = i12;
        this.f6901k = z0Var;
        this.f6902l = q0Var;
        this.f6903m = n1Var;
        this.f6895e = w0Var;
        this.f6904n = t0Var;
    }

    public static long A(Object obj, long j2) {
        return ((Long) x1.d.l(obj, j2)).longValue();
    }

    public static Field J(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder sbV = androidx.view.e.v("Field ", str, " for ");
            sbV.append(cls.getName());
            sbV.append(" not found. Known fields are ");
            sbV.append(Arrays.toString(declaredFields));
            throw new RuntimeException(sbV.toString());
        }
    }

    public static int N(int i9) {
        return (i9 & 267386880) >>> 20;
    }

    public static void Q(int i9, Object obj, u uVar) throws CodedOutputStream$OutOfSpaceException {
        if (!(obj instanceof String)) {
            uVar.c(i9, (ByteString) obj);
            return;
        }
        String str = (String) obj;
        t tVar = (t) uVar.f6883a;
        tVar.E(i9, 2);
        int i10 = tVar.d;
        try {
            int iU = t.u(str.length() * 3);
            int iU2 = t.u(str.length());
            byte[] bArr = tVar.f6881b;
            int i11 = tVar.c;
            if (iU2 == iU) {
                int i12 = i10 + iU2;
                tVar.d = i12;
                int iR = z1.f6917a.R(str, bArr, i12, i11 - i12);
                tVar.d = i10;
                tVar.F((iR - i10) - iU2);
                tVar.d = iR;
            } else {
                tVar.F(z1.c(str));
                int i13 = tVar.d;
                tVar.d = z1.f6917a.R(str, bArr, i13, i11 - i13);
            }
        } catch (Utf8$UnpairedSurrogateException e3) {
            tVar.d = i10;
            t.f6878e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e3);
            byte[] bytes = str.getBytes(l0.f6837a);
            try {
                tVar.F(bytes.length);
                tVar.y(bytes, 0, bytes.length);
            } catch (CodedOutputStream$OutOfSpaceException e10) {
                throw e10;
            } catch (IndexOutOfBoundsException e11) {
                throw new CodedOutputStream$OutOfSpaceException(e11);
            }
        } catch (IndexOutOfBoundsException e12) {
            throw new CodedOutputStream$OutOfSpaceException(e12);
        }
    }

    public static o1 p(Object obj) {
        f0 f0Var = (f0) obj;
        o1 o1Var = f0Var.unknownFields;
        if (o1Var != o1.f6852f) {
            return o1Var;
        }
        o1 o1VarB = o1.b();
        f0Var.unknownFields = o1VarB;
        return o1VarB;
    }

    public static List s(a aVar, long j2) {
        return (List) x1.d.l(aVar, j2);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x0285  */
    /* JADX WARN: Code duplicated, block: B:129:0x028a  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a3  */
    public static x0 x(g1 g1Var, z0 z0Var, q0 q0Var, n1 n1Var, y yVar, t0 t0Var) {
        int i9;
        int iCharAt;
        int iCharAt2;
        int i10;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        int i15;
        char cCharAt;
        int i16;
        char cCharAt2;
        int i17;
        char cCharAt3;
        int i18;
        char cCharAt4;
        int i19;
        char cCharAt5;
        int i20;
        char cCharAt6;
        int i21;
        char cCharAt7;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        boolean z10;
        int i25;
        int i26;
        int i27;
        int iObjectFieldOffset;
        int i28;
        int iObjectFieldOffset2;
        int i29;
        int iObjectFieldOffset3;
        Field fieldJ;
        int i30;
        char cCharAt9;
        int i31;
        int i32;
        int i33;
        Object obj;
        Field fieldJ2;
        int i34;
        Object obj2;
        Field fieldJ3;
        int i35;
        char cCharAt10;
        int i36;
        char cCharAt11;
        int i37;
        char cCharAt12;
        int i38;
        char cCharAt13;
        char cCharAt14;
        if (!(g1Var instanceof g1)) {
            androidx.view.e.x(g1Var);
            throw null;
        }
        int i39 = 0;
        boolean z11 = g1Var.d() == ProtoSyntax.PROTO3;
        String strC = g1Var.c();
        int length = strC.length();
        int iCharAt3 = strC.charAt(0);
        if (iCharAt3 >= 55296) {
            int i40 = iCharAt3 & 8191;
            int i41 = 1;
            int i42 = 13;
            while (true) {
                i9 = i41 + 1;
                cCharAt14 = strC.charAt(i41);
                if (cCharAt14 < 55296) {
                    break;
                }
                i40 |= (cCharAt14 & 8191) << i42;
                i42 += 13;
                i41 = i9;
            }
            iCharAt3 = i40 | (cCharAt14 << i42);
        } else {
            i9 = 1;
        }
        int i43 = i9 + 1;
        int iCharAt4 = strC.charAt(i9);
        if (iCharAt4 >= 55296) {
            int i44 = iCharAt4 & 8191;
            int i45 = 13;
            while (true) {
                i38 = i43 + 1;
                cCharAt13 = strC.charAt(i43);
                if (cCharAt13 < 55296) {
                    break;
                }
                i44 |= (cCharAt13 & 8191) << i45;
                i45 += 13;
                i43 = i38;
            }
            iCharAt4 = i44 | (cCharAt13 << i45);
            i43 = i38;
        }
        if (iCharAt4 == 0) {
            i13 = 0;
            iCharAt = 0;
            iCharAt2 = 0;
            i14 = 0;
            i11 = 0;
            iArr = f6891o;
            i12 = 0;
        } else {
            int i46 = i43 + 1;
            int iCharAt5 = strC.charAt(i43);
            if (iCharAt5 >= 55296) {
                int i47 = iCharAt5 & 8191;
                int i48 = 13;
                while (true) {
                    i22 = i46 + 1;
                    cCharAt8 = strC.charAt(i46);
                    if (cCharAt8 < 55296) {
                        break;
                    }
                    i47 |= (cCharAt8 & 8191) << i48;
                    i48 += 13;
                    i46 = i22;
                }
                iCharAt5 = i47 | (cCharAt8 << i48);
                i46 = i22;
            }
            int i49 = i46 + 1;
            int iCharAt6 = strC.charAt(i46);
            if (iCharAt6 >= 55296) {
                int i50 = iCharAt6 & 8191;
                int i51 = 13;
                while (true) {
                    i21 = i49 + 1;
                    cCharAt7 = strC.charAt(i49);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i50 |= (cCharAt7 & 8191) << i51;
                    i51 += 13;
                    i49 = i21;
                }
                iCharAt6 = i50 | (cCharAt7 << i51);
                i49 = i21;
            }
            int i52 = i49 + 1;
            iCharAt = strC.charAt(i49);
            if (iCharAt >= 55296) {
                int i53 = iCharAt & 8191;
                int i54 = 13;
                while (true) {
                    i20 = i52 + 1;
                    cCharAt6 = strC.charAt(i52);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i53 |= (cCharAt6 & 8191) << i54;
                    i54 += 13;
                    i52 = i20;
                }
                iCharAt = i53 | (cCharAt6 << i54);
                i52 = i20;
            }
            int i55 = i52 + 1;
            int iCharAt7 = strC.charAt(i52);
            if (iCharAt7 >= 55296) {
                int i56 = iCharAt7 & 8191;
                int i57 = 13;
                while (true) {
                    i19 = i55 + 1;
                    cCharAt5 = strC.charAt(i55);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i56 |= (cCharAt5 & 8191) << i57;
                    i57 += 13;
                    i55 = i19;
                }
                iCharAt7 = i56 | (cCharAt5 << i57);
                i55 = i19;
            }
            int i58 = i55 + 1;
            iCharAt2 = strC.charAt(i55);
            if (iCharAt2 >= 55296) {
                int i59 = iCharAt2 & 8191;
                int i60 = 13;
                while (true) {
                    i18 = i58 + 1;
                    cCharAt4 = strC.charAt(i58);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i59 |= (cCharAt4 & 8191) << i60;
                    i60 += 13;
                    i58 = i18;
                }
                iCharAt2 = i59 | (cCharAt4 << i60);
                i58 = i18;
            }
            int i61 = i58 + 1;
            int iCharAt8 = strC.charAt(i58);
            if (iCharAt8 >= 55296) {
                int i62 = iCharAt8 & 8191;
                int i63 = 13;
                while (true) {
                    i17 = i61 + 1;
                    cCharAt3 = strC.charAt(i61);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i62 |= (cCharAt3 & 8191) << i63;
                    i63 += 13;
                    i61 = i17;
                }
                iCharAt8 = i62 | (cCharAt3 << i63);
                i61 = i17;
            }
            int i64 = i61 + 1;
            int iCharAt9 = strC.charAt(i61);
            if (iCharAt9 >= 55296) {
                int i65 = iCharAt9 & 8191;
                int i66 = i64;
                int i67 = 13;
                while (true) {
                    i16 = i66 + 1;
                    cCharAt2 = strC.charAt(i66);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i65 |= (cCharAt2 & 8191) << i67;
                    i67 += 13;
                    i66 = i16;
                }
                iCharAt9 = i65 | (cCharAt2 << i67);
                i10 = i16;
            } else {
                i10 = i64;
            }
            int i68 = i10 + 1;
            int iCharAt10 = strC.charAt(i10);
            if (iCharAt10 >= 55296) {
                int i69 = iCharAt10 & 8191;
                int i70 = i68;
                int i71 = 13;
                while (true) {
                    i15 = i70 + 1;
                    cCharAt = strC.charAt(i70);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i69 |= (cCharAt & 8191) << i71;
                    i71 += 13;
                    i70 = i15;
                }
                iCharAt10 = i69 | (cCharAt << i71);
                i68 = i15;
            }
            int[] iArr2 = new int[iCharAt10 + iCharAt8 + iCharAt9];
            i11 = (iCharAt5 * 2) + iCharAt6;
            i12 = iCharAt7;
            iArr = iArr2;
            i13 = iCharAt8;
            i14 = iCharAt10;
            i39 = iCharAt5;
            i43 = i68;
        }
        Unsafe unsafe = f6892p;
        Object[] objArrB = g1Var.b();
        Class<?> cls = g1Var.a().getClass();
        int[] iArr3 = new int[iCharAt2 * 3];
        Object[] objArr = new Object[iCharAt2 * 2];
        int i72 = i14 + i13;
        int i73 = i14;
        int i74 = i72;
        int i75 = 0;
        int i76 = 0;
        while (i43 < length) {
            int i77 = i43 + 1;
            int iCharAt11 = strC.charAt(i43);
            int i78 = length;
            if (iCharAt11 >= 55296) {
                int i79 = iCharAt11 & 8191;
                int i80 = i77;
                int i81 = 13;
                while (true) {
                    i37 = i80 + 1;
                    cCharAt12 = strC.charAt(i80);
                    i23 = i14;
                    if (cCharAt12 < 55296) {
                        break;
                    }
                    i79 |= (cCharAt12 & 8191) << i81;
                    i81 += 13;
                    i80 = i37;
                    i14 = i23;
                }
                iCharAt11 = i79 | (cCharAt12 << i81);
                i24 = i37;
            } else {
                i23 = i14;
                i24 = i77;
            }
            int i82 = i24 + 1;
            int iCharAt12 = strC.charAt(i24);
            if (iCharAt12 >= 55296) {
                int i83 = iCharAt12 & 8191;
                int i84 = i82;
                int i85 = 13;
                while (true) {
                    i36 = i84 + 1;
                    cCharAt11 = strC.charAt(i84);
                    z10 = z11;
                    if (cCharAt11 < 55296) {
                        break;
                    }
                    i83 |= (cCharAt11 & 8191) << i85;
                    i85 += 13;
                    i84 = i36;
                    z11 = z10;
                }
                iCharAt12 = i83 | (cCharAt11 << i85);
                i25 = i36;
            } else {
                z10 = z11;
                i25 = i82;
            }
            int i86 = iCharAt12 & 255;
            int i87 = i12;
            if ((iCharAt12 & Segment.SHARE_MINIMUM) != 0) {
                iArr[i75] = i76;
                i75++;
            }
            if (i86 >= 51) {
                int i88 = i25 + 1;
                int iCharAt13 = strC.charAt(i25);
                char c = 55296;
                if (iCharAt13 >= 55296) {
                    int i89 = iCharAt13 & 8191;
                    int i90 = 13;
                    while (true) {
                        i35 = i88 + 1;
                        cCharAt10 = strC.charAt(i88);
                        if (cCharAt10 < c) {
                            break;
                        }
                        i89 |= (cCharAt10 & 8191) << i90;
                        i90 += 13;
                        i88 = i35;
                        c = 55296;
                    }
                    iCharAt13 = i89 | (cCharAt10 << i90);
                    i88 = i35;
                }
                int i91 = i86 - 51;
                int i92 = i88;
                if (i91 == 9 || i91 == 17) {
                    i32 = i11 + 1;
                    objArr[((i76 / 3) * 2) + 1] = objArrB[i11];
                } else {
                    if (i91 == 12 && (iCharAt3 & 1) == 1) {
                        i32 = i11 + 1;
                        objArr[((i76 / 3) * 2) + 1] = objArrB[i11];
                    }
                    i33 = iCharAt13 * 2;
                    obj = objArrB[i33];
                    if (obj instanceof Field) {
                        fieldJ2 = (Field) obj;
                    } else {
                        fieldJ2 = J(cls, (String) obj);
                        objArrB[i33] = fieldJ2;
                    }
                    iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldJ2);
                    i34 = i33 + 1;
                    obj2 = objArrB[i34];
                    if (obj2 instanceof Field) {
                        fieldJ3 = (Field) obj2;
                    } else {
                        fieldJ3 = J(cls, (String) obj2);
                        objArrB[i34] = fieldJ3;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldJ3);
                    iCharAt12 = iCharAt12;
                    i27 = i92;
                    i28 = 0;
                    int i93 = i11;
                    strC = strC;
                    i29 = i93;
                }
                i11 = i32;
                i33 = iCharAt13 * 2;
                obj = objArrB[i33];
                if (obj instanceof Field) {
                    fieldJ2 = (Field) obj;
                } else {
                    fieldJ2 = J(cls, (String) obj);
                    objArrB[i33] = fieldJ2;
                }
                iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldJ2);
                i34 = i33 + 1;
                obj2 = objArrB[i34];
                if (obj2 instanceof Field) {
                    fieldJ3 = (Field) obj2;
                } else {
                    fieldJ3 = J(cls, (String) obj2);
                    objArrB[i34] = fieldJ3;
                }
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldJ3);
                iCharAt12 = iCharAt12;
                i27 = i92;
                i28 = 0;
                int i94 = i11;
                strC = strC;
                i29 = i94;
            } else {
                int i95 = i11 + 1;
                Field fieldJ4 = J(cls, (String) objArrB[i11]);
                if (i86 == 9 || i86 == 17) {
                    iCharAt12 = iCharAt12;
                    i26 = 1;
                    objArr[((i76 / 3) * 2) + 1] = fieldJ4.getType();
                } else {
                    if (i86 == 27 || i86 == 49) {
                        iCharAt12 = iCharAt12;
                        i26 = 1;
                        i31 = i11 + 2;
                        objArr[((i76 / 3) * 2) + 1] = objArrB[i95];
                    } else if (i86 == 12 || i86 == 30 || i86 == 44) {
                        iCharAt12 = iCharAt12;
                        i26 = 1;
                        if ((iCharAt3 & 1) == 1) {
                            i31 = i11 + 2;
                            objArr[((i76 / 3) * 2) + 1] = objArrB[i95];
                        }
                    } else {
                        if (i86 == 50) {
                            int i96 = i73 + 1;
                            iArr[i73] = i76;
                            int i97 = (i76 / 3) * 2;
                            int i98 = i11 + 2;
                            objArr[i97] = objArrB[i95];
                            if ((iCharAt12 & 2048) != 0) {
                                i95 = i11 + 3;
                                objArr[i97 + 1] = objArrB[i98];
                                i73 = i96;
                            } else {
                                i73 = i96;
                                i95 = i98;
                            }
                        }
                        i26 = 1;
                    }
                    i95 = i31;
                }
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldJ4);
                if ((iCharAt3 & 1) != i26 || i86 > 17) {
                    i27 = i25;
                    iObjectFieldOffset = 0;
                    i28 = 0;
                } else {
                    i27 = i25 + 1;
                    int iCharAt14 = strC.charAt(i25);
                    if (iCharAt14 >= 55296) {
                        int i99 = iCharAt14 & 8191;
                        int i100 = 13;
                        while (true) {
                            i30 = i27 + 1;
                            cCharAt9 = strC.charAt(i27);
                            if (cCharAt9 < 55296) {
                                break;
                            }
                            i99 |= (cCharAt9 & 8191) << i100;
                            i100 += 13;
                            i27 = i30;
                        }
                        iCharAt14 = i99 | (cCharAt9 << i100);
                        i27 = i30;
                    }
                    int i101 = (iCharAt14 / 32) + (i39 * 2);
                    Object obj3 = objArrB[i101];
                    if (obj3 instanceof Field) {
                        fieldJ = (Field) obj3;
                    } else {
                        fieldJ = J(cls, (String) obj3);
                        objArrB[i101] = fieldJ;
                    }
                    iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldJ);
                    i28 = iCharAt14 % 32;
                }
                if (i86 >= 18 && i86 <= 49) {
                    iArr[i74] = iObjectFieldOffset4;
                    i74++;
                }
                iObjectFieldOffset2 = iObjectFieldOffset;
                i29 = i95;
                iObjectFieldOffset3 = iObjectFieldOffset4;
            }
            int i102 = i76 + 1;
            iArr3[i76] = iCharAt11;
            int i103 = i76 + 2;
            int i104 = i29;
            int i105 = iCharAt12;
            Unsafe unsafe2 = unsafe;
            iArr3[i102] = ((i105 & 256) != 0 ? 268435456 : 0) | ((i105 & 512) != 0 ? 536870912 : 0) | (i86 << 20) | iObjectFieldOffset3;
            i76 += 3;
            iArr3[i103] = (i28 << 20) | iObjectFieldOffset2;
            i43 = i27;
            strC = strC;
            i11 = i104;
            i12 = i87;
            length = i78;
            i75 = i75;
            i14 = i23;
            z11 = z10;
            unsafe = unsafe2;
            iCharAt = iCharAt;
        }
        return new x0(iArr3, objArr, iCharAt, i12, g1Var.a(), z11, iArr, i14, i72, z0Var, q0Var, n1Var, yVar, t0Var);
    }

    public static long y(int i9) {
        return i9 & 1048575;
    }

    public static int z(Object obj, long j2) {
        return ((Integer) x1.d.l(obj, j2)).intValue();
    }

    public final void B(Object obj, int i9, long j2) {
        Unsafe unsafe = f6892p;
        Object objN = n(i9);
        Object object = unsafe.getObject(obj, j2);
        this.f6904n.getClass();
        if (t0.c(object)) {
            MapFieldLite mapFieldLiteE = t0.e();
            t0.d(mapFieldLiteE, object);
            unsafe.putObject(obj, j2, mapFieldLiteE);
        }
        t0.a(objN);
        throw null;
    }

    public final int C(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, int i15, long j2, int i16, d dVar) throws InvalidProtocolBufferException {
        Unsafe unsafe = f6892p;
        long j3 = this.f6893a[i16 + 2] & 1048575;
        switch (i15) {
            case 51:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j2, Double.valueOf(y1.i(i9, bArr)));
                int i17 = i9 + 8;
                unsafe.putInt(obj, j3, i12);
                return i17;
            case 52:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j2, Float.valueOf(y1.o(i9, bArr)));
                int i18 = i9 + 4;
                unsafe.putInt(obj, j3, i12);
                return i18;
            case 53:
            case 54:
                if (i13 != 0) {
                    return i9;
                }
                int iP = y1.P(bArr, i9, dVar);
                unsafe.putObject(obj, j2, Long.valueOf(dVar.f6815b));
                unsafe.putInt(obj, j3, i12);
                return iP;
            case 55:
            case 62:
                if (i13 != 0) {
                    return i9;
                }
                int iN = y1.N(bArr, i9, dVar);
                unsafe.putObject(obj, j2, Integer.valueOf(dVar.f6814a));
                unsafe.putInt(obj, j3, i12);
                return iN;
            case 56:
            case 65:
                if (i13 != 1) {
                    return i9;
                }
                unsafe.putObject(obj, j2, Long.valueOf(y1.m(i9, bArr)));
                int i19 = i9 + 8;
                unsafe.putInt(obj, j3, i12);
                return i19;
            case 57:
            case 64:
                if (i13 != 5) {
                    return i9;
                }
                unsafe.putObject(obj, j2, Integer.valueOf(y1.k(i9, bArr)));
                int i20 = i9 + 4;
                unsafe.putInt(obj, j3, i12);
                return i20;
            case 58:
                if (i13 != 0) {
                    return i9;
                }
                int iP2 = y1.P(bArr, i9, dVar);
                unsafe.putObject(obj, j2, Boolean.valueOf(dVar.f6815b != 0));
                unsafe.putInt(obj, j3, i12);
                return iP2;
            case 59:
                if (i13 != 2) {
                    return i9;
                }
                int iN2 = y1.N(bArr, i9, dVar);
                int i21 = dVar.f6814a;
                if (i21 == 0) {
                    unsafe.putObject(obj, j2, "");
                } else {
                    if ((i14 & 536870912) != 0 && !z1.f(iN2, bArr, iN2 + i21)) {
                        throw InvalidProtocolBufferException.invalidUtf8();
                    }
                    unsafe.putObject(obj, j2, new String(bArr, iN2, i21, l0.f6837a));
                    iN2 += i21;
                }
                unsafe.putInt(obj, j3, i12);
                return iN2;
            case 60:
                if (i13 != 2) {
                    return i9;
                }
                int iS = y1.s(o(i16), bArr, i9, i10, dVar);
                Object object = unsafe.getInt(obj, j3) == i12 ? unsafe.getObject(obj, j2) : null;
                if (object == null) {
                    unsafe.putObject(obj, j2, dVar.c);
                } else {
                    unsafe.putObject(obj, j2, l0.c(object, dVar.c));
                }
                unsafe.putInt(obj, j3, i12);
                return iS;
            case 61:
                if (i13 != 2) {
                    return i9;
                }
                int iG = y1.g(bArr, i9, dVar);
                unsafe.putObject(obj, j2, dVar.c);
                unsafe.putInt(obj, j3, i12);
                return iG;
            case 63:
                if (i13 != 0) {
                    return i9;
                }
                int iN3 = y1.N(bArr, i9, dVar);
                int i22 = dVar.f6814a;
                j0 j0VarM = m(i16);
                if (j0VarM == null || j0VarM.a(i22)) {
                    unsafe.putObject(obj, j2, Integer.valueOf(i22));
                    unsafe.putInt(obj, j3, i12);
                } else {
                    p(obj).c(i11, Long.valueOf(i22));
                }
                return iN3;
            case 66:
                if (i13 != 0) {
                    return i9;
                }
                int iN4 = y1.N(bArr, i9, dVar);
                unsafe.putObject(obj, j2, Integer.valueOf(r.b(dVar.f6814a)));
                unsafe.putInt(obj, j3, i12);
                return iN4;
            case 67:
                if (i13 != 0) {
                    return i9;
                }
                int iP3 = y1.P(bArr, i9, dVar);
                unsafe.putObject(obj, j2, Long.valueOf(r.c(dVar.f6815b)));
                unsafe.putInt(obj, j3, i12);
                return iP3;
            case 68:
                if (i13 != 3) {
                    return i9;
                }
                int iQ = y1.q(o(i16), bArr, i9, i10, (i11 & (-8)) | 4, dVar);
                Object object2 = unsafe.getInt(obj, j3) == i12 ? unsafe.getObject(obj, j2) : null;
                if (object2 == null) {
                    unsafe.putObject(obj, j2, dVar.c);
                } else {
                    unsafe.putObject(obj, j2, l0.c(object2, dVar.c));
                }
                unsafe.putInt(obj, j3, i12);
                return iQ;
            default:
                return i9;
        }
    }

    public final int D(Object obj, byte[] bArr, int i9, int i10, int i11, d dVar) {
        Unsafe unsafe;
        Object obj2;
        int i12;
        int iM;
        int i13;
        int iM2;
        int iM3;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int iP;
        int i24;
        int i25;
        int i26;
        x0 x0Var = this;
        Object obj3 = obj;
        bArr = bArr;
        i10 = i10;
        int i27 = i11;
        dVar = dVar;
        Unsafe unsafe2 = f6892p;
        int iJ = i9;
        int i28 = -1;
        int i29 = 0;
        int i30 = 0;
        int i31 = 0;
        int i32 = -1;
        while (true) {
            if (iJ < i10) {
                int i33 = iJ + 1;
                byte b4 = bArr[iJ];
                if (b4 < 0) {
                    iM = y1.M(b4, bArr, i33, dVar);
                    i12 = dVar.f6814a;
                } else {
                    i12 = b4;
                    iM = i33;
                }
                int i34 = i12 >>> 3;
                int i35 = i12 & 7;
                int i36 = x0Var.d;
                int i37 = iM;
                int i38 = x0Var.c;
                int i39 = i12;
                if (i34 > i28) {
                    iM3 = (i34 < i38 || i34 > i36) ? -1 : x0Var.M(i34, i29 / 3);
                    i14 = -1;
                    i13 = 0;
                } else {
                    if (i34 < i38 || i34 > i36) {
                        i13 = 0;
                        iM2 = -1;
                    } else {
                        i13 = 0;
                        iM2 = x0Var.M(i34, 0);
                    }
                    iM3 = iM2;
                    i14 = -1;
                }
                if (iM3 == i14) {
                    i15 = i13;
                    i16 = i31;
                    i17 = i34;
                    unsafe = unsafe2;
                    i11 = i27;
                    obj2 = obj3;
                    i18 = i37;
                    i19 = i39;
                } else {
                    int[] iArr = x0Var.f6893a;
                    int i40 = iArr[iM3 + 1];
                    int iN = N(i40);
                    long j2 = i40 & 1048575;
                    if (iN <= 17) {
                        int i41 = iArr[iM3 + 2];
                        int i42 = 1 << (i41 >>> 20);
                        int i43 = i41 & 1048575;
                        if (i43 != i32) {
                            if (i32 != -1) {
                                unsafe2.putInt(obj3, i32, i31);
                                i24 = i43;
                            } else {
                                i24 = i43;
                            }
                            i20 = i24;
                            i21 = unsafe2.getInt(obj3, i24);
                        } else {
                            i20 = i32;
                            i21 = i31;
                        }
                        switch (iN) {
                            case 0:
                                i17 = i34;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                i18 = i37;
                                if (i35 == 1) {
                                    x1.q(obj3, j2, y1.i(i18, bArr));
                                    iJ = i18 + 8;
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 1:
                                i17 = i34;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                i18 = i37;
                                if (i35 == 5) {
                                    x1.r(obj3, j2, y1.o(i18, bArr));
                                    iJ = i18 + 4;
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 2:
                            case 3:
                                i17 = i34;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                i18 = i37;
                                if (i35 == 0) {
                                    iP = y1.P(bArr, i18, dVar);
                                    unsafe2.putLong(obj, j2, dVar.f6815b);
                                    i31 = i21 | i42;
                                    iJ = iP;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 4:
                            case 11:
                                i17 = i34;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                i18 = i37;
                                if (i35 == 0) {
                                    iJ = y1.N(bArr, i18, dVar);
                                    unsafe2.putInt(obj3, j2, dVar.f6814a);
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 5:
                            case 14:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 1) {
                                    unsafe2.putLong(obj, j2, y1.m(i22, bArr));
                                    iJ = i22 + 8;
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 6:
                            case 13:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 5) {
                                    unsafe2.putInt(obj3, j2, y1.k(i22, bArr));
                                    iJ = i22 + 4;
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 7:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 0) {
                                    iJ = y1.P(bArr, i22, dVar);
                                    x1.m(obj3, j2, dVar.f6815b != 0);
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 8:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 2) {
                                    iJ = (i40 & 536870912) == 0 ? y1.F(bArr, i22, dVar) : y1.I(bArr, i22, dVar);
                                    unsafe2.putObject(obj3, j2, dVar.c);
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 9:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 2) {
                                    iJ = y1.s(x0Var.o(i23), bArr, i22, i10, dVar);
                                    if ((i21 & i42) == 0) {
                                        unsafe2.putObject(obj3, j2, dVar.c);
                                    } else {
                                        unsafe2.putObject(obj3, j2, l0.c(unsafe2.getObject(obj3, j2), dVar.c));
                                    }
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 10:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 2) {
                                    iJ = y1.g(bArr, i22, dVar);
                                    unsafe2.putObject(obj3, j2, dVar.c);
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 12:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 0) {
                                    iJ = y1.N(bArr, i22, dVar);
                                    int i44 = dVar.f6814a;
                                    j0 j0VarM = x0Var.m(i23);
                                    if (j0VarM == null || j0VarM.a(i44)) {
                                        unsafe2.putInt(obj3, j2, i44);
                                        i31 = i21 | i42;
                                    } else {
                                        p(obj).c(i19, Long.valueOf(i44));
                                        i31 = i21;
                                    }
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 15:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                bArr = bArr;
                                i23 = iM3;
                                if (i35 == 0) {
                                    iJ = y1.N(bArr, i22, dVar);
                                    unsafe2.putInt(obj3, j2, r.b(dVar.f6814a));
                                    i31 = i21 | i42;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 16:
                                i17 = i34;
                                i22 = i37;
                                i19 = i39;
                                int i45 = iM3;
                                if (i35 == 0) {
                                    bArr = bArr;
                                    iP = y1.P(bArr, i22, dVar);
                                    i23 = i45;
                                    unsafe2.putLong(obj, j2, r.c(dVar.f6815b));
                                    i31 = i21 | i42;
                                    iJ = iP;
                                    i30 = i19;
                                    i29 = i23;
                                    i28 = i17;
                                    i32 = i20;
                                    i27 = i11;
                                } else {
                                    i23 = i45;
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            case 17:
                                if (i35 == 3) {
                                    int i46 = iM3;
                                    iJ = y1.q(x0Var.o(iM3), bArr, i37, i10, (i34 << 3) | 4, dVar);
                                    if ((i21 & i42) == 0) {
                                        unsafe2.putObject(obj3, j2, dVar.c);
                                    } else {
                                        unsafe2.putObject(obj3, j2, l0.c(unsafe2.getObject(obj3, j2), dVar.c));
                                    }
                                    i31 = i21 | i42;
                                    bArr = bArr;
                                    i27 = i11;
                                    i29 = i46;
                                    i30 = i39;
                                    i28 = i34;
                                    i32 = i20;
                                } else {
                                    i17 = i34;
                                    i22 = i37;
                                    i19 = i39;
                                    i23 = iM3;
                                    i18 = i22;
                                    i16 = i21;
                                    unsafe = unsafe2;
                                    i15 = i23;
                                    obj2 = obj3;
                                    i32 = i20;
                                }
                                break;
                            default:
                                i23 = iM3;
                                i17 = i34;
                                i18 = i37;
                                i19 = i39;
                                i16 = i21;
                                unsafe = unsafe2;
                                i15 = i23;
                                obj2 = obj3;
                                i32 = i20;
                                break;
                        }
                    } else {
                        i17 = i34;
                        bArr = bArr;
                        int i47 = iM3;
                        if (iN != 27) {
                            i16 = i31;
                            i20 = i32;
                            if (iN <= 49) {
                                unsafe = unsafe2;
                                i15 = i47;
                                iJ = E(obj, bArr, i37, i10, i39, i17, i35, i47, i40, iN, j2, dVar);
                                if (iJ != i37) {
                                    x0Var = this;
                                    obj3 = obj;
                                    bArr = bArr;
                                    i10 = i10;
                                    i27 = i11;
                                    dVar = dVar;
                                    i31 = i16;
                                    i28 = i17;
                                    i30 = i39;
                                    i32 = i20;
                                    unsafe2 = unsafe;
                                    i29 = i15;
                                } else {
                                    obj2 = obj;
                                    i18 = iJ;
                                    i19 = i39;
                                    i32 = i20;
                                }
                            } else {
                                i25 = i37;
                                i26 = i39;
                                unsafe = unsafe2;
                                i15 = i47;
                                if (iN != 50) {
                                    obj2 = obj;
                                    iJ = C(obj, bArr, i25, i10, i26, i17, i35, i40, iN, j2, i15, dVar);
                                    if (iJ != i25) {
                                        i27 = i11;
                                        obj3 = obj2;
                                        i31 = i16;
                                        i28 = i17;
                                        i30 = i26;
                                        i32 = i20;
                                        i29 = i15;
                                        unsafe2 = unsafe;
                                    } else {
                                        i11 = i11;
                                        i18 = iJ;
                                        i19 = i26;
                                        i32 = i20;
                                    }
                                } else if (i35 == 2) {
                                    B(obj, i15, j2);
                                    throw null;
                                }
                                x0Var = this;
                            }
                        } else if (i35 == 2) {
                            b bVar = (b) ((k0) unsafe2.getObject(obj3, j2));
                            boolean zB = bVar.b();
                            b bVar2 = bVar;
                            if (!zB) {
                                int size = bVar.size();
                                k0 k0VarC = bVar.c(size == 0 ? 10 : size * 2);
                                unsafe2.putObject(obj3, j2, k0VarC);
                                bVar2 = k0VarC;
                            }
                            i20 = i32;
                            iJ = y1.t(x0Var.o(i47), i39, bArr, i37, i10, bVar2, dVar);
                            i30 = i39;
                            i29 = i47;
                            i31 = i31;
                            i28 = i17;
                            i32 = i20;
                            i27 = i11;
                        } else {
                            i16 = i31;
                            i20 = i32;
                            i25 = i37;
                            i26 = i39;
                            unsafe = unsafe2;
                            i15 = i47;
                        }
                        i11 = i11;
                        i18 = i25;
                        i19 = i26;
                        i32 = i20;
                        obj2 = obj;
                    }
                }
                if (i19 != i11 || i11 == 0) {
                    i15 = i15;
                    iJ = y1.J(i19, bArr, i18, i10, p(obj), dVar);
                    i27 = i11;
                    i30 = i19;
                    obj3 = obj2;
                    i31 = i16;
                    i28 = i17;
                    unsafe2 = unsafe;
                    i29 = i15;
                    x0Var = this;
                } else {
                    iJ = i18;
                    i30 = i19;
                    i31 = i16;
                }
            } else {
                unsafe = unsafe2;
                i11 = i27;
                obj2 = obj3;
            }
        }
        if (i32 != -1) {
            unsafe.putInt(obj2, i32, i31);
        }
        for (int i48 = this.f6899i; i48 < this.f6900j; i48++) {
            l(this.f6898h[i48], obj2, null);
        }
        if (i11 == 0) {
            if (iJ != i10) {
                throw InvalidProtocolBufferException.parseFailure();
            }
        } else if (iJ > i10 || i30 != i11) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return iJ;
    }

    public final int E(Object obj, byte[] bArr, int i9, int i10, int i11, int i12, int i13, int i14, long j2, int i15, long j3, d dVar) throws InvalidProtocolBufferException {
        int iO;
        Unsafe unsafe = f6892p;
        b bVar = (b) ((k0) unsafe.getObject(obj, j3));
        boolean zB = bVar.b();
        b bVar2 = bVar;
        if (!zB) {
            int size = bVar.size();
            k0 k0VarC = bVar.c(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j3, k0VarC);
            bVar2 = k0VarC;
        }
        switch (i15) {
            case 18:
            case 35:
                if (i13 == 2) {
                    return y1.v(bArr, i9, bVar2, dVar);
                }
                return i13 == 1 ? y1.j(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 19:
            case 36:
                if (i13 == 2) {
                    return y1.y(bArr, i9, bVar2, dVar);
                }
                return i13 == 5 ? y1.p(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i13 == 2) {
                    return y1.C(bArr, i9, bVar2, dVar);
                }
                return i13 == 0 ? y1.Q(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 22:
            case 29:
            case 39:
            case 43:
                if (i13 == 2) {
                    return y1.B(bArr, i9, bVar2, dVar);
                }
                return i13 == 0 ? y1.O(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i13 == 2) {
                    return y1.x(bArr, i9, bVar2, dVar);
                }
                return i13 == 1 ? y1.n(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i13 == 2) {
                    return y1.w(bArr, i9, bVar2, dVar);
                }
                return i13 == 5 ? y1.l(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 25:
            case 42:
                if (i13 == 2) {
                    return y1.u(bArr, i9, bVar2, dVar);
                }
                return i13 == 0 ? y1.f(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 26:
                if (i13 == 2) {
                    return (j2 & 536870912) == 0 ? y1.G(i11, bArr, i9, i10, bVar2, dVar) : y1.H(i11, bArr, i9, i10, bVar2, dVar);
                }
                return i9;
            case 27:
                return i13 == 2 ? y1.t(o(i14), i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 28:
                return i13 == 2 ? y1.h(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 30:
            case 44:
                if (i13 == 2) {
                    iO = y1.B(bArr, i9, bVar2, dVar);
                } else {
                    if (i13 != 0) {
                        return i9;
                    }
                    iO = y1.O(i11, bArr, i9, i10, bVar2, dVar);
                }
                f0 f0Var = (f0) obj;
                o1 o1Var = f0Var.unknownFields;
                if (o1Var == o1.f6852f) {
                    o1Var = null;
                }
                o1 o1Var2 = (o1) m1.z(i12, bVar2, m(i14), o1Var, this.f6903m);
                if (o1Var2 != null) {
                    f0Var.unknownFields = o1Var2;
                }
                return iO;
            case 33:
            case 47:
                if (i13 == 2) {
                    return y1.z(bArr, i9, bVar2, dVar);
                }
                return i13 == 0 ? y1.D(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 34:
            case 48:
                if (i13 == 2) {
                    return y1.A(bArr, i9, bVar2, dVar);
                }
                return i13 == 0 ? y1.E(i11, bArr, i9, i10, bVar2, dVar) : i9;
            case 49:
                return i13 == 3 ? y1.r(o(i14), i11, bArr, i9, i10, bVar2, dVar) : i9;
            default:
                return i9;
        }
    }

    public final void F(Object obj, long j2, h1 h1Var, l1 l1Var, x xVar) {
        h1Var.G(this.f6902l.c(obj, j2), l1Var, xVar);
    }

    public final void G(Object obj, int i9, h1 h1Var, l1 l1Var, x xVar) {
        h1Var.p(this.f6902l.c(obj, i9 & 1048575), l1Var, xVar);
    }

    public final void H(Object obj, int i9, h1 h1Var) {
        if ((536870912 & i9) != 0) {
            x1.u(obj, i9 & 1048575, h1Var.I());
        } else if (this.f6896f) {
            x1.u(obj, i9 & 1048575, h1Var.o());
        } else {
            x1.u(obj, i9 & 1048575, h1Var.x());
        }
    }

    public final void I(Object obj, int i9, h1 h1Var) {
        boolean z10 = (536870912 & i9) != 0;
        q0 q0Var = this.f6902l;
        if (z10) {
            h1Var.w(q0Var.c(obj, i9 & 1048575));
        } else {
            h1Var.t(q0Var.c(obj, i9 & 1048575));
        }
    }

    public final void K(int i9, Object obj) {
        if (this.f6897g) {
            return;
        }
        int i10 = this.f6893a[i9 + 2];
        long j2 = i10 & 1048575;
        x1.s(obj, x1.d.i(obj, j2) | (1 << (i10 >>> 20)), j2);
    }

    public final void L(int i9, int i10, Object obj) {
        x1.s(obj, i9, this.f6893a[i10 + 2] & 1048575);
    }

    public final int M(int i9, int i10) {
        int[] iArr = this.f6893a;
        int length = (iArr.length / 3) - 1;
        while (i10 <= length) {
            int i11 = (length + i10) >>> 1;
            int i12 = i11 * 3;
            int i13 = iArr[i12];
            if (i9 == i13) {
                return i12;
            }
            if (i9 < i13) {
                length = i11 - 1;
            } else {
                i10 = i11 + 1;
            }
        }
        return -1;
    }

    public final int O(int i9) {
        return this.f6893a[i9 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void P(Object obj, u uVar) throws CodedOutputStream$OutOfSpaceException {
        int i9;
        boolean z10;
        int[] iArr = this.f6893a;
        int length = iArr.length;
        Unsafe unsafe = f6892p;
        int i10 = -1;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iO = O(i12);
            int i13 = iArr[i12];
            int iN = N(iO);
            if (this.f6897g || iN > 17) {
                i9 = 0;
            } else {
                int i14 = iArr[i12 + 2];
                int i15 = i14 & 1048575;
                if (i15 != i10) {
                    i11 = unsafe.getInt(obj, i15);
                    i10 = i15;
                }
                i9 = 1 << (i14 >>> 20);
            }
            long j2 = iO & 1048575;
            switch (iN) {
                case 0:
                    if ((i9 & i11) != 0) {
                        uVar.d(i13, x1.d.g(obj, j2));
                    }
                    break;
                case 1:
                    if ((i9 & i11) != 0) {
                        uVar.h(x1.d.h(obj, j2), i13);
                    }
                    break;
                case 2:
                    if ((i9 & i11) != 0) {
                        uVar.k(i13, unsafe.getLong(obj, j2));
                    }
                    break;
                case 3:
                    if ((i9 & i11) != 0) {
                        uVar.r(i13, unsafe.getLong(obj, j2));
                    }
                    break;
                case 4:
                    if ((i9 & i11) != 0) {
                        uVar.j(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 5:
                    if ((i9 & i11) != 0) {
                        uVar.g(i13, unsafe.getLong(obj, j2));
                    }
                    break;
                case 6:
                    if ((i9 & i11) != 0) {
                        uVar.f(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 7:
                    if ((i9 & i11) != 0) {
                        uVar.b(i13, x1.d.d(obj, j2));
                    }
                    break;
                case 8:
                    if ((i9 & i11) != 0) {
                        Q(i13, unsafe.getObject(obj, j2), uVar);
                    }
                    break;
                case 9:
                    if ((i9 & i11) != 0) {
                        uVar.l(i13, unsafe.getObject(obj, j2), o(i12));
                    }
                    break;
                case 10:
                    if ((i9 & i11) != 0) {
                        uVar.c(i13, (ByteString) unsafe.getObject(obj, j2));
                    }
                    break;
                case 11:
                    if ((i9 & i11) != 0) {
                        uVar.q(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 12:
                    if ((i9 & i11) != 0) {
                        uVar.e(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 13:
                    if ((i9 & i11) != 0) {
                        uVar.m(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 14:
                    if ((i9 & i11) != 0) {
                        uVar.n(i13, unsafe.getLong(obj, j2));
                    }
                    break;
                case 15:
                    if ((i9 & i11) != 0) {
                        uVar.o(i13, unsafe.getInt(obj, j2));
                    }
                    break;
                case 16:
                    if ((i9 & i11) != 0) {
                        uVar.p(i13, unsafe.getLong(obj, j2));
                    }
                    break;
                case 17:
                    if ((i9 & i11) != 0) {
                        uVar.i(i13, unsafe.getObject(obj, j2), o(i12));
                    }
                    break;
                case 18:
                    m1.G(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 19:
                    m1.K(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 20:
                    m1.N(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 21:
                    m1.V(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 22:
                    m1.M(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 23:
                    m1.J(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 24:
                    m1.I(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 25:
                    m1.E(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 26:
                    m1.T(iArr[i12], (List) unsafe.getObject(obj, j2), uVar);
                    break;
                case 27:
                    m1.O(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, o(i12));
                    break;
                case 28:
                    m1.F(iArr[i12], (List) unsafe.getObject(obj, j2), uVar);
                    break;
                case 29:
                    z10 = false;
                    m1.U(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 30:
                    z10 = false;
                    m1.H(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 31:
                    z10 = false;
                    m1.P(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 32:
                    z10 = false;
                    m1.Q(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 33:
                    z10 = false;
                    m1.R(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 34:
                    z10 = false;
                    m1.S(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, false);
                    break;
                case 35:
                    m1.G(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 36:
                    m1.K(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 37:
                    m1.N(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 38:
                    m1.V(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 39:
                    m1.M(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 40:
                    m1.J(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 41:
                    m1.I(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 42:
                    m1.E(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 43:
                    m1.U(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 44:
                    m1.H(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 45:
                    m1.P(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 46:
                    m1.Q(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 47:
                    m1.R(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 48:
                    m1.S(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, true);
                    break;
                case 49:
                    m1.L(iArr[i12], (List) unsafe.getObject(obj, j2), uVar, o(i12));
                    break;
                case 50:
                    if (unsafe.getObject(obj, j2) != null) {
                        Object objN = n(i12);
                        this.f6904n.getClass();
                        androidx.view.e.y(objN);
                        throw null;
                    }
                    break;
                case 51:
                    if (r(i13, i12, obj)) {
                        uVar.d(i13, ((Double) x1.d.l(obj, j2)).doubleValue());
                    }
                    break;
                case 52:
                    if (r(i13, i12, obj)) {
                        uVar.h(((Float) x1.d.l(obj, j2)).floatValue(), i13);
                    }
                    break;
                case 53:
                    if (r(i13, i12, obj)) {
                        uVar.k(i13, A(obj, j2));
                    }
                    break;
                case 54:
                    if (r(i13, i12, obj)) {
                        uVar.r(i13, A(obj, j2));
                    }
                    break;
                case 55:
                    if (r(i13, i12, obj)) {
                        uVar.j(i13, z(obj, j2));
                    }
                    break;
                case 56:
                    if (r(i13, i12, obj)) {
                        uVar.g(i13, A(obj, j2));
                    }
                    break;
                case 57:
                    if (r(i13, i12, obj)) {
                        uVar.f(i13, z(obj, j2));
                    }
                    break;
                case 58:
                    if (r(i13, i12, obj)) {
                        uVar.b(i13, ((Boolean) x1.d.l(obj, j2)).booleanValue());
                    }
                    break;
                case 59:
                    if (r(i13, i12, obj)) {
                        Q(i13, unsafe.getObject(obj, j2), uVar);
                    }
                    break;
                case 60:
                    if (r(i13, i12, obj)) {
                        uVar.l(i13, unsafe.getObject(obj, j2), o(i12));
                    }
                    break;
                case 61:
                    if (r(i13, i12, obj)) {
                        uVar.c(i13, (ByteString) unsafe.getObject(obj, j2));
                    }
                    break;
                case 62:
                    if (r(i13, i12, obj)) {
                        uVar.q(i13, z(obj, j2));
                    }
                    break;
                case 63:
                    if (r(i13, i12, obj)) {
                        uVar.e(i13, z(obj, j2));
                    }
                    break;
                case 64:
                    if (r(i13, i12, obj)) {
                        uVar.m(i13, z(obj, j2));
                    }
                    break;
                case 65:
                    if (r(i13, i12, obj)) {
                        uVar.n(i13, A(obj, j2));
                    }
                    break;
                case 66:
                    if (r(i13, i12, obj)) {
                        uVar.o(i13, z(obj, j2));
                    }
                    break;
                case 67:
                    if (r(i13, i12, obj)) {
                        uVar.p(i13, A(obj, j2));
                    }
                    break;
                case 68:
                    if (r(i13, i12, obj)) {
                        uVar.i(i13, unsafe.getObject(obj, j2), o(i12));
                    }
                    break;
                default:
                    break;
            }
        }
        ((p1) this.f6903m).getClass();
        ((f0) obj).unknownFields.d(uVar);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00cd A[LOOP:1: B:50:0x00bc->B:55:0x00cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:72:0x00cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00f2 A[SYNTHETIC] */
    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final boolean a(Object obj) {
        int i9;
        List list;
        l1 l1VarO;
        int i10;
        int i11 = -1;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            boolean zQ = true;
            if (i12 >= this.f6899i) {
                return true;
            }
            int i14 = this.f6898h[i12];
            int[] iArr = this.f6893a;
            int i15 = iArr[i14];
            int iO = O(i14);
            boolean z10 = this.f6897g;
            if (z10) {
                i9 = 0;
            } else {
                int i16 = iArr[i14 + 2];
                int i17 = i16 & 1048575;
                i9 = 1 << (i16 >>> 20);
                if (i17 != i11) {
                    i13 = f6892p.getInt(obj, i17);
                    i11 = i17;
                }
            }
            if ((268435456 & iO) != 0) {
                if (!(z10 ? q(i14, obj) : (i13 & i9) != 0)) {
                    return false;
                }
            }
            int iN = N(iO);
            if (iN == 9 || iN == 17) {
                if (z10) {
                    zQ = q(i14, obj);
                } else if ((i9 & i13) == 0) {
                    zQ = false;
                }
                if (zQ) {
                    if (!o(i14).a(x1.d.l(obj, iO & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iN == 27) {
                list = (List) x1.d.l(obj, iO & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    l1VarO = o(i14);
                    for (i10 = 0; i10 < list.size(); i10++) {
                        if (!l1VarO.a(list.get(i10))) {
                            return false;
                        }
                    }
                }
            } else if (iN == 60 || iN == 68) {
                if (r(i15, i14, obj)) {
                    if (!o(i14).a(x1.d.l(obj, iO & 1048575))) {
                        return false;
                    }
                } else {
                    continue;
                }
            } else if (iN == 49) {
                list = (List) x1.d.l(obj, iO & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    l1VarO = o(i14);
                    while (i10 < list.size()) {
                        if (!l1VarO.a(list.get(i10))) {
                            return false;
                        }
                    }
                }
            } else if (iN != 50) {
                continue;
            } else {
                Object objL = x1.d.l(obj, iO & 1048575);
                this.f6904n.getClass();
                if (!((MapFieldLite) objL).isEmpty()) {
                    androidx.view.e.y(n(i14));
                    throw null;
                }
            }
            i12++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    /* JADX WARN: Failed to find 'out' block for switch in B:26:0x0071. Please report as an issue. */
    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void b(Object obj, byte[] bArr, int i9, int i10, d dVar) throws InvalidProtocolBufferException {
        int i11;
        int iM;
        int iM2;
        int i12;
        int i13;
        int i14;
        int i15;
        Object obj2;
        int i16;
        int i17;
        x0 x0Var = this;
        Object obj3 = obj;
        bArr = bArr;
        i10 = i10;
        dVar = dVar;
        if (!x0Var.f6897g) {
            D(obj, bArr, i9, i10, 0, dVar);
            return;
        }
        Unsafe unsafe = f6892p;
        int i18 = 0;
        int i19 = -1;
        int iJ = i9;
        int i20 = -1;
        int i21 = 0;
        while (iJ < i10) {
            int i22 = iJ + 1;
            byte b4 = bArr[iJ];
            if (b4 < 0) {
                iM = y1.M(b4, bArr, i22, dVar);
                i11 = dVar.f6814a;
            } else {
                i11 = b4;
                iM = i22;
            }
            i20 = i11 >>> 3;
            int i23 = i11 & 7;
            int i24 = x0Var.d;
            int i25 = x0Var.c;
            if (i20 > i20) {
                int i26 = i21 / 3;
                if (i20 < i25 || i20 > i24) {
                    iM2 = i19;
                } else {
                    iM2 = x0Var.M(i20, i26);
                }
            } else if (i20 < i25 || i20 > i24) {
                iM2 = i19;
            } else {
                iM2 = x0Var.M(i20, i18);
            }
            int i27 = iM2;
            if (i27 == i19) {
                i20 = i20;
                i12 = iM;
                i13 = i19;
                unsafe = unsafe;
                i14 = i18;
                i15 = i14;
                obj2 = obj3;
            } else {
                int i28 = x0Var.f6893a[i27 + 1];
                int iN = N(i28);
                long j2 = 1048575 & i28;
                if (iN <= 17) {
                    switch (iN) {
                        case 0:
                            i16 = i27;
                            if (i23 != 1) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                x1.q(obj3, j2, y1.i(iM, bArr));
                                iJ = iM + 8;
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 1:
                            i16 = i27;
                            if (i23 != 5) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                x1.r(obj3, j2, y1.o(iM, bArr));
                                iJ = iM + 4;
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 2:
                        case 3:
                            i16 = i27;
                            if (i23 != 0) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                int iP = y1.P(bArr, iM, dVar);
                                unsafe.putLong(obj, j2, dVar.f6815b);
                                iJ = iP;
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 4:
                        case 11:
                            i16 = i27;
                            if (i23 != 0) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.N(bArr, iM, dVar);
                                unsafe.putInt(obj3, j2, dVar.f6814a);
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 5:
                        case 14:
                            i16 = i27;
                            if (i23 != 1) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                unsafe.putLong(obj, j2, y1.m(iM, bArr));
                                iJ = iM + 8;
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 6:
                        case 13:
                            i16 = i27;
                            if (i23 != 5) {
                                i20 = i20;
                                iM = iM;
                                i14 = i16;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                unsafe.putInt(obj3, j2, y1.k(iM, bArr));
                                iJ = iM + 4;
                                i21 = i16;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 7:
                            i17 = i27;
                            if (i23 != 0) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.P(bArr, iM, dVar);
                                x1.m(obj3, j2, dVar.f6815b != 0);
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 8:
                            i17 = i27;
                            if (i23 != 2) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = (536870912 & i28) == 0 ? y1.F(bArr, iM, dVar) : y1.I(bArr, iM, dVar);
                                unsafe.putObject(obj3, j2, dVar.c);
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 9:
                            i17 = i27;
                            if (i23 != 2) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.s(x0Var.o(i17), bArr, iM, i10, dVar);
                                Object object = unsafe.getObject(obj3, j2);
                                if (object == null) {
                                    unsafe.putObject(obj3, j2, dVar.c);
                                } else {
                                    unsafe.putObject(obj3, j2, l0.c(object, dVar.c));
                                }
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 10:
                            i17 = i27;
                            if (i23 != 2) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.g(bArr, iM, dVar);
                                unsafe.putObject(obj3, j2, dVar.c);
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 12:
                            i17 = i27;
                            if (i23 != 0) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.N(bArr, iM, dVar);
                                unsafe.putInt(obj3, j2, dVar.f6814a);
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 15:
                            i17 = i27;
                            if (i23 != 0) {
                                i14 = i17;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                iJ = y1.N(bArr, iM, dVar);
                                unsafe.putInt(obj3, j2, r.b(dVar.f6814a));
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        case 16:
                            if (i23 != 0) {
                                i14 = i27;
                                i13 = -1;
                                i15 = 0;
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                int iP2 = y1.P(bArr, iM, dVar);
                                i17 = i27;
                                unsafe.putLong(obj, j2, r.c(dVar.f6815b));
                                iJ = iP2;
                                i21 = i17;
                                i19 = -1;
                                i18 = 0;
                            }
                            break;
                        default:
                            i14 = i27;
                            i13 = -1;
                            i15 = 0;
                            i12 = iM;
                            obj2 = obj;
                            break;
                    }
                } else {
                    i17 = i27;
                    if (iN != 27) {
                        i20 = i20;
                        if (iN <= 49) {
                            int i29 = iM;
                            i14 = i17;
                            i13 = -1;
                            unsafe = unsafe;
                            i15 = 0;
                            iJ = E(obj, bArr, iM, i10, i11, i20, i23, i17, i28, iN, j2, dVar);
                            if (iJ != i29) {
                                x0Var = this;
                                obj3 = obj;
                                bArr = bArr;
                                i10 = i10;
                                dVar = dVar;
                                i19 = -1;
                                unsafe = unsafe;
                                i20 = i20;
                                i21 = i14;
                                i18 = 0;
                            } else {
                                obj2 = obj;
                                i12 = iJ;
                            }
                        } else {
                            iM = iM;
                            i14 = i17;
                            unsafe = unsafe;
                            i13 = -1;
                            i15 = 0;
                            if (iN == 50) {
                                if (i23 == 2) {
                                    B(obj, i14, j2);
                                    throw null;
                                }
                                i12 = iM;
                                obj2 = obj;
                            } else {
                                obj2 = obj;
                                iJ = C(obj, bArr, iM, i10, i11, i20, i23, i28, iN, j2, i14, dVar);
                                if (iJ != iM) {
                                    obj3 = obj2;
                                    i19 = -1;
                                    unsafe = unsafe;
                                    i20 = i20;
                                    i21 = i14;
                                } else {
                                    i12 = iJ;
                                    i14 = i14;
                                }
                            }
                            i18 = i15;
                            x0Var = this;
                        }
                    } else if (i23 == 2) {
                        b bVar = (b) ((k0) unsafe.getObject(obj3, j2));
                        boolean zB = bVar.b();
                        b bVar2 = bVar;
                        if (!zB) {
                            int size = bVar.size();
                            k0 k0VarC = bVar.c(size == 0 ? 10 : size * 2);
                            unsafe.putObject(obj3, j2, k0VarC);
                            bVar2 = k0VarC;
                        }
                        iJ = y1.t(x0Var.o(i17), i11, bArr, iM, i10, bVar2, dVar);
                        i21 = i17;
                        i20 = i20;
                        i19 = -1;
                        i18 = 0;
                    } else {
                        i14 = i17;
                        i13 = -1;
                        i15 = 0;
                        i12 = iM;
                        obj2 = obj;
                    }
                }
            }
            iJ = y1.J(i11, bArr, i12, i10, p(obj), dVar);
            obj3 = obj2;
            i19 = i13;
            unsafe = unsafe;
            i20 = i20;
            i21 = i14;
            i18 = i15;
            x0Var = this;
        }
        if (iJ != i10) {
            throw InvalidProtocolBufferException.parseFailure();
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void c(Object obj, h1 h1Var, x xVar) {
        xVar.getClass();
        t(this.f6903m, obj, h1Var, xVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void d(Object obj) {
        int[] iArr;
        int i9;
        int i10 = this.f6899i;
        while (true) {
            iArr = this.f6898h;
            i9 = this.f6900j;
            if (i10 >= i9) {
                break;
            }
            long jO = O(iArr[i10]) & 1048575;
            Object objL = x1.d.l(obj, jO);
            if (objL != null) {
                this.f6904n.getClass();
                ((MapFieldLite) objL).makeImmutable();
                x1.u(obj, jO, objL);
            }
            i10++;
        }
        int length = iArr.length;
        while (i9 < length) {
            this.f6902l.a(obj, iArr[i9]);
            i9++;
        }
        ((p1) this.f6903m).getClass();
        ((f0) obj).unknownFields.f6855e = false;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final int e(a aVar) {
        n1 n1Var;
        t0 t0Var;
        int i9;
        int iD;
        int iB;
        int iD2;
        int[] iArr = this.f6893a;
        boolean z10 = this.f6897g;
        n1 n1Var2 = this.f6903m;
        t0 t0Var2 = this.f6904n;
        if (z10) {
            Unsafe unsafe = f6892p;
            int iC = 0;
            for (int i10 = 0; i10 < iArr.length; i10 += 3) {
                int iO = O(i10);
                int iN = N(iO);
                int i11 = iArr[i10];
                long j2 = iO & 1048575;
                if (iN >= FieldType.DOUBLE_LIST_PACKED.id() && iN <= FieldType.SINT64_LIST_PACKED.id()) {
                    int i12 = iArr[i10 + 2];
                }
                switch (iN) {
                    case 0:
                        if (q(i10, aVar)) {
                            iD2 = t.d(i11);
                            break;
                        }
                        break;
                    case 1:
                        if (q(i10, aVar)) {
                            iD2 = t.h(i11);
                            break;
                        }
                        break;
                    case 2:
                        if (q(i10, aVar)) {
                            iD2 = t.l(i11, x1.j(aVar, j2));
                            break;
                        }
                        break;
                    case 3:
                        if (q(i10, aVar)) {
                            iD2 = t.v(i11, x1.j(aVar, j2));
                            break;
                        }
                        break;
                    case 4:
                        if (q(i10, aVar)) {
                            iD2 = t.j(i11, x1.i(aVar, j2));
                            break;
                        }
                        break;
                    case 5:
                        if (q(i10, aVar)) {
                            iD2 = t.g(i11);
                            break;
                        }
                        break;
                    case 6:
                        if (q(i10, aVar)) {
                            iD2 = t.f(i11);
                            break;
                        }
                        break;
                    case 7:
                        if (q(i10, aVar)) {
                            iD2 = t.a(i11);
                            break;
                        }
                        break;
                    case 8:
                        if (q(i10, aVar)) {
                            Object objK = x1.k(aVar, j2);
                            iD2 = objK instanceof ByteString ? t.b(i11, (ByteString) objK) : t.q(i11, (String) objK);
                            break;
                        }
                        break;
                    case 9:
                        if (q(i10, aVar)) {
                            iD2 = m1.o(i11, x1.k(aVar, j2), o(i10));
                            break;
                        }
                        break;
                    case 10:
                        if (q(i10, aVar)) {
                            iD2 = t.b(i11, (ByteString) x1.k(aVar, j2));
                            break;
                        }
                        break;
                    case 11:
                        if (q(i10, aVar)) {
                            iD2 = t.t(i11, x1.i(aVar, j2));
                            break;
                        }
                        break;
                    case 12:
                        if (q(i10, aVar)) {
                            iD2 = t.e(i11, x1.i(aVar, j2));
                            break;
                        }
                        break;
                    case 13:
                        if (q(i10, aVar)) {
                            iD2 = t.m(i11);
                            break;
                        }
                        break;
                    case 14:
                        if (q(i10, aVar)) {
                            iD2 = t.n(i11);
                            break;
                        }
                        break;
                    case 15:
                        if (q(i10, aVar)) {
                            iD2 = t.o(i11, x1.i(aVar, j2));
                            break;
                        }
                        break;
                    case 16:
                        if (q(i10, aVar)) {
                            iD2 = t.p(i11, x1.j(aVar, j2));
                            break;
                        }
                        break;
                    case 17:
                        if (q(i10, aVar)) {
                            iD2 = t.i(i11, (w0) x1.k(aVar, j2), o(i10));
                            break;
                        }
                        break;
                    case 18:
                        iD2 = m1.h(i11, s(aVar, j2));
                        break;
                    case 19:
                        iD2 = m1.f(i11, s(aVar, j2));
                        break;
                    case 20:
                        iD2 = m1.m(i11, s(aVar, j2));
                        break;
                    case 21:
                        iD2 = m1.x(i11, s(aVar, j2));
                        break;
                    case 22:
                        iD2 = m1.k(i11, s(aVar, j2));
                        break;
                    case 23:
                        iD2 = m1.h(i11, s(aVar, j2));
                        break;
                    case 24:
                        iD2 = m1.f(i11, s(aVar, j2));
                        break;
                    case 25:
                        iD2 = m1.a(i11, s(aVar, j2));
                        break;
                    case 26:
                        iD2 = m1.u(i11, s(aVar, j2));
                        break;
                    case 27:
                        iD2 = m1.p(i11, s(aVar, j2), o(i10));
                        break;
                    case 28:
                        iD2 = m1.c(i11, s(aVar, j2));
                        break;
                    case 29:
                        iD2 = m1.v(i11, s(aVar, j2));
                        break;
                    case 30:
                        iD2 = m1.d(i11, s(aVar, j2));
                        break;
                    case 31:
                        iD2 = m1.f(i11, s(aVar, j2));
                        break;
                    case 32:
                        iD2 = m1.h(i11, s(aVar, j2));
                        break;
                    case 33:
                        iD2 = m1.q(i11, s(aVar, j2));
                        break;
                    case 34:
                        iD2 = m1.s(i11, s(aVar, j2));
                        break;
                    case 35:
                        int i13 = m1.i((List) unsafe.getObject(aVar, j2));
                        if (i13 > 0) {
                            iC = androidx.view.e.C(i13, t.s(i11), i13, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 36:
                        int iG = m1.g((List) unsafe.getObject(aVar, j2));
                        if (iG > 0) {
                            iC = androidx.view.e.C(iG, t.s(i11), iG, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 37:
                        int iN2 = m1.n((List) unsafe.getObject(aVar, j2));
                        if (iN2 > 0) {
                            iC = androidx.view.e.C(iN2, t.s(i11), iN2, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 38:
                        int iY = m1.y((List) unsafe.getObject(aVar, j2));
                        if (iY > 0) {
                            iC = androidx.view.e.C(iY, t.s(i11), iY, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 39:
                        int iL = m1.l((List) unsafe.getObject(aVar, j2));
                        if (iL > 0) {
                            iC = androidx.view.e.C(iL, t.s(i11), iL, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 40:
                        int i14 = m1.i((List) unsafe.getObject(aVar, j2));
                        if (i14 > 0) {
                            iC = androidx.view.e.C(i14, t.s(i11), i14, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 41:
                        int iG2 = m1.g((List) unsafe.getObject(aVar, j2));
                        if (iG2 > 0) {
                            iC = androidx.view.e.C(iG2, t.s(i11), iG2, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 42:
                        int iB2 = m1.b((List) unsafe.getObject(aVar, j2));
                        if (iB2 > 0) {
                            iC = androidx.view.e.C(iB2, t.s(i11), iB2, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 43:
                        int iW = m1.w((List) unsafe.getObject(aVar, j2));
                        if (iW > 0) {
                            iC = androidx.view.e.C(iW, t.s(i11), iW, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 44:
                        int iE = m1.e((List) unsafe.getObject(aVar, j2));
                        if (iE > 0) {
                            iC = androidx.view.e.C(iE, t.s(i11), iE, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 45:
                        int iG3 = m1.g((List) unsafe.getObject(aVar, j2));
                        if (iG3 > 0) {
                            iC = androidx.view.e.C(iG3, t.s(i11), iG3, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 46:
                        int i15 = m1.i((List) unsafe.getObject(aVar, j2));
                        if (i15 > 0) {
                            iC = androidx.view.e.C(i15, t.s(i11), i15, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 47:
                        int iR = m1.r((List) unsafe.getObject(aVar, j2));
                        if (iR > 0) {
                            iC = androidx.view.e.C(iR, t.s(i11), iR, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 48:
                        int iT = m1.t((List) unsafe.getObject(aVar, j2));
                        if (iT > 0) {
                            iC = androidx.view.e.C(iT, t.s(i11), iT, iC);
                        } else {
                            continue;
                        }
                        break;
                    case 49:
                        iD2 = m1.j(i11, s(aVar, j2), o(i10));
                        break;
                    case 50:
                        Object objK2 = x1.k(aVar, j2);
                        Object objN = n(i10);
                        t0Var2.getClass();
                        t0.b(objK2, objN);
                        continue;
                        break;
                    case 51:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.d(i11);
                            break;
                        }
                        break;
                    case 52:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.h(i11);
                            break;
                        }
                        break;
                    case 53:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.l(i11, A(aVar, j2));
                            break;
                        }
                        break;
                    case 54:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.v(i11, A(aVar, j2));
                            break;
                        }
                        break;
                    case 55:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.j(i11, z(aVar, j2));
                            break;
                        }
                        break;
                    case 56:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.g(i11);
                            break;
                        }
                        break;
                    case 57:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.f(i11);
                            break;
                        }
                        break;
                    case 58:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.a(i11);
                            break;
                        }
                        break;
                    case 59:
                        if (r(i11, i10, aVar)) {
                            Object objK3 = x1.k(aVar, j2);
                            iD2 = objK3 instanceof ByteString ? t.b(i11, (ByteString) objK3) : t.q(i11, (String) objK3);
                            break;
                        }
                        break;
                    case 60:
                        if (r(i11, i10, aVar)) {
                            iD2 = m1.o(i11, x1.k(aVar, j2), o(i10));
                            break;
                        }
                        break;
                    case 61:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.b(i11, (ByteString) x1.k(aVar, j2));
                            break;
                        }
                        break;
                    case 62:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.t(i11, z(aVar, j2));
                            break;
                        }
                        break;
                    case 63:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.e(i11, z(aVar, j2));
                            break;
                        }
                        break;
                    case 64:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.m(i11);
                            break;
                        }
                        break;
                    case 65:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.n(i11);
                            break;
                        }
                        break;
                    case 66:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.o(i11, z(aVar, j2));
                            break;
                        }
                        break;
                    case 67:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.p(i11, A(aVar, j2));
                            break;
                        }
                        break;
                    case 68:
                        if (r(i11, i10, aVar)) {
                            iD2 = t.i(i11, (w0) x1.k(aVar, j2), o(i10));
                            break;
                        }
                        break;
                    default:
                        continue;
                        break;
                }
                iC = iD2 + iC;
            }
            ((p1) n1Var2).getClass();
            return ((f0) aVar).unknownFields.a() + iC;
        }
        Unsafe unsafe2 = f6892p;
        int i16 = -1;
        int i17 = 0;
        int iC2 = 0;
        int i18 = 0;
        while (i17 < iArr.length) {
            int iO2 = O(i17);
            int i19 = iArr[i17];
            int iN3 = N(iO2);
            if (iN3 <= 17) {
                int i20 = iArr[i17 + 2];
                int i21 = i20 & 1048575;
                i9 = 1 << (i20 >>> 20);
                n1Var = n1Var2;
                t0Var = t0Var2;
                if (i21 != i16) {
                    i18 = unsafe2.getInt(aVar, i21);
                    i16 = i21;
                }
            } else {
                n1Var = n1Var2;
                t0Var = t0Var2;
                i9 = 0;
            }
            long j3 = iO2 & 1048575;
            switch (iN3) {
                case 0:
                    if ((i18 & i9) != 0) {
                        iD = t.d(i19);
                        iC2 += iD;
                    }
                    break;
                case 1:
                    if ((i18 & i9) != 0) {
                        iD = t.h(i19);
                        iC2 += iD;
                    }
                    break;
                case 2:
                    if ((i18 & i9) != 0) {
                        iD = t.l(i19, unsafe2.getLong(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 3:
                    if ((i18 & i9) != 0) {
                        iD = t.v(i19, unsafe2.getLong(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 4:
                    if ((i18 & i9) != 0) {
                        iD = t.j(i19, unsafe2.getInt(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 5:
                    if ((i18 & i9) != 0) {
                        iD = t.g(i19);
                        iC2 += iD;
                    }
                    break;
                case 6:
                    if ((i18 & i9) != 0) {
                        iD = t.f(i19);
                        iC2 += iD;
                    }
                    break;
                case 7:
                    if ((i18 & i9) != 0) {
                        iD = t.a(i19);
                        iC2 += iD;
                    }
                    break;
                case 8:
                    if ((i18 & i9) != 0) {
                        Object object = unsafe2.getObject(aVar, j3);
                        iB = object instanceof ByteString ? t.b(i19, (ByteString) object) : t.q(i19, (String) object);
                        iC2 = iB + iC2;
                    }
                    break;
                case 9:
                    if ((i18 & i9) != 0) {
                        iD = m1.o(i19, unsafe2.getObject(aVar, j3), o(i17));
                        iC2 += iD;
                    }
                    break;
                case 10:
                    if ((i18 & i9) != 0) {
                        iD = t.b(i19, (ByteString) unsafe2.getObject(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 11:
                    if ((i18 & i9) != 0) {
                        iD = t.t(i19, unsafe2.getInt(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 12:
                    if ((i18 & i9) != 0) {
                        iD = t.e(i19, unsafe2.getInt(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 13:
                    if ((i18 & i9) != 0) {
                        iD = t.m(i19);
                        iC2 += iD;
                    }
                    break;
                case 14:
                    if ((i18 & i9) != 0) {
                        iD = t.n(i19);
                        iC2 += iD;
                    }
                    break;
                case 15:
                    if ((i18 & i9) != 0) {
                        iD = t.o(i19, unsafe2.getInt(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 16:
                    if ((i18 & i9) != 0) {
                        iD = t.p(i19, unsafe2.getLong(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 17:
                    if ((i18 & i9) != 0) {
                        iD = t.i(i19, (w0) unsafe2.getObject(aVar, j3), o(i17));
                        iC2 += iD;
                    }
                    break;
                case 18:
                    iD = m1.h(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 19:
                    iD = m1.f(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 20:
                    iD = m1.m(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 21:
                    iD = m1.x(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 22:
                    iD = m1.k(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 23:
                    iD = m1.h(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 24:
                    iD = m1.f(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 25:
                    iD = m1.a(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 26:
                    iD = m1.u(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 27:
                    iD = m1.p(i19, (List) unsafe2.getObject(aVar, j3), o(i17));
                    iC2 += iD;
                    break;
                case 28:
                    iD = m1.c(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 29:
                    iD = m1.v(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 30:
                    iD = m1.d(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 31:
                    iD = m1.f(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 32:
                    iD = m1.h(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 33:
                    iD = m1.q(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 34:
                    iD = m1.s(i19, (List) unsafe2.getObject(aVar, j3));
                    iC2 += iD;
                    break;
                case 35:
                    int i22 = m1.i((List) unsafe2.getObject(aVar, j3));
                    if (i22 > 0) {
                        iC2 = androidx.view.e.C(i22, t.s(i19), i22, iC2);
                    }
                    break;
                case 36:
                    int iG4 = m1.g((List) unsafe2.getObject(aVar, j3));
                    if (iG4 > 0) {
                        iC2 = androidx.view.e.C(iG4, t.s(i19), iG4, iC2);
                    }
                    break;
                case 37:
                    int iN4 = m1.n((List) unsafe2.getObject(aVar, j3));
                    if (iN4 > 0) {
                        iC2 = androidx.view.e.C(iN4, t.s(i19), iN4, iC2);
                    }
                    break;
                case 38:
                    int iY2 = m1.y((List) unsafe2.getObject(aVar, j3));
                    if (iY2 > 0) {
                        iC2 = androidx.view.e.C(iY2, t.s(i19), iY2, iC2);
                    }
                    break;
                case 39:
                    int iL2 = m1.l((List) unsafe2.getObject(aVar, j3));
                    if (iL2 > 0) {
                        iC2 = androidx.view.e.C(iL2, t.s(i19), iL2, iC2);
                    }
                    break;
                case 40:
                    int i23 = m1.i((List) unsafe2.getObject(aVar, j3));
                    if (i23 > 0) {
                        iC2 = androidx.view.e.C(i23, t.s(i19), i23, iC2);
                    }
                    break;
                case 41:
                    int iG5 = m1.g((List) unsafe2.getObject(aVar, j3));
                    if (iG5 > 0) {
                        iC2 = androidx.view.e.C(iG5, t.s(i19), iG5, iC2);
                    }
                    break;
                case 42:
                    int iB3 = m1.b((List) unsafe2.getObject(aVar, j3));
                    if (iB3 > 0) {
                        iC2 = androidx.view.e.C(iB3, t.s(i19), iB3, iC2);
                    }
                    break;
                case 43:
                    int iW2 = m1.w((List) unsafe2.getObject(aVar, j3));
                    if (iW2 > 0) {
                        iC2 = androidx.view.e.C(iW2, t.s(i19), iW2, iC2);
                    }
                    break;
                case 44:
                    int iE2 = m1.e((List) unsafe2.getObject(aVar, j3));
                    if (iE2 > 0) {
                        iC2 = androidx.view.e.C(iE2, t.s(i19), iE2, iC2);
                    }
                    break;
                case 45:
                    int iG6 = m1.g((List) unsafe2.getObject(aVar, j3));
                    if (iG6 > 0) {
                        iC2 = androidx.view.e.C(iG6, t.s(i19), iG6, iC2);
                    }
                    break;
                case 46:
                    int i24 = m1.i((List) unsafe2.getObject(aVar, j3));
                    if (i24 > 0) {
                        iC2 = androidx.view.e.C(i24, t.s(i19), i24, iC2);
                    }
                    break;
                case 47:
                    int iR2 = m1.r((List) unsafe2.getObject(aVar, j3));
                    if (iR2 > 0) {
                        iC2 = androidx.view.e.C(iR2, t.s(i19), iR2, iC2);
                    }
                    break;
                case 48:
                    int iT2 = m1.t((List) unsafe2.getObject(aVar, j3));
                    if (iT2 > 0) {
                        iC2 = androidx.view.e.C(iT2, t.s(i19), iT2, iC2);
                    }
                    break;
                case 49:
                    iD = m1.j(i19, (List) unsafe2.getObject(aVar, j3), o(i17));
                    iC2 += iD;
                    break;
                case 50:
                    Object object2 = unsafe2.getObject(aVar, j3);
                    Object objN2 = n(i17);
                    t0Var.getClass();
                    t0.b(object2, objN2);
                    break;
                case 51:
                    if (r(i19, i17, aVar)) {
                        iD = t.d(i19);
                        iC2 += iD;
                    }
                    break;
                case 52:
                    if (r(i19, i17, aVar)) {
                        iD = t.h(i19);
                        iC2 += iD;
                    }
                    break;
                case 53:
                    if (r(i19, i17, aVar)) {
                        iD = t.l(i19, A(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 54:
                    if (r(i19, i17, aVar)) {
                        iD = t.v(i19, A(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 55:
                    if (r(i19, i17, aVar)) {
                        iD = t.j(i19, z(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 56:
                    if (r(i19, i17, aVar)) {
                        iD = t.g(i19);
                        iC2 += iD;
                    }
                    break;
                case 57:
                    if (r(i19, i17, aVar)) {
                        iD = t.f(i19);
                        iC2 += iD;
                    }
                    break;
                case 58:
                    if (r(i19, i17, aVar)) {
                        iD = t.a(i19);
                        iC2 += iD;
                    }
                    break;
                case 59:
                    if (r(i19, i17, aVar)) {
                        Object object3 = unsafe2.getObject(aVar, j3);
                        iB = object3 instanceof ByteString ? t.b(i19, (ByteString) object3) : t.q(i19, (String) object3);
                        iC2 = iB + iC2;
                    }
                    break;
                case 60:
                    if (r(i19, i17, aVar)) {
                        iD = m1.o(i19, unsafe2.getObject(aVar, j3), o(i17));
                        iC2 += iD;
                    }
                    break;
                case 61:
                    if (r(i19, i17, aVar)) {
                        iD = t.b(i19, (ByteString) unsafe2.getObject(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 62:
                    if (r(i19, i17, aVar)) {
                        iD = t.t(i19, z(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 63:
                    if (r(i19, i17, aVar)) {
                        iD = t.e(i19, z(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 64:
                    if (r(i19, i17, aVar)) {
                        iD = t.m(i19);
                        iC2 += iD;
                    }
                    break;
                case 65:
                    if (r(i19, i17, aVar)) {
                        iD = t.n(i19);
                        iC2 += iD;
                    }
                    break;
                case 66:
                    if (r(i19, i17, aVar)) {
                        iD = t.o(i19, z(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 67:
                    if (r(i19, i17, aVar)) {
                        iD = t.p(i19, A(aVar, j3));
                        iC2 += iD;
                    }
                    break;
                case 68:
                    if (r(i19, i17, aVar)) {
                        iD = t.i(i19, (w0) unsafe2.getObject(aVar, j3), o(i17));
                        iC2 += iD;
                    }
                    break;
            }
            i17 += 3;
            n1Var2 = n1Var;
            t0Var2 = t0Var;
        }
        ((p1) n1Var2).getClass();
        return ((f0) aVar).unknownFields.a() + iC2;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void f(f0 f0Var, f0 f0Var2) {
        f0Var2.getClass();
        int i9 = 0;
        while (true) {
            int[] iArr = this.f6893a;
            if (i9 >= iArr.length) {
                m1.B(this.f6903m, f0Var, f0Var2);
                return;
            }
            int iO = O(i9);
            long j2 = 1048575 & iO;
            int i10 = iArr[i9];
            switch (N(iO)) {
                case 0:
                    if (q(i9, f0Var2)) {
                        x1.q(f0Var, j2, x1.d.g(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 1:
                    if (q(i9, f0Var2)) {
                        x1.r(f0Var, j2, x1.d.h(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 2:
                    if (q(i9, f0Var2)) {
                        x1.t(f0Var, j2, x1.d.k(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 3:
                    if (q(i9, f0Var2)) {
                        x1.t(f0Var, j2, x1.d.k(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 4:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 5:
                    if (q(i9, f0Var2)) {
                        x1.t(f0Var, j2, x1.d.k(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 6:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 7:
                    if (q(i9, f0Var2)) {
                        x1.m(f0Var, j2, x1.d.d(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 8:
                    if (q(i9, f0Var2)) {
                        x1.u(f0Var, j2, x1.d.l(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 9:
                    v(f0Var, f0Var2, i9);
                    break;
                case 10:
                    if (q(i9, f0Var2)) {
                        x1.u(f0Var, j2, x1.d.l(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 11:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 12:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 13:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 14:
                    if (q(i9, f0Var2)) {
                        x1.t(f0Var, j2, x1.d.k(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 15:
                    if (q(i9, f0Var2)) {
                        x1.s(f0Var, x1.d.i(f0Var2, j2), j2);
                        K(i9, f0Var);
                    }
                    break;
                case 16:
                    if (q(i9, f0Var2)) {
                        x1.t(f0Var, j2, x1.d.k(f0Var2, j2));
                        K(i9, f0Var);
                    }
                    break;
                case 17:
                    v(f0Var, f0Var2, i9);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f6902l.b(f0Var, f0Var2, j2);
                    break;
                case 50:
                    Class cls = m1.f6842a;
                    w1 w1Var = x1.d;
                    Object objL = w1Var.l(f0Var, j2);
                    Object objL2 = w1Var.l(f0Var2, j2);
                    this.f6904n.getClass();
                    x1.u(f0Var, j2, t0.d(objL, objL2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (r(i10, i9, f0Var2)) {
                        x1.u(f0Var, j2, x1.d.l(f0Var2, j2));
                        L(i10, i9, f0Var);
                    }
                    break;
                case 60:
                    w(f0Var, f0Var2, i9);
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (r(i10, i9, f0Var2)) {
                        x1.u(f0Var, j2, x1.d.l(f0Var2, j2));
                        L(i10, i9, f0Var);
                    }
                    break;
                case 68:
                    w(f0Var, f0Var2, i9);
                    break;
            }
            i9 += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003d  */
    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final boolean g(f0 f0Var, Object obj) {
        int[] iArr = this.f6893a;
        int length = iArr.length;
        int i9 = 0;
        while (true) {
            boolean zC = true;
            if (i9 >= length) {
                p1 p1Var = (p1) this.f6903m;
                p1Var.getClass();
                o1 o1Var = f0Var.unknownFields;
                p1Var.getClass();
                return o1Var.equals(((f0) obj).unknownFields);
            }
            int iO = O(i9);
            long j2 = iO & 1048575;
            switch (N(iO)) {
                case 0:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var = x1.d;
                        if (Double.doubleToLongBits(w1Var.g(f0Var, j2)) != Double.doubleToLongBits(w1Var.g(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 1:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var2 = x1.d;
                        if (Float.floatToIntBits(w1Var2.h(f0Var, j2)) != Float.floatToIntBits(w1Var2.h(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 2:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var3 = x1.d;
                        if (w1Var3.k(f0Var, j2) != w1Var3.k(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 3:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var4 = x1.d;
                        if (w1Var4.k(f0Var, j2) != w1Var4.k(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 4:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var5 = x1.d;
                        if (w1Var5.i(f0Var, j2) != w1Var5.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 5:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var6 = x1.d;
                        if (w1Var6.k(f0Var, j2) != w1Var6.k(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 6:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var7 = x1.d;
                        if (w1Var7.i(f0Var, j2) != w1Var7.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 7:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var8 = x1.d;
                        if (w1Var8.d(f0Var, j2) != w1Var8.d(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 8:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var9 = x1.d;
                        if (!m1.C(w1Var9.l(f0Var, j2), w1Var9.l(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 9:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var10 = x1.d;
                        if (!m1.C(w1Var10.l(f0Var, j2), w1Var10.l(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 10:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var11 = x1.d;
                        if (!m1.C(w1Var11.l(f0Var, j2), w1Var11.l(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 11:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var12 = x1.d;
                        if (w1Var12.i(f0Var, j2) != w1Var12.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 12:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var13 = x1.d;
                        if (w1Var13.i(f0Var, j2) != w1Var13.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 13:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var14 = x1.d;
                        if (w1Var14.i(f0Var, j2) != w1Var14.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 14:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var15 = x1.d;
                        if (w1Var15.k(f0Var, j2) != w1Var15.k(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 15:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var16 = x1.d;
                        if (w1Var16.i(f0Var, j2) != w1Var16.i(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 16:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var17 = x1.d;
                        if (w1Var17.k(f0Var, j2) != w1Var17.k(obj, j2)) {
                            zC = false;
                        }
                    }
                    break;
                case 17:
                    if (!k(f0Var, obj, i9)) {
                        zC = false;
                    } else {
                        w1 w1Var18 = x1.d;
                        if (!m1.C(w1Var18.l(f0Var, j2), w1Var18.l(obj, j2))) {
                            zC = false;
                        }
                    }
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    w1 w1Var19 = x1.d;
                    zC = m1.C(w1Var19.l(f0Var, j2), w1Var19.l(obj, j2));
                    break;
                case 50:
                    w1 w1Var20 = x1.d;
                    zC = m1.C(w1Var20.l(f0Var, j2), w1Var20.l(obj, j2));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                case 60:
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                case 68:
                    long j3 = iArr[i9 + 2] & 1048575;
                    w1 w1Var21 = x1.d;
                    if (w1Var21.i(f0Var, j3) != w1Var21.i(obj, j3) || !m1.C(w1Var21.l(f0Var, j2), w1Var21.l(obj, j2))) {
                        zC = false;
                    }
                    break;
            }
            if (!zC) {
                return false;
            }
            i9 += 3;
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final void h(Object obj, u uVar) throws CodedOutputStream$OutOfSpaceException {
        uVar.getClass();
        Writer$FieldOrder writer$FieldOrder = Writer$FieldOrder.ASCENDING;
        Writer$FieldOrder writer$FieldOrder2 = Writer$FieldOrder.DESCENDING;
        int[] iArr = this.f6893a;
        t0 t0Var = this.f6904n;
        n1 n1Var = this.f6903m;
        if (writer$FieldOrder == writer$FieldOrder2) {
            ((p1) n1Var).getClass();
            ((f0) obj).unknownFields.d(uVar);
            for (int length = iArr.length - 3; length >= 0; length -= 3) {
                int iO = O(length);
                int i9 = iArr[length];
                switch (N(iO)) {
                    case 0:
                        if (q(length, obj)) {
                            uVar.d(i9, x1.d.g(obj, iO & 1048575));
                        }
                        break;
                    case 1:
                        if (q(length, obj)) {
                            uVar.h(x1.d.h(obj, iO & 1048575), i9);
                        }
                        break;
                    case 2:
                        if (q(length, obj)) {
                            uVar.k(i9, x1.d.k(obj, iO & 1048575));
                        }
                        break;
                    case 3:
                        if (q(length, obj)) {
                            uVar.r(i9, x1.d.k(obj, iO & 1048575));
                        }
                        break;
                    case 4:
                        if (q(length, obj)) {
                            uVar.j(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 5:
                        if (q(length, obj)) {
                            uVar.g(i9, x1.d.k(obj, iO & 1048575));
                        }
                        break;
                    case 6:
                        if (q(length, obj)) {
                            uVar.f(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 7:
                        if (q(length, obj)) {
                            uVar.b(i9, x1.d.d(obj, iO & 1048575));
                        }
                        break;
                    case 8:
                        if (q(length, obj)) {
                            Q(i9, x1.d.l(obj, iO & 1048575), uVar);
                        }
                        break;
                    case 9:
                        if (q(length, obj)) {
                            uVar.l(i9, x1.d.l(obj, iO & 1048575), o(length));
                        }
                        break;
                    case 10:
                        if (q(length, obj)) {
                            uVar.c(i9, (ByteString) x1.d.l(obj, iO & 1048575));
                        }
                        break;
                    case 11:
                        if (q(length, obj)) {
                            uVar.q(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 12:
                        if (q(length, obj)) {
                            uVar.e(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 13:
                        if (q(length, obj)) {
                            uVar.m(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 14:
                        if (q(length, obj)) {
                            uVar.n(i9, x1.d.k(obj, iO & 1048575));
                        }
                        break;
                    case 15:
                        if (q(length, obj)) {
                            uVar.o(i9, x1.d.i(obj, iO & 1048575));
                        }
                        break;
                    case 16:
                        if (q(length, obj)) {
                            uVar.p(i9, x1.d.k(obj, iO & 1048575));
                        }
                        break;
                    case 17:
                        if (q(length, obj)) {
                            uVar.i(i9, x1.d.l(obj, iO & 1048575), o(length));
                        }
                        break;
                    case 18:
                        m1.G(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 19:
                        m1.K(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 20:
                        m1.N(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 21:
                        m1.V(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 22:
                        m1.M(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 23:
                        m1.J(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 24:
                        m1.I(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 25:
                        m1.E(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 26:
                        m1.T(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar);
                        break;
                    case 27:
                        m1.O(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, o(length));
                        break;
                    case 28:
                        m1.F(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar);
                        break;
                    case 29:
                        m1.U(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 30:
                        m1.H(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 31:
                        m1.P(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 32:
                        m1.Q(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 33:
                        m1.R(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 34:
                        m1.S(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, false);
                        break;
                    case 35:
                        m1.G(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 36:
                        m1.K(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 37:
                        m1.N(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 38:
                        m1.V(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 39:
                        m1.M(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 40:
                        m1.J(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 41:
                        m1.I(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 42:
                        m1.E(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 43:
                        m1.U(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 44:
                        m1.H(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 45:
                        m1.P(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 46:
                        m1.Q(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 47:
                        m1.R(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 48:
                        m1.S(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, true);
                        break;
                    case 49:
                        m1.L(iArr[length], (List) x1.d.l(obj, iO & 1048575), uVar, o(length));
                        break;
                    case 50:
                        if (x1.d.l(obj, iO & 1048575) != null) {
                            Object objN = n(length);
                            t0Var.getClass();
                            androidx.view.e.y(objN);
                            throw null;
                        }
                        break;
                        break;
                    case 51:
                        if (r(i9, length, obj)) {
                            uVar.d(i9, ((Double) x1.d.l(obj, iO & 1048575)).doubleValue());
                        }
                        break;
                    case 52:
                        if (r(i9, length, obj)) {
                            uVar.h(((Float) x1.d.l(obj, iO & 1048575)).floatValue(), i9);
                        }
                        break;
                    case 53:
                        if (r(i9, length, obj)) {
                            uVar.k(i9, A(obj, iO & 1048575));
                        }
                        break;
                    case 54:
                        if (r(i9, length, obj)) {
                            uVar.r(i9, A(obj, iO & 1048575));
                        }
                        break;
                    case 55:
                        if (r(i9, length, obj)) {
                            uVar.j(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 56:
                        if (r(i9, length, obj)) {
                            uVar.g(i9, A(obj, iO & 1048575));
                        }
                        break;
                    case 57:
                        if (r(i9, length, obj)) {
                            uVar.f(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 58:
                        if (r(i9, length, obj)) {
                            uVar.b(i9, ((Boolean) x1.d.l(obj, iO & 1048575)).booleanValue());
                        }
                        break;
                    case 59:
                        if (r(i9, length, obj)) {
                            Q(i9, x1.d.l(obj, iO & 1048575), uVar);
                        }
                        break;
                    case 60:
                        if (r(i9, length, obj)) {
                            uVar.l(i9, x1.d.l(obj, iO & 1048575), o(length));
                        }
                        break;
                    case 61:
                        if (r(i9, length, obj)) {
                            uVar.c(i9, (ByteString) x1.d.l(obj, iO & 1048575));
                        }
                        break;
                    case 62:
                        if (r(i9, length, obj)) {
                            uVar.q(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 63:
                        if (r(i9, length, obj)) {
                            uVar.e(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 64:
                        if (r(i9, length, obj)) {
                            uVar.m(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 65:
                        if (r(i9, length, obj)) {
                            uVar.n(i9, A(obj, iO & 1048575));
                        }
                        break;
                    case 66:
                        if (r(i9, length, obj)) {
                            uVar.o(i9, z(obj, iO & 1048575));
                        }
                        break;
                    case 67:
                        if (r(i9, length, obj)) {
                            uVar.p(i9, A(obj, iO & 1048575));
                        }
                        break;
                    case 68:
                        if (r(i9, length, obj)) {
                            uVar.i(i9, x1.d.l(obj, iO & 1048575), o(length));
                        }
                        break;
                }
            }
            return;
        }
        if (!this.f6897g) {
            P(obj, uVar);
            return;
        }
        int length2 = iArr.length;
        for (int i10 = 0; i10 < length2; i10 += 3) {
            int iO2 = O(i10);
            int i11 = iArr[i10];
            switch (N(iO2)) {
                case 0:
                    if (q(i10, obj)) {
                        uVar.d(i11, x1.d.g(obj, iO2 & 1048575));
                    }
                    break;
                case 1:
                    if (q(i10, obj)) {
                        uVar.h(x1.d.h(obj, iO2 & 1048575), i11);
                    }
                    break;
                case 2:
                    if (q(i10, obj)) {
                        uVar.k(i11, x1.d.k(obj, iO2 & 1048575));
                    }
                    break;
                case 3:
                    if (q(i10, obj)) {
                        uVar.r(i11, x1.d.k(obj, iO2 & 1048575));
                    }
                    break;
                case 4:
                    if (q(i10, obj)) {
                        uVar.j(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 5:
                    if (q(i10, obj)) {
                        uVar.g(i11, x1.d.k(obj, iO2 & 1048575));
                    }
                    break;
                case 6:
                    if (q(i10, obj)) {
                        uVar.f(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 7:
                    if (q(i10, obj)) {
                        uVar.b(i11, x1.d.d(obj, iO2 & 1048575));
                    }
                    break;
                case 8:
                    if (q(i10, obj)) {
                        Q(i11, x1.d.l(obj, iO2 & 1048575), uVar);
                    }
                    break;
                case 9:
                    if (q(i10, obj)) {
                        uVar.l(i11, x1.d.l(obj, iO2 & 1048575), o(i10));
                    }
                    break;
                case 10:
                    if (q(i10, obj)) {
                        uVar.c(i11, (ByteString) x1.d.l(obj, iO2 & 1048575));
                    }
                    break;
                case 11:
                    if (q(i10, obj)) {
                        uVar.q(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 12:
                    if (q(i10, obj)) {
                        uVar.e(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 13:
                    if (q(i10, obj)) {
                        uVar.m(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 14:
                    if (q(i10, obj)) {
                        uVar.n(i11, x1.d.k(obj, iO2 & 1048575));
                    }
                    break;
                case 15:
                    if (q(i10, obj)) {
                        uVar.o(i11, x1.d.i(obj, iO2 & 1048575));
                    }
                    break;
                case 16:
                    if (q(i10, obj)) {
                        uVar.p(i11, x1.d.k(obj, iO2 & 1048575));
                    }
                    break;
                case 17:
                    if (q(i10, obj)) {
                        uVar.i(i11, x1.d.l(obj, iO2 & 1048575), o(i10));
                    }
                    break;
                case 18:
                    m1.G(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 19:
                    m1.K(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 20:
                    m1.N(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 21:
                    m1.V(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 22:
                    m1.M(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 23:
                    m1.J(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 24:
                    m1.I(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 25:
                    m1.E(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 26:
                    m1.T(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar);
                    break;
                case 27:
                    m1.O(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, o(i10));
                    break;
                case 28:
                    m1.F(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar);
                    break;
                case 29:
                    m1.U(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 30:
                    m1.H(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 31:
                    m1.P(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 32:
                    m1.Q(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 33:
                    m1.R(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 34:
                    m1.S(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, false);
                    break;
                case 35:
                    m1.G(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 36:
                    m1.K(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 37:
                    m1.N(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 38:
                    m1.V(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 39:
                    m1.M(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 40:
                    m1.J(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 41:
                    m1.I(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 42:
                    m1.E(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 43:
                    m1.U(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 44:
                    m1.H(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 45:
                    m1.P(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 46:
                    m1.Q(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 47:
                    m1.R(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 48:
                    m1.S(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, true);
                    break;
                case 49:
                    m1.L(iArr[i10], (List) x1.d.l(obj, iO2 & 1048575), uVar, o(i10));
                    break;
                case 50:
                    if (x1.d.l(obj, iO2 & 1048575) != null) {
                        Object objN2 = n(i10);
                        t0Var.getClass();
                        androidx.view.e.y(objN2);
                        throw null;
                    }
                    break;
                    break;
                case 51:
                    if (r(i11, i10, obj)) {
                        uVar.d(i11, ((Double) x1.d.l(obj, iO2 & 1048575)).doubleValue());
                    }
                    break;
                case 52:
                    if (r(i11, i10, obj)) {
                        uVar.h(((Float) x1.d.l(obj, iO2 & 1048575)).floatValue(), i11);
                    }
                    break;
                case 53:
                    if (r(i11, i10, obj)) {
                        uVar.k(i11, A(obj, iO2 & 1048575));
                    }
                    break;
                case 54:
                    if (r(i11, i10, obj)) {
                        uVar.r(i11, A(obj, iO2 & 1048575));
                    }
                    break;
                case 55:
                    if (r(i11, i10, obj)) {
                        uVar.j(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 56:
                    if (r(i11, i10, obj)) {
                        uVar.g(i11, A(obj, iO2 & 1048575));
                    }
                    break;
                case 57:
                    if (r(i11, i10, obj)) {
                        uVar.f(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 58:
                    if (r(i11, i10, obj)) {
                        uVar.b(i11, ((Boolean) x1.d.l(obj, iO2 & 1048575)).booleanValue());
                    }
                    break;
                case 59:
                    if (r(i11, i10, obj)) {
                        Q(i11, x1.d.l(obj, iO2 & 1048575), uVar);
                    }
                    break;
                case 60:
                    if (r(i11, i10, obj)) {
                        uVar.l(i11, x1.d.l(obj, iO2 & 1048575), o(i10));
                    }
                    break;
                case 61:
                    if (r(i11, i10, obj)) {
                        uVar.c(i11, (ByteString) x1.d.l(obj, iO2 & 1048575));
                    }
                    break;
                case 62:
                    if (r(i11, i10, obj)) {
                        uVar.q(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 63:
                    if (r(i11, i10, obj)) {
                        uVar.e(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 64:
                    if (r(i11, i10, obj)) {
                        uVar.m(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 65:
                    if (r(i11, i10, obj)) {
                        uVar.n(i11, A(obj, iO2 & 1048575));
                    }
                    break;
                case 66:
                    if (r(i11, i10, obj)) {
                        uVar.o(i11, z(obj, iO2 & 1048575));
                    }
                    break;
                case 67:
                    if (r(i11, i10, obj)) {
                        uVar.p(i11, A(obj, iO2 & 1048575));
                    }
                    break;
                case 68:
                    if (r(i11, i10, obj)) {
                        uVar.i(i11, x1.d.l(obj, iO2 & 1048575), o(i10));
                    }
                    break;
            }
        }
        ((p1) n1Var).getClass();
        ((f0) obj).unknownFields.d(uVar);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final Object i() {
        this.f6901k.getClass();
        return ((f0) this.f6895e).d(GeneratedMessageLite$MethodToInvoke.NEW_MUTABLE_INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
      0x00e1: PHI (r3v32 int) = (r3v10 int), (r3v33 int) binds: [B:83:0x0216, B:41:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.crypto.tink.shaded.protobuf.l1
    public final int j(f0 f0Var) {
        int i9;
        int iB;
        int i10;
        int[] iArr = this.f6893a;
        int length = iArr.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12 += 3) {
            int iO = O(i12);
            int i13 = iArr[i12];
            long j2 = 1048575 & iO;
            int i14 = 1237;
            int iHashCode = 37;
            switch (N(iO)) {
                case 0:
                    i9 = i11 * 53;
                    iB = l0.b(Double.doubleToLongBits(x1.d.g(f0Var, j2)));
                    i11 = iB + i9;
                    break;
                case 1:
                    i9 = i11 * 53;
                    iB = Float.floatToIntBits(x1.d.h(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 2:
                    i9 = i11 * 53;
                    iB = l0.b(x1.d.k(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 3:
                    i9 = i11 * 53;
                    iB = l0.b(x1.d.k(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 4:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 5:
                    i9 = i11 * 53;
                    iB = l0.b(x1.d.k(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 6:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 7:
                    i10 = i11 * 53;
                    boolean zD = x1.d.d(f0Var, j2);
                    Charset charset = l0.f6837a;
                    if (zD) {
                        i14 = 1231;
                    }
                    i11 = i14 + i10;
                    break;
                case 8:
                    i9 = i11 * 53;
                    iB = ((String) x1.d.l(f0Var, j2)).hashCode();
                    i11 = iB + i9;
                    break;
                case 9:
                    Object objL = x1.d.l(f0Var, j2);
                    if (objL != null) {
                        iHashCode = objL.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 10:
                    i9 = i11 * 53;
                    iB = x1.d.l(f0Var, j2).hashCode();
                    i11 = iB + i9;
                    break;
                case 11:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 12:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 13:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 14:
                    i9 = i11 * 53;
                    iB = l0.b(x1.d.k(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 15:
                    i9 = i11 * 53;
                    iB = x1.d.i(f0Var, j2);
                    i11 = iB + i9;
                    break;
                case 16:
                    i9 = i11 * 53;
                    iB = l0.b(x1.d.k(f0Var, j2));
                    i11 = iB + i9;
                    break;
                case 17:
                    Object objL2 = x1.d.l(f0Var, j2);
                    if (objL2 != null) {
                        iHashCode = objL2.hashCode();
                    }
                    i11 = (i11 * 53) + iHashCode;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    i9 = i11 * 53;
                    iB = x1.d.l(f0Var, j2).hashCode();
                    i11 = iB + i9;
                    break;
                case 50:
                    i9 = i11 * 53;
                    iB = x1.d.l(f0Var, j2).hashCode();
                    i11 = iB + i9;
                    break;
                case 51:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(Double.doubleToLongBits(((Double) x1.d.l(f0Var, j2)).doubleValue()));
                        i11 = iB + i9;
                    }
                    break;
                case 52:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = Float.floatToIntBits(((Float) x1.d.l(f0Var, j2)).floatValue());
                        i11 = iB + i9;
                    }
                    break;
                case 53:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(A(f0Var, j2));
                        i11 = iB + i9;
                    }
                    break;
                case 54:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(A(f0Var, j2));
                        i11 = iB + i9;
                    }
                    break;
                case 55:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 56:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(A(f0Var, j2));
                        i11 = iB + i9;
                    }
                    break;
                case 57:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 58:
                    if (r(i13, i12, f0Var)) {
                        i10 = i11 * 53;
                        boolean zBooleanValue = ((Boolean) x1.d.l(f0Var, j2)).booleanValue();
                        Charset charset2 = l0.f6837a;
                        if (zBooleanValue) {
                            i14 = 1231;
                        }
                        i11 = i14 + i10;
                    }
                    break;
                case 59:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = ((String) x1.d.l(f0Var, j2)).hashCode();
                        i11 = iB + i9;
                    }
                    break;
                case 60:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = x1.d.l(f0Var, j2).hashCode();
                        i11 = iB + i9;
                    }
                    break;
                case 61:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = x1.d.l(f0Var, j2).hashCode();
                        i11 = iB + i9;
                    }
                    break;
                case 62:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 63:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 64:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 65:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(A(f0Var, j2));
                        i11 = iB + i9;
                    }
                    break;
                case 66:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = z(f0Var, j2);
                        i11 = iB + i9;
                    }
                    break;
                case 67:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = l0.b(A(f0Var, j2));
                        i11 = iB + i9;
                    }
                    break;
                case 68:
                    if (r(i13, i12, f0Var)) {
                        i9 = i11 * 53;
                        iB = x1.d.l(f0Var, j2).hashCode();
                        i11 = iB + i9;
                    }
                    break;
            }
        }
        ((p1) this.f6903m).getClass();
        return f0Var.unknownFields.hashCode() + (i11 * 53);
    }

    public final boolean k(f0 f0Var, Object obj, int i9) {
        return q(i9, f0Var) == q(i9, obj);
    }

    public final void l(int i9, Object obj, Object obj2) {
        int i10 = this.f6893a[i9];
        Object objL = x1.d.l(obj, O(i9) & 1048575);
        if (objL == null || m(i9) == null) {
            return;
        }
        this.f6904n.getClass();
        androidx.view.e.y(n(i9));
        throw null;
    }

    public final j0 m(int i9) {
        return (j0) this.f6894b[((i9 / 3) * 2) + 1];
    }

    public final Object n(int i9) {
        return this.f6894b[(i9 / 3) * 2];
    }

    public final l1 o(int i9) {
        int i10 = (i9 / 3) * 2;
        Object[] objArr = this.f6894b;
        l1 l1Var = (l1) objArr[i10];
        if (l1Var != null) {
            return l1Var;
        }
        l1 l1VarA = e1.c.a((Class) objArr[i10 + 1]);
        objArr[i10] = l1VarA;
        return l1VarA;
    }

    public final boolean q(int i9, Object obj) {
        if (!this.f6897g) {
            int i10 = this.f6893a[i9 + 2];
            return (x1.d.i(obj, (long) (i10 & 1048575)) & (1 << (i10 >>> 20))) != 0;
        }
        int iO = O(i9);
        long j2 = iO & 1048575;
        switch (N(iO)) {
            case 0:
                return x1.d.g(obj, j2) != 0.0d;
            case 1:
                return x1.d.h(obj, j2) != 0.0f;
            case 2:
                return x1.d.k(obj, j2) != 0;
            case 3:
                return x1.d.k(obj, j2) != 0;
            case 4:
                return x1.d.i(obj, j2) != 0;
            case 5:
                return x1.d.k(obj, j2) != 0;
            case 6:
                return x1.d.i(obj, j2) != 0;
            case 7:
                return x1.d.d(obj, j2);
            case 8:
                Object objL = x1.d.l(obj, j2);
                if (objL instanceof String) {
                    return !((String) objL).isEmpty();
                }
                if (objL instanceof ByteString) {
                    return !ByteString.EMPTY.equals(objL);
                }
                throw new IllegalArgumentException();
            case 9:
                return x1.d.l(obj, j2) != null;
            case 10:
                return !ByteString.EMPTY.equals(x1.d.l(obj, j2));
            case 11:
                return x1.d.i(obj, j2) != 0;
            case 12:
                return x1.d.i(obj, j2) != 0;
            case 13:
                return x1.d.i(obj, j2) != 0;
            case 14:
                return x1.d.k(obj, j2) != 0;
            case 15:
                return x1.d.i(obj, j2) != 0;
            case 16:
                return x1.d.k(obj, j2) != 0;
            case 17:
                return x1.d.l(obj, j2) != null;
            default:
                throw new IllegalArgumentException();
        }
    }

    public final boolean r(int i9, int i10, Object obj) {
        return x1.d.i(obj, (long) (this.f6893a[i10 + 2] & 1048575)) == i9;
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 18821. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public final void t(com.google.crypto.tink.shaded.protobuf.n1 r19, java.lang.Object r20, com.google.crypto.tink.shaded.protobuf.h1 r21, com.google.crypto.tink.shaded.protobuf.x r22) {
        /*
            Method dump skipped, instruction units count: 1882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.x0.t(com.google.crypto.tink.shaded.protobuf.n1, java.lang.Object, com.google.crypto.tink.shaded.protobuf.h1, com.google.crypto.tink.shaded.protobuf.x):void");
    }

    public final void u(int i9, Object obj, Object obj2) {
        long jO = O(i9) & 1048575;
        Object objL = x1.d.l(obj, jO);
        t0 t0Var = this.f6904n;
        if (objL != null) {
            t0Var.getClass();
            if (t0.c(objL)) {
                MapFieldLite mapFieldLiteE = t0.e();
                t0.d(mapFieldLiteE, objL);
                x1.u(obj, jO, mapFieldLiteE);
                objL = mapFieldLiteE;
            }
        } else {
            t0Var.getClass();
            objL = t0.e();
            x1.u(obj, jO, objL);
        }
        t0Var.getClass();
        androidx.view.e.y(obj2);
        throw null;
    }

    public final void v(f0 f0Var, f0 f0Var2, int i9) {
        long jO = O(i9) & 1048575;
        if (q(i9, f0Var2)) {
            w1 w1Var = x1.d;
            Object objL = w1Var.l(f0Var, jO);
            Object objL2 = w1Var.l(f0Var2, jO);
            if (objL != null && objL2 != null) {
                x1.u(f0Var, jO, l0.c(objL, objL2));
                K(i9, f0Var);
            } else if (objL2 != null) {
                x1.u(f0Var, jO, objL2);
                K(i9, f0Var);
            }
        }
    }

    public final void w(f0 f0Var, f0 f0Var2, int i9) {
        int iO = O(i9);
        int i10 = this.f6893a[i9];
        long j2 = iO & 1048575;
        if (r(i10, i9, f0Var2)) {
            w1 w1Var = x1.d;
            Object objL = w1Var.l(f0Var, j2);
            Object objL2 = w1Var.l(f0Var2, j2);
            if (objL != null && objL2 != null) {
                x1.u(f0Var, j2, l0.c(objL, objL2));
                L(i10, i9, f0Var);
            } else if (objL2 != null) {
                x1.u(f0Var, j2, objL2);
                L(i10, i9, f0Var);
            }
        }
    }
}
