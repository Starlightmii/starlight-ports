package org.apache.commons.io;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class IOIndexedException extends IOException {
    private static final long serialVersionUID = 1;
    private final int index;

    public IOIndexedException(int i7, Throwable th) {
        super(toMessage(i7, th), th);
        this.index = i7;
    }

    public static String toMessage(int i7, Throwable th) {
        return String.format("%s #%,d: %s", th == null ? "Null" : th.getClass().getSimpleName(), Integer.valueOf(i7), th != null ? th.getMessage() : "Null");
    }

    public int getIndex() {
        return this.index;
    }
}
