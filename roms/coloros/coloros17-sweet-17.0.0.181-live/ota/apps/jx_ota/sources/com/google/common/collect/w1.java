package com.google.common.collect;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public abstract class w1 {
    final boolean supportsFastOffset;

    public w1() {
        this(false);
    }

    public static w1 bigIntegers() {
        return DiscreteDomain$BigIntegerDomain.f6176a;
    }

    public static w1 integers() {
        return DiscreteDomain$IntegerDomain.f6178a;
    }

    public static w1 longs() {
        return DiscreteDomain$LongDomain.f6179a;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j2);

    public abstract Comparable previous(Comparable comparable);

    public w1(boolean z10) {
        this.supportsFastOffset = z10;
    }
}
