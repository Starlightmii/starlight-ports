package com.oplus.ota.util.livenotice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class AnimRes extends BaseRes {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.RAW, ResType.ANIM_DRAWABLE, ResType.ANIM, ResType.JSON));

    public AnimRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static AnimRes anim(String str) {
        return new AnimRes(ResType.ANIM, str);
    }

    public static AnimRes animDrawable(String str) {
        return new AnimRes(ResType.ANIM_DRAWABLE, str);
    }

    public static AnimRes json(String str) {
        return new AnimRes(ResType.JSON, str);
    }

    public static AnimRes raw(String str) {
        return new AnimRes(ResType.RAW, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("AnimRes only supports types: " + set);
    }

    public boolean isAnim() {
        return getType() == ResType.ANIM;
    }

    public boolean isJson() {
        return getType() == ResType.JSON;
    }

    public boolean isRaw() {
        return getType() == ResType.RAW;
    }
}
