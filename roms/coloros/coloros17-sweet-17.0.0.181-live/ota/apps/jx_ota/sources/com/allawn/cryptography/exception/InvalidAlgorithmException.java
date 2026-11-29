package com.allawn.cryptography.exception;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class InvalidAlgorithmException extends Exception {
    public InvalidAlgorithmException(String str) {
        super(a.u("Algorithm(", str, ") not supported in current scene."));
    }
}
