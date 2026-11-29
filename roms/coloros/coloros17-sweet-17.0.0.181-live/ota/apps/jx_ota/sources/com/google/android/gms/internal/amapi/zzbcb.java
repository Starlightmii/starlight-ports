package com.google.android.gms.internal.amapi;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public enum zzbcb {
    OK(0),
    CANCELLED(1),
    UNKNOWN(2),
    INVALID_ARGUMENT(3),
    DEADLINE_EXCEEDED(4),
    NOT_FOUND(5),
    ALREADY_EXISTS(6),
    PERMISSION_DENIED(7),
    RESOURCE_EXHAUSTED(8),
    FAILED_PRECONDITION(9),
    ABORTED(10),
    OUT_OF_RANGE(11),
    UNIMPLEMENTED(12),
    INTERNAL(13),
    UNAVAILABLE(14),
    DATA_LOSS(15),
    UNAUTHENTICATED(16);

    private final int zzs;
    private final byte[] zzt;

    zzbcb(int i9) {
        this.zzs = i9;
        this.zzt = Integer.toString(i9).getBytes(StandardCharsets.US_ASCII);
    }

    public final int zza() {
        return this.zzs;
    }

    public final zzbcf zzb() {
        return (zzbcf) zzbcf.zzk.get(this.zzs);
    }
}
