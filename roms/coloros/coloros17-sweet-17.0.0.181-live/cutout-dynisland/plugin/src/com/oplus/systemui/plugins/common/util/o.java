package com.oplus.systemui.plugins.common.util;

import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.coui.appcompat.vibrateutil.VibrateUtils;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.F2;
import com.oplus.uah.UAHResClient;
import com.oplus.uah.info.UAHEventRequest;
import com.oplus.utrace.lib.ConstValuesKt;
import com.oplus.wrapper.os.SystemProperties;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {
    public static boolean a;
    public static final String[] b = {"Capsule", "Notification", "CapsuleCard", "Aod", "Origin", "EntryData", "StatusBar", "Base", "StateMachine", "Engine", "Track", "Template", "PinTask"};

    /* JADX WARN: Code duplicated, block: B:10:0x0036  */
    public static final void A() {
        boolean z;
        com.heytap.log.core.bean.c cVar = com.oplus.systemui.plugins.common.config.b.d;
        com.oplus.systemui.plugins.common.config.b bVarQ = cVar.q();
        boolean z2 = SystemProperties.getBoolean("persist.sys.assert.panic", false);
        bVarQ.c = z2;
        if (!z2 && !SystemProperties.getBoolean("oplus.sys.plugin.debug", false)) {
            String str = SystemProperties.get(ConstValuesKt.RO_BUILD_VERSION_OTA, "");
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
            z = StringsKt.p(str, ConstValuesKt.PRE) || SystemProperties.getBoolean("ro.oplus.dailyota", false);
        }
        bVarQ.a = z;
        Log.d("GlobalConfig", "initProperties debugMode:" + z);
        boolean z3 = cVar.q().a;
        a = z3;
        com.heytap.log.a.u("normalDebug: ", "Capsule", "PluginSeedling--", z3);
    }

    public static void B(String tag, String subTag, String str, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (F2.Q(b, tag)) {
            Log.w("PluginSeedling--".concat(tag), subTag + "-->" + (str != null ? str : null));
        }
    }

    public static final int a() {
        UAHResClient uAHResClient = UAHResClient.get(o.class);
        int iAcquireEvent = uAHResClient != null ? uAHResClient.acquireEvent(new UAHEventRequest(407, "", VibrateUtils.STRENGTH_MAX_STEP, (ArrayList) null)) : 0;
        if (iAcquireEvent > 0) {
            t("Origin", "UahEventHelper", "eventAcquire success");
            return iAcquireEvent;
        }
        B("Origin", "UahEventHelper", "eventAcquire failed handle = " + iAcquireEvent, 8);
        return iAcquireEvent;
    }

    public static final int b(Bundle bundle) {
        if (bundle == null) {
            return 0;
        }
        int iHashCode = 0;
        for (String str : bundle.keySet()) {
            Object obj = bundle.get(str);
            iHashCode += str.hashCode() ^ (obj == null ? 0 : obj instanceof Bundle ? b((Bundle) obj) : obj.hashCode());
        }
        return iHashCode;
    }

    public static final void c(String tag, String subTag, String str, d dVar) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (a && F2.Q(b, tag)) {
            String strConcat = "PluginSeedling--".concat(tag);
            if (str == null) {
                str = dVar != null ? dVar.b() : null;
            }
            Log.d(strConcat, subTag + "-->" + str);
        }
    }

    public static /* synthetic */ void d(String str, String str2, String str3, d dVar, int i) {
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            dVar = null;
        }
        c(str, str2, str3, dVar);
    }

    public static Object e(Object obj, String str) {
        try {
            Field fieldK = k(obj, str);
            if (fieldK != null) {
                return fieldK.get(obj);
            }
            return null;
        } catch (IllegalAccessException | IllegalArgumentException e) {
            h("Base", "ReflectionUtil", "get field failure, field: ".concat(str), e);
            return null;
        }
    }

    public static final int f(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final int g(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void h(String tag, String subTag, String str, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (F2.Q(b, tag)) {
            Log.e("PluginSeedling--".concat(tag), subTag + "-->" + str, th);
        }
    }

    public static final void i(String subTag) {
        Intrinsics.checkNotNullParameter("OplusGcSupressionUtil", "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        j("OplusGcSupressionUtil", subTag, null, 12);
    }

    public static void j(String tag, String subTag, String str, int i) {
        if ((i & 4) != 0) {
            str = null;
        }
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (F2.Q(b, tag)) {
            Log.e("PluginSeedling--".concat(tag), subTag + "-->" + (str != null ? str : null));
        }
    }

    public static Field k(Object obj, String str) {
        Class<?> cls = obj.getClass();
        try {
            try {
                Field field = cls.getField(str);
                field.setAccessible(true);
                return field;
            } catch (NoSuchFieldException unused) {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField;
            }
        } catch (NoSuchFieldException unused2) {
            String strConcat = "getAccessibleField failure, field: ".concat(str);
            Intrinsics.checkNotNullParameter("Base", "tag");
            Intrinsics.checkNotNullParameter("ReflectionUtil", "subTag");
            j("Base", "ReflectionUtil", strConcat, 8);
            return null;
        }
    }

    public static final boolean l(Bundle bundle, String key, boolean z) {
        boolean z2;
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            try {
                z2 = bundle.getBoolean(key, z);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            z2 = z;
        }
        objA = Boolean.valueOf(z2);
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Boolean bool = (Boolean) objA;
        return bool != null ? bool.booleanValue() : z;
    }

    public static Bundle m(Bundle bundle, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (Bundle) q(bundle, key, Bundle.class);
    }

    public static final int n(int i, Bundle bundle, String key) {
        int i2;
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            try {
                i2 = bundle.getInt(key, i);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            i2 = i;
        }
        objA = Integer.valueOf(i2);
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Integer num = (Integer) objA;
        return num != null ? num.intValue() : i;
    }

    public static long o(Bundle bundle, String key) {
        long j;
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            try {
                j = bundle.getLong(key, 0L);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            j = 0;
        }
        objA = Long.valueOf(j);
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        Long l = (Long) objA;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static ArrayList p(Bundle bundle, String key, Class clazz) {
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (bundle != null) {
            try {
                objA = bundle.getParcelableArrayList(key, clazz);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        ArrayList arrayList = (ArrayList) objA;
        if (arrayList == null) {
            return null;
        }
        return arrayList;
    }

    public static final Object q(Bundle bundle, String key, Class clazz) {
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (bundle != null) {
            try {
                objA = bundle.getParcelable(key, clazz);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        if (objA instanceof Result.Failure) {
            objA = null;
        }
        if (objA == null) {
            return null;
        }
        return objA;
    }

    public static final String r(Bundle bundle, String key, String str) {
        Object objA;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            try {
                objA = bundle.getString(key);
            } catch (Throwable th) {
                objA = kotlin.b.a(th);
            }
        } else {
            objA = null;
        }
        String str2 = (String) (objA instanceof Result.Failure ? null : objA);
        return str2 == null ? str : str2;
    }

    public static final p s(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object tag = view.getTag(R.id.tag_view_state);
        p pVar = tag instanceof p ? (p) tag : null;
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p();
        pVar2.a = -1.0f;
        pVar2.b = -1.0f;
        pVar2.c = -1.0f;
        pVar2.d = 0.0f;
        pVar2.e = 1.1f;
        pVar2.f = 0;
        view.setTag(R.id.tag_view_state, pVar2);
        return pVar2;
    }

    public static void t(String tag, String subTag, String str) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        if (F2.Q(b, tag)) {
            String strConcat = "PluginSeedling--".concat(tag);
            if (str == null) {
                str = null;
            }
            Log.i(strConcat, subTag + "-->" + str);
        }
    }

    public static final boolean u(Context context) {
        return (context == null || context.getResources() == null || context.getResources().getConfiguration() == null || context.getResources().getConfiguration().getLayoutDirection() != 1) ? false : true;
    }

    public static final float v(float f, float f2, float f3) {
        return com.heytap.log.a.a(f2, f, f3, f);
    }

    public static final float w(float f, PointF range, PointF targetRange) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(targetRange, "targetRange");
        float f2 = range.x;
        float f3 = range.y;
        if (f2 < f3) {
            float f4 = targetRange.x;
            float f5 = targetRange.y;
            if (f4 < f5) {
                if (f <= f2) {
                    return f4;
                }
                return f >= f3 ? f5 : v(f4, f5, (f - f2) / (f3 - f2));
            }
        }
        throw new IllegalArgumentException("Range must be valid. ");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0022 A[Catch: NoSuchMethodException -> 0x0027, TRY_LEAVE, TryCatch #2 {NoSuchMethodException -> 0x0027, blocks: (B:10:0x001a, B:12:0x001d, B:13:0x0022), top: B:37:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013 A[Catch: NoSuchMethodException -> 0x0018, TRY_LEAVE, TryCatch #0 {NoSuchMethodException -> 0x0018, blocks: (B:4:0x000b, B:6:0x000e, B:7:0x0013), top: B:31:0x000b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    public static Object x(Object obj, String str, Class[] clsArr, Object... objArr) {
        Class<?> cls = obj.getClass();
        Object objInvoke = null;
        if (clsArr != null) {
            try {
                if (clsArr.length > 0) {
                    str = cls.getDeclaredMethod(str, clsArr);
                } else {
                    str = cls.getDeclaredMethod(str, null);
                }
            } catch (NoSuchMethodException unused) {
                if (clsArr != null) {
                    try {
                        if (clsArr.length > 0) {
                            str = cls.getMethod(str, clsArr);
                        } else {
                            str = cls.getMethod(str, null);
                        }
                    } catch (NoSuchMethodException unused2) {
                        String strConcat = "getMethod failure, method: ".concat(str);
                        Intrinsics.checkNotNullParameter("Base", "tag");
                        Intrinsics.checkNotNullParameter("ReflectionUtil", "subTag");
                        j("Base", "ReflectionUtil", strConcat, 8);
                        str = 0;
                    }
                } else {
                    str = cls.getMethod(str, null);
                }
            }
        } else {
            str = cls.getDeclaredMethod(str, null);
        }
        if (str != 0) {
            boolean z = clsArr != null;
            try {
                str.setAccessible(true);
                objInvoke = z ? str.invoke(obj, objArr) : str.invoke(obj, null);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e) {
                h("Base", "ReflectionUtil", "methodCall failure, method: " + str.getName(), e);
            }
        }
        return objInvoke;
    }

    public static Object y(String str, Class[] clsArr, Object... objArr) {
        if (clsArr != null) {
            try {
                if (clsArr.length > 0) {
                    return Class.forName(str).getConstructor(clsArr).newInstance(objArr);
                }
            } catch (Exception e) {
                h("Base", "ReflectionUtil", "newInstanceInvoke, false" + str, e);
                return null;
            }
        }
        return Class.forName(str).getConstructor(null).newInstance(null);
    }

    public static Object z(Object... objArr) {
        try {
            return Class.forName("dalvik.system.VMRuntime").getDeclaredMethod("getRuntime", null).invoke(null, null);
        } catch (Exception e) {
            h("Base", "ReflectionUtil", "staticMethodInvoke, falsegetRuntime", e);
            return null;
        }
    }
}
