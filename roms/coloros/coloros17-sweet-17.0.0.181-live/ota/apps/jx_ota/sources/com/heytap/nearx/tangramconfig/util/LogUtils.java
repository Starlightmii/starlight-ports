package com.heytap.nearx.tangramconfig.util;

import com.heytap.common.Logger;
import com.heytap.nearx.tangramconfig.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ=\u0010\u0010\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001¢\u0006\u0004\b\u0010\u0010\u0011J=\u0010\u0012\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0011J=\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0011J=\u0010\u0014\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0011J=\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\u000e\"\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/heytap/nearx/tangramconfig/util/LogUtils;", "", "<init>", "()V", "Lcom/heytap/common/Logger;", "logger", "Lkotlin/n;", "attach", "(Lcom/heytap/common/Logger;)V", "", "tag", "format", "", "throwable", "", "obj", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V", "e", "i", "v", "w", "Lcom/heytap/common/Logger;", BuildConfig.LIBRARY_PACKAGE_NAME}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class LogUtils {
    public static final LogUtils INSTANCE = new LogUtils();
    private static Logger logger;

    private LogUtils() {
    }

    public static /* synthetic */ void d$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        logUtils.d(str, str2, th, objArr);
    }

    public static /* synthetic */ void e$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        logUtils.e(str, str2, th, objArr);
    }

    public static /* synthetic */ void i$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        logUtils.i(str, str2, th, objArr);
    }

    public static /* synthetic */ void v$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        logUtils.v(str, str2, th, objArr);
    }

    public static /* synthetic */ void w$default(LogUtils logUtils, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        logUtils.w(str, str2, th, objArr);
    }

    public final void attach(Logger logger2) {
        j.g(logger2, "logger");
        logger = logger2;
    }

    public final void d(String tag, String format, Throwable throwable, Object... obj) {
        j.g(tag, "tag");
        j.g(format, "format");
        j.g(obj, "obj");
        Logger logger2 = logger;
        if (logger2 != null) {
            logger2.d(tag, format, throwable, obj);
        }
    }

    public final void e(String tag, String format, Throwable throwable, Object... obj) {
        j.g(tag, "tag");
        j.g(format, "format");
        j.g(obj, "obj");
        Logger logger2 = logger;
        if (logger2 != null) {
            logger2.e(tag, format, throwable, obj);
        }
    }

    public final void i(String tag, String format, Throwable throwable, Object... obj) {
        j.g(tag, "tag");
        j.g(format, "format");
        j.g(obj, "obj");
        Logger logger2 = logger;
        if (logger2 != null) {
            logger2.i(tag, format, throwable, obj);
        }
    }

    public final void v(String tag, String format, Throwable throwable, Object... obj) {
        j.g(tag, "tag");
        j.g(format, "format");
        j.g(obj, "obj");
        Logger logger2 = logger;
        if (logger2 != null) {
            logger2.v(tag, format, throwable, obj);
        }
    }

    public final void w(String tag, String format, Throwable throwable, Object... obj) {
        j.g(tag, "tag");
        j.g(format, "format");
        j.g(obj, "obj");
        Logger logger2 = logger;
        if (logger2 != null) {
            logger2.w(tag, format, throwable, obj);
        }
    }
}
