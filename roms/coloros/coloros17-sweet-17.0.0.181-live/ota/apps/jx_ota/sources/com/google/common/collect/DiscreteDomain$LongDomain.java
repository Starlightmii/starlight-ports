package com.google.common.collect;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class DiscreteDomain$LongDomain extends w1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DiscreteDomain$LongDomain f6179a = new DiscreteDomain$LongDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$LongDomain() {
        super(true);
    }

    private Object readResolve() {
        return f6179a;
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }

    @Override // com.google.common.collect.w1
    public long distance(Long l4, Long l10) {
        long jLongValue = l10.longValue() - l4.longValue();
        if (l10.longValue() > l4.longValue() && jLongValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l10.longValue() >= l4.longValue() || jLongValue <= 0) {
            return jLongValue;
        }
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.w1
    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    @Override // com.google.common.collect.w1
    public Long minValue() {
        return Long.MIN_VALUE;
    }

    @Override // com.google.common.collect.w1
    public Long next(Long l4) {
        long jLongValue = l4.longValue();
        if (jLongValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue + 1);
    }

    @Override // com.google.common.collect.w1
    public Long offset(Long l4, long j2) {
        u6.p(j2);
        long jLongValue = l4.longValue() + j2;
        if (jLongValue < 0) {
            com.google.common.base.y.f("overflow", l4.longValue() < 0);
        }
        return Long.valueOf(jLongValue);
    }

    @Override // com.google.common.collect.w1
    public Long previous(Long l4) {
        long jLongValue = l4.longValue();
        if (jLongValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(jLongValue - 1);
    }
}
