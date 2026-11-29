package com.pantanal.server.content.utils;

import android.os.Build;
import com.oplus.os.OplusBuild;
import com.oplus.systemui.plugins.r8.InterfaceC0206ge;
import com.oplus.systemui.plugins.r8.Ze;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final InterfaceC0206ge a = kotlin.a.b(new Function0<String>() { // from class: com.pantanal.server.content.utils.OSUtils$brand$2
        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String brand = Build.BRAND;
            if (brand == null || brand.length() == 0) {
                brand = (String) b.a("ro.product.brand.sub", "OPPO");
            }
            Intrinsics.checkNotNullExpressionValue(brand, "brand");
            return brand;
        }
    });
    public static final InterfaceC0206ge b = kotlin.a.b(new Function0<Integer>() { // from class: com.pantanal.server.content.utils.OSUtils$OS_VERSION$2
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int oplusOSVERSION;
            Object objA;
            try {
                oplusOSVERSION = OplusBuild.getOplusOSVERSION();
                try {
                    objA = Unit.a;
                } catch (Throwable th) {
                    th = th;
                    objA = kotlin.b.a(th);
                }
            } catch (Throwable th2) {
                th = th2;
                oplusOSVERSION = 0;
            }
            Throwable thA = Result.a(objA);
            if (thA != null) {
                Ze.c("OSUtils", Intrinsics.stringPlus("get OS_VERSION: ", thA.getMessage()));
            }
            return Integer.valueOf(oplusOSVERSION);
        }
    });

    static {
        kotlin.a.b(new Function0<String>() { // from class: com.pantanal.server.content.utils.OSUtils$model$2
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return Build.MODEL;
            }
        });
    }

    public static final Object a(String key, String defValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defValue, "defValue");
        try {
            Ze.e("OSUtils", "SystemProperties get: key == " + key + ", defValue == " + defValue);
            Method method = Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class);
            Intrinsics.checkNotNullExpressionValue(method, "cls.getMethod(\"get\", Str…java, String::class.java)");
            Object objInvoke = method.invoke(null, key, defValue);
            Intrinsics.checkNotNullExpressionValue(objInvoke, "method.invoke(null, key, defValue)");
            return objInvoke;
        } catch (IllegalAccessException e) {
            Ze.c("OSUtils", Intrinsics.stringPlus("SystemProperties get IllegalAccessException: ", e.getMessage()));
            return defValue;
        } catch (IllegalArgumentException e2) {
            Ze.c("OSUtils", Intrinsics.stringPlus("SystemProperties get IllegalArgumentException: ", e2.getMessage()));
            return defValue;
        } catch (InvocationTargetException e3) {
            Ze.c("OSUtils", Intrinsics.stringPlus("SystemProperties get InvocationTargetException: ", e3.getMessage()));
            return defValue;
        } catch (Exception e4) {
            Ze.c("OSUtils", Intrinsics.stringPlus("SystemProperties get InvocationTargetException: ", e4.getMessage()));
            return defValue;
        }
    }

    public static int b() {
        return ((Number) b.getValue()).intValue();
    }

    public static final boolean c() {
        Ze.a("OSUtils", "isGreaterThanColorOS1502: OS_VERSION=" + b() + ' ');
        return b() >= 36;
    }
}
