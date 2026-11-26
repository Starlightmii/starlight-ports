package com.oplus.port.compat;

import java.security.Provider;
import java.util.LinkedHashSet;
import java.util.Set;
import k.f;

/* JADX INFO: loaded from: classes.dex */
public final class CompatProvider extends Provider {
    public final Provider a;
    public final f b;

    public CompatProvider(Provider provider, boolean z) {
        super(provider.getName(), provider.getVersion(), provider.getInfo());
        this.a = provider;
        f fVar = new f(this, provider, z);
        this.b = fVar;
        putAll(provider);
        putService(fVar);
    }

    public ClassLoader getProviderClassLoader() {
        return CompatProvider.class.getClassLoader();
    }

    @Override // java.security.Provider
    public final synchronized Provider.Service getService(String str, String str2) {
        if ("KeyStore".equals(str) && "AndroidKeyStore".equals(str2)) {
            return this.b;
        }
        Provider.Service service = this.a.getService(str, str2);
        if (service != null) {
            return service;
        }
        return super.getService(str, str2);
    }

    @Override // java.security.Provider
    public final synchronized Set getServices() {
        LinkedHashSet linkedHashSet;
        try {
            linkedHashSet = new LinkedHashSet();
            linkedHashSet.add(this.b);
            for (Provider.Service service : this.a.getServices()) {
                if (!"KeyStore".equals(service.getType()) || !"AndroidKeyStore".equals(service.getAlgorithm())) {
                    linkedHashSet.add(service);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return linkedHashSet;
    }
}
