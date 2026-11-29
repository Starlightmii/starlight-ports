package org.apache.commons.lang3.tuple;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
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

    public static <L, R> MutablePair<L, R> of(L l4, R r6) {
        return new MutablePair<>(l4, r6);
    }

    public static <L, R> MutablePair<L, R> ofNonNull(L l4, R r6) {
        Objects.requireNonNull(l4, "left");
        Objects.requireNonNull(r6, "right");
        return of((Object) l4, (Object) r6);
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public L getLeft() {
        return this.left;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public R getRight() {
        return this.right;
    }

    public void setLeft(L l4) {
        this.left = l4;
    }

    public void setRight(R r6) {
        this.right = r6;
    }

    @Override // java.util.Map.Entry
    public R setValue(R r6) {
        R right = getRight();
        setRight(r6);
        return right;
    }

    public MutablePair(L l4, R r6) {
        this.left = l4;
        this.right = r6;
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
