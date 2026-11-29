package com.google.android.gms.internal.amapi;

/* JADX INFO: loaded from: classes.dex */
public enum zzbyv implements zzaro {
    STATUS_UNSPECIFIED(0),
    STATUS_UNRECOGNIZED(1),
    OK(2),
    CANCELLED(3),
    UNKNOWN(4),
    INVALID_ARGUMENT(5),
    DEADLINE_EXCEEDED(6),
    NOT_FOUND(7),
    ALREADY_EXISTS(8),
    PERMISSION_DENIED(9),
    RESOURCE_EXHAUSTED(10),
    FAILED_PRECONDITION(11),
    ABORTED(12),
    OUT_OF_RANGE(13),
    UNIMPLEMENTED(14),
    INTERNAL(15),
    UNAVAILABLE(16),
    DATA_LOSS(17),
    UNAUTHENTICATED(18);

    private final int zzu;

    zzbyv(int i9) {
        this.zzu = i9;
    }

    public static zzbyv zzb(int i9) {
        switch (i9) {
            case 0:
                return STATUS_UNSPECIFIED;
            case 1:
                return STATUS_UNRECOGNIZED;
            case 2:
                return OK;
            case 3:
                return CANCELLED;
            case 4:
                return UNKNOWN;
            case 5:
                return INVALID_ARGUMENT;
            case 6:
                return DEADLINE_EXCEEDED;
            case 7:
                return NOT_FOUND;
            case 8:
                return ALREADY_EXISTS;
            case 9:
                return PERMISSION_DENIED;
            case 10:
                return RESOURCE_EXHAUSTED;
            case 11:
                return FAILED_PRECONDITION;
            case 12:
                return ABORTED;
            case 13:
                return OUT_OF_RANGE;
            case 14:
                return UNIMPLEMENTED;
            case 15:
                return INTERNAL;
            case 16:
                return UNAVAILABLE;
            case 17:
                return DATA_LOSS;
            case 18:
                return UNAUTHENTICATED;
            default:
                return null;
        }
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzu);
    }

    @Override // com.google.android.gms.internal.amapi.zzaro
    public final int zza() {
        return this.zzu;
    }
}
