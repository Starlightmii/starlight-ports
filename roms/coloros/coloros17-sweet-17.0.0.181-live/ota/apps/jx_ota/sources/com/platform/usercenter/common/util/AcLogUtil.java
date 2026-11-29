package com.platform.usercenter.common.util;

import android.util.Log;
import androidx.annotation.Keep;
import com.platform.usercenter.ac.env.AccountUrlProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u0003\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u001f\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001b\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u001c\u0010\u0019J'\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001dH\u0007¢\u0006\u0004\b\u001c\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b \u0010\u0019J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0007¢\u0006\u0004\b!\u0010\u0019R\u0014\u0010\"\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b$\u0010#R\u0014\u0010%\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b%\u0010#R\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010&R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0016\u0010'\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/platform/usercenter/common/util/AcLogUtil;", "", "<init>", "()V", "", "module", "Lkotlin/n;", "init", "(Ljava/lang/String;)V", "Lcom/platform/usercenter/common/util/IAcLogImpl;", "logImpl", "setLogImpl", "(Lcom/platform/usercenter/common/util/IAcLogImpl;)V", "", "isOpenSysLog", "()Z", "switch", "switchDebug", "(Z)V", "getDebugSwitch", "tag", "getTag", "(Ljava/lang/String;)Ljava/lang/String;", "msg", "d", "(Ljava/lang/String;Ljava/lang/String;)V", "i", "w", "e", "", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "s", "i_ignore", "PREFIX", "Ljava/lang/String;", "PERSIST_SYS_ASSERT_PANIC", "PERSIST_SYS_ASSERT_ENABLE", "Lcom/platform/usercenter/common/util/IAcLogImpl;", "debugSwitch", "Z", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class AcLogUtil {
    private static final String PERSIST_SYS_ASSERT_ENABLE = "persist.sys.assert.enable";
    private static final String PERSIST_SYS_ASSERT_PANIC = "persist.sys.assert.panic";
    private static final String PREFIX = "AC_SDK";
    private static boolean debugSwitch;
    private static IAcLogImpl logImpl;
    public static final AcLogUtil INSTANCE = new AcLogUtil();
    private static String module = "AMS";

    private AcLogUtil() {
    }

    public static final void d(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        if (getDebugSwitch()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.d(tag2, msg);
            } else {
                Log.d(tag2, msg);
            }
        }
    }

    public static final void e(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        if (getDebugSwitch()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.e(tag2, msg);
            } else {
                Log.e(tag2, msg);
            }
        }
    }

    public static final boolean getDebugSwitch() {
        return AccountUrlProvider.isDebug() || debugSwitch || INSTANCE.isOpenSysLog();
    }

    private final String getTag(String tag) {
        return "AC_SDK_" + module + '_' + tag;
    }

    public static final void i(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        if (getDebugSwitch()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.i(tag2, msg);
            } else {
                Log.i(tag2, msg);
            }
        }
    }

    public static final void i_ignore(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        String tag2 = INSTANCE.getTag(tag);
        IAcLogImpl iAcLogImpl = logImpl;
        if (iAcLogImpl != null) {
            iAcLogImpl.i(tag2, msg);
        } else {
            Log.i(tag2, msg);
        }
    }

    public static final void init(String module2) {
        j.g(module2, "module");
        module = module2;
    }

    private final boolean isOpenSysLog() {
        return "true".equalsIgnoreCase(AcSystemPropertyUtils.get(PERSIST_SYS_ASSERT_PANIC, "false")) || "true".equalsIgnoreCase(AcSystemPropertyUtils.get(PERSIST_SYS_ASSERT_ENABLE, "false"));
    }

    public static final void s(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        if (AccountUrlProvider.isDebug()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.i(tag2, msg);
            } else {
                Log.i(tag2, msg);
            }
        }
    }

    public static final void setLogImpl(IAcLogImpl logImpl2) {
        j.g(logImpl2, "logImpl");
        logImpl = logImpl2;
    }

    public static final void switchDebug(boolean z10) {
        debugSwitch = z10;
    }

    public static final void w(String tag, String msg) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        if (getDebugSwitch()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            if (iAcLogImpl != null) {
                iAcLogImpl.w(tag2, msg);
            } else {
                Log.w(tag2, msg);
            }
        }
    }

    public static final void e(String tag, String msg, Throwable t4) {
        j.g(tag, "tag");
        j.g(msg, "msg");
        j.g(t4, "t");
        if (getDebugSwitch()) {
            String tag2 = INSTANCE.getTag(tag);
            IAcLogImpl iAcLogImpl = logImpl;
            String str = msg + '\n' + Log.getStackTraceString(t4);
            if (iAcLogImpl != null) {
                iAcLogImpl.e(tag2, str);
            } else {
                Log.e(tag2, str);
            }
        }
    }
}
