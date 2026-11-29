package org.apache.commons.lang3.tuple;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ImmutablePair<L, R> extends Pair<L, R> {
    public static final ImmutablePair<?, ?>[] EMPTY_ARRAY = new ImmutablePair[0];
    private static final ImmutablePair NULL = new ImmutablePair(null, null);
    private static final long serialVersionUID = 4954918890077093841L;
    public final L left;
    public final R right;

    public ImmutablePair(L l2, R r5) {
        this.left = l2;
        this.right = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, R> ImmutablePair<L, R>[] emptyArray() {
        return (ImmutablePair<L, R>[]) EMPTY_ARRAY;
    }

    public static <L, R> Pair<L, R> left(L l2) {
        return of((Object) l2, (Object) null);
    }

    public static <L, R> ImmutablePair<L, R> nullPair() {
        return NULL;
    }

    public static <L, R> ImmutablePair<L, R> of(L l2, R r5) {
        return (l2 == null && r5 == null) ? nullPair() : new ImmutablePair<>(l2, r5);
    }

    public static <L, R> ImmutablePair<L, R> ofNonNull(L l2, R r5) {
        Objects.requireNonNull(l2, "left");
        Objects.requireNonNull(r5, "right");
        return of((Object) l2, (Object) r5);
    }

    public static <L, R> Pair<L, R> right(R r5) {
        return of((Object) null, (Object) r5);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public R getRight() {
        return this.right;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r5) {
        throw new UnsupportedOperationException();
    }

    public static <L, R> ImmutablePair<L, R> of(Map.Entry<L, R> entry) {
        return entry != null ? new ImmutablePair<>(entry.getKey(), entry.getValue()) : nullPair();
    }
}
