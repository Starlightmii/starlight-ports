package pantanal.exception;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.C0126dh;

/* JADX INFO: loaded from: classes2.dex */
public final class NotInitException extends RuntimeException {
    public static final C0126dh Companion = new C0126dh();
    private static final String MSG_NOT_INIT = "\nPANTANAL CLIENT IS NOT INIT ! ";

    public NotInitException() {
        super(MSG_NOT_INIT);
    }

    public NotInitException(String str) {
        super(a.B("\nPANTANAL CLIENT IS NOT INIT !  + ", str));
    }

    public NotInitException(Throwable th) {
        super(th);
    }

    public NotInitException(String str, Throwable th) {
        super(str, th);
    }
}
