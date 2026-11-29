package org.apache.commons.lang3.time;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class DateUtils$ModifyType {
    public static final DateUtils$ModifyType CEILING;
    public static final DateUtils$ModifyType ROUND;
    public static final DateUtils$ModifyType TRUNCATE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ DateUtils$ModifyType[] f12397a;

    static {
        DateUtils$ModifyType dateUtils$ModifyType = new DateUtils$ModifyType("TRUNCATE", 0);
        TRUNCATE = dateUtils$ModifyType;
        DateUtils$ModifyType dateUtils$ModifyType2 = new DateUtils$ModifyType("ROUND", 1);
        ROUND = dateUtils$ModifyType2;
        DateUtils$ModifyType dateUtils$ModifyType3 = new DateUtils$ModifyType("CEILING", 2);
        CEILING = dateUtils$ModifyType3;
        f12397a = new DateUtils$ModifyType[]{dateUtils$ModifyType, dateUtils$ModifyType2, dateUtils$ModifyType3};
    }

    public static DateUtils$ModifyType valueOf(String str) {
        return (DateUtils$ModifyType) Enum.valueOf(DateUtils$ModifyType.class, str);
    }

    public static DateUtils$ModifyType[] values() {
        return (DateUtils$ModifyType[]) f12397a.clone();
    }
}
