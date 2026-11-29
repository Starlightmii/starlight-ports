package com.allawn.cryptography.exception;

import dc.a;

/* JADX INFO: loaded from: classes.dex */
public class SceneNotFoundException extends Exception {
    public SceneNotFoundException(String str) {
        super(a.u("Scene(", str, ") not found."));
    }

    public SceneNotFoundException(Throwable th) {
        super(th);
    }
}
