package com.oplus.drs.track.utils;

import android.os.Process;
import android.util.Log;
import java.util.HashSet;
import java.util.Iterator;
import tb.a;

/* JADX INFO: loaded from: classes.dex */
public class ExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f7883b = new HashSet();
    public static ExceptionHandler c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f7884a;

    public static void addExceptionListener(a aVar) {
        if (aVar != null) {
            f7883b.add(aVar);
        }
    }

    public static synchronized void init() {
        if (c == null) {
            ExceptionHandler exceptionHandler = new ExceptionHandler();
            exceptionHandler.f7884a = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(exceptionHandler);
            c = exceptionHandler;
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        StringBuilder sb2 = new StringBuilder();
        HashSet hashSet = f7883b;
        sb2.append(hashSet.size());
        sb2.append(", uncaught[");
        sb2.append(thread.getName());
        sb2.append("]:");
        sb2.append(th.getMessage());
        Log.i("ExceptionHandler", sb2.toString());
        try {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                try {
                    ((a) it.next()).uncaughtException(thread, th);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f7884a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            } else {
                Process.killProcess(Process.myPid());
                System.exit(10);
            }
        } catch (Exception unused) {
        }
    }
}
