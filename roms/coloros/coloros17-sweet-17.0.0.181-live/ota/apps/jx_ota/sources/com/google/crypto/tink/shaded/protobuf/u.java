package com.google.crypto.tink.shaded.protobuf;

import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f6882b = new c0(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f6883a;

    public u(t tVar) {
        l0.a(tVar, "output");
        this.f6883a = tVar;
        tVar.f6880a = this;
    }

    public void a(ByteString byteString) {
        i1 i1Var;
        if (!byteString.isBalanced()) {
            if (!(byteString instanceof RopeByteString)) {
                throw new IllegalArgumentException("Has a new type of ByteString been created? Found " + byteString.getClass());
            }
            RopeByteString ropeByteString = (RopeByteString) byteString;
            a(ropeByteString.left);
            a(ropeByteString.right);
            return;
        }
        int iBinarySearch = Arrays.binarySearch(RopeByteString.minLengthByDepth, byteString.size());
        if (iBinarySearch < 0) {
            iBinarySearch = (-(iBinarySearch + 1)) - 1;
        }
        int iMinLength = RopeByteString.minLength(iBinarySearch + 1);
        ArrayDeque arrayDeque = (ArrayDeque) this.f6883a;
        if (arrayDeque.isEmpty() || ((ByteString) arrayDeque.peek()).size() >= iMinLength) {
            arrayDeque.push(byteString);
            return;
        }
        int iMinLength2 = RopeByteString.minLength(iBinarySearch);
        ByteString ropeByteString2 = (ByteString) arrayDeque.pop();
        while (true) {
            i1Var = null;
            if (arrayDeque.isEmpty() || ((ByteString) arrayDeque.peek()).size() >= iMinLength2) {
                break;
            } else {
                ropeByteString2 = new RopeByteString((ByteString) arrayDeque.pop(), ropeByteString2, i1Var);
            }
        }
        RopeByteString ropeByteString3 = new RopeByteString(ropeByteString2, byteString, i1Var);
        while (!arrayDeque.isEmpty()) {
            int iBinarySearch2 = Arrays.binarySearch(RopeByteString.minLengthByDepth, ropeByteString3.size());
            if (iBinarySearch2 < 0) {
                iBinarySearch2 = (-(iBinarySearch2 + 1)) - 1;
            }
            if (((ByteString) arrayDeque.peek()).size() >= RopeByteString.minLength(iBinarySearch2 + 1)) {
                break;
            } else {
                ropeByteString3 = new RopeByteString((ByteString) arrayDeque.pop(), ropeByteString3, i1Var);
            }
        }
        arrayDeque.push(ropeByteString3);
    }

    public void b(int i9, boolean z10) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 0);
        tVar.x(z10 ? (byte) 1 : (byte) 0);
    }

    public void c(int i9, ByteString byteString) {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 2);
        tVar.F(byteString.size());
        byteString.writeTo(tVar);
    }

    public void d(int i9, double d) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.getClass();
        tVar.B(i9, Double.doubleToRawLongBits(d));
    }

    public void e(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 0);
        tVar.D(i10);
    }

    public void f(int i9, int i10) {
        ((t) this.f6883a).z(i9, i10);
    }

    public void g(int i9, long j2) {
        ((t) this.f6883a).B(i9, j2);
    }

    public void h(float f3, int i9) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.getClass();
        tVar.z(i9, Float.floatToRawIntBits(f3));
    }

    public void i(int i9, Object obj, l1 l1Var) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 3);
        l1Var.h((w0) obj, tVar.f6880a);
        tVar.E(i9, 4);
    }

    public void j(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 0);
        tVar.D(i10);
    }

    public void k(int i9, long j2) {
        ((t) this.f6883a).G(i9, j2);
    }

    public void l(int i9, Object obj, l1 l1Var) throws CodedOutputStream$OutOfSpaceException {
        w0 w0Var = (w0) obj;
        t tVar = (t) this.f6883a;
        tVar.E(i9, 2);
        a aVar = (a) w0Var;
        aVar.getClass();
        f0 f0Var = (f0) aVar;
        int iE = f0Var.memoizedSerializedSize;
        if (iE == -1) {
            iE = l1Var.e(aVar);
            f0Var.memoizedSerializedSize = iE;
        }
        tVar.F(iE);
        l1Var.h(w0Var, tVar.f6880a);
    }

    public void m(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        ((t) this.f6883a).z(i9, i10);
    }

    public void n(int i9, long j2) throws CodedOutputStream$OutOfSpaceException {
        ((t) this.f6883a).B(i9, j2);
    }

    public void o(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 0);
        tVar.F((i10 >> 31) ^ (i10 << 1));
    }

    public void p(int i9, long j2) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.G(i9, (j2 >> 63) ^ (j2 << 1));
    }

    public void q(int i9, int i10) throws CodedOutputStream$OutOfSpaceException {
        t tVar = (t) this.f6883a;
        tVar.E(i9, 0);
        tVar.F(i10);
    }

    public void r(int i9, long j2) throws CodedOutputStream$OutOfSpaceException {
        ((t) this.f6883a).G(i9, j2);
    }

    public u(int i9) {
        v0 v0Var;
        switch (i9) {
            case 2:
                this.f6883a = new ArrayDeque();
                break;
            default:
                c0 c0Var = c0.f6812b;
                try {
                    v0Var = (v0) Class.forName("com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
                } catch (Exception unused) {
                    v0Var = f6882b;
                }
                s0 s0Var = new s0();
                s0Var.f6876a = new v0[]{c0Var, v0Var};
                Charset charset = l0.f6837a;
                this.f6883a = s0Var;
                break;
        }
    }
}
