package com.oplus.systemui.plugins.seedling.card.window;

import android.content.res.Configuration;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ i a;

    public h(i iVar) {
        this.a = iVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        CardContainer cardContainer;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        int i = newConfig.orientation;
        i iVar = this.a;
        iVar.i = i;
        if (ContextHandler.Companion.getInstance().getSysUiCtx() == null || !iVar.k.a(newConfig) || iVar.f) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        if (eVar != null && (cardContainer = eVar.c) != null) {
            cardContainer.f = null;
        }
        iVar.g = null;
        iVar.g();
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void b() {
        CardContainer cardContainer;
        i iVar = this.a;
        com.heytap.log.a.u("onFontChanged: isAttached: ", "CapsuleCard", "SeedlingCardWindowController", iVar.f);
        if (iVar.f) {
            return;
        }
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar = iVar.g;
        if (eVar != null && (cardContainer = eVar.c) != null) {
            cardContainer.f = null;
        }
        iVar.g = null;
        iVar.g();
    }
}
