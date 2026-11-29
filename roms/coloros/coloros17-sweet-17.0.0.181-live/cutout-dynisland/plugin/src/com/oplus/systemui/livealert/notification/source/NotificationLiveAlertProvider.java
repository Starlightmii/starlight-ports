package com.oplus.systemui.livealert.notification.source;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.r8.L6;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationLiveAlertProvider extends ContentProvider {
    public static final a Companion = new a();
    private static final String KEY_NOTIFICATIONS = "notifications";
    private static final String METHOD_LIVE_ALERT_NOTIFICATION = "live_alert_notification";
    private static final String METHOD_LIVE_ALERT_NOTIFICATION_POST = "live_alert_notification_post";
    private static final String METHOD_LIVE_ALERT_NOTIFICATION_REMOVE = "live_alert_notification_remove";
    private static final String TAG = "NotificationLiveAlertProvider";

    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String str, Bundle bundle) {
        List list;
        ArrayList parcelableArrayList;
        List list2;
        ArrayList parcelableArrayList2;
        List list3;
        ArrayList parcelableArrayList3;
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        int iHashCode = method.hashCode();
        com.heytap.log.core.bean.c cVar = f.e;
        if (iHashCode != -2128169695) {
            if (iHashCode != 177564002) {
                if (iHashCode == 1635887358 && method.equals(METHOD_LIVE_ALERT_NOTIFICATION_POST)) {
                    if (bundle == null || (parcelableArrayList3 = bundle.getParcelableArrayList(KEY_NOTIFICATIONS, StatusBarNotification.class)) == null || (list3 = L6.r0(parcelableArrayList3)) == null) {
                        list3 = EmptyList.b;
                    }
                    StatusBarNotification statusBarNotification = (StatusBarNotification) L6.c0(list3);
                    o.t("Base", TAG, "post sbn: " + list3 + " " + (statusBarNotification != null ? Long.valueOf(statusBarNotification.getPostTime()) : null));
                    f fVarL = cVar.l();
                    Intrinsics.checkNotNullParameter(list3, "list");
                    Object obj = com.oplus.systemui.livealert.notification.common.a.c;
                    com.heytap.log.core.bean.b.n().a().post(new b(list3, fVarL, 3));
                }
            } else if (method.equals(METHOD_LIVE_ALERT_NOTIFICATION_REMOVE)) {
                if (bundle == null || (parcelableArrayList2 = bundle.getParcelableArrayList(KEY_NOTIFICATIONS, StatusBarNotification.class)) == null || (list2 = L6.r0(parcelableArrayList2)) == null) {
                    list2 = EmptyList.b;
                }
                o.t("Base", TAG, "remove sbn " + list2);
                f fVarL2 = cVar.l();
                Intrinsics.checkNotNullParameter(list2, "list");
                Object obj2 = com.oplus.systemui.livealert.notification.common.a.c;
                com.heytap.log.core.bean.b.n().a().post(new b(list2, fVarL2, 2));
            }
        } else if (method.equals(METHOD_LIVE_ALERT_NOTIFICATION)) {
            if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList(KEY_NOTIFICATIONS, StatusBarNotification.class)) == null || (list = L6.r0(parcelableArrayList)) == null) {
                list = EmptyList.b;
            }
            o.t("Base", TAG, "notifications " + list);
            f fVarL3 = cVar.l();
            Intrinsics.checkNotNullParameter(list, "list");
            Object obj3 = com.oplus.systemui.livealert.notification.common.a.c;
            com.heytap.log.core.bean.b.n().a().post(new b(list, fVarL3, 0));
        }
        return super.call(authority, method, str, bundle);
    }

    @Override // android.content.ContentProvider
    public int delete(Uri p0, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return 0;
    }

    @Override // android.content.ContentProvider
    public String getType(Uri p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return null;
    }

    @Override // android.content.ContentProvider
    public Uri insert(Uri p0, ContentValues contentValues) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        o.d("Origin", TAG, "onCreate", null, 8);
        return true;
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri p0, String[] strArr, String str, String[] strArr2, String str2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(Uri p0, ContentValues contentValues, String str, String[] strArr) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return 0;
    }
}
