package com.coui.appcompat.poplist;

import kotlin.Metadata;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"com/coui/appcompat/poplist/WindowSpacingControlHelper$AnchorViewTypeEnum", "", "Lcom/coui/appcompat/poplist/WindowSpacingControlHelper$AnchorViewTypeEnum;", "NORMAL", "TOOLBAR", "NAVIGATION", "START", "END", "TOP", "BOTTOM", "coui-support-poplist_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WindowSpacingControlHelper$AnchorViewTypeEnum {
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum BOTTOM;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum END;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum NAVIGATION;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum NORMAL;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum START;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum TOOLBAR;
    public static final WindowSpacingControlHelper$AnchorViewTypeEnum TOP;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ WindowSpacingControlHelper$AnchorViewTypeEnum[] f3893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ kotlin.enums.a f3894b;

    static {
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum = new WindowSpacingControlHelper$AnchorViewTypeEnum("NORMAL", 0);
        NORMAL = windowSpacingControlHelper$AnchorViewTypeEnum;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum2 = new WindowSpacingControlHelper$AnchorViewTypeEnum("TOOLBAR", 1);
        TOOLBAR = windowSpacingControlHelper$AnchorViewTypeEnum2;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum3 = new WindowSpacingControlHelper$AnchorViewTypeEnum("NAVIGATION", 2);
        NAVIGATION = windowSpacingControlHelper$AnchorViewTypeEnum3;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum4 = new WindowSpacingControlHelper$AnchorViewTypeEnum("START", 3);
        START = windowSpacingControlHelper$AnchorViewTypeEnum4;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum5 = new WindowSpacingControlHelper$AnchorViewTypeEnum("END", 4);
        END = windowSpacingControlHelper$AnchorViewTypeEnum5;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum6 = new WindowSpacingControlHelper$AnchorViewTypeEnum("TOP", 5);
        TOP = windowSpacingControlHelper$AnchorViewTypeEnum6;
        WindowSpacingControlHelper$AnchorViewTypeEnum windowSpacingControlHelper$AnchorViewTypeEnum7 = new WindowSpacingControlHelper$AnchorViewTypeEnum("BOTTOM", 6);
        BOTTOM = windowSpacingControlHelper$AnchorViewTypeEnum7;
        WindowSpacingControlHelper$AnchorViewTypeEnum[] windowSpacingControlHelper$AnchorViewTypeEnumArr = {windowSpacingControlHelper$AnchorViewTypeEnum, windowSpacingControlHelper$AnchorViewTypeEnum2, windowSpacingControlHelper$AnchorViewTypeEnum3, windowSpacingControlHelper$AnchorViewTypeEnum4, windowSpacingControlHelper$AnchorViewTypeEnum5, windowSpacingControlHelper$AnchorViewTypeEnum6, windowSpacingControlHelper$AnchorViewTypeEnum7};
        f3893a = windowSpacingControlHelper$AnchorViewTypeEnumArr;
        f3894b = kotlin.enums.b.a(windowSpacingControlHelper$AnchorViewTypeEnumArr);
    }

    public static kotlin.enums.a getEntries() {
        return f3894b;
    }

    public static WindowSpacingControlHelper$AnchorViewTypeEnum valueOf(String str) {
        return (WindowSpacingControlHelper$AnchorViewTypeEnum) Enum.valueOf(WindowSpacingControlHelper$AnchorViewTypeEnum.class, str);
    }

    public static WindowSpacingControlHelper$AnchorViewTypeEnum[] values() {
        return (WindowSpacingControlHelper$AnchorViewTypeEnum[]) f3893a.clone();
    }
}
