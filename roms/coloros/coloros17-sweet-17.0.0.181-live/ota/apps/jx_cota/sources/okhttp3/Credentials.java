package okhttp3;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import ka.i;
import okio.ByteString;
import okio.a;

/* JADX INFO: loaded from: classes.dex */
public final class Credentials {
    public static final Credentials INSTANCE = new Credentials();

    private Credentials() {
    }

    public static final String basic(String str, String str2) {
        i.e(str, "username");
        i.e(str2, "password");
        return basic$default(str, str2, null, 4, null);
    }

    public static /* synthetic */ String basic$default(String str, String str2, Charset charset, int i7, Object obj) {
        if ((i7 & 4) != 0) {
            charset = StandardCharsets.ISO_8859_1;
            i.d(charset, "ISO_8859_1");
        }
        return basic(str, str2, charset);
    }

    public static final String basic(String str, String str2, Charset charset) {
        i.e(str, "username");
        i.e(str2, "password");
        i.e(charset, "charset");
        return a.k("Basic ", ByteString.Companion.encodeString(str + ':' + str2, charset).base64());
    }
}
