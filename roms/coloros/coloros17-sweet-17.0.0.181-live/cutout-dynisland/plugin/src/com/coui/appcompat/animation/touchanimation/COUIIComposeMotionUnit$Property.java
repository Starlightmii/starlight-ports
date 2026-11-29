package com.coui.appcompat.animation.touchanimation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUIIComposeMotionUnit$Property {
    public static final COUIIComposeMotionUnit$Property b;
    public static final COUIIComposeMotionUnit$Property c;
    public static final COUIIComposeMotionUnit$Property d;
    public static final COUIIComposeMotionUnit$Property e;
    public static final /* synthetic */ COUIIComposeMotionUnit$Property[] f;

    static {
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property = new COUIIComposeMotionUnit$Property("TRANSLATE_X", 0);
        b = cOUIIComposeMotionUnit$Property;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property2 = new COUIIComposeMotionUnit$Property("TRANSLATE_Y", 1);
        c = cOUIIComposeMotionUnit$Property2;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property3 = new COUIIComposeMotionUnit$Property("TRANSLATE_Z", 2);
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property4 = new COUIIComposeMotionUnit$Property("SCALE_X", 3);
        d = cOUIIComposeMotionUnit$Property4;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property5 = new COUIIComposeMotionUnit$Property("SCALE_Y", 4);
        e = cOUIIComposeMotionUnit$Property5;
        f = new COUIIComposeMotionUnit$Property[]{cOUIIComposeMotionUnit$Property, cOUIIComposeMotionUnit$Property2, cOUIIComposeMotionUnit$Property3, cOUIIComposeMotionUnit$Property4, cOUIIComposeMotionUnit$Property5, new COUIIComposeMotionUnit$Property("ALPHA", 5), new COUIIComposeMotionUnit$Property("ROTATION_Z", 6)};
    }

    public static COUIIComposeMotionUnit$Property valueOf(String str) {
        return (COUIIComposeMotionUnit$Property) Enum.valueOf(COUIIComposeMotionUnit$Property.class, str);
    }

    public static COUIIComposeMotionUnit$Property[] values() {
        return (COUIIComposeMotionUnit$Property[]) f.clone();
    }
}
