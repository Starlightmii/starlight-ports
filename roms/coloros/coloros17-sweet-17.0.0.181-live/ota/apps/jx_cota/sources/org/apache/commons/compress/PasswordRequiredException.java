package org.apache.commons.compress;

import a0.c;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class PasswordRequiredException extends IOException {
    private static final long serialVersionUID = 1391070005491684483L;

    public PasswordRequiredException(String str) {
        super(c.o("Cannot read encrypted content from ", str, " without a password."));
    }
}
