package com.heytap.log;

import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public abstract class HLog {
    public static final ReentrantLock a = new ReentrantLock();
    public static Boolean b = Boolean.FALSE;

    static {
        new LogCacheManager();
    }
}
