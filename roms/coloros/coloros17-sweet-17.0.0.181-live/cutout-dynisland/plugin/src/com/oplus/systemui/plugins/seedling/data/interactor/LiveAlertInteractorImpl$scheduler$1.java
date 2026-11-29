package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.livealert.lib.SourceType;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
final /* synthetic */ class LiveAlertInteractorImpl$scheduler$1 extends FunctionReferenceImpl implements Function1<SourceType, com.oplus.systemui.plugins.livealert.lib.g> {
    @Override // kotlin.jvm.functions.Function1
    public final com.oplus.systemui.plugins.livealert.lib.g invoke(SourceType sourceType) {
        SourceType p0 = sourceType;
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (com.oplus.systemui.plugins.livealert.lib.g) ((Map) this.receiver).get(p0);
    }
}
