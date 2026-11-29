package com.oplus.systemui.plugins.seedling.notification.data.model;

import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.EntryType;
import com.oplus.systemui.plugins.seedling.card.ui.viewmodel.e;
import com.oplus.systemui.plugins.seedling.data.interactor.m;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b extends com.oplus.systemui.plugins.seedling.common.share.a {
    public static final e b = new e(11);
    public static volatile b c;
    public final ArrayList a;

    public b() {
        m mVar = m.o;
        m mVar2 = m.o;
        this.a = new ArrayList();
        o.t("Notification", "NotificationRepository", "NotificationRepository, init");
        mVar2.d(EntryType.ENTRY_NOTIFICATION, new com.oplus.systemui.plugins.seedling.aod.b(3, this), false);
    }
}
