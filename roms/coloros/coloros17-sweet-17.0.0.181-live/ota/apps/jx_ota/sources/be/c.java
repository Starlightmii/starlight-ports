package be;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f2652a;

    static {
        Charset charset = StandardCharsets.UTF_8;
        f2652a = new String(Base64.decode("Y29tLmNvbG9yb3Muc2F1LmRi".getBytes(charset), 2), charset);
    }
}
