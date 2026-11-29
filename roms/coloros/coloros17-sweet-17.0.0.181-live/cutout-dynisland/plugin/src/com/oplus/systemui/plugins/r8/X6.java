package com.oplus.systemui.plugins.r8;

import androidx.lifecycle.Lifecycle$Event;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class X6 implements InterfaceC0401ne {
    public final Ab[] b;

    public X6(Ab[] generatedAdapters) {
        Intrinsics.checkNotNullParameter(generatedAdapters, "generatedAdapters");
        this.b = generatedAdapters;
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0401ne
    public final void a(InterfaceC0457pe source, Lifecycle$Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        new HashMap();
        Ab[] abArr = this.b;
        if (abArr.length > 0) {
            Ab ab = abArr[0];
            throw null;
        }
        if (abArr.length <= 0) {
            return;
        }
        Ab ab2 = abArr[0];
        throw null;
    }
}
