package org.apache.commons.io.input;

import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class ClosedInputStream extends InputStream {

    @Deprecated
    public static final ClosedInputStream CLOSED_INPUT_STREAM;
    public static final ClosedInputStream INSTANCE;

    static {
        ClosedInputStream closedInputStream = new ClosedInputStream();
        INSTANCE = closedInputStream;
        CLOSED_INPUT_STREAM = closedInputStream;
    }

    @Override // java.io.InputStream
    public int read() {
        return -1;
    }
}
