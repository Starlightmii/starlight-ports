package com.oplus.utrace.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.os.UserHandle;
import android.os.UserManager;
import com.oplus.systemui.plugins.r8.L6;
import com.oplus.wrapper.content.pm.UserInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class UserUnlockManager {
    private static final String TAG = "UTrace.Lib.UserUnlock";
    private static final long UNLOCK_CACHE_MAX_TIME = 5000;
    private static Context context;
    private static Long unlockCacheTime;
    public static final UserUnlockManager INSTANCE = new UserUnlockManager();
    private static final Set<UserUnlockListener> mObservers = new LinkedHashSet();
    private static final BroadcastReceiver userUnlockReceiver = new BroadcastReceiver() { // from class: com.oplus.utrace.utils.UserUnlockManager$userUnlockReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context2, Intent intent) {
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Logs.INSTANCE.i("UTrace.Lib.UserUnlock", "Broadcast received " + intent.getAction() + ", user unlock! observers count:" + UserUnlockManager.mObservers.size());
            UserUnlockManager.INSTANCE.notifyAllObserver();
        }
    };

    public interface UserUnlockListener {
        void onUserUnlock();
    }

    private UserUnlockManager() {
    }

    private final UserHandle compatGetUserHandle(UserManager userManager) {
        Object objA;
        try {
            UserInfo userInfo = new com.oplus.wrapper.os.UserManager(userManager).getUserInfo(com.oplus.wrapper.os.UserHandle.myUserId());
            objA = userInfo != null ? userInfo.getUserHandle() : null;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Result.a(objA);
        return (UserHandle) (objA instanceof Result.Failure ? null : objA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyAllObserver() {
        Iterator it = L6.r0(mObservers).iterator();
        while (it.hasNext()) {
            ((UserUnlockListener) it.next()).onUserUnlock();
        }
    }

    public final void init(Context context2) {
        Object objA;
        Intrinsics.checkNotNullParameter(context2, "context");
        context = context2;
        if (isUnlocked()) {
            return;
        }
        Logs.INSTANCE.i(TAG, "Start init, register receiver, context=" + context2 + " pkg=" + context2.getPackageName());
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_UNLOCKED");
        try {
            objA = context2.registerReceiver(userUnlockReceiver, intentFilter);
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.e(TAG, "init error, exception: " + thA);
        }
    }

    public final boolean isUnlocked() {
        Object objA;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = unlockCacheTime;
        if (l != null && jElapsedRealtime - l.longValue() < UNLOCK_CACHE_MAX_TIME) {
            return true;
        }
        try {
            Context context2 = context;
            Object systemService = context2 != null ? context2.getSystemService("user") : null;
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            objA = userManager != null ? Boolean.valueOf(userManager.isUserUnlocked()) : null;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Boolean bool = (Boolean) objA;
        Logs logs = Logs.INSTANCE;
        StringBuilder sb = new StringBuilder("isUnlocked() result=");
        sb.append(bool);
        sb.append(" pkg=");
        Context context3 = context;
        sb.append(context3 != null ? context3.getPackageName() : null);
        sb.append(" currentTime=");
        sb.append(jElapsedRealtime);
        logs.i(TAG, sb.toString());
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        unlockCacheTime = zBooleanValue ? Long.valueOf(jElapsedRealtime) : null;
        return zBooleanValue;
    }

    public final void registerListener(UserUnlockListener ob) {
        Intrinsics.checkNotNullParameter(ob, "ob");
        mObservers.add(ob);
    }

    public final void release() {
        Object objA;
        Logs.INSTANCE.i(TAG, "Start release, unregister receiver");
        try {
            mObservers.clear();
            Context context2 = context;
            if (context2 != null) {
                context2.unregisterReceiver(userUnlockReceiver);
                objA = Unit.a;
            } else {
                objA = null;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.i(TAG, "release error, exception: " + thA);
        }
    }

    public final void unregisterListener(UserUnlockListener ob) {
        Intrinsics.checkNotNullParameter(ob, "ob");
        mObservers.remove(ob);
    }
}
