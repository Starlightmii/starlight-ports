package com.oplus.systemui.plugins.seedling.card.window;

import android.content.Context;
import android.view.WindowManager;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.R6;
import com.oplus.systemui.plugins.seedling.base.k;
import com.oplus.systemui.plugins.seedling.capsule.ui.viewmodel.r;
import com.oplus.systemui.plugins.seedling.card.ui.view.CardContainer;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k {
    public final Context r;
    public final CardContainer s;
    public boolean t;
    public final LinkedList u;
    public WindowManager v;
    public final r w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context pluginContext, Context sysUiContext, CardContainer cardContainer) {
        super(pluginContext, sysUiContext, cardContainer);
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        Intrinsics.checkNotNullParameter(sysUiContext, "sysUiContext");
        Intrinsics.checkNotNullParameter(cardContainer, "cardContainer");
        this.r = sysUiContext;
        this.s = cardContainer;
        this.u = new LinkedList();
        this.w = new r(5);
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void e() {
        Object systemService = this.r.getSystemService("window");
        this.v = systemService instanceof WindowManager ? (WindowManager) systemService : null;
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void g() {
        super.g();
        WindowManager windowManager = this.v;
        if (windowManager != null) {
            windowManager.addCrossWindowBlurEnabledListener(this.w);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.base.k
    public final void h() {
        super.h();
        WindowManager windowManager = this.v;
        if (windowManager != null) {
            windowManager.removeCrossWindowBlurEnabledListener(this.w);
        }
    }

    public final void j(Function0 done) {
        Intrinsics.checkNotNullParameter(done, "done");
        this.u.add(done);
        if (this.t) {
            return;
        }
        CardContainer cardContainer = this.s;
        com.heytap.log.a.u(" requestAnimation: ", "CapsuleCard", "CardContainerViewController", cardContainer.isLaidOut());
        this.t = true;
        R6 block = new R6(3);
        Intrinsics.checkNotNullParameter(block, "block");
        com.oplus.systemui.plugins.seedling.engine.utils.a aVar = new com.oplus.systemui.plugins.seedling.engine.utils.a(new z(10, block, cardContainer));
        final int i = 0;
        Function1 block2 = new Function1(this) { // from class: com.oplus.systemui.plugins.seedling.card.window.c
            public final /* synthetic */ d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                com.oplus.systemui.plugins.seedling.engine.utils.a it = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj;
                switch (i) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.c.k();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        o.B("CapsuleCard", "CardContainerViewController", "requestAnimation: timeout!", 8);
                        this.c.k();
                        break;
                }
                return Unit.a;
            }
        };
        Intrinsics.checkNotNullParameter(block2, "block");
        aVar.b = block2;
        final int i2 = 1;
        Function1 block3 = new Function1(this) { // from class: com.oplus.systemui.plugins.seedling.card.window.c
            public final /* synthetic */ d c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                com.oplus.systemui.plugins.seedling.engine.utils.a it = (com.oplus.systemui.plugins.seedling.engine.utils.a) obj;
                switch (i2) {
                    case 0:
                        Intrinsics.checkNotNullParameter(it, "it");
                        this.c.k();
                        break;
                    default:
                        Intrinsics.checkNotNullParameter(it, "it");
                        o.B("CapsuleCard", "CardContainerViewController", "requestAnimation: timeout!", 8);
                        this.c.k();
                        break;
                }
                return Unit.a;
            }
        };
        Intrinsics.checkNotNullParameter(block3, "block");
        aVar.c = block3;
        aVar.b();
    }

    public final void k() {
        if (this.t) {
            o.t("CapsuleCard", "CardContainerViewController", " requestAnimationDone");
            this.t = false;
            LinkedList linkedList = this.u;
            LinkedList linkedList2 = new LinkedList(linkedList);
            linkedList.clear();
            while (!linkedList2.isEmpty()) {
                Function0 function0 = (Function0) linkedList2.poll();
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void l() {
        StringBuilder sb = new StringBuilder(" setCardUiState: uiState: null, cardContainer: ");
        CardContainer cardContainer = this.s;
        sb.append(cardContainer);
        o.t("CapsuleCard", "CardContainerViewController", sb.toString());
        cardContainer.i();
    }

    public final void m() {
        CardContainer cardContainer = this.s;
        cardContainer.setVisibility(0);
        cardContainer.setAlpha(0.0f);
        l();
    }
}
