package org.apache.commons.lang3.compare;

import java.util.function.Predicate;
import org.apache.commons.lang3.ObjectUtils;

/* JADX INFO: loaded from: classes.dex */
public class ComparableUtils {

    public static class ComparableCheckBuilder<A extends Comparable<A>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final A f7847a;

        private boolean betweenOrdered(A a5, A a10) {
            return greaterThanOrEqualTo(a5) && lessThanOrEqualTo(a10);
        }

        private boolean betweenOrderedExclusive(A a5, A a10) {
            return greaterThan(a5) && lessThan(a10);
        }

        public boolean between(A a5, A a10) {
            return betweenOrdered(a5, a10) || betweenOrdered(a10, a5);
        }

        public boolean betweenExclusive(A a5, A a10) {
            return betweenOrderedExclusive(a5, a10) || betweenOrderedExclusive(a10, a5);
        }

        public boolean equalTo(A a5) {
            return this.f7847a.compareTo(a5) == 0;
        }

        public boolean greaterThan(A a5) {
            return this.f7847a.compareTo(a5) > 0;
        }

        public boolean greaterThanOrEqualTo(A a5) {
            return this.f7847a.compareTo(a5) >= 0;
        }

        public boolean lessThan(A a5) {
            return this.f7847a.compareTo(a5) < 0;
        }

        public boolean lessThanOrEqualTo(A a5) {
            return this.f7847a.compareTo(a5) <= 0;
        }

        private ComparableCheckBuilder(A a5) {
            this.f7847a = a5;
        }
    }

    private ComparableUtils() {
    }

    public static <A extends Comparable<A>> Predicate<A> between(A a5, A a10) {
        return new b(a5, a10, 0);
    }

    public static <A extends Comparable<A>> Predicate<A> betweenExclusive(A a5, A a10) {
        return new b(a5, a10, 1);
    }

    public static <A extends Comparable<A>> Predicate<A> ge(A a5) {
        return new a(a5, 0);
    }

    public static <A extends Comparable<A>> Predicate<A> gt(A a5) {
        return new a(a5, 1);
    }

    public static <A extends Comparable<A>> ComparableCheckBuilder<A> is(A a5) {
        return new ComparableCheckBuilder<>(a5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$between$0(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return is(comparable3).between(comparable, comparable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$betweenExclusive$1(Comparable comparable, Comparable comparable2, Comparable comparable3) {
        return is(comparable3).betweenExclusive(comparable, comparable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$ge$2(Comparable comparable, Comparable comparable2) {
        return is(comparable2).greaterThanOrEqualTo(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$gt$3(Comparable comparable, Comparable comparable2) {
        return is(comparable2).greaterThan(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$le$4(Comparable comparable, Comparable comparable2) {
        return is(comparable2).lessThanOrEqualTo(comparable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$lt$5(Comparable comparable, Comparable comparable2) {
        return is(comparable2).lessThan(comparable);
    }

    public static <A extends Comparable<A>> Predicate<A> le(A a5) {
        return new a(a5, 3);
    }

    public static <A extends Comparable<A>> Predicate<A> lt(A a5) {
        return new a(a5, 2);
    }

    public static <A extends Comparable<A>> A max(A a5, A a10) {
        return ObjectUtils.compare(a5, a10, false) > 0 ? a5 : a10;
    }

    public static <A extends Comparable<A>> A min(A a5, A a10) {
        return ObjectUtils.compare(a5, a10, true) < 0 ? a5 : a10;
    }
}
