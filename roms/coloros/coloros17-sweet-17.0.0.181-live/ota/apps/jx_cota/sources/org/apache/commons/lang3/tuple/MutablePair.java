package org.apache.commons.lang3.tuple;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class MutablePair<L, R> extends Pair<L, R> {
    public static final MutablePair<?, ?>[] EMPTY_ARRAY = new MutablePair[0];
    private static final long serialVersionUID = 4954918890077093841L;
    public L left;
    public R right;

    public MutablePair() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, R> MutablePair<L, R>[] emptyArray() {
        return (MutablePair<L, R>[]) EMPTY_ARRAY;
    }

    public static <L, R> MutablePair<L, R> of(L l2, R r5) {
        return new MutablePair<>(l2, r5);
    }

    public static <L, R> MutablePair<L, R> ofNonNull(L l2, R r5) {
        Objects.requireNonNull(l2, "left");
        Objects.requireNonNull(r5, "right");
        return of((Object) l2, (Object) r5);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public R getRight() {
        return this.right;
    }

    public void setLeft(L l2) {
        this.left = l2;
    }

    public void setRight(R r5) {
        this.right = r5;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r5) {
        R right = getRight();
        setRight(r5);
        return right;
    }

    public MutablePair(L l2, R r5) {
        this.left = l2;
        this.right = r5;
    }

    public static <L, R> MutablePair<L, R> of(Map.Entry<L, R> entry) {
        L key;
        R value;
        if (entry != null) {
            key = entry.getKey();
            value = entry.getValue();
        } else {
            key = null;
            value = null;
        }
        return new MutablePair<>(key, value);
    }
}
