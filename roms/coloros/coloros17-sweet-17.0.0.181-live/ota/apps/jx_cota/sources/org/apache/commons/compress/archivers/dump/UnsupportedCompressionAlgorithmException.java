package org.apache.commons.compress.archivers.dump;

import a0.c;

/* JADX INFO: loaded from: classes.dex */
public class UnsupportedCompressionAlgorithmException extends DumpArchiveException {
    private static final long serialVersionUID = 1;

    public UnsupportedCompressionAlgorithmException() {
        super("this file uses an unsupported compression algorithm.");
    }

    public UnsupportedCompressionAlgorithmException(String str) {
        super(c.o("this file uses an unsupported compression algorithm: ", str, "."));
    }
}
