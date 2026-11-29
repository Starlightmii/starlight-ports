package f9;

import com.oplus.drs.base.concurrent.DeviceTier;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f8888a;

    static {
        int[] iArr = new int[DeviceTier.values().length];
        f8888a = iArr;
        try {
            iArr[DeviceTier.LOW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f8888a[DeviceTier.HIGH.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
