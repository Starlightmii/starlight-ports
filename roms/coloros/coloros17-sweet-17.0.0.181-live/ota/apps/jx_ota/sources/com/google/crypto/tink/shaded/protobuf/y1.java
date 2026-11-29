package com.google.crypto.tink.shaded.protobuf;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class y1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6914a;

    public /* synthetic */ y1(int i9) {
        this.f6914a = i9;
    }

    public static int A(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        r0 r0Var = (r0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            iN = P(bArr, iN, dVar);
            r0Var.h(r.c(dVar.f6815b));
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int B(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        g0 g0Var = (g0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            iN = N(bArr, iN, dVar);
            g0Var.h(dVar.f6814a);
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int C(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        r0 r0Var = (r0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            iN = P(bArr, iN, dVar);
            r0Var.h(dVar.f6815b);
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int D(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        g0 g0Var = (g0) k0Var;
        int iN = N(bArr, i10, dVar);
        g0Var.h(r.b(dVar.f6814a));
        while (iN < i11) {
            int iN2 = N(bArr, iN, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iN = N(bArr, iN2, dVar);
            g0Var.h(r.b(dVar.f6814a));
        }
        return iN;
    }

    public static int E(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        r0 r0Var = (r0) k0Var;
        int iP = P(bArr, i10, dVar);
        r0Var.h(r.c(dVar.f6815b));
        while (iP < i11) {
            int iN = N(bArr, iP, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iP = P(bArr, iN, dVar);
            r0Var.h(r.c(dVar.f6815b));
        }
        return iP;
    }

    public static int F(byte[] bArr, int i9, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i10 == 0) {
            dVar.c = "";
            return iN;
        }
        dVar.c = new String(bArr, iN, i10, l0.f6837a);
        return iN + i10;
    }

    public static int G(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i10, dVar);
        int i12 = dVar.f6814a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            k0Var.add("");
        } else {
            k0Var.add(new String(bArr, iN, i12, l0.f6837a));
            iN += i12;
        }
        while (iN < i11) {
            int iN2 = N(bArr, iN, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iN = N(bArr, iN2, dVar);
            int i13 = dVar.f6814a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i13 == 0) {
                k0Var.add("");
            } else {
                k0Var.add(new String(bArr, iN, i13, l0.f6837a));
                iN += i13;
            }
        }
        return iN;
    }

    public static int H(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i10, dVar);
        int i12 = dVar.f6814a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 == 0) {
            k0Var.add("");
        } else {
            int i13 = iN + i12;
            if (!z1.f6917a.U(iN, bArr, i13)) {
                throw InvalidProtocolBufferException.invalidUtf8();
            }
            k0Var.add(new String(bArr, iN, i12, l0.f6837a));
            iN = i13;
        }
        while (iN < i11) {
            int iN2 = N(bArr, iN, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iN = N(bArr, iN2, dVar);
            int i14 = dVar.f6814a;
            if (i14 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i14 == 0) {
                k0Var.add("");
            } else {
                int i15 = iN + i14;
                if (!z1.f6917a.U(iN, bArr, i15)) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                k0Var.add(new String(bArr, iN, i14, l0.f6837a));
                iN = i15;
            }
        }
        return iN;
    }

    public static int I(byte[] bArr, int i9, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i10 == 0) {
            dVar.c = "";
            return iN;
        }
        dVar.c = z1.f6917a.K(iN, bArr, i10);
        return iN + i10;
    }

    public static int J(int i9, byte[] bArr, int i10, int i11, o1 o1Var, d dVar) throws InvalidProtocolBufferException {
        if ((i9 >>> 3) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i12 = i9 & 7;
        if (i12 == 0) {
            int iP = P(bArr, i10, dVar);
            o1Var.c(i9, Long.valueOf(dVar.f6815b));
            return iP;
        }
        if (i12 == 1) {
            o1Var.c(i9, Long.valueOf(m(i10, bArr)));
            return i10 + 8;
        }
        if (i12 == 2) {
            int iN = N(bArr, i10, dVar);
            int i13 = dVar.f6814a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i13 > bArr.length - iN) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i13 == 0) {
                o1Var.c(i9, ByteString.EMPTY);
            } else {
                o1Var.c(i9, ByteString.copyFrom(bArr, iN, i13));
            }
            return iN + i13;
        }
        if (i12 != 3) {
            if (i12 != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            o1Var.c(i9, Integer.valueOf(k(i10, bArr)));
            return i10 + 4;
        }
        o1 o1VarB = o1.b();
        int i14 = (i9 & (-8)) | 4;
        int i15 = 0;
        while (i10 < i11) {
            int iN2 = N(bArr, i10, dVar);
            int i16 = dVar.f6814a;
            if (i16 == i14) {
                i15 = i16;
                i10 = iN2;
                break;
            }
            i15 = i16;
            i10 = J(i16, bArr, iN2, i11, o1VarB, dVar);
        }
        if (i10 > i11 || i15 != i14) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        o1Var.c(i9, o1VarB);
        return i10;
    }

    public static String L(ByteBuffer byteBuffer, int i9, int i10) {
        if ((i9 | i10 | ((byteBuffer.limit() - i9) - i10)) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i9), Integer.valueOf(i10)));
        }
        int i11 = i9 + i10;
        char[] cArr = new char[i10];
        int i12 = 0;
        while (i9 < i11) {
            byte b4 = byteBuffer.get(i9);
            if (!b(b4)) {
                break;
            }
            i9++;
            cArr[i12] = (char) b4;
            i12++;
        }
        int i13 = i12;
        while (i9 < i11) {
            int i14 = i9 + 1;
            byte b6 = byteBuffer.get(i9);
            if (b(b6)) {
                int i15 = i13 + 1;
                cArr[i13] = (char) b6;
                while (i14 < i11) {
                    byte b10 = byteBuffer.get(i14);
                    if (!b(b10)) {
                        break;
                    }
                    i14++;
                    cArr[i15] = (char) b10;
                    i15++;
                }
                i13 = i15;
                i9 = i14;
            } else if (b6 < -32) {
                if (i14 >= i11) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                i9 += 2;
                c(b6, byteBuffer.get(i14), cArr, i13);
                i13++;
            } else if (b6 < -16) {
                if (i14 >= i11 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i16 = i9 + 2;
                i9 += 3;
                d(b6, byteBuffer.get(i14), byteBuffer.get(i16), cArr, i13);
                i13++;
            } else {
                if (i14 >= i11 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b11 = byteBuffer.get(i14);
                int i17 = i9 + 3;
                byte b12 = byteBuffer.get(i9 + 2);
                i9 += 4;
                a(b6, b11, b12, byteBuffer.get(i17), cArr, i13);
                i13 += 2;
            }
        }
        return new String(cArr, 0, i13);
    }

    public static int M(int i9, byte[] bArr, int i10, d dVar) {
        int i11 = i9 & 127;
        int i12 = i10 + 1;
        byte b4 = bArr[i10];
        if (b4 >= 0) {
            dVar.f6814a = i11 | (b4 << 7);
            return i12;
        }
        int i13 = i11 | ((b4 & 127) << 7);
        int i14 = i10 + 2;
        byte b6 = bArr[i12];
        if (b6 >= 0) {
            dVar.f6814a = i13 | (b6 << 14);
            return i14;
        }
        int i15 = i13 | ((b6 & 127) << 14);
        int i16 = i10 + 3;
        byte b10 = bArr[i14];
        if (b10 >= 0) {
            dVar.f6814a = i15 | (b10 << 21);
            return i16;
        }
        int i17 = i15 | ((b10 & 127) << 21);
        int i18 = i10 + 4;
        byte b11 = bArr[i16];
        if (b11 >= 0) {
            dVar.f6814a = i17 | (b11 << 28);
            return i18;
        }
        int i19 = i17 | ((b11 & 127) << 28);
        while (true) {
            int i20 = i18 + 1;
            if (bArr[i18] >= 0) {
                dVar.f6814a = i19;
                return i20;
            }
            i18 = i20;
        }
    }

    public static int N(byte[] bArr, int i9, d dVar) {
        int i10 = i9 + 1;
        byte b4 = bArr[i9];
        if (b4 < 0) {
            return M(b4, bArr, i10, dVar);
        }
        dVar.f6814a = b4;
        return i10;
    }

    public static int O(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        g0 g0Var = (g0) k0Var;
        int iN = N(bArr, i10, dVar);
        g0Var.h(dVar.f6814a);
        while (iN < i11) {
            int iN2 = N(bArr, iN, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iN = N(bArr, iN2, dVar);
            g0Var.h(dVar.f6814a);
        }
        return iN;
    }

    public static int P(byte[] bArr, int i9, d dVar) {
        int i10 = i9 + 1;
        long j2 = bArr[i9];
        if (j2 >= 0) {
            dVar.f6815b = j2;
            return i10;
        }
        int i11 = i9 + 2;
        byte b4 = bArr[i10];
        long j3 = (j2 & 127) | (((long) (b4 & 127)) << 7);
        int i12 = 7;
        while (b4 < 0) {
            int i13 = i11 + 1;
            byte b6 = bArr[i11];
            i12 += 7;
            j3 |= ((long) (b6 & 127)) << i12;
            b4 = b6;
            i11 = i13;
        }
        dVar.f6815b = j3;
        return i11;
    }

    public static int Q(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        r0 r0Var = (r0) k0Var;
        int iP = P(bArr, i10, dVar);
        r0Var.h(dVar.f6815b);
        while (iP < i11) {
            int iN = N(bArr, iP, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iP = P(bArr, iN, dVar);
            r0Var.h(dVar.f6815b);
        }
        return iP;
    }

    public static String S(ByteString byteString) {
        StringBuilder sb2 = new StringBuilder(byteString.size());
        for (int i9 = 0; i9 < byteString.size(); i9++) {
            byte bByteAt = byteString.byteAt(i9);
            if (bByteAt == 34) {
                sb2.append("\\\"");
            } else if (bByteAt == 39) {
                sb2.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb2.append("\\a");
                        break;
                    case 8:
                        sb2.append("\\b");
                        break;
                    case 9:
                        sb2.append("\\t");
                        break;
                    case 10:
                        sb2.append("\\n");
                        break;
                    case 11:
                        sb2.append("\\v");
                        break;
                    case 12:
                        sb2.append("\\f");
                        break;
                    case 13:
                        sb2.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb2.append('\\');
                            sb2.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb2.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb2.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb2.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb2.append("\\\\");
            }
        }
        return sb2.toString();
    }

    public static boolean T(byte b4) {
        return b4 > -65;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0057, code lost:
    
        if (r21.get(r0) > (-65)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009e, code lost:
    
        if (r21.get(r0) > (-65)) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int X(int r18, int r19, int r20, java.nio.ByteBuffer r21) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.y1.X(int, int, int, java.nio.ByteBuffer):int");
    }

    public static final void Y(StringBuilder sb2, int i9, String str, Object obj) {
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                Y(sb2, i9, str, it.next());
            }
            return;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                Y(sb2, i9, str, (Map.Entry) it2.next());
            }
            return;
        }
        sb2.append('\n');
        int i10 = 0;
        for (int i11 = 0; i11 < i9; i11++) {
            sb2.append(' ');
        }
        sb2.append(str);
        if (obj instanceof String) {
            sb2.append(": \"");
            sb2.append(S(ByteString.copyFromUtf8((String) obj)));
            sb2.append('\"');
            return;
        }
        if (obj instanceof ByteString) {
            sb2.append(": \"");
            sb2.append(S((ByteString) obj));
            sb2.append('\"');
            return;
        }
        if (obj instanceof f0) {
            sb2.append(" {");
            Z((f0) obj, sb2, i9 + 2);
            sb2.append("\n");
            while (i10 < i9) {
                sb2.append(' ');
                i10++;
            }
            sb2.append("}");
            return;
        }
        if (!(obj instanceof Map.Entry)) {
            sb2.append(": ");
            sb2.append(obj.toString());
            return;
        }
        sb2.append(" {");
        Map.Entry entry = (Map.Entry) obj;
        int i12 = i9 + 2;
        Y(sb2, i12, "key", entry.getKey());
        Y(sb2, i12, "value", entry.getValue());
        sb2.append("\n");
        while (i10 < i9) {
            sb2.append(' ');
            i10++;
        }
        sb2.append("}");
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01af  */
    /* JADX WARN: Code duplicated, block: B:88:0x020c  */
    public static void Z(f0 f0Var, StringBuilder sb2, int i9) {
        boolean zEquals;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        TreeSet<String> treeSet = new TreeSet();
        for (Method method : f0Var.getClass().getDeclaredMethods()) {
            map2.put(method.getName(), method);
            if (method.getParameterTypes().length == 0) {
                map.put(method.getName(), method);
                if (method.getName().startsWith("get")) {
                    treeSet.add(method.getName());
                }
            }
        }
        for (String str : treeSet) {
            String strSubstring = str.startsWith("get") ? str.substring(3) : str;
            boolean zBooleanValue = true;
            if (strSubstring.endsWith("List") && !strSubstring.endsWith("OrBuilderList") && !strSubstring.equals("List")) {
                String str2 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 4);
                Method method2 = (Method) map.get(str);
                if (method2 != null && method2.getReturnType().equals(List.class)) {
                    Y(sb2, i9, e(str2), f0.g(method2, f0Var, new Object[0]));
                }
            }
            if (strSubstring.endsWith("Map") && !strSubstring.equals("Map")) {
                String str3 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1, strSubstring.length() - 3);
                Method method3 = (Method) map.get(str);
                if (method3 != null && method3.getReturnType().equals(Map.class) && !method3.isAnnotationPresent(Deprecated.class) && Modifier.isPublic(method3.getModifiers())) {
                    Y(sb2, i9, e(str3), f0.g(method3, f0Var, new Object[0]));
                }
            }
            if (((Method) map2.get("set".concat(strSubstring))) != null) {
                if (strSubstring.endsWith("Bytes")) {
                    if (map.containsKey("get" + strSubstring.substring(0, strSubstring.length() - 5))) {
                    }
                }
                String str4 = strSubstring.substring(0, 1).toLowerCase() + strSubstring.substring(1);
                Method method4 = (Method) map.get("get".concat(strSubstring));
                Method method5 = (Method) map.get("has".concat(strSubstring));
                if (method4 != null) {
                    Object objG = f0.g(method4, f0Var, new Object[0]);
                    if (method5 == null) {
                        if (objG instanceof Boolean) {
                            zEquals = !((Boolean) objG).booleanValue();
                        } else if (objG instanceof Integer) {
                            if (((Integer) objG).intValue() == 0) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objG instanceof Float) {
                            if (((Float) objG).floatValue() == 0.0f) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objG instanceof Double) {
                            if (((Double) objG).doubleValue() == 0.0d) {
                                zEquals = true;
                            } else {
                                zEquals = false;
                            }
                        } else if (objG instanceof String) {
                            zEquals = objG.equals("");
                        } else if (objG instanceof ByteString) {
                            zEquals = objG.equals(ByteString.EMPTY);
                        } else if (!(objG instanceof w0) ? !((objG instanceof Enum) && ((Enum) objG).ordinal() == 0) : objG != ((f0) ((f0) ((w0) objG)).d(GeneratedMessageLite$MethodToInvoke.GET_DEFAULT_INSTANCE))) {
                            zEquals = false;
                        } else {
                            zEquals = true;
                        }
                        if (zEquals) {
                            zBooleanValue = false;
                        }
                    } else {
                        zBooleanValue = ((Boolean) f0.g(method5, f0Var, new Object[0])).booleanValue();
                    }
                    if (zBooleanValue) {
                        Y(sb2, i9, e(str4), objG);
                    }
                }
            }
        }
        o1 o1Var = f0Var.unknownFields;
        if (o1Var != null) {
            for (int i10 = 0; i10 < o1Var.f6853a; i10++) {
                Y(sb2, i9, String.valueOf(o1Var.f6854b[i10] >>> 3), o1Var.c[i10]);
            }
        }
    }

    public static void a(byte b4, byte b6, byte b10, byte b11, char[] cArr, int i9) {
        if (!T(b6)) {
            if ((((b6 + 112) + (b4 << 28)) >> 30) == 0 && !T(b10) && !T(b11)) {
                int i10 = ((b4 & 7) << 18) | ((b6 & Utf8.REPLACEMENT_BYTE) << 12) | ((b10 & Utf8.REPLACEMENT_BYTE) << 6) | (b11 & Utf8.REPLACEMENT_BYTE);
                cArr[i9] = (char) ((i10 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                cArr[i9 + 1] = (char) ((i10 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                return;
            }
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public static int a0(long j2, int i9, int i10) {
        if (i10 == 0) {
            y1 y1Var = z1.f6917a;
            if (i9 > -12) {
                return -1;
            }
            return i9;
        }
        if (i10 == 1) {
            return z1.d(i9, x1.d.e(j2));
        }
        if (i10 != 2) {
            throw new AssertionError();
        }
        w1 w1Var = x1.d;
        return z1.e(i9, w1Var.e(j2), w1Var.e(j2 + 1));
    }

    public static boolean b(byte b4) {
        return b4 >= 0;
    }

    public static int b0(long j2, byte[] bArr, int i9, int i10) {
        if (i10 == 0) {
            y1 y1Var = z1.f6917a;
            if (i9 > -12) {
                return -1;
            }
            return i9;
        }
        if (i10 == 1) {
            return z1.d(i9, x1.f(bArr, j2));
        }
        if (i10 == 2) {
            return z1.e(i9, x1.f(bArr, j2), x1.f(bArr, j2 + 1));
        }
        throw new AssertionError();
    }

    public static void c(byte b4, byte b6, char[] cArr, int i9) {
        if (b4 < -62 || T(b6)) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i9] = (char) (((b4 & 31) << 6) | (b6 & Utf8.REPLACEMENT_BYTE));
    }

    public static void d(byte b4, byte b6, byte b10, char[] cArr, int i9) {
        if (T(b6) || ((b4 == -32 && b6 < -96) || ((b4 == -19 && b6 >= -96) || T(b10)))) {
            throw InvalidProtocolBufferException.invalidUtf8();
        }
        cArr[i9] = (char) (((b4 & 15) << 12) | ((b6 & Utf8.REPLACEMENT_BYTE) << 6) | (b10 & Utf8.REPLACEMENT_BYTE));
    }

    public static final String e(String str) {
        StringBuilder sb2 = new StringBuilder();
        for (int i9 = 0; i9 < str.length(); i9++) {
            char cCharAt = str.charAt(i9);
            if (Character.isUpperCase(cCharAt)) {
                sb2.append("_");
            }
            sb2.append(Character.toLowerCase(cCharAt));
        }
        return sb2.toString();
    }

    public static int f(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        e eVar = (e) k0Var;
        int iP = P(bArr, i10, dVar);
        eVar.h(dVar.f6815b != 0);
        while (iP < i11) {
            int iN = N(bArr, iP, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iP = P(bArr, iN, dVar);
            eVar.h(dVar.f6815b != 0);
        }
        return iP;
    }

    public static int g(byte[] bArr, int i9, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a;
        if (i10 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i10 > bArr.length - iN) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i10 == 0) {
            dVar.c = ByteString.EMPTY;
            return iN;
        }
        dVar.c = ByteString.copyFrom(bArr, iN, i10);
        return iN + i10;
    }

    public static int h(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        int iN = N(bArr, i10, dVar);
        int i12 = dVar.f6814a;
        if (i12 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i12 > bArr.length - iN) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i12 == 0) {
            k0Var.add(ByteString.EMPTY);
        } else {
            k0Var.add(ByteString.copyFrom(bArr, iN, i12));
            iN += i12;
        }
        while (iN < i11) {
            int iN2 = N(bArr, iN, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iN = N(bArr, iN2, dVar);
            int i13 = dVar.f6814a;
            if (i13 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i13 > bArr.length - iN) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i13 == 0) {
                k0Var.add(ByteString.EMPTY);
            } else {
                k0Var.add(ByteString.copyFrom(bArr, iN, i13));
                iN += i13;
            }
        }
        return iN;
    }

    public static double i(int i9, byte[] bArr) {
        return Double.longBitsToDouble(m(i9, bArr));
    }

    public static int j(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        v vVar = (v) k0Var;
        vVar.h(i(i10, bArr));
        int i12 = i10 + 8;
        while (i12 < i11) {
            int iN = N(bArr, i12, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            vVar.h(Double.longBitsToDouble(m(iN, bArr)));
            i12 = iN + 8;
        }
        return i12;
    }

    public static int k(int i9, byte[] bArr) {
        return ((bArr[i9 + 3] & 255) << 24) | (bArr[i9] & 255) | ((bArr[i9 + 1] & 255) << 8) | ((bArr[i9 + 2] & 255) << 16);
    }

    public static int l(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        g0 g0Var = (g0) k0Var;
        g0Var.h(k(i10, bArr));
        int i12 = i10 + 4;
        while (i12 < i11) {
            int iN = N(bArr, i12, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            g0Var.h(k(iN, bArr));
            i12 = iN + 4;
        }
        return i12;
    }

    public static long m(int i9, byte[] bArr) {
        return ((((long) bArr[i9 + 7]) & 255) << 56) | (((long) bArr[i9]) & 255) | ((((long) bArr[i9 + 1]) & 255) << 8) | ((((long) bArr[i9 + 2]) & 255) << 16) | ((((long) bArr[i9 + 3]) & 255) << 24) | ((((long) bArr[i9 + 4]) & 255) << 32) | ((((long) bArr[i9 + 5]) & 255) << 40) | ((((long) bArr[i9 + 6]) & 255) << 48);
    }

    public static int n(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        r0 r0Var = (r0) k0Var;
        r0Var.h(m(i10, bArr));
        int i12 = i10 + 8;
        while (i12 < i11) {
            int iN = N(bArr, i12, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            r0Var.h(m(iN, bArr));
            i12 = iN + 8;
        }
        return i12;
    }

    public static float o(int i9, byte[] bArr) {
        return Float.intBitsToFloat(k(i9, bArr));
    }

    public static int p(int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        b0 b0Var = (b0) k0Var;
        b0Var.h(o(i10, bArr));
        int i12 = i10 + 4;
        while (i12 < i11) {
            int iN = N(bArr, i12, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            b0Var.h(Float.intBitsToFloat(k(iN, bArr)));
            i12 = iN + 4;
        }
        return i12;
    }

    public static int q(l1 l1Var, byte[] bArr, int i9, int i10, int i11, d dVar) {
        x0 x0Var = (x0) l1Var;
        Object objI = x0Var.i();
        int iD = x0Var.D(objI, bArr, i9, i10, i11, dVar);
        x0Var.d(objI);
        dVar.c = objI;
        return iD;
    }

    public static int r(l1 l1Var, int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) {
        int i12 = (i9 & (-8)) | 4;
        int iQ = q(l1Var, bArr, i10, i11, i12, dVar);
        k0Var.add(dVar.c);
        while (iQ < i11) {
            int iN = N(bArr, iQ, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iQ = q(l1Var, bArr, iN, i11, i12, dVar);
            k0Var.add(dVar.c);
        }
        return iQ;
    }

    public static int s(l1 l1Var, byte[] bArr, int i9, int i10, d dVar) throws InvalidProtocolBufferException {
        int iM = i9 + 1;
        int i11 = bArr[i9];
        if (i11 < 0) {
            iM = M(i11, bArr, iM, dVar);
            i11 = dVar.f6814a;
        }
        int i12 = iM;
        if (i11 < 0 || i11 > i10 - i12) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        Object objI = l1Var.i();
        int i13 = i11 + i12;
        l1Var.b(objI, bArr, i12, i13, dVar);
        l1Var.d(objI);
        dVar.c = objI;
        return i13;
    }

    public static int t(l1 l1Var, int i9, byte[] bArr, int i10, int i11, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        int iS = s(l1Var, bArr, i10, i11, dVar);
        k0Var.add(dVar.c);
        while (iS < i11) {
            int iN = N(bArr, iS, dVar);
            if (i9 != dVar.f6814a) {
                break;
            }
            iS = s(l1Var, bArr, iN, i11, dVar);
            k0Var.add(dVar.c);
        }
        return iS;
    }

    public static int u(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        e eVar = (e) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            iN = P(bArr, iN, dVar);
            eVar.h(dVar.f6815b != 0);
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int v(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        v vVar = (v) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            vVar.h(Double.longBitsToDouble(m(iN, bArr)));
            iN += 8;
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int w(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        g0 g0Var = (g0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            g0Var.h(k(iN, bArr));
            iN += 4;
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int x(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        r0 r0Var = (r0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            r0Var.h(m(iN, bArr));
            iN += 8;
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int y(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        b0 b0Var = (b0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            b0Var.h(Float.intBitsToFloat(k(iN, bArr)));
            iN += 4;
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int z(byte[] bArr, int i9, k0 k0Var, d dVar) throws InvalidProtocolBufferException {
        g0 g0Var = (g0) k0Var;
        int iN = N(bArr, i9, dVar);
        int i10 = dVar.f6814a + iN;
        while (iN < i10) {
            iN = N(bArr, iN, dVar);
            g0Var.h(r.b(dVar.f6814a));
        }
        if (iN == i10) {
            return iN;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x012c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x013d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0130 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:113:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:116:0x0179 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x004d A[LOOP:2: B:17:0x003f->B:21:0x004d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x007a  */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:55:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x0117  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120 A[LOOP:5: B:58:0x0115->B:62:0x0120, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x0132  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    /* JADX WARN: Code duplicated, block: B:89:0x0059 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x008f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x005d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0076 A[SYNTHETIC] */
    public final String K(int i9, byte[] bArr, int i10) {
        int i11;
        int i12;
        byte b4;
        int i13;
        byte b6;
        int i14;
        int i15;
        byte bF;
        int i16;
        byte bF2;
        switch (this.f6914a) {
            case 0:
                if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i9), Integer.valueOf(i10)));
                }
                int i17 = i9 + i10;
                char[] cArr = new char[i10];
                int i18 = 0;
                while (i9 < i17) {
                    byte b10 = bArr[i9];
                    if (!b(b10)) {
                        i11 = i18;
                        while (i9 < i17) {
                            i12 = i9 + 1;
                            b4 = bArr[i9];
                            if (b(b4)) {
                                i13 = i11 + 1;
                                cArr[i11] = (char) b4;
                                while (i12 < i17) {
                                    b6 = bArr[i12];
                                    if (b(b6)) {
                                        i12++;
                                        cArr[i13] = (char) b6;
                                        i13++;
                                    } else {
                                        i11 = i13;
                                        i9 = i12;
                                    }
                                }
                                i11 = i13;
                                i9 = i12;
                            } else if (b4 < -32) {
                                if (i12 < i17) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                i9 += 2;
                                c(b4, bArr[i12], cArr, i11);
                                i11++;
                            } else if (b4 < -16) {
                                if (i12 < i17 - 1) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                int i19 = i9 + 2;
                                i9 += 3;
                                d(b4, bArr[i12], bArr[i19], cArr, i11);
                                i11++;
                            } else {
                                if (i12 < i17 - 2) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                byte b11 = bArr[i12];
                                int i20 = i9 + 3;
                                byte b12 = bArr[i9 + 2];
                                i9 += 4;
                                a(b4, b11, b12, bArr[i20], cArr, i11);
                                i11 += 2;
                            }
                        }
                        return new String(cArr, 0, i11);
                    }
                    i9++;
                    cArr[i18] = (char) b10;
                    i18++;
                }
                i11 = i18;
                while (i9 < i17) {
                    i12 = i9 + 1;
                    b4 = bArr[i9];
                    if (b(b4)) {
                        i13 = i11 + 1;
                        cArr[i11] = (char) b4;
                        while (i12 < i17) {
                            b6 = bArr[i12];
                            if (b(b6)) {
                                i11 = i13;
                                i9 = i12;
                            } else {
                                i12++;
                                cArr[i13] = (char) b6;
                                i13++;
                            }
                        }
                        i11 = i13;
                        i9 = i12;
                    } else if (b4 < -32) {
                        if (i12 < i17) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        i9 += 2;
                        c(b4, bArr[i12], cArr, i11);
                        i11++;
                    } else if (b4 < -16) {
                        if (i12 < i17 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i110 = i9 + 2;
                        i9 += 3;
                        d(b4, bArr[i12], bArr[i110], cArr, i11);
                        i11++;
                    } else {
                        if (i12 < i17 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte b13 = bArr[i12];
                        int i21 = i9 + 3;
                        byte b14 = bArr[i9 + 2];
                        i9 += 4;
                        a(b4, b13, b14, bArr[i21], cArr, i11);
                        i11 += 2;
                    }
                }
                return new String(cArr, 0, i11);
            default:
                if ((i9 | i10 | ((bArr.length - i9) - i10)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i9), Integer.valueOf(i10)));
                }
                int i22 = i9 + i10;
                char[] cArr2 = new char[i10];
                int i23 = 0;
                while (i9 < i22) {
                    byte bF3 = x1.f(bArr, i9);
                    if (!b(bF3)) {
                        i14 = i23;
                        while (i9 < i22) {
                            i15 = i9 + 1;
                            bF = x1.f(bArr, i9);
                            if (b(bF)) {
                                i16 = i14 + 1;
                                cArr2[i14] = (char) bF;
                                while (i15 < i22) {
                                    bF2 = x1.f(bArr, i15);
                                    if (b(bF2)) {
                                        i15++;
                                        cArr2[i16] = (char) bF2;
                                        i16++;
                                    } else {
                                        i14 = i16;
                                        i9 = i15;
                                    }
                                }
                                i14 = i16;
                                i9 = i15;
                            } else if (bF < -32) {
                                if (i15 < i22) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                i9 += 2;
                                c(bF, x1.f(bArr, i15), cArr2, i14);
                                i14++;
                            } else if (bF < -16) {
                                if (i15 < i22 - 1) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                int i24 = i9 + 2;
                                i9 += 3;
                                d(bF, x1.f(bArr, i15), x1.f(bArr, i24), cArr2, i14);
                                i14++;
                            } else {
                                if (i15 < i22 - 2) {
                                    throw InvalidProtocolBufferException.invalidUtf8();
                                }
                                byte bF4 = x1.f(bArr, i15);
                                int i25 = i9 + 3;
                                byte bF5 = x1.f(bArr, i9 + 2);
                                i9 += 4;
                                a(bF, bF4, bF5, x1.f(bArr, i25), cArr2, i14);
                                i14 += 2;
                            }
                        }
                        return new String(cArr2, 0, i14);
                    }
                    i9++;
                    cArr2[i23] = (char) bF3;
                    i23++;
                }
                i14 = i23;
                while (i9 < i22) {
                    i15 = i9 + 1;
                    bF = x1.f(bArr, i9);
                    if (b(bF)) {
                        i16 = i14 + 1;
                        cArr2[i14] = (char) bF;
                        while (i15 < i22) {
                            bF2 = x1.f(bArr, i15);
                            if (b(bF2)) {
                                i14 = i16;
                                i9 = i15;
                            } else {
                                i15++;
                                cArr2[i16] = (char) bF2;
                                i16++;
                            }
                        }
                        i14 = i16;
                        i9 = i15;
                    } else if (bF < -32) {
                        if (i15 < i22) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        i9 += 2;
                        c(bF, x1.f(bArr, i15), cArr2, i14);
                        i14++;
                    } else if (bF < -16) {
                        if (i15 < i22 - 1) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        int i26 = i9 + 2;
                        i9 += 3;
                        d(bF, x1.f(bArr, i15), x1.f(bArr, i26), cArr2, i14);
                        i14++;
                    } else {
                        if (i15 < i22 - 2) {
                            throw InvalidProtocolBufferException.invalidUtf8();
                        }
                        byte bF6 = x1.f(bArr, i15);
                        int i27 = i9 + 3;
                        byte bF7 = x1.f(bArr, i9 + 2);
                        i9 += 4;
                        a(bF, bF6, bF7, x1.f(bArr, i27), cArr2, i14);
                        i14 += 2;
                    }
                }
                return new String(cArr2, 0, i14);
        }
    }

    public final int R(String str, byte[] bArr, int i9, int i10) {
        int i11;
        int i12;
        char cCharAt;
        long j2;
        String str2;
        String str3;
        int i13;
        long j3;
        char cCharAt2;
        switch (this.f6914a) {
            case 0:
                int length = str.length();
                int i14 = i10 + i9;
                int i15 = 0;
                while (i15 < length && (i12 = i15 + i9) < i14 && (cCharAt = str.charAt(i15)) < 128) {
                    bArr[i12] = (byte) cCharAt;
                    i15++;
                }
                if (i15 == length) {
                    return i9 + length;
                }
                int i16 = i9 + i15;
                while (i15 < length) {
                    char cCharAt3 = str.charAt(i15);
                    if (cCharAt3 < 128 && i16 < i14) {
                        bArr[i16] = (byte) cCharAt3;
                        i16++;
                    } else if (cCharAt3 < 2048 && i16 <= i14 - 2) {
                        int i17 = i16 + 1;
                        bArr[i16] = (byte) ((cCharAt3 >>> 6) | 960);
                        i16 += 2;
                        bArr[i17] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i16 > i14 - 3) {
                            if (i16 > i14 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i11 = i15 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i11)))) {
                                    throw new Utf8$UnpairedSurrogateException(i15, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i16);
                            }
                            int i18 = i15 + 1;
                            if (i18 != str.length()) {
                                char cCharAt4 = str.charAt(i18);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i19 = i16 + 3;
                                    bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i16 += 4;
                                    bArr[i19] = (byte) ((codePoint & 63) | 128);
                                    i15 = i18;
                                } else {
                                    i15 = i18;
                                }
                            }
                            throw new Utf8$UnpairedSurrogateException(i15 - 1, length);
                        }
                        bArr[i16] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i20 = i16 + 2;
                        bArr[i16 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i16 += 3;
                        bArr[i20] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i15++;
                }
                return i16;
            default:
                long j4 = i9;
                long j10 = ((long) i10) + j4;
                int length2 = str.length();
                String str4 = " at index ";
                String str5 = "Failed writing ";
                if (length2 > i10 || bArr.length - i10 < i9) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i9 + i10));
                }
                int i21 = 0;
                while (true) {
                    j2 = 1;
                    if (i21 < length2 && (cCharAt2 = str.charAt(i21)) < 128) {
                        x1.n(bArr, j4, (byte) cCharAt2);
                        i21++;
                        j4 = 1 + j4;
                    }
                }
                if (i21 != length2) {
                    while (i21 < length2) {
                        char cCharAt5 = str.charAt(i21);
                        if (cCharAt5 >= 128 || j4 >= j10) {
                            if (cCharAt5 >= 2048 || j4 > j10 - 2) {
                                str2 = str4;
                                str3 = str5;
                                if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j4 > j10 - 3) {
                                    if (j4 > j10 - 4) {
                                        if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i13 = i21 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i13)))) {
                                            throw new Utf8$UnpairedSurrogateException(i21, length2);
                                        }
                                        throw new ArrayIndexOutOfBoundsException(str3 + cCharAt5 + str2 + j4);
                                    }
                                    int i22 = i21 + 1;
                                    if (i22 != length2) {
                                        char cCharAt6 = str.charAt(i22);
                                        if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                            int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                            j3 = 1;
                                            x1.n(bArr, j4, (byte) ((codePoint2 >>> 18) | 240));
                                            x1.n(bArr, j4 + 1, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                            long j11 = j4 + 3;
                                            x1.n(bArr, j4 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                            j4 += 4;
                                            x1.n(bArr, j11, (byte) ((codePoint2 & 63) | 128));
                                            i21 = i22;
                                        } else {
                                            i21 = i22;
                                        }
                                    }
                                    throw new Utf8$UnpairedSurrogateException(i21 - 1, length2);
                                }
                                x1.n(bArr, j4, (byte) ((cCharAt5 >>> '\f') | 480));
                                long j12 = j4 + 2;
                                x1.n(bArr, j4 + 1, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                                j4 += 3;
                                x1.n(bArr, j12, (byte) ((cCharAt5 & '?') | 128));
                            } else {
                                str2 = str4;
                                str3 = str5;
                                long j13 = j4 + j2;
                                x1.n(bArr, j4, (byte) ((cCharAt5 >>> 6) | 960));
                                j4 += 2;
                                x1.n(bArr, j13, (byte) ((cCharAt5 & '?') | 128));
                            }
                            j3 = 1;
                        } else {
                            x1.n(bArr, j4, (byte) cCharAt5);
                            str2 = str4;
                            j3 = j2;
                            j4 += j2;
                            str3 = str5;
                        }
                        i21++;
                        str4 = str2;
                        str5 = str3;
                        j2 = j3;
                        j10 = j10;
                    }
                }
                return (int) j4;
        }
    }

    public boolean U(int i9, byte[] bArr, int i10) {
        return W(0, i9, bArr, i10) == 0;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0199  */
    /* JADX WARN: Code duplicated, block: B:113:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:126:0x0142 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0164 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x014b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0149 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x018f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x0161 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:143:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0126 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x0145  */
    /* JADX WARN: Code duplicated, block: B:86:0x014e  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152  */
    /* JADX WARN: Code duplicated, block: B:91:0x015d  */
    /* JADX WARN: Code duplicated, block: B:98:0x0171  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0067, code lost:
    
        if (r0.e(r3) > (-65)) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006b, code lost:
    
        r3 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0098, code lost:
    
        if (r0.e(r3) > (-65)) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00df, code lost:
    
        if (r0.e(r3) > (-65)) goto L92;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int V(int r23, int r24, int r25, java.nio.ByteBuffer r26) {
        /*
            Method dump skipped, instruction units count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.y1.V(int, int, int, java.nio.ByteBuffer):int");
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013c  */
    /* JADX WARN: Code duplicated, block: B:103:0x0145  */
    /* JADX WARN: Code duplicated, block: B:105:0x014d  */
    /* JADX WARN: Code duplicated, block: B:203:0x00e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x00ef A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0102  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:87:0x010e  */
    /* JADX WARN: Code duplicated, block: B:96:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0132  */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x01c9, code lost:
    
        if (r23[r0] > (-65)) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x020c, code lost:
    
        if (r23[r0] > (-65)) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.x1.f(r23, r5) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003e, code lost:
    
        r5 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006f, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.x1.f(r23, r5) > (-65)) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b5, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.x1.f(r23, r5) > (-65)) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int W(int r21, int r22, byte[] r23, int r24) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.y1.W(int, int, byte[], int):int");
    }
}
