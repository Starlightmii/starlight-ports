package com.oplus.seedling.sdk.callback;

import com.oplus.seedling.sdk.seedling.IPluginUpdateObserver;

/* JADX INFO: loaded from: classes.dex */
public interface InitCallback extends IPluginUpdateObserver {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onPluginCheckUpdateResult(InitCallback initCallback, int i, int i2) {
            IPluginUpdateObserver.DefaultImpls.onPluginCheckUpdateResult(initCallback, i, i2);
        }
    }

    void onFailed(int i, String str);

    void onSuccess();
}
