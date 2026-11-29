package n8;

import com.oplus.common.ScreenUtil$ScreenType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f11862a;

    static {
        int[] iArr = new int[ScreenUtil$ScreenType.values().length];
        f11862a = iArr;
        try {
            iArr[ScreenUtil$ScreenType.LARGE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f11862a[ScreenUtil$ScreenType.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f11862a[ScreenUtil$ScreenType.SMALL.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
