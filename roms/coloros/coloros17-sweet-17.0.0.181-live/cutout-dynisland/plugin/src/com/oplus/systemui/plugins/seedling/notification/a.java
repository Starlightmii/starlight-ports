package com.oplus.systemui.plugins.seedling.notification;

import com.oplus.systemui.plugins.baseservice.keyguard.LockNtfMode;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.L6;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements com.oplus.systemui.plugins.baseservice.keyguard.a {
    public final /* synthetic */ c a;

    public a(c cVar) {
        this.a = cVar;
    }

    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void b(LockNtfMode lockNtfMode, String reason, List curItem) {
        Intrinsics.checkNotNullParameter(lockNtfMode, "lockNtfMode");
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(curItem, "curItem");
        o.t("Notification", "ImmersiveStateController", "onLockNtfModeChanged, lockNtfMode=" + lockNtfMode + ", reason=" + reason + ", curItem=" + curItem);
        String str = (String) L6.c0(curItem);
        if (str == null || Intrinsics.areEqual(str, "null")) {
            return;
        }
        c cVar = this.a;
        cVar.c = str;
        cVar.b = lockNtfMode;
    }

    @Override // com.oplus.systemui.plugins.baseservice.keyguard.a
    public final void c(boolean z) {
    }
}
