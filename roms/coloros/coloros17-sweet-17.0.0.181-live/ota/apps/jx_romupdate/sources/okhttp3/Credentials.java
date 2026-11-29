package okhttp3;

import defpackage.k3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-b565cb26f39f3c231e5f1151eb1cd89d1c12d6915f88cf936615615b1226768a */
/* JADX INFO: loaded from: classes.dex */
public final class Credentials {
    private Credentials() {
    }

    public static String basic(String str, String str2, Charset charset) {
        String str3 = str + ":" + str2;
        char[] cArr = ByteString.d;
        if (charset == null) {
            k3.w("charset == null");
            return null;
        }
        return "Basic " + new ByteString(str3.getBytes(charset)).a();
    }

    public static String basic(String str, String str2) {
        return basic(str, str2, StandardCharsets.ISO_8859_1);
    }
}
