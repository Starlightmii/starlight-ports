package com.platform.usercenter.account.ams.helper;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.platform.usercenter.common.util.AcLogUtil;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class AcProcessForegroundMonitor {
    private static final String TAG = "AcProcessForegroundMonitor";
    private final AcActivityLifecycleCallback mCallback;

    public static class AcActivityLifecycleCallback implements Application.ActivityLifecycleCallbacks {
        public AtomicInteger mActivityCount;

        private AcActivityLifecycleCallback() {
            this.mActivityCount = new AtomicInteger(0);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            AcLogUtil.i(AcProcessForegroundMonitor.TAG, "onActivityStarted count: " + this.mActivityCount.incrementAndGet());
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            AcLogUtil.i(AcProcessForegroundMonitor.TAG, "onActivityStopped count: " + this.mActivityCount.decrementAndGet());
        }
    }

    public static class SingleHolder {
        private static final AcProcessForegroundMonitor INSTANCE = new AcProcessForegroundMonitor();

        private SingleHolder() {
        }
    }

    public static AcProcessForegroundMonitor getInstance() {
        return SingleHolder.INSTANCE;
    }

    public boolean isForeground() {
        return this.mCallback.mActivityCount.get() > 0;
    }

    public void register(Application application) {
        application.unregisterActivityLifecycleCallbacks(this.mCallback);
        application.registerActivityLifecycleCallbacks(this.mCallback);
        AcLogUtil.i(TAG, "register");
    }

    private AcProcessForegroundMonitor() {
        this.mCallback = new AcActivityLifecycleCallback();
    }
}
