package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LACapsuleSectionStyle {
    public static final LACapsuleSectionStyle b;
    public static final LACapsuleSectionStyle c;
    public static final LACapsuleSectionStyle d;
    public static final LACapsuleSectionStyle e;
    public static final /* synthetic */ LACapsuleSectionStyle[] f;

    static {
        LACapsuleSectionStyle lACapsuleSectionStyle = new LACapsuleSectionStyle("NONE", 0);
        b = lACapsuleSectionStyle;
        LACapsuleSectionStyle lACapsuleSectionStyle2 = new LACapsuleSectionStyle("IMAGE_TEXT_STYLE", 1);
        c = lACapsuleSectionStyle2;
        LACapsuleSectionStyle lACapsuleSectionStyle3 = new LACapsuleSectionStyle("TEXT_IMAGE_STYLE", 2);
        d = lACapsuleSectionStyle3;
        LACapsuleSectionStyle lACapsuleSectionStyle4 = new LACapsuleSectionStyle("ICONS_STYLE", 3);
        e = lACapsuleSectionStyle4;
        LACapsuleSectionStyle[] lACapsuleSectionStyleArr = {lACapsuleSectionStyle, lACapsuleSectionStyle2, lACapsuleSectionStyle3, lACapsuleSectionStyle4};
        f = lACapsuleSectionStyleArr;
        kotlin.enums.a.a(lACapsuleSectionStyleArr);
    }

    public static LACapsuleSectionStyle valueOf(String str) {
        return (LACapsuleSectionStyle) Enum.valueOf(LACapsuleSectionStyle.class, str);
    }

    public static LACapsuleSectionStyle[] values() {
        return (LACapsuleSectionStyle[]) f.clone();
    }
}
