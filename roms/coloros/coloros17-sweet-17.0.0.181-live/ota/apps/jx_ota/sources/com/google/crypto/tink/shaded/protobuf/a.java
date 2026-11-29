package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements w0 {
    protected int memoizedHashCode;

    public final String a(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    public final byte[] b() {
        try {
            f0 f0Var = (f0) this;
            int iF = f0Var.f();
            byte[] bArr = new byte[iF];
            t tVar = new t(bArr, iF);
            f0Var.l(tVar);
            if (iF - tVar.d == 0) {
                return bArr;
            }
            throw new IllegalStateException("Did not write as much data as expected.");
        } catch (IOException e3) {
            throw new RuntimeException(a("byte array"), e3);
        }
    }
}
