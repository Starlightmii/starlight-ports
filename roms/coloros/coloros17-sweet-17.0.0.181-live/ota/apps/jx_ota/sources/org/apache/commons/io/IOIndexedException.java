package org.apache.commons.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class IOIndexedException extends IOException {
    private static final long serialVersionUID = 1;
    private final int index;

    public IOIndexedException(int i9, Throwable th) {
        super(toMessage(i9, th), th);
        this.index = i9;
    }

    public static String toMessage(int i9, Throwable th) {
        return String.format("%s #%,d: %s", th == null ? "Null" : th.getClass().getSimpleName(), Integer.valueOf(i9), th != null ? th.getMessage() : "Null");
    }

    public int getIndex() {
        return this.index;
    }
}
