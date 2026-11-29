package com.oplus.systemui.plugins.shared.data.media.model;

import android.app.Notification;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import com.oplus.systemui.plugins.seedling.animatorscenes.C0753c;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n {
    public static o a(Context hostContext, String serviceKey, Notification.Action action) {
        Bundle extras;
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        if (action == null || (extras = action.getExtras()) == null) {
            return null;
        }
        Icon icon = action.getIcon();
        A a = icon != null ? (A) com.oplus.systemui.plugins.shared.utils.f.a(serviceKey, icon, new LiveAlertAction$Companion$from$1$staticIcon$1$1(2, com.oplus.systemui.plugins.shared.utils.b.a, com.oplus.systemui.plugins.shared.utils.b.class, "isSameIcon", "isSameIcon(Landroid/graphics/drawable/Icon;Landroid/graphics/drawable/Icon;)Z", 0), new C0753c(17, icon, hostContext)) : null;
        String strR = com.oplus.systemui.plugins.common.util.o.r(extras, "anim", null);
        q qVar = (strR == null || strR.length() == 0) ? null : new q(strR, null, com.oplus.systemui.plugins.common.util.o.l(extras, "autoPlay", false), com.oplus.systemui.plugins.common.util.o.n(0, extras, "repeatCount"));
        String strR2 = com.oplus.systemui.plugins.common.util.o.r(extras, "action_name", null);
        y yVar = new y(a, qVar);
        String strR3 = com.oplus.systemui.plugins.common.util.o.r(extras, "actionUri", null);
        Bundle bundleM = com.oplus.systemui.plugins.common.util.o.m(extras, "actionExtra");
        int iN = com.oplus.systemui.plugins.common.util.o.n(-1, extras, "oplus_key_action_type");
        String strR4 = com.oplus.systemui.plugins.common.util.o.r(extras, "oplus_key_action_config", null);
        CharSequence charSequence = action.title;
        return new o(strR2, yVar, strR3, bundleM, iN, strR4, charSequence != null ? charSequence.toString() : null, com.oplus.systemui.plugins.common.util.o.l(extras, "showTitle", false), a(hostContext, serviceKey, (Notification.Action) com.oplus.systemui.plugins.common.util.o.q(extras, "nextAction", Notification.Action.class)));
    }
}
