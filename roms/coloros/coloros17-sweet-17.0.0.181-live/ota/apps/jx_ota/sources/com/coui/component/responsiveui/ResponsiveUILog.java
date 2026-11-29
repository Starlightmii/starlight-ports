package com.coui.component.responsiveui;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.p;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\bÆ\u0002\u0018\u00002\u00020\u0001J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0007J\u001f\u0010\u000b\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u001a\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u000e\u001a\u0004\b\u0019\u0010\u0010R\u0017\u0010\u001d\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u000e\u001a\u0004\b\u001c\u0010\u0010R\u0017\u0010 \u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0010R\u0017\u0010#\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b!\u0010\u000e\u001a\u0004\b\"\u0010\u0010¨\u0006$"}, d2 = {"Lcom/coui/component/responsiveui/ResponsiveUILog;", "", "", "tag", "Lkotlin/n;", "logStatus", "(Ljava/lang/String;)V", "()V", "", "level", "", "isLoggable", "(Ljava/lang/String;I)Z", "a", "Z", "getLOG_VERBOSE", "()Z", "LOG_VERBOSE", "b", "getLOG_DEBUG", "LOG_DEBUG", "c", "getLOG_INFO", "LOG_INFO", "d", "getLOG_WARN", "LOG_WARN", "e", "getLOG_ERROR", "LOG_ERROR", "f", "getLOG_ASSERT", "LOG_ASSERT", "g", "getLOG_SILENT", "LOG_SILENT", "coui-support-responsiveui_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ResponsiveUILog {
    public static final ResponsiveUILog INSTANCE = new ResponsiveUILog();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final boolean LOG_VERBOSE;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    public static final boolean LOG_DEBUG;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final boolean LOG_INFO;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final boolean LOG_WARN;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    public static final boolean LOG_ERROR;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final boolean LOG_ASSERT;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final boolean LOG_SILENT;

    static {
        boolean zIsLoggable = Log.isLoggable("COUI", 2);
        LOG_VERBOSE = zIsLoggable;
        boolean zIsLoggable2 = Log.isLoggable("COUI", 3);
        LOG_DEBUG = zIsLoggable2;
        boolean zIsLoggable3 = Log.isLoggable("COUI", 4);
        LOG_INFO = zIsLoggable3;
        boolean zIsLoggable4 = Log.isLoggable("COUI", 5);
        LOG_WARN = zIsLoggable4;
        boolean zIsLoggable5 = Log.isLoggable("COUI", 6);
        LOG_ERROR = zIsLoggable5;
        boolean zIsLoggable6 = Log.isLoggable("COUI", 7);
        LOG_ASSERT = zIsLoggable6;
        LOG_SILENT = (zIsLoggable || zIsLoggable2 || zIsLoggable3 || zIsLoggable4 || zIsLoggable5 || zIsLoggable6) ? false : true;
    }

    public final boolean getLOG_ASSERT() {
        return LOG_ASSERT;
    }

    public final boolean getLOG_DEBUG() {
        return LOG_DEBUG;
    }

    public final boolean getLOG_ERROR() {
        return LOG_ERROR;
    }

    public final boolean getLOG_INFO() {
        return LOG_INFO;
    }

    public final boolean getLOG_SILENT() {
        return LOG_SILENT;
    }

    public final boolean getLOG_VERBOSE() {
        return LOG_VERBOSE;
    }

    public final boolean getLOG_WARN() {
        return LOG_WARN;
    }

    public final boolean isLoggable(String tag, int level) {
        return Log.isLoggable(tag, level);
    }

    public final void logStatus() {
        logStatus("COUI");
    }

    public final void logStatus(String tag) {
        boolean z10;
        j.g(tag, "tag");
        boolean zIsLoggable = tag.equals("COUI") ? LOG_VERBOSE : Log.isLoggable(tag, 2);
        boolean zIsLoggable2 = tag.equals("COUI") ? LOG_DEBUG : Log.isLoggable(tag, 3);
        boolean zIsLoggable3 = tag.equals("COUI") ? LOG_INFO : Log.isLoggable(tag, 2);
        boolean zIsLoggable4 = tag.equals("COUI") ? LOG_WARN : Log.isLoggable(tag, 2);
        boolean zIsLoggable5 = tag.equals("COUI") ? LOG_ERROR : Log.isLoggable(tag, 2);
        boolean zIsLoggable6 = tag.equals("COUI") ? LOG_ASSERT : Log.isLoggable(tag, 2);
        if (tag.equals("COUI")) {
            z10 = LOG_SILENT;
        } else {
            z10 = (zIsLoggable || zIsLoggable2 || zIsLoggable3 || zIsLoggable4 || zIsLoggable5 || zIsLoggable6) ? false : true;
        }
        Log.println(7, "COUI", p.I("\n            Log status for tag: " + tag + "\n            VERBOSE: " + zIsLoggable + "\n            DEBUG: " + zIsLoggable2 + "\n            INFO: " + zIsLoggable3 + "\n            WARN: " + zIsLoggable4 + "\n            ERROR: " + zIsLoggable5 + "\n            ASSERT: " + zIsLoggable6 + "\n            SILENT: " + z10 + "\n            "));
    }
}
