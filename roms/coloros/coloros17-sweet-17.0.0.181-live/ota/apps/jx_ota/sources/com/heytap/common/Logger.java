package com.heytap.common;

import android.util.Log;
import androidx.view.e;
import com.heytap.backup.sdk.common.utils.Constants;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 $2\u00020\u0001:\u0002$%B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\u00042\u0012\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0016\u0010\u0010\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J?\u0010\u001b\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ?\u0010\u001d\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001¢\u0006\u0004\b\u001d\u0010\u001cJ?\u0010\u001e\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001¢\u0006\u0004\b\u001e\u0010\u001cJ?\u0010\u001f\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001¢\u0006\u0004\b\u001f\u0010\u001cJ?\u0010 \u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00112\u0014\b\u0002\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\f\"\u00020\u0001¢\u0006\u0004\b \u0010\u001cR\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#¨\u0006&"}, d2 = {"Lcom/heytap/common/Logger;", "", "Lcom/heytap/common/LogLevel;", "logLevel", "", "tagPrefix", "<init>", "(Lcom/heytap/common/LogLevel;Ljava/lang/String;)V", "tag", "mixTag", "(Ljava/lang/String;)Ljava/lang/String;", "format", "", "objs", "formatLog", "(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;", Constants.MessagerConstants.ARGS_KEY, "", "getThrowableToLog", "([Ljava/lang/Object;)Ljava/lang/Throwable;", "Lcom/heytap/common/Logger$ILogHook;", "logHook", "Lkotlin/n;", "setLogHook", "(Lcom/heytap/common/Logger$ILogHook;)V", "throwable", "obj", "v", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)V", "d", "i", "w", "e", "Lcom/heytap/common/Logger$ILogHook;", "Lcom/heytap/common/LogLevel;", "Ljava/lang/String;", "Companion", "ILogHook", "lib_utils_release"}, k = 1, mv = {1, 4, 0})
public final class Logger {
    private static final String TAG_HEYTAP = "TapHttp";
    private ILogHook logHook;
    private LogLevel logLevel;
    private final String tagPrefix;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J?\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H&¢\u0006\u0002\u0010\u000bJ?\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H&¢\u0006\u0002\u0010\u000bJ?\u0010\r\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H&¢\u0006\u0002\u0010\u000bJ?\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H&¢\u0006\u0002\u0010\u000bJ?\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\t\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010\n\"\u00020\u0001H&¢\u0006\u0002\u0010\u000b¨\u0006\u0010"}, d2 = {"Lcom/heytap/common/Logger$ILogHook;", "", "d", "", "tag", "", "format", "error", "", "obj", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;[Ljava/lang/Object;)Z", "e", "i", "v", "w", "lib_utils_release"}, k = 1, mv = {1, 1, 15})
    public interface ILogHook {

        @Metadata(bv = {1, 0, 3}, k = 3, mv = {1, 1, 15})
        public static final class DefaultImpls {
            public static /* synthetic */ boolean d$default(ILogHook iLogHook, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: d");
                }
                if ((i9 & 4) != 0) {
                    th = null;
                }
                if ((i9 & 8) != 0) {
                    objArr = new Object[0];
                }
                return iLogHook.d(str, str2, th, objArr);
            }

            public static /* synthetic */ boolean e$default(ILogHook iLogHook, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: e");
                }
                if ((i9 & 4) != 0) {
                    th = null;
                }
                if ((i9 & 8) != 0) {
                    objArr = new Object[0];
                }
                return iLogHook.e(str, str2, th, objArr);
            }

            public static /* synthetic */ boolean i$default(ILogHook iLogHook, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: i");
                }
                if ((i9 & 4) != 0) {
                    th = null;
                }
                if ((i9 & 8) != 0) {
                    objArr = new Object[0];
                }
                return iLogHook.i(str, str2, th, objArr);
            }

            public static /* synthetic */ boolean v$default(ILogHook iLogHook, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: v");
                }
                if ((i9 & 4) != 0) {
                    th = null;
                }
                if ((i9 & 8) != 0) {
                    objArr = new Object[0];
                }
                return iLogHook.v(str, str2, th, objArr);
            }

            public static /* synthetic */ boolean w$default(ILogHook iLogHook, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: w");
                }
                if ((i9 & 4) != 0) {
                    th = null;
                }
                if ((i9 & 8) != 0) {
                    objArr = new Object[0];
                }
                return iLogHook.w(str, str2, th, objArr);
            }
        }

        boolean d(String tag, String format, Throwable error, Object... obj);

        boolean e(String tag, String format, Throwable error, Object... obj);

        boolean i(String tag, String format, Throwable error, Object... obj);

        boolean v(String tag, String format, Throwable error, Object... obj);

        boolean w(String tag, String format, Throwable error, Object... obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Logger() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void d$default(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        if ((i9 & 8) != 0) {
            objArr = new Object[0];
        }
        logger.d(str, str2, th, objArr);
    }

    public static /* synthetic */ void e$default(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        if ((i9 & 8) != 0) {
            objArr = new Object[0];
        }
        logger.e(str, str2, th, objArr);
    }

    private final String formatLog(String format, Object... objs) {
        Throwable throwableToLog = getThrowableToLog(Arrays.copyOf(objs, objs.length));
        if (throwableToLog != null) {
            objs = Arrays.copyOf(objs, objs.length - 1);
            j.c(objs, "Arrays.copyOf(obj, obj.size - 1)");
        }
        if (objs.length != 0 && format != null) {
            try {
                Locale locale = Locale.US;
                j.c(locale, "Locale.US");
                Object[] objArrCopyOf = Arrays.copyOf(objs, objs.length);
                format = String.format(locale, format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            } catch (Throwable unused) {
                format = "";
            }
        }
        String str = format != null ? format : "";
        if (throwableToLog == null) {
            return str;
        }
        StringBuilder sbU = e.u(str, "  ");
        sbU.append(Log.getStackTraceString(throwableToLog));
        return sbU.toString();
    }

    private final Throwable getThrowableToLog(Object... args) {
        if (args == null || args.length == 0) {
            return null;
        }
        Object obj = args[args.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public static /* synthetic */ void i$default(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        if ((i9 & 8) != 0) {
            objArr = new Object[0];
        }
        logger.i(str, str2, th, objArr);
    }

    private final String mixTag(String tag) {
        if (tag == null || tag.length() == 0) {
            return this.tagPrefix;
        }
        return this.tagPrefix + '.' + tag;
    }

    public static /* synthetic */ void v$default(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        if ((i9 & 8) != 0) {
            objArr = new Object[0];
        }
        logger.v(str, str2, th, objArr);
    }

    public static /* synthetic */ void w$default(Logger logger, String str, String str2, Throwable th, Object[] objArr, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            th = null;
        }
        if ((i9 & 8) != 0) {
            objArr = new Object[0];
        }
        logger.w(str, str2, th, objArr);
    }

    public final void d(String tag, String format, Throwable throwable, Object... obj) {
        j.h(tag, "tag");
        j.h(format, "format");
        j.h(obj, "obj");
        if (this.logLevel.compareTo(LogLevel.LEVEL_DEBUG) > 0) {
            return;
        }
        ILogHook iLogHook = this.logHook;
        Boolean boolValueOf = iLogHook != null ? Boolean.valueOf(iLogHook.d(mixTag(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
        if (boolValueOf == null || boolValueOf.equals(Boolean.FALSE)) {
            Log.d(mixTag(tag), formatLog(format, Arrays.copyOf(obj, obj.length)), throwable);
        }
    }

    public final void e(String tag, String format, Throwable throwable, Object... obj) {
        j.h(tag, "tag");
        j.h(format, "format");
        j.h(obj, "obj");
        if (this.logLevel.compareTo(LogLevel.LEVEL_ERROR) > 0) {
            return;
        }
        ILogHook iLogHook = this.logHook;
        Boolean boolValueOf = iLogHook != null ? Boolean.valueOf(iLogHook.e(mixTag(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
        if (boolValueOf == null || boolValueOf.equals(Boolean.FALSE)) {
            Log.e(mixTag(tag), formatLog(format, Arrays.copyOf(obj, obj.length)), throwable);
        }
    }

    public final void i(String tag, String format, Throwable throwable, Object... obj) {
        j.h(tag, "tag");
        j.h(format, "format");
        j.h(obj, "obj");
        if (this.logLevel.compareTo(LogLevel.LEVEL_INFO) > 0) {
            return;
        }
        ILogHook iLogHook = this.logHook;
        Boolean boolValueOf = iLogHook != null ? Boolean.valueOf(iLogHook.i(mixTag(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
        if (boolValueOf == null || boolValueOf.equals(Boolean.FALSE)) {
            Log.i(mixTag(tag), formatLog(format, Arrays.copyOf(obj, obj.length)), throwable);
        }
    }

    public final void setLogHook(ILogHook logHook) {
        j.h(logHook, "logHook");
        this.logHook = logHook;
    }

    public final void v(String tag, String format, Throwable throwable, Object... obj) {
        j.h(tag, "tag");
        j.h(format, "format");
        j.h(obj, "obj");
        if (this.logLevel.compareTo(LogLevel.LEVEL_VERBOSE) > 0) {
            return;
        }
        ILogHook iLogHook = this.logHook;
        Boolean boolValueOf = iLogHook != null ? Boolean.valueOf(iLogHook.v(mixTag(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
        if (boolValueOf == null || boolValueOf.equals(Boolean.FALSE)) {
            Log.v(mixTag(tag), formatLog(format, Arrays.copyOf(obj, obj.length)), throwable);
        }
    }

    public final void w(String tag, String format, Throwable throwable, Object... obj) {
        j.h(tag, "tag");
        j.h(format, "format");
        j.h(obj, "obj");
        if (this.logLevel.compareTo(LogLevel.LEVEL_WARNING) > 0) {
            return;
        }
        ILogHook iLogHook = this.logHook;
        Boolean boolValueOf = iLogHook != null ? Boolean.valueOf(iLogHook.w(mixTag(tag), format, throwable, Arrays.copyOf(obj, obj.length))) : null;
        if (boolValueOf == null || boolValueOf.equals(Boolean.FALSE)) {
            Log.w(mixTag(tag), formatLog(format, Arrays.copyOf(obj, obj.length)), throwable);
        }
    }

    public Logger(LogLevel logLevel, String tagPrefix) {
        j.h(logLevel, "logLevel");
        j.h(tagPrefix, "tagPrefix");
        this.logLevel = logLevel;
        this.tagPrefix = tagPrefix;
    }

    public /* synthetic */ Logger(LogLevel logLevel, String str, int i9, f fVar) {
        this((i9 & 1) != 0 ? LogLevel.LEVEL_WARNING : logLevel, (i9 & 2) != 0 ? TAG_HEYTAP : str);
    }
}
