package androidx.window.core;

import android.util.Log;
import androidx.window.extensions.WindowExtensionsProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/ExtensionsUtil;", "", "<init>", "()V", "window_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class ExtensionsUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExtensionsUtil f2452a = new ExtensionsUtil();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f2453b = l.a(ExtensionsUtil.class).b();

    private ExtensionsUtil() {
    }

    public static int a() {
        String str = f2453b;
        try {
            return WindowExtensionsProvider.getWindowExtensions().getVendorApiLevel();
        } catch (NoClassDefFoundError unused) {
            BuildConfig.f2445a.getClass();
            if (BuildConfig.a() != VerificationMode.LOG) {
                return 0;
            }
            Log.d(str, "Embedding extension version not found");
            return 0;
        } catch (UnsupportedOperationException unused2) {
            BuildConfig.f2445a.getClass();
            if (BuildConfig.a() != VerificationMode.LOG) {
                return 0;
            }
            Log.d(str, "Stub Extension");
            return 0;
        }
    }
}
