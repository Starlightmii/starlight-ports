package com.oplus.systemui.plugins.seedling.card.window;

import android.content.Context;
import android.graphics.Rect;
import android.window.OnBackInvokedDispatcher;
import com.oplus.systemui.plugins.r8.C0137e1;
import com.oplus.systemui.plugins.seedling.base.k;
import com.oplus.systemui.plugins.seedling.data.config.l;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k {
    public final com.oplus.systemui.plugins.seedling.card.ui.view.e r;
    public final C0137e1 s;
    public final a t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context pluginContext, Context sysUiContext, com.oplus.systemui.plugins.seedling.card.ui.view.e cardContainerRoot) {
        super(pluginContext, sysUiContext, cardContainerRoot);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(cardContainerRoot, "cardContainerRoot");
        this.r = cardContainerRoot;
        this.s = new C0137e1(2, this);
        this.t = new a(this);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void f(int i, Rect holeRect, Rect seedlingRect) {
        Intrinsics.checkNotNullParameter(holeRect, "holeRect");
        Intrinsics.checkNotNullParameter(seedlingRect, "seedlingRect");
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = this.r;
        eVar.getClass();
        Intrinsics.checkNotNullParameter(seedlingRect, "seedlingRect");
        Rect rect = eVar.h;
        if (Intrinsics.areEqual(rect, seedlingRect)) {
            return;
        }
        rect.set(seedlingRect);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void g() {
        super.g();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.r.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.registerOnBackInvokedCallback(0, this.s);
        }
        Context hostContext = CallHandler.Companion.getInstance().getHostContext();
        if (hostContext != null) {
            l lVarU = l.l.u(hostContext);
            a iNavBarSwitchListener = this.t;
            Intrinsics.checkNotNullParameter(iNavBarSwitchListener, "iNavBarSwitchListener");
            lVarU.d.a(iNavBarSwitchListener);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void h() {
        super.h();
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = this.r.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher != null) {
            onBackInvokedDispatcherFindOnBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.s);
        }
        l lVar = l.m;
        if (lVar != null) {
            a iNavBarSwitchListener = this.t;
            Intrinsics.checkNotNullParameter(iNavBarSwitchListener, "iNavBarSwitchListener");
            lVar.d.f(iNavBarSwitchListener);
        }
    }
}
