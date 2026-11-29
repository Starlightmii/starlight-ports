package eg;

import g4.p;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.ProtocolException;
import kotlin.jvm.internal.j;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.internal.connection.i;
import okhttp3.internal.connection.k;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.j0;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.r;
import okhttp3.y;
import okhttp3.z;
import okio.BufferedSink;
import okio.Okio;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8756a;

    public b(boolean z10) {
        this.f8756a = z10;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x01bf A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01c3 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d0 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e5 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:113:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:122:0x0203 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:66:0x0104  */
    /* JADX WARN: Code duplicated, block: B:70:0x010b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0115 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:74:0x011f A[PHI: r16
      0x011f: PHI (r16v3 okhttp3.j0) = (r16v2 okhttp3.j0), (r16v4 okhttp3.j0) binds: [B:69:0x0109, B:72:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:79:0x013f  */
    /* JADX WARN: Code duplicated, block: B:87:0x0153 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:94:0x018c A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    /* JADX WARN: Code duplicated, block: B:99:0x01b0 A[Catch: IOException -> 0x0122, TryCatch #11 {IOException -> 0x0122, blocks: (B:71:0x010c, B:73:0x0115, B:77:0x0125, B:85:0x014a, B:87:0x0153, B:88:0x0159, B:89:0x016f, B:93:0x017f, B:95:0x019a, B:97:0x01a6, B:104:0x01bf, B:106:0x01c3, B:110:0x01d0, B:112:0x01e5, B:114:0x01ef, B:115:0x01f9, B:99:0x01b0, B:94:0x018c), top: B:143:0x010c }] */
    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws IllegalAccessException, IOException, InvocationTargetException {
        j0 j0VarD;
        String str;
        IOException iOException;
        j0 j0Var;
        k0 k0VarA;
        int iB;
        k0 k0VarA2;
        m0 m0Var;
        long jA;
        m0 m0Var2;
        Long lValueOf;
        IOException iOException2;
        j0 j0VarD2;
        boolean z10;
        boolean z11;
        f fVar = (f) yVar;
        p pVar = fVar.d;
        j.d(pVar);
        r rVar = (r) pVar.c;
        i call = (i) pVar.f9125b;
        d dVar = (d) pVar.f9126e;
        k kVar = (k) pVar.f9127f;
        f0 f0Var = fVar.f8760e;
        i0 i0Var = f0Var.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z12 = true;
        try {
            try {
                rVar.getClass();
                j.g(call, "call");
                dVar.b(f0Var);
                try {
                    if (!re.c.O(f0Var.f12103b) || i0Var == null) {
                        str = "HTTP ";
                        iOException2 = null;
                        call.i(pVar, true, false, null);
                        j0VarD = null;
                    } else {
                        try {
                            try {
                                if ("100-continue".equalsIgnoreCase(f0Var.a("Expect"))) {
                                    try {
                                        dVar.c();
                                        j0VarD2 = pVar.d(true);
                                        try {
                                            rVar.getClass();
                                            j.g(call, "call");
                                            z10 = false;
                                        } catch (IOException e3) {
                                            e = e3;
                                            str = "HTTP ";
                                            j0VarD = j0VarD2;
                                            if (!(e instanceof ConnectionShutdownException) || !pVar.f9124a) {
                                                throw e;
                                            }
                                            iOException = e;
                                            if (j0VarD == null) {
                                                try {
                                                    j0VarD = pVar.d(false);
                                                    j.d(j0VarD);
                                                    if (z12) {
                                                        rVar.getClass();
                                                        j.g(call, "call");
                                                        j0Var = j0VarD;
                                                        z12 = false;
                                                    } else {
                                                        j0Var = j0VarD;
                                                    }
                                                } catch (IOException e10) {
                                                    if (iOException == null) {
                                                        throw e10;
                                                    }
                                                    hg.c.a(iOException, e10);
                                                    throw iOException;
                                                }
                                            } else {
                                                j0Var = j0VarD;
                                            }
                                            j0Var.f12192a = f0Var;
                                            j0Var.f12194e = kVar.f12169e;
                                            j0Var.f12200k = jCurrentTimeMillis;
                                            j0Var.f12201l = System.currentTimeMillis();
                                            k0VarA = j0Var.a();
                                            iB = k0VarA.b();
                                            if (iB != 100) {
                                                j0 j0VarD3 = pVar.d(false);
                                                j.d(j0VarD3);
                                                if (z12) {
                                                    rVar.getClass();
                                                    j.g(call, "call");
                                                }
                                                j0VarD3.f12192a = f0Var;
                                                j0VarD3.f12194e = kVar.f12169e;
                                                j0VarD3.f12200k = jCurrentTimeMillis;
                                                j0VarD3.f12201l = System.currentTimeMillis();
                                                k0VarA = j0VarD3.a();
                                                iB = k0VarA.b();
                                            } else {
                                                j0 j0VarD4 = pVar.d(false);
                                                j.d(j0VarD4);
                                                if (z12) {
                                                    rVar.getClass();
                                                    j.g(call, "call");
                                                }
                                                j0VarD4.f12192a = f0Var;
                                                j0VarD4.f12194e = kVar.f12169e;
                                                j0VarD4.f12200k = jCurrentTimeMillis;
                                                j0VarD4.f12201l = System.currentTimeMillis();
                                                k0VarA = j0VarD4.a();
                                                iB = k0VarA.b();
                                            }
                                            rVar.getClass();
                                            j.g(call, "call");
                                            if (this.f8756a) {
                                                j0 j0VarE = k0VarA.e();
                                                j0VarE.f12196g = pVar.c(k0VarA);
                                                k0VarA2 = j0VarE.a();
                                            } else {
                                                j0 j0VarE2 = k0VarA.e();
                                                j0VarE2.f12196g = pVar.c(k0VarA);
                                                k0VarA2 = j0VarE2.a();
                                            }
                                            if ("close".equalsIgnoreCase(k0VarA2.f12207a.a("Connection"))) {
                                                dVar.h().k();
                                            } else {
                                                dVar.h().k();
                                            }
                                            if (iB != 204) {
                                                m0Var = k0VarA2.f12211g;
                                                if (m0Var != null) {
                                                    jA = m0Var.a();
                                                } else {
                                                    jA = -1;
                                                }
                                                if (jA > 0) {
                                                    StringBuilder sb2 = new StringBuilder(str);
                                                    sb2.append(iB);
                                                    sb2.append(" had non-zero Content-Length: ");
                                                    m0Var2 = k0VarA2.f12211g;
                                                    if (m0Var2 != null) {
                                                        lValueOf = Long.valueOf(m0Var2.a());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb2.append(lValueOf);
                                                    throw new ProtocolException(sb2.toString());
                                                }
                                            } else {
                                                m0Var = k0VarA2.f12211g;
                                                if (m0Var != null) {
                                                    jA = m0Var.a();
                                                } else {
                                                    jA = -1;
                                                }
                                                if (jA > 0) {
                                                    StringBuilder sb3 = new StringBuilder(str);
                                                    sb3.append(iB);
                                                    sb3.append(" had non-zero Content-Length: ");
                                                    m0Var2 = k0VarA2.f12211g;
                                                    if (m0Var2 != null) {
                                                        lValueOf = Long.valueOf(m0Var2.a());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb3.append(lValueOf);
                                                    throw new ProtocolException(sb3.toString());
                                                }
                                            }
                                            return k0VarA2;
                                        }
                                    } catch (IOException e11) {
                                        rVar.getClass();
                                        j.g(call, "call");
                                        pVar.e(e11);
                                        throw e11;
                                    }
                                } else {
                                    z10 = true;
                                    j0VarD2 = null;
                                }
                                try {
                                    if (j0VarD2 == null) {
                                        try {
                                            i0 i0Var2 = f0Var.d;
                                            j.d(i0Var2);
                                            j0VarD = j0VarD2;
                                            z11 = z10;
                                            try {
                                                long jA2 = i0Var2.a();
                                                rVar.getClass();
                                                j.g(call, "call");
                                                str = "HTTP ";
                                                BufferedSink bufferedSinkBuffer = Okio.buffer(new okhttp3.internal.connection.c(pVar, dVar.f(f0Var, jA2), jA2));
                                                i0Var.c(bufferedSinkBuffer);
                                                bufferedSinkBuffer.close();
                                            } catch (IOException e12) {
                                                e = e12;
                                                str = "HTTP ";
                                                z12 = z11;
                                                if (!(e instanceof ConnectionShutdownException)) {
                                                    throw e;
                                                }
                                                throw e;
                                            }
                                        } catch (IOException e13) {
                                            e = e13;
                                            str = "HTTP ";
                                            j0VarD = j0VarD2;
                                            z11 = z10;
                                        }
                                    } else {
                                        str = "HTTP ";
                                        j0VarD = j0VarD2;
                                        z11 = z10;
                                        call.i(pVar, true, false, null);
                                        if (kVar.f12171g == null) {
                                            z12 = false;
                                        }
                                        if (!z12) {
                                            dVar.h().k();
                                        }
                                    }
                                    z12 = z11;
                                    iOException2 = null;
                                } catch (IOException e14) {
                                    e = e14;
                                }
                            } catch (IOException e15) {
                                e = e15;
                                str = "HTTP ";
                                j0VarD = null;
                                if (!(e instanceof ConnectionShutdownException)) {
                                    throw e;
                                }
                                throw e;
                            }
                        } catch (IOException e16) {
                            e = e16;
                            str = "HTTP ";
                            j0VarD = null;
                            if (!(e instanceof ConnectionShutdownException)) {
                                throw e;
                            }
                            throw e;
                        }
                    }
                    try {
                        dVar.a();
                        iOException = iOException2;
                        if (j0VarD == null) {
                            j0VarD = pVar.d(false);
                            j.d(j0VarD);
                            if (z12) {
                                rVar.getClass();
                                j.g(call, "call");
                                j0Var = j0VarD;
                                z12 = false;
                            } else {
                                j0Var = j0VarD;
                            }
                        } else {
                            j0Var = j0VarD;
                        }
                        j0Var.f12192a = f0Var;
                        j0Var.f12194e = kVar.f12169e;
                        j0Var.f12200k = jCurrentTimeMillis;
                        j0Var.f12201l = System.currentTimeMillis();
                        k0VarA = j0Var.a();
                        iB = k0VarA.b();
                        if (iB != 100 || (102 <= iB && iB < 200)) {
                            j0 j0VarD5 = pVar.d(false);
                            j.d(j0VarD5);
                            if (z12) {
                                rVar.getClass();
                                j.g(call, "call");
                            }
                            j0VarD5.f12192a = f0Var;
                            j0VarD5.f12194e = kVar.f12169e;
                            j0VarD5.f12200k = jCurrentTimeMillis;
                            j0VarD5.f12201l = System.currentTimeMillis();
                            k0VarA = j0VarD5.a();
                            iB = k0VarA.b();
                        }
                        rVar.getClass();
                        j.g(call, "call");
                        if (this.f8756a || iB != 101) {
                            j0 j0VarE3 = k0VarA.e();
                            j0VarE3.f12196g = pVar.c(k0VarA);
                            k0VarA2 = j0VarE3.a();
                        } else {
                            j0 j0VarE4 = k0VarA.e();
                            j0VarE4.f12196g = cg.b.c;
                            k0VarA2 = j0VarE4.a();
                        }
                        if ("close".equalsIgnoreCase(k0VarA2.f12207a.a("Connection")) || "close".equalsIgnoreCase(k0.c("Connection", k0VarA2))) {
                            dVar.h().k();
                        }
                        if (iB != 204 || iB == 205) {
                            m0Var = k0VarA2.f12211g;
                            if (m0Var != null) {
                                jA = m0Var.a();
                            } else {
                                jA = -1;
                            }
                            if (jA > 0) {
                                StringBuilder sb4 = new StringBuilder(str);
                                sb4.append(iB);
                                sb4.append(" had non-zero Content-Length: ");
                                m0Var2 = k0VarA2.f12211g;
                                if (m0Var2 != null) {
                                    lValueOf = Long.valueOf(m0Var2.a());
                                } else {
                                    lValueOf = null;
                                }
                                sb4.append(lValueOf);
                                throw new ProtocolException(sb4.toString());
                            }
                        }
                        return k0VarA2;
                    } catch (IOException e17) {
                        try {
                            pVar.e(e17);
                            throw e17;
                        } catch (IOException e18) {
                            e = e18;
                            if (!(e instanceof ConnectionShutdownException)) {
                                throw e;
                            }
                            throw e;
                        }
                    }
                } catch (IOException e19) {
                    e = e19;
                    str = "HTTP ";
                    j0VarD = null;
                    if (!(e instanceof ConnectionShutdownException)) {
                        throw e;
                    }
                    throw e;
                }
            } catch (IOException e20) {
                rVar.getClass();
                j.g(call, "call");
                pVar.e(e20);
                throw e20;
            }
        } catch (IOException e21) {
            e = e21;
        }
    }
}
