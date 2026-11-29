package com.oplus.systemui.plugins.seedling.data.interactor;

import android.content.Context;
import android.os.Looper;
import com.oplus.systemui.livealert.seedling.origin.z;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e c = new com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e(7);
    public static final Object d = kotlin.collections.a.J(new Pair(SourceType.SOURCE_SEEDLING, "com.oplus.systemui.livealert.seedling.source.SeedlingSourceProvider"), new Pair(SourceType.SOURCE_NOTIFICATION, "com.oplus.systemui.livealert.notification.source.NotificationDataSourceProvider"), new Pair(SourceType.SOURCE_COMMON, "com.oplus.systemui.livealert.classic.source.DefaultDataSourceProvider"));
    public static volatile q e;
    public final LinkedHashMap a = new LinkedHashMap();
    public final p b = new p(0, this);

    public final void a() {
        ContextHandler.Companion companion = ContextHandler.Companion;
        Context sysUiCtx = companion.getInstance().getSysUiCtx();
        if (sysUiCtx != null) {
            int i = ((com.oplus.systemui.plugins.baseservice.i) com.heytap.log.strategy.f.r(com.oplus.systemui.plugins.baseservice.i.class)).f;
            Context pluginCtx = companion.getInstance().getPluginCtx();
            if (pluginCtx != null) {
                LinkedHashMap linkedHashMap = this.a;
                com.oplus.systemui.plugins.common.util.o.t("Base", "LiveAlertSourceResolver", "attachSeedlingIfNeeded: sourceMap: " + linkedHashMap + "}");
                Pair pair = (Pair) linkedHashMap.get(SourceType.SOURCE_SEEDLING);
                if (pair == null || ((Boolean) pair.d()).booleanValue()) {
                    return;
                }
                Object obj = com.oplus.systemui.plugins.seedling.util.b.c;
                Looper looper = com.heytap.log.core.bean.b.q().getLooper();
                if (looper != null) {
                    ((com.oplus.systemui.plugins.livealert.lib.e) pair.c()).attach(new com.oplus.systemui.plugins.livealert.lib.l(sysUiCtx, pluginCtx, i, looper), new z(9, this, pair));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Map] */
    public final void b() {
        SourceType sourceType = SourceType.SOURCE_SEEDLING;
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        String str = (String) d.get(sourceType);
        if (str != null) {
            com.oplus.systemui.plugins.livealert.lib.e eVar = (com.oplus.systemui.plugins.livealert.lib.e) com.oplus.systemui.plugins.common.util.o.y(str, null, new Object[0]);
            eVar.create();
            this.a.put(sourceType, new Pair(eVar, Boolean.FALSE));
        }
    }
}
