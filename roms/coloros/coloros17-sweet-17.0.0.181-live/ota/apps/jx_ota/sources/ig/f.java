package ig;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes2.dex */
public class f implements m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f9975f = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f9976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Method f9977b;
    public final Method c;
    public final Method d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f9978e;

    public f(Class cls) throws NoSuchMethodException {
        this.f9976a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        kotlin.jvm.internal.j.f(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f9977b = declaredMethod;
        this.c = cls.getMethod("setHostname", String.class);
        this.d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f9978e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // ig.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f9976a.isInstance(sSLSocket);
    }

    @Override // ig.m
    public final String b(SSLSocket sSLSocket) {
        if (!this.f9976a.isInstance(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
            if (bArr != null) {
                return new String(bArr, kotlin.text.c.f10965a);
            }
            return null;
        } catch (IllegalAccessException e3) {
            throw new AssertionError(e3);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if ((cause instanceof NullPointerException) && kotlin.jvm.internal.j.b(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e10);
        }
    }

    @Override // ig.m
    public X509TrustManager c(SSLSocketFactory sslSocketFactory) {
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        return null;
    }

    @Override // ig.m
    public boolean d(SSLSocketFactory sslSocketFactory) {
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        return false;
    }

    @Override // ig.m
    public final boolean e() {
        int i9 = hg.b.c;
        return false;
    }

    @Override // ig.m
    public final void f(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.j.g(protocols, "protocols");
        if (this.f9976a.isInstance(sSLSocket)) {
            try {
                this.f9977b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                Method method = this.f9978e;
                hg.m mVar = hg.m.f9729a;
                method.invoke(sSLSocket, re.c.l(protocols));
            } catch (IllegalAccessException e3) {
                throw new AssertionError(e3);
            } catch (InvocationTargetException e10) {
                throw new AssertionError(e10);
            }
        }
    }
}
