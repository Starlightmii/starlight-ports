package com.oplus.seedling.sdk.callback;

import com.oplus.seedling.sdk.seedling.SeedlingUIData;

/* JADX INFO: loaded from: classes.dex */
public interface ParseDataByEngineCallback {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final int ERROR_CODE_DATA_IS_NULL = 1;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final int ERROR_CODE_DATA_IS_NULL = 1;

        private Companion() {
        }
    }

    void onFailed(int i, String str);

    void onSuccess(SeedlingUIData seedlingUIData);
}
