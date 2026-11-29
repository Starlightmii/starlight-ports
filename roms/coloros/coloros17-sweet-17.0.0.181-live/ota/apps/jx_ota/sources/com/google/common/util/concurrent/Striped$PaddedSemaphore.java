package com.google.common.util.concurrent;

import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes.dex */
final class Striped$PaddedSemaphore extends Semaphore {
    long unused1;
    long unused2;
    long unused3;

    public Striped$PaddedSemaphore(int i9) {
        super(i9, false);
    }
}
