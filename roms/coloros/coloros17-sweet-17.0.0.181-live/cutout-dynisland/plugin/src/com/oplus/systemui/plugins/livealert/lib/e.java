package com.oplus.systemui.plugins.livealert.lib;

import android.content.res.Configuration;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
public interface e {
    void attach(l lVar, Function1 function1);

    void create();

    void destroy();

    void detach();

    d getLiveAlertRepository();

    g getLiveAlertViewBuilder();

    SourceType getSourceType();

    void notifyConfigurationChanged(Configuration configuration);

    void notifyProcessDied(int i, int i2, String str);
}
