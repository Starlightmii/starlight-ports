package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import java.util.Objects;
import l7.c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Triple<L, M, R> implements Comparable<Triple<L, M, R>>, Serializable {
    public static final Triple<?, ?, ?>[] EMPTY_ARRAY = new Triple[0];
    private static final long serialVersionUID = 1;

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, M, R> Triple<L, M, R>[] emptyArray() {
        return (Triple<L, M, R>[]) EMPTY_ARRAY;
    }

    public static <L, M, R> Triple<L, M, R> of(L l4, M m4, R r6) {
        return ImmutableTriple.of((Object) l4, (Object) m4, (Object) r6);
    }

    public static <L, M, R> Triple<L, M, R> ofNonNull(L l4, M m4, R r6) {
        return ImmutableTriple.ofNonNull((Object) l4, (Object) m4, (Object) r6);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Triple)) {
            return false;
        }
        Triple triple = (Triple) obj;
        return Objects.equals(getLeft(), triple.getLeft()) && Objects.equals(getMiddle(), triple.getMiddle()) && Objects.equals(getRight(), triple.getRight());
    }

    public abstract L getLeft();

    public abstract M getMiddle();

    public abstract R getRight();

    public int hashCode() {
        return Objects.hashCode(getRight()) ^ (Objects.hashCode(getLeft()) ^ Objects.hashCode(getMiddle()));
    }

    public String toString() {
        return "(" + getLeft() + "," + getMiddle() + "," + getRight() + ")";
    }

    @Override // java.lang.Comparable
    public int compareTo(Triple<L, M, R> triple) {
        c cVar = new c();
        cVar.b(getLeft(), triple.getLeft());
        cVar.b(getMiddle(), triple.getMiddle());
        cVar.b(getRight(), triple.getRight());
        return cVar.f11366a;
    }

    public String toString(String str) {
        return String.format(str, getLeft(), getMiddle(), getRight());
    }
}
