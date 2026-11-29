package com.coui.appcompat.spotlight;

import kotlin.enums.a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUISpotLightEffect$SpotLightType {
    public static final COUISpotLightEffect$SpotLightType b;
    public static final /* synthetic */ COUISpotLightEffect$SpotLightType[] c;

    /* JADX INFO: Fake field, exist only in values array */
    COUISpotLightEffect$SpotLightType EF1;

    static {
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_SMALL_1", 0);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType2 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_SMALL_2", 1);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType3 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_MEDIUM_1", 2);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType4 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_MEDIUM_2", 3);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType5 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_LARGE_1", 4);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType6 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_WINDOW_SMALL_1", 5);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType7 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSPARENT_WINDOW_MEDIUM_1", 6);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType8 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSLUCENT_SMALL_1", 7);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType9 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSLUCENT_SMALL_2", 8);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType10 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSLUCENT_MEDIUM_2", 9);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType11 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSLUCENT_LARGE_1", 10);
        COUISpotLightEffect$SpotLightType cOUISpotLightEffect$SpotLightType12 = new COUISpotLightEffect$SpotLightType("TYPE_TRANSLUCENT_LARGE_2", 11);
        b = cOUISpotLightEffect$SpotLightType12;
        COUISpotLightEffect$SpotLightType[] cOUISpotLightEffect$SpotLightTypeArr = {cOUISpotLightEffect$SpotLightType, cOUISpotLightEffect$SpotLightType2, cOUISpotLightEffect$SpotLightType3, cOUISpotLightEffect$SpotLightType4, cOUISpotLightEffect$SpotLightType5, cOUISpotLightEffect$SpotLightType6, cOUISpotLightEffect$SpotLightType7, cOUISpotLightEffect$SpotLightType8, cOUISpotLightEffect$SpotLightType9, cOUISpotLightEffect$SpotLightType10, cOUISpotLightEffect$SpotLightType11, cOUISpotLightEffect$SpotLightType12, new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_SMALL_1", 12), new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_SMALL_2", 13), new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_MEDIUM_1", 14), new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_MEDIUM_2", 15), new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_LARGE_1", 16), new COUISpotLightEffect$SpotLightType("TYPE_OPAQUE_LARGE_2", 17), new COUISpotLightEffect$SpotLightType("TYPE_SEGMENT_BUTTON", 18), new COUISpotLightEffect$SpotLightType("TYPE_SWITCH", 19), new COUISpotLightEffect$SpotLightType("TYPE_CHIP_TAB", 20), new COUISpotLightEffect$SpotLightType("TYPE_CAPSULE_1", 21), new COUISpotLightEffect$SpotLightType("TYPE_CAPSULE_2", 22), new COUISpotLightEffect$SpotLightType("TYPE_CIRCLE_1", 23), new COUISpotLightEffect$SpotLightType("TYPE_ROUNDRECT_1", 24), new COUISpotLightEffect$SpotLightType("TYPE_SEEKBAR", 25), new COUISpotLightEffect$SpotLightType("TYPE_BOTTOM_NAVIGATION", 26), new COUISpotLightEffect$SpotLightType("TYPE_FAB", 27)};
        c = cOUISpotLightEffect$SpotLightTypeArr;
        a.a(cOUISpotLightEffect$SpotLightTypeArr);
    }

    public static COUISpotLightEffect$SpotLightType valueOf(String str) {
        return (COUISpotLightEffect$SpotLightType) Enum.valueOf(COUISpotLightEffect$SpotLightType.class, str);
    }

    public static COUISpotLightEffect$SpotLightType[] values() {
        return (COUISpotLightEffect$SpotLightType[]) c.clone();
    }
}
