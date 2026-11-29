package com.oplus.systemui.plugins.seedling.data.schedule;

import android.content.Context;
import android.os.Bundle;
import com.heytap.log.strategy.f;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.livealert.lib.m;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.data.interactor.n;
import com.oplus.systemui.plugins.seedling.engine.taskengine.InterruptResult;
import com.oplus.systemui.plugins.seedling.engine.taskengine.k;
import com.oplus.systemui.plugins.seedling.engine.taskengine.o;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.state.g;
import com.oplus.systemui.plugins.seedling.state.q;
import com.oplus.view.OplusSmoothRoundedManager;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class d extends k {
    public com.oplus.systemui.plugins.livealert.lib.b o;
    public final /* synthetic */ o p;
    public final /* synthetic */ com.heytap.log.config.a q;
    public final /* synthetic */ n r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(o oVar, com.heytap.log.config.a aVar, n nVar, String str) {
        super(str, true);
        this.p = oVar;
        this.q = aVar;
        this.r = nVar;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final InterruptResult q(Object obj) {
        n arg = (n) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        com.oplus.systemui.plugins.livealert.lib.b bVar = this.o;
        Boolean boolValueOf = bVar != null ? Boolean.valueOf(bVar.c()) : null;
        o oVar = this.p;
        int i = oVar.u;
        StringBuilder sb = new StringBuilder("interruptImpl task: ");
        com.heytap.log.a.y(sb, oVar.i, " P", i, ", cancellable: ");
        sb.append(boolValueOf);
        com.oplus.systemui.plugins.common.util.o.d("Origin", "InterruptAction", sb.toString(), null, 8);
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            return InterruptResult.c;
        }
        com.oplus.systemui.plugins.livealert.lib.b bVar2 = this.o;
        if (bVar2 != null) {
            bVar2.cancel();
        }
        return InterruptResult.b;
    }

    @Override // com.oplus.systemui.plugins.seedling.engine.taskengine.k
    public final void s(Object obj) {
        int i;
        n arg = (n) obj;
        Intrinsics.checkNotNullParameter(arg, "arg");
        o oVar = this.p;
        com.oplus.systemui.plugins.common.util.o.d("Origin", "InterruptAction", "runImpl task: " + oVar.i + " P" + oVar.u, null, 8);
        Bundle bundle = new Bundle();
        m mVar = this.r.a;
        bundle.putBoolean("drawRadius", mVar.k() == EntryType.ENTRY_STATUS_BAR);
        bundle.putBoolean("middleOrHigh", com.oplus.systemui.plugins.common.util.a.b());
        if (OplusSmoothRoundedManager.isSmoothRadiusOn() && com.oplus.systemui.plugins.common.util.a.b()) {
            i = 2;
        } else {
            i = com.oplus.systemui.plugins.common.util.a.b() ? 1 : 0;
        }
        bundle.putInt("cornerType", i);
        bundle.putInt("enableLight", g.f.A().c);
        com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e eVar = q.i;
        bundle.putBoolean("isAlwaysOnDisplayMode", eVar.D().c() && mVar.k() == EntryType.ENTRY_NOTIFICATION);
        bundle.putFloat("capsuleMiddleBlankWidth", f.b);
        com.oplus.systemui.plugins.baseservice.g gVar = eVar.D().c;
        bundle.putBoolean("keyguardShowing", gVar.b);
        bundle.putBoolean("isDark", gVar.h);
        bundle.putInt("lockscreenCapsuleTextColor", gVar.i);
        bundle.putBoolean("isScreenOn", gVar.a);
        bundle.putInt("keyguardState", gVar.j);
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        if (pluginCtx != null) {
            String[] stringArray = pluginCtx.getResources().getStringArray(R.array.immersive_default_app_list);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            bundle.putStringArrayList("immersiveDefaultAppList", new ArrayList<>(F2.W(stringArray)));
        }
        com.oplus.systemui.plugins.livealert.lib.g gVar2 = (com.oplus.systemui.plugins.livealert.lib.g) ((Function1) this.q.a).invoke(mVar.getSourceType());
        com.oplus.systemui.plugins.livealert.lib.b bVarA = gVar2 != null ? gVar2.a(mVar, new ViewBuildTaskScheduler$createTask$2$runImpl$1(1, oVar, o.class, "post", "post(Ljava/lang/Runnable;)Z", 0), bundle) : null;
        this.o = bVarA;
        if (bVarA != null) {
            bVarA.b(new com.oplus.systemui.livealert.seedling.source.g(7, this));
        }
    }
}
