package com.oplus.seedling.sdk.seedling;

import android.view.View;
import com.heytap.log.a;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.systemui.plugins.r8.Oh;
import kotlin.jvm.internal.Intrinsics;
import pantanal.foundation.utils.RequiresVersionSdk;
import pantanal.foundation.utils.VersionSdk;

/* JADX INFO: loaded from: classes.dex */
public interface SeedlingCallback {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String TAG = "SeedlingCallback";

        private Companion() {
        }
    }

    void onFailed(int i, String str);

    void onFailed(String str);

    @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
    void onFirstFrame(ISeedling iSeedling, View view);

    void onLoadFinished(ISeedling iSeedling);

    void onReceiveData(ISeedling iSeedling, SeedlingUIData seedlingUIData);

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static void onFailed(SeedlingCallback seedlingCallback, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            ILog.DefaultImpls.e$default(Oh.b, "SeedlingCallback", a.B("onFailed, errorMsg: ", errorMsg), false, null, false, 0, false, null, 252, null);
        }

        @RequiresVersionSdk(version = VersionSdk.SDK_1_2_24)
        public static void onFirstFrame(SeedlingCallback seedlingCallback, ISeedling seedling, View view) {
            Intrinsics.checkNotNullParameter(seedling, "seedling");
            ILog.DefaultImpls.i$default(Oh.b, "SeedlingCallback", "onFirstFrame seedling = " + seedling + ",view =" + view, false, null, false, 0, false, null, 252, null);
        }

        public static void onLoadFinished(SeedlingCallback seedlingCallback, ISeedling seedling) {
            Intrinsics.checkNotNullParameter(seedling, "seedling");
            ILog.DefaultImpls.v$default(Oh.b, "SeedlingCallback", "onLoadFinished", false, null, false, 0, false, null, 252, null);
        }

        public static void onReceiveData(SeedlingCallback seedlingCallback, ISeedling seedling, SeedlingUIData seedlingUIData) {
            Intrinsics.checkNotNullParameter(seedling, "seedling");
            ILog.DefaultImpls.v$default(Oh.b, "SeedlingCallback", "onReceiveData", false, null, false, 0, false, null, 252, null);
        }

        public static void onFailed(SeedlingCallback seedlingCallback, int i, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            seedlingCallback.onFailed("code:" + i + ",msg = " + errorMsg);
        }
    }
}
