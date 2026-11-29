package org.apache.commons.compress;

import dc.a;

/* JADX INFO: loaded from: classes2.dex */
public class PasswordRequiredException extends CompressException {
    private static final long serialVersionUID = 1391070005491684483L;

    public PasswordRequiredException(String str) {
        super(a.u("Cannot read encrypted content from ", str, " without a password."));
    }
}
