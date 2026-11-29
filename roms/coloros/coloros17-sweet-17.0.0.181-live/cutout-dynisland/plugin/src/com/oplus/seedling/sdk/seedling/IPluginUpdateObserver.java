package com.oplus.seedling.sdk.seedling;

/* JADX INFO: loaded from: classes.dex */
public interface IPluginUpdateObserver {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onPluginCheckUpdateResult(IPluginUpdateObserver iPluginUpdateObserver, int i, int i2) {
        }
    }

    void onPluginCheckUpdateResult(int i, int i2);

    void onPluginCheckUpdateResult(int i, int i2, int i3, long j);
}
