package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes.dex */
final class DiscreteDomain$BigIntegerDomain extends w1 implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final DiscreteDomain$BigIntegerDomain f6176a = new DiscreteDomain$BigIntegerDomain();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f6177b = BigInteger.valueOf(Long.MIN_VALUE);
    public static final BigInteger c = BigInteger.valueOf(Long.MAX_VALUE);
    private static final long serialVersionUID = 0;

    public DiscreteDomain$BigIntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return f6176a;
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    @Override // com.google.common.collect.w1
    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(f6177b).min(c).longValue();
    }

    @Override // com.google.common.collect.w1
    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    @Override // com.google.common.collect.w1
    public BigInteger offset(BigInteger bigInteger, long j2) {
        u6.p(j2);
        return bigInteger.add(BigInteger.valueOf(j2));
    }

    @Override // com.google.common.collect.w1
    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }
}
