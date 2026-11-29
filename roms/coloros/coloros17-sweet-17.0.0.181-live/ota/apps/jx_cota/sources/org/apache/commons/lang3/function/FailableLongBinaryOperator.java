package org.apache.commons.lang3.function;

import java.lang.Throwable;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface FailableLongBinaryOperator<E extends Throwable> {
    long applyAsLong(long j, long j3);
}
