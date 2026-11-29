package io.protostuff.runtime;

import io.protostuff.ProtostuffException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public class d extends c {
    public final /* synthetic */ int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final io.protostuff.s f10052e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(n0 n0Var, s0 s0Var, int i9) {
        super(n0Var, s0Var);
        this.d = i9;
        switch (i9) {
            case 1:
                super(n0Var, s0Var);
                this.f10052e = new io.protostuff.j(this, this);
                break;
            case 2:
                super(n0Var, s0Var);
                this.f10052e = new io.protostuff.j(this, this);
                break;
            case 3:
                super(n0Var, s0Var);
                this.f10052e = new io.protostuff.j(this, this);
                break;
            case 4:
                super(n0Var, s0Var);
                this.f10052e = new io.protostuff.j(this, this);
                break;
            case 5:
                super(n0Var, s0Var);
                this.f10052e = new io.protostuff.j(this, this);
                break;
            default:
                this.f10052e = new io.protostuff.j(this, this);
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
        }
        return (io.protostuff.j) this.f10052e;
    }

    @Override // io.protostuff.q
    public final void f(io.protostuff.p pVar, Object obj) {
        switch (this.d) {
            case 0:
                BigDecimal[] bigDecimalArr = (BigDecimal[]) obj;
                pVar.g(1, bigDecimalArr.length);
                int i9 = 0;
                for (BigDecimal bigDecimal : bigDecimalArr) {
                    if (bigDecimal != null) {
                        if (i9 != 0) {
                            pVar.k(3, i9);
                            i9 = 0;
                        }
                        pVar.j(2, bigDecimal.toString());
                    } else if (this.c) {
                        i9++;
                    }
                }
                if (i9 != 0) {
                    pVar.k(3, i9);
                }
                break;
            case 1:
                BigInteger[] bigIntegerArr = (BigInteger[]) obj;
                pVar.g(1, bigIntegerArr.length);
                int i10 = 0;
                for (BigInteger bigInteger : bigIntegerArr) {
                    if (bigInteger != null) {
                        if (i10 != 0) {
                            pVar.k(3, i10);
                            i10 = 0;
                        }
                        pVar.b(2, bigInteger.toByteArray());
                    } else if (this.c) {
                        i10++;
                    }
                }
                if (i10 != 0) {
                    pVar.k(3, i10);
                }
                break;
            case 2:
                byte[][] bArr = (byte[][]) obj;
                pVar.g(1, bArr.length);
                int i11 = 0;
                for (byte[] bArr2 : bArr) {
                    if (bArr2 != null) {
                        if (i11 != 0) {
                            pVar.k(3, i11);
                            i11 = 0;
                        }
                        pVar.b(2, bArr2);
                    } else if (this.c) {
                        i11++;
                    }
                }
                if (i11 != 0) {
                    pVar.k(3, i11);
                }
                break;
            case 3:
                io.protostuff.c[] cVarArr = (io.protostuff.c[]) obj;
                pVar.g(1, cVarArr.length);
                int i12 = 0;
                for (io.protostuff.c cVar : cVarArr) {
                    if (cVar != null) {
                        if (i12 != 0) {
                            pVar.k(3, i12);
                            i12 = 0;
                        }
                        pVar.b(2, cVar.f9994a);
                    } else if (this.c) {
                        i12++;
                    }
                }
                if (i12 != 0) {
                    pVar.k(3, i12);
                }
                break;
            case 4:
                Date[] dateArr = (Date[]) obj;
                pVar.g(1, dateArr.length);
                int i13 = 0;
                for (Date date : dateArr) {
                    if (date != null) {
                        if (i13 != 0) {
                            pVar.k(3, i13);
                            i13 = 0;
                        }
                        pVar.e(2, date.getTime());
                    } else if (this.c) {
                        i13++;
                    }
                }
                if (i13 != 0) {
                    pVar.k(3, i13);
                }
                break;
            default:
                CharSequence[] charSequenceArr = (CharSequence[]) obj;
                pVar.g(1, charSequenceArr.length);
                int i14 = 0;
                for (CharSequence charSequence : charSequenceArr) {
                    if (charSequence != null) {
                        if (i14 != 0) {
                            pVar.k(3, i14);
                            i14 = 0;
                        }
                        pVar.j(2, charSequence);
                    } else if (this.c) {
                        i14++;
                    }
                }
                if (i14 != 0) {
                    pVar.k(3, i14);
                }
                break;
        }
    }

    @Override // io.protostuff.runtime.c
    public final Object g(io.protostuff.b bVar, Object obj) throws ProtostuffException {
        switch (this.d) {
            case 0:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL = bVar.l();
                BigDecimal[] bigDecimalArr = new BigDecimal[iL];
                int iR = 0;
                while (iR < iL) {
                    int i9 = bVar.i();
                    if (i9 == 2) {
                        bigDecimalArr[iR] = new BigDecimal(bVar.q());
                        iR++;
                    } else {
                        if (i9 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return bigDecimalArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 1:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL2 = bVar.l();
                BigInteger[] bigIntegerArr = new BigInteger[iL2];
                int iR2 = 0;
                while (iR2 < iL2) {
                    int i10 = bVar.i();
                    if (i10 == 2) {
                        bigIntegerArr[iR2] = new BigInteger(bVar.f());
                        iR2++;
                    } else {
                        if (i10 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR2 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return bigIntegerArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 2:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL3 = bVar.l();
                byte[][] bArr = new byte[iL3][];
                int iR3 = 0;
                while (iR3 < iL3) {
                    int i11 = bVar.i();
                    if (i11 == 2) {
                        bArr[iR3] = bVar.f();
                        iR3++;
                    } else {
                        if (i11 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR3 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return bArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 3:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL4 = bVar.l();
                io.protostuff.c[] cVarArr = new io.protostuff.c[iL4];
                int iR4 = 0;
                while (iR4 < iL4) {
                    int i12 = bVar.i();
                    if (i12 == 2) {
                        cVarArr[iR4] = bVar.g();
                        iR4++;
                    } else {
                        if (i12 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR4 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return cVarArr;
                }
                throw new ProtostuffException("Corrupt input.");
            case 4:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL5 = bVar.l();
                Date[] dateArr = new Date[iL5];
                int iR5 = 0;
                while (iR5 < iL5) {
                    int i13 = bVar.i();
                    if (i13 == 2) {
                        dateArr[iR5] = new Date(bVar.j());
                        iR5++;
                    } else {
                        if (i13 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR5 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return dateArr;
                }
                throw new ProtostuffException("Corrupt input.");
            default:
                if (1 != bVar.i()) {
                    throw new ProtostuffException("Corrupt input.");
                }
                int iL6 = bVar.l();
                String[] strArr = new String[iL6];
                int iR6 = 0;
                while (iR6 < iL6) {
                    int i14 = bVar.i();
                    if (i14 == 2) {
                        strArr[iR6] = bVar.q();
                        iR6++;
                    } else {
                        if (i14 != 3) {
                            throw new ProtostuffException("Corrupt input.");
                        }
                        iR6 += bVar.r();
                    }
                }
                if (bVar.i() == 0) {
                    return strArr;
                }
                throw new ProtostuffException("Corrupt input.");
        }
    }
}
