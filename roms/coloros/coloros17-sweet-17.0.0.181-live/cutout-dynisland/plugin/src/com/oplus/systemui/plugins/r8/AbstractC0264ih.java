package com.oplus.systemui.plugins.r8;

import android.content.Context;
import com.oplus.os.OplusBuild;
import com.oplus.pantanal.log.common.ILog;
import kotlin.Result;

/* JADX INFO: renamed from: com.oplus.systemui.plugins.r8.ih, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0264ih {
    public static volatile Boolean a;

    public static final boolean a(boolean z) {
        Object objA;
        try {
            boolean z2 = OplusBuild.VERSION.SDK_VERSION >= 30;
            if (z) {
                ILog.DefaultImpls.d$default(Oh.b, "OSUtils", "checkIsAboveOSVersion14, above T, result=" + z2, false, null, false, 0, false, null, 252, null);
            }
            objA = Boolean.valueOf(z2);
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "OSUtils", com.heytap.log.a.B("checkIsAboveOSVersion14 error, return false, msg:", thA.getMessage()), false, null, false, 0, false, null, 252, null);
        }
        Boolean bool = Boolean.FALSE;
        if (objA instanceof Result.Failure) {
            objA = bool;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static final boolean b(Context context) {
        if (context == null) {
            return false;
        }
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        a = Boolean.valueOf(context.getPackageManager().hasSystemFeature("oplus.software.support_gp.product_light"));
        ILog.DefaultImpls.d$default(Oh.b, "OSUtils", "isLightLowVersion = " + a, false, null, false, 0, false, null, 252, null);
        Boolean bool2 = a;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }
}
