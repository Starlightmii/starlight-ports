package s8;

import android.util.Base64;
import com.heytap.mspsdk.constants.Constants;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f13035a = a("T1BQTw==");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f13036b = a("T25lUGx1cw==");
    public static final String c = a("cmVhbG1l");
    public static final String d = a(Constants.ROM_OS_VERSION);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f13037e = a("cm8uYnVpbGQudmVyc2lvbi5vcGx1c3JvbQ==");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f13038f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f13039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f13040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f13041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f13042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f13043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f13044l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f13045m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f13046n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f13047o;

    static {
        a("b3Bwby5kY3MuZW5hYmxlLmFub255bW91cw==");
        a("b3Bwby52ZXJzaW9uLmV4cA==");
        f13038f = a("cm8ub3Bwby5yZWdpb25tYXJr");
        f13039g = a("cm8ub3BsdXMucmVnaW9ubWFyaw==");
        f13040h = a("cm8udmVuZG9yLm9wbHVzLnJlZ2lvbm1hcms=");
        f13041i = a("cm8udmVuZG9yLm9wcG8ucmVnaW9ubWFyaw==");
        f13042j = a("cm8ub3BsdXMucGlwZWxpbmUucmVnaW9u");
        f13043k = a("cm8uYm9vdC5yZWdpb25tYXJr");
        f13044l = a("cGVyc2lzdC5zeXMub3Bwby5yZWdpb24=");
        f13045m = a("cGVyc2lzdC5zeXMub3BsdXMucmVnaW9u");
        f13046n = a("cGVyc2lzdC5zeXMub2VtLnJlZ2lvbg==");
        f13047o = a("Y29tLm9uZXBsdXMubW9iaWxlcGhvbmU=");
        a("Y29tLm9uZXBsdXMubW9iaWxlcGhvbmU=");
    }

    public static String a(String str) {
        try {
            return new String(Base64.decode(str, 0), "UTF-8");
        } catch (Exception unused) {
            return "";
        }
    }
}
