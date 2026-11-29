package com.oplus.systemui.plugins.seedling.animatorscenes;

import android.content.Context;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardView;
import com.oplus.systemui.plugins.seedling.card.ui.view.InstantContainer;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v0 implements Function0 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ v0(int i, Object obj) {
        this.b = i;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar;
        InstantContainer instantContainer;
        com.oplus.systemui.plugins.seedling.card.ui.view.e eVar2;
        CardContainer cardContainer;
        switch (this.b) {
            case 0:
                ((com.oplus.systemui.plugins.seedling.engine.taskengine.f) this.c).a();
                break;
            case 1:
                ((com.oplus.systemui.plugins.seedling.engine.taskengine.f) this.c).a();
                break;
            case 2:
                ((com.oplus.systemui.plugins.seedling.engine.taskengine.f) this.c).a();
                break;
            default:
                C0 c0 = (C0) this.c;
                int iJ = c0.j();
                int i = iJ & 2;
                Context context = c0.a;
                if (i != 0 && (eVar2 = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g) != null && (cardContainer = eVar2.getCardContainer()) != null) {
                    Iterator<T> it = cardContainer.getCardViews().iterator();
                    while (it.hasNext()) {
                        com.oplus.systemui.plugins.seedling.card.ui.model.o oVar = ((CardView) it.next()).h;
                        if (oVar != null) {
                            oVar.d.i(oVar.c);
                        }
                    }
                }
                if ((iJ & 4) != 0 && (eVar = com.oplus.systemui.plugins.seedling.card.window.i.o.s(context, null).g) != null && (instantContainer = eVar.getInstantContainer()) != null) {
                    com.oplus.systemui.plugins.common.util.o.d("Capsule", "InstantContainer", "startPreAnimation true:" + instantContainer.n, null, 8);
                    com.oplus.systemui.plugins.seedling.card.ui.model.n nVar = instantContainer.n;
                    if (nVar != null) {
                        com.oplus.systemui.plugins.seedling.card.data.repo.d dVar = nVar.e;
                        dVar.i(nVar.c);
                        dVar.i(nVar.d);
                    }
                }
                break;
        }
        return Unit.a;
    }
}
