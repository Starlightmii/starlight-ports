package com.oplus.systemui.plugins.r8;

import com.oplus.seedling.sdk.SeedlingSdk;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S8 implements ThreadFactory {
    public final /* synthetic */ int a;

    public /* synthetic */ S8(int i) {
        this.a = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.a) {
            case 0:
                return new Thread(runnable, "pcs_convert");
            case 1:
                return SeedlingSdk.initInterfaceScope$lambda$2(runnable);
            default:
                return new Thread(runnable, "PantanalCardSdk");
        }
    }
}
