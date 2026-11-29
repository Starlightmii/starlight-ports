package com.oplus.systemui.plugins.shared.template.component.module;

import android.app.Notification;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v implements Function1 {
    public final /* synthetic */ int b;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Notification.ProgressStyle.Point point = (Notification.ProgressStyle.Point) obj;
        Intrinsics.checkNotNullParameter(point, "point");
        int position = point.getPosition();
        return Boolean.valueOf(position == 0 || position == this.b);
    }
}
