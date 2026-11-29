package com.oplus.systemui.livealert.notification.source;

import android.content.res.Configuration;
import android.os.Looper;
import com.oplus.systemui.livealert.classic.source.h;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.livealert.lib.g;
import com.oplus.systemui.plugins.livealert.lib.l;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationDataSourceProvider implements com.oplus.systemui.plugins.livealert.lib.e {
    private com.oplus.systemui.plugins.livealert.lib.d notificationRepository;
    private g notificationViewBuilder;
    private final SourceType sourceType = SourceType.SOURCE_NOTIFICATION;

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void attach(l context, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(context, "liveAlertContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        com.oplus.systemui.livealert.notification.common.b bVarK = com.oplus.systemui.livealert.notification.common.b.b.k();
        Intrinsics.checkNotNullParameter(context, "context");
        bVarK.a = context;
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        com.oplus.systemui.livealert.notification.common.a aVarN = com.heytap.log.core.bean.b.n();
        aVarN.getClass();
        Looper bgLooper = context.d;
        Intrinsics.checkNotNullParameter(bgLooper, "bgLooper");
        aVarN.b = bgLooper;
        this.notificationRepository = getLiveAlertRepository();
        this.notificationViewBuilder = getLiveAlertViewBuilder();
        callback.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void create() {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void destroy() {
        f fVarL = f.e.l();
        EmptyList list = EmptyList.b;
        Intrinsics.checkNotNullParameter(list, "list");
        Object obj = com.oplus.systemui.livealert.notification.common.a.c;
        com.heytap.log.core.bean.b.n().a().post(new b(list, fVarL, 0));
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void detach() {
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public com.oplus.systemui.plugins.livealert.lib.d getLiveAlertRepository() {
        com.oplus.systemui.plugins.livealert.lib.d dVar = this.notificationRepository;
        return dVar == null ? f.e.l() : dVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public g getLiveAlertViewBuilder() {
        g gVar = this.notificationViewBuilder;
        return gVar == null ? new h(1) : gVar;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public SourceType getSourceType() {
        return this.sourceType;
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        f fVarL = f.e.l();
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Iterator it = fVarL.b.entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                for (com.oplus.systemui.plugins.livealert.lib.h hVar : ((com.oplus.systemui.livealert.notification.origin.d) it2.next()).j()) {
                    com.oplus.systemui.livealert.notification.origin.e eVar = hVar instanceof com.oplus.systemui.livealert.notification.origin.e ? (com.oplus.systemui.livealert.notification.origin.e) hVar : null;
                    if (eVar != null) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        eVar.c.notifyConfigurationChanged(newConfig);
                    }
                }
            }
        }
    }

    @Override // com.oplus.systemui.plugins.livealert.lib.e
    public void notifyProcessDied(int i, int i2, String str) {
    }
}
