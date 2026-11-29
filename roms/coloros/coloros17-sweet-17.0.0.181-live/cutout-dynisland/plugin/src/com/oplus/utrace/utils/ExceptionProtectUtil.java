package com.oplus.utrace.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import kotlin.Result;
import kotlin.b;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ExceptionProtectUtil {
    public static final ExceptionProtectUtil INSTANCE = new ExceptionProtectUtil();
    private static final long QUERY_INTERVAL = 60000;
    private static boolean isTesting;
    private static Context mContext;
    private static volatile long queryTime;
    private static volatile boolean userExperienceProgram;

    private ExceptionProtectUtil() {
    }

    @JvmStatic
    public static final boolean checkUserSwitch() {
        return userExperienceProgram() || isTesting;
    }

    public static /* synthetic */ void isTesting$annotations() {
    }

    @JvmStatic
    private static final boolean isUserExperienceToggleOn() {
        Object objA;
        ContentResolver contentResolver;
        try {
            Context context = mContext;
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                objA = null;
            } else {
                Intrinsics.checkNotNullExpressionValue(contentResolver, "contentResolver");
                objA = Integer.valueOf(Settings.System.getInt(contentResolver, "oplus_customize_cta_user_experience"));
            }
        } catch (Throwable th) {
            objA = b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            Logs.INSTANCE.w("UTrace.Lib.ProtectUtil", "isUserExperienceToggleOn Exception: " + thA.getMessage(), thA);
        }
        Integer num = (Integer) (objA instanceof Result.Failure ? null : objA);
        Logs.INSTANCE.d("UTrace.Lib.ProtectUtil", "isUserExperienceToggleOn result=" + num);
        return num != null && num.intValue() == 1;
    }

    @JvmStatic
    public static final void setContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        mContext = context;
    }

    @JvmStatic
    private static final boolean userExperienceProgram() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - queryTime > 60000) {
            userExperienceProgram = isUserExperienceToggleOn();
            Logs.INSTANCE.i("UTrace.Lib.ProtectUtil", "userExperienceProgram: " + userExperienceProgram);
            queryTime = jCurrentTimeMillis;
        }
        return userExperienceProgram;
    }

    public final boolean isTesting() {
        return isTesting;
    }

    public final void setTesting(boolean z) {
        isTesting = z;
    }
}
