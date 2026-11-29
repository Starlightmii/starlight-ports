package com.oplus.threadtask;

/* JADX INFO: loaded from: classes2.dex */
class TimeoutException extends Exception {
    public TimeoutException(InterruptedException interruptedException) {
        super(interruptedException);
    }
}
