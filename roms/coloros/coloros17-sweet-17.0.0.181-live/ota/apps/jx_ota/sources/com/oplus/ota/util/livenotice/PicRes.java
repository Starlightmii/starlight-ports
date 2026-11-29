package com.oplus.ota.util.livenotice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class PicRes extends BaseRes implements BgColorType {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.DRAWABLE, ResType.ICON));

    public PicRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static PicRes drawable(String str) {
        return new PicRes(ResType.DRAWABLE, str);
    }

    public static PicRes icon(String str) {
        return new PicRes(ResType.ICON, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("PicRes only supports types: " + set);
    }

    public boolean isDrawable() {
        return getType() == ResType.DRAWABLE;
    }

    public boolean isIcon() {
        return getType() == ResType.ICON;
    }
}
