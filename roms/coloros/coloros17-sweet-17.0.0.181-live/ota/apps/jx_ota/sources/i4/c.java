package i4;

import com.google.android.gms.common.internal.RootTelemetryConfiguration;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static c f9747b;
    public static final RootTelemetryConfiguration c = new RootTelemetryConfiguration(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public RootTelemetryConfiguration f9748a;

    public static synchronized c a() {
        try {
            if (f9747b == null) {
                f9747b = new c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f9747b;
    }
}
