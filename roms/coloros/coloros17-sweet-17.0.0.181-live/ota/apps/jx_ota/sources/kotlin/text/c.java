package kotlin.text;

import com.platform.usercenter.network.header.HeaderConstant;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f10965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Charset f10966b;
    public static volatile Charset c;

    static {
        Charset charsetForName = Charset.forName("UTF-8");
        kotlin.jvm.internal.j.f(charsetForName, "forName(...)");
        f10965a = charsetForName;
        kotlin.jvm.internal.j.f(Charset.forName("UTF-16"), "forName(...)");
        kotlin.jvm.internal.j.f(Charset.forName("UTF-16BE"), "forName(...)");
        kotlin.jvm.internal.j.f(Charset.forName("UTF-16LE"), "forName(...)");
        kotlin.jvm.internal.j.f(Charset.forName("US-ASCII"), "forName(...)");
        kotlin.jvm.internal.j.f(Charset.forName(HeaderConstant.DEFAULT_CONTENT_CHARSET), "forName(...)");
    }
}
