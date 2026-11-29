package com.platform.usercenter.common.util;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8445a;

    public /* synthetic */ a(int i9) {
        this.f8445a = i9;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f8445a) {
            case 0:
                return AcThreadPoolUtils$schedulerCallBackThread$2.invoke$lambda$0(runnable);
            default:
                return AcThreadPoolUtils$schedulerThread$2.invoke$lambda$0(runnable);
        }
    }
}
