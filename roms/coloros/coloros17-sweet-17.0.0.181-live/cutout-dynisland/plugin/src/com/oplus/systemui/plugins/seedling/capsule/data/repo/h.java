package com.oplus.systemui.plugins.seedling.capsule.data.repo;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.ViewSize;
import com.oplus.systemui.plugins.r8.C0645w7;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.engine.statemachineengine.AbstractC0825d;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.statemachine.i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.oplus.systemui.plugins.seedling.common.share.a {
    public static final com.heytap.log.core.bean.c m = new com.heytap.log.core.bean.c(25);
    public static volatile h n;
    public final Context a;
    public final int b;
    public final Handler c;
    public final Handler d;
    public final m e;
    public final C0645w7 f;
    public int g;
    public final b h;
    public final com.heytap.log.brd.a i;
    public final com.oplus.systemui.plugins.seedling.aod.b j;
    public final g k;
    public final f l;

    public h(Context context) {
        int i = 0;
        this.a = context;
        this.b = context.getResources().getColor(R.color.capsule_stroke_default_color);
        Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
        this.c = com.heytap.log.core.bean.b.q().a();
        this.d = new Handler(Looper.getMainLooper());
        m mVar = m.o;
        this.e = mVar;
        C0645w7 c0645w7 = new C0645w7(1342190084);
        this.f = c0645w7;
        this.g = context.getResources().getConfiguration().orientation;
        b bVar = new b(this);
        this.h = bVar;
        this.i = new com.heytap.log.brd.a(context);
        com.oplus.systemui.plugins.seedling.aod.b bVar2 = new com.oplus.systemui.plugins.seedling.aod.b(1, this);
        this.j = bVar2;
        g gVar = new g(i, this);
        this.k = gVar;
        f fVar = new f(i, this);
        this.l = fVar;
        mVar.d(EntryType.ENTRY_STATUS_BAR, bVar2, true);
        ((com.oplus.systemui.plugins.baseservice.b) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.b.class)).a(bVar);
        i.i(gVar);
        i.g(fVar);
        Context sysUiCtx = ContextHandler.Companion.getInstance().getSysUiCtx();
        if (sysUiCtx != null) {
            c0645w7.b(sysUiCtx.getResources());
        }
    }

    public static final void a(h hVar, AbstractC0825d abstractC0825d) {
        for (n nVar : hVar.e.a(EntryType.ENTRY_STATUS_BAR)) {
            ViewSize viewSize = nVar.h;
            if (nVar.n && Intrinsics.areEqual(abstractC0825d.g, "FLOW_WINDOW_STATE")) {
                ViewSize viewSize2 = ViewSize.e;
                Intrinsics.checkNotNullParameter(viewSize2, "<set-?>");
                nVar.h = viewSize2;
            } else if (nVar.m && Intrinsics.areEqual(abstractC0825d.i, "CAPSULE_STATE")) {
                ViewSize viewSize3 = ViewSize.c;
                Intrinsics.checkNotNullParameter(viewSize3, "<set-?>");
                nVar.h = viewSize3;
            } else if (nVar.m && nVar.L() && Intrinsics.areEqual(abstractC0825d.i, "INSTANT_CARD_STATE")) {
                ViewSize viewSize4 = ViewSize.c;
                Intrinsics.checkNotNullParameter(viewSize4, "<set-?>");
                nVar.h = viewSize4;
            } else {
                ViewSize viewSize5 = ViewSize.b;
                Intrinsics.checkNotNullParameter(viewSize5, "<set-?>");
                nVar.h = viewSize5;
            }
            ViewSize viewSize6 = nVar.h;
            if (viewSize != viewSize6) {
                hVar.c.post(new com.oplus.systemui.livealert.classic.origin.d(nVar, viewSize, viewSize6, 11));
            }
        }
    }
}
