package com.google.common.collect;

import com.allawn.cryptography.util.cbor.CborTagType;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
final class DiscreteDomain$IntegerDomain extends w1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DiscreteDomain$IntegerDomain f6178a = new DiscreteDomain$IntegerDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$IntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return f6178a;
    }

    public String toString() {
        return "DiscreteDomain.integers()";
    }

    @Override // com.google.common.collect.w1
    public long distance(Integer num, Integer num2) {
        return ((long) num2.intValue()) - ((long) num.intValue());
    }

    @Override // com.google.common.collect.w1
    public Integer maxValue() {
        return Integer.valueOf(CborTagType.MAX_VALUE);
    }

    @Override // com.google.common.collect.w1
    public Integer minValue() {
        return Integer.MIN_VALUE;
    }

    @Override // com.google.common.collect.w1
    public Integer next(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue + 1);
    }

    @Override // com.google.common.collect.w1
    public Integer offset(Integer num, long j2) {
        u6.p(j2);
        long jLongValue = num.longValue() + j2;
        int i9 = (int) jLongValue;
        com.google.common.base.y.h(((long) i9) == jLongValue, "Out of range: %s", jLongValue);
        return Integer.valueOf(i9);
    }

    @Override // com.google.common.collect.w1
    public Integer previous(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(iIntValue - 1);
    }
}
