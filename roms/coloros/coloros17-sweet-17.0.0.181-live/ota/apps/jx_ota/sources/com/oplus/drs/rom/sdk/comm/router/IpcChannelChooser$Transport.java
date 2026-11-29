package com.oplus.drs.rom.sdk.comm.router;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class IpcChannelChooser$Transport {
    public static final IpcChannelChooser$Transport LOCAL_PROVIDER;
    public static final IpcChannelChooser$Transport LOCAL_STANDALONE;
    public static final IpcChannelChooser$Transport PROVIDER_NEW;
    public static final IpcChannelChooser$Transport SERVICE_LEGACY;
    public static final IpcChannelChooser$Transport UNINITIALIZED;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ IpcChannelChooser$Transport[] f7718a;

    static {
        IpcChannelChooser$Transport ipcChannelChooser$Transport = new IpcChannelChooser$Transport("UNINITIALIZED", 0);
        UNINITIALIZED = ipcChannelChooser$Transport;
        IpcChannelChooser$Transport ipcChannelChooser$Transport2 = new IpcChannelChooser$Transport("PROVIDER_NEW", 1);
        PROVIDER_NEW = ipcChannelChooser$Transport2;
        IpcChannelChooser$Transport ipcChannelChooser$Transport3 = new IpcChannelChooser$Transport("SERVICE_LEGACY", 2);
        SERVICE_LEGACY = ipcChannelChooser$Transport3;
        IpcChannelChooser$Transport ipcChannelChooser$Transport4 = new IpcChannelChooser$Transport("LOCAL_STANDALONE", 3);
        LOCAL_STANDALONE = ipcChannelChooser$Transport4;
        IpcChannelChooser$Transport ipcChannelChooser$Transport5 = new IpcChannelChooser$Transport("LOCAL_PROVIDER", 4);
        LOCAL_PROVIDER = ipcChannelChooser$Transport5;
        f7718a = new IpcChannelChooser$Transport[]{ipcChannelChooser$Transport, ipcChannelChooser$Transport2, ipcChannelChooser$Transport3, ipcChannelChooser$Transport4, ipcChannelChooser$Transport5};
    }

    public static IpcChannelChooser$Transport valueOf(String str) {
        return (IpcChannelChooser$Transport) Enum.valueOf(IpcChannelChooser$Transport.class, str);
    }

    public static IpcChannelChooser$Transport[] values() {
        return (IpcChannelChooser$Transport[]) f7718a.clone();
    }
}
