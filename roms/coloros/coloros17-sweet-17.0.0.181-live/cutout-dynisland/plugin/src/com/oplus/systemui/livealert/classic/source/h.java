package com.oplus.systemui.livealert.classic.source;

import android.os.Bundle;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.oplus.systemui.plugins.livealert.lib.g {
    public final /* synthetic */ int a;

    @Override // com.oplus.systemui.plugins.livealert.lib.g
    public final com.oplus.systemui.plugins.livealert.lib.b a(m model, Function1 handler, Bundle initConfig) {
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(initConfig, "initConfig");
                if (model instanceof com.oplus.systemui.livealert.classic.origin.e) {
                    return new g(model, initConfig, 0);
                }
                return null;
            default:
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(handler, "handler");
                Intrinsics.checkNotNullParameter(initConfig, "initConfig");
                if (model instanceof com.oplus.systemui.livealert.notification.origin.d) {
                    return new g(model, initConfig, 1);
                }
                return null;
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.g
    public final SourceType getSourceType() {
        switch (this.a) {
            case 0:
                return SourceType.SOURCE_COMMON;
            default:
                return SourceType.SOURCE_NOTIFICATION;
        }
    }
}
