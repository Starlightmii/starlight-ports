package com.oplus.systemui.livealert.notification.origin;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* bridge */ /* synthetic */ Notification.ProgressStyle.Point d(Object obj) {
        return (Notification.ProgressStyle.Point) obj;
    }

    public static /* synthetic */ Notification.ProgressStyle.Segment e(int i) {
        return new Notification.ProgressStyle.Segment(i);
    }

    public static /* bridge */ /* synthetic */ Notification.ProgressStyle.Segment g(Object obj) {
        return (Notification.ProgressStyle.Segment) obj;
    }

    public static /* bridge */ /* synthetic */ Notification.ProgressStyle h(Notification.Style style) {
        return (Notification.ProgressStyle) style;
    }

    public static /* bridge */ /* synthetic */ Class k() {
        return Notification.ProgressStyle.class;
    }

    public static /* synthetic */ void n() {
    }

    public static /* bridge */ /* synthetic */ boolean r(Notification.Style style) {
        return style instanceof Notification.ProgressStyle;
    }
}
