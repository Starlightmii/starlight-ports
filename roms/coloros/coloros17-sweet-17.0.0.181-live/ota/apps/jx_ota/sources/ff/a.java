package ff;

import com.platform.usercenter.network.header.HeaderConstant;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f8938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f8939b;
    public static final Charset c;
    public static final Charset d;

    static {
        Charset.forName(HeaderConstant.DEFAULT_CONTENT_CHARSET);
        Charset.forName("US-ASCII");
        f8938a = Charset.forName("UTF-16");
        f8939b = Charset.forName("UTF-16BE");
        c = Charset.forName("UTF-16LE");
        d = Charset.forName("UTF-8");
    }
}
