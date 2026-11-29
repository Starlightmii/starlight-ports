package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {
    public static final LiveAlertCardStyle a(Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Bundle bundle = notification.extras;
        String string = bundle != null ? bundle.getString("android.template") : null;
        if (TextUtils.isEmpty(string) && notification.contentView == null) {
            return LiveAlertCardStyle.d;
        }
        if (TextUtils.isEmpty(string) && notification.contentView != null) {
            return LiveAlertCardStyle.f;
        }
        if (Build.VERSION.SDK_INT >= 36 && Intrinsics.areEqual(string, com.oplus.systemui.livealert.notification.origin.a.k().getName())) {
            return LiveAlertCardStyle.g;
        }
        if (Intrinsics.areEqual(string, Notification.CallStyle.class.getName())) {
            return LiveAlertCardStyle.c;
        }
        if (Intrinsics.areEqual(string, Notification.BigTextStyle.class.getName())) {
            return LiveAlertCardStyle.e;
        }
        if (Intrinsics.areEqual(string, Notification.MediaStyle.class.getName())) {
            return LiveAlertCardStyle.i;
        }
        return Intrinsics.areEqual(string, Notification.MetricStyle.class.getName()) ? LiveAlertCardStyle.j : LiveAlertCardStyle.b;
    }
}
