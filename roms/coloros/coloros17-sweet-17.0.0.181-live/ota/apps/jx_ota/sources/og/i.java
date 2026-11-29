package og;

import java.nio.file.StandardOpenOption;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f12066a;

    static {
        int[] iArr = new int[StandardOpenOption.values().length];
        f12066a = iArr;
        try {
            iArr[StandardOpenOption.WRITE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12066a[StandardOpenOption.DSYNC.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12066a[StandardOpenOption.SYNC.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
