package org.apache.commons.lang3.tuple;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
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

    public static <L, M, R> MutableTriple<L, M, R> of(L l4, M m4, R r6) {
        return new MutableTriple<>(l4, m4, r6);
    }

    public static <L, M, R> MutableTriple<L, M, R> ofNonNull(L l4, M m4, R r6) {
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

    public void setLeft(L l4) {
        this.left = l4;
    }

    public void setMiddle(M m4) {
        this.middle = m4;
    }

    public void setRight(R r6) {
        this.right = r6;
    }

    public MutableTriple(L l4, M m4, R r6) {
        this.left = l4;
        this.middle = m4;
        this.right = r6;
    }
}
