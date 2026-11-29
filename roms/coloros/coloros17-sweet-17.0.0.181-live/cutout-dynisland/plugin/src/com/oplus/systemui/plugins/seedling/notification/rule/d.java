package com.oplus.systemui.plugins.seedling.notification.rule;

import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.heytap.log.strategy.f;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.systemui.plugins.seedling.plugin.CoroutinesProvider;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.p;

/* JADX INFO: loaded from: classes.dex */
public final class d {
    public static final Object c = kotlin.a.a(LazyThreadSafetyMode.b, new c(0));
    public final b a;
    public final List b;

    public d() {
        Object obj = b.h;
        this.a = f.A();
        String str = SystemProperties.get("debug.systemui.live_alert_pkgs", "");
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        this.b = StringsKt.D(str, new String[]{","}, 0, 6);
        kotlinx.coroutines.a.d(CoroutinesProvider.INSTANCE.getMainScope(), null, new NotificationLARuleManager$1(this, null), 3);
    }

    public static boolean a(Notification notification) {
        Boolean bool = (Boolean) o.x(notification, "isGroupSummary", null, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static boolean b(Notification notification) {
        return Build.VERSION.SDK_INT >= 36 && ((Boolean) o.x(notification, "isPromotedOngoing", null, null)).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Set] */
    public static boolean c(StatusBarNotification statusBarNotification, NotificationLAStyle style, int i) {
        Object next;
        ?? r1;
        Object obj = b.h;
        b bVarA = f.A();
        String pkg = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(pkg, "getPackageName(...)");
        bVarA.getClass();
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        Intrinsics.checkNotNullParameter(style, "style");
        Iterator it = ((Iterable) ((p) bVarA.b.b).getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.areEqual(pkg, ((a) next).a));
        a aVar = (a) next;
        if (((aVar == null || (r1 = aVar.e) == 0) ? false : r1.contains(style)) && i > 1) {
            Notification notification = statusBarNotification.getNotification();
            Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
            if (!a(notification)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0026  */
    public static boolean d(StatusBarNotification statusBarNotification, NotificationLAStyle notificationLAStyle) {
        Object next;
        boolean z;
        if (notificationLAStyle == NotificationLAStyle.g) {
            Object obj = b.h;
            b bVarA = f.A();
            String pkg = statusBarNotification.getPackageName();
            Intrinsics.checkNotNullExpressionValue(pkg, "getPackageName(...)");
            bVarA.getClass();
            Intrinsics.checkNotNullParameter(pkg, "pkg");
            int i = bVarA.g;
            if (i == -1) {
                Iterator it = ((Iterable) ((p) bVarA.b.b).getValue()).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(pkg, ((a) next).a));
                a aVar = (a) next;
                if (aVar != null) {
                    z = aVar.d;
                } else {
                    z = false;
                }
            } else if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Notification notification = statusBarNotification.getNotification();
                Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
                if (!a(notification)) {
                    Notification notification2 = statusBarNotification.getNotification();
                    Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
                    Bundle bundle = notification2.extras;
                    if ((bundle != null ? bundle.getInt("android.callType", 0) : 0) == 2) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean e(StatusBarNotification statusBarNotification) {
        boolean zBooleanValue;
        Bundle bundle;
        CharSequence charSequence;
        Object objA;
        String[] strArr;
        PackageManager packageManager;
        Object obj = b.h;
        b bVarA = f.A();
        String pkg = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(pkg, "getPackageName(...)");
        bVarA.getClass();
        Intrinsics.checkNotNullParameter(pkg, "pkg");
        if (!((List) ((p) bVarA.f.b).getValue()).contains(pkg)) {
            return false;
        }
        Notification notification = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        String packageName = statusBarNotification.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String string = notification.extras.getString("oplusLiveAlertAppConfig");
        if (string == null || StringsKt.isBlank(string) || a(notification) || (bundle = notification.extras) == null || (charSequence = bundle.getCharSequence("android.title")) == null || charSequence.length() <= 0 || notification.getSmallIcon() == null) {
            zBooleanValue = false;
        } else {
            try {
                Context hostContext = CallHandler.Companion.getInstance().getHostContext();
                PackageInfo packageInfo = (hostContext == null || (packageManager = hostContext.getPackageManager()) == null) ? null : packageManager.getPackageInfo(packageName, 4096);
                objA = Boolean.valueOf((packageInfo == null || (strArr = packageInfo.requestedPermissions) == null || !F2.Q(strArr, "android.permission.POST_PROMOTED_NOTIFICATIONS")) ? false : true);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Object obj2 = Boolean.FALSE;
            if (objA instanceof Result.Failure) {
                objA = obj2;
            }
            zBooleanValue = ((Boolean) objA).booleanValue();
        }
        return zBooleanValue;
    }

    public static boolean f(StatusBarNotification statusBarNotification, NotificationLAStyle notificationLAStyle) {
        if (notificationLAStyle != NotificationLAStyle.h) {
            return false;
        }
        Notification notification = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        if (a(notification)) {
            return false;
        }
        Notification notification2 = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
        return b(notification2);
    }

    public static boolean g(StatusBarNotification statusBarNotification, NotificationLAStyle style) {
        Object obj = b.h;
        b bVarA = f.A();
        bVarA.getClass();
        Intrinsics.checkNotNullParameter(style, "style");
        if (!((Set) ((p) bVarA.d.b).getValue()).contains(style)) {
            return false;
        }
        Notification notification = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        return b(notification);
    }

    public static NotificationLAStyle i(String str, Notification notification) {
        if (TextUtils.isEmpty(str) && notification.contentView == null) {
            return NotificationLAStyle.c;
        }
        if (TextUtils.isEmpty(str) && notification.contentView != null) {
            return NotificationLAStyle.e;
        }
        if (Build.VERSION.SDK_INT >= 36 && Intrinsics.areEqual(str, com.oplus.systemui.livealert.notification.origin.a.k().getName())) {
            return NotificationLAStyle.f;
        }
        if (Intrinsics.areEqual(str, Notification.BigTextStyle.class.getName())) {
            return NotificationLAStyle.d;
        }
        if (Intrinsics.areEqual(str, Notification.CallStyle.class.getName())) {
            return NotificationLAStyle.g;
        }
        return Intrinsics.areEqual(str, Notification.MetricStyle.class.getName()) ? NotificationLAStyle.h : NotificationLAStyle.b;
    }

    public final boolean h(StatusBarNotification statusBarNotification, NotificationLAStyle notificationLAStyle) {
        if (!this.b.contains(statusBarNotification.getPackageName()) || notificationLAStyle == NotificationLAStyle.b) {
            return false;
        }
        Notification notification = statusBarNotification.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification, "getNotification(...)");
        return !a(notification);
    }
}
