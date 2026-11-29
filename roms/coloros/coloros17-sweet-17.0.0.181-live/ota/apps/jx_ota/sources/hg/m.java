package hg;

import android.util.Log;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes2.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile m f9729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f9730b;

    /* JADX WARN: Code duplicated, block: B:23:0x006c A[PHI: r0
      0x006c: PHI (r0v33 hg.m) = (r0v15 hg.m), (r0v17 hg.m), (r0v23 hg.m), (r0v27 hg.m), (r0v31 hg.m), (r0v42 hg.m) binds: [B:52:0x00da, B:64:0x014f, B:46:0x00cc, B:38:0x00ac, B:30:0x008c, B:21:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:40:0x00af  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:64:0x014f  */
    static {
        m mVar;
        String jvmVersion;
        m iVar = null;
        if (re.c.F()) {
            for (Map.Entry entry : ig.c.f9973b.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                Logger logger = Logger.getLogger(str);
                if (ig.c.f9972a.add(logger)) {
                    logger.setUseParentHandlers(false);
                    logger.setLevel(Log.isLoggable(str2, 3) ? Level.FINE : Log.isLoggable(str2, 4) ? Level.INFO : Level.WARNING);
                    logger.addHandler(ig.d.f9974a);
                }
            }
            mVar = a.d ? new a() : null;
            if (mVar == null) {
                int i9 = b.c;
                kotlin.jvm.internal.j.d(null);
            } else {
                iVar = mVar;
            }
        } else if ("Conscrypt".equals(Security.getProviders()[0].getName())) {
            mVar = g.d ? new g() : null;
            if (mVar != null) {
                iVar = mVar;
            } else if (!"BC".equals(Security.getProviders()[0].getName())) {
                if (d.d) {
                    mVar = new d();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                    if (l.d) {
                        mVar = new l();
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        iVar = mVar;
                    } else {
                        if (j.c) {
                            mVar = new j();
                        } else {
                            mVar = null;
                        }
                        if (mVar != null) {
                            iVar = mVar;
                        } else {
                            jvmVersion = System.getProperty("java.specification.version", "unknown");
                            kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                            if (Integer.parseInt(jvmVersion) < 9) {
                                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                                Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                                Class<?> clientProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                                Class<?> serverProviderClass = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                                Method putMethod = cls.getMethod("put", SSLSocket.class, cls2);
                                Method getMethod = cls.getMethod("get", SSLSocket.class);
                                Method removeMethod = cls.getMethod("remove", SSLSocket.class);
                                kotlin.jvm.internal.j.f(putMethod, "putMethod");
                                kotlin.jvm.internal.j.f(getMethod, "getMethod");
                                kotlin.jvm.internal.j.f(removeMethod, "removeMethod");
                                kotlin.jvm.internal.j.f(clientProviderClass, "clientProviderClass");
                                kotlin.jvm.internal.j.f(serverProviderClass, "serverProviderClass");
                                iVar = new i(putMethod, getMethod, removeMethod, clientProviderClass, serverProviderClass);
                            }
                            if (iVar == null) {
                                mVar = new m();
                                iVar = mVar;
                            }
                        }
                    }
                } else {
                    if (j.c) {
                        mVar = new j();
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        iVar = mVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                        kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls3 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls4 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass2 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod2 = cls3.getMethod("put", SSLSocket.class, cls4);
                            Method getMethod2 = cls3.getMethod("get", SSLSocket.class);
                            Method removeMethod2 = cls3.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.j.f(putMethod2, "putMethod");
                            kotlin.jvm.internal.j.f(getMethod2, "getMethod");
                            kotlin.jvm.internal.j.f(removeMethod2, "removeMethod");
                            kotlin.jvm.internal.j.f(clientProviderClass2, "clientProviderClass");
                            kotlin.jvm.internal.j.f(serverProviderClass2, "serverProviderClass");
                            iVar = new i(putMethod2, getMethod2, removeMethod2, clientProviderClass2, serverProviderClass2);
                        }
                        if (iVar == null) {
                            mVar = new m();
                            iVar = mVar;
                        }
                    }
                }
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (j.c) {
                    mVar = new j();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                    kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls5 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls6 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass3 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod3 = cls5.getMethod("put", SSLSocket.class, cls6);
                        Method getMethod3 = cls5.getMethod("get", SSLSocket.class);
                        Method removeMethod3 = cls5.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.j.f(putMethod3, "putMethod");
                        kotlin.jvm.internal.j.f(getMethod3, "getMethod");
                        kotlin.jvm.internal.j.f(removeMethod3, "removeMethod");
                        kotlin.jvm.internal.j.f(clientProviderClass3, "clientProviderClass");
                        kotlin.jvm.internal.j.f(serverProviderClass3, "serverProviderClass");
                        iVar = new i(putMethod3, getMethod3, removeMethod3, clientProviderClass3, serverProviderClass3);
                    }
                    if (iVar == null) {
                        mVar = new m();
                        iVar = mVar;
                    }
                }
            } else {
                if (l.d) {
                    mVar = new l();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else {
                    if (j.c) {
                        mVar = new j();
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        iVar = mVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                        kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls7 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls8 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass4 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod4 = cls7.getMethod("put", SSLSocket.class, cls8);
                            Method getMethod4 = cls7.getMethod("get", SSLSocket.class);
                            Method removeMethod4 = cls7.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.j.f(putMethod4, "putMethod");
                            kotlin.jvm.internal.j.f(getMethod4, "getMethod");
                            kotlin.jvm.internal.j.f(removeMethod4, "removeMethod");
                            kotlin.jvm.internal.j.f(clientProviderClass4, "clientProviderClass");
                            kotlin.jvm.internal.j.f(serverProviderClass4, "serverProviderClass");
                            iVar = new i(putMethod4, getMethod4, removeMethod4, clientProviderClass4, serverProviderClass4);
                        }
                        if (iVar == null) {
                            mVar = new m();
                            iVar = mVar;
                        }
                    }
                }
            }
        } else if (!"BC".equals(Security.getProviders()[0].getName())) {
            if (d.d) {
                mVar = new d();
            } else {
                mVar = null;
            }
            if (mVar != null) {
                iVar = mVar;
            } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
                if (j.c) {
                    mVar = new j();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                    kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls9 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls10 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass5 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod5 = cls9.getMethod("put", SSLSocket.class, cls10);
                        Method getMethod5 = cls9.getMethod("get", SSLSocket.class);
                        Method removeMethod5 = cls9.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.j.f(putMethod5, "putMethod");
                        kotlin.jvm.internal.j.f(getMethod5, "getMethod");
                        kotlin.jvm.internal.j.f(removeMethod5, "removeMethod");
                        kotlin.jvm.internal.j.f(clientProviderClass5, "clientProviderClass");
                        kotlin.jvm.internal.j.f(serverProviderClass5, "serverProviderClass");
                        iVar = new i(putMethod5, getMethod5, removeMethod5, clientProviderClass5, serverProviderClass5);
                    }
                    if (iVar == null) {
                        mVar = new m();
                        iVar = mVar;
                    }
                }
            } else {
                if (l.d) {
                    mVar = new l();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else {
                    if (j.c) {
                        mVar = new j();
                    } else {
                        mVar = null;
                    }
                    if (mVar != null) {
                        iVar = mVar;
                    } else {
                        jvmVersion = System.getProperty("java.specification.version", "unknown");
                        kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                        if (Integer.parseInt(jvmVersion) < 9) {
                            Class<?> cls11 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls12 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass6 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod6 = cls11.getMethod("put", SSLSocket.class, cls12);
                            Method getMethod6 = cls11.getMethod("get", SSLSocket.class);
                            Method removeMethod6 = cls11.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.j.f(putMethod6, "putMethod");
                            kotlin.jvm.internal.j.f(getMethod6, "getMethod");
                            kotlin.jvm.internal.j.f(removeMethod6, "removeMethod");
                            kotlin.jvm.internal.j.f(clientProviderClass6, "clientProviderClass");
                            kotlin.jvm.internal.j.f(serverProviderClass6, "serverProviderClass");
                            iVar = new i(putMethod6, getMethod6, removeMethod6, clientProviderClass6, serverProviderClass6);
                        }
                        if (iVar == null) {
                            mVar = new m();
                            iVar = mVar;
                        }
                    }
                }
            }
        } else if ("OpenJSSE".equals(Security.getProviders()[0].getName())) {
            if (j.c) {
                mVar = new j();
            } else {
                mVar = null;
            }
            if (mVar != null) {
                iVar = mVar;
            } else {
                jvmVersion = System.getProperty("java.specification.version", "unknown");
                try {
                    kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        try {
                            Class<?> cls13 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                            Class<?> cls14 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                            Class<?> clientProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                            Class<?> serverProviderClass7 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                            Method putMethod7 = cls13.getMethod("put", SSLSocket.class, cls14);
                            Method getMethod7 = cls13.getMethod("get", SSLSocket.class);
                            Method removeMethod7 = cls13.getMethod("remove", SSLSocket.class);
                            kotlin.jvm.internal.j.f(putMethod7, "putMethod");
                            kotlin.jvm.internal.j.f(getMethod7, "getMethod");
                            kotlin.jvm.internal.j.f(removeMethod7, "removeMethod");
                            kotlin.jvm.internal.j.f(clientProviderClass7, "clientProviderClass");
                            kotlin.jvm.internal.j.f(serverProviderClass7, "serverProviderClass");
                            iVar = new i(putMethod7, getMethod7, removeMethod7, clientProviderClass7, serverProviderClass7);
                        } catch (ClassNotFoundException | NoSuchMethodException unused) {
                        }
                    }
                } catch (NumberFormatException unused2) {
                }
                if (iVar == null) {
                    mVar = new m();
                    iVar = mVar;
                }
            }
        } else {
            if (l.d) {
                mVar = new l();
            } else {
                mVar = null;
            }
            if (mVar != null) {
                iVar = mVar;
            } else {
                if (j.c) {
                    mVar = new j();
                } else {
                    mVar = null;
                }
                if (mVar != null) {
                    iVar = mVar;
                } else {
                    jvmVersion = System.getProperty("java.specification.version", "unknown");
                    kotlin.jvm.internal.j.f(jvmVersion, "jvmVersion");
                    if (Integer.parseInt(jvmVersion) < 9) {
                        Class<?> cls15 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        Class<?> cls16 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null);
                        Class<?> clientProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null);
                        Class<?> serverProviderClass8 = Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null);
                        Method putMethod8 = cls15.getMethod("put", SSLSocket.class, cls16);
                        Method getMethod8 = cls15.getMethod("get", SSLSocket.class);
                        Method removeMethod8 = cls15.getMethod("remove", SSLSocket.class);
                        kotlin.jvm.internal.j.f(putMethod8, "putMethod");
                        kotlin.jvm.internal.j.f(getMethod8, "getMethod");
                        kotlin.jvm.internal.j.f(removeMethod8, "removeMethod");
                        kotlin.jvm.internal.j.f(clientProviderClass8, "clientProviderClass");
                        kotlin.jvm.internal.j.f(serverProviderClass8, "serverProviderClass");
                        iVar = new i(putMethod8, getMethod8, removeMethod8, clientProviderClass8, serverProviderClass8);
                    }
                    if (iVar == null) {
                        mVar = new m();
                        iVar = mVar;
                    }
                }
            }
        }
        f9729a = iVar;
        f9730b = Logger.getLogger(OkHttpClient.class.getName());
    }

    public static void f(int i9, String message, Throwable th) {
        kotlin.jvm.internal.j.g(message, "message");
        f9730b.log(i9 == 5 ? Level.WARNING : Level.INFO, message, th);
    }

    public void a(SSLSocket sSLSocket) {
    }

    public lg.c b(X509TrustManager trustManager) {
        kotlin.jvm.internal.j.g(trustManager, "trustManager");
        kotlin.jvm.internal.j.g(trustManager, "trustManager");
        X509Certificate[] acceptedIssuers = trustManager.getAcceptedIssuers();
        kotlin.jvm.internal.j.f(acceptedIssuers, "trustManager.acceptedIssuers");
        return new lg.a(new lg.b((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length)));
    }

    public void c(SSLSocket sSLSocket, String str, List protocols) {
        kotlin.jvm.internal.j.g(protocols, "protocols");
    }

    public String d(SSLSocket sSLSocket) {
        return null;
    }

    public boolean e(String hostname) {
        kotlin.jvm.internal.j.g(hostname, "hostname");
        return true;
    }

    public SSLContext g() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        kotlin.jvm.internal.j.f(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    public SSLSocketFactory h(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContextG = g();
            sSLContextG.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextG.getSocketFactory();
            kotlin.jvm.internal.j.f(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e3) {
            throw new AssertionError("No System TLS: " + e3, e3);
        }
    }

    public X509TrustManager i() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        kotlin.jvm.internal.j.d(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                kotlin.jvm.internal.j.e(trustManager, "null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return (X509TrustManager) trustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        kotlin.jvm.internal.j.f(string, "toString(this)");
        throw new IllegalStateException("Unexpected default trust managers: ".concat(string).toString());
    }

    public X509TrustManager j(SSLSocketFactory sslSocketFactory) throws IllegalAccessException {
        kotlin.jvm.internal.j.g(sslSocketFactory, "sslSocketFactory");
        try {
            Object objU = cg.b.u(Class.forName("sun.security.ssl.SSLContextImpl"), "context", sslSocketFactory);
            if (objU == null) {
                return null;
            }
            return (X509TrustManager) cg.b.u(X509TrustManager.class, "trustManager", objU);
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (RuntimeException e3) {
            if (e3.getClass().getName().equals("java.lang.reflect.InaccessibleObjectException")) {
                return null;
            }
            throw e3;
        }
    }

    public final String toString() {
        return getClass().getSimpleName();
    }
}
