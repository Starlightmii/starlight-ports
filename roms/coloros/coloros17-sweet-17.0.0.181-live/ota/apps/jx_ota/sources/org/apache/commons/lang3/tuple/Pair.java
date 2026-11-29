package org.apache.commons.lang3.tuple;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;
import l7.c;
import xg.a;
import xg.b;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Pair<L, R> implements Map.Entry<L, R>, Comparable<Pair<L, R>>, Serializable {
    public static final Pair<?, ?>[] EMPTY_ARRAY = new Pair[0];
    private static final long serialVersionUID = 4954918890077093841L;

    /* JADX WARN: Multi-variable type inference failed */
    public static <L, R> Pair<L, R>[] emptyArray() {
        return (Pair<L, R>[]) EMPTY_ARRAY;
    }

    public static <L, R> Pair<L, R> of(L l4, R r6) {
        return ImmutablePair.of((Object) l4, (Object) r6);
    }

    public static <L, R> Pair<L, R> ofNonNull(L l4, R r6) {
        return ImmutablePair.ofNonNull((Object) l4, (Object) r6);
    }

    public <E extends Throwable> void accept(a aVar) throws Throwable {
        aVar.accept(getKey(), getValue());
    }

    public <V, E extends Throwable> V apply(b bVar) throws Throwable {
        getKey();
        getValue();
        return (V) bVar.apply();
    }

    @Override // java.util.Map.Entry
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final L getKey() {
        return getLeft();
    }

    public abstract L getLeft();

    public abstract R getRight();

    @Override // java.util.Map.Entry
    public R getValue() {
        return getRight();
    }

    @Override // java.util.Map.Entry
    public int hashCode() {
        return Objects.hashCode(getValue()) ^ Objects.hashCode(getKey());
    }

    public String toString() {
        return "(" + getLeft() + ',' + getRight() + ')';
    }

    public static <L, R> Pair<L, R> of(Map.Entry<L, R> entry) {
        return ImmutablePair.of((Map.Entry) entry);
    }

    @Override // java.lang.Comparable
    public int compareTo(Pair<L, R> pair) {
        c cVar = new c();
        cVar.b(getLeft(), pair.getLeft());
        cVar.b(getRight(), pair.getRight());
        return cVar.f11366a;
    }

    public String toString(String str) {
        return String.format(str, getLeft(), getRight());
    }
}
