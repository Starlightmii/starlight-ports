package com.oplus.drs.core.upload.upload;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final a c = new a(ChannelNextRunDecision$Action.NONE, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ChannelNextRunDecision$Action f7616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f7617b;

    public a(ChannelNextRunDecision$Action channelNextRunDecision$Action, long j2) {
        this.f7616a = channelNextRunDecision$Action;
        this.f7617b = Math.max(0L, j2);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ChannelNextRunDecision{action=");
        sb2.append(this.f7616a);
        sb2.append(", delayMs=");
        return androidx.view.e.n(sb2, this.f7617b, "}");
    }
}
