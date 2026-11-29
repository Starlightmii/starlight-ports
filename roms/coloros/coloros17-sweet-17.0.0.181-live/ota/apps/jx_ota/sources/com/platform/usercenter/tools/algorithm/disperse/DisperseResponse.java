package com.platform.usercenter.tools.algorithm.disperse;

/* JADX INFO: loaded from: classes2.dex */
public class DisperseResponse {
    public boolean isTrigger;
    public long nextTriggerTime;

    private DisperseResponse(boolean z10, long j2) {
        this.isTrigger = z10;
        this.nextTriggerTime = j2;
    }

    public static DisperseResponse create(boolean z10, long j2) {
        return new DisperseResponse(z10, j2);
    }
}
