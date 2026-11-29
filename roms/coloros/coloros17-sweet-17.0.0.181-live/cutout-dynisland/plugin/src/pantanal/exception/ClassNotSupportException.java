package pantanal.exception;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.C0644w6;

/* JADX INFO: loaded from: classes2.dex */
public final class ClassNotSupportException extends RuntimeException {
    public static final C0644w6 Companion = new C0644w6();
    private static final String MSG_NOT_SUPPORT = "\nCLASS NOT SUPPORT ! NOT SUPPORT CLASS is: ";

    public ClassNotSupportException() {
        super(MSG_NOT_SUPPORT);
    }

    public ClassNotSupportException(String str) {
        super(a.B("\nCLASS NOT SUPPORT ! NOT SUPPORT CLASS is:  + ", str));
    }

    public ClassNotSupportException(Throwable th) {
        super(th);
    }

    public ClassNotSupportException(String str, Throwable th) {
        super(str, th);
    }
}
