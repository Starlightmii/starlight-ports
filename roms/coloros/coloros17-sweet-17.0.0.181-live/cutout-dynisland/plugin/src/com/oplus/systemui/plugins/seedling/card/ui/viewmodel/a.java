package com.oplus.systemui.plugins.seedling.card.ui.viewmodel;

import com.oplus.systemui.plugins.seedling.engine.statemachineengine.B;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Consumer {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ h b;
    public final /* synthetic */ com.heytap.log.strategy.f c;

    public /* synthetic */ a(com.heytap.log.strategy.f fVar, h hVar) {
        this.c = fVar;
        this.b = hVar;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        B it = (B) obj;
        switch (this.a) {
            case 0:
                Intrinsics.checkNotNullParameter(it, "it");
                com.heytap.log.strategy.f fVar = this.c;
                boolean z = fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.a;
                h hVar = this.b;
                if (!z) {
                    if (!(fVar instanceof com.oplus.systemui.plugins.seedling.card.ui.model.b)) {
                        com.oplus.systemui.plugins.common.util.o.B("CapsuleCard", "CardContainerViewModel", "unSupport without anima:" + fVar + ", state: " + hVar.g, 8);
                        break;
                    } else {
                        com.oplus.systemui.plugins.seedling.card.ui.model.b bVar = (com.oplus.systemui.plugins.seedling.card.ui.model.b) fVar;
                        if (!hVar.n()) {
                            hVar.i.s(-1L, bVar.g.a);
                            break;
                        }
                    }
                } else {
                    com.oplus.systemui.plugins.seedling.card.ui.model.a aVar = (com.oplus.systemui.plugins.seedling.card.ui.model.a) fVar;
                    if (!hVar.n()) {
                        hVar.i.O(aVar.g.a);
                        break;
                    }
                }
                break;
            default:
                Intrinsics.checkNotNullParameter(it, "it");
                this.b.h(this.c);
                break;
        }
    }

    public /* synthetic */ a(h hVar, com.heytap.log.strategy.f fVar) {
        this.b = hVar;
        this.c = fVar;
    }
}
