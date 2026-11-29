package y1;

import org.glassfish.jersey.internal.spi.AutoDiscoverable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements AutoDiscoverable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f10738a = true;

    static {
        try {
            f10738a = Boolean.parseBoolean(System.getProperty("fastjson.auto.discoverable", String.valueOf(f10738a)));
        } catch (Throwable unused) {
        }
    }
}
