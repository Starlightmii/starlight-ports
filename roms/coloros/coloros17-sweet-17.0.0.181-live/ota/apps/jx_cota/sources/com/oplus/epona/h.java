package com.oplus.epona;

import java.util.concurrent.ThreadFactory;
import org.apache.commons.io.input.ReadAheadInputStream;
import org.apache.commons.io.input.Tailer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5325a;

    public /* synthetic */ h(int i7) {
        this.f5325a = i7;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        switch (this.f5325a) {
            case 0:
                Thread thread = new Thread(runnable, "Epona Route");
                thread.setDaemon(false);
                return thread;
            case 1:
                return ReadAheadInputStream.newDaemonThread(runnable);
            default:
                return Tailer.Builder.newDaemonThread(runnable);
        }
    }
}
