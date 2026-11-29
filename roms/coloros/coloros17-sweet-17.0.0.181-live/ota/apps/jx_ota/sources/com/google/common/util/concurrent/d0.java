package com.google.common.util.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public interface d0 extends Future {
    void addListener(Runnable runnable, Executor executor);
}
