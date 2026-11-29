package com.allawn.cryptography.util.cbor;

/* JADX INFO: loaded from: classes.dex */
public class CborException extends Exception {
    private static final long serialVersionUID = 8839905301881841410L;

    public CborException(String str) {
        super(str);
    }

    public CborException(Throwable th) {
        super(th);
    }

    public CborException(String str, Throwable th) {
        super(str, th);
    }
}
