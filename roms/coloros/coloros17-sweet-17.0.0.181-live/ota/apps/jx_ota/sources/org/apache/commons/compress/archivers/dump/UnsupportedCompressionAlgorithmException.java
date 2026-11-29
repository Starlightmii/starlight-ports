package org.apache.commons.compress.archivers.dump;

import dc.a;

/* JADX INFO: loaded from: classes2.dex */
public class UnsupportedCompressionAlgorithmException extends DumpArchiveException {
    private static final long serialVersionUID = 1;

    public UnsupportedCompressionAlgorithmException() {
        super("this file uses an unsupported compression algorithm.");
    }

    public UnsupportedCompressionAlgorithmException(String str) {
        super(a.u("this file uses an unsupported compression algorithm: ", str, "."));
    }
}
