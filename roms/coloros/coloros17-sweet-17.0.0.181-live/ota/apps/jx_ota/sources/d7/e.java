package d7;

import c7.h;
import c7.j;
import com.google.crypto.tink.shaded.protobuf.ByteString;
import com.google.crypto.tink.shaded.protobuf.w0;
import com.google.crypto.tink.shaded.protobuf.x;
import j7.a0;
import j7.b1;
import j7.c1;
import j7.e1;
import j7.k;
import j7.k0;
import j7.k2;
import j7.l0;
import j7.l1;
import j7.l2;
import j7.m;
import j7.m1;
import j7.n2;
import j7.o;
import j7.o0;
import j7.o1;
import j7.p;
import j7.p2;
import j7.q0;
import j7.q1;
import j7.q2;
import j7.r;
import j7.r0;
import j7.s2;
import j7.t;
import j7.t0;
import j7.v;
import j7.v0;
import j7.w;
import j7.w2;
import j7.x2;
import j7.y;
import j7.z0;
import j7.z2;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import l7.n;
import l7.s;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c7.g {
    public final /* synthetic */ int c = 0;
    public final /* synthetic */ h d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4, boolean z10) {
        super(n2.class, 0);
        this.d = fVar;
    }

    @Override // c7.g
    public final Object i(w0 w0Var) {
        switch (this.c) {
            case 0:
                m mVar = (m) w0Var;
                d[] dVarArr = {new d(1, n.class)};
                HashMap map = new HashMap();
                for (d dVar : dVarArr) {
                    boolean zContainsKey = map.containsKey(dVar.f8486a);
                    Class cls = dVar.f8486a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map.put(cls, dVar);
                }
                if (dVarArr.length > 0) {
                    Class cls2 = dVarArr[0].f8486a;
                }
                Collections.unmodifiableMap(map);
                r rVarM = mVar.m();
                o oVarT = p.t();
                t tVarO = rVarM.o();
                oVarT.d();
                p.n((p) oVarT.f6817b, tVarO);
                ByteString byteStringCopyFrom = ByteString.copyFrom(l7.r.a(rVarM.n()));
                oVarT.d();
                p.o((p) oVarT.f6817b, byteStringCopyFrom);
                oVarT.d();
                p.m((p) oVarT.f6817b);
                p pVar = (p) oVarT.b();
                d[] dVarArr2 = {new d(11, j.class)};
                HashMap map2 = new HashMap();
                for (d dVar2 : dVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(dVar2.f8486a);
                    Class cls3 = dVar2.f8486a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map2.put(cls3, dVar2);
                }
                if (dVarArr2.length > 0) {
                    Class cls4 = dVarArr2[0].f8486a;
                }
                Collections.unmodifiableMap(map2);
                o1 o1VarN = mVar.n();
                l1 l1VarT = m1.t();
                l1VarT.d();
                m1.m((m1) l1VarT.f6817b);
                q1 q1VarO = o1VarN.o();
                l1VarT.d();
                m1.n((m1) l1VarT.f6817b, q1VarO);
                ByteString byteStringCopyFrom2 = ByteString.copyFrom(l7.r.a(o1VarN.n()));
                l1VarT.d();
                m1.o((m1) l1VarT.f6817b, byteStringCopyFrom2);
                m1 m1Var = (m1) l1VarT.b();
                j7.j jVarS = k.s();
                jVarS.d();
                k.n((k) jVarS.f6817b, pVar);
                jVarS.d();
                k.o((k) jVarS.f6817b, m1Var);
                ((f) this.d).getClass();
                jVarS.d();
                k.m((k) jVarS.f6817b);
                return (k) jVarS.b();
            case 1:
                y yVar = (y) w0Var;
                v vVarS = w.s();
                ByteString byteStringCopyFrom3 = ByteString.copyFrom(l7.r.a(yVar.m()));
                vVarS.d();
                w.o((w) vVarS.f6817b, byteStringCopyFrom3);
                a0 a0VarN = yVar.n();
                vVarS.d();
                w.n((w) vVarS.f6817b, a0VarN);
                ((f) this.d).getClass();
                vVarS.d();
                w.m((w) vVarS.f6817b);
                return (w) vVarS.b();
            case 2:
                k0 k0VarQ = l0.q();
                ByteString byteStringCopyFrom4 = ByteString.copyFrom(l7.r.a(((o0) w0Var).n()));
                k0VarQ.d();
                l0.n((l0) k0VarQ.f6817b, byteStringCopyFrom4);
                ((f) this.d).getClass();
                k0VarQ.d();
                l0.m((l0) k0VarQ.f6817b);
                return (l0) k0VarQ.b();
            case 3:
                q0 q0VarQ = r0.q();
                ByteString byteStringCopyFrom5 = ByteString.copyFrom(l7.r.a(((t0) w0Var).m()));
                q0VarQ.d();
                r0.n((r0) q0VarQ.f6817b, byteStringCopyFrom5);
                ((f) this.d).getClass();
                q0VarQ.d();
                r0.m((r0) q0VarQ.f6817b);
                return (r0) q0VarQ.b();
            case 4:
                b1 b1VarQ = c1.q();
                ((f) this.d).getClass();
                b1VarQ.d();
                c1.m((c1) b1VarQ.f6817b);
                ByteString byteStringCopyFrom6 = ByteString.copyFrom(l7.r.a(32));
                b1VarQ.d();
                c1.n((c1) b1VarQ.f6817b, byteStringCopyFrom6);
                return (c1) b1VarQ.b();
            case 5:
                k2 k2VarQ = l2.q();
                k2VarQ.d();
                l2.n((l2) k2VarQ.f6817b, (n2) w0Var);
                ((f) this.d).getClass();
                k2VarQ.d();
                l2.m((l2) k2VarQ.f6817b);
                return (l2) k2VarQ.b();
            case 6:
                p2 p2VarQ = q2.q();
                p2VarQ.d();
                q2.n((q2) p2VarQ.f6817b, (s2) w0Var);
                ((f) this.d).getClass();
                p2VarQ.d();
                q2.m((q2) p2VarQ.f6817b);
                return (q2) p2VarQ.b();
            case 7:
                w2 w2VarQ = x2.q();
                ((f) this.d).getClass();
                w2VarQ.d();
                x2.m((x2) w2VarQ.f6817b);
                ByteString byteStringCopyFrom7 = ByteString.copyFrom(l7.r.a(32));
                w2VarQ.d();
                x2.n((x2) w2VarQ.f6817b, byteStringCopyFrom7);
                return (x2) w2VarQ.b();
            case 8:
                v0 v0VarQ = j7.w0.q();
                ByteString byteStringCopyFrom8 = ByteString.copyFrom(l7.r.a(((z0) w0Var).n()));
                v0VarQ.d();
                j7.w0.n((j7.w0) v0VarQ.f6817b, byteStringCopyFrom8);
                ((f) this.d).getClass();
                v0VarQ.d();
                j7.w0.m((j7.w0) v0VarQ.f6817b);
                return (j7.w0) v0VarQ.b();
            default:
                o1 o1Var = (o1) w0Var;
                l1 l1VarT2 = m1.t();
                ((f) this.d).getClass();
                l1VarT2.d();
                m1.m((m1) l1VarT2.f6817b);
                q1 q1VarO2 = o1Var.o();
                l1VarT2.d();
                m1.n((m1) l1VarT2.f6817b, q1VarO2);
                ByteString byteStringCopyFrom9 = ByteString.copyFrom(l7.r.a(o1Var.n()));
                l1VarT2.d();
                m1.o((m1) l1VarT2.f6817b, byteStringCopyFrom9);
                return (m1) l1VarT2.b();
        }
    }

    @Override // c7.g
    public final w0 n(ByteString byteString) {
        switch (this.c) {
            case 0:
                return m.o(byteString, x.a());
            case 1:
                return y.o(byteString, x.a());
            case 2:
                return o0.p(byteString, x.a());
            case 3:
                return t0.n(byteString, x.a());
            case 4:
                return e1.m(byteString, x.a());
            case 5:
                return n2.o(byteString, x.a());
            case 6:
                return s2.p(byteString, x.a());
            case 7:
                return z2.m(byteString, x.a());
            case 8:
                return z0.p(byteString, x.a());
            default:
                return o1.p(byteString, x.a());
        }
    }

    @Override // c7.g
    public final void q(w0 w0Var) throws GeneralSecurityException {
        switch (this.c) {
            case 0:
                m mVar = (m) w0Var;
                d[] dVarArr = {new d(1, n.class)};
                HashMap map = new HashMap();
                for (d dVar : dVarArr) {
                    boolean zContainsKey = map.containsKey(dVar.f8486a);
                    Class cls = dVar.f8486a;
                    if (zContainsKey) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map.put(cls, dVar);
                }
                if (dVarArr.length > 0) {
                    Class cls2 = dVarArr[0].f8486a;
                }
                Collections.unmodifiableMap(map);
                r rVarM = mVar.m();
                s.a(rVarM.n());
                t tVarO = rVarM.o();
                if (tVarO.n() < 12 || tVarO.n() > 16) {
                    throw new GeneralSecurityException("invalid IV size");
                }
                d[] dVarArr2 = {new d(11, j.class)};
                HashMap map2 = new HashMap();
                for (d dVar2 : dVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(dVar2.f8486a);
                    Class cls3 = dVar2.f8486a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map2.put(cls3, dVar2);
                }
                if (dVarArr2.length > 0) {
                    Class cls4 = dVarArr2[0].f8486a;
                }
                Collections.unmodifiableMap(map2);
                o1 o1VarN = mVar.n();
                if (o1VarN.n() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f.y(o1VarN.o());
                s.a(mVar.m().n());
                return;
            case 1:
                y yVar = (y) w0Var;
                s.a(yVar.m());
                if (yVar.n().n() != 12 && yVar.n().n() != 16) {
                    throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
                }
                return;
            case 2:
                s.a(((o0) w0Var).n());
                return;
            case 3:
                s.a(((t0) w0Var).m());
                return;
            case 4:
                return;
            case 5:
                return;
            case 6:
                return;
            case 7:
                return;
            case 8:
                z0 z0Var = (z0) w0Var;
                if (z0Var.n() == 64) {
                    return;
                }
                throw new InvalidAlgorithmParameterException("invalid key size: " + z0Var.n() + ". Valid keys must have 64 bytes.");
            default:
                o1 o1Var = (o1) w0Var;
                if (o1Var.n() < 16) {
                    throw new GeneralSecurityException("key too short");
                }
                f.y(o1Var.o());
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4, byte b6) {
        super(s2.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, char c) {
        super(o0.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4) {
        super(y.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4, int i9) {
        super(z0.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, int i9) {
        super(t0.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, short s3) {
        super(e1.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4, char c) {
        super(z2.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(m.class, 0);
        this.d = fVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, byte b4, short s3) {
        super(o1.class, 0);
        this.d = fVar;
    }
}
