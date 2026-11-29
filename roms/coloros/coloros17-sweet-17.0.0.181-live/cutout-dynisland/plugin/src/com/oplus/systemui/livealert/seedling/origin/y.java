package com.oplus.systemui.livealert.seedling.origin;

import com.oplus.channel.server.IUserContext;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import pantanal.app.bean.PantaCardEngineType;

/* JADX INFO: loaded from: classes.dex */
public final class y {
    public final IUserContext a;
    public boolean b;
    public int c;
    public volatile boolean d;
    public final /* synthetic */ C e;

    public y(C c, IUserContext userContext) {
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        this.e = c;
        this.a = userContext;
        this.c = -1;
    }

    public final void a(PantaCardEngineType engineType) {
        Intrinsics.checkNotNullParameter(engineType, "engineType");
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "init onSuccess..isDestroy: " + this.b + " userId: " + this.a.getUserId());
        if (this.b) {
            return;
        }
        this.c = 1;
        Iterator it = this.e.a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0021g) it.next()).onSuccess();
        }
        this.e.b = 0;
    }
}
