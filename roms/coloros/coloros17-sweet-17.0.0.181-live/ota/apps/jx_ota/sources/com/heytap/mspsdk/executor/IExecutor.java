package com.heytap.mspsdk.executor;

import com.heytap.mspsdk.util.Consumer;

/* JADX INFO: loaded from: classes.dex */
public interface IExecutor {
    void execute(Runnable runnable);

    void setErrorHandler(Consumer<Throwable> consumer);
}
