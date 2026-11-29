package com.oplus.channel.server.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.Settings;
import android.util.Log;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class LogUtil {
    private static final String KEY_DEBUG_SWITCHER = "log_switch_type";
    private static final String ON = "1";
    private static final String PARAM_LOG_SWITCH_STATUS = "log_switch_status";
    private static final String TAG = "ChannelServerLogUtil";
    private static ContentObserver debugSwitchObserver;
    private static boolean debuggable;
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String HEAD = "Channel.Server[1000038]";
    private static String head = HEAD;
    private static final Uri logSwitchStatusUri = Uri.parse("content://com.oplus.pantanal.ums.decision/log_switch_status");
    private static LogInterface logInterface = new LogInterface() { // from class: com.oplus.channel.server.utils.LogUtil.1
        @Override // com.oplus.channel.server.utils.LogInterface
        public void d(String str, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.d(Intrinsics.stringPlus(LogUtil.head, str), msg);
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void e(String str, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.e(Intrinsics.stringPlus(LogUtil.head, str), msg);
            } else {
                Log.e(Intrinsics.stringPlus(LogUtil.head, str), msg);
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void i(String str, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.i(Intrinsics.stringPlus(LogUtil.head, str), msg);
            } else {
                Log.i(Intrinsics.stringPlus(LogUtil.head, str), msg);
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void v(String str, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.v(Intrinsics.stringPlus(LogUtil.head, str), msg);
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void w(String str, String msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.w(Intrinsics.stringPlus(LogUtil.head, str), msg);
            } else {
                Log.w(Intrinsics.stringPlus(LogUtil.head, str), msg);
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void d(String str, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.d(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage())));
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void v(String str, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (LogUtil.debuggable) {
                Log.v(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage())));
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void e(String str, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            String strStringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
            if (LogUtil.debuggable) {
                Log.e(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            } else {
                Log.e(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void i(String str, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            String strStringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
            if (LogUtil.debuggable) {
                Log.i(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            } else {
                Log.i(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            }
        }

        @Override // com.oplus.channel.server.utils.LogInterface
        public void w(String str, String msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            String strStringPlus = Intrinsics.stringPlus(" exception:", th == null ? "" : th.getMessage());
            if (LogUtil.debuggable) {
                Log.w(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            } else {
                Log.w(Intrinsics.stringPlus(LogUtil.head, str), Intrinsics.stringPlus(msg, strStringPlus));
            }
        }
    };

    private LogUtil() {
    }

    @JvmStatic
    public static final void d(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.d(str, msg);
    }

    @JvmStatic
    public static final void dynamicUpdateDebugSwitch(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = Settings.System.getInt(context.getContentResolver(), "log_switch_type", 0) == 1;
        debuggable = z;
        if (uri == null) {
            return;
        }
        debuggable = z || Intrinsics.areEqual(uri.getQueryParameter(PARAM_LOG_SWITCH_STATUS), "1");
    }

    @JvmStatic
    public static final void e(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.e(str, msg);
    }

    @JvmStatic
    public static final void i(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.i(str, msg);
    }

    @JvmStatic
    public static final void registerDebugContentObserver(final Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Uri uriFor = Settings.System.getUriFor("log_switch_type");
            dynamicUpdateDebugSwitch(context, uriFor);
            debugSwitchObserver = new ContentObserver() { // from class: com.oplus.channel.server.utils.LogUtil$registerDebugContentObserver$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(null);
                }

                @Override // android.database.ContentObserver
                public void onChange(boolean z, Uri uri) {
                    onChange(z);
                    LogUtil.dynamicUpdateDebugSwitch(context, uri);
                    LogUtil.d("ChannelServerLogUtil", Intrinsics.stringPlus("onChange: debuggable = ", Boolean.valueOf(LogUtil.debuggable)));
                }
            };
            String pkg = context.getPackageName();
            StringBuilder sb = new StringBuilder(HEAD);
            Intrinsics.checkNotNullExpressionValue(pkg, "pkg");
            String strSubstring = pkg.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) pkg, ".", 0, false, 6, (Object) null), pkg.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(strSubstring);
            sb.append('.');
            head = sb.toString();
            ContentObserver contentObserver = debugSwitchObserver;
            if (contentObserver == null) {
                objA = null;
            } else {
                context.getContentResolver().registerContentObserver(logSwitchStatusUri, false, contentObserver);
                context.getContentResolver().registerContentObserver(uriFor, false, contentObserver);
                objA = Unit.a;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            e(TAG, "registerContentObserver error", thA);
        }
    }

    @JvmStatic
    public static final void unRegisterDebugContentObserver(Context context) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        i(TAG, Intrinsics.stringPlus("unRegisterDebugContentObserver = ", debugSwitchObserver));
        try {
            ContentObserver contentObserver = debugSwitchObserver;
            if (contentObserver == null) {
                objA = null;
            } else {
                context.getContentResolver().unregisterContentObserver(contentObserver);
                objA = Unit.a;
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            e(TAG, "unRegisterDebugContentObserver error", thA);
        }
    }

    @JvmStatic
    public static final void v(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.v(str, msg);
    }

    @JvmStatic
    public static final void w(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.w(str, msg);
    }

    @JvmStatic
    public static final void d(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.d(str, msg, th);
    }

    @JvmStatic
    public static final void e(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.e(str, msg, th);
    }

    @JvmStatic
    public static final void i(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.i(str, msg, th);
    }

    @JvmStatic
    public static final void v(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.v(str, msg, th);
    }

    @JvmStatic
    public static final void w(String str, String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        logInterface.w(str, msg, th);
    }
}
