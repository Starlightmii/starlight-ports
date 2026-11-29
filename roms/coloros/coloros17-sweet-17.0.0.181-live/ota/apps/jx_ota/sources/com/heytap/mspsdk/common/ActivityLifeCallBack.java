package com.heytap.mspsdk.common;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.heytap.mspsdk.log.MspLog;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ActivityLifeCallBack implements Application.ActivityLifecycleCallbacks {
    private static final String GET_ACTIVITY_REFLECT = "getActivityReflect: ";
    private static final String TAG = "ActivityLifeCallBack";
    private Activity mActivity;

    public static class Holder {
        private static final ActivityLifeCallBack INSTANCE = new ActivityLifeCallBack();

        private Holder() {
        }
    }

    private static Activity getActivityReflect() {
        MspLog.d(TAG, "get activity from reflect");
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objInvoke = cls.getMethod("currentActivityThread", null).invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            for (Object obj : ((Map) declaredField.get(objInvoke)).values()) {
                Class<?> cls2 = obj.getClass();
                Field declaredField2 = cls2.getDeclaredField("paused");
                declaredField2.setAccessible(true);
                if (!declaredField2.getBoolean(obj)) {
                    Field declaredField3 = cls2.getDeclaredField("activity");
                    declaredField3.setAccessible(true);
                    return (Activity) declaredField3.get(obj);
                }
            }
        } catch (ClassNotFoundException e3) {
            MspLog.e(TAG, GET_ACTIVITY_REFLECT + e3.getMessage());
        } catch (IllegalAccessException e10) {
            MspLog.e(TAG, GET_ACTIVITY_REFLECT + e10.getMessage());
        } catch (NoSuchFieldException e11) {
            MspLog.e(TAG, GET_ACTIVITY_REFLECT + e11.getMessage());
        } catch (NoSuchMethodException e12) {
            MspLog.e(TAG, GET_ACTIVITY_REFLECT + e12.getMessage());
        } catch (InvocationTargetException e13) {
            MspLog.e(TAG, GET_ACTIVITY_REFLECT + e13.getMessage());
        }
        return null;
    }

    public static ActivityLifeCallBack getInstance() {
        return Holder.INSTANCE;
    }

    public Activity getActivity() {
        Activity activity = this.mActivity;
        return activity == null ? getActivityReflect() : activity;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        MspLog.iIgnore(TAG, "onActivityCreated ".concat(activity.getClass().getSimpleName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        this.mActivity = null;
        MspLog.iIgnore(TAG, "onActivityPaused ".concat(activity.getClass().getSimpleName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        this.mActivity = activity;
        MspLog.iIgnore(TAG, "onActivityResumed ".concat(activity.getClass().getSimpleName()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        MspLog.iIgnore(TAG, "onActivityStopped ".concat(activity.getClass().getSimpleName()));
    }

    private ActivityLifeCallBack() {
    }
}
