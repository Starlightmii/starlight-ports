package com.oplus.systemui.plugins.shared.utils;

import android.graphics.drawable.Icon;
import android.util.ArrayMap;
import java.util.ArrayList;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final ArrayMap a = new ArrayMap();

    public static final Object a(String serviceKey, Object key, Function2 function2, Function0 factory) {
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        ArrayMap arrayMap = a;
        Object weakHashMap = arrayMap.get(serviceKey);
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            arrayMap.put(serviceKey, weakHashMap);
        }
        return b((WeakHashMap) weakHashMap, key, function2, false, factory);
    }

    public static Object b(WeakHashMap weakHashMap, Object obj, Function2 function2, boolean z, Function0 function0) {
        Object obj2 = weakHashMap.get(obj);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            return obj2;
        }
        if (function2 != null) {
            Set setKeySet = weakHashMap.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            for (Object obj3 : setKeySet) {
                if (Intrinsics.areEqual(obj3.getClass(), obj.getClass())) {
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type K of com.oplus.systemui.plugins.shared.utils.WeakCacheUtil.getOrPutInternal");
                    if (((Boolean) function2.invoke(obj3, obj)).booleanValue()) {
                        Object objRemove = weakHashMap.remove(obj3);
                        if (objRemove == null) {
                            objRemove = null;
                        }
                        if (objRemove != null) {
                            weakHashMap.put(obj, objRemove);
                            return objRemove;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (z && !weakHashMap.isEmpty()) {
            weakHashMap.clear();
        }
        Object objInvoke = function0.invoke();
        if (objInvoke == null) {
            return null;
        }
        weakHashMap.put(obj, objInvoke);
        return objInvoke;
    }

    public static final Object c(String serviceKey, String sessionKey, Icon key, Function2 function2, Function0 factory) {
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        Intrinsics.checkNotNullParameter(sessionKey, "sessionKey");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(factory, "factory");
        StringBuilder sb = new StringBuilder();
        sb.append(serviceKey);
        String strJ = com.heytap.log.a.j(sb, "#", sessionKey);
        ArrayMap arrayMap = a;
        Object weakHashMap = arrayMap.get(strJ);
        if (weakHashMap == null) {
            weakHashMap = new WeakHashMap();
            arrayMap.put(strJ, weakHashMap);
        }
        return b((WeakHashMap) weakHashMap, key, function2, true, factory);
    }

    public static final void d(String serviceKey) {
        Intrinsics.checkNotNullParameter(serviceKey, "serviceKey");
        String str = serviceKey + "#";
        ArrayMap arrayMap = a;
        Set setKeySet = arrayMap.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setKeySet) {
            String str2 = (String) obj;
            if (!Intrinsics.areEqual(str2, serviceKey)) {
                Intrinsics.checkNotNull(str2);
                if (StringsKt__StringsJVMKt.startsWith$default(str2, str, false, 2, null)) {
                }
            }
            arrayList.add(obj);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            WeakHashMap weakHashMap = (WeakHashMap) arrayMap.remove((String) obj2);
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
        }
    }
}
