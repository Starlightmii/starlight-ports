package z9;

import com.google.gson.b;
import com.google.gson.c;
import com.oppo.obus.common.configmetadata.core.entity.AreaConfig;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufDeserializationException;
import com.oppo.obus.common.configmetadata.core.exception.ProtobufSerializationException;
import com.oppo.obus.common.report.core.entity.v32.Message;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import v8.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f13810a;

    static {
        c cVar = new c();
        cVar.f6948g = true;
        f13810a = cVar.a();
    }

    public static Object a(byte[] bArr) {
        d.j("GsonSerializer", "========== JSON Deserialize Start ==========");
        if (bArr == null) {
            d.i("GsonSerializer", "Deserialize FAILED: input bytes is null, target class: ".concat(AreaConfig.class.getName()));
            return null;
        }
        d.j("GsonSerializer", "Target class: ".concat(AreaConfig.class.getName()));
        d.j("GsonSerializer", "Compressed bytes length: " + bArr.length);
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(gZIPInputStream, StandardCharsets.UTF_8);
                    try {
                        StringBuilder sb2 = new StringBuilder();
                        char[] cArr = new char[4096];
                        while (true) {
                            int i9 = inputStreamReader.read(cArr);
                            if (i9 <= 0) {
                                break;
                            }
                            sb2.append(cArr, 0, i9);
                            try {
                                gZIPInputStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                            throw th;
                        }
                        String string = sb2.toString();
                        inputStreamReader.close();
                        gZIPInputStream.close();
                        byteArrayInputStream.close();
                        d.e("GsonSerializer", "Decompressed JSON length: " + string.length());
                        String str = "JSON preview (full): " + string;
                        if (d.c()) {
                            d.d(2, "GsonSerializer", str, null);
                        }
                        Object objC = f13810a.c(string, AreaConfig.class);
                        d.j("GsonSerializer", "Deserialization SUCCESS");
                        d.j("GsonSerializer", "Result object: " + objC);
                        d.j("GsonSerializer", "========== JSON Deserialize End ==========");
                        return objC;
                    } catch (Throwable th2) {
                        try {
                            inputStreamReader.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                        throw th2;
                    }
                } catch (Throwable th4) {
                    gZIPInputStream.close();
                    throw th4;
                }
            } catch (Throwable th5) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th6) {
                    th5.addSuppressed(th6);
                }
                throw th5;
            }
        } catch (IOException e3) {
            d.i("GsonSerializer", "========== JSON Deserialize FAILED ==========");
            d.i("GsonSerializer", "Target class: ".concat(AreaConfig.class.getName()));
            d.i("GsonSerializer", "Compressed bytes length: " + bArr.length);
            d.i("GsonSerializer", "IOException (GZIP decompression error): " + v8.c.a(e3));
            d.g("GsonSerializer", "JSON Deserialize FAILED (GZIP) stack", e3);
            throw new ProtobufDeserializationException("JSON deserialization failed for class " + AreaConfig.class.getName() + " (GZIP decompression error): " + v8.c.a(e3), e3);
        } catch (Exception e10) {
            d.i("GsonSerializer", "========== JSON Deserialize FAILED ==========");
            d.i("GsonSerializer", "Target class: ".concat(AreaConfig.class.getName()));
            d.i("GsonSerializer", "Exception (JSON parsing error): " + v8.c.a(e10));
            d.g("GsonSerializer", "JSON Deserialize FAILED (JSON) stack", e10);
            throw new ProtobufDeserializationException("JSON deserialization failed for class " + AreaConfig.class.getName() + " (JSON parsing error): " + v8.c.a(e10), e10);
        }
    }

    public static byte[] b(Message message) {
        if (message == null) {
            d.k("GsonSerializer", "trySerialize: target is null");
            return null;
        }
        Class<?> cls = message.getClass();
        d.j("GsonSerializer", "========== JSON Serialize Start ==========");
        d.j("GsonSerializer", "Target class: ".concat(cls.getName()));
        try {
            String strJ = f13810a.j(message);
            d.e("GsonSerializer", "JSON string length: " + strJ.length());
            String strConcat = "JSON preview (full): ".concat(strJ);
            if (d.c()) {
                d.d(2, "GsonSerializer", strConcat, null);
            }
            Charset charset = StandardCharsets.UTF_8;
            byte[] bytes = strJ.getBytes(charset);
            d.e("GsonSerializer", "JSON bytes length: " + bytes.length);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bytes.length);
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(gZIPOutputStream, charset);
                try {
                    outputStreamWriter.write(strJ);
                    outputStreamWriter.close();
                    gZIPOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    d.j("GsonSerializer", "Serialization SUCCESS");
                    d.j("GsonSerializer", "Compressed bytes length: " + byteArray.length + " (compression ratio: " + String.format("%.2f", Double.valueOf((((double) byteArray.length) / ((double) bytes.length)) * 100.0d)) + "%)");
                    d.j("GsonSerializer", "========== JSON Serialize End ==========");
                    return byteArray;
                } catch (Throwable th) {
                    try {
                        outputStreamWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    gZIPOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e3) {
            d.i("GsonSerializer", "========== JSON Serialize FAILED ==========");
            d.i("GsonSerializer", "Target class: ".concat(cls.getName()));
            d.i("GsonSerializer", "Exception: " + v8.c.a(e3));
            d.g("GsonSerializer", "JSON Serialize FAILED stack", e3);
            throw new ProtobufSerializationException("JSON serialization failed for class " + cls.getName() + ": " + v8.c.a(e3), e3);
        }
    }
}
