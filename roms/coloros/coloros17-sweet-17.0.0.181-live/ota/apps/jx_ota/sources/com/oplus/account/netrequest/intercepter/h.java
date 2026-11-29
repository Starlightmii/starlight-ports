package com.oplus.account.netrequest.intercepter;

import g4.p;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.internal.connection.k;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.v;
import okhttp3.y;
import okhttp3.z;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes.dex */
public final class h implements z {
    public static final Charset c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile AcNetLoggingInterceptor$Level f7208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile AcNetLoggingInterceptor$LevelBody f7209b;

    public static boolean a(Buffer buffer) {
        try {
            Buffer buffer2 = new Buffer();
            buffer.copyTo(buffer2, 0L, buffer.size() < 64 ? buffer.size() : 64L);
            for (int i9 = 0; i9 < 16 && !buffer2.exhausted(); i9++) {
                int utf8CodePoint = buffer2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b2  */
    /* JADX WARN: Instruction removed from duplicated block: B:70:0x01b2, please report this as an issue */
    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws Exception {
        String string;
        eg.f fVar;
        v vVar;
        int size;
        int i9;
        String strB;
        AcNetLoggingInterceptor$Level acNetLoggingInterceptor$Level = this.f7208a;
        eg.f fVar2 = (eg.f) yVar;
        f0 f0Var = fVar2.f8760e;
        if (acNetLoggingInterceptor$Level == AcNetLoggingInterceptor$Level.NONE) {
            return fVar2.b(f0Var);
        }
        boolean z10 = acNetLoggingInterceptor$Level == AcNetLoggingInterceptor$Level.BODY;
        boolean z11 = z10 || acNetLoggingInterceptor$Level == AcNetLoggingInterceptor$Level.HEADERS;
        i0 i0Var = f0Var.d;
        boolean z12 = i0Var != null;
        p pVar = fVar2.d;
        k kVar = pVar != null ? (k) pVar.f9127f : null;
        StringBuilder sb2 = new StringBuilder("--> ");
        sb2.append(f0Var.f12103b);
        sb2.append(' ');
        sb2.append(f0Var.d());
        String str = " ";
        if (kVar != null) {
            StringBuilder sb3 = new StringBuilder(" ");
            Protocol protocol = kVar.f12170f;
            kotlin.jvm.internal.j.d(protocol);
            sb3.append(protocol);
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        String string2 = sb2.toString();
        if (!z11 && z12) {
            StringBuilder sbU = androidx.view.e.u(string2, " (");
            sbU.append(i0Var.a());
            sbU.append("-byte body)");
            string2 = sbU.toString();
        }
        x3.b.b(string2);
        if (z11) {
            if (z12) {
                if (i0Var.b() != null) {
                    x3.b.b("Content-Type: " + i0Var.b());
                }
                if (i0Var.a() != -1) {
                    x3.b.b("Content-Length: " + i0Var.a());
                }
                vVar = f0Var.c;
                size = vVar.size();
                i9 = 0;
                while (i9 < size) {
                    int i10 = size;
                    strB = vVar.b(i9);
                    eg.f fVar3 = fVar2;
                    if ("Content-Type".equalsIgnoreCase(strB) && !"Content-Length".equalsIgnoreCase(strB)) {
                        StringBuilder sbU2 = androidx.view.e.u(strB, ": ");
                        sbU2.append(vVar.j(i9));
                        x3.b.b(sbU2.toString());
                    }
                    i9++;
                    size = i10;
                    fVar2 = fVar3;
                }
                fVar = fVar2;
                if (z10 || !z12 || this.f7209b == AcNetLoggingInterceptor$LevelBody.RESPONSE) {
                    x3.b.b("--> END " + f0Var.f12103b);
                } else {
                    String strA = f0Var.c.a("Content-Encoding");
                    if (strA == null || strA.equalsIgnoreCase("identity")) {
                        Buffer buffer = new Buffer();
                        i0Var.c(buffer);
                        MediaType mediaTypeB = i0Var.b();
                        Charset charset = c;
                        if (mediaTypeB != null) {
                            charset = mediaTypeB.charset(charset);
                        }
                        x3.b.b("");
                        if (a(buffer)) {
                            x3.b.b(buffer.readString(charset));
                            x3.b.b("--> END " + f0Var.f12103b + " (" + i0Var.a() + "-byte body)");
                        } else {
                            x3.b.b("--> END " + f0Var.f12103b + " (binary " + i0Var.a() + "-byte body omitted)");
                        }
                    } else {
                        x3.b.b("--> END " + f0Var.f12103b + " (encoded body omitted)");
                    }
                }
            } else {
                z11 = z11;
            }
            vVar = f0Var.c;
            size = vVar.size();
            i9 = 0;
            while (i9 < size) {
                int i11 = size;
                strB = vVar.b(i9);
                eg.f fVar4 = fVar2;
                if ("Content-Type".equalsIgnoreCase(strB)) {
                }
                i9++;
                size = i11;
                fVar2 = fVar4;
            }
            fVar = fVar2;
            if (z10) {
                x3.b.b("--> END " + f0Var.f12103b);
            } else {
                x3.b.b("--> END " + f0Var.f12103b);
            }
        } else {
            z11 = z11;
            fVar = fVar2;
            str = " ";
        }
        long jNanoTime = System.nanoTime();
        try {
            k0 k0VarB = fVar.b(f0Var);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            m0 m0Var = k0VarB.f12211g;
            long jA = m0Var.a();
            String str2 = jA != -1 ? jA + "-byte" : "unknown-length";
            StringBuilder sb4 = new StringBuilder("<-- ");
            sb4.append(k0VarB.b());
            sb4.append(k0VarB.c.isEmpty() ? "" : str + k0VarB.c);
            sb4.append(' ');
            sb4.append(k0VarB.f12207a.d());
            sb4.append(" (");
            sb4.append(millis);
            sb4.append("ms");
            sb4.append(!z11 ? dc.a.u(", ", str2, " body") : "");
            sb4.append(')');
            x3.b.b(sb4.toString());
            if (z11) {
                v vVar2 = k0VarB.f12210f;
                int size2 = vVar2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    x3.b.b(vVar2.b(i12) + ": " + vVar2.j(i12));
                }
                if (z10 && eg.e.a(k0VarB) && this.f7209b != AcNetLoggingInterceptor$LevelBody.REQUEST) {
                    String strA2 = k0VarB.f12210f.a("Content-Encoding");
                    if (strA2 == null || strA2.equalsIgnoreCase("identity")) {
                        BufferedSource bufferedSourceD = m0Var.d();
                        bufferedSourceD.request(Long.MAX_VALUE);
                        Buffer bufferField = bufferedSourceD.getBufferField();
                        Charset charset2 = c;
                        MediaType mediaTypeB2 = m0Var.b();
                        if (mediaTypeB2 != null) {
                            charset2 = mediaTypeB2.charset(charset2);
                        }
                        if (a(bufferField)) {
                            if (jA != 0) {
                                x3.b.b("");
                                x3.b.b(bufferField.clone().readString(charset2));
                            }
                            x3.b.b("<-- END HTTP (" + bufferField.size() + "-byte body)");
                        } else {
                            x3.b.b("");
                            x3.b.b("<-- END HTTP (binary " + bufferField.size() + "-byte body omitted)");
                        }
                    } else {
                        x3.b.b("<-- END HTTP (encoded body omitted)");
                    }
                } else {
                    x3.b.b("<-- END HTTP");
                }
            }
            return k0VarB;
        } catch (Exception e3) {
            x3.b.b("<-- HTTP FAILED: " + e3);
            throw e3;
        }
    }
}
