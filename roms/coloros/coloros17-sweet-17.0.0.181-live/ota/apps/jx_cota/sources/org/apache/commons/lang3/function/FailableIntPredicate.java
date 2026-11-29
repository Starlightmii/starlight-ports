package org.apache.commons.lang3.function;

import java.lang.Throwable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@FunctionalInterface
public interface FailableIntPredicate<E extends Throwable> {
    public static final FailableIntPredicate FALSE;
    public static final FailableIntPredicate TRUE;

    static {
        final int i7 = 0;
        FALSE = new FailableIntPredicate() { // from class: org.apache.commons.lang3.function.f0
            @Override // org.apache.commons.lang3.function.FailableIntPredicate
            public final boolean test(int i10) {
                switch (i7) {
                    case 0:
                        return FailableIntPredicate.lambda$static$0(i10);
                    default:
                        return FailableIntPredicate.lambda$static$1(i10);
                }
            }
        };
        final int i10 = 1;
        TRUE = new FailableIntPredicate() { // from class: org.apache.commons.lang3.function.f0
            @Override // org.apache.commons.lang3.function.FailableIntPredicate
            public final boolean test(int i11) {
                switch (i10) {
                    case 0:
                        return FailableIntPredicate.lambda$static$0(i11);
                    default:
                        return FailableIntPredicate.lambda$static$1(i11);
                }
            }
        };
    }

    static <E extends Throwable> FailableIntPredicate<E> falsePredicate() {
        return FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$and$2(FailableIntPredicate failableIntPredicate, int i7) {
        return test(i7) && failableIntPredicate.test(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$negate$3(int i7) {
        return !test(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* synthetic */ default boolean lambda$or$4(FailableIntPredicate failableIntPredicate, int i7) {
        return test(i7) || failableIntPredicate.test(i7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean lambda$static$0(int i7) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ boolean lambda$static$1(int i7) {
        return true;
    }

    static <E extends Throwable> FailableIntPredicate<E> truePredicate() {
        return TRUE;
    }

    default FailableIntPredicate<E> and(FailableIntPredicate<E> failableIntPredicate) {
        Objects.requireNonNull(failableIntPredicate);
        return new e0(this, failableIntPredicate, 0);
    }

    default FailableIntPredicate<E> negate() {
        return new FailableIntPredicate() { // from class: org.apache.commons.lang3.function.g0
            @Override // org.apache.commons.lang3.function.FailableIntPredicate
            public final boolean test(int i7) {
                return this.f7881a.lambda$negate$3(i7);
            }
        };
    }

    default FailableIntPredicate<E> or(FailableIntPredicate<E> failableIntPredicate) {
        Objects.requireNonNull(failableIntPredicate);
        return new e0(this, failableIntPredicate, 1);
    }

    boolean test(int i7);
}
