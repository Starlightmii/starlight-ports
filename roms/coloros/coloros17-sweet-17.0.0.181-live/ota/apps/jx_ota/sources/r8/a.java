package r8;

import com.oplus.drs.base.concurrent.DeviceTier;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12771a;

    static {
        int[] iArr = new int[DeviceTier.values().length];
        f12771a = iArr;
        try {
            iArr[DeviceTier.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12771a[DeviceTier.HIGH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12771a[DeviceTier.MID.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
