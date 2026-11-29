package com.oplus.systemui.livealert.seedling.origin;

import android.content.Context;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class A implements Runnable {
    public final Context b;
    public final int c;
    public final B d;
    public w e;
    public volatile boolean f;
    public volatile boolean g;

    public A(Context hostContext, int i, B mainHandler, w wVar) {
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(mainHandler, "mainHandler");
        this.b = hostContext;
        this.c = i;
        this.d = mainHandler;
        this.e = wVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f) {
            com.oplus.systemui.plugins.common.util.o.d("Base", "SeedlingSdkController", AbstractC0517rj.h(this.c, "ignore isSupportFluidCloud, userId: "), null, 8);
            return;
        }
        com.oplus.systemui.plugins.common.util.o.t("Base", "SeedlingSdkController", "init seedling sdk, userId: " + this.c);
        I userContext = new I(this.b, this.c);
        z callback = new z(0, this, userContext);
        Intrinsics.checkNotNullParameter(userContext, "userContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SeedlingSdk.isSupportFluidCloud(userContext, callback);
    }
}
