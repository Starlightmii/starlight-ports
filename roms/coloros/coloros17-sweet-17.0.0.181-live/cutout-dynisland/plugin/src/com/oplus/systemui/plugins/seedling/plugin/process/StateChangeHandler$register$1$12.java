package com.oplus.systemui.plugins.seedling.plugin.process;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public /* synthetic */ class StateChangeHandler$register$1$12 extends FunctionReferenceImpl implements Function1<Bundle, Unit> {
    public StateChangeHandler$register$1$12(Object obj) {
        super(1, obj, StateChangeHandler.class, "handlePanoramicAodDisplayModeChange", "handlePanoramicAodDisplayModeChange(Landroid/os/Bundle;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
        invoke2(bundle);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Bundle p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((StateChangeHandler) this.receiver).handlePanoramicAodDisplayModeChange(p0);
    }
}
