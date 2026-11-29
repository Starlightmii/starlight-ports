package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class m1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f6842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final n1 f6843b;
    public static final n1 c;
    public static final p1 d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f6842a = cls;
        f6843b = A(false);
        c = A(true);
        d = new p1();
    }

    public static n1 A(boolean z10) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls == null) {
            return null;
        }
        try {
            return (n1) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z10));
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static void B(n1 n1Var, f0 f0Var, f0 f0Var2) {
        ((p1) n1Var).getClass();
        o1 o1Var = f0Var.unknownFields;
        o1 o1Var2 = f0Var2.unknownFields;
        if (!o1Var2.equals(o1.f6852f)) {
            int i9 = o1Var.f6853a + o1Var2.f6853a;
            int[] iArrCopyOf = Arrays.copyOf(o1Var.f6854b, i9);
            System.arraycopy(o1Var2.f6854b, 0, iArrCopyOf, o1Var.f6853a, o1Var2.f6853a);
            Object[] objArrCopyOf = Arrays.copyOf(o1Var.c, i9);
            System.arraycopy(o1Var2.c, 0, objArrCopyOf, o1Var.f6853a, o1Var2.f6853a);
            o1Var = new o1(i9, iArrCopyOf, objArrCopyOf, true);
        }
        f0Var.unknownFields = o1Var;
    }

    public static boolean C(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    public static Object D(int i9, int i10, Object obj, n1 n1Var) {
        if (obj == null) {
            ((p1) n1Var).getClass();
            obj = o1.b();
        }
        ((p1) n1Var).getClass();
        ((o1) obj).c(i9 << 3, Long.valueOf(i10));
        return obj;
    }

    public static void E(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                boolean zBooleanValue = ((Boolean) list.get(i10)).booleanValue();
                tVar.E(i9, 0);
                tVar.x(zBooleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Boolean) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11++;
        }
        tVar.F(i11);
        for (int i13 = 0; i13 < list.size(); i13++) {
            tVar.x(((Boolean) list.get(i13)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void F(int i9, List list, u uVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        uVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            ByteString byteString = (ByteString) list.get(i10);
            t tVar = (t) uVar.f6883a;
            tVar.E(i9, 2);
            tVar.F(byteString.size());
            byteString.writeTo(tVar);
        }
    }

    public static void G(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                double dDoubleValue = ((Double) list.get(i10)).doubleValue();
                tVar.getClass();
                tVar.B(i9, Double.doubleToRawLongBits(dDoubleValue));
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Double) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 8;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.C(Double.doubleToRawLongBits(((Double) list.get(i10)).doubleValue()));
            i10++;
        }
    }

    public static void H(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                tVar.E(i9, 0);
                tVar.D(iIntValue);
            }
            return;
        }
        tVar.E(i9, 2);
        int iK = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iK += t.k(((Integer) list.get(i11)).intValue());
        }
        tVar.F(iK);
        for (int i12 = 0; i12 < list.size(); i12++) {
            tVar.D(((Integer) list.get(i12)).intValue());
        }
    }

    public static void I(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.z(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 4;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.A(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void J(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.B(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 8;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.C(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void K(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                float fFloatValue = ((Float) list.get(i10)).floatValue();
                tVar.getClass();
                tVar.z(i9, Float.floatToRawIntBits(fFloatValue));
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Float) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 4;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.A(Float.floatToRawIntBits(((Float) list.get(i10)).floatValue()));
            i10++;
        }
    }

    public static void L(int i9, List list, u uVar, l1 l1Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        uVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            uVar.i(i9, list.get(i10), l1Var);
        }
    }

    public static void M(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                tVar.E(i9, 0);
                tVar.D(iIntValue);
            }
            return;
        }
        tVar.E(i9, 2);
        int iK = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iK += t.k(((Integer) list.get(i11)).intValue());
        }
        tVar.F(iK);
        for (int i12 = 0; i12 < list.size(); i12++) {
            tVar.D(((Integer) list.get(i12)).intValue());
        }
    }

    public static void N(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.G(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += t.w(((Long) list.get(i11)).longValue());
        }
        tVar.F(iW);
        while (i10 < list.size()) {
            tVar.H(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void O(int i9, List list, u uVar, l1 l1Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        uVar.getClass();
        for (int i10 = 0; i10 < list.size(); i10++) {
            uVar.l(i9, list.get(i10), l1Var);
        }
    }

    public static void P(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.z(i9, ((Integer) list.get(i10)).intValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Integer) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 4;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.A(((Integer) list.get(i10)).intValue());
            i10++;
        }
    }

    public static void Q(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.B(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int i11 = 0;
        for (int i12 = 0; i12 < list.size(); i12++) {
            ((Long) list.get(i12)).getClass();
            Logger logger = t.f6878e;
            i11 += 8;
        }
        tVar.F(i11);
        while (i10 < list.size()) {
            tVar.C(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static void R(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                tVar.E(i9, 0);
                tVar.F((iIntValue >> 31) ^ (iIntValue << 1));
            }
            return;
        }
        tVar.E(i9, 2);
        int iU = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            int iIntValue2 = ((Integer) list.get(i11)).intValue();
            iU += t.u((iIntValue2 >> 31) ^ (iIntValue2 << 1));
        }
        tVar.F(iU);
        for (int i12 = 0; i12 < list.size(); i12++) {
            int iIntValue3 = ((Integer) list.get(i12)).intValue();
            tVar.F((iIntValue3 >> 31) ^ (iIntValue3 << 1));
        }
    }

    public static void S(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                long jLongValue = ((Long) list.get(i10)).longValue();
                tVar.G(i9, (jLongValue >> 63) ^ (jLongValue << 1));
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            long jLongValue2 = ((Long) list.get(i11)).longValue();
            iW += t.w((jLongValue2 >> 63) ^ (jLongValue2 << 1));
        }
        tVar.F(iW);
        while (i10 < list.size()) {
            long jLongValue3 = ((Long) list.get(i10)).longValue();
            tVar.H((jLongValue3 >> 63) ^ (jLongValue3 << 1));
            i10++;
        }
    }

    public static void T(int i9, List list, u uVar) {
        if (list == null || list.isEmpty()) {
            return;
        }
        uVar.getClass();
        boolean z10 = list instanceof n0;
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                String str = (String) list.get(i10);
                tVar.E(i9, 2);
                int i11 = tVar.d;
                try {
                    int iU = t.u(str.length() * 3);
                    int iU2 = t.u(str.length());
                    byte[] bArr = tVar.f6881b;
                    int i12 = tVar.c;
                    if (iU2 == iU) {
                        int i13 = i11 + iU2;
                        tVar.d = i13;
                        int iR = z1.f6917a.R(str, bArr, i13, i12 - i13);
                        tVar.d = i11;
                        tVar.F((iR - i11) - iU2);
                        tVar.d = iR;
                    } else {
                        tVar.F(z1.c(str));
                        int i14 = tVar.d;
                        tVar.d = z1.f6917a.R(str, bArr, i14, i12 - i14);
                    }
                } catch (Utf8$UnpairedSurrogateException e3) {
                    tVar.d = i11;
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
            return;
        }
        n0 n0Var = (n0) list;
        for (int i15 = 0; i15 < list.size(); i15++) {
            Object objF = n0Var.f(i15);
            if (objF instanceof String) {
                String str2 = (String) objF;
                tVar.E(i9, 2);
                int i16 = tVar.d;
                try {
                    int iU3 = t.u(str2.length() * 3);
                    int iU4 = t.u(str2.length());
                    byte[] bArr2 = tVar.f6881b;
                    int i17 = tVar.c;
                    if (iU4 == iU3) {
                        int i18 = i16 + iU4;
                        tVar.d = i18;
                        int iR2 = z1.f6917a.R(str2, bArr2, i18, i17 - i18);
                        tVar.d = i16;
                        tVar.F((iR2 - i16) - iU4);
                        tVar.d = iR2;
                    } else {
                        tVar.F(z1.c(str2));
                        int i19 = tVar.d;
                        tVar.d = z1.f6917a.R(str2, bArr2, i19, i17 - i19);
                    }
                } catch (Utf8$UnpairedSurrogateException e13) {
                    tVar.d = i16;
                    t.f6878e.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e13);
                    byte[] bytes2 = str2.getBytes(l0.f6837a);
                    try {
                        tVar.F(bytes2.length);
                        tVar.y(bytes2, 0, bytes2.length);
                    } catch (CodedOutputStream$OutOfSpaceException e14) {
                        throw e14;
                    } catch (IndexOutOfBoundsException e15) {
                        throw new CodedOutputStream$OutOfSpaceException(e15);
                    }
                } catch (IndexOutOfBoundsException e16) {
                    throw new CodedOutputStream$OutOfSpaceException(e16);
                }
            } else {
                ByteString byteString = (ByteString) objF;
                tVar.E(i9, 2);
                tVar.F(byteString.size());
                byteString.writeTo(tVar);
            }
        }
    }

    public static void U(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        if (!z10) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                int iIntValue = ((Integer) list.get(i10)).intValue();
                tVar.E(i9, 0);
                tVar.F(iIntValue);
            }
            return;
        }
        tVar.E(i9, 2);
        int iU = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iU += t.u(((Integer) list.get(i11)).intValue());
        }
        tVar.F(iU);
        for (int i12 = 0; i12 < list.size(); i12++) {
            tVar.F(((Integer) list.get(i12)).intValue());
        }
    }

    public static void V(int i9, List list, u uVar, boolean z10) {
        if (list == null || list.isEmpty()) {
            return;
        }
        t tVar = (t) uVar.f6883a;
        int i10 = 0;
        if (!z10) {
            while (i10 < list.size()) {
                tVar.G(i9, ((Long) list.get(i10)).longValue());
                i10++;
            }
            return;
        }
        tVar.E(i9, 2);
        int iW = 0;
        for (int i11 = 0; i11 < list.size(); i11++) {
            iW += t.w(((Long) list.get(i11)).longValue());
        }
        tVar.F(iW);
        while (i10 < list.size()) {
            tVar.H(((Long) list.get(i10)).longValue());
            i10++;
        }
    }

    public static int a(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t.a(i9) * size;
    }

    public static int b(List list) {
        return list.size();
    }

    public static int c(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = t.s(i9) * size;
        for (int i10 = 0; i10 < list.size(); i10++) {
            iS += t.c((ByteString) list.get(i10));
        }
        return iS;
    }

    public static int d(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + e(list);
    }

    public static int e(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            g0 g0Var = (g0) list;
            if (size <= 0) {
                return 0;
            }
            g0Var.i(0);
            throw null;
        }
        int iK = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iK += t.k(((Integer) list.get(i9)).intValue());
        }
        return iK;
    }

    public static int f(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t.f(i9) * size;
    }

    public static int g(List list) {
        return list.size() * 4;
    }

    public static int h(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return t.g(i9) * size;
    }

    public static int i(List list) {
        return list.size() * 8;
    }

    public static int j(int i9, List list, l1 l1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            i10 += t.i(i9, (w0) list.get(i11), l1Var);
        }
        return i10;
    }

    public static int k(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + l(list);
    }

    public static int l(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            g0 g0Var = (g0) list;
            if (size <= 0) {
                return 0;
            }
            g0Var.i(0);
            throw null;
        }
        int iK = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iK += t.k(((Integer) list.get(i9)).intValue());
        }
        return iK;
    }

    public static int m(int i9, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (t.s(i9) * list.size()) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof r0) {
            r0 r0Var = (r0) list;
            if (size <= 0) {
                return 0;
            }
            r0Var.i(0);
            throw null;
        }
        int iW = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iW += t.w(((Long) list.get(i9)).longValue());
        }
        return iW;
    }

    public static int o(int i9, Object obj, l1 l1Var) {
        int iS = t.s(i9);
        a aVar = (a) ((w0) obj);
        aVar.getClass();
        f0 f0Var = (f0) aVar;
        int iE = f0Var.memoizedSerializedSize;
        if (iE == -1) {
            iE = l1Var.e(aVar);
            f0Var.memoizedSerializedSize = iE;
        }
        return t.u(iE) + iE + iS;
    }

    public static int p(int i9, List list, l1 l1Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int iS = t.s(i9) * size;
        for (int i10 = 0; i10 < size; i10++) {
            a aVar = (a) ((w0) list.get(i10));
            aVar.getClass();
            f0 f0Var = (f0) aVar;
            int iE = f0Var.memoizedSerializedSize;
            if (iE == -1) {
                iE = l1Var.e(aVar);
                f0Var.memoizedSerializedSize = iE;
            }
            iS += t.u(iE) + iE;
        }
        return iS;
    }

    public static int q(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + r(list);
    }

    public static int r(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            g0 g0Var = (g0) list;
            if (size <= 0) {
                return 0;
            }
            g0Var.i(0);
            throw null;
        }
        int iU = 0;
        for (int i9 = 0; i9 < size; i9++) {
            int iIntValue = ((Integer) list.get(i9)).intValue();
            iU += t.u((iIntValue >> 31) ^ (iIntValue << 1));
        }
        return iU;
    }

    public static int s(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + t(list);
    }

    public static int t(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof r0) {
            r0 r0Var = (r0) list;
            if (size <= 0) {
                return 0;
            }
            r0Var.i(0);
            throw null;
        }
        int iW = 0;
        for (int i9 = 0; i9 < size; i9++) {
            long jLongValue = ((Long) list.get(i9)).longValue();
            iW += t.w((jLongValue >> 63) ^ (jLongValue << 1));
        }
        return iW;
    }

    public static int u(int i9, List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        int iS = t.s(i9) * size;
        if (list instanceof n0) {
            n0 n0Var = (n0) list;
            while (i10 < size) {
                Object objF = n0Var.f(i10);
                iS = (objF instanceof ByteString ? t.c((ByteString) objF) : t.r((String) objF)) + iS;
                i10++;
            }
        } else {
            while (i10 < size) {
                Object obj = list.get(i10);
                iS = (obj instanceof ByteString ? t.c((ByteString) obj) : t.r((String) obj)) + iS;
                i10++;
            }
        }
        return iS;
    }

    public static int v(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + w(list);
    }

    public static int w(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof g0) {
            g0 g0Var = (g0) list;
            if (size <= 0) {
                return 0;
            }
            g0Var.i(0);
            throw null;
        }
        int iU = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iU += t.u(((Integer) list.get(i9)).intValue());
        }
        return iU;
    }

    public static int x(int i9, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (t.s(i9) * size) + y(list);
    }

    public static int y(List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        if (list instanceof r0) {
            r0 r0Var = (r0) list;
            if (size <= 0) {
                return 0;
            }
            r0Var.i(0);
            throw null;
        }
        int iW = 0;
        for (int i9 = 0; i9 < size; i9++) {
            iW += t.w(((Long) list.get(i9)).longValue());
        }
        return iW;
    }

    public static Object z(int i9, List list, j0 j0Var, Object obj, n1 n1Var) {
        if (j0Var == null) {
            return obj;
        }
        if (list instanceof RandomAccess) {
            int size = list.size();
            int i10 = 0;
            for (int i11 = 0; i11 < size; i11++) {
                Integer num = (Integer) list.get(i11);
                int iIntValue = num.intValue();
                if (j0Var.a(iIntValue)) {
                    if (i11 != i10) {
                        list.set(i10, num);
                    }
                    i10++;
                } else {
                    obj = D(i9, iIntValue, obj, n1Var);
                }
            }
            if (i10 != size) {
                list.subList(i10, size).clear();
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Integer) it.next()).intValue();
                if (!j0Var.a(iIntValue2)) {
                    obj = D(i9, iIntValue2, obj, n1Var);
                    it.remove();
                }
            }
        }
        return obj;
    }
}
