package sa;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f9101a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Charset f9102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Charset f9103c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        ka.i.d(charsetForName, "forName(...)");
        f9101a = charsetForName;
        ka.i.d(Charset.forName("UTF-16"), "forName(...)");
        ka.i.d(Charset.forName("UTF-16BE"), "forName(...)");
        ka.i.d(Charset.forName("UTF-16LE"), "forName(...)");
        ka.i.d(Charset.forName("US-ASCII"), "forName(...)");
        ka.i.d(Charset.forName("ISO-8859-1"), "forName(...)");
    }
}
