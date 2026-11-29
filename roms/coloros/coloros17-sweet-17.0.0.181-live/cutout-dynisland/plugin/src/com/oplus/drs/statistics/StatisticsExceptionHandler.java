package com.oplus.drs.statistics;

import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.agent.ExceptionAgent;
import com.oplus.drs.statistics.data.ExceptionBean;
import com.oplus.systemui.plugins.r8.AbstractC0594uc;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public class StatisticsExceptionHandler implements Thread.UncaughtExceptionHandler {
    public final Context a;
    public final String b;
    public final Thread.UncaughtExceptionHandler c;

    public StatisticsExceptionHandler(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext != null ? applicationContext : context;
        this.b = str;
        this.c = Thread.getDefaultUncaughtExceptionHandler();
    }

    private String getStackTrace(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.printStackTrace(printWriter);
            return stringWriter.toString();
        } catch (Exception e) {
            AbstractC0594uc.h("StatisticsExceptionHand", e.toString());
            return null;
        } finally {
            printWriter.close();
        }
    }

    public void setStatisticsExceptionHandler() {
        if (this == this.c) {
            return;
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        AbstractC0594uc.f("StatisticsExceptionHand", "StatisticsExceptionHandler: get the uncaughtException.");
        String stackTrace = getStackTrace(th);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(stackTrace)) {
            Context context = this.a;
            ExceptionBean exceptionBean = new ExceptionBean(context);
            exceptionBean.setCount(1);
            exceptionBean.setEventTime(jCurrentTimeMillis);
            exceptionBean.setException(stackTrace);
            ExceptionAgent.recordException(context, this.b, exceptionBean);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
