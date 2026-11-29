package com.oplus.systemui.plugins.shared.data.parse;

import android.app.Notification;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.util.LruCache;
import com.oplus.systemui.plugins.r8.C0374mf;
import com.oplus.systemui.plugins.shared.data.model.LiveAlertCardStyle;
import com.oplus.wrapper.os.SystemProperties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public final class r implements com.oplus.systemui.plugins.shared.api.a {
    public static final boolean e = SystemProperties.getBoolean("persist.debug.parse.dump_extra", false);
    public final u a;
    public final com.oplus.systemui.plugins.shared.data.media.parse.f b;
    public final Object c;
    public final n d;

    public r(Context context, Context hostContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.a = new u(context, hostContext);
        com.oplus.systemui.plugins.shared.data.media.parse.f fVar = new com.oplus.systemui.plugins.shared.data.media.parse.f(context, hostContext);
        this.b = fVar;
        Pair pair = new Pair(LiveAlertCardStyle.c, new c(context, hostContext));
        Pair pair2 = new Pair(LiveAlertCardStyle.g, new t(context, hostContext));
        Pair pair3 = new Pair(LiveAlertCardStyle.d, new u(context, hostContext));
        Pair pair4 = new Pair(LiveAlertCardStyle.e, new a(context, hostContext));
        LiveAlertCardStyle liveAlertCardStyle = LiveAlertCardStyle.f;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.c = kotlin.collections.a.J(pair, pair2, pair3, pair4, new Pair(liveAlertCardStyle, new g(context, hostContext)), new Pair(LiveAlertCardStyle.i, fVar), new Pair(LiveAlertCardStyle.j, new q(context, hostContext)));
        this.d = new n(context, hostContext);
    }

    public final void a(Object obj) {
        StatusBarNotification data = (StatusBarNotification) obj;
        Intrinsics.checkNotNullParameter(data, "data");
        n nVar = this.d;
        nVar.getClass();
        Intrinsics.checkNotNullParameter(data, "sbn");
        com.oplus.systemui.plugins.shared.data.protocol.a aVarG = nVar.g();
        aVarG.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        String strF = com.heytap.log.a.f(data.getPackageName(), "/");
        LruCache lruCache = aVarG.b;
        for (String str : lruCache.snapshot().keySet()) {
            Intrinsics.checkNotNull(str);
            if (StringsKt__StringsJVMKt.startsWith$default(str, strF, false, 2, null)) {
                lruCache.remove(str);
            }
        }
        String notifKey = data.getKey();
        Intrinsics.checkNotNullExpressionValue(notifKey, "getKey(...)");
        com.oplus.systemui.plugins.shared.data.media.parse.f fVar = this.b;
        fVar.getClass();
        Intrinsics.checkNotNullParameter(notifKey, "notifKey");
        if (Intrinsics.areEqual(fVar.g, notifKey)) {
            fVar.f = EmptySet.b;
            fVar.g = null;
            C0374mf.b.a.c(-1);
        }
        String key = data.getKey();
        Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
        com.oplus.systemui.plugins.shared.utils.f.d(key);
        String key2 = data.getKey();
        Intrinsics.checkNotNullExpressionValue(key2, "getKey(...)");
        ConcurrentHashMap concurrentHashMap = com.oplus.systemui.plugins.shared.utils.c.a;
        Intrinsics.checkNotNullParameter(key2, "key");
        com.oplus.systemui.plugins.shared.utils.c.a.remove(key2);
        com.oplus.systemui.plugins.shared.utils.e.b.c(-1);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.Map] */
    public final com.oplus.systemui.plugins.shared.api.d b(StatusBarNotification data) {
        Object objA;
        Bundle bundle;
        Bundle bundle2;
        Intrinsics.checkNotNullParameter(data, "data");
        com.oplus.systemui.plugins.common.util.o.d("Template", "NotificationDataParser", "parse notification: " + data + " " + data.getPostTime(), null, 8);
        if (e && (bundle2 = data.getNotification().extras) != null) {
            Set<String> setKeySet = bundle2.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
            for (String str : setKeySet) {
                com.oplus.systemui.plugins.common.util.o.d("Template", "NotificationDataParser", "\textra[" + str + "]: " + bundle2.get(str), null, 8);
            }
        }
        Notification notification = data.getNotification();
        String string = (notification == null || (bundle = notification.extras) == null) ? null : bundle.getString("oplus.livealert.card");
        if (string != null && string.length() > 0) {
            try {
                objA = this.d.a(data);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                com.oplus.systemui.plugins.common.util.o.h("Template", "NotificationDataParser", "CustomUI parse error: " + thA.getMessage(), thA);
            }
            if (!(objA instanceof Result.Failure)) {
                return (com.oplus.systemui.plugins.shared.api.d) objA;
            }
        }
        Notification notification2 = data.getNotification();
        Intrinsics.checkNotNullExpressionValue(notification2, "getNotification(...)");
        LiveAlertCardStyle liveAlertCardStyleA = d.a(notification2);
        com.oplus.systemui.plugins.common.util.o.d("Base", "NotificationDataParser", "parse notification style: " + liveAlertCardStyleA, null, 8);
        p pVar = (p) this.c.get(liveAlertCardStyleA);
        return pVar != null ? (com.oplus.systemui.plugins.shared.api.d) pVar.a(data) : this.a.a(data);
    }
}
