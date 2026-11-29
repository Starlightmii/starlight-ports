package com.oplus.seedling.sdk.task;

/* JADX INFO: loaded from: classes.dex */
public interface ISeedlingTask {
    boolean cancel();

    Object getStatus();

    Object getTaskName();

    boolean isCanceled();
}
