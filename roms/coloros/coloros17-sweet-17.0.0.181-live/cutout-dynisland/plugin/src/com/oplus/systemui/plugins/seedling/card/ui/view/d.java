package com.oplus.systemui.plugins.seedling.card.ui.view;

import android.view.ViewTreeObserver;
import com.oplus.systemui.plugins.common.util.o;

/* JADX INFO: loaded from: classes.dex */
public final class d implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ e b;

    public d(e eVar) {
        this.b = eVar;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        o.d("CapsuleCard", "CardContainerRoot", "onGlobalLayout", null, 8);
        e eVar = this.b;
        eVar.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        eVar.e();
        eVar.h();
    }
}
