package org.apache.commons.compress.archivers;

import java.util.function.Supplier;
import org.apache.commons.compress.CompressException;

/* JADX INFO: loaded from: classes2.dex */
public class ArchiveException extends CompressException {
    private static final long serialVersionUID = 2772690708123267100L;

    public ArchiveException() {
    }

    public static <T> T requireNonNull(T t4, Supplier<String> supplier) throws ArchiveException {
        return (T) CompressException.requireNonNull(ArchiveException.class, t4, supplier);
    }

    public ArchiveException(String str) {
        super(str);
    }

    @Deprecated
    public ArchiveException(String str, Exception exc) {
        super(str, exc);
    }

    public ArchiveException(String str, Throwable th) {
        super(str, th);
    }

    public ArchiveException(Throwable th) {
        super(th);
    }
}
