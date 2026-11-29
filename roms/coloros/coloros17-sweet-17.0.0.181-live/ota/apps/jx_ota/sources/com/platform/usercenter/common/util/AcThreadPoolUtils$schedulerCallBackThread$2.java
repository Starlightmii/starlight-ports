package com.platform.usercenter.common.util;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001H\n¢\u0006\u0002\b\u0003"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 48)
public final class AcThreadPoolUtils$schedulerCallBackThread$2 extends Lambda implements sf.a {
    public static final AcThreadPoolUtils$schedulerCallBackThread$2 INSTANCE = new AcThreadPoolUtils$schedulerCallBackThread$2();

    public AcThreadPoolUtils$schedulerCallBackThread$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Thread invoke$lambda$0(Runnable runnable) {
        return new Thread(runnable, "schedulerCallBackThread");
    }

    @Override // sf.a
    /* JADX INFO: renamed from: invoke */
    public final ExecutorService mo43invoke() {
        return Executors.newCachedThreadPool(new a(0));
    }
}
