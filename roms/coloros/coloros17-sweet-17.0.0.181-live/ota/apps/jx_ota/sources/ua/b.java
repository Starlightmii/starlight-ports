package ua;

import com.oplus.drs.rom.sdk.comm.router.IpcChannelChooser$Transport;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f13316a;

    static {
        int[] iArr = new int[IpcChannelChooser$Transport.values().length];
        f13316a = iArr;
        try {
            iArr[IpcChannelChooser$Transport.PROVIDER_NEW.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f13316a[IpcChannelChooser$Transport.SERVICE_LEGACY.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f13316a[IpcChannelChooser$Transport.LOCAL_STANDALONE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f13316a[IpcChannelChooser$Transport.LOCAL_PROVIDER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f13316a[IpcChannelChooser$Transport.UNINITIALIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
