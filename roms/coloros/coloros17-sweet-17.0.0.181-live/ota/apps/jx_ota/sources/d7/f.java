package d7;

import c7.h;
import c7.j;
import com.google.crypto.tink.proto.KeyData$KeyMaterialType;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.w0;
import com.google.crypto.tink.shaded.protobuf.x;
import j7.c1;
import j7.k;
import j7.l0;
import j7.l2;
import j7.m1;
import j7.p;
import j7.q1;
import j7.q2;
import j7.r0;
import j7.t;
import j7.w;
import j7.x2;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.util.Collections;
import java.util.HashMap;
import l7.n;
import l7.s;

/* JADX INFO: loaded from: classes.dex */
public final class f extends h {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f(Class cls, d[] dVarArr) {
        super(cls, dVarArr);
        this.d = 9;
    }

    public static void x(j7.h hVar) throws GeneralSecurityException {
        if (hVar.n() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (hVar.n() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    public static void y(q1 q1Var) throws GeneralSecurityException {
        if (q1Var.o() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int i9 = h7.b.f9504a[q1Var.n().ordinal()];
        if (i9 == 1) {
            if (q1Var.o() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (i9 == 2) {
            if (q1Var.o() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (i9 != 3) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (q1Var.o() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // c7.h
    public final String l() {
        switch (this.d) {
            case 0:
                return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
            case 1:
                return "type.googleapis.com/google.crypto.tink.AesEaxKey";
            case 2:
                return "type.googleapis.com/google.crypto.tink.AesGcmKey";
            case 3:
                return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
            case 4:
                return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
            case 5:
                return "type.googleapis.com/google.crypto.tink.KmsAeadKey";
            case 6:
                return "type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey";
            case 7:
                return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
            case 8:
                return "type.googleapis.com/google.crypto.tink.AesSivKey";
            case 9:
                return "type.googleapis.com/google.crypto.tink.AesCmacKey";
            default:
                return "type.googleapis.com/google.crypto.tink.HmacKey";
        }
    }

    @Override // c7.h
    public final c7.g o() {
        switch (this.d) {
            case 0:
                return new e(this);
            case 1:
                return new e(this, (byte) 0);
            case 2:
                return new e(this, (char) 0);
            case 3:
                return new e(this, 0);
            case 4:
                return new e(this, (short) 0);
            case 5:
                return new e(this, (byte) 0, false);
            case 6:
                return new e(this, (byte) 0, (byte) 0);
            case 7:
                return new e(this, (byte) 0, (char) 0);
            case 8:
                return new e(this, (byte) 0, 0);
            case 9:
                return new h7.a(j7.f.class, 0);
            default:
                return new e(this, (byte) 0, (short) 0);
        }
    }

    @Override // c7.h
    public final KeyData$KeyMaterialType p() {
        switch (this.d) {
            case 0:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 1:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 2:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 3:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 4:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 5:
                return KeyData$KeyMaterialType.REMOTE;
            case 6:
                return KeyData$KeyMaterialType.REMOTE;
            case 7:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 8:
                return KeyData$KeyMaterialType.SYMMETRIC;
            case 9:
                return KeyData$KeyMaterialType.SYMMETRIC;
            default:
                return KeyData$KeyMaterialType.SYMMETRIC;
        }
    }

    @Override // c7.h
    public final w0 q(ByteString byteString) {
        switch (this.d) {
            case 0:
                return k.t(byteString, x.a());
            case 1:
                return w.t(byteString, x.a());
            case 2:
                return l0.r(byteString, x.a());
            case 3:
                return r0.r(byteString, x.a());
            case 4:
                return c1.r(byteString, x.a());
            case 5:
                return l2.r(byteString, x.a());
            case 6:
                return q2.r(byteString, x.a());
            case 7:
                return x2.r(byteString, x.a());
            case 8:
                return j7.w0.r(byteString, x.a());
            case 9:
                return j7.c.t(byteString, x.a());
            default:
                return m1.u(byteString, x.a());
        }
    }

    @Override // c7.h
    public final void w(w0 w0Var) throws GeneralSecurityException {
        switch (this.d) {
            case 0:
                k kVar = (k) w0Var;
                s.c(kVar.r());
                d[] dVarArr = {new d(1, n.class)};
                HashMap map = new HashMap();
                for (int i9 = 0; i9 < 1; i9++) {
                    d dVar = dVarArr[i9];
                    boolean zContainsKey = map.containsKey(dVar.f8486a);
                    Class cls = dVar.f8486a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map.put(cls, dVar);
                }
                Class cls2 = dVarArr[0].f8486a;
                Collections.unmodifiableMap(map);
                p pVarP = kVar.p();
                s.c(pVarP.s());
                s.a(pVarP.q().size());
                t tVarR = pVarP.r();
                if (tVarR.n() < 12 || tVarR.n() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                d[] dVarArr2 = {new d(11, j.class)};
                HashMap map2 = new HashMap();
                d dVar2 = dVarArr2[0];
                boolean zContainsKey2 = map2.containsKey(dVar2.f8486a);
                Class cls3 = dVar2.f8486a;
                if (zContainsKey2) {
                    throw new IllegalArgumentException(androidx.view.e.j(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                }
                map2.put(cls3, dVar2);
                Class cls4 = dVarArr2[0].f8486a;
                Collections.unmodifiableMap(map2);
                m1 m1VarQ = kVar.q();
                s.c(m1VarQ.s());
                if (m1VarQ.q().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                y(m1VarQ.r());
                return;
            case 1:
                w wVar = (w) w0Var;
                s.c(wVar.r());
                s.a(wVar.p().size());
                if (wVar.q().n() != 12 && wVar.q().n() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                l0 l0Var = (l0) w0Var;
                s.c(l0Var.p());
                s.a(l0Var.o().size());
                return;
            case 3:
                r0 r0Var = (r0) w0Var;
                s.c(r0Var.p());
                s.a(r0Var.o().size());
                return;
            case 4:
                c1 c1Var = (c1) w0Var;
                s.c(c1Var.p());
                if (c1Var.o().size() != 32) {
                    throw new GeneralSecurityException("invalid ChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 5:
                s.c(((l2) w0Var).p());
                return;
            case 6:
                s.c(((q2) w0Var).p());
                return;
            case 7:
                x2 x2Var = (x2) w0Var;
                s.c(x2Var.p());
                if (x2Var.o().size() != 32) {
                    throw new GeneralSecurityException("invalid XChaCha20Poly1305Key: incorrect key length");
                }
                return;
            case 8:
                j7.w0 w0Var2 = (j7.w0) w0Var;
                s.c(w0Var2.p());
                if (w0Var2.o().size() == 64) {
                    return;
                }
                throw new InvalidKeyException("invalid key size: " + w0Var2.o().size() + ". Valid keys must have 64 bytes.");
            case 9:
                j7.c cVar = (j7.c) w0Var;
                s.c(cVar.r());
                if (cVar.p().size() != 32) {
                    throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
                }
                x(cVar.q());
                return;
            default:
                m1 m1Var = (m1) w0Var;
                s.c(m1Var.s());
                if (m1Var.q().size() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                y(m1Var.r());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(int i9) {
        super(k.class, new d(0, c7.a.class));
        this.d = i9;
        switch (i9) {
            case 1:
                super(w.class, new d(2, c7.a.class));
                break;
            case 2:
                super(l0.class, new d(3, c7.a.class));
                break;
            case 3:
                super(r0.class, new d(4, c7.a.class));
                break;
            case 4:
                super(c1.class, new d(5, c7.a.class));
                break;
            case 5:
                super(l2.class, new d(6, c7.a.class));
                break;
            case 6:
                super(q2.class, new d(7, c7.a.class));
                break;
            case 7:
                super(x2.class, new d(8, c7.a.class));
                break;
            case 8:
                super(j7.w0.class, new d(9, c7.d.class));
                break;
            case 9:
            default:
                break;
            case 10:
                super(m1.class, new d(11, j.class));
                break;
        }
    }
}
