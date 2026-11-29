package com.oplus.utrace.utils;

import android.content.Context;
import android.util.Log;
import com.heytap.log.a;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class Logs {
    private static final String LOG_SUFFIX_NON = "_U_NON";
    private static final String LOG_SUFFIX_NULL = "_U_NULL";
    private static ILogger logger;
    public static final Logs INSTANCE = new Logs();
    private static boolean debuggable = CommonUtils.forcedValue(0, false);
    private static final ThreadLocal<Boolean> reentry = new ThreadLocal<>();

    private Logs() {
    }

    public static /* synthetic */ String appendWhenDebug$default(Logs logs, String str, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z2 = true;
        }
        return logs.appendWhenDebug(str, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    private final void processLog(String str, Function1<? super String, Unit> function1) {
        String strTransformLogMessage;
        ThreadLocal<Boolean> threadLocal = reentry;
        Boolean bool = threadLocal.get();
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return;
        }
        threadLocal.set(bool2);
        if (str != null) {
            try {
                strTransformLogMessage = UtilsKt.transformLogMessage(str, true);
                if (strTransformLogMessage == null) {
                    strTransformLogMessage = "";
                }
                function1.invoke(strTransformLogMessage);
                Unit unit = Unit.a;
            } catch (Throwable th) {
                b.a(th);
            }
        } else {
            strTransformLogMessage = "";
            function1.invoke(strTransformLogMessage);
            Unit unit2 = Unit.a;
        }
        reentry.remove();
    }

    public final String appendWhenDebug(String message, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (debuggable && z2) {
            return z ? a.f(message, " _U_NON") : a.f(message, " _U_NULL");
        }
        return message;
    }

    public final void d(final String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (debuggable) {
            processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.d.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Log.d(tag, it);
                    ILogger logger2 = Logs.INSTANCE.getLogger();
                    if (logger2 != null) {
                        logger2.d(tag, it);
                    }
                }
            });
        }
    }

    public final void e(final String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.e.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.e(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null));
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.e(tag, it);
                }
            }
        });
    }

    public final boolean getDebuggable() {
        return debuggable;
    }

    public final ILogger getLogger() {
        return logger;
    }

    public final void i(final String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.i.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.i(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null));
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.i(tag, it);
                }
            }
        });
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void println(final int i, final String str, String str2) {
        if (debuggable || i >= 4) {
            processLog(str2, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.println.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                    invoke2(str3);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    int i2 = i;
                    String str3 = str;
                    Logs logs = Logs.INSTANCE;
                    Log.println(i2, str3, logs.appendWhenDebug(it, logs.getLogger() != null, i >= 4));
                    ILogger logger2 = logs.getLogger();
                    if (logger2 != null) {
                        logger2.println(i, str, it);
                    }
                }
            });
        }
    }

    public final void setDebuggable(boolean z) {
        debuggable = z;
    }

    public final void setLogger(ILogger iLogger) {
        logger = iLogger;
    }

    public final void w(final String tag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.w.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.w(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null));
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.w(tag, it);
                }
            }
        });
    }

    public final void e(final String tag, String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.e.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.e(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null), th);
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.e(tag, it, th);
                }
            }
        });
    }

    public final void i(final String tag, String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.i.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.i(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null), th);
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.i(tag, it, th);
                }
            }
        });
    }

    public final void w(final String tag, String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.w.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                invoke2(str2);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = tag;
                Logs logs = Logs.INSTANCE;
                Log.w(str2, Logs.appendWhenDebug$default(logs, it, logs.getLogger() != null, false, 4, null), th);
                ILogger logger2 = logs.getLogger();
                if (logger2 != null) {
                    logger2.w(tag, it, th);
                }
            }
        });
    }

    public final void d(final String tag, String str, final Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (debuggable) {
            processLog(str, new Function1<String, Unit>() { // from class: com.oplus.utrace.utils.Logs.d.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str2) {
                    invoke2(str2);
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    Log.d(tag, it, th);
                    ILogger logger2 = Logs.INSTANCE.getLogger();
                    if (logger2 != null) {
                        logger2.d(tag, it, th);
                    }
                }
            });
        }
    }
}
