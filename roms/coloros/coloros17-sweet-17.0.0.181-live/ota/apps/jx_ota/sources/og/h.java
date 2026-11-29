package og;

import java.io.File;
import org.apache.commons.io.StandardLineSeparator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f12065a;

    static {
        char c = File.separatorChar;
        f12065a = new byte[0];
        System.lineSeparator();
        StandardLineSeparator.LF.getString();
        StandardLineSeparator.CRLF.getString();
        ThreadLocal.withInitial(new com.google.common.math.i(1));
        ThreadLocal.withInitial(new com.google.common.math.i(2));
    }
}
