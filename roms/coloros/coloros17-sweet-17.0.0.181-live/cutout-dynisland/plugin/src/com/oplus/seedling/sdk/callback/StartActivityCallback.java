package com.oplus.seedling.sdk.callback;

import android.content.Intent;
import android.view.View;
import com.oplus.seedling.sdk.seedling.ISeedling;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public interface StartActivityCallback {

    /* JADX INFO: loaded from: classes2.dex */
    public static final class DefaultImpls {
        public static boolean onStartActivityV2(StartActivityCallback startActivityCallback, ISeedling seedling, List<? extends Intent> intentList, View view) {
            Intrinsics.checkNotNullParameter(seedling, "seedling");
            Intrinsics.checkNotNullParameter(intentList, "intentList");
            return false;
        }
    }

    boolean onStartActivity(ISeedling iSeedling, List<? extends Intent> list);

    boolean onStartActivityV2(ISeedling iSeedling, List<? extends Intent> list, View view);
}
