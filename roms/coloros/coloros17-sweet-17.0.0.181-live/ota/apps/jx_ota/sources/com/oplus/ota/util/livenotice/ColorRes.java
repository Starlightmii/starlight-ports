package com.oplus.ota.util.livenotice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class ColorRes extends BaseRes implements BgColorType {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.COLOR_INT, ResType.COLOR));

    public ColorRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static ColorRes color(String str) {
        return new ColorRes(ResType.COLOR, str);
    }

    public static ColorRes colorInt(String str) {
        return new ColorRes(ResType.COLOR_INT, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("ColorRes only supports types: " + set);
    }

    public boolean isColor() {
        return getType() == ResType.COLOR;
    }
}
