package com.platform.usercenter.tools.ui;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.wrapper.app.StatusBarManager;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import q.i;
import q.j;
import q.m;
import q.n;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationUtils {
    public static final int IMPORTANCE_DEFAULT = 3;
    public static final int IMPORTANCE_HIGH = 4;
    public static final int IMPORTANCE_LOW = 2;
    public static final int IMPORTANCE_MIN = 1;
    public static final int IMPORTANCE_NONE = 0;
    public static final int IMPORTANCE_UNSPECIFIED = -1000;
    private static final String TAG = "NotificationUtils";

    public static class ChannelConfig {
        private NotificationChannel mNotificationChannel;

        public ChannelConfig(String str, CharSequence charSequence, int i9) {
            this.mNotificationChannel = new NotificationChannel(str, charSequence, i9);
        }

        public NotificationChannel getNotificationChannel() {
            return this.mNotificationChannel;
        }

        public ChannelConfig setBypassDnd(boolean z10) {
            this.mNotificationChannel.setBypassDnd(z10);
            return this;
        }

        public ChannelConfig setDescription(String str) {
            this.mNotificationChannel.setDescription(str);
            return this;
        }

        public ChannelConfig setGroup(String str) {
            this.mNotificationChannel.setGroup(str);
            return this;
        }

        public ChannelConfig setImportance(int i9) {
            this.mNotificationChannel.setImportance(i9);
            return this;
        }

        public ChannelConfig setLightColor(int i9) {
            this.mNotificationChannel.setLightColor(i9);
            return this;
        }

        public ChannelConfig setLockscreenVisibility(int i9) {
            this.mNotificationChannel.setLockscreenVisibility(i9);
            return this;
        }

        public ChannelConfig setName(CharSequence charSequence) {
            this.mNotificationChannel.setName(charSequence);
            return this;
        }

        public ChannelConfig setShowBadge(boolean z10) {
            this.mNotificationChannel.setShowBadge(z10);
            return this;
        }

        public ChannelConfig setSound(Uri uri, AudioAttributes audioAttributes) {
            this.mNotificationChannel.setSound(uri, audioAttributes);
            return this;
        }

        public ChannelConfig setVibrationPattern(long[] jArr) {
            this.mNotificationChannel.setVibrationPattern(jArr);
            return this;
        }
    }

    public interface Consumer<T> {
        void accept(T t4);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Importance {
    }

    public static boolean areNotificationsEnabled(Context context) {
        return new n(context).f12605a.areNotificationsEnabled();
    }

    public static void cancel(String str, int i9) {
        new n(UCBasicUtils.sContext).f12605a.cancel(str, i9);
    }

    public static void cancelAll(Context context) {
        new n(context).f12605a.cancelAll();
    }

    private static void invokePanels(String str) {
        Object systemService = UCBasicUtils.sContext.getApplicationContext().getSystemService("statusbar");
        if (CompatUtils.check(30, 1)) {
            try {
                StatusBarManager statusBarManager = new StatusBarManager((android.app.StatusBarManager) systemService);
                if (TextUtils.equals(str, "expandNotificationsPanel")) {
                    statusBarManager.expandNotificationsPanel();
                    return;
                } else if (TextUtils.equals(str, "collapsePanels")) {
                    statusBarManager.collapsePanels();
                    return;
                }
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + "addon：" + th);
            }
        }
        try {
            Class.forName("android.app.StatusBarManager").getMethod(str, null).invoke(systemService, null);
        } catch (Exception e3) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e3);
        }
    }

    public static void notify(int i9, Consumer<i> consumer) {
        notify(null, i9, new ChannelConfig(UCBasicUtils.sContext.getPackageName(), UCBasicUtils.sContext.getPackageName(), 3), consumer);
    }

    public static void setNotificationBarVisibility(boolean z10) {
        invokePanels(z10 ? "expandNotificationsPanel" : "collapsePanels");
    }

    public static void cancel(int i9) {
        new n(UCBasicUtils.sContext).f12605a.cancel(null, i9);
    }

    public static void notify(String str, int i9, Consumer<i> consumer) {
        notify(str, i9, new ChannelConfig(UCBasicUtils.sContext.getPackageName(), UCBasicUtils.sContext.getPackageName(), 3), consumer);
    }

    public static void notify(int i9, ChannelConfig channelConfig, Consumer<i> consumer) {
        notify(null, i9, channelConfig, consumer);
    }

    public static void notify(String str, int i9, ChannelConfig channelConfig, Consumer<i> consumer) {
        ((NotificationManager) UCBasicUtils.sContext.getApplicationContext().getSystemService("notification")).createNotificationChannel(channelConfig.getNotificationChannel());
        Context context = UCBasicUtils.sContext;
        n nVar = new n(context);
        i iVar = new i(UCBasicUtils.sContext);
        iVar.f12589m = channelConfig.mNotificationChannel.getId();
        consumer.accept(iVar);
        Notification notificationA = iVar.a();
        Bundle bundle = notificationA.extras;
        NotificationManager notificationManager = nVar.f12605a;
        if (bundle != null && bundle.getBoolean("android.support.useSideChannel")) {
            j jVar = new j(context.getPackageName(), i9, str, notificationA);
            synchronized (n.f12603e) {
                try {
                    if (n.f12604f == null) {
                        n.f12604f = new m(context.getApplicationContext());
                    }
                    n.f12604f.f12601b.obtainMessage(0, jVar).sendToTarget();
                } catch (Throwable th) {
                    throw th;
                }
            }
            notificationManager.cancel(str, i9);
            return;
        }
        notificationManager.notify(str, i9, notificationA);
    }
}
