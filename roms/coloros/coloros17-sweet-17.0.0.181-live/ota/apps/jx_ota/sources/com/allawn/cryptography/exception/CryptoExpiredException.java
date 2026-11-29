package com.allawn.cryptography.exception;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class CryptoExpiredException extends Exception {
    public CryptoExpiredException(String str) {
        super(a.u("key for Scene(", str, ") is expired."));
    }
}
