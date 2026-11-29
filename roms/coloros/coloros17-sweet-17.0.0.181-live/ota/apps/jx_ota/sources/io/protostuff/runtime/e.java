package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class e extends c {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f10055e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final io.protostuff.s f10056f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n0 n0Var, s0 s0Var, boolean z10, int i9) {
        super(n0Var, s0Var);
        this.d = i9;
        switch (i9) {
            case 1:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            case 2:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            case 3:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            case 4:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            case 5:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            case 6:
                super(n0Var, s0Var);
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
            default:
                this.f10056f = new io.protostuff.j(this, this);
                this.f10055e = z10;
                break;
        }
    }

    @Override // io.protostuff.runtime.t0
    public final io.protostuff.s c() {
        switch (this.d) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
        }
        return (io.protostuff.j) this.f10056f;
    }

    @Override // io.protostuff.q
    public void f(io.protostuff.p pVar, Object obj) throws IOException {
        switch (this.d) {
            case 0:
                k(pVar, obj, this.f10055e);
                break;
            case 1:
                k(pVar, obj, this.f10055e);
                break;
            case 2:
                k(pVar, obj, this.f10055e);
                break;
            case 3:
                k(pVar, obj, this.f10055e);
                break;
            case 4:
                k(pVar, obj, this.f10055e);
                break;
            case 5:
                k(pVar, obj, this.f10055e);
                break;
            default:
                k(pVar, obj, this.f10055e);
                break;
        }
    }

    @Override // io.protostuff.runtime.c
    public Object g(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        switch (this.d) {
            case 0:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL = bVar.l();
                return this.f10055e ? i(bVar, iL) : h(bVar, iL);
            case 1:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL2 = bVar.l();
                return this.f10055e ? i(bVar, iL2) : h(bVar, iL2);
            case 2:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL3 = bVar.l();
                return this.f10055e ? i(bVar, iL3) : h(bVar, iL3);
            case 3:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL4 = bVar.l();
                return this.f10055e ? i(bVar, iL4) : h(bVar, iL4);
            case 4:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL5 = bVar.l();
                return this.f10055e ? i(bVar, iL5) : h(bVar, iL5);
            case 5:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL6 = bVar.l();
                return this.f10055e ? i(bVar, iL6) : h(bVar, iL6);
            default:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL7 = bVar.l();
                return this.f10055e ? i(bVar, iL7) : h(bVar, iL7);
        }
    }

    public final Object h(io.protostuff.b bVar, int i9) throws ProtostuffException {
        switch (this.d) {
            case 0:
                Boolean[] boolArr = new Boolean[i9];
                int iR = 0;
                while (iR < i9) {
                    int i10 = bVar.i();
                    if (i10 == 2) {
                        boolArr[iR] = Boolean.valueOf(bVar.e());
                        iR++;
                    } else {
                        if (i10 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return boolArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 1:
                Character[] chArr = new Character[i9];
                int iR2 = 0;
                while (iR2 < i9) {
                    int i11 = bVar.i();
                    if (i11 == 2) {
                        chArr[iR2] = Character.valueOf((char) bVar.r());
                        iR2++;
                    } else {
                        if (i11 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR2 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return chArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 2:
                Double[] dArr = new Double[i9];
                int iR3 = 0;
                while (iR3 < i9) {
                    int i12 = bVar.i();
                    if (i12 == 2) {
                        dArr[iR3] = Double.valueOf(bVar.h());
                        iR3++;
                    } else {
                        if (i12 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR3 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return dArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 3:
                Float[] fArr = new Float[i9];
                int iR4 = 0;
                while (iR4 < i9) {
                    int i13 = bVar.i();
                    if (i13 == 2) {
                        fArr[iR4] = Float.valueOf(bVar.k());
                        iR4++;
                    } else {
                        if (i13 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR4 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return fArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 4:
                Integer[] numArr = new Integer[i9];
                int iR5 = 0;
                while (iR5 < i9) {
                    int i14 = bVar.i();
                    if (i14 == 2) {
                        numArr[iR5] = Integer.valueOf(bVar.l());
                        iR5++;
                    } else {
                        if (i14 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR5 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return numArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 5:
                Long[] lArr = new Long[i9];
                int iR6 = 0;
                while (iR6 < i9) {
                    int i15 = bVar.i();
                    if (i15 == 2) {
                        lArr[iR6] = Long.valueOf(bVar.m());
                        iR6++;
                    } else {
                        if (i15 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR6 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return lArr;
                }
                throw new ProtostuffException("Corrupt input.");
            default:
                Short[] shArr = new Short[i9];
                int iR7 = 0;
                while (iR7 < i9) {
                    int i16 = bVar.i();
                    if (i16 == 2) {
                        shArr[iR7] = Short.valueOf((short) bVar.r());
                        iR7++;
                    } else {
                        if (i16 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR7 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return shArr;
                }
                throw new ProtostuffException("Corrupt input.");
        }
    }

    public final Object i(io.protostuff.b bVar, int i9) throws ProtostuffException {
        switch (this.d) {
            case 0:
                boolean[] zArr = new boolean[i9];
                for (int i10 = 0; i10 < i9; i10++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    zArr[i10] = bVar.e();
                }
                if (bVar.i() == 0) {
                    return zArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 1:
                char[] cArr = new char[i9];
                for (int i11 = 0; i11 < i9; i11++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    cArr[i11] = (char) bVar.r();
                }
                if (bVar.i() == 0) {
                    return cArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 2:
                double[] dArr = new double[i9];
                for (int i12 = 0; i12 < i9; i12++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    dArr[i12] = bVar.h();
                }
                if (bVar.i() == 0) {
                    return dArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 3:
                float[] fArr = new float[i9];
                for (int i13 = 0; i13 < i9; i13++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    fArr[i13] = bVar.k();
                }
                if (bVar.i() == 0) {
                    return fArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 4:
                int[] iArr = new int[i9];
                for (int i14 = 0; i14 < i9; i14++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    iArr[i14] = bVar.l();
                }
                if (bVar.i() == 0) {
                    return iArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 5:
                long[] jArr = new long[i9];
                for (int i15 = 0; i15 < i9; i15++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    jArr[i15] = bVar.m();
                }
                if (bVar.i() == 0) {
                    return jArr;
                }
                throw new ProtostuffException("Corrupt input.");
            default:
                short[] sArr = new short[i9];
                for (int i16 = 0; i16 < i9; i16++) {
                    if (2 != bVar.i()) {
                        throw new ProtostuffException("Corrupt input.");
                    }
                    sArr[i16] = (short) bVar.r();
                }
                if (bVar.i() == 0) {
                    return sArr;
                }
                throw new ProtostuffException("Corrupt input.");
        }
    }

    public void j(io.protostuff.p pVar, int i9, boolean z10) {
        switch (this.d) {
            case 0:
                pVar.g(1, i9);
                break;
            case 1:
                pVar.g(1, i9);
                break;
            case 2:
                pVar.g(1, i9);
                break;
            case 3:
                pVar.g(1, i9);
                break;
            case 4:
                pVar.g(1, i9);
                break;
            case 5:
                pVar.g(1, i9);
                break;
            default:
                pVar.g(1, i9);
                break;
        }
    }

    public final void k(io.protostuff.p pVar, Object obj, boolean z10) throws IOException {
        switch (this.d) {
            case 0:
                if (z10) {
                    boolean[] zArr = (boolean[]) obj;
                    j(pVar, zArr.length, true);
                    for (boolean z11 : zArr) {
                        pVar.a(2, z11);
                    }
                } else {
                    Boolean[] boolArr = (Boolean[]) obj;
                    j(pVar, boolArr.length, false);
                    int i9 = 0;
                    for (Boolean bool : boolArr) {
                        if (bool != null) {
                            if (i9 != 0) {
                                pVar.k(3, i9);
                                i9 = 0;
                            }
                            pVar.a(2, bool.booleanValue());
                        } else if (this.c) {
                            i9++;
                        }
                    }
                    if (i9 != 0) {
                        pVar.k(3, i9);
                    }
                }
                break;
            case 1:
                if (z10) {
                    char[] cArr = (char[]) obj;
                    j(pVar, cArr.length, true);
                    for (char c : cArr) {
                        pVar.k(2, c);
                    }
                } else {
                    Character[] chArr = (Character[]) obj;
                    j(pVar, chArr.length, false);
                    int i10 = 0;
                    for (Character ch2 : chArr) {
                        if (ch2 != null) {
                            if (i10 != 0) {
                                pVar.k(3, i10);
                                i10 = 0;
                            }
                            pVar.k(2, ch2.charValue());
                        } else if (this.c) {
                            i10++;
                        }
                    }
                    if (i10 != 0) {
                        pVar.k(3, i10);
                    }
                }
                break;
            case 2:
                if (z10) {
                    double[] dArr = (double[]) obj;
                    j(pVar, dArr.length, true);
                    for (double d : dArr) {
                        pVar.d(2, d);
                    }
                } else {
                    Double[] dArr2 = (Double[]) obj;
                    j(pVar, dArr2.length, false);
                    int i11 = 0;
                    for (Double d10 : dArr2) {
                        if (d10 != null) {
                            if (i11 != 0) {
                                pVar.k(3, i11);
                                i11 = 0;
                            }
                            pVar.d(2, d10.doubleValue());
                        } else if (this.c) {
                            i11++;
                        }
                    }
                    if (i11 != 0) {
                        pVar.k(3, i11);
                    }
                }
                break;
            case 3:
                if (z10) {
                    float[] fArr = (float[]) obj;
                    j(pVar, fArr.length, true);
                    for (float f3 : fArr) {
                        pVar.f(f3, 2);
                    }
                } else {
                    Float[] fArr2 = (Float[]) obj;
                    j(pVar, fArr2.length, false);
                    int i12 = 0;
                    for (Float f10 : fArr2) {
                        if (f10 != null) {
                            if (i12 != 0) {
                                pVar.k(3, i12);
                                i12 = 0;
                            }
                            pVar.f(f10.floatValue(), 2);
                        } else if (this.c) {
                            i12++;
                        }
                    }
                    if (i12 != 0) {
                        pVar.k(3, i12);
                    }
                }
                break;
            case 4:
                if (z10) {
                    int[] iArr = (int[]) obj;
                    j(pVar, iArr.length, true);
                    for (int i13 : iArr) {
                        pVar.g(2, i13);
                    }
                } else {
                    Integer[] numArr = (Integer[]) obj;
                    j(pVar, numArr.length, false);
                    int i14 = 0;
                    for (Integer num : numArr) {
                        if (num != null) {
                            if (i14 != 0) {
                                pVar.k(3, i14);
                                i14 = 0;
                            }
                            pVar.g(2, num.intValue());
                        } else if (this.c) {
                            i14++;
                        }
                    }
                    if (i14 != 0) {
                        pVar.k(3, i14);
                    }
                }
                break;
            case 5:
                if (z10) {
                    long[] jArr = (long[]) obj;
                    j(pVar, jArr.length, true);
                    for (long j2 : jArr) {
                        pVar.h(2, j2);
                    }
                } else {
                    Long[] lArr = (Long[]) obj;
                    j(pVar, lArr.length, false);
                    int i15 = 0;
                    for (Long l4 : lArr) {
                        if (l4 != null) {
                            if (i15 != 0) {
                                pVar.k(3, i15);
                                i15 = 0;
                            }
                            pVar.h(2, l4.longValue());
                        } else if (this.c) {
                            i15++;
                        }
                    }
                    if (i15 != 0) {
                        pVar.k(3, i15);
                    }
                }
                break;
            default:
                if (z10) {
                    short[] sArr = (short[]) obj;
                    j(pVar, sArr.length, true);
                    for (short s3 : sArr) {
                        pVar.k(2, s3);
                    }
                } else {
                    Short[] shArr = (Short[]) obj;
                    j(pVar, shArr.length, false);
                    int i16 = 0;
                    for (Short sh : shArr) {
                        if (sh != null) {
                            if (i16 != 0) {
                                pVar.k(3, i16);
                                i16 = 0;
                            }
                            pVar.k(2, sh.shortValue());
                        } else if (this.c) {
                            i16++;
                        }
                    }
                    if (i16 != 0) {
                        pVar.k(3, i16);
                    }
                }
                break;
        }
    }
}
