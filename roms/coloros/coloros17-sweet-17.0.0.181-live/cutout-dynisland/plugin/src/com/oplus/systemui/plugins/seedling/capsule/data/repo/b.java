package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.content.res.Configuration;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.seedling.animatorscenes.AnimatorSceneType;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class b implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ h a;

    public b(h hVar) {
        this.a = hVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (ContextHandler.Companion.getInstance().getSysUiCtx() != null) {
            h hVar = this.a;
            boolean zA = hVar.f.a(newConfig);
            int i = hVar.g;
            int i2 = newConfig.orientation;
            if (i != i2 || zA) {
                hVar.g = i2;
                AnimatorSceneType animatorSceneType = i.a.a.j;
                if (animatorSceneType == AnimatorSceneType.MULTI_CAPSULE_TO_APP || animatorSceneType == AnimatorSceneType.SINGLE_CAPSULE_TO_APP || animatorSceneType == AnimatorSceneType.CAPSULE_APPEAR || animatorSceneType == AnimatorSceneType.CAPSULE_DISAPPEAR || animatorSceneType == AnimatorSceneType.APP_TO_CAPSULE || animatorSceneType == AnimatorSceneType.APP_TO_CAPSULE_WITH_NONE || animatorSceneType == AnimatorSceneType.CAPSULE_SEIZE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_CAPSULE_BY_INTERRUPT || animatorSceneType == AnimatorSceneType.SMALL_INSTANT_CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.LARGE_INSTANT_CARD_TO_CAPSULE || animatorSceneType == AnimatorSceneType.CARD_TO_APP_WITH_CAPSULE) {
                    o.t("Capsule", "CapsulesRepository", "onChanged: interruptCurEvent animationType=" + animatorSceneType + "!");
                    i.d();
                }
            }
            if (zA) {
                Iterator it = hVar.e.a(EntryType.ENTRY_STATUS_BAR).iterator();
                while (it.hasNext()) {
                    ((n) it.next()).N();
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void b() {
        if (ContextHandler.Companion.getInstance().getSysUiCtx() != null) {
            o.t("Capsule", "CapsulesRepository", "onFontChanged reload");
            Iterator it = this.a.e.a(EntryType.ENTRY_STATUS_BAR).iterator();
            while (it.hasNext()) {
                ((n) it.next()).N();
            }
        }
    }
}
