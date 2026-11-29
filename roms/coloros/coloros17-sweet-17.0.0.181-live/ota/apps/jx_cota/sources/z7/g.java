package z7;

import com.oplus.app.IOplusProtectConnection;
import r8.g0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends IOplusProtectConnection.Stub {
    public final void onError(int i7) {
        a0.c.w("request unfreeze failed: ", i7, "DownloadThread");
    }

    public final void onSuccess() {
        g0.a("DownloadThread", "request unfreeze success");
    }

    public final void onTimeout() {
        g0.a("DownloadThread", "request unfreeze timeout");
    }
}
