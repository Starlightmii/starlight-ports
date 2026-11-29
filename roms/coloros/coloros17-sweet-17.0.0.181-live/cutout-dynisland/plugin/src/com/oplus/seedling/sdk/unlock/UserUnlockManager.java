package com.oplus.seedling.sdk.unlock;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.oplus.channel.server.IUserContext;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.seedling.sdk.SeedlingSdk;
import com.oplus.systemui.plugins.r8.AbstractC0200g8;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Oh;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.a;
import kotlinx.coroutines.c;

/* JADX INFO: loaded from: classes.dex */
public final class UserUnlockManager {
    private static final String TAG = "UserUnlockManager";
    public static final UserUnlockManager INSTANCE = new UserUnlockManager();
    private static AtomicBoolean hasInit = new AtomicBoolean(false);
    private static final CopyOnWriteArrayList<Function1<Boolean, Unit>> callbackList = new CopyOnWriteArrayList<>();
    private static final BroadcastReceiver userUnlockReceiver = new BroadcastReceiver() { // from class: com.oplus.seedling.sdk.unlock.UserUnlockManager$userUnlockReceiver$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            ILog.DefaultImpls.i$default(Oh.b, "UserUnlockManager", "onReceive observers count:" + UserUnlockManager.callbackList.size() + ",action:" + intent.getAction(), false, null, false, 0, false, null, 252, null);
            a.d(AbstractC0200g8.a((c) com.pantanal.fundation.internal.thread.a.b.getValue()), null, new UserUnlockManager$userUnlockReceiver$1$onReceive$1(context, null), 3);
        }
    };

    private UserUnlockManager() {
    }

    private final void addCallback(Function1<? super Boolean, Unit> function1) {
        CopyOnWriteArrayList<Function1<Boolean, Unit>> copyOnWriteArrayList = callbackList;
        if (!copyOnWriteArrayList.contains(function1)) {
            copyOnWriteArrayList.add(function1);
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(copyOnWriteArrayList.size(), "addCallback current size:"), false, null, false, 0, false, null, 252, null);
    }

    private final void clearCallbacks() {
        CopyOnWriteArrayList<Function1<Boolean, Unit>> copyOnWriteArrayList = callbackList;
        if (!copyOnWriteArrayList.isEmpty()) {
            copyOnWriteArrayList.clear();
        }
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.h(copyOnWriteArrayList.size(), "clearCallbacks cache callbackList size :"), false, null, false, 0, false, null, 252, null);
    }

    public static /* synthetic */ void init$default(UserUnlockManager userUnlockManager, Function1 function1, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        userUnlockManager.init(function1, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void notifyAllObserver(boolean z) {
        Object objA;
        ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.j("notifyAllObserver finally to entrancePkgName isSupport:", z), false, null, false, 0, false, null, 252, null);
        Iterator<T> it = callbackList.iterator();
        while (it.hasNext()) {
            try {
                ((Function1) it.next()).invoke(Boolean.valueOf(z));
                objA = Unit.a;
            } catch (Throwable th) {
                objA = b.a(th);
            }
            if (Result.a(objA) != null) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.j("notifyAllObserver finally to entrancePkgName isSupport:", z), false, null, false, 0, false, null, 252, null);
            }
        }
    }

    public final void init(Function1<? super Boolean, Unit> onConditionChange, boolean z) {
        Object objA;
        Intrinsics.checkNotNullParameter(onConditionChange, "onConditionChange");
        if (z) {
            addCallback(onConditionChange);
        }
        if (!hasInit.compareAndSet(false, true)) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "interface init has already init, just ignore", false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.USER_UNLOCKED");
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            if (seedlingSdk.getCurUserContext$pantanal_client_release() != null) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "interface init, registerReceiver with userContext", false, null, false, 0, false, null, 252, null);
                IUserContext curUserContext$pantanal_client_release = seedlingSdk.getCurUserContext$pantanal_client_release();
                if (curUserContext$pantanal_client_release != null) {
                    curUserContext$pantanal_client_release.registerReceiver(userUnlockReceiver, intentFilter);
                    objA = Unit.a;
                } else {
                    objA = null;
                }
            } else {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "interface init, registerReceiver with normal context", false, null, false, 0, false, null, 252, null);
                objA = seedlingSdk.getSAppContext$pantanal_client_release().registerReceiver(userUnlockReceiver, intentFilter);
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        if (Result.a(objA) != null) {
            hasInit.set(false);
            ILog.DefaultImpls.i$default(Oh.b, TAG, "interface init error", false, null, false, 0, false, null, 252, null);
        }
    }

    public final void release() {
        Object objA;
        clearCallbacks();
        if (!hasInit.compareAndSet(true, false)) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "interface release has not init, just ignore", false, null, false, 0, false, null, 252, null);
            return;
        }
        try {
            SeedlingSdk seedlingSdk = SeedlingSdk.INSTANCE;
            if (seedlingSdk.getCurUserContext$pantanal_client_release() != null) {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "interface release, unregisterReceiver with userContext", false, null, false, 0, false, null, 252, null);
                IUserContext curUserContext$pantanal_client_release = seedlingSdk.getCurUserContext$pantanal_client_release();
                if (curUserContext$pantanal_client_release != null) {
                    curUserContext$pantanal_client_release.unregisterReceiver(userUnlockReceiver);
                    objA = Unit.a;
                } else {
                    objA = null;
                }
            } else {
                ILog.DefaultImpls.i$default(Oh.b, TAG, "interface release, unregisterReceiver with normal context", false, null, false, 0, false, null, 252, null);
                seedlingSdk.getSAppContext$pantanal_client_release().unregisterReceiver(userUnlockReceiver);
                objA = Unit.a;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            hasInit.set(true);
            ILog.DefaultImpls.e$default(Oh.b, TAG, com.heytap.log.a.B("interface release error,msg = ", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
    }

    public final void removeCallBack(Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        CopyOnWriteArrayList<Function1<Boolean, Unit>> copyOnWriteArrayList = callbackList;
        if (!copyOnWriteArrayList.contains(callback)) {
            ILog.DefaultImpls.i$default(Oh.b, TAG, "removeCallBack result:no cache", false, null, false, 0, false, null, 252, null);
        } else {
            ILog.DefaultImpls.i$default(Oh.b, TAG, AbstractC0517rj.j("removeCallBack result:", copyOnWriteArrayList.remove(callback)), false, null, false, 0, false, null, 252, null);
        }
    }
}
