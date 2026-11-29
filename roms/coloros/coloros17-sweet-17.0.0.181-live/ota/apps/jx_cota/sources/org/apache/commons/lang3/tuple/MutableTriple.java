package org.apache.commons.lang3.tuple;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class MutableTriple<L, M, R> extends Triple<L, M, R> {
    public static final MutableTriple<?, ?, ?>[] EMPTY_ARRAY = new MutableTriple[0];
    private static final long serialVersionUID = 1;
    public L left;
    public M middle;
    public R right;

    public MutableTriple() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, M, R> MutableTriple<L, M, R>[] emptyArray() {
        return (MutableTriple<L, M, R>[]) EMPTY_ARRAY;
    }

    public static <L, M, R> MutableTriple<L, M, R> of(L l2, M m3, R r5) {
        return new MutableTriple<>(l2, m3, r5);
    }

    public static <L, M, R> MutableTriple<L, M, R> ofNonNull(L l2, M m3, R r5) {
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

    public void setLeft(L l2) {
        this.left = l2;
    }

    public void setMiddle(M m3) {
        this.middle = m3;
    }

    public void setRight(R r5) {
        this.right = r5;
    }

    public MutableTriple(L l2, M m3, R r5) {
        this.left = l2;
        this.middle = m3;
        this.right = r5;
    }
}
