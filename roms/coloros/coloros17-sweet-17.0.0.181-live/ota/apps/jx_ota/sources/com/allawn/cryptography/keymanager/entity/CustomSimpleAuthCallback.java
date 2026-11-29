package com.allawn.cryptography.keymanager.entity;

/* JADX INFO: loaded from: classes.dex */
public interface CustomSimpleAuthCallback {
    int getAuthType();

    String sign(String str);
}
