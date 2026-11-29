package com.coui.appcompat.animation.touchanimation;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class COUIIComposeMotionUnit$Property {
    public static final COUIIComposeMotionUnit$Property ALPHA;
    public static final COUIIComposeMotionUnit$Property ROTATION_Z;
    public static final COUIIComposeMotionUnit$Property SCALE_X;
    public static final COUIIComposeMotionUnit$Property SCALE_Y;
    public static final COUIIComposeMotionUnit$Property TRANSLATE_X;
    public static final COUIIComposeMotionUnit$Property TRANSLATE_Y;
    public static final COUIIComposeMotionUnit$Property TRANSLATE_Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ COUIIComposeMotionUnit$Property[] f3299a;

    static {
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property = new COUIIComposeMotionUnit$Property("TRANSLATE_X", 0);
        TRANSLATE_X = cOUIIComposeMotionUnit$Property;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property2 = new COUIIComposeMotionUnit$Property("TRANSLATE_Y", 1);
        TRANSLATE_Y = cOUIIComposeMotionUnit$Property2;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property3 = new COUIIComposeMotionUnit$Property("TRANSLATE_Z", 2);
        TRANSLATE_Z = cOUIIComposeMotionUnit$Property3;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property4 = new COUIIComposeMotionUnit$Property("SCALE_X", 3);
        SCALE_X = cOUIIComposeMotionUnit$Property4;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property5 = new COUIIComposeMotionUnit$Property("SCALE_Y", 4);
        SCALE_Y = cOUIIComposeMotionUnit$Property5;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property6 = new COUIIComposeMotionUnit$Property("ALPHA", 5);
        ALPHA = cOUIIComposeMotionUnit$Property6;
        COUIIComposeMotionUnit$Property cOUIIComposeMotionUnit$Property7 = new COUIIComposeMotionUnit$Property("ROTATION_Z", 6);
        ROTATION_Z = cOUIIComposeMotionUnit$Property7;
        f3299a = new COUIIComposeMotionUnit$Property[]{cOUIIComposeMotionUnit$Property, cOUIIComposeMotionUnit$Property2, cOUIIComposeMotionUnit$Property3, cOUIIComposeMotionUnit$Property4, cOUIIComposeMotionUnit$Property5, cOUIIComposeMotionUnit$Property6, cOUIIComposeMotionUnit$Property7};
    }

    public static COUIIComposeMotionUnit$Property valueOf(String str) {
        return (COUIIComposeMotionUnit$Property) Enum.valueOf(COUIIComposeMotionUnit$Property.class, str);
    }

    public static COUIIComposeMotionUnit$Property[] values() {
        return (COUIIComposeMotionUnit$Property[]) f3299a.clone();
    }
}
