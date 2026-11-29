package com.oplus.systemui.plugins.seedling.card.data.repo;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.livealert.lib.ViewStatus;
import com.oplus.systemui.plugins.livealert.lib.f;
import com.oplus.systemui.plugins.livealert.lib.h;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.seedling.card.ui.view.j;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.q;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public final /* synthetic */ n a;
    public final /* synthetic */ e b;

    public d(n nVar, e eVar) {
        this.a = nVar;
        this.b = eVar;
    }

    public final void a(View view, boolean z) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "update--view null", 8);
            return;
        }
        n nVar = this.a;
        String serviceId = nVar.a.q();
        o.t("Capsule", "CardsRepository", "blockViewUpdate " + z + " serviceId: " + serviceId);
        InterfaceC0206ge interfaceC0206ge = com.oplus.systemui.plugins.seedling.util.c.a;
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        String[] strArr = (String[]) com.oplus.systemui.plugins.seedling.util.c.a.getValue();
        if (strArr == null || !F2.Q(strArr, serviceId)) {
            Object objF = nVar.F(view);
            if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                ((com.oplus.systemui.plugins.livealert.lib.a) objF).q("fluid_scene", z);
            }
        }
    }

    public final void b(View view, Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (view == null || sysUiCtx == null) {
            o.B("Capsule", "CardsRepository", "cameraConfig view null: " + sysUiCtx, 8);
        } else {
            Object objF = this.a.F(view);
            if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                ((com.oplus.systemui.plugins.livealert.lib.a) objF).s(new RectF(com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, rect.left), com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, rect.top), com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, rect.right), com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, rect.bottom)));
            }
        }
    }

    public final void c(int i, View view) {
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (view == null || sysUiCtx == null) {
            o.B("Capsule", "CardsRepository", "capsuleMiddleBlankWidth null: " + sysUiCtx, 8);
        } else {
            Object objF = this.a.F(view);
            if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
                ((com.oplus.systemui.plugins.livealert.lib.a) objF).x(com.oplus.systemui.plugins.seedling.util.c.h(sysUiCtx, i));
            }
        }
    }

    public final void d(View view, boolean z) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "stroke--view null", 8);
            return;
        }
        Object objF = this.a.F(view);
        if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
            ((com.oplus.systemui.plugins.livealert.lib.a) objF).y(z);
        }
    }

    public final void e(View view, ViewStatus targetStatus) {
        Intrinsics.checkNotNullParameter(targetStatus, "targetStatus");
        o.B("Capsule", "CardsRepository", "NotifiCardDisappearAnimationStart", 8);
        if (view != null) {
            h hVarF = this.a.F(view);
            if (hVarF instanceof f) {
                ((f) hVarF).e(targetStatus);
            }
        }
    }

    public final void f(View view, ViewStatus startStatus) {
        Intrinsics.checkNotNullParameter(startStatus, "startStatus");
        o.B("Capsule", "CardsRepository", "cardDisplayAnimationStart", 8);
        if (view != null) {
            h hVarF = this.a.F(view);
            if (hVarF instanceof f) {
                ((f) hVarF).k(startStatus);
            }
        }
    }

    public final void g(View view, boolean z) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "notifyAodDisplayMode--view null", 8);
            return;
        }
        Object objF = this.a.F(view);
        if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
            ((com.oplus.systemui.plugins.livealert.lib.a) objF).z(z);
        }
    }

    public final void h(View view, boolean z) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "animation--view null", 8);
            return;
        }
        n nVar = this.a;
        if (z && q.i.D().b.a && !nVar.g) {
            o.B("Capsule", "CardsRepository", "superpower mod,no anima", 8);
            return;
        }
        h hVarF = nVar.F(view);
        if (hVarF instanceof f) {
            ((f) hVarF).h(z);
        }
    }

    public final void i(View view) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "PreAnimation--view null", 8);
            return;
        }
        boolean z = q.i.D().b.a;
        n nVar = this.a;
        if (z && !nVar.g) {
            o.B("Capsule", "CardsRepository", "superpower mod,no anima", 8);
            return;
        }
        h hVarF = nVar.F(view);
        if (hVarF instanceof f) {
            ((f) hVarF).i();
        }
    }

    public final void j(View view, int i) {
        if (view == null) {
            o.B("CapsuleCard", "CardsRepository", "setMaxHeight: view is null!", 8);
            return;
        }
        Object objF = this.a.F(view);
        if (objF instanceof com.oplus.systemui.plugins.livealert.lib.a) {
            ((com.oplus.systemui.plugins.livealert.lib.a) objF).H(i);
        }
    }

    public final void k(com.oplus.systemui.plugins.seedling.card.data.model.b bVar) {
        ViewSize viewSize = ViewSize.c;
        n nVar = this.a;
        h hVarE = nVar.E(viewSize);
        h hVarE2 = nVar.E(ViewSize.e);
        if (bVar == null) {
            if (hVarE != null) {
                hVarE.m(null);
            }
            if (hVarE2 != null) {
                hVarE2.m(null);
                return;
            }
            return;
        }
        e eVar = this.b;
        c cVar = new c(eVar, bVar, nVar, 1);
        if (hVarE2 != null) {
            hVarE2.m(cVar);
        }
        if (nVar.L()) {
            c cVar2 = new c(eVar, bVar, nVar, 0);
            if (hVarE != null) {
                hVarE.m(cVar2);
            }
        }
    }

    public final void l(View view, j jVar) {
        if (view == null) {
            o.B("Capsule", "CardsRepository", "setViewStatusListener view null", 8);
            return;
        }
        h hVarF = this.a.F(view);
        if (jVar == null) {
            if (hVarF != null) {
                hVarF.g(null);
            }
        } else if (hVarF != null) {
            hVarF.g(new com.oplus.systemui.plugins.baseservice.common.d(12, jVar));
        }
    }
}
