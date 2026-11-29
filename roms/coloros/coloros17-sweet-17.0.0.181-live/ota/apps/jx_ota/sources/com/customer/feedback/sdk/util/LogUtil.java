package com.customer.feedback.sdk.util;

import android.util.Log;
import androidx.view.e;
import com.customer.feedback.sdk.feedbacka;
import e9.a;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.v;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0011\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0013\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0014\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0012J!\u0010\u0015\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0012J!\u0010\u000e\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u0012J+\u0010\u000e\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u000e\u0010\u0017R\u0014\u0010\u0018\u001a\u00020\u000b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001a\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lcom/customer/feedback/sdk/util/LogUtil;", "", "<init>", "()V", "", "isDebugMode", "Lkotlin/n;", "setIsDebugMode", "(Z)V", "checkDebug", "()Z", "", "tag", "", "e", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "debugInfo", "v", "(Ljava/lang/String;Ljava/lang/String;)V", "d", "i", "w", "Ljava/lang/Exception;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V", "TAG", "Ljava/lang/String;", "special", "SEPRATEOR", "Z", "setDebugMode", "Feedback_sdkRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class LogUtil {
    public static final LogUtil INSTANCE = new LogUtil();
    private static final String SEPRATEOR = "->";
    public static final String TAG = "feedbackSDK";
    private static boolean isDebugMode;
    private static final String special;

    static {
        CopyOnWriteArrayList copyOnWriteArrayList = feedbacka.f4906feedbackf;
        special = "feedbackSDK17.10.0";
        isDebugMode = checkDebug();
    }

    private LogUtil() {
    }

    private static final boolean checkDebug() {
        return v.O(a.n("persist.sys.assert.panic", "false"), "true") || v.O(a.n("persist.sys.assert.enable", "false"), "true");
    }

    public static final void d(String tag, String debugInfo) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.d(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public static final void e(String tag, Throwable e3) {
        j.g(e3, "e");
        if (isDebugMode) {
            Log.e(tag, special + SEPRATEOR + e3);
        }
    }

    public static final void i(String tag, String debugInfo) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.i(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public static final void setIsDebugMode(boolean isDebugMode2) {
        isDebugMode = isDebugMode2;
    }

    public static final void v(String tag, String debugInfo) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.v(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public static final void w(String tag, String debugInfo) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.w(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public final boolean isDebugMode() {
        return isDebugMode;
    }

    public final void setDebugMode(boolean z10) {
        isDebugMode = z10;
    }

    public static final void e(String tag, String debugInfo) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.e(tag, special + SEPRATEOR + debugInfo);
        }
    }

    public static final void e(String tag, String debugInfo, Exception e3) {
        j.g(debugInfo, "debugInfo");
        if (isDebugMode) {
            Log.e(tag, e.q(new StringBuilder(), special, SEPRATEOR, debugInfo), e3);
        }
    }
}
