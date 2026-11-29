package org.apache.commons.lang3.tuple;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ImmutablePair<L, R> extends Pair<L, R> {
    public static final ImmutablePair<?, ?>[] EMPTY_ARRAY = new ImmutablePair[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutablePair f12470a = new ImmutablePair(null, null);
    private static final long serialVersionUID = 4954918890077093841L;
    public final L left;
    public final R right;

    public ImmutablePair(L l4, R r6) {
        this.left = l4;
        this.right = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, R> ImmutablePair<L, R>[] emptyArray() {
        return (ImmutablePair<L, R>[]) EMPTY_ARRAY;
    }

    public static <L, R> Pair<L, R> left(L l4) {
        return of((Object) l4, (Object) null);
    }

    public static <L, R> ImmutablePair<L, R> nullPair() {
        return f12470a;
    }

    public static <L, R> ImmutablePair<L, R> of(L l4, R r6) {
        return (l4 == null && r6 == null) ? nullPair() : new ImmutablePair<>(l4, r6);
    }

    public static <L, R> ImmutablePair<L, R> ofNonNull(L l4, R r6) {
        Objects.requireNonNull(l4, "left");
        Objects.requireNonNull(r6, "right");
        return of((Object) l4, (Object) r6);
    }

    public static <L, R> Pair<L, R> right(R r6) {
        return of((Object) null, (Object) r6);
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
    public R setValue(R r6) {
        throw new UnsupportedOperationException();
    }

    public static <L, R> ImmutablePair<L, R> of(Map.Entry<L, R> entry) {
        return entry != null ? new ImmutablePair<>(entry.getKey(), entry.getValue()) : nullPair();
    }
}
