package com.oplus.systemui.livealert.seedling.source;

import android.os.Bundle;
import com.oplus.systemui.livealert.seedling.origin.v;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class j implements com.oplus.systemui.plugins.livealert.lib.g {
    public final SourceType a = SourceType.SOURCE_SEEDLING;

    @Override // com.oplus.systemui.plugins.livealert.lib.g
    public final com.oplus.systemui.plugins.livealert.lib.b a(m model, Function1 handler, Bundle initConfig) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(initConfig, "initConfig");
        if (model instanceof v) {
            return new com.heytap.log.appender.a(model, handler);
        }
        return null;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.g
    public final SourceType getSourceType() {
        return this.a;
    }
}
