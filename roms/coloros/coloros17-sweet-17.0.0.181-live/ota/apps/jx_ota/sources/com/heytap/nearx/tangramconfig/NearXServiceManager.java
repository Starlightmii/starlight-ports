package com.heytap.nearx.tangramconfig;

import com.heytap.nearx.tangramconfig.api.ServiceProvider;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\t\u0010\nJ%\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lcom/heytap/nearx/tangramconfig/NearXServiceManager;", "Lcom/heytap/nearx/tangramconfig/api/ServiceProvider;", "<init>", "()V", "T", "Ljava/lang/Class;", "clazz", "impl", "Lkotlin/n;", "registerService", "(Ljava/lang/Class;Ljava/lang/Object;)V", "getService", "(Ljava/lang/Class;)Ljava/lang/Object;", "", "containService", "(Ljava/lang/Class;)Z", "", "", "", "serviceMap", "Ljava/util/Map;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class NearXServiceManager implements ServiceProvider {
    private final Map<String, Object> serviceMap = new ConcurrentHashMap();

    @Override // com.heytap.nearx.tangramconfig.api.ServiceProvider
    public <T> boolean containService(Class<T> clazz) {
        j.g(clazz, "clazz");
        return this.serviceMap.containsKey(clazz.getName());
    }

    @Override // com.heytap.nearx.tangramconfig.api.ServiceProvider
    public <T> T getService(Class<T> clazz) {
        j.g(clazz, "clazz");
        return (T) this.serviceMap.get(clazz.getName());
    }

    @Override // com.heytap.nearx.tangramconfig.api.ServiceProvider
    public <T> void registerService(Class<T> clazz, T impl) {
        j.g(clazz, "clazz");
        if (impl == null) {
            return;
        }
        if (clazz.isInstance(impl)) {
            this.serviceMap.put(clazz.getName(), impl);
            return;
        }
        throw new IllegalArgumentException("make sure you have correct service, current " + impl + " is not instance of " + clazz);
    }
}
