package com.allawn.cryptography.filecipher;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.core.CryptoCore;
import com.allawn.cryptography.entity.ExceptionResponse;
import com.allawn.cryptography.keymanager.entity.BizPublicKeys;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.InvalidKeyException;
import java.security.KeyException;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes.dex */
public class FileCipherSession {
    private final String mBiz;
    private final CryptoCore mCryptoCore;
    private final ExceptionResponse mExceptionResponse = new ExceptionResponse();
    private final FileCipherFunction mFileCipherFunction;

    public FileCipherSession(String str, CryptoCore cryptoCore, FileCipherFunction fileCipherFunction) {
        this.mBiz = str;
        this.mCryptoCore = cryptoCore;
        this.mFileCipherFunction = fileCipherFunction;
    }

    public void decrypt(File file, File file2, int i9) throws IOException {
        this.mFileCipherFunction.decrypt(file, file2, i9);
    }

    public void deleteDek() {
        this.mFileCipherFunction.deleteDekData();
    }

    public void encrypt(File file, File file2, int i9) throws IOException {
        this.mFileCipherFunction.encrypt(file, file2, false, i9);
    }

    public void generateDek(boolean z10) throws EncryptException {
        long version;
        try {
            this.mExceptionResponse.clear();
            PublicKey public4Enc = null;
            BizPublicKeys bizPublicKeys = this.mCryptoCore.getBizPublicKeys(this.mBiz, true, null, this.mExceptionResponse);
            if (bizPublicKeys != null) {
                public4Enc = bizPublicKeys.getPublic4Enc();
                version = bizPublicKeys.getVersion();
            } else {
                version = 0;
            }
            if (public4Enc != null) {
                this.mFileCipherFunction.generateDek(public4Enc, version, z10);
            } else {
                throw new InvalidKeyException("Missing biz public key. " + this.mExceptionResponse.getException());
            }
        } catch (KeyException e3) {
            throw new EncryptException(e3);
        }
    }

    public InputStream getCipherFileInputStream(File file) throws IOException {
        return this.mFileCipherFunction.getCipherFileInputStream(file);
    }

    public OutputStream getCipherFileOutputStream(File file) throws IOException {
        return this.mFileCipherFunction.getCipherFileOutputStream(file, false);
    }

    public int getExceptionCode() {
        return this.mExceptionResponse.getExceptionCode();
    }

    public int getSecondaryExceptionCode() {
        return this.mExceptionResponse.getSecondaryExceptionCode();
    }

    public boolean isContainsDek() {
        return this.mFileCipherFunction.isContainsDek();
    }

    public void setStreamBufferSize(int i9) {
        this.mFileCipherFunction.setStreamBufferSize(i9);
    }

    public void encrypt(File file, File file2, boolean z10, int i9) throws IOException {
        this.mFileCipherFunction.encrypt(file, file2, z10, i9);
    }

    public OutputStream getCipherFileOutputStream(File file, boolean z10) throws IOException {
        return this.mFileCipherFunction.getCipherFileOutputStream(file, z10);
    }
}
