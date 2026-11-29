package com.google.common.util.concurrent;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class d extends w {
    static {
        AtomicReferenceFieldUpdater.newUpdater(e.class, Set.class, "a");
        AtomicIntegerFieldUpdater.newUpdater(e.class, "b");
    }
}
