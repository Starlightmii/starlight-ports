package okhttp3.internal.cache;

import okhttp3.j0;
import okhttp3.k0;

/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final k0 a(k0 k0Var) {
        if ((k0Var != null ? k0Var.f12211g : null) == null) {
            return k0Var;
        }
        j0 j0VarE = k0Var.e();
        j0VarE.f12196g = null;
        return j0VarE.a();
    }

    public static boolean b(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }
}
