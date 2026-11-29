package com.oplus.account.netrequest.intercepter;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CountDownLatch f7200a;

    public a(CountDownLatch countDownLatch) {
        this.f7200a = countDownLatch;
    }

    public final void a(boolean z10) {
        e9.a.G("AcIntercept.Init", Thread.currentThread() + " other request, in callback to countdown:" + z10);
        b.f7201b.remove(this);
        this.f7200a.countDown();
    }
}
