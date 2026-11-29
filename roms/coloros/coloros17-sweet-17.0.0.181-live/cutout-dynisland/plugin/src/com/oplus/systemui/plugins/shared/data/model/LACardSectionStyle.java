package com.oplus.systemui.plugins.shared.data.model;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class LACardSectionStyle {
    public static final LACardSectionStyle b;
    public static final LACardSectionStyle c;
    public static final LACardSectionStyle d;
    public static final LACardSectionStyle e;
    public static final LACardSectionStyle f;
    public static final LACardSectionStyle g;
    public static final LACardSectionStyle h;
    public static final LACardSectionStyle i;
    public static final LACardSectionStyle j;
    public static final LACardSectionStyle k;
    public static final LACardSectionStyle l;
    public static final LACardSectionStyle m;
    public static final LACardSectionStyle n;
    public static final LACardSectionStyle o;
    public static final LACardSectionStyle p;
    public static final /* synthetic */ LACardSectionStyle[] q;

    static {
        LACardSectionStyle lACardSectionStyle = new LACardSectionStyle("NONE", 0);
        b = lACardSectionStyle;
        LACardSectionStyle lACardSectionStyle2 = new LACardSectionStyle("NORMAL_STYLE", 1);
        c = lACardSectionStyle2;
        LACardSectionStyle lACardSectionStyle3 = new LACardSectionStyle("SINGLE_MODULE_STYLE", 2);
        d = lACardSectionStyle3;
        LACardSectionStyle lACardSectionStyle4 = new LACardSectionStyle("CUSTOM_STYLE", 3);
        e = lACardSectionStyle4;
        LACardSectionStyle lACardSectionStyle5 = new LACardSectionStyle("BUTTON_LIST_STYLE", 4);
        f = lACardSectionStyle5;
        LACardSectionStyle lACardSectionStyle6 = new LACardSectionStyle("SYMMETRY_STYLE", 5);
        g = lACardSectionStyle6;
        LACardSectionStyle lACardSectionStyle7 = new LACardSectionStyle("INFOS_STYLE", 6);
        h = lACardSectionStyle7;
        LACardSectionStyle lACardSectionStyle8 = new LACardSectionStyle("IMAGE_TEXT_STYLE", 7);
        i = lACardSectionStyle8;
        LACardSectionStyle lACardSectionStyle9 = new LACardSectionStyle("DIVIDER_STYLE", 8);
        j = lACardSectionStyle9;
        LACardSectionStyle lACardSectionStyle10 = new LACardSectionStyle("PROGRESS_BUTTON_STYLE", 9);
        k = lACardSectionStyle10;
        LACardSectionStyle lACardSectionStyle11 = new LACardSectionStyle("PROGRESS_STYLE", 10);
        l = lACardSectionStyle11;
        LACardSectionStyle lACardSectionStyle12 = new LACardSectionStyle("MEDIA_PLAYER_STYLE", 11);
        m = lACardSectionStyle12;
        LACardSectionStyle lACardSectionStyle13 = new LACardSectionStyle("MEDIA_PLAYER_MULTI_STYLE", 12);
        n = lACardSectionStyle13;
        LACardSectionStyle lACardSectionStyle14 = new LACardSectionStyle("MEDIA_MINI_PLAYER_STYLE", 13);
        o = lACardSectionStyle14;
        LACardSectionStyle lACardSectionStyle15 = new LACardSectionStyle("MEDIA_IMMERSIVE_PLAYER_STYLE", 14);
        p = lACardSectionStyle15;
        LACardSectionStyle[] lACardSectionStyleArr = {lACardSectionStyle, lACardSectionStyle2, lACardSectionStyle3, lACardSectionStyle4, lACardSectionStyle5, lACardSectionStyle6, lACardSectionStyle7, lACardSectionStyle8, lACardSectionStyle9, lACardSectionStyle10, lACardSectionStyle11, lACardSectionStyle12, lACardSectionStyle13, lACardSectionStyle14, lACardSectionStyle15};
        q = lACardSectionStyleArr;
        kotlin.enums.a.a(lACardSectionStyleArr);
    }

    public static LACardSectionStyle valueOf(String str) {
        return (LACardSectionStyle) Enum.valueOf(LACardSectionStyle.class, str);
    }

    public static LACardSectionStyle[] values() {
        return (LACardSectionStyle[]) q.clone();
    }
}
