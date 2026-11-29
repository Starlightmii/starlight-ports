package org.apache.commons.io.function;

import java.util.Objects;
import java.util.function.BinaryOperator;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface IOBinaryOperator<T> extends IOBiFunction<T, T, T> {
    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default Object lambda$asBinaryOperator$2(Object obj, Object obj2) {
        return Uncheck.apply(this, obj, obj2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Object lambda$maxBy$0(IOComparator iOComparator, Object obj, Object obj2) {
        return iOComparator.compare(obj, obj2) >= 0 ? obj : obj2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ Object lambda$minBy$1(IOComparator iOComparator, Object obj, Object obj2) {
        return iOComparator.compare(obj, obj2) <= 0 ? obj : obj2;
    }

    static <T> IOBinaryOperator<T> maxBy(IOComparator<? super T> iOComparator) {
        Objects.requireNonNull(iOComparator);
        return new h(iOComparator, 0);
    }

    static <T> IOBinaryOperator<T> minBy(IOComparator<? super T> iOComparator) {
        Objects.requireNonNull(iOComparator);
        return new h(iOComparator, 1);
    }

    default BinaryOperator<T> asBinaryOperator() {
        return new g(this, 0);
    }
}
