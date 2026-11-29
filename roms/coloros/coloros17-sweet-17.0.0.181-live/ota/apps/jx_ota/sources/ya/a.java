package ya;

import com.oplus.drs.core.model.TrackType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13660a;

    static {
        int[] iArr = new int[TrackType.values().length];
        f13660a = iArr;
        try {
            iArr[TrackType.DCS.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f13660a[TrackType.OBUS.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
