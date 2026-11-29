package com.oplus.systemui.plugins.seedling.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.android.systemui.plugins.custom.CustomRowMenuData;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.common.util.o;
import com.oplus.systemui.plugins.livealert.lib.SourceType;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.seedling.plugin.ContextHandler;
import com.oplus.systemui.plugins.seedling.plugin.process.CallHandler;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class m {
    public final Context a;
    public Context b;
    public final AtomicInteger c;
    public final com.heytap.log.collect.auto.d d;
    public Pair e;

    public m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.c = new AtomicInteger(0);
        this.d = new com.heytap.log.collect.auto.d();
        this.e = new Pair("", Boolean.FALSE);
    }

    public static boolean c(com.oplus.systemui.plugins.seedling.data.interactor.n notifyInfo) {
        Intrinsics.checkNotNullParameter(notifyInfo, "notifyInfo");
        com.oplus.systemui.plugins.livealert.lib.m mVar = notifyInfo.a;
        boolean z = true;
        if (k.a[mVar.getSourceType().ordinal()] == 1) {
            String strQ = mVar.q();
            int i = mVar.t().getInt("supportEntrance", 0);
            boolean z2 = (i & 64) == 64;
            boolean z3 = (i & 256) == 256;
            boolean z4 = (i & 512) == 512;
            if (!z2 && !z3 && !z4) {
                z = false;
            }
            StringBuilder sbL = com.heytap.log.a.l(i, "getKeyguradStatus, serviceId = ", strQ, ", supportEntry = ", ", isSupport= ");
            com.heytap.log.a.A(sbL, z, ", isSupportLockScreen=", z2, ", isSupportSecondaryLockScreen=");
            sbL.append(z3);
            sbL.append(",isSupportSecondaryNotification=");
            sbL.append(z4);
            o.d("Notification", "NofificationInfoConvert", sbL.toString(), null, 8);
        }
        return z;
    }

    public static boolean d(SourceType sourceType, int i, String str, boolean z) {
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        int iOrdinal = sourceType.ordinal();
        if (iOrdinal == 0) {
            return i == 1 || i == 2 || (i == 0 && str != null && str.length() > 0);
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            return z;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static void f(com.oplus.systemui.plugins.livealert.lib.a aVar, boolean z) {
        Context pluginCtx = ContextHandler.Companion.getInstance().getPluginCtx();
        if (pluginCtx != null) {
            String string = z ? pluginCtx.getResources().getString(R.string.lock_capsule_text_color_dark) : pluginCtx.getResources().getString(R.string.lock_capsule_text_color_light);
            Intrinsics.checkNotNull(string);
            o.t("Notification", "NofificationInfoConvert", "lockCapsuleTextColor = " + string);
            aVar.w(string);
            aVar.v(z);
        }
    }

    public final CustomRowMenuData a(int i, int i2, String str, String str2) {
        Icon iconCreateWithBitmap;
        boolean zIsMenuIconWithResourceSupported = CallHandler.Companion.getInstance().isMenuIconWithResourceSupported();
        Context context = this.a;
        if (zIsMenuIconWithResourceSupported) {
            iconCreateWithBitmap = Icon.createWithResource(context, R.drawable.popup_menu_close_once_ic_delete);
        } else {
            Resources resources = context.getResources();
            Drawable drawable = resources != null ? resources.getDrawable(R.drawable.popup_menu_close_once_ic_delete) : null;
            iconCreateWithBitmap = Icon.createWithBitmap(drawable != null ? com.heytap.log.core.bean.b.k(drawable, false) : null);
        }
        Intrinsics.checkNotNull(iconCreateWithBitmap);
        Intent intent = new Intent("oppo.intent.action.NOTIFICATION_CUSTOM_ACTION_CLOCE_ONCE_CLICK");
        intent.putExtra("service_key", str2);
        intent.putExtra("user_id", i);
        intent.putExtra("entrance_type", i2);
        PendingIntent broadcast = PendingIntent.getBroadcast(this.b, this.c.getAndIncrement(), intent, 201326592);
        String string = context.getResources().getString(R.string.ubiquitous_dialog_close_once);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Intrinsics.checkNotNull(broadcast);
        return new CustomRowMenuData(str, iconCreateWithBitmap, string, broadcast);
    }

    public final CustomRowMenuData b(String str, PendingIntent pendingIntent) {
        Icon iconCreateWithBitmap;
        Context context = this.a;
        String string = context.getResources().getString(R.string.oplus_os_notification_info_more_settings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (CallHandler.Companion.getInstance().isMenuIconWithResourceSupported()) {
            iconCreateWithBitmap = Icon.createWithResource(context, R.drawable.popup_menu_setting_icon);
        } else {
            Resources resources = context.getResources();
            Drawable drawable = resources != null ? resources.getDrawable(R.drawable.popup_menu_setting_icon) : null;
            iconCreateWithBitmap = Icon.createWithBitmap(drawable != null ? com.heytap.log.core.bean.b.k(drawable, false) : null);
        }
        Intrinsics.checkNotNull(iconCreateWithBitmap);
        return new CustomRowMenuData(str, iconCreateWithBitmap, string, pendingIntent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean e(com.oplus.systemui.plugins.seedling.data.interactor.n nVar, ArrayList arrayList) {
        boolean zX = nVar.x();
        boolean z = nVar.l;
        StringBuilder sbN = AbstractC0517rj.n("setImmersiveEnable, enable=", zX, ", serviceEnable=", z, ", wrapperList=");
        sbN.append(arrayList);
        o.t("Notification", "NofificationInfoConvert", sbN.toString());
        int i = 0;
        if (zX && z) {
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                com.oplus.systemui.plugins.livealert.lib.a aVar = (com.oplus.systemui.plugins.livealert.lib.a) obj;
                aVar.G(true);
                Intrinsics.checkNotNull(aVar, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewWrapper");
                ((com.oplus.systemui.plugins.livealert.lib.h) aVar).g(new com.heytap.log.appender.a(c.g.w(this.a), nVar, this, 7));
            }
            return true;
        }
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            com.oplus.systemui.plugins.livealert.lib.a aVar2 = (com.oplus.systemui.plugins.livealert.lib.a) obj2;
            aVar2.G(false);
            Intrinsics.checkNotNull(aVar2, "null cannot be cast to non-null type com.oplus.systemui.plugins.livealert.lib.ILiveAlertViewWrapper");
            ((com.oplus.systemui.plugins.livealert.lib.h) aVar2).g(null);
        }
        return false;
    }
}
