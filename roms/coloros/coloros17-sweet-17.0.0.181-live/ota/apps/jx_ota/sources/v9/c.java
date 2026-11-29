package v9;

import com.heytap.mcssdk.mode.CommandMessage;
import com.oplus.drs.base.ChannelMode;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.GZIPInputStream;
import o9.e;
import okhttp3.f0;
import okhttp3.internal.connection.i;
import okhttp3.k0;
import okhttp3.m0;
import org.json.JSONObject;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicLong f13411a = new AtomicLong(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicInteger f13412b = new AtomicInteger(0);

    /* JADX WARN: Code duplicated, block: B:207:0x01ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:? A[Catch: all -> 0x00e1, SYNTHETIC, TryCatch #3 {all -> 0x00e1, blocks: (B:29:0x00ab, B:40:0x00cc, B:32:0x00b7, B:35:0x00c2, B:48:0x00e3, B:50:0x00eb, B:58:0x0105, B:61:0x0110, B:64:0x0117, B:66:0x0122, B:79:0x014e, B:90:0x016e, B:82:0x0157, B:85:0x0162, B:72:0x0133, B:75:0x013e, B:93:0x017f, B:95:0x0189, B:100:0x01a5, B:110:0x01c8, B:112:0x01d1, B:129:0x01f8, B:128:0x01f5, B:130:0x01f9, B:143:0x0227, B:177:0x02a6, B:176:0x02a3, B:101:0x01ad, B:109:0x01c5, B:122:0x01ec, B:121:0x01e9, B:117:0x01e3, B:102:0x01b2, B:103:0x01b4, B:105:0x01ba, B:108:0x01c1, B:172:0x029d, B:131:0x0201, B:141:0x0222, B:170:0x029a, B:169:0x0297, B:132:0x0206, B:140:0x021f, B:164:0x0290, B:163:0x028d, B:165:0x0291, B:124:0x01ef), top: B:194:0x00a9, outer: #4, inners: #0, #1, #2, #11 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0131  */
    public static x9.a a(f0 f0Var) {
        byte[] byteArray;
        AreaConfig areaConfig;
        int i9;
        int iOptInt;
        long j2;
        boolean z10 = false;
        if (q8.a.c == ChannelMode.DRS && !t8.a.a()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AtomicLong atomicLong = f13411a;
            long j3 = atomicLong.get();
            long j4 = jCurrentTimeMillis - j3;
            AtomicInteger atomicInteger = f13412b;
            if (j4 < 30000 || !atomicLong.compareAndSet(j3, jCurrentTimeMillis)) {
                atomicInteger.incrementAndGet();
            } else {
                int andSet = atomicInteger.getAndSet(0);
                if (andSet > 0) {
                    d.k("OK_HTTP", "doHttp blocked by net gate, suppressed=" + andSet);
                } else {
                    d.k("OK_HTTP", "doHttp blocked by net gate");
                }
                String str = "doHttp blocked by net gate, url=" + f0Var.d();
                if (d.b()) {
                    d.d(4, "OK_HTTP", str, null);
                }
            }
            return x9.a.a(5);
        }
        String strA = f0Var.a("X-Accept-Format");
        boolean zEquals = "json-gzip".equals(strA);
        d.j("OK_HTTP", dc.a.i(new StringBuilder("Response deserialization mode: "), zEquals ? "JSON" : "Protobuf", " (X-Accept-Format=", strA, ")"));
        try {
            k0 k0VarF = ((i) b.f13410a.newCall(f0Var)).f();
            long j10 = 0;
            m0 m0Var = k0VarF.f12211g;
            try {
                if (m0Var == null) {
                    int iB = k0VarF.b();
                    String strC = k0.c("Retry-After", k0VarF);
                    if (strC == null) {
                        j2 = 0;
                    } else {
                        String strTrim = strC.trim();
                        if (strTrim.isEmpty()) {
                            j2 = 0;
                        } else {
                            try {
                                long j11 = Long.parseLong(strTrim);
                                if (j11 <= 0) {
                                    j2 = 0;
                                } else {
                                    j2 = j11 * 1000;
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    x9.a aVar = new x9.a(iB, null, iB, null, false, j2);
                    k0VarF.close();
                    return aVar;
                }
                if (!k0VarF.d()) {
                    int iB2 = k0VarF.b();
                    String strE = m0Var.e();
                    if (iB2 >= 500 && iB2 < 600 && strE != null) {
                        String strTrim2 = strE.trim();
                        if (!strTrim2.isEmpty() && strTrim2.startsWith("{")) {
                            try {
                                JSONObject jSONObject = new JSONObject(strTrim2);
                                if (jSONObject.has(CommandMessage.CODE) && jSONObject.has("msg")) {
                                    z10 = true;
                                }
                            } catch (Exception unused2) {
                            }
                        }
                    }
                    boolean z11 = z10;
                    if (z11) {
                        if (strE == null) {
                            iOptInt = iB2;
                        } else {
                            String strTrim3 = strE.trim();
                            if (strTrim3.startsWith("{")) {
                                try {
                                    iOptInt = new JSONObject(strTrim3).optInt(CommandMessage.CODE, iB2);
                                    if (iOptInt <= 0) {
                                        iOptInt = iB2;
                                    }
                                } catch (Exception unused3) {
                                }
                            } else {
                                iOptInt = iB2;
                            }
                        }
                        i9 = iOptInt;
                    } else {
                        i9 = iB2;
                    }
                    String strC2 = k0.c("Retry-After", k0VarF);
                    if (strC2 != null) {
                        String strTrim4 = strC2.trim();
                        if (!strTrim4.isEmpty()) {
                            try {
                                long j12 = Long.parseLong(strTrim4);
                                if (j12 > 0) {
                                    j10 = j12 * 1000;
                                }
                            } catch (NumberFormatException unused4) {
                            }
                        }
                    }
                    x9.a aVar2 = new x9.a(i9, null, iB2, null, z11, j10);
                    k0VarF.close();
                    return aVar2;
                }
                if (m0Var.a() == 0) {
                    x9.a aVar3 = new x9.a(200, null, 200, null, false, 0L);
                    k0VarF.close();
                    return aVar3;
                }
                if (zEquals) {
                    InputStream inputStream = m0Var.d().inputStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i10 = inputStream.read(bArr);
                                if (i10 == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i10);
                                if (inputStream != null) {
                                    throw th;
                                }
                                try {
                                    inputStream.close();
                                    throw th;
                                } catch (Throwable th) {
                                    th.addSuppressed(th);
                                    throw th;
                                }
                            }
                            byteArray = byteArrayOutputStream.toByteArray();
                            byteArrayOutputStream.close();
                            inputStream.close();
                            int iB3 = b(byteArray);
                            if (iB3 > 0) {
                                x9.a aVar4 = new x9.a(iB3, null, 200, null, true, 0L);
                                k0VarF.close();
                                return aVar4;
                            }
                        } catch (Throwable th2) {
                            try {
                                byteArrayOutputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (Throwable th4) {
                        if (inputStream != null) {
                            throw th4;
                        }
                        inputStream.close();
                        throw th4;
                        d.i("OK_HTTP", "doHttp network error: " + v8.c.a(e));
                        d.g("OK_HTTP", "doHttp network error stack", e);
                        return new x9.a(4, null, 0, e, false, 0L);
                    }
                } else {
                    InputStream inputStream2 = m0Var.d().inputStream();
                    try {
                        GZIPInputStream gZIPInputStream = new GZIPInputStream(inputStream2);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                byte[] bArr2 = new byte[4096];
                                while (true) {
                                    int i11 = gZIPInputStream.read(bArr2);
                                    if (i11 == -1) {
                                        break;
                                    }
                                    byteArrayOutputStream2.write(bArr2, 0, i11);
                                    try {
                                        gZIPInputStream.close();
                                        throw th;
                                    } catch (Throwable th5) {
                                        th.addSuppressed(th5);
                                        throw th;
                                    }
                                }
                                byteArray = byteArrayOutputStream2.toByteArray();
                                byteArrayOutputStream2.close();
                                gZIPInputStream.close();
                                if (inputStream2 != null) {
                                    inputStream2.close();
                                }
                            } catch (Throwable th6) {
                                try {
                                    byteArrayOutputStream2.close();
                                    throw th6;
                                } catch (Throwable th7) {
                                    th6.addSuppressed(th7);
                                    throw th6;
                                }
                            }
                        } catch (Throwable th8) {
                            gZIPInputStream.close();
                            throw th8;
                        }
                    } catch (Throwable th9) {
                        if (inputStream2 == null) {
                            throw th9;
                        }
                        try {
                            inputStream2.close();
                            throw th9;
                        } catch (Throwable th10) {
                            th9.addSuppressed(th10);
                            throw th9;
                        }
                        d.i("OK_HTTP", "doHttp network error: " + v8.c.a(e));
                        d.g("OK_HTTP", "doHttp network error stack", e);
                        return new x9.a(4, null, 0, e, false, 0L);
                    }
                }
                k0VarF.close();
                try {
                    if (zEquals) {
                        d.j("OK_HTTP", "Deserializing response using JSON mode");
                        areaConfig = (AreaConfig) z9.a.a(byteArray);
                    } else {
                        d.j("OK_HTTP", "Deserializing response using Protobuf mode");
                        areaConfig = (AreaConfig) e.o0(byteArray);
                    }
                    return new x9.a(200, areaConfig, 200, null, false, 0L);
                } catch (Exception e3) {
                    d.i("OK_HTTP", "doHttp deserialization FAILED: " + v8.c.a(e3));
                    d.g("OK_HTTP", "doHttp deserialization FAILED stack", e3);
                    return new x9.a(3, null, 0, e3, false, 0L);
                }
            } catch (Throwable th11) {
                try {
                    k0VarF.close();
                    throw th11;
                } catch (Throwable th12) {
                    th11.addSuppressed(th12);
                    throw th11;
                }
            }
        } catch (IOException e10) {
            d.i("OK_HTTP", "doHttp network error: " + v8.c.a(e10));
            d.g("OK_HTTP", "doHttp network error stack", e10);
            return new x9.a(4, null, 0, e10, false, 0L);
        }
        d.i("OK_HTTP", "doHttp network error: " + v8.c.a(e10));
        d.g("OK_HTTP", "doHttp network error stack", e10);
        return new x9.a(4, null, 0, e10, false, 0L);
    }

    public static int b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr2;
        if (bArr != null && bArr.length != 0) {
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                    try {
                        byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            bArr2 = new byte[4096];
                            String strTrim = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name()).trim();
                            if (!strTrim.startsWith("{")) {
                                byteArrayOutputStream.close();
                                gZIPInputStream.close();
                                byteArrayInputStream.close();
                                return 0;
                            }
                            JSONObject jSONObject = new JSONObject(strTrim);
                            if (jSONObject.has(CommandMessage.CODE) && jSONObject.has("msg")) {
                                int iOptInt = jSONObject.optInt(CommandMessage.CODE, 0);
                                if (iOptInt == 0 || iOptInt == 200) {
                                    iOptInt = 0;
                                }
                                byteArrayOutputStream.close();
                                gZIPInputStream.close();
                                byteArrayInputStream.close();
                                return iOptInt;
                            }
                            byteArrayOutputStream.close();
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            return 0;
                        } catch (Throwable th) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        gZIPInputStream.close();
                        throw th3;
                    }
                    try {
                        while (true) {
                            int i9 = gZIPInputStream.read(bArr2);
                            if (i9 == -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr2, 0, i9);
                            gZIPInputStream.close();
                            throw th3;
                        }
                        gZIPInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                } catch (Throwable th5) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }
}
