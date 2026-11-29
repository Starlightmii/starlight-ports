package se;

import androidx.core.view.z;
import androidx.view.e;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor$Level;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor$LevelBody;
import eg.f;
import g4.p;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.j;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.internal.connection.k;
import okhttp3.k0;
import okhttp3.m0;
import okhttp3.v;
import okhttp3.y;
import okio.Buffer;
import okio.BufferedSource;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends a {
    public static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f13080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public volatile CloudLoggingInterceptor$Level f13081b = CloudLoggingInterceptor$Level.NONE;
    public volatile CloudLoggingInterceptor$LevelBody c = CloudLoggingInterceptor$LevelBody.ALL;

    public c(z zVar) {
        this.f13080a = zVar;
    }

    public static boolean b(Buffer buffer) {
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

    /* JADX WARN: Code duplicated, block: B:50:0x0105  */
    /* JADX WARN: Code duplicated, block: B:55:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x01df  */
    /* JADX WARN: Instruction removed from duplicated block: B:75:0x01df, please report this as an issue */
    @Override // okhttp3.z
    public final k0 intercept(y yVar) throws Exception {
        String string;
        String str;
        String str2;
        v vVar;
        int size;
        int i9;
        String strB;
        f fVar = (f) yVar;
        f0 f0Var = fVar.f8760e;
        if (!a(f0Var)) {
            ne.a.e("CloudLoggingInterceptor", "no need intercept");
            return fVar.b(f0Var);
        }
        CloudLoggingInterceptor$Level cloudLoggingInterceptor$Level = this.f13081b;
        if (cloudLoggingInterceptor$Level == CloudLoggingInterceptor$Level.NONE) {
            return fVar.b(f0Var);
        }
        boolean z10 = cloudLoggingInterceptor$Level == CloudLoggingInterceptor$Level.BODY;
        boolean z11 = z10 || cloudLoggingInterceptor$Level == CloudLoggingInterceptor$Level.HEADERS;
        i0 i0Var = f0Var.d;
        boolean z12 = i0Var != null;
        p pVar = fVar.d;
        k kVar = pVar != null ? (k) pVar.f9127f : null;
        StringBuilder sb2 = new StringBuilder("--> ");
        sb2.append(f0Var.f12103b);
        sb2.append(' ');
        sb2.append(f0Var.d());
        String str3 = " ";
        if (kVar != null) {
            StringBuilder sb3 = new StringBuilder(" ");
            Protocol protocol = kVar.f12170f;
            j.d(protocol);
            sb3.append(protocol);
            string = sb3.toString();
        } else {
            string = "";
        }
        sb2.append(string);
        String string2 = sb2.toString();
        if (!z11 && z12) {
            StringBuilder sbU = e.u(string2, " (");
            sbU.append(i0Var.a());
            sbU.append("-byte body)");
            string2 = sbU.toString();
        }
        this.f13080a.b(string2);
        String str4 = ": ";
        if (z11) {
            if (z12) {
                if (i0Var.b() != null) {
                    this.f13080a.b("Content-Type: " + i0Var.b());
                }
                if (i0Var.a() != -1) {
                    this.f13080a.b("Content-Length: " + i0Var.a());
                }
                vVar = f0Var.c;
                size = vVar.size();
                i9 = 0;
                while (i9 < size) {
                    strB = vVar.b(i9);
                    int i10 = size;
                    if ("Content-Type".equalsIgnoreCase(strB) && !"Content-Length".equalsIgnoreCase(strB)) {
                        z zVar = this.f13080a;
                        StringBuilder sbU2 = e.u(strB, str4);
                        sbU2.append(vVar.j(i9));
                        zVar.b(sbU2.toString());
                    }
                    i9++;
                    size = i10;
                    str4 = str4;
                }
                str = str4;
                if (z10 || !z12 || this.c == CloudLoggingInterceptor$LevelBody.RESPONSE) {
                    this.f13080a.b("--> END " + f0Var.f12103b);
                } else {
                    String strA = f0Var.c.a("Content-Encoding");
                    if (strA == null || strA.equalsIgnoreCase("identity")) {
                        Buffer buffer = new Buffer();
                        i0Var.c(buffer);
                        MediaType mediaTypeB = i0Var.b();
                        Charset charset = d;
                        if (mediaTypeB != null) {
                            charset = mediaTypeB.charset(charset);
                        }
                        z zVar2 = this.f13080a;
                        zVar2.b("");
                        if (b(buffer)) {
                            zVar2.b(buffer.readString(charset));
                            StringBuilder sb4 = new StringBuilder("--> END ");
                            sb4.append(f0Var.f12103b);
                            sb4.append(" (");
                            str2 = "";
                            sb4.append(i0Var.a());
                            sb4.append("-byte body)");
                            zVar2.b(sb4.toString());
                        } else {
                            str2 = "";
                            zVar2.b("--> END " + f0Var.f12103b + " (binary " + i0Var.a() + "-byte body omitted)");
                        }
                    } else {
                        this.f13080a.b("--> END " + f0Var.f12103b + " (encoded body omitted)");
                    }
                }
            } else {
                z11 = z11;
                str3 = " ";
            }
            vVar = f0Var.c;
            size = vVar.size();
            i9 = 0;
            while (i9 < size) {
                strB = vVar.b(i9);
                int i11 = size;
                if ("Content-Type".equalsIgnoreCase(strB)) {
                }
                i9++;
                size = i11;
                str4 = str4;
            }
            str = str4;
            if (z10) {
                this.f13080a.b("--> END " + f0Var.f12103b);
            } else {
                this.f13080a.b("--> END " + f0Var.f12103b);
            }
        } else {
            z11 = z11;
            str = ": ";
            str3 = " ";
            str2 = "";
        }
        long jNanoTime = System.nanoTime();
        try {
            k0 k0VarB = fVar.b(f0Var);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            m0 m0Var = k0VarB.f12211g;
            long jA = m0Var.a();
            String str5 = jA != -1 ? jA + "-byte" : "unknown-length";
            z zVar3 = this.f13080a;
            StringBuilder sb5 = new StringBuilder("<-- ");
            sb5.append(k0VarB.b());
            sb5.append(k0VarB.c.isEmpty() ? str2 : str3 + k0VarB.c);
            sb5.append(' ');
            sb5.append(k0VarB.f12207a.d());
            sb5.append(" (");
            sb5.append(millis);
            sb5.append("ms");
            sb5.append(!z11 ? dc.a.u(", ", str5, " body") : str2);
            sb5.append(')');
            zVar3.b(sb5.toString());
            if (z11) {
                v vVar2 = k0VarB.f12210f;
                int size2 = vVar2.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    this.f13080a.b(vVar2.b(i12) + str + vVar2.j(i12));
                }
                if (z10 && eg.e.a(k0VarB) && this.c != CloudLoggingInterceptor$LevelBody.REQUEST) {
                    String strA2 = k0VarB.f12210f.a("Content-Encoding");
                    if (strA2 == null || strA2.equalsIgnoreCase("identity")) {
                        BufferedSource bufferedSourceD = m0Var.d();
                        bufferedSourceD.request(Long.MAX_VALUE);
                        Buffer bufferField = bufferedSourceD.getBufferField();
                        Charset charset2 = d;
                        MediaType mediaTypeB2 = m0Var.b();
                        if (mediaTypeB2 != null) {
                            charset2 = mediaTypeB2.charset(charset2);
                        }
                        if (b(bufferField)) {
                            String str6 = str2;
                            if (jA != 0) {
                                this.f13080a.b(str6);
                                this.f13080a.b(bufferField.clone().readString(charset2));
                            }
                            this.f13080a.b("<-- END HTTP (" + bufferField.size() + "-byte body)");
                        } else {
                            this.f13080a.b(str2);
                            this.f13080a.b("<-- END HTTP (binary " + bufferField.size() + "-byte body omitted)");
                        }
                    } else {
                        this.f13080a.b("<-- END HTTP (encoded body omitted)");
                    }
                } else {
                    this.f13080a.b("<-- END HTTP");
                }
            }
            return k0VarB;
        } catch (Exception e3) {
            this.f13080a.b("<-- HTTP FAILED: " + e3);
            throw e3;
        }
    }
}
