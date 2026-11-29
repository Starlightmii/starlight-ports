package com.oplus.ota.util.livenotice;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
class GradientRes extends BaseRes implements BgColorType {
    private static final Set<ResType> ALLOWED_TYPES = new HashSet(Arrays.asList(ResType.LINEAR_GRADIENT, ResType.RADIAL_GRADIENT, ResType.SWEEP_GRADIENT));

    public GradientRes(ResType resType, String str) {
        super(resType, str);
        validateType(resType);
    }

    public static GradientRes linearGradient(String str) {
        return new GradientRes(ResType.LINEAR_GRADIENT, str);
    }

    public static GradientRes radialGradient(String str) {
        return new GradientRes(ResType.RADIAL_GRADIENT, str);
    }

    public static GradientRes sweepGradient(String str) {
        return new GradientRes(ResType.SWEEP_GRADIENT, str);
    }

    private static void validateType(ResType resType) {
        Set<ResType> set = ALLOWED_TYPES;
        if (set.contains(resType)) {
            return;
        }
        throw new IllegalArgumentException("GradientRes only supports types: " + set);
    }
}
