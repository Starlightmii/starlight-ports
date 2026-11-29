package com.oplus.pantanal.plugin;

/* JADX INFO: loaded from: classes.dex */
public interface PluginUpdateCallback {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onPluginCheckUpdateResult(PluginUpdateCallback pluginUpdateCallback, int i, int i2) {
        }

        public static void onPluginUpdated(PluginUpdateCallback pluginUpdateCallback) {
        }

        public static void onPluginCheckUpdateResult(PluginUpdateCallback pluginUpdateCallback, int i, int i2, int i3, long j) {
        }
    }

    void onPluginCheckUpdateResult(int i, int i2);

    void onPluginCheckUpdateResult(int i, int i2, int i3, long j);

    void onPluginUpdated();
}
