package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.content.Context;
import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e implements com.oplus.systemui.plugins.seedling.capsule.data.model.d {
    public final /* synthetic */ n a;
    public final /* synthetic */ h b;

    public e(n nVar, h hVar) {
        this.a = nVar;
        this.b = hVar;
    }

    public final void a(int i, View view) {
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx == null) {
            o.B("Capsule", "CapsulesRepository", "capsuleMiddleBlankWidth null: " + sysUiCtx, 8);
        } else {
            Object objF = this.a.F(view);
            if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                ((com.oplus.systemui.plugins.livealert.lib.a) objF).x(com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, i));
            }
        }
    }

    public final void b(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        n nVar = this.a;
        if (z && q.i.D().b.a && !nVar.g) {
            o.B("Capsule", "CapsulesRepository", "superpower mod,no anima", 8);
            return;
        }
        com.oplus.systemui.plugins.livealert.lib.h hVarF = nVar.F(view);
        if (hVarF instanceof com.oplus.systemui.plugins.livealert.lib.f) {
            ((com.oplus.systemui.plugins.livealert.lib.f) hVarF).h(z);
        }
    }

    public final void c(View view, int i) {
        Object objF = this.a.F(view);
        if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
            ((com.oplus.systemui.plugins.livealert.lib.a) objF).H(i);
        }
    }

    public final void d(View view, com.oplus.systemui.plugins.seedling.capsule.data.model.e eVar) {
        if (view == null) {
            o.B("Capsule", "CapsulesRepository", "setViewStatusListener view null", 8);
            return;
        }
        com.oplus.systemui.plugins.livealert.lib.h hVarF = this.a.F(view);
        if (eVar == null) {
            if (hVarF != null) {
                hVarF.g(null);
            }
        } else if (hVarF != null) {
            hVarF.g(new d(view, eVar, this.b));
        }
    }
}
