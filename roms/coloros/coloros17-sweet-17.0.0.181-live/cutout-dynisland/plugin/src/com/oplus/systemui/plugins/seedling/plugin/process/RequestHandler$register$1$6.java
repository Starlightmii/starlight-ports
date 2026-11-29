package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class RequestHandler$register$1$6 extends FunctionReferenceImpl implements Function1<Bundle, Object> {
    public RequestHandler$register$1$6(Object obj) {
        super(1, obj, RequestHandler.class, "reportStatistics", "reportStatistics(Landroid/os/Bundle;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((RequestHandler) this.receiver).reportStatistics(p0);
    }
}
