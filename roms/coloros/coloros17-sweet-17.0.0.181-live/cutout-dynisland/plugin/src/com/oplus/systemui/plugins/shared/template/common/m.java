package com.oplus.systemui.plugins.shared.template.common;

import android.view.View;
import com.oplus.systemui.plugins.r8.C0512re;
import com.oplus.systemui.plugins.r8.InterfaceC0457pe;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m implements InterfaceC0457pe {
    public final C0512re b;

    public m(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = new C0512re(this);
    }

    @Override // com.oplus.systemui.plugins.r8.InterfaceC0457pe
    public final C0512re a() {
        return this.b;
    }
}
