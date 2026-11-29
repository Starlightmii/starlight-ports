package od;

import com.oplus.common.ScreenUtil$ScreenType;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12052a;

    static {
        int[] iArr = new int[ScreenUtil$ScreenType.values().length];
        f12052a = iArr;
        try {
            iArr[ScreenUtil$ScreenType.SMALL.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12052a[ScreenUtil$ScreenType.MEDIUM.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12052a[ScreenUtil$ScreenType.LARGE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
