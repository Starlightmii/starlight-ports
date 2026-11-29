package com.allawn.cryptography.security.cert;

import java.security.PrivateKey;
import java.security.cert.X509Certificate;

/* JADX INFO: loaded from: classes.dex */
public class SelfSignedCertContainer {
    private final X509Certificate mCertificate;
    private final PrivateKey mPrivateKey;

    public SelfSignedCertContainer(X509Certificate x509Certificate, PrivateKey privateKey) {
        this.mCertificate = x509Certificate;
        this.mPrivateKey = privateKey;
    }

    public X509Certificate getCertificate() {
        return this.mCertificate;
    }

    public PrivateKey getPrivateKey() {
        return this.mPrivateKey;
    }
}
