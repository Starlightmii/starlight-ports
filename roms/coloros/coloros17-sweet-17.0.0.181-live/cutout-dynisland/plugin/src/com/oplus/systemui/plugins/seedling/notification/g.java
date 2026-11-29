package com.oplus.systemui.plugins.seedling.notification;

import android.content.res.Configuration;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class g implements com.oplus.systemui.plugins.baseservice.a {
    public final /* synthetic */ j a;

    public g(j jVar) {
        this.a = jVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void a(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        if (ContextHandler.Companion.getInstance().getSysUiCtx() != null) {
            j jVar = this.a;
            if (jVar.m.a(newConfig)) {
                List list = jVar.d;
                Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((com.oplus.systemui.plugins.seedling.data.interactor.n) it.next()).N();
                }
                Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
                jVar.f("onConfigChanged", list, true);
            }
        }
    }

    @Override // com.oplus.systemui.plugins.baseservice.a
    public final void b() {
        List list = this.a.d;
        Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((com.oplus.systemui.plugins.seedling.data.interactor.n) it.next()).N();
        }
    }
}
