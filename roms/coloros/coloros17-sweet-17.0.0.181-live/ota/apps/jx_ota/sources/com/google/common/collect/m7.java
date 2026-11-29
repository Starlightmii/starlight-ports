package com.google.common.collect;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface m7 {
    Set asRanges();

    m7 complement();

    boolean encloses(Range range);

    boolean isEmpty();

    void removeAll(m7 m7Var);
}
