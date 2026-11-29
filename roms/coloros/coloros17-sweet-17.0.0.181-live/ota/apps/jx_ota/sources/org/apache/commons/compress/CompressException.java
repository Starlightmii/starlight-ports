package org.apache.commons.compress;

import java.io.IOException;
import java.util.function.Supplier;
import v6.a;

/* JADX INFO: loaded from: classes2.dex */
public class CompressException extends IOException {
    private static final long serialVersionUID = 1;

    public CompressException() {
    }

    public static <T, E extends Throwable> T requireNonNull(Class<? super E> cls, T t4, Supplier<String> supplier) throws Throwable {
        if (t4 == null) {
            try {
                cls.getConstructor(String.class).newInstance(a.q(supplier));
            } catch (ReflectiveOperationException | SecurityException e3) {
                new CompressException((String) a.q(supplier), e3);
            }
        }
        return t4;
    }

    public CompressException(String str) {
        super(str);
    }

    public CompressException(String str, Throwable th) {
        super(str, th);
    }

    public CompressException(Throwable th) {
        super(th);
    }
}
