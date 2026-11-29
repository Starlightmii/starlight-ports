package org.apache.commons.lang3;

import java.util.stream.LongStream;

/* JADX INFO: loaded from: classes2.dex */
public final class LongRange extends NumberRange<Long> {
    private static final long serialVersionUID = 1;

    public static LongRange of(long j2, long j3) {
        return of(Long.valueOf(j2), Long.valueOf(j3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LongStream toLongStream() {
        return LongStream.rangeClosed(((Long) getMinimum()).longValue(), ((Long) getMaximum()).longValue());
    }

    public static LongRange of(Long l4, Long l10) {
        return new LongRange(l4, l10, null);
    }
}
