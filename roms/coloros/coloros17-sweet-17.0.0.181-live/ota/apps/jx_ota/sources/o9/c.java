package o9;

import com.oplus.drs.base.concurrent.DeviceTier;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12023a;

    static {
        int[] iArr = new int[DeviceTier.values().length];
        f12023a = iArr;
        try {
            iArr[DeviceTier.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12023a[DeviceTier.HIGH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12023a[DeviceTier.MID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
