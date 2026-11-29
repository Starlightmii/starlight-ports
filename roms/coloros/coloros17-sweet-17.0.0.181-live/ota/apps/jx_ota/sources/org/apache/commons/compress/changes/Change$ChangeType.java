package org.apache.commons.compress.changes;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
final class Change$ChangeType {
    public static final Change$ChangeType ADD;
    public static final Change$ChangeType DELETE;
    public static final Change$ChangeType DELETE_DIR;
    public static final Change$ChangeType MOVE;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ Change$ChangeType[] f12306a;

    static {
        Change$ChangeType change$ChangeType = new Change$ChangeType("DELETE", 0);
        DELETE = change$ChangeType;
        Change$ChangeType change$ChangeType2 = new Change$ChangeType("ADD", 1);
        ADD = change$ChangeType2;
        Change$ChangeType change$ChangeType3 = new Change$ChangeType("MOVE", 2);
        MOVE = change$ChangeType3;
        Change$ChangeType change$ChangeType4 = new Change$ChangeType("DELETE_DIR", 3);
        DELETE_DIR = change$ChangeType4;
        f12306a = new Change$ChangeType[]{change$ChangeType, change$ChangeType2, change$ChangeType3, change$ChangeType4};
    }

    public static Change$ChangeType valueOf(String str) {
        return (Change$ChangeType) Enum.valueOf(Change$ChangeType.class, str);
    }

    public static Change$ChangeType[] values() {
        return (Change$ChangeType[]) f12306a.clone();
    }
}
