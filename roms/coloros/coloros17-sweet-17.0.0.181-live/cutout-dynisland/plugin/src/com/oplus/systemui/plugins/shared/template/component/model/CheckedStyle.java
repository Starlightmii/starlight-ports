package com.oplus.systemui.plugins.shared.template.component.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class CheckedStyle {
    public static final CheckedStyle b;
    public static final CheckedStyle c;
    public static final /* synthetic */ CheckedStyle[] d;

    static {
        CheckedStyle checkedStyle = new CheckedStyle("DEFAULT", 0);
        b = checkedStyle;
        CheckedStyle checkedStyle2 = new CheckedStyle("SWITCH", 1);
        c = checkedStyle2;
        CheckedStyle[] checkedStyleArr = {checkedStyle, checkedStyle2};
        d = checkedStyleArr;
        kotlin.enums.a.a(checkedStyleArr);
    }

    public static CheckedStyle valueOf(String str) {
        return (CheckedStyle) Enum.valueOf(CheckedStyle.class, str);
    }

    public static CheckedStyle[] values() {
        return (CheckedStyle[]) d.clone();
    }
}
