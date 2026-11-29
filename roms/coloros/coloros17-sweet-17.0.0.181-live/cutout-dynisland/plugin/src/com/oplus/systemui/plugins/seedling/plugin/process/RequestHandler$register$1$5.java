package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class RequestHandler$register$1$5 extends FunctionReferenceImpl implements Function1<Bundle, Bundle> {
    public RequestHandler$register$1$5(Object obj) {
        super(1, obj, RequestHandler.class, "canShowHeadsUpNotification", "canShowHeadsUpNotification(Landroid/os/Bundle;)Landroid/os/Bundle;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Bundle invoke(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((RequestHandler) this.receiver).canShowHeadsUpNotification(p0);
    }
}
