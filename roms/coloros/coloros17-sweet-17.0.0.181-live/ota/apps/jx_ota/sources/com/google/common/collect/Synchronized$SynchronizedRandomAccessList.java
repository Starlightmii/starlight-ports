package com.google.common.collect;

import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
final class Synchronized$SynchronizedRandomAccessList<E> extends Synchronized$SynchronizedList<E> implements RandomAccess {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedRandomAccessList(List<E> list, Object obj) {
        super(list, obj);
    }
}
