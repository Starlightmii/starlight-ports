package org.apache.commons.lang3.builder;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class DiffBuilder$SDiff<T> extends Diff<T> {
    private static final long serialVersionUID = 1;
    private final DiffBuilder$SerializableSupplier<T> leftSupplier;
    private final DiffBuilder$SerializableSupplier<T> rightSupplier;

    public DiffBuilder$SDiff(String str, DiffBuilder$SerializableSupplier diffBuilder$SerializableSupplier, DiffBuilder$SerializableSupplier diffBuilder$SerializableSupplier2, Class cls, a aVar) {
        super(str, cls);
        Objects.requireNonNull(diffBuilder$SerializableSupplier);
        this.leftSupplier = diffBuilder$SerializableSupplier;
        Objects.requireNonNull(diffBuilder$SerializableSupplier2);
        this.rightSupplier = diffBuilder$SerializableSupplier2;
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public T getLeft() {
        return this.leftSupplier.get();
    }

    @Override // org.apache.commons.lang3.tuple.Pair
    public T getRight() {
        return this.rightSupplier.get();
    }
}
