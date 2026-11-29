package com.platform.account.net.app;

import androidx.annotation.Keep;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public enum AppEnv {
    RELEASE(0),
    TEST(1),
    DEV(2),
    PRE(3);

    private final int value;

    AppEnv(int i9) {
        this.value = i9;
    }

    public int getValue() {
        return this.value;
    }
}
