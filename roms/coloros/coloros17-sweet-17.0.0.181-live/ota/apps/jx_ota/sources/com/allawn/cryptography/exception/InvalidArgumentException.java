package com.allawn.cryptography.exception;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class InvalidArgumentException extends Exception {
    public InvalidArgumentException(String str) {
        super(e.l(str, ", please check."));
    }
}
