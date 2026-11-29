package com.heytap.log.collect.auto;

import android.util.Log;
import com.heytap.log.Logger;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Thread.UncaughtExceptionHandler {
    public Thread.UncaughtExceptionHandler a;
    public com.oplus.systemui.plugins.baseservice.common.d b;
    public Logger c;

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        com.oplus.systemui.plugins.baseservice.common.d dVar = this.b;
        if (dVar == null) {
            return;
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.close();
        String string = stringWriter.toString();
        Log.e("crash_info", string);
        if (string.length() > 10240) {
            string = string.substring(0, 10240) + "\n... [Exception truncated, original length: " + string.length() + " chars]";
        }
        String str = string;
        com.heytap.log.collect.c cVar = new com.heytap.log.collect.c("crash_info", str, (byte) 5, thread.getName(), null);
        com.heytap.log.appender.a aVar = (com.heytap.log.appender.a) dVar.c;
        if (aVar != null && str != null) {
            aVar.j("crash_info", com.oplus.systemui.plugins.baseservice.common.d.F(cVar), (byte) 5, 102);
        }
        try {
            Thread.sleep(300L);
            Logger logger = this.c;
            if (logger != null) {
                logger.f(true);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
