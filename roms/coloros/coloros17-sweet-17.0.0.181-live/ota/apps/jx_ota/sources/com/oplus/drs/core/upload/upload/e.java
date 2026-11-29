package com.oplus.drs.core.upload.upload;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelType f7634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ChannelTaskTriggerReason f7635b;
    public final long c;
    public final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f7636e;

    public e(ChannelType channelType, ChannelTaskTriggerReason channelTaskTriggerReason, long j2, boolean z10, boolean z11) {
        this.f7634a = channelType;
        this.f7635b = channelTaskTriggerReason;
        this.c = j2;
        this.d = z10;
        this.f7636e = z11;
    }

    public final String toString() {
        return "ChannelTaskRequest{channelType=" + this.f7634a + ", triggerReason=" + this.f7635b + ", requestTimeMs=" + this.c + ", skipGateCheck=" + this.d + ", scheduledRun=" + this.f7636e + "}";
    }
}
