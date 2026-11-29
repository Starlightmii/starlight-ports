package b2;

import java.security.PrivilegedAction;

/* JADX INFO: loaded from: classes.dex */
public final class a implements PrivilegedAction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2437a;

    @Override // java.security.PrivilegedAction
    public final Object run() {
        switch (this.f2437a) {
            case 0:
                return b.class.getProtectionDomain();
            default:
                ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                return contextClassLoader != null ? contextClassLoader.getResourceAsStream("fastjson.properties") : ClassLoader.getSystemResourceAsStream("fastjson.properties");
        }
    }
}
