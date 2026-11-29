package com.opos.process.bridge.client;

import fe.a;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class ProcessBridge {
    private static final ProcessBridge ourInstance = new ProcessBridge();

    private ProcessBridge() {
    }

    public static ProcessBridge getInstance() {
        return ourInstance;
    }

    public void init() {
        AtomicBoolean atomicBoolean = (AtomicBoolean) a.f8937a.c;
        if (atomicBoolean.get()) {
            return;
        }
        atomicBoolean.set(true);
    }
}
