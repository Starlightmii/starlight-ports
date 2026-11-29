package com.heytap.mcssdk.d;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.service.notification.StatusBarNotification;

/* JADX INFO: loaded from: classes.dex */
public class a {
    public static Notification a(Context context, String str, g7.b bVar) {
        Notification.Builder builder = new Notification.Builder(context);
        builder.setChannelId(com.heytap.mcssdk.b.a.f4985a);
        builder.setGroup(str);
        builder.setGroupSummary(true);
        if (a(builder, bVar)) {
            return builder.build();
        }
        return null;
    }

    public static NotificationManager a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return (NotificationManager) context.getSystemService("notification");
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean a(Notification.Builder builder, g7.b bVar) {
        throw null;
    }

    public static boolean a(NotificationManager notificationManager, String str, int i7) {
        StatusBarNotification[] statusBarNotificationArrA = a(notificationManager, str);
        if (statusBarNotificationArrA != null && statusBarNotificationArrA.length != 0) {
            for (StatusBarNotification statusBarNotification : statusBarNotificationArrA) {
                if (statusBarNotification.getId() == i7) {
                    return true;
                }
            }
        }
        return false;
    }

    public static StatusBarNotification[] a(NotificationManager notificationManager, String str) {
        return notificationManager.getActiveNotifications();
    }
}
