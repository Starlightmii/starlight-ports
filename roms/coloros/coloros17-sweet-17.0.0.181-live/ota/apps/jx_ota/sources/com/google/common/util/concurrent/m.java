package com.google.common.util.concurrent;

import com.google.common.collect.u6;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        u6.o(3, "initialArraySize");
        return new ArrayList(3);
    }
}
