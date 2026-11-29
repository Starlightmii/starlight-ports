package com.oplus.ota.util.livenotice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class LayoutRes extends BaseRes {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.RAW, ResType.ANIM_DRAWABLE, ResType.ANIM, ResType.JSON));

    public LayoutRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static LayoutRes anim(String str) {
        return new LayoutRes(ResType.ANIM, str);
    }

    public static LayoutRes animDrawable(String str) {
        return new LayoutRes(ResType.ANIM_DRAWABLE, str);
    }

    public static LayoutRes json(String str) {
        return new LayoutRes(ResType.JSON, str);
    }

    public static LayoutRes raw(String str) {
        return new LayoutRes(ResType.RAW, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("LayoutRes only supports types: " + set);
    }

    public boolean isAnim() {
        return getType() == ResType.ANIM;
    }

    public boolean isAnimDrawable() {
        return getType() == ResType.ANIM_DRAWABLE;
    }

    public boolean isJson() {
        return getType() == ResType.JSON;
    }

    public boolean isRaw() {
        return getType() == ResType.RAW;
    }
}
