package pantanal.exception;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.C0377mi;

/* JADX INFO: loaded from: classes2.dex */
public final class PluginLoadingFailedException extends RuntimeException {
    public static final C0377mi Companion = new C0377mi();
    private static final String PLUGIN_LOADING_FAILED = "\nSEEDLING PLUGIN NOT LOAD OR LOAD FAILED !";

    public PluginLoadingFailedException() {
        super(PLUGIN_LOADING_FAILED);
    }

    public PluginLoadingFailedException(String str) {
        super(a.B("\nSEEDLING PLUGIN NOT LOAD OR LOAD FAILED ! + ", str));
    }

    public PluginLoadingFailedException(String str, Throwable th) {
        super(str, th);
    }
}
