package com.oplus.seedling.sdk;

import com.heytap.log.a;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.H6;
import com.oplus.utrace.sdk.ULog;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class LogUtils {
    private static final String HEAD = "SeedlingSdk.";
    private static String pluginCommitHash;
    private static String pluginVersionName;
    public static final LogUtils INSTANCE = new LogUtils();
    private static boolean isDebuggable = true;
    private static boolean sDebugThread = true;
    private static int sLevel = 2;
    private static String sdkVersionName = "1.3.180";
    private static String sdkCommitHash = "98117b2";

    private LogUtils() {
    }

    @JvmStatic
    private static final String buildLogMsg(String str, boolean z) {
        if (!z) {
            return a.g(str, ",", buildMsgSuffix());
        }
        String name = Thread.currentThread().getName();
        String strBuildMsgSuffix = buildMsgSuffix();
        StringBuilder sbM = AbstractC0517rj.m("(", name, ") ", str, ",");
        sbM.append(strBuildMsgSuffix);
        return sbM.toString();
    }

    public static /* synthetic */ String buildLogMsg$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return buildLogMsg(str, z);
    }

    @JvmStatic
    private static final String buildMsgSuffix() {
        String str = sdkVersionName;
        String str2 = sdkCommitHash;
        String str3 = pluginVersionName;
        String str4 = pluginCommitHash;
        StringBuilder sbM = AbstractC0517rj.m("[sdk:v", str, "-", str2, ",plugin:v");
        sbM.append(str3);
        sbM.append("-");
        sbM.append(str4);
        sbM.append("]");
        return sbM.toString();
    }

    @JvmStatic
    public static final void d(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 3) {
            ULog.d(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final void debug(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (isDebuggable) {
            ULog.d(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final void e(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 6) {
            ULog.e(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final List<String> getSeedlingPluginVersionInfo() {
        return H6.S(pluginCommitHash, pluginVersionName);
    }

    @JvmStatic
    public static final void i(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 4) {
            ULog.i(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final void injectPluginVersionInfo(String str, String str2) {
        pluginVersionName = str;
        pluginCommitHash = str2;
    }

    @JvmStatic
    public static final void v(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 2) {
            ULog.v(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final void w(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 5) {
            ULog.d(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    public final boolean isDebuggable() {
        return isDebuggable;
    }

    public final void setDebuggable(boolean z) {
        isDebuggable = z;
    }

    @JvmStatic
    public static final void d(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 3) {
            ULog.d(a.B(HEAD, tag), buildLogMsg(message, sDebugThread));
        }
    }

    @JvmStatic
    public static final void e(String tag, String message, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        if (sLevel <= 6) {
            ULog.e(a.B(HEAD, tag), buildLogMsg(message, sDebugThread), th);
        }
    }
}
