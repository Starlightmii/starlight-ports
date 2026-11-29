package com.oplus.systemui.livealert.template.factory;

import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import com.android.systemui.plugins.template.TemplateProxy;
import com.oplus.systemui.plugins.common.util.n;
import com.oplus.systemui.plugins.common.util.o;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements TemplateProxy {
    public static final a a = new a();
    public static volatile b b;

    public final void createTemplate(String str, Bundle bundle, TemplateProxy.Listener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        StatusBarNotification statusBarNotification = bundle != null ? (StatusBarNotification) bundle.getParcelable("data", StatusBarNotification.class) : null;
        o.t("Base", "TemplateFactory", "createTemplate add: " + statusBarNotification);
        if (statusBarNotification != null) {
            n.a(new com.oplus.systemui.livealert.classic.source.a(statusBarNotification, bundle, listener));
        }
    }
}
