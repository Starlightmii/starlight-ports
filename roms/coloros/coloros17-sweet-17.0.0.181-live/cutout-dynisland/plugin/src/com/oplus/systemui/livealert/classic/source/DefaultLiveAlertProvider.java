package com.oplus.systemui.livealert.classic.source;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.oplus.systemui.plugins.baseservice.i;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.wrapper.os.UserHandle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLiveAlertProvider extends ContentProvider {
    public static final b Companion = new b();
    private static final String KEY_RESULT = "resultCode";
    private static final String KEY_SBN = "content";
    private static final String METHOD_CANCEL_LIVE_ALERT = "cancelLiveAlert";
    private static final String METHOD_SEND_LIVE_ALERT = "sendLiveAlert";
    private static final String TAG = "DefaultLiveAlertProvider";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void call$lambda$2$lambda$0(StatusBarNotification sbn) {
        f fVarJ = f.e.j();
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.heytap.log.strategy.f.w().a().post(new c(fVarJ, sbn, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void call$lambda$6$lambda$3(StatusBarNotification sbn) {
        f fVarJ = f.e.j();
        Intrinsics.checkNotNullParameter(sbn, "sbn");
        Object obj = com.oplus.systemui.livealert.classic.common.b.c;
        com.heytap.log.strategy.f.w().a().post(new c(sbn, fVarJ));
    }

    @Override // android.content.ContentProvider
    public Bundle call(String authority, String method, String str, Bundle bundle) {
        StatusBarNotification statusBarNotification;
        Intrinsics.checkNotNullParameter(authority, "authority");
        Intrinsics.checkNotNullParameter(method, "method");
        if (Intrinsics.areEqual(method, METHOD_CANCEL_LIVE_ALERT)) {
            statusBarNotification = bundle != null ? (StatusBarNotification) bundle.getParcelable(KEY_SBN, StatusBarNotification.class) : null;
            o.t("Base", TAG, "default provider remove: " + statusBarNotification);
            if (statusBarNotification != null) {
                n.a(new a(statusBarNotification, 0));
                Bundle bundle2 = new Bundle();
                bundle2.putInt(KEY_RESULT, -1);
                return bundle2;
            }
        } else if (Intrinsics.areEqual(method, METHOD_SEND_LIVE_ALERT)) {
            statusBarNotification = bundle != null ? (StatusBarNotification) bundle.getParcelable(KEY_SBN, StatusBarNotification.class) : null;
            if (statusBarNotification != null) {
                int i = ((i) com.heytap.log.strategy.f.r(i.class)).f;
                o.t("Base", TAG, "default provider currentUserId=" + i + " sbn: " + statusBarNotification);
                if (statusBarNotification.getUserId() == i || statusBarNotification.getUserId() == UserHandle.USER_ALL) {
                    n.a(new a(statusBarNotification, 1));
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(KEY_RESULT, -1);
                    return bundle3;
                }
                o.j("Base", TAG, "Filtered sbn: userId mismatch.", 8);
                Bundle bundle4 = new Bundle();
                bundle4.putInt(KEY_RESULT, 0);
                return bundle4;
            }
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
