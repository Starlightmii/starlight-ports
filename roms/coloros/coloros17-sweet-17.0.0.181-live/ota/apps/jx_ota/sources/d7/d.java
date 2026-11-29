package d7;

import c7.i;
import c7.j;
import com.google.crypto.tink.proto.HashType;
import com.google.crypto.tink.shaded.protobuf.w0;
import j7.c0;
import j7.c1;
import j7.k;
import j7.l0;
import j7.l2;
import j7.m1;
import j7.p;
import j7.q2;
import j7.r0;
import j7.w;
import j7.x2;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.spec.SecretKeySpec;
import l7.n;
import l7.q;
import l7.s;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f8486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8487b;

    public d(int i9, Class cls) {
        this.f8487b = i9;
        this.f8486a = cls;
    }

    public final Object a(w0 w0Var) throws GeneralSecurityException {
        switch (this.f8487b) {
            case 0:
                k kVar = (k) w0Var;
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
                Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                p pVarP = kVar.p();
                d dVar2 = (d) mapUnmodifiableMap.get(n.class);
                if (dVar2 == null) {
                    throw new IllegalArgumentException("Requested primitive class " + n.class.getCanonicalName() + " not supported.");
                }
                n nVar = (n) dVar2.a(pVarP);
                d[] dVarArr2 = {new d(11, j.class)};
                HashMap map2 = new HashMap();
                for (d dVar3 : dVarArr2) {
                    boolean zContainsKey2 = map2.containsKey(dVar3.f8486a);
                    Class cls3 = dVar3.f8486a;
                    if (zContainsKey2) {
                        throw new IllegalArgumentException(androidx.view.e.j(cls3, new StringBuilder("KeyTypeManager constructed with duplicate factories for primitive ")));
                    }
                    map2.put(cls3, dVar3);
                }
                if (dVarArr2.length > 0) {
                    Class cls4 = dVarArr2[0].f8486a;
                }
                Map mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
                m1 m1VarQ = kVar.q();
                d dVar4 = (d) mapUnmodifiableMap2.get(j.class);
                if (dVar4 != null) {
                    return new l7.k(nVar, (j) dVar4.a(m1VarQ), kVar.q().r().o());
                }
                throw new IllegalArgumentException("Requested primitive class " + j.class.getCanonicalName() + " not supported.");
            case 1:
                p pVar = (p) w0Var;
                return new l7.a(pVar.q().toByteArray(), pVar.r().n());
            case 2:
                w wVar = (w) w0Var;
                return new l7.b(wVar.p().toByteArray(), wVar.q().n());
            case 3:
                return new l7.d(((l0) w0Var).o().toByteArray());
            case 4:
                return new e7.a(((r0) w0Var).o().toByteArray());
            case 5:
                return new l7.j(((c1) w0Var).o().toByteArray(), 0);
            case 6:
                String strN = ((l2) w0Var).o().n();
                return i.a(strN).b(strN);
            case 7:
                q2 q2Var = (q2) w0Var;
                String strO = q2Var.o().o();
                return new g(q2Var.o().n(), i.a(strO).b(strO));
            case 8:
                return new l7.j(((x2) w0Var).o().toByteArray(), 1);
            case 9:
                return new l7.e(((j7.w0) w0Var).o().toByteArray());
            case 10:
                j7.c cVar = (j7.c) w0Var;
                return new q(new com.google.common.reflect.w(cVar.p().toByteArray()), cVar.q().n());
            case 11:
                m1 m1Var = (m1) w0Var;
                HashType hashTypeN = m1Var.r().n();
                SecretKeySpec secretKeySpec = new SecretKeySpec(m1Var.q().toByteArray(), "HMAC");
                int iO = m1Var.r().o();
                int i9 = h7.b.f9504a[hashTypeN.ordinal()];
                if (i9 == 1) {
                    return new q(new l7.p("HMACSHA1", secretKeySpec), iO);
                }
                if (i9 == 2) {
                    return new q(new l7.p("HMACSHA256", secretKeySpec), iO);
                }
                if (i9 == 3) {
                    return new q(new l7.p("HMACSHA512", secretKeySpec), iO);
                }
                throw new GeneralSecurityException("unknown hash");
            default:
                c0 c0Var = (c0) w0Var;
                byte[] byteArray = c0Var.m().toByteArray();
                HashType hashTypeS = c0Var.n().s();
                int i10 = k7.a.f10697a[hashTypeS.ordinal()];
                if (i10 != 1 && i10 != 2 && i10 != 3) {
                    throw new NoSuchAlgorithmException("hash unsupported for HMAC: " + hashTypeS);
                }
                int iR = c0Var.n().r();
                int iP = c0Var.n().p();
                l7.c cVar2 = new l7.c();
                if (byteArray.length < 16 || byteArray.length < iR) {
                    throw new InvalidAlgorithmParameterException("ikm too short, must be >= " + Math.max(16, iR));
                }
                s.a(iR);
                if (iP <= cVar2.f11366a + 24) {
                    throw new InvalidAlgorithmParameterException("ciphertextSegmentSize too small");
                }
                Arrays.copyOf(byteArray, byteArray.length);
                cVar2.f11366a = iR;
                return cVar2;
        }
    }
}
