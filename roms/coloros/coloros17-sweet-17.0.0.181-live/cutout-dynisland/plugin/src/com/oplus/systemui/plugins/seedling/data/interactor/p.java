package com.oplus.systemui.plugins.seedling.data.interactor;

import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p implements com.oplus.systemui.plugins.seedling.state.e {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ p(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // com.oplus.systemui.plugins.seedling.state.e
    public final void h(boolean z) {
        switch (this.a) {
            case 0:
                com.heytap.log.a.u("onKeyguardShowChanged ", "Base", "LiveAlertSourceResolver", z);
                if (!z) {
                    ((q) this.b).a();
                }
                break;
            default:
                com.oplus.systemui.plugins.common.util.o.d("Notification", "NotificationController", AbstractC0517rj.j("onKeyguardShowChanged: isShow=", z), null, 8);
                com.oplus.systemui.plugins.seedling.notification.j jVar = (com.oplus.systemui.plugins.seedling.notification.j) this.b;
                if (z != jVar.l) {
                    jVar.l = z;
                    if (!z) {
                        List list = jVar.d;
                        Intrinsics.checkNotNullExpressionValue(list, "access$getNotificationinfoList$p(...)");
                        jVar.f("Keyguard state change", list, false);
                        com.oplus.systemui.plugins.seedling.notification.j.a(jVar, jVar.d, false);
                        jVar.g.clear();
                    } else {
                        jVar.b();
                    }
                }
                break;
        }
    }
}
