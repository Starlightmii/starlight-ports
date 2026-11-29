package org.apache.commons.lang3.tuple;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ImmutableTriple<L, M, R> extends Triple<L, M, R> {
    public static final ImmutableTriple<?, ?, ?>[] EMPTY_ARRAY = new ImmutableTriple[0];
    private static final ImmutableTriple NULL = new ImmutableTriple(null, null, null);
    private static final long serialVersionUID = 1;
    public final L left;
    public final M middle;
    public final R right;

    public ImmutableTriple(L l2, M m3, R r5) {
        this.left = l2;
        this.middle = m3;
        this.right = r5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, M, R> ImmutableTriple<L, M, R>[] emptyArray() {
        return (ImmutableTriple<L, M, R>[]) EMPTY_ARRAY;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> nullTriple() {
        return NULL;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> of(L l2, M m3, R r5) {
        return ((m3 != null) || (l2 != null) || r5 != null) ? new ImmutableTriple<>(l2, m3, r5) : nullTriple();
    }

    public static <L, M, R> ImmutableTriple<L, M, R> ofNonNull(L l2, M m3, R r5) {
        Objects.requireNonNull(l2, "left");
        Objects.requireNonNull(m3, "middle");
        Objects.requireNonNull(r5, "right");
        return of((Object) l2, (Object) m3, (Object) r5);
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public M getMiddle() {
        return this.middle;
    }

    @Override // org.apache.commons.lang3.tuple.Triple
    public R getRight() {
        return this.right;
    }
}
