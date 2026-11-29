package com.heytap.mspsdk.core.crash;

/* JADX INFO: loaded from: classes.dex */
public interface MspCrashListener {
    void onMspProcessCrash(int i9, int i10, String str, int i11, String str2);

    void onMspProcessRecover(String str, int i9, String str2);
}
