package com.oplus.utrace.sdk;

import android.util.Log;
import com.heytap.log.a;
import com.oplus.utrace.utils.Logs;
import com.oplus.utrace.utils.UtilsKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class ULog {
    public static final ULog INSTANCE = new ULog();
    private static volatile IULogger mLogger;

    private ULog() {
    }

    @JvmStatic
    public static final int d(String str, String str2) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            Log.d(str3, sbO.toString());
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        if (iULogger != null) {
            iULogger.d(str, message);
        }
        return Log.d(str, message);
    }

    @JvmStatic
    public static final int e(String str, String str2) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.e(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.e(str, message);
            }
            return Log.e(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    private static final String formatMessage(String str) {
        return UtilsKt.transformLogMessage$default(str, false, 2, null);
    }

    @JvmStatic
    public static final int i(String str, String str2) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.i(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.i(str, message);
            }
            return Log.i(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int println(int i, int i2, String str, String str2) {
        return println(i2, str, str2);
    }

    private final int processLog(String str, String str2, boolean z, Function3<? super IULogger, ? super String, ? super String, Integer> function3, Function2<? super String, ? super String, Integer> function2) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            function2.invoke(str3, sbO.toString());
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        return !z ? function2.invoke(str, message).intValue() : iULogger != null ? function3.invoke(iULogger, str, message).intValue() : 0;
    }

    @JvmStatic
    public static final void releaseLogger$utrace_sdk_log_logRelease() {
        IULogger iULogger = mLogger;
        mLogger = null;
        if (iULogger != null) {
            iULogger.release();
        }
    }

    @JvmStatic
    public static final int v(String str, String str2) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.v(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.v(str, message);
            }
            return Log.v(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int w(String str, Throwable th) {
        Object objA;
        String strValueOf = th != null ? String.valueOf(th) : null;
        if (strValueOf == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(strValueOf)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str2 = str == null ? "" : str;
            thA.getMessage();
            Log.w(str2, th);
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(strValueOf);
        IULogger iULogger = mLogger;
        if (iULogger != null) {
            iULogger.w(str, message, th);
        }
        return Log.w(str, th);
    }

    public final IULogger getMLogger$utrace_sdk_log_logRelease() {
        return mLogger;
    }

    public final void setMLogger$utrace_sdk_log_logRelease(IULogger iULogger) {
        mLogger = iULogger;
    }

    @JvmStatic
    public static final int println(int i, String str, String str2) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.println(i, str3, Logs.INSTANCE.appendWhenDebug(sbO.toString(), mLogger != null, i >= 4));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.println(i, str, message);
            }
            return Log.println(i, str, Logs.INSTANCE.appendWhenDebug(message, mLogger != null, i >= 4));
        }
        return 0;
    }

    @JvmStatic
    public static final int w(String str, Throwable th, boolean z) {
        Object objA;
        String strValueOf = th != null ? String.valueOf(th) : null;
        if (strValueOf == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(strValueOf)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str2 = str == null ? "" : str;
            thA.getMessage();
            Log.w(str2, th);
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(strValueOf);
        IULogger iULogger = mLogger;
        return !z ? Log.w(str, th) : iULogger != null ? iULogger.w(str, message, th) : 0;
    }

    @JvmStatic
    public static final int d(String str, String str2, boolean z) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            Log.d(str3, sbO.toString());
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        return !z ? Log.d(str, message) : iULogger != null ? iULogger.d(str, message) : 0;
    }

    @JvmStatic
    public static final int e(String str, String str2, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.e(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iE = iULogger != null ? iULogger.e(str, message) : 0;
            if (z) {
                return iE;
            }
            return Log.e(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int i(String str, String str2, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.i(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int i = iULogger != null ? iULogger.i(str, message) : 0;
            if (z) {
                return i;
            }
            return Log.i(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int v(String str, String str2, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.v(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iV = iULogger != null ? iULogger.v(str, message) : 0;
            if (z) {
                return iV;
            }
            return Log.v(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int println(int i, String str, String str2, boolean z) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            Log.println(i, str3, sbO.toString());
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        return !z ? Log.println(i, str, message) : iULogger != null ? iULogger.println(i, str, message) : 0;
    }

    @JvmStatic
    public static final int w(String str, String str2) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.w(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.w(str, message);
            }
            return Log.w(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int d(String str, String str2, Throwable th) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            Log.d(str3, sbO.toString(), th);
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        if (iULogger != null) {
            iULogger.d(str, message, th);
        }
        return Log.d(str, message, th);
    }

    @JvmStatic
    public static final int e(String str, String str2, Throwable th) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.e(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.e(str, message, th);
            }
            return Log.e(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int i(String str, String str2, Throwable th) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.i(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.i(str, message, th);
            }
            return Log.i(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int v(String str, String str2, Throwable th) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.v(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.v(str, message, th);
            }
            return Log.v(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int w(String str, String str2, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th) {
                objA = b.a(th);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.w(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null));
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iW = iULogger != null ? iULogger.w(str, message) : 0;
            if (z) {
                return iW;
            }
            return Log.w(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null));
        }
        return 0;
    }

    @JvmStatic
    public static final int d(String str, String str2, Throwable th, boolean z) {
        Object objA;
        if (str2 == null) {
            return 0;
        }
        try {
            if (StringsKt.isBlank(str2)) {
                return 0;
            }
            objA = Unit.a;
        } catch (Throwable th2) {
            objA = b.a(th2);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            String str3 = str == null ? "" : str;
            StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
            sbO.append(thA.getMessage());
            Log.d(str3, sbO.toString(), th);
        }
        if (str == null) {
            str = "";
        }
        String message = formatMessage(str2);
        IULogger iULogger = mLogger;
        return !z ? Log.d(str, message, th) : iULogger != null ? iULogger.d(str, message, th) : 0;
    }

    @JvmStatic
    public static final int e(String str, String str2, Throwable th, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.e(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iE = iULogger != null ? iULogger.e(str, message, th) : 0;
            if (z) {
                return iE;
            }
            return Log.e(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int i(String str, String str2, Throwable th, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.i(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int i = iULogger != null ? iULogger.i(str, message, th) : 0;
            if (z) {
                return i;
            }
            return Log.i(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int v(String str, String str2, Throwable th, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.v(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iV = iULogger != null ? iULogger.v(str, message, th) : 0;
            if (z) {
                return iV;
            }
            return Log.v(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int w(String str, String str2, Throwable th) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.w(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            if (iULogger != null) {
                iULogger.w(str, message, th);
            }
            return Log.w(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }

    @JvmStatic
    public static final int w(String str, String str2, Throwable th, boolean z) {
        Object objA;
        if (str2 != null) {
            try {
                if (!StringsKt.isBlank(str2)) {
                    objA = Unit.a;
                }
            } catch (Throwable th2) {
                objA = b.a(th2);
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                String str3 = str == null ? "" : str;
                StringBuilder sbO = a.o("processLog message = ", str2, ", onFailure error:");
                sbO.append(thA.getMessage());
                Log.w(str3, Logs.appendWhenDebug$default(Logs.INSTANCE, sbO.toString(), mLogger != null, false, 4, null), th);
            }
            if (str == null) {
                str = "";
            }
            String message = formatMessage(str2);
            IULogger iULogger = mLogger;
            int iW = iULogger != null ? iULogger.w(str, message, th) : 0;
            if (z) {
                return iW;
            }
            return Log.w(str, Logs.appendWhenDebug$default(Logs.INSTANCE, message, mLogger != null, false, 4, null), th);
        }
        return 0;
    }
}
