package pantanal.exception;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.C0153eh;

/* JADX INFO: loaded from: classes2.dex */
public final class NotYetImplementException extends RuntimeException {
    public static final C0153eh Companion = new C0153eh();
    private static final String MSG_NOT_IMPLEMENTED = "\nNOT YET IMPLEMENTED! ";

    public NotYetImplementException(String str) {
        super(a.B("\nNOT YET IMPLEMENTED!  + ", str));
    }
}
