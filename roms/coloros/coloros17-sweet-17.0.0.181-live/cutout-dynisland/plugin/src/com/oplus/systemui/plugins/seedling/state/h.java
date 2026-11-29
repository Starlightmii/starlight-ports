package com.oplus.systemui.plugins.seedling.state;

import android.content.Context;
import android.content.res.TypedArray;
import com.oplus.systemui.plugins.R;
import com.oplus.systemui.plugins.r8.AbstractC0324kl;
import com.oplus.systemui.plugins.r8.AbstractC0517rj;
import com.oplus.systemui.plugins.r8.Tb;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static final Object j = kotlin.a.a(LazyThreadSafetyMode.b, new com.oplus.systemui.plugins.seedling.notification.rule.c(3));
    public String[] a;
    public String[] b;
    public String[] c;
    public String[] d;
    public String[] e;
    public String[] f;
    public Object g;
    public Object h;
    public String[] i;

    public final void a(Context context) {
        Object objE;
        Object objE2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context.getResources().getStringArray(R.array.app_deep_brick_white_list);
        this.b = context.getResources().getStringArray(R.array.app_front_dismiss_black_list);
        this.c = context.getResources().getStringArray(R.array.call_service_id_list);
        this.d = context.getResources().getStringArray(R.array.anima_inSuperpower_white_list);
        this.e = context.getResources().getStringArray(R.array.app_support_hiddenIcon_white_list);
        this.f = context.getResources().getStringArray(R.array.aod_white_list);
        this.i = context.getResources().getStringArray(R.array.immersive_default_app_list);
        try {
            TypedArray typedArrayObtainTypedArray = context.getResources().obtainTypedArray(R.array.oplus_chips_service_id_mapping);
            try {
                int length = typedArrayObtainTypedArray.length();
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = typedArrayObtainTypedArray.getString(i);
                }
                AbstractC0324kl.n(typedArrayObtainTypedArray, null);
                MapBuilder builder = new MapBuilder(length);
                Tb tb = new Tb();
                for (int i2 = 0; i2 < length; i2++) {
                    LoadSourceWithContext$ChipsMapping loadSourceWithContext$ChipsMapping = (LoadSourceWithContext$ChipsMapping) tb.e(LoadSourceWithContext$ChipsMapping.class, strArr[i2]);
                    if (loadSourceWithContext$ChipsMapping != null) {
                        builder.put(loadSourceWithContext$ChipsMapping.getChipsId(), loadSourceWithContext$ChipsMapping.getServiceIds());
                    }
                }
                Intrinsics.checkNotNullParameter(builder, "builder");
                objE = builder.h();
                this.g = objE;
                try {
                    TypedArray typedArrayObtainTypedArray2 = context.getResources().obtainTypedArray(R.array.oplus_default_service_id_mapping);
                    try {
                        int length2 = typedArrayObtainTypedArray2.length();
                        String[] strArr2 = new String[length2];
                        for (int i3 = 0; i3 < length2; i3++) {
                            strArr2[i3] = typedArrayObtainTypedArray2.getString(i3);
                        }
                        AbstractC0324kl.n(typedArrayObtainTypedArray2, null);
                        MapBuilder builder2 = new MapBuilder(length2);
                        Tb tb2 = new Tb();
                        for (int i4 = 0; i4 < length2; i4++) {
                            LoadSourceWithContext$DefaultMapping loadSourceWithContext$DefaultMapping = (LoadSourceWithContext$DefaultMapping) tb2.e(LoadSourceWithContext$DefaultMapping.class, strArr2[i4]);
                            if (loadSourceWithContext$DefaultMapping != null) {
                                builder2.put(loadSourceWithContext$DefaultMapping.getDefaultId(), loadSourceWithContext$DefaultMapping.getServiceIds());
                            }
                        }
                        Intrinsics.checkNotNullParameter(builder2, "builder");
                        objE2 = builder2.h();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC0324kl.n(typedArrayObtainTypedArray2, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    com.oplus.systemui.plugins.common.util.o.j("Origin", "LoadSourceWithContext", "Init default mapping failed: " + e.getMessage(), 8);
                    objE2 = kotlin.collections.a.E();
                }
                this.h = objE2;
                String[] strArr3 = this.a;
                if (strArr3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deepBrickWhiteList");
                    strArr3 = null;
                }
                int length3 = strArr3.length;
                String[] strArr4 = this.b;
                if (strArr4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("frontBlackList");
                    strArr4 = null;
                }
                com.oplus.systemui.plugins.common.util.o.d("Origin", "LoadSourceWithContext", AbstractC0517rj.g(length3, strArr4.length, "deepBrickWhiteList.size:", " frontBlackList.size:"), null, 8);
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    AbstractC0324kl.n(typedArrayObtainTypedArray, th3);
                    throw th4;
                }
            }
        } catch (Exception e2) {
            com.oplus.systemui.plugins.common.util.o.j("Origin", "LoadSourceWithContext", "Init chips mapping failed: " + e2.getMessage(), 8);
            objE = kotlin.collections.a.E();
        }
    }

    public final boolean b(String serviceId) {
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        String[] strArr = this.c;
        if (strArr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callServiceList");
            strArr = null;
        }
        for (String str : strArr) {
            if (Intrinsics.areEqual(str, serviceId)) {
                return true;
            }
        }
        return false;
    }
}
