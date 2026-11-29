package com.oplus.systemui.plugins.seedling.notification.rule;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NotificationLAStyle {
    public static final NotificationLAStyle b;
    public static final NotificationLAStyle c;
    public static final NotificationLAStyle d;
    public static final NotificationLAStyle e;
    public static final NotificationLAStyle f;
    public static final NotificationLAStyle g;
    public static final NotificationLAStyle h;
    public static final /* synthetic */ NotificationLAStyle[] i;

    static {
        NotificationLAStyle notificationLAStyle = new NotificationLAStyle("None", 0);
        b = notificationLAStyle;
        NotificationLAStyle notificationLAStyle2 = new NotificationLAStyle("StandardStyle", 1);
        c = notificationLAStyle2;
        NotificationLAStyle notificationLAStyle3 = new NotificationLAStyle("BigTextStyle", 2);
        d = notificationLAStyle3;
        NotificationLAStyle notificationLAStyle4 = new NotificationLAStyle("CustomStyle", 3);
        e = notificationLAStyle4;
        NotificationLAStyle notificationLAStyle5 = new NotificationLAStyle("ProgressStyle", 4);
        f = notificationLAStyle5;
        NotificationLAStyle notificationLAStyle6 = new NotificationLAStyle("CallStyle", 5);
        g = notificationLAStyle6;
        NotificationLAStyle notificationLAStyle7 = new NotificationLAStyle("MetricStyle", 6);
        h = notificationLAStyle7;
        NotificationLAStyle[] notificationLAStyleArr = {notificationLAStyle, notificationLAStyle2, notificationLAStyle3, notificationLAStyle4, notificationLAStyle5, notificationLAStyle6, notificationLAStyle7};
        i = notificationLAStyleArr;
        kotlin.enums.a.a(notificationLAStyleArr);
    }

    public static NotificationLAStyle valueOf(String str) {
        return (NotificationLAStyle) Enum.valueOf(NotificationLAStyle.class, str);
    }

    public static NotificationLAStyle[] values() {
        return (NotificationLAStyle[]) i.clone();
    }
}
