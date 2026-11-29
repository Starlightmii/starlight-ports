package com.oplus.anim.model.content;

import androidx.view.e;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class ShapeTrimPath$Type {
    public static final ShapeTrimPath$Type INDIVIDUALLY;
    public static final ShapeTrimPath$Type SIMULTANEOUSLY;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ ShapeTrimPath$Type[] f7315a;

    static {
        ShapeTrimPath$Type shapeTrimPath$Type = new ShapeTrimPath$Type("SIMULTANEOUSLY", 0);
        SIMULTANEOUSLY = shapeTrimPath$Type;
        ShapeTrimPath$Type shapeTrimPath$Type2 = new ShapeTrimPath$Type("INDIVIDUALLY", 1);
        INDIVIDUALLY = shapeTrimPath$Type2;
        f7315a = new ShapeTrimPath$Type[]{shapeTrimPath$Type, shapeTrimPath$Type2};
    }

    public static ShapeTrimPath$Type forId(int i9) {
        if (i9 == 1) {
            return SIMULTANEOUSLY;
        }
        if (i9 == 2) {
            return INDIVIDUALLY;
        }
        throw new IllegalArgumentException(e.f(i9, "Unknown trim path type "));
    }

    public static ShapeTrimPath$Type valueOf(String str) {
        return (ShapeTrimPath$Type) Enum.valueOf(ShapeTrimPath$Type.class, str);
    }

    public static ShapeTrimPath$Type[] values() {
        return (ShapeTrimPath$Type[]) f7315a.clone();
    }
}
