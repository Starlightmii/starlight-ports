package com.heytap.mcssdk.utils;

import android.os.Binder;
import android.os.UserHandle;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f5106a = "PushService";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f5107b = 100000;

    public static int a() {
        try {
            UserHandle callingUserHandle = Binder.getCallingUserHandle();
            Method declaredMethod = callingUserHandle.getClass().getDeclaredMethod("getIdentifier", null);
            declaredMethod.setAccessible(true);
            return ((Integer) declaredMethod.invoke(callingUserHandle, null)).intValue();
        } catch (Exception e10) {
            d.b(f5106a, "get userId exception," + e10);
            return 0;
        }
    }

    public static int a(int i7, int i10) {
        return (i7 % 100000) + (i10 * 100000);
    }
}
