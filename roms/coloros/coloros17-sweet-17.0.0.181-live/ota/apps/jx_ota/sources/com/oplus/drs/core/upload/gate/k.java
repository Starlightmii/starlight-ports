package com.oplus.drs.core.upload.gate;

import com.oplus.drs.core.upload.upload.ChannelType;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f7601a;

    static {
        int[] iArr = new int[ChannelType.values().length];
        f7601a = iArr;
        try {
            iArr[ChannelType.REALTIME.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7601a[ChannelType.PSEUDO.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7601a[ChannelType.NON_REALTIME.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
