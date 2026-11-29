package com.allawn.cryptography.entity;

import com.allawn.cryptography.EncryptException;

/* JADX INFO: loaded from: classes.dex */
public abstract class Function {
    public byte[] decrypt(String str, String str2, String str3) throws EncryptException {
        throw new EncryptException("No implementation found!");
    }

    public String encrypt(byte[] bArr, String str, String str2) throws EncryptException {
        throw new EncryptException("No implementation found!");
    }

    public CryptoConfig getCryptoConfig(String str, String str2) throws EncryptException {
        throw new EncryptException("No implementation found!");
    }

    public String mac(byte[] bArr, String str, String str2) throws EncryptException {
        throw new EncryptException("No implementation found!");
    }
}
