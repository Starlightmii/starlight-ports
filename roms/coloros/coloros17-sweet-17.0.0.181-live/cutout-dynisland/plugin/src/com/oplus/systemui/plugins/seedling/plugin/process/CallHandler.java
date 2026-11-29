package com.oplus.systemui.plugins.seedling.plugin.process;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.plugins.statusbar.SeedlingPlugin;
import com.heytap.log.a;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.seedling.plugin.BundleSingletonProvider;
import com.oplus.utrace.db.UTraceSQLiteHelperKt;
import com.oplus.wrapper.app.StatusBarManager;
import java.io.PrintWriter;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class CallHandler extends HandlerBase {
    public static final Companion Companion = new Companion(null);
    private static final String METHOD_CHECK_LIVE_ALERT_ENABLE_STATE = "checkLiveAlertEnableState";
    private static final String METHOD_DISALLOW_STATUS_BAR_ICON_SCALE = "disallowStatusBarIconScale";
    private static final String METHOD_DISMISS_NOTIFICATION_LIVE_ALERT = "dismissNotificationLiveAlert";
    private static final String METHOD_IS_MENU_ICON_WITH_RESOURCE_SUPPORTED = "isMenuIconWithResourceSupported";
    private static final String METHOD_NOTIFY_LIVE_ALERT_CHANGED = "notifyLiveAlertChanged";
    private static final String METHOD_REQUEST_IMMERSIVE_STATE = "requestImmersiveState";
    private static final String METHOD_UPDATE_LOCK_WALLPAPER = "updateLockWallpaper";
    private static final String PARAM_IS_DISALLOWED = "isDisallowed";
    private static final String PARAM_IS_SUPPORTED = "isSupported";
    private static final String PARAM_ITEM = "item";
    private static final String PARAM_LIVE_ALERT_ENABLE_STATE = "liveAlertEnableState";
    private static final String PARAM_LOCK_WALLPAPER = "lockWallpaper";
    private static final String PARAM_MODE = "mode";
    private static final String PARAM_NOTIFICATION_KEY = "key";
    private static final String PARAM_PKG = "pkg";
    private static final String PARAM_REASON = "reason";
    private static final String PARAM_UID = "uid";
    private static final int SCENE_TYPE_ANIMATION = 3006;
    private static final int SCENE_TYPE_EVENT_TRIGGERED = 3007;
    private static final String TAG = "CallHandler";
    private static volatile CallHandler instance;
    private int setAnimationUXCount;

    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CallHandler getInstance() {
            CallHandler callHandler;
            CallHandler callHandler2 = CallHandler.instance;
            if (callHandler2 != null) {
                return callHandler2;
            }
            synchronized (this) {
                callHandler = CallHandler.instance;
                if (callHandler == null) {
                    callHandler = new CallHandler();
                    CallHandler.instance = callHandler;
                }
            }
            return callHandler;
        }

        private Companion() {
        }
    }

    public static /* synthetic */ void schedForAnimation$default(CallHandler callHandler, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        callHandler.schedForAnimation(str, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bundle setStatusBarVisible(Bundle bundle) {
        SeedlingPlugin.IStub stub = getStub();
        if (stub == null) {
            return null;
        }
        stub.call(bundle);
        return null;
    }

    public final boolean checkLiveAlertEnableState(String pkg, int i) {
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Bundle bundle = BundleSingletonProvider.getBundle(METHOD_CHECK_LIVE_ALERT_ENABLE_STATE, PARAM_PKG, pkg);
        bundle.putInt(PARAM_UID, i);
        SeedlingPlugin.IStub stub = getStub();
        Bundle bundleCall = stub != null ? stub.call(bundle) : null;
        if (bundleCall != null) {
            return bundleCall.getBoolean(PARAM_LIVE_ALERT_ENABLE_STATE, false);
        }
        return false;
    }

    public final void disallowStatusBarIconScale(boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("method", METHOD_DISALLOW_STATUS_BAR_ICON_SCALE);
        bundle.putBoolean(PARAM_IS_DISALLOWED, z);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void dismissNotificationLiveAlert(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = BundleSingletonProvider.getBundle(METHOD_DISMISS_NOTIFICATION_LIVE_ALERT, PARAM_NOTIFICATION_KEY, key);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void dump(PrintWriter pw) {
        Intrinsics.checkNotNullParameter(pw, "pw");
        pw.println("CallHandler  state: ");
        pw.println("\tprocessors: " + getProcessors());
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public String getProcessorKey() {
        return "method";
    }

    public final List<StatusBarNotification> getSbnList() {
        return EmptyList.b;
    }

    public final void hideNotificationCenter() {
        try {
            Context hostContext = getHostContext();
            Object systemService = hostContext != null ? hostContext.getSystemService("statusbar") : null;
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.StatusBarManager");
            new StatusBarManager((android.app.StatusBarManager) systemService).collapsePanels();
        } catch (ClassCastException e) {
            a.q(8, "hideNotificationCenter:not hide notification center,", e.getMessage(), "Origin", TAG);
        }
    }

    public final boolean isMenuIconWithResourceSupported() {
        Bundle bundle = BundleSingletonProvider.getBundle(METHOD_IS_MENU_ICON_WITH_RESOURCE_SUPPORTED);
        SeedlingPlugin.IStub stub = getStub();
        Bundle bundleCall = stub != null ? stub.call(bundle) : null;
        if (bundleCall != null) {
            return bundleCall.getBoolean(PARAM_IS_SUPPORTED, false);
        }
        return false;
    }

    public final void notifyCapsuleChange(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putString("method", "notifyCapsuleChangeToLauncher");
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void notifyLiveAlertRuleChanged() {
        Bundle bundle = BundleSingletonProvider.getBundle(METHOD_NOTIFY_LIVE_ALERT_CHANGED);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void onDestroy() {
        instance = null;
        this.setAnimationUXCount = 0;
    }

    @Override // com.oplus.systemui.plugins.seedling.plugin.process.HandlerBase
    public void register() {
        getProcessors().put("setForceStatusBarVisible", new CallHandler$register$1$1(this));
    }

    public final void requestImmersiveState(int i, int i2, String item) {
        Intrinsics.checkNotNullParameter(item, "item");
        Bundle bundle = new Bundle();
        bundle.putString("method", METHOD_REQUEST_IMMERSIVE_STATE);
        bundle.putInt(PARAM_MODE, i);
        bundle.putInt(PARAM_REASON, i2);
        bundle.putString(PARAM_ITEM, item);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void schedForAnimation(String animationType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(animationType, "animationType");
        if (z) {
            this.setAnimationUXCount++;
        } else {
            int i = this.setAnimationUXCount - 1;
            this.setAnimationUXCount = i;
            if (i > 0) {
                o.B("Origin", TAG, "still need UX setAnimationUXCount " + i, 8);
                return;
            }
        }
        Bundle bundle = new Bundle();
        bundle.putString("method", "setProcessUx");
        bundle.putInt(UTraceSQLiteHelperKt.COL_TYPE, SCENE_TYPE_ANIMATION);
        bundle.putBoolean("open", z);
        bundle.putString("animationType", animationType);
        bundle.putBoolean("suppressNotification", z2);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void schedForEventTriggered(String eventType, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Bundle bundle = new Bundle();
        bundle.putString("method", "setProcessUx");
        bundle.putInt(UTraceSQLiteHelperKt.COL_TYPE, SCENE_TYPE_EVENT_TRIGGERED);
        bundle.putBoolean("open", z);
        bundle.putString("eventType", eventType);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }

    public final void updateLockWallpaper(Bitmap lockWallpaper) {
        Intrinsics.checkNotNullParameter(lockWallpaper, "lockWallpaper");
        Bundle bundle = new Bundle();
        bundle.putString("method", METHOD_UPDATE_LOCK_WALLPAPER);
        bundle.putParcelable(PARAM_LOCK_WALLPAPER, lockWallpaper);
        SeedlingPlugin.IStub stub = getStub();
        if (stub != null) {
            stub.call(bundle);
        }
    }
}
