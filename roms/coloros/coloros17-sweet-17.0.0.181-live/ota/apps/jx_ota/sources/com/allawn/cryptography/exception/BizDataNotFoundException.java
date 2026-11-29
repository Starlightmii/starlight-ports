package com.allawn.cryptography.exception;

import androidx.view.e;

/* JADX INFO: loaded from: classes.dex */
public class BizDataNotFoundException extends Exception {
    public BizDataNotFoundException(String str) {
        super(e.D("Biz data query failed, ", str));
    }

    public BizDataNotFoundException(Throwable th) {
        super(th);
    }
}
