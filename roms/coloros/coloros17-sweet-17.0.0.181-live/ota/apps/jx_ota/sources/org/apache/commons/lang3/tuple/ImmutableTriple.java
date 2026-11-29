package org.apache.commons.lang3.tuple;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class ImmutableTriple<L, M, R> extends Triple<L, M, R> {
    public static final ImmutableTriple<?, ?, ?>[] EMPTY_ARRAY = new ImmutableTriple[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ImmutableTriple f12471a = new ImmutableTriple(null, null, null);
    private static final long serialVersionUID = 1;
    public final L left;
    public final M middle;
    public final R right;

    public ImmutableTriple(L l4, M m4, R r6) {
        this.left = l4;
        this.middle = m4;
        this.right = r6;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, M, R> ImmutableTriple<L, M, R>[] emptyArray() {
        return (ImmutableTriple<L, M, R>[]) EMPTY_ARRAY;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> nullTriple() {
        return f12471a;
    }

    public static <L, M, R> ImmutableTriple<L, M, R> of(L l4, M m4, R r6) {
        return ((m4 != null) || (l4 != null) || r6 != null) ? new ImmutableTriple<>(l4, m4, r6) : nullTriple();
    }

    public static <L, M, R> ImmutableTriple<L, M, R> ofNonNull(L l4, M m4, R r6) {
        Objects.requireNonNull(l4, "left");
        Objects.requireNonNull(m4, "middle");
        Objects.requireNonNull(r6, "right");
        return of((Object) l4, (Object) m4, (Object) r6);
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
