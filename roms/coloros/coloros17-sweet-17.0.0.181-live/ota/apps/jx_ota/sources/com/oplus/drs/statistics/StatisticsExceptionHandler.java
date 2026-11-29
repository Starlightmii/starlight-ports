package com.oplus.drs.statistics;

import a.a;
import android.content.Context;
import android.text.TextUtils;
import com.oplus.drs.statistics.agent.ExceptionAgent;
import com.oplus.drs.statistics.data.ExceptionBean;
import hg.k;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes.dex */
public class StatisticsExceptionHandler implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7758a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f7759b;
    public final Thread.UncaughtExceptionHandler c = Thread.getDefaultUncaughtExceptionHandler();

    public StatisticsExceptionHandler(Context context, String str) {
        this.f7758a = k.q(context);
        this.f7759b = str;
    }

    private String getStackTrace(Throwable th) {
        String string;
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            try {
                th.printStackTrace(printWriter);
                string = stringWriter.toString();
                printWriter.close();
            } catch (Exception e3) {
                a.r("StatisticsExceptionHand", e3.toString());
                printWriter.close();
                string = null;
            }
            return string;
        } catch (Throwable th2) {
            printWriter.close();
            throw th2;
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
        a.o("StatisticsExceptionHand", "StatisticsExceptionHandler: get the uncaughtException.");
        String stackTrace = getStackTrace(th);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(stackTrace)) {
            Context context = this.f7758a;
            ExceptionBean exceptionBean = new ExceptionBean(context);
            exceptionBean.setCount(1);
            exceptionBean.setEventTime(jCurrentTimeMillis);
            exceptionBean.setException(stackTrace);
            ExceptionAgent.recordException(context, this.f7759b, exceptionBean);
        }
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.c;
        if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this) {
            return;
        }
        uncaughtExceptionHandler.uncaughtException(thread, th);
    }
}
