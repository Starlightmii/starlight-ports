package okhttp3;

import java.security.cert.X509Certificate;
import okio.ByteString;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g {
    public static String a(X509Certificate certificate) {
        kotlin.jvm.internal.j.g(certificate, "certificate");
        StringBuilder sb2 = new StringBuilder("sha256/");
        ByteString.Companion companion = ByteString.INSTANCE;
        byte[] encoded = certificate.getPublicKey().getEncoded();
        kotlin.jvm.internal.j.f(encoded, "publicKey.encoded");
        sb2.append(ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha256().base64());
        return sb2.toString();
    }
}
