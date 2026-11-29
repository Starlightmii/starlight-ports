package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes.dex */
public final class LongRange extends NumberRange<Long> {
    private static final long serialVersionUID = 1;

    private LongRange(Long l2, Long l4) {
        super(l2, l4, null);
    }

    public static LongRange of(long j, long j3) {
        return of(Long.valueOf(j), Long.valueOf(j3));
    }

    public static LongRange of(Long l2, Long l4) {
        return new LongRange(l2, l4);
    }
}
