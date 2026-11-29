package com.allawn.cryptography.noiseprotocol.entity;

import com.allawn.cryptography.noiseprotocol.CipherState;

/* JADX INFO: loaded from: classes.dex */
public class CipherStatePair {
    private CipherState recv;
    private CipherState send;

    public CipherStatePair(CipherState cipherState, CipherState cipherState2) {
        this.send = cipherState;
        this.recv = cipherState2;
    }

    public void destroy() {
        CipherState cipherState = this.send;
        if (cipherState != null) {
            cipherState.destroy();
            this.send = null;
        }
        CipherState cipherState2 = this.recv;
        if (cipherState2 != null) {
            cipherState2.destroy();
            this.recv = null;
        }
    }

    public CipherState getReceiver() {
        return this.recv;
    }

    public CipherState getSender() {
        return this.send;
    }

    public void swap() {
        CipherState cipherState = this.send;
        this.send = this.recv;
        this.recv = cipherState;
    }
}
