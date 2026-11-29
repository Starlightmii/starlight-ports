package j1;

import com.coui.appcompat.animation.touchanimation.COUIIComposeMotionUnit$Property;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f10312a;

    static {
        int[] iArr = new int[COUIIComposeMotionUnit$Property.values().length];
        f10312a = iArr;
        try {
            iArr[COUIIComposeMotionUnit$Property.TRANSLATE_X.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f10312a[COUIIComposeMotionUnit$Property.TRANSLATE_Y.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f10312a[COUIIComposeMotionUnit$Property.SCALE_X.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f10312a[COUIIComposeMotionUnit$Property.SCALE_Y.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f10312a[COUIIComposeMotionUnit$Property.ALPHA.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
