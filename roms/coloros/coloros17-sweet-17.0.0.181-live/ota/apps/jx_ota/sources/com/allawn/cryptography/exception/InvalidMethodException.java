package com.allawn.cryptography.exception;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class InvalidMethodException extends Exception {
    public InvalidMethodException(String str) {
        super(a.u("Method(", str, ") not supported in current scene."));
    }
}
