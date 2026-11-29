package pantanal.exception;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.N5;

/* JADX INFO: loaded from: classes2.dex */
public final class CardNotSupportException extends RuntimeException {
    public static final N5 Companion = new N5();
    private static final String MSG_NOT_SUPPORT = "\nCARD NOT SUPPORT ! NOT SUPPORT CARD is: ";

    public CardNotSupportException() {
        super(MSG_NOT_SUPPORT);
    }

    public CardNotSupportException(String str) {
        super(a.B("\nCARD NOT SUPPORT ! NOT SUPPORT CARD is:  + ", str));
    }

    public CardNotSupportException(Throwable th) {
        super(th);
    }

    public CardNotSupportException(String str, Throwable th) {
        super(str, th);
    }
}
