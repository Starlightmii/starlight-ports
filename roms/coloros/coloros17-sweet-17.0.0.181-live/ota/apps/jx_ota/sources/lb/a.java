package lb;

import android.util.Base64;
import android.util.Log;
import com.heytap.mspsdk.constants.Constants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f11438a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f11439b;
    public static final String c;
    public static final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f11440e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f11441f;

    static {
        a("T1BQTw==");
        a("T25lUGx1cw==");
        a("cmVhbG1l");
        a(Constants.ROM_OS_VERSION);
        a("cm8uYnVpbGQudmVyc2lvbi5vcGx1c3JvbQ==");
        a("b3Bwby5kY3MuZW5hYmxlLmFub255bW91cw==");
        a("b3Bwby52ZXJzaW9uLmV4cA==");
        f11438a = a("cm8ub3Bwby5yZWdpb25tYXJr");
        f11439b = a("cm8udmVuZG9yLm9wbHVzLnJlZ2lvbm1hcms=");
        c = a("cm8ub3BsdXMucGlwZWxpbmUucmVnaW9u");
        d = a("cGVyc2lzdC5zeXMub3Bwby5yZWdpb24=");
        f11440e = a("cGVyc2lzdC5zeXMub3BsdXMucmVnaW9u");
        f11441f = a("cGVyc2lzdC5zeXMub2VtLnJlZ2lvbg==");
        a("Y29tLm9uZXBsdXMubW9iaWxlcGhvbmU=");
        a("Y29tLm9uZXBsdXMubW9iaWxlcGhvbmU=");
    }

    public static String a(String str) {
        if (str.length() == 0) {
            return "";
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            j.f(bArrDecode, "decode(this, Base64.DEFAULT)");
            Charset UTF_8 = StandardCharsets.UTF_8;
            j.f(UTF_8, "UTF_8");
            return new String(bArrDecode, UTF_8);
        } catch (Throwable th) {
            Log.e("Constants", th.getMessage(), th);
            return "";
        }
    }
}
