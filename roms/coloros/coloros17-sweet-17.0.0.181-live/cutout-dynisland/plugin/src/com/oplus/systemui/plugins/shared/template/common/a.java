package com.oplus.systemui.plugins.shared.template.common;

import androidx.lifecycle.Lifecycle$State;
import com.oplus.systemui.plugins.r8.C0512re;
import com.oplus.systemui.plugins.r8.V8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements V8 {
    public final /* synthetic */ Ref.ObjectRef b;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.oplus.systemui.plugins.r8.V8
    public final void dispose() {
        Ref.ObjectRef objectRef = this.b;
        m mVar = (m) objectRef.element;
        if (mVar != null) {
            Lifecycle$State state = Lifecycle$State.b;
            C0512re c0512re = mVar.b;
            c0512re.getClass();
            Intrinsics.checkNotNullParameter(state, "state");
            c0512re.c("setCurrentState");
            c0512re.e(state);
        }
        objectRef.element = null;
    }
}
