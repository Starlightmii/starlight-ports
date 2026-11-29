package com.oplus.systemui.plugins.r8;

import android.content.Context;
import android.os.Bundle;
import com.oplus.pantanal.log.common.ILog;
import com.oplus.pantanal.plugin.PluginFileUtilsKt;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class Vh {
    public static final boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter("com.oplus.pantanal.ums", "packageName");
        Intrinsics.checkNotNullParameter("isCardServiceSupport", "key");
        ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "getBooleanMetaValue: ", false, null, false, 0, false, null, 252, null);
        try {
            return context.getPackageManager().getApplicationInfo("com.oplus.pantanal.ums", 128).metaData.getBoolean("isCardServiceSupport");
        } catch (Exception e) {
            ILog.DefaultImpls.e$default(Oh.b, "PantanalUtils", com.heytap.log.a.B("getMetaInt NameNotFoundException:", e.getMessage()), false, null, false, 0, false, null, 252, null);
            return false;
        }
    }

    public static final Object b(Context context, String packageName, String str, Object obj) {
        Object objA;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(packageName, 128).metaData;
            Object obj2 = bundle != null ? bundle.get(str) : null;
            objA = obj2 != null ? obj2 : null;
            if (objA == null) {
                objA = obj;
            }
        } catch (Throwable th) {
            objA = kotlin.b.a(th);
        }
        Throwable thA = Result.a(objA);
        if (thA != null) {
            ILog.DefaultImpls.e$default(Oh.b, "PantanalUtils", com.heytap.log.a.h("Failed to get meta data for ", str, " in ", packageName), false, null, false, 0, false, thA, 124, null);
        }
        return Result.a(objA) == null ? objA : obj;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d6  */
    public static final String c(Context context, String str) {
        String str2;
        Object objA;
        String packageName = context != null ? context.getPackageName() : null;
        if (context != null && packageName != null && packageName.length() != 0 && Intrinsics.areEqual(str, "com.oplus.card.server.health.provider")) {
            int iHashCode = packageName.hashCode();
            if (iHashCode != -2087464379) {
                if (iHashCode != -1333369834) {
                    if (iHashCode == -303537808 && packageName.equals("com.realme.linkcn")) {
                        str2 = "com.realme.linkcn.pantanal.card.provider";
                    } else {
                        str2 = str;
                    }
                } else if (packageName.equals("com.heytap.health.international")) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    try {
                        int iIntValue = ((Number) b(context, "com.heytap.health.international", "health.fluid.export", -1)).intValue();
                        ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "health.fluid.export:" + iIntValue + " ,metaValue=" + iIntValue + " Type=" + Integer.TYPE.getSimpleName(), false, null, false, 0, false, null, 252, null);
                        objA = Boolean.valueOf(Intrinsics.areEqual(String.valueOf(iIntValue), PluginFileUtilsKt.VAL_FORCE_COPY_STATUS_ON));
                    } catch (Throwable th) {
                        objA = kotlin.b.a(th);
                    }
                    Result.a(objA);
                    Boolean bool = Boolean.FALSE;
                    if (objA instanceof Result.Failure) {
                        objA = bool;
                    }
                    if (((Boolean) objA).booleanValue()) {
                        str2 = "com.oplus.card.server.health.international.provider";
                    } else if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                } else {
                    str2 = str;
                }
            } else if (packageName.equals("com.realme.link")) {
                str2 = "com.realme.link.pantanal.card.provider";
            } else {
                str2 = str;
            }
        } else if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", com.heytap.log.a.h("providerAuthority:", str2, ",pkgName:", packageName), false, null, false, 0, false, null, 252, null);
        return str2;
    }

    public static final void d(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        ClassLoader classLoader = clazz.getClassLoader();
        int i = 0;
        ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "printClassLoaderTree, the classloader of class(" + clazz + ") is= " + classLoader + "@" + (classLoader != null ? classLoader.hashCode() : 0), false, null, false, 0, false, null, 252, null);
        while (classLoader != null) {
            ILog.DefaultImpls.i$default(Oh.b, "PantanalUtils", "printClassLoaderTree,step = " + i + ",classLoader is= " + classLoader, false, null, false, 0, false, null, 252, null);
            classLoader = classLoader.getParent();
            i++;
        }
    }

    public static final String e(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        return StringsKt.B(StringsKt.B(str, ",", " "), "=", ":");
    }
}
