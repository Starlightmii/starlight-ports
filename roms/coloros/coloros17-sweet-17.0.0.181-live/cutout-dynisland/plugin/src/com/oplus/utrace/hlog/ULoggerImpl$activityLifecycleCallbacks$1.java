package com.oplus.utrace.hlog;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.oplus.utrace.utils.Logs;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ULoggerImpl$activityLifecycleCallbacks$1 implements Application.ActivityLifecycleCallbacks {
    final /* synthetic */ ULoggerImpl this$0;

    public ULoggerImpl$activityLifecycleCallbacks$1(ULoggerImpl uLoggerImpl) {
        this.this$0 = uLoggerImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onActivityStopped$lambda$1$lambda$0(ULoggerImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.tryFlushInThread(true);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        Object objA;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ULoggerImpl uLoggerImpl = this.this$0;
        try {
            objA = Boolean.valueOf(uLoggerImpl.getHandler().post(new a(2, uLoggerImpl)));
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        ULoggerImpl uLoggerImpl2 = this.this$0;
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.d("UTrace.Sdk.HLog.ULoggerImpl", uLoggerImpl2.logPrefix + " onActivityStopped exception=" + thA.getMessage(), thA);
        }
    }
}
