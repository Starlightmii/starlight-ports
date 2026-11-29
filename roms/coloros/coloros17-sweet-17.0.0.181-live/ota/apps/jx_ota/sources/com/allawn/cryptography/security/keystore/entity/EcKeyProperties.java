package com.allawn.cryptography.security.keystore.entity;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
public class EcKeyProperties {
    public static final int PURPOSE_AGREE_KEY = 64;
    public static final int PURPOSE_SIGN = 4;

    @Retention(RetentionPolicy.SOURCE)
    public @interface PurposeEnum {
    }
}
