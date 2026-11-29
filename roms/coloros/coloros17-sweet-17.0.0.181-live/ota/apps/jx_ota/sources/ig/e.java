package ig;

import javax.net.ssl.SSLSocket;
import kotlin.text.v;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements k {
    @Override // ig.k
    public final boolean a(SSLSocket sSLSocket) {
        return v.U(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // ig.k
    public final m b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new f(superclass);
    }
}
