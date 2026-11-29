package com.oplus.systemui.plugins.r8;

import android.view.View;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.CardBlurHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.CardKt;

/* JADX INFO: loaded from: classes2.dex */
public final class Tk implements CardBlurHandler {
    public final /* synthetic */ pantanal.app.seedling.b a;

    public Tk(pantanal.app.seedling.b bVar) {
        this.a = bVar;
    }

    @Override // com.oplus.seedling.sdk.CardBlurHandler
    public final boolean onRequestBlur(View targetView, boolean z, Map extras) {
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Oh oh = Oh.b;
        pantanal.app.seedling.b bVar = this.a;
        ILog.DefaultImpls.i$default(oh, "SeedlingCard", bVar.h + ",onRequestBlur invoked from engine.needBlur = " + z + ",targetView = " + targetView + ",extras=" + extras, false, null, false, 0, false, null, 252, null);
        bVar.p = targetView;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(extras);
        linkedHashMap.put(CardKt.KEY_CURRENT_CARD, bVar);
        CardBlurHandler cardBlurHandler = bVar.c.getCardBlurHandler();
        if (cardBlurHandler != null) {
            return cardBlurHandler.onRequestBlur(targetView, z, linkedHashMap);
        }
        return false;
    }
}
