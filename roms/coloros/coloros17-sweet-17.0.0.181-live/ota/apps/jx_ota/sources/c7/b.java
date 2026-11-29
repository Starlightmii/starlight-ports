package c7;

import com.google.crypto.tink.proto.OutputPrefixType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f2743a;

    static {
        int[] iArr = new int[OutputPrefixType.values().length];
        f2743a = iArr;
        try {
            iArr[OutputPrefixType.LEGACY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f2743a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f2743a[OutputPrefixType.TINK.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f2743a[OutputPrefixType.RAW.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
